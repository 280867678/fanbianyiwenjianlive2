package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class zzflv {
    public final ArrayDeque<zzflu> zzc = new ArrayDeque<>();
    public zzflu zzd = null;
    public final BlockingQueue<Runnable> zza = new LinkedBlockingQueue();
    public final ThreadPoolExecutor zzb = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, this.zza);

    private final void zzc() {
        zzflu poll = this.zzc.poll();
        this.zzd = poll;
        if (poll != null) {
            poll.executeOnExecutor(this.zzb, new Object[0]);
        }
    }

    public final void zza(zzflu zzfluVar) {
        this.zzd = null;
        zzc();
    }

    public final void zzb(zzflu zzfluVar) {
        zzfluVar.zzb(this);
        this.zzc.add(zzfluVar);
        if (this.zzd == null) {
            zzc();
        }
    }
}
