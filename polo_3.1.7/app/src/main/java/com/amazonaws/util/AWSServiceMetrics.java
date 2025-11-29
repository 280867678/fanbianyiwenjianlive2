package com.amazonaws.util;

import e.a.p.i;

@Deprecated
/* loaded from: classes.dex */
public enum AWSServiceMetrics implements i {
    HttpClientGetConnectionTime("HttpClient");
    
    public final String serviceName;

    AWSServiceMetrics(String str) {
        this.serviceName = str;
    }

    public String getServiceName() {
        return this.serviceName;
    }
}
