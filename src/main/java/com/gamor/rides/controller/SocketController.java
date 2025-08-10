package com.gamor.rides.controller;

import com.gamor.rides.model.dto.LocationMessage;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ws")
public class SocketController {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(SocketController.class);

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/ride/{rideId}/location")
    public void sendLocation(@DestinationVariable String rideId, LocationMessage locationMessage) {
        logger.info("Recived Location update for ride: {} whit location: {}", rideId, locationMessage.getTimestamp());
        // Here, save/update rider location in DB if needed
        // Broadcast location update to the user subscribed to this ride
        messagingTemplate.convertAndSend("/topic/ride/" + rideId + "/user", locationMessage);
    }
}
