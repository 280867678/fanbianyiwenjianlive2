package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fd */
/* loaded from: classes.dex */
public final class RunnableC3624fd implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C3652ge f20948a;

    /* renamed from: b */
    private final /* synthetic */ C3622fb f20949b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3624fd(C3622fb fbVar, C3652ge geVar) {
        this.f20949b = fbVar;
        this.f20948a = geVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f20949b.m16332a(this.f20948a);
        this.f20949b.m16339a();
    }
}
