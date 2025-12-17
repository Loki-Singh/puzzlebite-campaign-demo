package com.wait.killer.pb.offer.exception;

public class PBCustomErrorResponse {
    public PBCustomErrorResponse() {}
    private int status;
    private String message;
    private long timestamp;
    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }


    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }



}
