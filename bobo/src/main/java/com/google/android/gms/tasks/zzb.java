package com.google.android.gms.tasks;

final class zzb implements Runnable {
    private /* synthetic */ Task zzkua;
    private /* synthetic */ zza zzkub;

    zzb(zza zza, Task task) {
        this.zzkub = zza;
        this.zzkua = task;
    }

    public final void run() {
        try {
            zza.zzb(this.zzkub).setResult(zza.zza(this.zzkub).then(this.zzkua));
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                zza.zzb(this.zzkub).setException((Exception) e.getCause());
            } else {
                zza.zzb(this.zzkub).setException(e);
            }
        } catch (Exception e2) {
            zza.zzb(this.zzkub).setException(e2);
        }
    }
}
