package com.alipay.apmobilesecuritysdk.f;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static b f314a = new b();

    /* renamed from: b  reason: collision with root package name */
    private Thread f315b = null;
    private LinkedList<Runnable> c = new LinkedList<>();

    public static b a() {
        return f314a;
    }

    public final synchronized void a(Runnable runnable) {
        this.c.add(runnable);
        if (this.f315b == null) {
            this.f315b = new Thread(new c(this));
            this.f315b.start();
        }
    }
}
