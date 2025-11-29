package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gq */
/* loaded from: classes.dex */
final class RunnableC4027gq implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC4013gc f23115a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23116b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4027gq(C4019gi giVar, AbstractC4013gc gcVar) {
        this.f23116b = giVar;
        this.f23115a = gcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23116b.m18773a(this.f23115a);
    }
}
