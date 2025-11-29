package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.cb */
/* loaded from: classes.dex */
public final class RunnableC3904cb implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f22733a;

    /* renamed from: b */
    private final /* synthetic */ long f22734b;

    /* renamed from: c */
    private final /* synthetic */ C4143z f22735c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3904cb(C4143z zVar, String str, long j) {
        this.f22735c = zVar;
        this.f22733a = str;
        this.f22734b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f22735c.m18257d(this.f22733a, this.f22734b);
    }
}
