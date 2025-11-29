package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ba */
/* loaded from: classes.dex */
public final class RunnableC3876ba implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ long f22700a;

    /* renamed from: b */
    private final /* synthetic */ C4143z f22701b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3876ba(C4143z zVar, long j) {
        this.f22701b = zVar;
        this.f22700a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22701b.m18263b(this.f22700a);
    }
}
