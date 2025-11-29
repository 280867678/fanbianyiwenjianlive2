package com.flurry.sdk;

import android.app.ActivityManager;
import android.content.Context;

/* loaded from: classes.dex */
public final class dm {

    /* renamed from: a  reason: collision with root package name */
    public long f1925a = System.nanoTime();

    /* renamed from: b  reason: collision with root package name */
    public long f1926b;

    /* renamed from: c  reason: collision with root package name */
    public long f1927c;

    public dm() {
        Runtime runtime = Runtime.getRuntime();
        this.f1926b = runtime.totalMemory() - runtime.freeMemory();
        Context a2 = b.a();
        if (a2 != null) {
            ActivityManager.MemoryInfo a3 = dl.a(a2);
            this.f1927c = a3.totalMem - a3.availMem;
        }
    }
}
