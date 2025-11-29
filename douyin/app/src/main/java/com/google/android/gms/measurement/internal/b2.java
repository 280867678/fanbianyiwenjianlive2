package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class b2 implements Runnable {
    private final /* synthetic */ String o0;
    private final /* synthetic */ long p0;
    private final /* synthetic */ z q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b2(z zVar, String str, long j) {
        this.q0 = zVar;
        this.o0 = str;
        this.p0 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.q0.d(this.o0, this.p0);
    }
}
