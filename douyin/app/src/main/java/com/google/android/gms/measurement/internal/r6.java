package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class r6 implements Runnable {
    private final /* synthetic */ AtomicReference o0;
    private final /* synthetic */ String p0;
    private final /* synthetic */ String q0;
    private final /* synthetic */ String r0;
    private final /* synthetic */ i6 s0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r6(i6 i6Var, AtomicReference atomicReference, String str, String str2, String str3) {
        this.s0 = i6Var;
        this.o0 = atomicReference;
        this.p0 = str;
        this.q0 = str2;
        this.r0 = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.s0.f6673a.E().a(this.o0, this.p0, this.q0, this.r0);
    }
}
