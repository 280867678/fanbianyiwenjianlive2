package com.amazonaws.services.p054s3.model;

/* renamed from: com.amazonaws.services.s3.model.ReplicationRuleStatus */
public enum ReplicationRuleStatus {
    Enabled("Enabled"),
    Disabled(BucketLifecycleConfiguration.DISABLED);
    
    private final String status;

    private ReplicationRuleStatus(String str) {
        this.status = str;
    }

    public String getStatus() {
        return this.status;
    }
}
