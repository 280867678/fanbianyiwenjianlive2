package com.google.android.gms.internal;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

public final class zzn extends Thread {
    private final BlockingQueue<zzr<?>> zzaa;
    private final zzm zzab;
    private final zzb zzj;
    private final zzz zzk;
    private volatile boolean zzl = false;

    public zzn(BlockingQueue<zzr<?>> blockingQueue, zzm zzm, zzb zzb, zzz zzz) {
        this.zzaa = blockingQueue;
        this.zzab = zzm;
        this.zzj = zzb;
        this.zzk = zzz;
    }

    public final void quit() {
        this.zzl = true;
        interrupt();
    }

    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                zzr<?> take = this.zzaa.take();
                try {
                    take.zzb("network-queue-take");
                    TrafficStats.setThreadStatsTag(take.zzd());
                    zzp zzc = this.zzab.zzc(take);
                    take.zzb("network-http-complete");
                    if (!zzc.zzad || !take.zzk()) {
                        zzw<?> zza = take.zza(zzc);
                        take.zzb("network-parse-complete");
                        if (take.zzg() && zza.zzbh != null) {
                            this.zzj.zza(take.getUrl(), zza.zzbh);
                            take.zzb("network-cache-written");
                        }
                        take.zzj();
                        this.zzk.zzb(take, zza);
                        take.zza(zza);
                    } else {
                        take.zzc("not-modified");
                        take.zzl();
                    }
                } catch (zzad e) {
                    e.zza(SystemClock.elapsedRealtime() - elapsedRealtime);
                    this.zzk.zza(take, e);
                    take.zzl();
                } catch (Exception e2) {
                    zzae.zza(e2, "Unhandled exception %s", e2.toString());
                    zzad zzad = new zzad(e2);
                    zzad.zza(SystemClock.elapsedRealtime() - elapsedRealtime);
                    this.zzk.zza(take, zzad);
                    take.zzl();
                }
            } catch (InterruptedException unused) {
                if (this.zzl) {
                    return;
                }
            }
        }
    }
}
