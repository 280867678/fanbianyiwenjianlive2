package com.flurry.sdk;

/* loaded from: classes.dex */
public final class bj {

    /* renamed from: a  reason: collision with root package name */
    public static bj f1645a;

    public static synchronized bj a() {
        bj bjVar;
        synchronized (bj.class) {
            if (f1645a == null) {
                f1645a = new bj();
            }
            bjVar = f1645a;
        }
        return bjVar;
    }
}
