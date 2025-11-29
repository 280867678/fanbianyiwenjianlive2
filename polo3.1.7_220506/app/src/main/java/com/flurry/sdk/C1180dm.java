package com.flurry.sdk;

import android.app.ActivityManager;
import android.content.Context;

/* renamed from: com.flurry.sdk.dm */
/* loaded from: classes.dex */
public final class C1180dm {

    /* renamed from: a */
    public long f2726a = System.nanoTime();

    /* renamed from: b */
    public long f2727b;

    /* renamed from: c */
    public long f2728c;

    public C1180dm() {
        Runtime runtime = Runtime.getRuntime();
        this.f2727b = runtime.totalMemory() - runtime.freeMemory();
        Context a = C1038b.m19815a();
        if (a != null) {
            ActivityManager.MemoryInfo a2 = C1178dl.m19541a(a);
            this.f2728c = a2.totalMem - a2.availMem;
        }
    }
}
