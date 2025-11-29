package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ho */
/* loaded from: classes.dex */
public final class RunnableC4052ho implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C4051hn f23176a;

    /* renamed from: b */
    private final /* synthetic */ C4050hm f23177b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4052ho(C4050hm hmVar, C4051hn hnVar) {
        this.f23177b = hmVar;
        this.f23176a = hnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23177b.m18708a(this.f23176a, false);
        C4050hm hmVar = this.f23177b;
        hmVar.f23166a = null;
        hmVar.mo18258d().m18683a((C4051hn) null);
    }
}
