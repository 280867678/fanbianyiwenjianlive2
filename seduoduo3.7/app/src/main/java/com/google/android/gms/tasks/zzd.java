package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public final class zzd implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Task f22066a;

    /* renamed from: b */
    public final /* synthetic */ zzc f22067b;

    public zzd(zzc zzcVar, Task task) {
        this.f22067b = zzcVar;
        this.f22066a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzu zzuVar;
        zzu zzuVar2;
        zzu zzuVar3;
        Continuation continuation;
        zzu zzuVar4;
        zzu zzuVar5;
        if (this.f22066a.mo21839c()) {
            zzuVar5 = this.f22067b.f22065c;
            zzuVar5.m21836f();
            return;
        }
        try {
            continuation = this.f22067b.f22064b;
            Object a = continuation.mo16221a(this.f22066a);
            zzuVar4 = this.f22067b.f22065c;
            zzuVar4.m21849a((zzu) a);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                zzuVar2 = this.f22067b.f22065c;
                zzuVar2.m21850a((Exception) e.getCause());
                return;
            }
            zzuVar = this.f22067b.f22065c;
            zzuVar.m21850a((Exception) e);
        } catch (Exception e2) {
            zzuVar3 = this.f22067b.f22065c;
            zzuVar3.m21850a(e2);
        }
    }
}
