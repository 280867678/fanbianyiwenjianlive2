package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gr */
/* loaded from: classes.dex */
public final class RunnableC3665gr implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f21091a;

    /* renamed from: b */
    private final /* synthetic */ String f21092b;

    /* renamed from: c */
    private final /* synthetic */ String f21093c;

    /* renamed from: d */
    private final /* synthetic */ String f21094d;

    /* renamed from: e */
    private final /* synthetic */ C3656gi f21095e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3665gr(C3656gi giVar, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f21095e = giVar;
        this.f21091a = atomicReference;
        this.f21092b = str;
        this.f21093c = str2;
        this.f21094d = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21095e.f21034x.m16311w().m16089a(this.f21091a, this.f21092b, this.f21093c, this.f21094d);
    }
}
