package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public final class zzn implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Task f22090a;

    /* renamed from: b */
    public final /* synthetic */ zzm f22091b;

    public zzn(zzm zzmVar, Task task) {
        this.f22091b = zzmVar;
        this.f22090a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnSuccessListener onSuccessListener;
        OnSuccessListener onSuccessListener2;
        obj = this.f22091b.f22088b;
        synchronized (obj) {
            onSuccessListener = this.f22091b.f22089c;
            if (onSuccessListener != null) {
                onSuccessListener2 = this.f22091b.f22089c;
                onSuccessListener2.mo21858c(this.f22090a.mo21843b());
            }
        }
    }
}
