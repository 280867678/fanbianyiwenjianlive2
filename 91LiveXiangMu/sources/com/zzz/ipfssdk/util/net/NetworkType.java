package com.zzz.ipfssdk.util.net;

/* loaded from: classes.dex */
public enum NetworkType {
    NETWORK_WIFI("wifi"),
    NETWORK_4G("4g"),
    NETWORK_2G("2g"),
    NETWORK_3G("3g"),
    NETWORK_UNKNOWN("unknown"),
    NETWORK_NO("none");
    
    public String h;

    NetworkType(String str) {
        this.h = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.h;
    }
}
