package com.google.android.gms.internal;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

public final class zzd extends Thread {
    private static final boolean DEBUG = zzae.DEBUG;
    private final BlockingQueue<zzr<?>> zzh;
    private final BlockingQueue<zzr<?>> zzi;
    private final zzb zzj;
    private final zzz zzk;
    private volatile boolean zzl = false;
    private final zzf zzm;

    public zzd(BlockingQueue<zzr<?>> blockingQueue, BlockingQueue<zzr<?>> blockingQueue2, zzb zzb, zzz zzz) {
        this.zzh = blockingQueue;
        this.zzi = blockingQueue2;
        this.zzj = zzb;
        this.zzk = zzz;
        this.zzm = new zzf(this);
    }

    public final void quit() {
        this.zzl = true;
        interrupt();
    }

    public final void run() {
        zzz zzz;
        BlockingQueue<zzr<?>> blockingQueue;
        if (DEBUG) {
            zzae.zza("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.zzj.initialize();
        while (true) {
            try {
                zzr<?> take = this.zzh.take();
                take.zzb("cache-queue-take");
                zzc zza = this.zzj.zza(take.getUrl());
                if (zza == null) {
                    take.zzb("cache-miss");
                    if (!(this.zzm.zzb(take))) {
                        blockingQueue = this.zzi;
                    }
                } else if (zza.zza()) {
                    take.zzb("cache-hit-expired");
                    take.zza(zza);
                    if (!(this.zzm.zzb(take))) {
                        blockingQueue = this.zzi;
                    }
                } else {
                    take.zzb("cache-hit");
                    zzw<?> zza2 = take.zza(new zzp(zza.data, zza.zzf));
                    take.zzb("cache-hit-parsed");
                    if (!(zza.zze < System.currentTimeMillis())) {
                        zzz = this.zzk;
                    } else {
                        take.zzb("cache-hit-refresh-needed");
                        take.zza(zza);
                        zza2.zzbj = true;
                        if (!(this.zzm.zzb(take))) {
                            this.zzk.zza(take, zza2, new zze(this, take));
                        } else {
                            zzz = this.zzk;
                        }
                    }
                    zzz.zzb(take, zza2);
                }
                blockingQueue.put(take);
            } catch (InterruptedException unused) {
                if (this.zzl) {
                    return;
                }
            }
        }
    }
}
