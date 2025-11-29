package com.google.android.gms.internal;

import com.google.android.gms.common.internal.zzbq;
import com.google.android.gms.common.util.zzd;

/* access modifiers changed from: package-private */
public final class zzash {
    private long mStartTime;
    private final zzd zzata;

    public zzash(zzd zzd) {
        zzbq.checkNotNull(zzd);
        this.zzata = zzd;
    }

    public zzash(zzd zzd, long j) {
        zzbq.checkNotNull(zzd);
        this.zzata = zzd;
        this.mStartTime = j;
    }

    public final void clear() {
        this.mStartTime = 0;
    }

    public final void start() {
        this.mStartTime = this.zzata.elapsedRealtime();
    }

    public final boolean zzu(long j) {
        return this.mStartTime == 0 || this.zzata.elapsedRealtime() - this.mStartTime > j;
    }
}
