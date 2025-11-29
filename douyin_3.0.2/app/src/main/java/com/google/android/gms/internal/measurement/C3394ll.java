package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ll */
/* loaded from: classes.dex */
public final class C3394ll implements AbstractC3395lm {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20442a;

    /* renamed from: b */
    private static final AbstractC3113bm<Boolean> f20443b;

    /* renamed from: c */
    private static final AbstractC3113bm<Boolean> f20444c;

    /* renamed from: d */
    private static final AbstractC3113bm<Boolean> f20445d;

    @Override // com.google.android.gms.internal.measurement.AbstractC3395lm
    /* renamed from: a */
    public final boolean mo17324a() {
        return f20442a.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3395lm
    /* renamed from: b */
    public final boolean mo17323b() {
        return f20443b.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3395lm
    /* renamed from: c */
    public final boolean mo17322c() {
        return f20444c.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3395lm
    /* renamed from: d */
    public final boolean mo17321d() {
        return f20445d.m18141c().booleanValue();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20442a = bsVar.m18133a("measurement.client.sessions.background_sessions_enabled", true);
        f20443b = bsVar.m18133a("measurement.client.sessions.immediate_start_enabled_foreground", true);
        f20444c = bsVar.m18133a("measurement.client.sessions.remove_expired_session_properties_enabled", true);
        f20445d = bsVar.m18133a("measurement.client.sessions.session_id_enabled", true);
    }
}
