package com.flurry.sdk;

/* renamed from: com.flurry.sdk.bj */
/* loaded from: classes.dex */
public final class C1064bj {

    /* renamed from: a */
    public static C1064bj f2417a;

    /* renamed from: a */
    public static synchronized C1064bj m19791a() {
        C1064bj bjVar;
        synchronized (C1064bj.class) {
            if (f2417a == null) {
                f2417a = new C1064bj();
            }
            bjVar = f2417a;
        }
        return bjVar;
    }
}
