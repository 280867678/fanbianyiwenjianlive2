package com.google.android.gms.tasks;

final class zzj implements Runnable {
    private /* synthetic */ Task zzkua;
    private /* synthetic */ zzi zzkui;

    zzj(zzi zzi, Task task) {
        this.zzkui = zzi;
        this.zzkua = task;
    }

    public final void run() {
        synchronized (zzi.zza(this.zzkui)) {
            if (zzi.zzb(this.zzkui) != null) {
                zzi.zzb(this.zzkui).onSuccess(this.zzkua.getResult());
            }
        }
    }
}
