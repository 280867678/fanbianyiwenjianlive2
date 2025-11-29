package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.a */
/* loaded from: classes.dex */
public final class RunnableC3848a implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f22670a;

    /* renamed from: b */
    private final /* synthetic */ long f22671b;

    /* renamed from: c */
    private final /* synthetic */ C4143z f22672c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3848a(C4143z zVar, String str, long j) {
        this.f22672c = zVar;
        this.f22670a = str;
        this.f22671b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22672c.m18259c(this.f22670a, this.f22671b);
    }
}
