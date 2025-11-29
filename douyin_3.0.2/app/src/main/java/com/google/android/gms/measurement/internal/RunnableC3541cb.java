package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.cb */
/* loaded from: classes.dex */
public final class RunnableC3541cb implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f20707a;

    /* renamed from: b */
    private final /* synthetic */ long f20708b;

    /* renamed from: c */
    private final /* synthetic */ C3780z f20709c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3541cb(C3780z zVar, String str, long j) {
        this.f20709c = zVar;
        this.f20707a = str;
        this.f20708b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f20709c.m15671d(this.f20707a, this.f20708b);
    }
}
