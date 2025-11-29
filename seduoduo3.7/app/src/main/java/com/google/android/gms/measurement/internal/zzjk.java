package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjk implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f21825a;

    /* renamed from: b */
    public final /* synthetic */ String f21826b;

    /* renamed from: c */
    public final /* synthetic */ String f21827c;

    /* renamed from: d */
    public final /* synthetic */ String f21828d;

    /* renamed from: e */
    public final /* synthetic */ zzn f21829e;

    /* renamed from: f */
    public final /* synthetic */ zziv f21830f;

    public zzjk(zziv zzivVar, AtomicReference atomicReference, String str, String str2, String str3, zzn zznVar) {
        this.f21830f = zzivVar;
        this.f21825a = atomicReference;
        this.f21826b = str;
        this.f21827c = str2;
        this.f21828d = str3;
        this.f21829e = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        synchronized (this.f21825a) {
            try {
                zzepVar = this.f21830f.f21771d;
            } catch (RemoteException e) {
                this.f21830f.mo22086h().m22576s().m22564a("(legacy) Failed to get conditional properties; remote exception", zzex.m22581a(this.f21826b), this.f21827c, e);
                this.f21825a.set(Collections.emptyList());
                this.f21825a.notify();
            }
            if (zzepVar == null) {
                this.f21830f.mo22086h().m22576s().m22564a("(legacy) Failed to get conditional properties; not connected to service", zzex.m22581a(this.f21826b), this.f21827c, this.f21828d);
                this.f21825a.set(Collections.emptyList());
                this.f21825a.notify();
                return;
            }
            if (TextUtils.isEmpty(this.f21826b)) {
                this.f21825a.set(zzepVar.mo22354a(this.f21827c, this.f21828d, this.f21829e));
            } else {
                this.f21825a.set(zzepVar.mo22353a(this.f21826b, this.f21827c, this.f21828d));
            }
            this.f21830f.m22230J();
            this.f21825a.notify();
        }
    }
}
