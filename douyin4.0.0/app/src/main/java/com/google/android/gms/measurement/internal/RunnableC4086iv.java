package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.iv */
/* loaded from: classes.dex */
final class RunnableC4086iv implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ long f23289a;

    /* renamed from: b */
    private final /* synthetic */ C4084it f23290b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4086iv(C4084it itVar, long j) {
        this.f23290b = itVar;
        this.f23289a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23290b.m18636b(this.f23289a);
    }
}
