package com.google.android.gms.tasks;

final class zzd implements Runnable {
    private /* synthetic */ Task zzkua;
    private /* synthetic */ zzc zzkuc;

    zzd(zzc zzc, Task task) {
        this.zzkuc = zzc;
        this.zzkua = task;
    }

    public final void run() {
        try {
            Task task = (Task) zzc.zza(this.zzkuc).then(this.zzkua);
            if (task == null) {
                this.zzkuc.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            task.addOnSuccessListener(TaskExecutors.zzkum, this.zzkuc);
            task.addOnFailureListener(TaskExecutors.zzkum, this.zzkuc);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                zzc.zzb(this.zzkuc).setException((Exception) e.getCause());
            } else {
                zzc.zzb(this.zzkuc).setException(e);
            }
        } catch (Exception e2) {
            zzc.zzb(this.zzkuc).setException(e2);
        }
    }
}
