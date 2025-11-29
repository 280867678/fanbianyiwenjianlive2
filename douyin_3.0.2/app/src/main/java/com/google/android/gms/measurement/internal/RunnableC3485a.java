package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.a */
/* loaded from: classes.dex */
public final class RunnableC3485a implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f20644a;

    /* renamed from: b */
    private final /* synthetic */ long f20645b;

    /* renamed from: c */
    private final /* synthetic */ C3780z f20646c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3485a(C3780z zVar, String str, long j) {
        this.f20646c = zVar;
        this.f20644a = str;
        this.f20645b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f20646c.m15673c(this.f20644a, this.f20645b);
    }
}
