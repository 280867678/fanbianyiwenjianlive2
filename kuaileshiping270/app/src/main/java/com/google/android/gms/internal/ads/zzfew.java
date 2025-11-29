package com.google.android.gms.internal.ads;

import java.util.Deque;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes6.dex */
public final class zzfew<T> {
    @GuardedBy("this")
    public final Deque<zzfxa<T>> zza = new LinkedBlockingDeque();
    public final Callable<T> zzb;
    public final zzfxb zzc;

    public zzfew(Callable<T> callable, zzfxb zzfxbVar) {
        this.zzb = callable;
        this.zzc = zzfxbVar;
    }

    public final synchronized zzfxa<T> zza() {
        zzc(1);
        return this.zza.poll();
    }

    public final synchronized void zzb(zzfxa<T> zzfxaVar) {
        this.zza.addFirst(zzfxaVar);
    }

    public final synchronized void zzc(int i) {
        int size = i - this.zza.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.zza.add(this.zzc.zzb(this.zzb));
        }
    }
}
