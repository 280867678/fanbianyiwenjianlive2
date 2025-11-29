package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class c7 implements Runnable {
    private final /* synthetic */ long o0;
    private final /* synthetic */ i6 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c7(i6 i6Var, long j) {
        this.p0 = i6Var;
        this.o0 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p0.k().q.a(this.o0);
        this.p0.b().B().a("Session timeout duration set", Long.valueOf(this.o0));
    }
}
