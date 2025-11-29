package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.lang.Exception;

/* loaded from: classes6.dex */
public final class zzml<T extends Exception> {
    @Nullable
    public T zza;
    public long zzb;

    public zzml(long j) {
    }

    public final void zza() {
        this.zza = null;
    }

    public final void zzb(T t) throws Exception {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zza == null) {
            this.zza = t;
            this.zzb = 100 + elapsedRealtime;
        }
        if (elapsedRealtime >= this.zzb) {
            T t2 = this.zza;
            this.zza = null;
            throw t2;
        }
    }
}
