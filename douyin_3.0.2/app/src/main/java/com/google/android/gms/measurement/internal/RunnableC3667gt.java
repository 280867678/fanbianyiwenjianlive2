package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gt */
/* loaded from: classes.dex */
public final class RunnableC3667gt implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f21098a;

    /* renamed from: b */
    private final /* synthetic */ String f21099b;

    /* renamed from: c */
    private final /* synthetic */ String f21100c;

    /* renamed from: d */
    private final /* synthetic */ String f21101d;

    /* renamed from: e */
    private final /* synthetic */ boolean f21102e;

    /* renamed from: f */
    private final /* synthetic */ C3656gi f21103f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3667gt(C3656gi giVar, AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        this.f21103f = giVar;
        this.f21098a = atomicReference;
        this.f21099b = str;
        this.f21100c = str2;
        this.f21101d = str3;
        this.f21102e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21103f.f21034x.m16311w().m16088a(this.f21098a, this.f21099b, this.f21100c, this.f21101d, this.f21102e);
    }
}
