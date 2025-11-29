package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public final class zzf implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Task f22071a;

    /* renamed from: b */
    public final /* synthetic */ zze f22072b;

    public zzf(zze zzeVar, Task task) {
        this.f22072b = zzeVar;
        this.f22071a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzu zzuVar;
        zzu zzuVar2;
        zzu zzuVar3;
        Continuation continuation;
        try {
            continuation = this.f22072b.f22069b;
            Task task = (Task) continuation.mo16221a(this.f22071a);
            if (task == null) {
                this.f22072b.mo21859a(new NullPointerException("Continuation returned null"));
                return;
            }
            task.mo21845a(TaskExecutors.f22050b, (OnSuccessListener) this.f22072b);
            task.mo21846a(TaskExecutors.f22050b, (OnFailureListener) this.f22072b);
            task.mo21847a(TaskExecutors.f22050b, (OnCanceledListener) this.f22072b);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                zzuVar2 = this.f22072b.f22070c;
                zzuVar2.m21850a((Exception) e.getCause());
                return;
            }
            zzuVar = this.f22072b.f22070c;
            zzuVar.m21850a((Exception) e);
        } catch (Exception e2) {
            zzuVar3 = this.f22072b.f22070c;
            zzuVar3.m21850a(e2);
        }
    }
}
