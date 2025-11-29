package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzox implements zzoy {

    /* renamed from: a */
    public static final zzdc<Boolean> f21018a;

    /* renamed from: b */
    public static final zzdc<Long> f21019b;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f21018a = zzdlVar.m23908a("measurement.service.ssaid_removal", true);
        f21019b = zzdlVar.m23910a("measurement.id.ssaid_removal", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.zzoy
    /* renamed from: b */
    public final boolean mo22887b() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzoy
    /* renamed from: l */
    public final boolean mo22886l() {
        return f21018a.m23919c().booleanValue();
    }
}
