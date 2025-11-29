package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.lk */
/* loaded from: classes.dex */
public final class C3756lk implements AbstractC3753lh {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22465a;

    /* renamed from: b */
    private static final AbstractC3476bm<Boolean> f22466b;

    /* renamed from: c */
    private static final AbstractC3476bm<Boolean> f22467c;

    @Override // com.google.android.gms.internal.measurement.AbstractC3753lh
    /* renamed from: a */
    public final boolean mo19912a() {
        return f22465a.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3753lh
    /* renamed from: b */
    public final boolean mo19911b() {
        return f22466b.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3753lh
    /* renamed from: c */
    public final boolean mo19910c() {
        return f22467c.m20726c().booleanValue();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22465a = bsVar.m20718a("measurement.service.sessions.remove_disabled_session_number", true);
        f22466b = bsVar.m20718a("measurement.service.sessions.session_number_enabled", true);
        f22467c = bsVar.m20718a("measurement.service.sessions.session_number_backfill_enabled", true);
    }
}
