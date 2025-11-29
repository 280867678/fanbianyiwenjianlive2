package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzof implements zzog {

    /* renamed from: a */
    public static final zzdc<Boolean> f20994a;

    /* renamed from: b */
    public static final zzdc<Boolean> f20995b;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20994a = zzdlVar.m23908a("measurement.sdk.screen.manual_screen_view_logging", true);
        f20995b = zzdlVar.m23908a("measurement.sdk.screen.disabling_automatic_reporting", true);
    }

    @Override // com.google.android.gms.internal.measurement.zzog
    /* renamed from: b */
    public final boolean mo22910b() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzog
    /* renamed from: l */
    public final boolean mo22909l() {
        return f20994a.m23919c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzog
    /* renamed from: m */
    public final boolean mo22908m() {
        return f20995b.m23919c().booleanValue();
    }
}
