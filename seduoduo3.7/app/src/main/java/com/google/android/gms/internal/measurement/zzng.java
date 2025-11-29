package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzng implements zznd {

    /* renamed from: a */
    public static final zzdc<Boolean> f20954a;

    /* renamed from: b */
    public static final zzdc<Boolean> f20955b;

    /* renamed from: c */
    public static final zzdc<Boolean> f20956c;

    static {
        zzdl zzdlVar = new zzdl(zzdd.m23917a("com.google.android.gms.measurement"));
        f20954a = zzdlVar.m23908a("measurement.client.sessions.check_on_reset_and_enable2", true);
        f20955b = zzdlVar.m23908a("measurement.client.sessions.check_on_startup", true);
        f20956c = zzdlVar.m23908a("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    /* renamed from: b */
    public final boolean mo22953b() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zznd
    /* renamed from: l */
    public final boolean mo22952l() {
        return f20954a.m23919c().booleanValue();
    }
}
