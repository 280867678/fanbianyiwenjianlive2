package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.iw */
/* loaded from: classes.dex */
public final class RunnableC3724iw implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ long f21265a;

    /* renamed from: b */
    private final /* synthetic */ C3721it f21266b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3724iw(C3721it itVar, long j) {
        this.f21266b = itVar;
        this.f21265a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21266b.m16055a(this.f21265a);
    }
}
