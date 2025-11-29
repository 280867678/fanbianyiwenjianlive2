package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zznz implements zzoa {

    /* renamed from: a */
    public static final zzdc<Boolean> f20980a;

    /* renamed from: b */
    public static final zzdc<Boolean> f20981b;

    /* renamed from: c */
    public static final zzdc<Boolean> f20982c;

    /* renamed from: d */
    public static final zzdc<Boolean> f20983d;

    /* renamed from: e */
    public static final zzdc<Long> f20984e;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20980a = zzdlVar.m23908a("measurement.sdk.collection.enable_extend_user_property_size", true);
        f20981b = zzdlVar.m23908a("measurement.sdk.collection.last_deep_link_referrer2", true);
        f20982c = zzdlVar.m23908a("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        f20983d = zzdlVar.m23908a("measurement.sdk.collection.last_gclid_from_referrer2", false);
        f20984e = zzdlVar.m23910a("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zzoa
    /* renamed from: b */
    public final boolean mo22923b() {
        return f20980a.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzoa
    /* renamed from: l */
    public final boolean mo22922l() {
        return f20981b.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzoa
    /* renamed from: m */
    public final boolean mo22921m() {
        return f20982c.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzoa
    /* renamed from: n */
    public final boolean mo22920n() {
        return f20983d.m23919c().booleanValue();
    }
}
