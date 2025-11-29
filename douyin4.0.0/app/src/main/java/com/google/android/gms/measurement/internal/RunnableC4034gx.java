package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gx */
/* loaded from: classes.dex */
public final class RunnableC4034gx implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f23136a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23137b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4034gx(C4019gi giVar, boolean z) {
        this.f23137b = giVar;
        this.f23136a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23137b.m18735d(this.f23136a);
    }
}
