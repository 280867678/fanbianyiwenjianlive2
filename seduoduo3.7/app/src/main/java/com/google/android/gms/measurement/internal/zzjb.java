package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzmb;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f21800a;

    /* renamed from: b */
    public final /* synthetic */ zzn f21801b;

    /* renamed from: c */
    public final /* synthetic */ zziv f21802c;

    public zzjb(zziv zzivVar, AtomicReference atomicReference, zzn zznVar) {
        this.f21802c = zzivVar;
        this.f21800a = atomicReference;
        this.f21801b = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        synchronized (this.f21800a) {
            try {
            } catch (RemoteException e) {
                this.f21802c.mo22086h().m22576s().m22566a("Failed to get app instance id", e);
                this.f21800a.notify();
            }
            if (!zzmb.m23010a() || !this.f21802c.m22337l().m21929a(zzat.f21153Ra) || this.f21802c.m22338k().m22470z().m22759e()) {
                zzepVar = this.f21802c.f21771d;
                if (zzepVar == null) {
                    this.f21802c.mo22086h().m22576s().m22567a("Failed to get app instance id");
                    this.f21800a.notify();
                    return;
                }
                this.f21800a.set(zzepVar.mo22345d(this.f21801b));
                String str = (String) this.f21800a.get();
                if (str != null) {
                    this.f21802c.m22632o().m22299a(str);
                    this.f21802c.m22338k().f21440m.m22454a(str);
                }
                this.f21802c.m22230J();
                this.f21800a.notify();
                return;
            }
            this.f21802c.mo22086h().m22571x().m22567a("Analytics storage consent denied; will not get app instance id");
            this.f21802c.m22632o().m22299a((String) null);
            this.f21802c.m22338k().f21440m.m22454a(null);
            this.f21800a.set(null);
            this.f21800a.notify();
        }
    }
}
