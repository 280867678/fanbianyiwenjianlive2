package com.tencent.liteav.p372c;

/* renamed from: com.tencent.liteav.c.e */
/* loaded from: classes5.dex */
public class C12569e {

    /* renamed from: b */
    private static C12569e f43336b;

    /* renamed from: a */
    private final String f43337a = "PicConfig";

    /* renamed from: c */
    private int f43338c;

    /* renamed from: a */
    public static C12569e m29487a() {
        if (f43336b == null) {
            synchronized (C12569e.class) {
                if (f43336b == null) {
                    f43336b = new C12569e();
                }
            }
        }
        return f43336b;
    }

    /* renamed from: a */
    public void m29486a(int i) {
        this.f43338c = i;
    }

    /* renamed from: b */
    public int m29485b() {
        return this.f43338c;
    }
}
