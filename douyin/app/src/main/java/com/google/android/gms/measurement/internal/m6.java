package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class m6 implements Runnable {
    private final /* synthetic */ String o0;
    private final /* synthetic */ String p0;
    private final /* synthetic */ Object q0;
    private final /* synthetic */ long r0;
    private final /* synthetic */ i6 s0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m6(i6 i6Var, String str, String str2, Object obj, long j) {
        this.s0 = i6Var;
        this.o0 = str;
        this.p0 = str2;
        this.q0 = obj;
        this.r0 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.s0.a(this.o0, this.p0, this.q0, this.r0);
    }
}
