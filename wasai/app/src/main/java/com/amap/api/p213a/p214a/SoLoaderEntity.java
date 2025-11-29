package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.hy */
/* loaded from: classes.dex */
public class SoLoaderEntity {

    /* renamed from: a */
    private SDKInfo f10134a;

    /* renamed from: b */
    private boolean f10135b;

    public SoLoaderEntity(SDKInfo glVar, boolean z) {
        this.f10135b = true;
        this.f10134a = glVar;
        this.f10135b = z;
    }

    /* renamed from: a */
    public SDKInfo m14608a() {
        return this.f10134a;
    }

    /* renamed from: b */
    public boolean m14607b() {
        return this.f10135b;
    }

    /* renamed from: c */
    public String m14606c() {
        return m14608a() == null ? "" : m14608a().m14913a();
    }
}
