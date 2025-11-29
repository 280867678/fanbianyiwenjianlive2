package com.google.android.gms.common.api.internal;

/* access modifiers changed from: package-private */
public final class zzw implements Runnable {
    private /* synthetic */ zzv zzfpu;

    zzw(zzv zzv) {
        this.zzfpu = zzv;
    }

    public final void run() {
        this.zzfpu.zzfps.lock();
        try {
            this.zzfpu.zzahl();
        } finally {
            this.zzfpu.zzfps.unlock();
        }
    }
}
