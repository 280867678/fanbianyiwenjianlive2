package com.google.android.gms.internal;

import android.os.Handler;
import com.google.android.gms.common.internal.zzbq;

/* access modifiers changed from: package-private */
public abstract class zzarf {
    private static volatile Handler zzdvp;
    private final zzaqc zzdta;
    private volatile long zzdvq;
    private final Runnable zzz = new zzarg(this);

    zzarf(zzaqc zzaqc) {
        zzbq.checkNotNull(zzaqc);
        this.zzdta = zzaqc;
    }

    private final Handler getHandler() {
        Handler handler;
        if (zzdvp != null) {
            return zzdvp;
        }
        synchronized (zzarf.class) {
            if (zzdvp == null) {
                zzdvp = new Handler(this.zzdta.getContext().getMainLooper());
            }
            handler = zzdvp;
        }
        return handler;
    }

    public final void cancel() {
        this.zzdvq = 0;
        getHandler().removeCallbacks(this.zzz);
    }

    public abstract void run();

    public final boolean zzdx() {
        return this.zzdvq != 0;
    }

    public final void zzs(long j) {
        cancel();
        if (j >= 0) {
            this.zzdvq = this.zzdta.zzws().currentTimeMillis();
            if (!getHandler().postDelayed(this.zzz, j)) {
                this.zzdta.zzwt().zze("Failed to schedule delayed post. time", Long.valueOf(j));
            }
        }
    }

    public final void zzt(long j) {
        if (zzdx()) {
            if (j < 0) {
                cancel();
                return;
            }
            long abs = j - Math.abs(this.zzdta.zzws().currentTimeMillis() - this.zzdvq);
            if (abs < 0) {
                abs = 0;
            }
            getHandler().removeCallbacks(this.zzz);
            if (!getHandler().postDelayed(this.zzz, abs)) {
                this.zzdta.zzwt().zze("Failed to adjust delayed post. time", Long.valueOf(abs));
            }
        }
    }

    public final long zzzb() {
        if (this.zzdvq == 0) {
            return 0;
        }
        return Math.abs(this.zzdta.zzws().currentTimeMillis() - this.zzdvq);
    }
}
