package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fk */
/* loaded from: classes.dex */
final class CallableC3631fk implements Callable<List<zzv>> {

    /* renamed from: a */
    private final /* synthetic */ zzm f20995a;

    /* renamed from: b */
    private final /* synthetic */ String f20996b;

    /* renamed from: c */
    private final /* synthetic */ String f20997c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3628fh f20998d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3631fk(BinderC3628fh fhVar, zzm zzmVar, String str, String str2) {
        this.f20998d = fhVar;
        this.f20995a = zzmVar;
        this.f20996b = str;
        this.f20997c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzv> call() throws Exception {
        C3740jl jlVar;
        C3740jl jlVar2;
        jlVar = this.f20998d.f20986a;
        jlVar.m15969o();
        jlVar2 = this.f20998d.f20986a;
        return jlVar2.m15977e().m16522b(this.f20995a.f21520a, this.f20996b, this.f20997c);
    }
}
