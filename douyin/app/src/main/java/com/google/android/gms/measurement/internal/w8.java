package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class w8 implements Runnable {
    private final /* synthetic */ long o0;
    private final /* synthetic */ t8 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w8(t8 t8Var, long j) {
        this.p0 = t8Var;
        this.o0 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p0.a(this.o0);
    }
}
