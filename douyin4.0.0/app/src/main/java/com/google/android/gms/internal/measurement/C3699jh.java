package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.jh */
/* loaded from: classes.dex */
public final class C3699jh implements AbstractC3700ji {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22387a;

    /* renamed from: b */
    private static final AbstractC3476bm<Long> f22388b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3700ji
    /* renamed from: a */
    public final boolean mo20001a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3700ji
    /* renamed from: b */
    public final boolean mo20000b() {
        return f22387a.m20726c().booleanValue();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22387a = bsVar.m20718a("measurement.service.fix_gmp_version", false);
        f22388b = bsVar.m20720a("measurement.id.service.fix_gmp_version", 0L);
    }
}
