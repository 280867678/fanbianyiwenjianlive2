package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public final class zzh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzg f22076a;

    public zzh(zzg zzgVar) {
        this.f22076a = zzgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        OnCanceledListener onCanceledListener;
        OnCanceledListener onCanceledListener2;
        obj = this.f22076a.f22074b;
        synchronized (obj) {
            onCanceledListener = this.f22076a.f22075c;
            if (onCanceledListener != null) {
                onCanceledListener2 = this.f22076a.f22075c;
                onCanceledListener2.mo21861a();
            }
        }
    }
}
