package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ii */
/* loaded from: classes.dex */
public final class C3310ii implements AbstractC3311ij {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20328a;

    /* renamed from: b */
    private static final AbstractC3113bm<Long> f20329b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3311ij
    /* renamed from: a */
    public final boolean mo17443a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3311ij
    /* renamed from: b */
    public final boolean mo17442b() {
        return f20328a.m18141c().booleanValue();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20328a = bsVar.m18133a("measurement.service.disable_install_state_reporting", false);
        f20329b = bsVar.m18135a("measurement.id.service.disable_install_state_reporting", 0L);
    }
}
