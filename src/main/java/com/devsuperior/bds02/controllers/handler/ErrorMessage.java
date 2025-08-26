package com.devsuperior.bds02.controllers.handler;

import java.time.Instant;

public class ErrorMessage {

    private Instant timestamp;
    private Integer status;
    private String error;
    private String path;

    public ErrorMessage(Instant timestamp, Integer status, String error, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.path = path;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public Integer getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getPath() {
        return path;
    }
}
