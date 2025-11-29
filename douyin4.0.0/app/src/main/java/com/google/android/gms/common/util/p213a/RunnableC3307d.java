package com.google.android.gms.common.util.p213a;

import android.os.Process;

/* renamed from: com.google.android.gms.common.util.a.d */
/* loaded from: classes.dex */
final class RunnableC3307d implements Runnable {

    /* renamed from: a */
    private final Runnable f21777a;

    /* renamed from: b */
    private final int f21778b;

    public RunnableC3307d(Runnable runnable, int i) {
        this.f21777a = runnable;
        this.f21778b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f21778b);
        this.f21777a.run();
    }
}
