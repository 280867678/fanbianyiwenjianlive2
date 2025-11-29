package com.mh.webappStart.util.bean;

import com.slzhibo.library.analytics.AopConstants;
import io.reactivex.annotations.SchedulerSupport;

public enum NetworkType {
    NETWORK_WIFI(AopConstants.WIFI),
    NETWORK_4G("4g"),
    NETWORK_2G("2g"),
    NETWORK_3G("3g"),
    NETWORK_UNKNOWN("unknown"),
    NETWORK_NO(SchedulerSupport.NONE);
    
    private String desc;

    private NetworkType(String str) {
        this.desc = str;
    }

    public String toString() {
        return this.desc;
    }
}
