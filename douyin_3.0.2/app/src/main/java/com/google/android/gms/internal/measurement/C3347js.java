package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.js */
/* loaded from: classes.dex */
public final class C3347js implements AbstractC3344jp {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20374a;

    /* renamed from: b */
    private static final AbstractC3113bm<Boolean> f20375b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3344jp
    /* renamed from: a */
    public final boolean mo17401a() {
        return f20374a.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3344jp
    /* renamed from: b */
    public final boolean mo17400b() {
        return f20375b.m18141c().booleanValue();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20374a = bsVar.m18133a("measurement.collection.efficient_engagement_reporting_enabled", false);
        f20375b = bsVar.m18133a("measurement.collection.redundant_engagement_removal_enabled", false);
    }
}
