package com.flurry.sdk;

/* renamed from: com.flurry.sdk.bk */
/* loaded from: classes.dex */
public final class C1065bk {

    /* renamed from: a */
    public static C1065bk f2418a;

    /* renamed from: a */
    public static synchronized C1065bk m19790a() {
        C1065bk bkVar;
        synchronized (C1065bk.class) {
            if (f2418a == null) {
                f2418a = new C1065bk();
            }
            bkVar = f2418a;
        }
        return bkVar;
    }
}
