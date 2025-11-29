package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ib */
/* loaded from: classes.dex */
public final class C3666ib implements AbstractC3662hy {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22311a;

    /* renamed from: b */
    private static final AbstractC3476bm<Long> f22312b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3662hy
    /* renamed from: a */
    public final boolean mo20104a() {
        return f22311a.m20726c().booleanValue();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22311a = bsVar.m20718a("measurement.app_launch.event_ordering_fix", false);
        f22312b = bsVar.m20720a("measurement.id.app_launch.event_ordering_fix", 0L);
    }
}
