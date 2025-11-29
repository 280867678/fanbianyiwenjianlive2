package com.amazonaws.services.cognitosync.model;

import org.eclipse.jetty.util.component.AbstractLifeCycle;

/* loaded from: classes.dex */
public enum BulkPublishStatus {
    NOT_STARTED("NOT_STARTED"),
    IN_PROGRESS("IN_PROGRESS"),
    FAILED(AbstractLifeCycle.FAILED),
    SUCCEEDED("SUCCEEDED");
    
    private String value;

    BulkPublishStatus(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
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
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
