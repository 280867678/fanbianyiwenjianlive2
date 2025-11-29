package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.dr */
/* loaded from: classes.dex */
public class DynamicSoUtil {

    /* renamed from: a */
    private static SoLoaderEntity f9356a;

    /* renamed from: a */
    public static SoLoaderEntity m15564a() {
        if (f9356a == null) {
            try {
                f9356a = new SoLoaderEntity(C2044en.m15376e(), false);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return f9356a;
    }
}
