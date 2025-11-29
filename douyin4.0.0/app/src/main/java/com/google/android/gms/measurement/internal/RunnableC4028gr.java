package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gr */
/* loaded from: classes.dex */
public final class RunnableC4028gr implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f23117a;

    /* renamed from: b */
    private final /* synthetic */ String f23118b;

    /* renamed from: c */
    private final /* synthetic */ String f23119c;

    /* renamed from: d */
    private final /* synthetic */ String f23120d;

    /* renamed from: e */
    private final /* synthetic */ C4019gi f23121e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4028gr(C4019gi giVar, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f23121e = giVar;
        this.f23117a = atomicReference;
        this.f23118b = str;
        this.f23119c = str2;
        this.f23120d = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23121e.f23060x.m18896w().m18674a(this.f23117a, this.f23118b, this.f23119c, this.f23120d);
    }
}
