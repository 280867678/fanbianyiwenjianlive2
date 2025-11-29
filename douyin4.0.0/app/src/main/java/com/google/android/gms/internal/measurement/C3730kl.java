package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.kl */
/* loaded from: classes.dex */
public final class C3730kl implements AbstractC3727ki {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22426a;

    /* renamed from: b */
    private static final AbstractC3476bm<Boolean> f22427b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3727ki
    /* renamed from: a */
    public final boolean mo19958a() {
        return f22426a.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3727ki
    /* renamed from: b */
    public final boolean mo19957b() {
        return f22427b.m20726c().booleanValue();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22426a = bsVar.m20718a("measurement.personalized_ads_signals_collection_enabled", true);
        f22427b = bsVar.m20718a("measurement.personalized_ads_property_translation_enabled", true);
    }
}
