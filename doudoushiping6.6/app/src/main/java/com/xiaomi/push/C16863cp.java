package com.xiaomi.push;

/* renamed from: com.xiaomi.push.cp */
/* loaded from: classes3.dex */
public class C16863cp {

    /* renamed from: b */
    private static volatile C16863cp f52927b;

    /* renamed from: a */
    private AbstractC16862co f52928a;

    /* renamed from: a */
    public static C16863cp m21105a() {
        if (f52927b == null) {
            synchronized (C16863cp.class) {
                if (f52927b == null) {
                    f52927b = new C16863cp();
                }
            }
        }
        return f52927b;
    }

    /* renamed from: a */
    public void m21104a(AbstractC16862co coVar) {
        this.f52928a = coVar;
    }

    /* renamed from: b */
    public AbstractC16862co m21103b() {
        return this.f52928a;
    }
}
