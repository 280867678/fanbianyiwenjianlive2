package com.amazonaws.auth.policy;

import org.slf4j.Marker;

public enum Principal$Services {
    AWSDataPipeline("datapipeline.amazonaws.com"),
    AmazonElasticTranscoder("elastictranscoder.amazonaws.com"),
    AmazonEC2("ec2.amazonaws.com"),
    AWSOpsWorks("opsworks.amazonaws.com"),
    AWSCloudHSM("cloudhsm.amazonaws.com"),
    AllServices(Marker.ANY_MARKER);
    
    private String serviceId;

    private Principal$Services(String str) {
        this.serviceId = str;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public static Principal$Services fromString(String str) {
        if (str == null) {
            return null;
        }
        Principal$Services[] values = values();
        for (Principal$Services principal$Services : values) {
            if (principal$Services.getServiceId().equalsIgnoreCase(str)) {
                return principal$Services;
            }
        }
        return null;
    }
}
