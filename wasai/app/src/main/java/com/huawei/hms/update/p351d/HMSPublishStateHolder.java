package com.huawei.hms.update.p351d;

/* renamed from: com.huawei.hms.update.d.a */
/* loaded from: classes.dex */
public class HMSPublishStateHolder {

    /* renamed from: a */
    private static int f16341a;

    /* renamed from: b */
    private static final Object f16342b = new Object();

    /* renamed from: a */
    public static int m7923a() {
        int i;
        synchronized (f16342b) {
            i = f16341a;
        }
        return i;
    }

    /* renamed from: a */
    public static void m7922a(int i) {
        synchronized (f16342b) {
            f16341a = i;
        }
    }
}
