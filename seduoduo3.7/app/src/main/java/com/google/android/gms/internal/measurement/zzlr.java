package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzlr implements zzls {

    /* renamed from: a */
    public static final zzdc<Boolean> f20860a;

    /* renamed from: b */
    public static final zzdc<Boolean> f20861b;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20860a = zzdlVar.m23908a("measurement.androidId.delete_feature", true);
        f20861b = zzdlVar.m23908a("measurement.log_androidId_enabled", false);
    }

    @Override // com.google.android.gms.internal.measurement.zzls
    /* renamed from: b */
    public final boolean mo23085b() {
        return f20860a.m23919c().booleanValue();
    }
}
