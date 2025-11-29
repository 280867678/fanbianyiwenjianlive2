package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class i8 implements Runnable {
    private final /* synthetic */ AtomicReference o0;
    private final /* synthetic */ String p0;
    private final /* synthetic */ String q0;
    private final /* synthetic */ String r0;
    private final /* synthetic */ boolean s0;
    private final /* synthetic */ zzm t0;
    private final /* synthetic */ r7 u0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i8(r7 r7Var, AtomicReference atomicReference, String str, String str2, String str3, boolean z, zzm zzmVar) {
        this.u0 = r7Var;
        this.o0 = atomicReference;
        this.p0 = str;
        this.q0 = str2;
        this.r0 = str3;
        this.s0 = z;
        this.t0 = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o3 o3Var;
        synchronized (this.o0) {
            try {
                o3Var = this.u0.f6626d;
            } catch (RemoteException e) {
                this.u0.b().u().a("Failed to get user properties", w3.a(this.p0), this.q0, e);
                this.o0.set(Collections.emptyList());
                this.o0.notify();
            }
            if (o3Var == null) {
                this.u0.b().u().a("Failed to get user properties", w3.a(this.p0), this.q0, this.r0);
                this.o0.set(Collections.emptyList());
                this.o0.notify();
                return;
            }
            if (TextUtils.isEmpty(this.p0)) {
                this.o0.set(o3Var.a(this.q0, this.r0, this.s0, this.t0));
            } else {
                this.o0.set(o3Var.a(this.p0, this.q0, this.r0, this.s0));
            }
            this.u0.J();
            this.o0.notify();
        }
    }
}
