package com.p076mh.webappStart.util.bean;

/* renamed from: com.mh.webappStart.util.bean.NetworkType */
public enum NetworkType {
    NETWORK_WIFI("wifi"),
    NETWORK_4G("4g"),
    NETWORK_2G("2g"),
    NETWORK_3G("3g"),
    NETWORK_UNKNOWN("unknown"),
    NETWORK_NO("none");
    
    private String desc;

    private NetworkType(String str) {
        this.desc = str;
    }

    public String toString() {
        return this.desc;
    }
}
