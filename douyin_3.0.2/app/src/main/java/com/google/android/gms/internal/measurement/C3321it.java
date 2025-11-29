package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.it */
/* loaded from: classes.dex */
public final class C3321it implements AbstractC3318iq {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20340a;

    /* renamed from: b */
    private static final AbstractC3113bm<Long> f20341b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3318iq
    /* renamed from: a */
    public final boolean mo17433a() {
        return f20340a.m18141c().booleanValue();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20340a = bsVar.m18133a("measurement.upload_dsid_enabled", false);
        f20341b = bsVar.m18135a("measurement.id.upload_dsid_enabled", 0L);
    }
}
