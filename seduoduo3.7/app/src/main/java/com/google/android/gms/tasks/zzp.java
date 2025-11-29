package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class zzp implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Task f22095a;

    /* renamed from: b */
    public final /* synthetic */ zzo f22096b;

    public zzp(zzo zzoVar, Task task) {
        this.f22096b = zzoVar;
        this.f22095a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SuccessContinuation successContinuation;
        try {
            successContinuation = this.f22096b.f22093b;
            Task a = successContinuation.mo15680a(this.f22095a.mo21843b());
            if (a == null) {
                this.f22096b.mo21859a(new NullPointerException("Continuation returned null"));
                return;
            }
            a.mo21845a(TaskExecutors.f22050b, (OnSuccessListener) this.f22096b);
            a.mo21846a(TaskExecutors.f22050b, (OnFailureListener) this.f22096b);
            a.mo21847a(TaskExecutors.f22050b, (OnCanceledListener) this.f22096b);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                this.f22096b.mo21859a((Exception) e.getCause());
            } else {
                this.f22096b.mo21859a(e);
            }
        } catch (CancellationException unused) {
            this.f22096b.mo21861a();
        } catch (Exception e2) {
            this.f22096b.mo21859a(e2);
        }
    }
}
