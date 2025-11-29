package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gx */
/* loaded from: classes.dex */
public final class RunnableC3671gx implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f21110a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21111b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3671gx(C3656gi giVar, boolean z) {
        this.f21111b = giVar;
        this.f21110a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21111b.m16150d(this.f21110a);
    }
}
