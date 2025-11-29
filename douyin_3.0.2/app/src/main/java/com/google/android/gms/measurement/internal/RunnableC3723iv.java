package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.iv */
/* loaded from: classes.dex */
final class RunnableC3723iv implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ long f21263a;

    /* renamed from: b */
    private final /* synthetic */ C3721it f21264b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3723iv(C3721it itVar, long j) {
        this.f21264b = itVar;
        this.f21263a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21264b.m16051b(this.f21263a);
    }
}
