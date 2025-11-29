package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.iw */
/* loaded from: classes.dex */
public final class RunnableC4087iw implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ long f23291a;

    /* renamed from: b */
    private final /* synthetic */ C4084it f23292b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4087iw(C4084it itVar, long j) {
        this.f23292b = itVar;
        this.f23291a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23292b.m18640a(this.f23291a);
    }
}
