package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzmi implements zzmf {

    /* renamed from: a */
    public static final zzdc<Boolean> f20918a;

    /* renamed from: b */
    public static final zzdc<Boolean> f20919b;

    /* renamed from: c */
    public static final zzdc<Boolean> f20920c;

    /* renamed from: d */
    public static final zzdc<Long> f20921d;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20918a = zzdlVar.m23908a("measurement.sdk.dynamite.allow_remote_dynamite2", false);
        f20919b = zzdlVar.m23908a("measurement.collection.init_params_control_enabled", true);
        f20920c = zzdlVar.m23908a("measurement.sdk.dynamite.use_dynamite3", true);
        f20921d = zzdlVar.m23910a("measurement.id.sdk.dynamite.use_dynamite", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zzmf
    /* renamed from: b */
    public final boolean mo22991b() {
        return f20918a.m23919c().booleanValue();
    }
}
