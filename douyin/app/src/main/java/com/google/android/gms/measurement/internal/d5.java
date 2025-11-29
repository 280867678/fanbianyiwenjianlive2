package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class d5 implements Runnable {
    private final /* synthetic */ e6 o0;
    private final /* synthetic */ b5 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d5(b5 b5Var, e6 e6Var) {
        this.p0 = b5Var;
        this.o0 = e6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p0.a(this.o0);
        this.p0.c();
    }
}
