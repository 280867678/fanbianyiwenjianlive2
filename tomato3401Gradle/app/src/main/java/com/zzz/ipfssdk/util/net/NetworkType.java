package com.zzz.ipfssdk.util.net;

import com.sensorsdata.analytics.android.sdk.AopConstants;

/* loaded from: classes4.dex */
public enum NetworkType {
    NETWORK_WIFI(AopConstants.WIFI),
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
