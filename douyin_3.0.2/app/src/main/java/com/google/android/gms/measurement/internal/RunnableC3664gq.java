package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gq */
/* loaded from: classes.dex */
final class RunnableC3664gq implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3650gc f21089a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21090b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3664gq(C3656gi giVar, AbstractC3650gc gcVar) {
        this.f21090b = giVar;
        this.f21089a = gcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21090b.m16188a(this.f21089a);
    }
}
