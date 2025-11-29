package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class a1 implements Runnable {
    private final /* synthetic */ long o0;
    private final /* synthetic */ z p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a1(z zVar, long j) {
        this.p0 = zVar;
        this.o0 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p0.b(this.o0);
    }
}
