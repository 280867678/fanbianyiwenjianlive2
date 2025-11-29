package com.amap.api.p213a.p214a;

import android.content.Context;

/* renamed from: com.amap.api.a.a.kb */
/* loaded from: classes.dex */
public class WiFiUplateStrategy extends UpdateStrategy {

    /* renamed from: b */
    private Context f10391b;

    /* renamed from: c */
    private boolean f10392c;

    public WiFiUplateStrategy(Context context, boolean z) {
        this.f10392c = false;
        this.f10391b = context;
        this.f10392c = z;
    }

    @Override // com.amap.api.p213a.p214a.UpdateStrategy
    /* renamed from: a */
    protected boolean mo14320a() {
        return DeviceInfo.m14985r(this.f10391b) == 1 || this.f10392c;
    }
}
