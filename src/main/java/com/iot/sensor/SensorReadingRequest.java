package com.iot.sensor;

public record SensorReadingRequest(
     String sensorId,
//            @NotNull(message = "TimeStamp is required")
    Long timeStamp

  ){

}
