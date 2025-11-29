package com.xiaomi.push;

/* renamed from: com.xiaomi.push.dj */
/* loaded from: classes2.dex */
public class C6410dj {

    /* renamed from: a */
    private static volatile C6410dj f24266a;

    /* renamed from: a */
    private AbstractC6409di f24267a;

    /* renamed from: a */
    public static C6410dj m2273a() {
        if (f24266a == null) {
            synchronized (C6410dj.class) {
                if (f24266a == null) {
                    f24266a = new C6410dj();
                }
            }
        }
        return f24266a;
    }

    /* renamed from: a */
    public AbstractC6409di m2274a() {
        return this.f24267a;
    }

    /* renamed from: a */
    public void m2272a(AbstractC6409di diVar) {
        this.f24267a = diVar;
    }
}
