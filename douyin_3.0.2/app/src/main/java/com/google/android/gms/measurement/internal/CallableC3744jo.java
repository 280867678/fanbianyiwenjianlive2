package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jo */
/* loaded from: classes.dex */
public final class CallableC3744jo implements Callable<String> {

    /* renamed from: a */
    private final /* synthetic */ zzm f21330a;

    /* renamed from: b */
    private final /* synthetic */ C3740jl f21331b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3744jo(C3740jl jlVar, zzm zzmVar) {
        this.f21331b = jlVar;
        this.f21330a = zzmVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        C3625fe c = this.f21331b.m15980c(this.f21330a);
        if (c != null) {
            return c.m16282d();
        }
        this.f21331b.mo15690D_().m16436e().m16429a("App info was null when attempting to get app instance id");
        return null;
    }
}
