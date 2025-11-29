package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ho */
/* loaded from: classes.dex */
public final class RunnableC3689ho implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C3688hn f21150a;

    /* renamed from: b */
    private final /* synthetic */ C3687hm f21151b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3689ho(C3687hm hmVar, C3688hn hnVar) {
        this.f21151b = hmVar;
        this.f21150a = hnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21151b.m16123a(this.f21150a, false);
        C3687hm hmVar = this.f21151b;
        hmVar.f21140a = null;
        hmVar.mo15672d().m16098a((C3688hn) null);
    }
}
