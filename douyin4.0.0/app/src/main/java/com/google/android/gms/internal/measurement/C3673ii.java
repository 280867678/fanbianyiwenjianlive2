package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ii */
/* loaded from: classes.dex */
public final class C3673ii implements AbstractC3674ij {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22354a;

    /* renamed from: b */
    private static final AbstractC3476bm<Long> f22355b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3674ij
    /* renamed from: a */
    public final boolean mo20028a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3674ij
    /* renamed from: b */
    public final boolean mo20027b() {
        return f22354a.m20726c().booleanValue();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22354a = bsVar.m20718a("measurement.service.disable_install_state_reporting", false);
        f22355b = bsVar.m20720a("measurement.id.service.disable_install_state_reporting", 0L);
    }
}
