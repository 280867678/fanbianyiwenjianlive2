package com.amazonaws.services.p054s3.model.analytics;

import java.io.Serializable;

/* renamed from: com.amazonaws.services.s3.model.analytics.StorageClassAnalysisSchemaVersion */
public enum StorageClassAnalysisSchemaVersion implements Serializable {
    V_1("V_1");
    
    private final String version;

    private StorageClassAnalysisSchemaVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return this.version;
    }
}
