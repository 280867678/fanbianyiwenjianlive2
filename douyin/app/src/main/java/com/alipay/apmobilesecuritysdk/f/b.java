package com.alipay.apmobilesecuritysdk.f;

import java.util.LinkedList;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static b f3111a = new b();

    /* renamed from: b  reason: collision with root package name */
    private Thread f3112b = null;

    /* renamed from: c  reason: collision with root package name */
    private LinkedList<Runnable> f3113c = new LinkedList<>();

    public static b a() {
        return f3111a;
    }

    public final synchronized void a(Runnable runnable) {
        this.f3113c.add(runnable);
        if (this.f3112b == null) {
            this.f3112b = new Thread(new c(this));
            this.f3112b.start();
        }
    }
}
