package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zziz implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f21789a;

    /* renamed from: b */
    public final /* synthetic */ zzn f21790b;

    /* renamed from: c */
    public final /* synthetic */ boolean f21791c;

    /* renamed from: d */
    public final /* synthetic */ zziv f21792d;

    public zziz(zziv zzivVar, AtomicReference atomicReference, zzn zznVar, boolean z) {
        this.f21792d = zzivVar;
        this.f21789a = atomicReference;
        this.f21790b = zznVar;
        this.f21791c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        synchronized (this.f21789a) {
            try {
                zzepVar = this.f21792d.f21771d;
            } catch (RemoteException e) {
                this.f21792d.mo22086h().m22576s().m22566a("Failed to get all user properties; remote exception", e);
                this.f21789a.notify();
            }
            if (zzepVar == null) {
                this.f21792d.mo22086h().m22576s().m22567a("Failed to get all user properties; not connected to service");
                this.f21789a.notify();
                return;
            }
            this.f21789a.set(zzepVar.mo22358a(this.f21790b, this.f21791c));
            this.f21792d.m22230J();
            this.f21789a.notify();
        }
    }
}
