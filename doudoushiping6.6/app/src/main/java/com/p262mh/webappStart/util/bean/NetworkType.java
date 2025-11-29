package com.p262mh.webappStart.util.bean;

import com.sensorsdata.analytics.android.sdk.AopConstants;
import io.reactivex.annotations.AbstractC17760g;

/* renamed from: com.mh.webappStart.util.bean.NetworkType */
/* loaded from: classes4.dex */
public enum NetworkType {
    NETWORK_WIFI(AopConstants.WIFI),
    NETWORK_4G("4g"),
    NETWORK_2G("2g"),
    NETWORK_3G("3g"),
    NETWORK_UNKNOWN("unknown"),
    NETWORK_NO(AbstractC17760g.f56392a);
    
    private String desc;

    NetworkType(String str) {
        this.desc = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.desc;
    }
}
