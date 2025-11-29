package com.google.android.gms.common.util.p193a;

import android.os.Process;

/* renamed from: com.google.android.gms.common.util.a.d */
/* loaded from: classes.dex */
final class RunnableC2944d implements Runnable {

    /* renamed from: a */
    private final Runnable f19751a;

    /* renamed from: b */
    private final int f19752b;

    public RunnableC2944d(Runnable runnable, int i) {
        this.f19751a = runnable;
        this.f19752b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f19752b);
        this.f19751a.run();
    }
}
