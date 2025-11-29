package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ll */
/* loaded from: classes.dex */
public final class C3757ll implements AbstractC3758lm {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22468a;

    /* renamed from: b */
    private static final AbstractC3476bm<Boolean> f22469b;

    /* renamed from: c */
    private static final AbstractC3476bm<Boolean> f22470c;

    /* renamed from: d */
    private static final AbstractC3476bm<Boolean> f22471d;

    @Override // com.google.android.gms.internal.measurement.AbstractC3758lm
    /* renamed from: a */
    public final boolean mo19909a() {
        return f22468a.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3758lm
    /* renamed from: b */
    public final boolean mo19908b() {
        return f22469b.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3758lm
    /* renamed from: c */
    public final boolean mo19907c() {
        return f22470c.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3758lm
    /* renamed from: d */
    public final boolean mo19906d() {
        return f22471d.m20726c().booleanValue();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22468a = bsVar.m20718a("measurement.client.sessions.background_sessions_enabled", true);
        f22469b = bsVar.m20718a("measurement.client.sessions.immediate_start_enabled_foreground", true);
        f22470c = bsVar.m20718a("measurement.client.sessions.remove_expired_session_properties_enabled", true);
        f22471d = bsVar.m20718a("measurement.client.sessions.session_id_enabled", true);
    }
}
