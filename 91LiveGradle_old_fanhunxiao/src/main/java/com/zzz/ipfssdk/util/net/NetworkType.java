package com.zzz.ipfssdk.util.net;

public enum NetworkType {
    NETWORK_WIFI("wifi"),
    NETWORK_4G("4g"),
    NETWORK_2G("2g"),
    NETWORK_3G("3g"),
    NETWORK_UNKNOWN("unknown"),
    NETWORK_NO("none");
    

    /* renamed from: h */
    public String f2990h;

    /* access modifiers changed from: public */
    NetworkType(String str) {
        this.f2990h = str;
    }

    public String toString() {
        return this.f2990h;
    }
}
