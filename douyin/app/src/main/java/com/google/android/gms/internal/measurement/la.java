package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class la implements ia {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6258a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Boolean> f6259b;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6258a = s1Var.a("measurement.personalized_ads_signals_collection_enabled", true);
        f6259b = s1Var.a("measurement.personalized_ads_property_translation_enabled", true);
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final boolean zza() {
        return f6258a.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final boolean zzb() {
        return f6259b.b().booleanValue();
    }
}
