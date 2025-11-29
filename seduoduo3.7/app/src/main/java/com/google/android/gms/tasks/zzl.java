package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public final class zzl implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Task f22085a;

    /* renamed from: b */
    public final /* synthetic */ zzk f22086b;

    public zzl(zzk zzkVar, Task task) {
        this.f22086b = zzkVar;
        this.f22085a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnFailureListener onFailureListener;
        OnFailureListener onFailureListener2;
        obj = this.f22086b.f22083b;
        synchronized (obj) {
            onFailureListener = this.f22086b.f22084c;
            if (onFailureListener != null) {
                onFailureListener2 = this.f22086b.f22084c;
                onFailureListener2.mo21859a(this.f22085a.mo21853a());
            }
        }
    }
}
