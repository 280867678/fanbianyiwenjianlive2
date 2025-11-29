package com.flurry.sdk;

/* loaded from: classes.dex */
public final class bk {

    /* renamed from: a  reason: collision with root package name */
    public static bk f1646a;

    public static synchronized bk a() {
        bk bkVar;
        synchronized (bk.class) {
            if (f1646a == null) {
                f1646a = new bk();
            }
            bkVar = f1646a;
        }
        return bkVar;
    }
}
