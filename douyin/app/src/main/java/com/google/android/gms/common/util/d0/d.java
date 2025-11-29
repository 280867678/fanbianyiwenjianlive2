package com.google.android.gms.common.util.d0;

import android.os.Process;

/* loaded from: classes.dex */
final class d implements Runnable {
    private final Runnable o0;
    private final int p0;

    public d(Runnable runnable, int i) {
        this.o0 = runnable;
        this.p0 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.p0);
        this.o0.run();
    }
}
