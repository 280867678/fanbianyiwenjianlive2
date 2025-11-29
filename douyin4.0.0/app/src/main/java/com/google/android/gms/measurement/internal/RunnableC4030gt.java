package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gt */
/* loaded from: classes.dex */
public final class RunnableC4030gt implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f23124a;

    /* renamed from: b */
    private final /* synthetic */ String f23125b;

    /* renamed from: c */
    private final /* synthetic */ String f23126c;

    /* renamed from: d */
    private final /* synthetic */ String f23127d;

    /* renamed from: e */
    private final /* synthetic */ boolean f23128e;

    /* renamed from: f */
    private final /* synthetic */ C4019gi f23129f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4030gt(C4019gi giVar, AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        this.f23129f = giVar;
        this.f23124a = atomicReference;
        this.f23125b = str;
        this.f23126c = str2;
        this.f23127d = str3;
        this.f23128e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23129f.f23060x.m18896w().m18673a(this.f23124a, this.f23125b, this.f23126c, this.f23127d, this.f23128e);
    }
}
