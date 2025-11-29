package com.amazonaws.internal.config;

public class HttpClientConfig {
    private final String serviceName;

    HttpClientConfig(String str) {
        this.serviceName = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("serviceName: ");
        stringBuilder.append(this.serviceName);
        return stringBuilder.toString();
    }

    public String getServiceName() {
        return this.serviceName;
    }
}
