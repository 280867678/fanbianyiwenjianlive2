package com.amazonaws.services.cognitosync.model;

import org.eclipse.jetty.util.component.AbstractLifeCycle;

public enum BulkPublishStatus {
    NOT_STARTED(r2),
    IN_PROGRESS(r3),
    FAILED(r4),
    SUCCEEDED(r5);
    
    private String value;

    private BulkPublishStatus(String str) {
        this.value = str;
    }

    public String toString() {
        return this.value;
    }

    public static BulkPublishStatus fromValue(String str) {
        if (str == null || "".equals(str)) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        } else if ("NOT_STARTED".equals(str)) {
            return NOT_STARTED;
        } else {
            if ("IN_PROGRESS".equals(str)) {
                return IN_PROGRESS;
            }
            if (AbstractLifeCycle.FAILED.equals(str)) {
                return FAILED;
            }
            if ("SUCCEEDED".equals(str)) {
                return SUCCEEDED;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot create enum from ");
            stringBuilder.append(str);
            stringBuilder.append(" value!");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }
}
