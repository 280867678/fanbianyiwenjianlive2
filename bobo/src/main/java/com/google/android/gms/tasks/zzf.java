package com.google.android.gms.tasks;

final class zzf implements Runnable {
    private /* synthetic */ Task zzkua;
    private /* synthetic */ zze zzkue;

    zzf(zze zze, Task task) {
        this.zzkue = zze;
        this.zzkua = task;
    }

    public final void run() {
        synchronized (zze.zza(this.zzkue)) {
            if (zze.zzb(this.zzkue) != null) {
                zze.zzb(this.zzkue).onComplete(this.zzkua);
            }
        }
    }
}
