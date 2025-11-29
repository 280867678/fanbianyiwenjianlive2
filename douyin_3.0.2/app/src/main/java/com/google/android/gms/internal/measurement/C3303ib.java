package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ib */
/* loaded from: classes.dex */
public final class C3303ib implements AbstractC3299hy {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20285a;

    /* renamed from: b */
    private static final AbstractC3113bm<Long> f20286b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3299hy
    /* renamed from: a */
    public final boolean mo17519a() {
        return f20285a.m18141c().booleanValue();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20285a = bsVar.m18133a("measurement.app_launch.event_ordering_fix", false);
        f20286b = bsVar.m18135a("measurement.id.app_launch.event_ordering_fix", 0L);
    }
}
