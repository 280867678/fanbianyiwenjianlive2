package com.google.android.gms.internal;

import java.lang.Thread;

/* access modifiers changed from: package-private */
public final class zzaqd implements Thread.UncaughtExceptionHandler {
    private /* synthetic */ zzaqc zzdtr;

    zzaqd(zzaqc zzaqc) {
        this.zzdtr = zzaqc;
    }

    public final void uncaughtException(Thread thread, Throwable th) {
        zzarv zzxh = this.zzdtr.zzxh();
        if (zzxh != null) {
            zzxh.zze("Job execution failed", th);
        }
    }
}
