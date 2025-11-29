package com.google.android.gms.tasks;

final class zzh implements Runnable {
    private /* synthetic */ Task zzkua;
    private /* synthetic */ zzg zzkug;

    zzh(zzg zzg, Task task) {
        this.zzkug = zzg;
        this.zzkua = task;
    }

    public final void run() {
        synchronized (zzg.zza(this.zzkug)) {
            if (zzg.zzb(this.zzkug) != null) {
                zzg.zzb(this.zzkug).onFailure(this.zzkua.getException());
            }
        }
    }
}
