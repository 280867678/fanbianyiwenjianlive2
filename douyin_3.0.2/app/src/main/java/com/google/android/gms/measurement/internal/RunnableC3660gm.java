package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gm */
/* loaded from: classes.dex */
public final class RunnableC3660gm implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f21078a;

    /* renamed from: b */
    private final /* synthetic */ String f21079b;

    /* renamed from: c */
    private final /* synthetic */ Object f21080c;

    /* renamed from: d */
    private final /* synthetic */ long f21081d;

    /* renamed from: e */
    private final /* synthetic */ C3656gi f21082e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3660gm(C3656gi giVar, String str, String str2, Object obj, long j) {
        this.f21082e = giVar;
        this.f21078a = str;
        this.f21079b = str2;
        this.f21080c = obj;
        this.f21081d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21082e.m16175a(this.f21078a, this.f21079b, this.f21080c, this.f21081d);
    }
}
