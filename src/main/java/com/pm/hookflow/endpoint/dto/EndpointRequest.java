package com.pm.hookflow.endpoint.dto;


public class EndpointRequest {

    private String url;

    public EndpointRequest(String url) {
        this.url = url;
    }

    public EndpointRequest() {
    }

    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }
}
