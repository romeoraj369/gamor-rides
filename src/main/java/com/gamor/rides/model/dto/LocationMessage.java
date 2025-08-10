package com.gamor.rides.model.dto;

import lombok.Data;

@Data
public class LocationMessage {
    private double lat;
    private double lng;
    private long timestamp;

    // getters and setters
}

