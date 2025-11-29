package com.google.android.gms.internal;

import android.os.Looper;

/* access modifiers changed from: package-private */
public final class zzarg implements Runnable {
    private /* synthetic */ zzarf zzdvr;

    zzarg(zzarf zzarf) {
        this.zzdvr = zzarf;
    }

    public final void run() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.zzdvr.zzdta.zzwv().zzc(this);
            return;
        }
        boolean zzdx = this.zzdvr.zzdx();
        this.zzdvr.zzdvq = 0;
        if (zzdx) {
            this.zzdvr.run();
        }
    }
}
