package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.kl */
/* loaded from: classes.dex */
public final class C3367kl implements AbstractC3364ki {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20400a;

    /* renamed from: b */
    private static final AbstractC3113bm<Boolean> f20401b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3364ki
    /* renamed from: a */
    public final boolean mo17373a() {
        return f20400a.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3364ki
    /* renamed from: b */
    public final boolean mo17372b() {
        return f20401b.m18141c().booleanValue();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20400a = bsVar.m18133a("measurement.personalized_ads_signals_collection_enabled", true);
        f20401b = bsVar.m18133a("measurement.personalized_ads_property_translation_enabled", true);
    }
}
