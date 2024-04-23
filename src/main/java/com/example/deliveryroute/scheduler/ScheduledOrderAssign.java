package com.example.deliveryroute.scheduler;

import com.example.deliveryroute.dao.DeliveryAgentRepo;
import com.example.deliveryroute.dao.OrderRepo;
import com.example.deliveryroute.model.DeliveryAgent;
import com.example.deliveryroute.model.Location;
import com.example.deliveryroute.model.Order;
import com.example.deliveryroute.request.LocationDetails;
import com.example.deliveryroute.util.Haversine;
import org.aspectj.weaver.loadtime.Agent;
import org.hibernate.validator.resourceloading.DelegatingResourceBundleLocator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Component
public class ScheduledOrderAssign {

    private static final Logger logger = LoggerFactory.getLogger(ScheduledOrderAssign.class);

    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    @Autowired
    private OrderRepo orderRepo;
    @Autowired
    private DeliveryAgentRepo deliveryAgentRepo;

    private Haversine haversine;

    public ScheduledOrderAssign() {
        this.haversine = new Haversine();
    }

    @Scheduled(fixedRate = 2000, initialDelay = 5000)
    public void scheduleTaskWithInitialDelay() {
        logger.info("Fixed Rate Task with Initial Delay :: Execution Time - {}", dateTimeFormatter.format(LocalDateTime.now()));

        int pageSize = 30;  // The Limit is totally depends on requirement of our products
        Pageable pageable = PageRequest.of(0, pageSize);
        List<Order> orders = orderRepo.findUnAssignedAgentId(pageable);
        pageable = PageRequest.of(0, 30, Sort.by("updatedAt").ascending());
        List<DeliveryAgent> agents = deliveryAgentRepo.findOnlineAvailableAgent(pageable);

        Set<Long> assignedAgentsId = new HashSet<>();
        for (Order order : orders) {
            DeliveryAgent nearestAgent = findNearestAgentForOrder(order, agents);
            if (nearestAgent != null) {
                order.setDeliveryAgentId(nearestAgent.getId());
                orderRepo.save(order);
                assignedAgentsId.add(nearestAgent.getId());
            }
        }

        for (DeliveryAgent agent: agents)
            if (assignedAgentsId.contains(agent.getId())) agent.setAvailable(false);
        deliveryAgentRepo.saveAll(agents);
    }

    public DeliveryAgent findNearestAgentForOrder(Order order, List<DeliveryAgent> agents) {
        DeliveryAgent nearestAgent = null;
        double minDistance = Double.MAX_VALUE;

        if (order.getRestaurant() != null && order.getRestaurant().getLatitude() != 0 && order.getRestaurant().getLongitude() != 0) {
            LocationDetails restaurantLocation = LocationDetails.builder()
                    .latitude(order.getRestaurant().getLatitude())
                    .longitude(order.getRestaurant().getLongitude())
                    .build();

            for (DeliveryAgent agent : agents) {
                LocationDetails agentLocation = LocationDetails.builder()
                        .latitude(agent.getLatitude())
                        .longitude(agent.getLongitude())
                        .build();
                double distance = Haversine.calculateDistance(restaurantLocation, agentLocation);
                if (distance < minDistance) {
                    minDistance = distance;
                    nearestAgent = agent;
                }
            }
        }

        return nearestAgent;
    }
}