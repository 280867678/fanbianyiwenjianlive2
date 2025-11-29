package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.jb */
/* loaded from: classes.dex */
public final class C3330jb implements AbstractC3331jc {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20355a = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement")).m18133a("measurement.client.firebase_feature_rollout.v1.enable", true);

    @Override // com.google.android.gms.internal.measurement.AbstractC3331jc
    /* renamed from: a */
    public final boolean mo17422a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3331jc
    /* renamed from: b */
    public final boolean mo17421b() {
        return f20355a.m18141c().booleanValue();
    }
}
