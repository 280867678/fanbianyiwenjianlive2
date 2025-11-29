package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gm */
/* loaded from: classes.dex */
public final class RunnableC4023gm implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f23104a;

    /* renamed from: b */
    private final /* synthetic */ String f23105b;

    /* renamed from: c */
    private final /* synthetic */ Object f23106c;

    /* renamed from: d */
    private final /* synthetic */ long f23107d;

    /* renamed from: e */
    private final /* synthetic */ C4019gi f23108e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4023gm(C4019gi giVar, String str, String str2, Object obj, long j) {
        this.f23108e = giVar;
        this.f23104a = str;
        this.f23105b = str2;
        this.f23106c = obj;
        this.f23107d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23108e.m18760a(this.f23104a, this.f23105b, this.f23106c, this.f23107d);
    }
}
