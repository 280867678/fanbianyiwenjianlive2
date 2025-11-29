package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.iu */
/* loaded from: classes.dex */
public final class C3322iu implements AbstractC3323iv {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20342a;

    /* renamed from: b */
    private static final AbstractC3113bm<Boolean> f20343b;

    /* renamed from: c */
    private static final AbstractC3113bm<Boolean> f20344c;

    /* renamed from: d */
    private static final AbstractC3113bm<Long> f20345d;

    @Override // com.google.android.gms.internal.measurement.AbstractC3323iv
    /* renamed from: a */
    public final boolean mo17432a() {
        return f20342a.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3323iv
    /* renamed from: b */
    public final boolean mo17431b() {
        return f20343b.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3323iv
    /* renamed from: c */
    public final boolean mo17430c() {
        return f20344c.m18141c().booleanValue();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20342a = bsVar.m18133a("measurement.sdk.dynamite.allow_remote_dynamite", false);
        f20343b = bsVar.m18133a("measurement.collection.init_params_control_enabled", true);
        f20344c = bsVar.m18133a("measurement.sdk.dynamite.use_dynamite2", false);
        f20345d = bsVar.m18135a("measurement.id.sdk.dynamite.use_dynamite", 0L);
    }
}
