package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class k9 implements Runnable {
    private final /* synthetic */ q9 o0;
    private final /* synthetic */ l9 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k9(l9 l9Var, q9 q9Var) {
        this.p0 = l9Var;
        this.o0 = q9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p0.a(this.o0);
        this.p0.c();
    }
}
