package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzmv implements zzmw {

    /* renamed from: a */
    public static final zzdc<Boolean> f20942a;

    /* renamed from: b */
    public static final zzdc<Long> f20943b;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20942a = zzdlVar.m23908a("measurement.sdk.referrer.delayed_install_referrer_api", false);
        f20943b = zzdlVar.m23910a("measurement.id.sdk.referrer.delayed_install_referrer_api", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zzmw
    /* renamed from: b */
    public final boolean mo22967b() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzmw
    /* renamed from: l */
    public final boolean mo22966l() {
        return f20942a.m23919c().booleanValue();
    }
}
