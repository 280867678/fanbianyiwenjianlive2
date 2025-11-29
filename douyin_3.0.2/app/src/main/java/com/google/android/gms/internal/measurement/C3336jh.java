package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.jh */
/* loaded from: classes.dex */
public final class C3336jh implements AbstractC3337ji {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20361a;

    /* renamed from: b */
    private static final AbstractC3113bm<Long> f20362b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3337ji
    /* renamed from: a */
    public final boolean mo17416a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3337ji
    /* renamed from: b */
    public final boolean mo17415b() {
        return f20361a.m18141c().booleanValue();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20361a = bsVar.m18133a("measurement.service.fix_gmp_version", false);
        f20362b = bsVar.m18135a("measurement.id.service.fix_gmp_version", 0L);
    }
}
