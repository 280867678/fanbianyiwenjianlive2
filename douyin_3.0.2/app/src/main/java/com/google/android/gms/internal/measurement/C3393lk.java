package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.lk */
/* loaded from: classes.dex */
public final class C3393lk implements AbstractC3390lh {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20439a;

    /* renamed from: b */
    private static final AbstractC3113bm<Boolean> f20440b;

    /* renamed from: c */
    private static final AbstractC3113bm<Boolean> f20441c;

    @Override // com.google.android.gms.internal.measurement.AbstractC3390lh
    /* renamed from: a */
    public final boolean mo17327a() {
        return f20439a.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3390lh
    /* renamed from: b */
    public final boolean mo17326b() {
        return f20440b.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3390lh
    /* renamed from: c */
    public final boolean mo17325c() {
        return f20441c.m18141c().booleanValue();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20439a = bsVar.m18133a("measurement.service.sessions.remove_disabled_session_number", true);
        f20440b = bsVar.m18133a("measurement.service.sessions.session_number_enabled", true);
        f20441c = bsVar.m18133a("measurement.service.sessions.session_number_backfill_enabled", true);
    }
}
