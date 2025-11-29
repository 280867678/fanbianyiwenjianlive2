package com.amap.api.p215b.p219d;

/* renamed from: com.amap.api.b.d.d */
/* loaded from: classes.dex */
public class ServiceSettings {

    /* renamed from: c */
    private static ServiceSettings f11510c;

    /* renamed from: a */
    private String f11511a = "zh-CN";

    /* renamed from: b */
    private int f11512b = 1;

    /* renamed from: d */
    private int f11513d = 20000;

    /* renamed from: e */
    private int f11514e = 20000;

    /* renamed from: a */
    public int m13007a() {
        return this.f11513d;
    }

    /* renamed from: b */
    public int m13006b() {
        return this.f11514e;
    }

    private ServiceSettings() {
    }

    /* renamed from: c */
    public static ServiceSettings m13005c() {
        if (f11510c == null) {
            f11510c = new ServiceSettings();
        }
        return f11510c;
    }

    /* renamed from: d */
    public String m13004d() {
        return this.f11511a;
    }

    /* renamed from: e */
    public int m13003e() {
        return this.f11512b;
    }
}
