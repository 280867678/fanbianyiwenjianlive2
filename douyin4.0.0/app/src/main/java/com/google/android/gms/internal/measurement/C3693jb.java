package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.jb */
/* loaded from: classes.dex */
public final class C3693jb implements AbstractC3694jc {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22381a = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement")).m20718a("measurement.client.firebase_feature_rollout.v1.enable", true);

    @Override // com.google.android.gms.internal.measurement.AbstractC3694jc
    /* renamed from: a */
    public final boolean mo20007a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3694jc
    /* renamed from: b */
    public final boolean mo20006b() {
        return f22381a.m20726c().booleanValue();
    }
}
