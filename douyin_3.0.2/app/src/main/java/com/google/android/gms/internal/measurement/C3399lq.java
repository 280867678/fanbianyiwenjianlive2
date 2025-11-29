package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.lq */
/* loaded from: classes.dex */
public final class C3399lq implements AbstractC3396ln {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20450a = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement")).m18133a("measurement.integration.disable_firebase_instance_id", false);

    @Override // com.google.android.gms.internal.measurement.AbstractC3396ln
    /* renamed from: a */
    public final boolean mo17317a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3396ln
    /* renamed from: b */
    public final boolean mo17316b() {
        return f20450a.m18141c().booleanValue();
    }
}
