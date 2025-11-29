package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.kg */
/* loaded from: classes.dex */
public final class C3362kg implements AbstractC3363kh {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20393a;

    /* renamed from: b */
    private static final AbstractC3113bm<Boolean> f20394b;

    /* renamed from: c */
    private static final AbstractC3113bm<Boolean> f20395c;

    @Override // com.google.android.gms.internal.measurement.AbstractC3363kh
    /* renamed from: a */
    public final boolean mo17379a() {
        return f20393a.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3363kh
    /* renamed from: b */
    public final boolean mo17378b() {
        return f20394b.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3363kh
    /* renamed from: c */
    public final boolean mo17377c() {
        return f20395c.m18141c().booleanValue();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20393a = bsVar.m18133a("measurement.lifecycle.app_backgrounded_engagement", false);
        f20394b = bsVar.m18133a("measurement.lifecycle.app_backgrounded_tracking", false);
        f20395c = bsVar.m18133a("measurement.lifecycle.app_in_background_parameter", false);
    }
}
