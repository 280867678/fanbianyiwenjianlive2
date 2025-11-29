package com.google.android.gms.common.util.concurrent;

import android.os.Process;

/* loaded from: classes.dex */
public final class zza implements Runnable {

    /* renamed from: a */
    public final Runnable f20108a;

    /* renamed from: b */
    public final int f20109b;

    public zza(Runnable runnable, int i) {
        this.f20108a = runnable;
        this.f20109b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f20109b);
        this.f20108a.run();
    }
}
