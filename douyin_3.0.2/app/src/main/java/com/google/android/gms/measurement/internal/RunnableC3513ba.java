package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ba */
/* loaded from: classes.dex */
public final class RunnableC3513ba implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ long f20674a;

    /* renamed from: b */
    private final /* synthetic */ C3780z f20675b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3513ba(C3780z zVar, long j) {
        this.f20675b = zVar;
        this.f20674a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f20675b.m15677b(this.f20674a);
    }
}
