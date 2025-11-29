package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jo */
/* loaded from: classes.dex */
public final class CallableC4107jo implements Callable<String> {

    /* renamed from: a */
    private final /* synthetic */ zzm f23356a;

    /* renamed from: b */
    private final /* synthetic */ C4103jl f23357b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC4107jo(C4103jl jlVar, zzm zzmVar) {
        this.f23357b = jlVar;
        this.f23356a = zzmVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        C3988fe c = this.f23357b.m18565c(this.f23356a);
        if (c != null) {
            return c.m18867d();
        }
        this.f23357b.mo18276C_().m19021e().m19014a("App info was null when attempting to get app instance id");
        return null;
    }
}
