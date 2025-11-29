package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjm implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f21837a;

    /* renamed from: b */
    public final /* synthetic */ String f21838b;

    /* renamed from: c */
    public final /* synthetic */ String f21839c;

    /* renamed from: d */
    public final /* synthetic */ String f21840d;

    /* renamed from: e */
    public final /* synthetic */ boolean f21841e;

    /* renamed from: f */
    public final /* synthetic */ zzn f21842f;

    /* renamed from: g */
    public final /* synthetic */ zziv f21843g;

    public zzjm(zziv zzivVar, AtomicReference atomicReference, String str, String str2, String str3, boolean z, zzn zznVar) {
        this.f21843g = zzivVar;
        this.f21837a = atomicReference;
        this.f21838b = str;
        this.f21839c = str2;
        this.f21840d = str3;
        this.f21841e = z;
        this.f21842f = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        synchronized (this.f21837a) {
            try {
                zzepVar = this.f21843g.f21771d;
            } catch (RemoteException e) {
                this.f21843g.mo22086h().m22576s().m22564a("(legacy) Failed to get user properties; remote exception", zzex.m22581a(this.f21838b), this.f21839c, e);
                this.f21837a.set(Collections.emptyList());
                this.f21837a.notify();
            }
            if (zzepVar == null) {
                this.f21843g.mo22086h().m22576s().m22564a("(legacy) Failed to get user properties; not connected to service", zzex.m22581a(this.f21838b), this.f21839c, this.f21840d);
                this.f21837a.set(Collections.emptyList());
                this.f21837a.notify();
                return;
            }
            if (TextUtils.isEmpty(this.f21838b)) {
                this.f21837a.set(zzepVar.mo22351a(this.f21839c, this.f21840d, this.f21841e, this.f21842f));
            } else {
                this.f21837a.set(zzepVar.mo22352a(this.f21838b, this.f21839c, this.f21840d, this.f21841e));
            }
            this.f21843g.m22230J();
            this.f21837a.notify();
        }
    }
}
