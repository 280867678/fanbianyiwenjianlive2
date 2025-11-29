package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public final class zzj implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Task f22080a;

    /* renamed from: b */
    public final /* synthetic */ zzi f22081b;

    public zzj(zzi zziVar, Task task) {
        this.f22081b = zziVar;
        this.f22080a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnCompleteListener onCompleteListener;
        OnCompleteListener onCompleteListener2;
        obj = this.f22081b.f22078b;
        synchronized (obj) {
            onCompleteListener = this.f22081b.f22079c;
            if (onCompleteListener != null) {
                onCompleteListener2 = this.f22081b.f22079c;
                onCompleteListener2.mo15603a(this.f22080a);
            }
        }
    }
}
