package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.kg */
/* loaded from: classes.dex */
public final class C3725kg implements AbstractC3726kh {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22419a;

    /* renamed from: b */
    private static final AbstractC3476bm<Boolean> f22420b;

    /* renamed from: c */
    private static final AbstractC3476bm<Boolean> f22421c;

    @Override // com.google.android.gms.internal.measurement.AbstractC3726kh
    /* renamed from: a */
    public final boolean mo19964a() {
        return f22419a.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3726kh
    /* renamed from: b */
    public final boolean mo19963b() {
        return f22420b.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3726kh
    /* renamed from: c */
    public final boolean mo19962c() {
        return f22421c.m20726c().booleanValue();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22419a = bsVar.m20718a("measurement.lifecycle.app_backgrounded_engagement", false);
        f22420b = bsVar.m20718a("measurement.lifecycle.app_backgrounded_tracking", false);
        f22421c = bsVar.m20718a("measurement.lifecycle.app_in_background_parameter", false);
    }
}
