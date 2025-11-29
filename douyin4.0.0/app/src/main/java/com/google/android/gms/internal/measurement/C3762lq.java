package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.lq */
/* loaded from: classes.dex */
public final class C3762lq implements AbstractC3759ln {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22476a = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement")).m20718a("measurement.integration.disable_firebase_instance_id", false);

    @Override // com.google.android.gms.internal.measurement.AbstractC3759ln
    /* renamed from: a */
    public final boolean mo19902a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3759ln
    /* renamed from: b */
    public final boolean mo19901b() {
        return f22476a.m20726c().booleanValue();
    }
}
