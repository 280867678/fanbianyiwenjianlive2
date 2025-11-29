package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.iu */
/* loaded from: classes.dex */
public final class C3685iu implements AbstractC3686iv {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22368a;

    /* renamed from: b */
    private static final AbstractC3476bm<Boolean> f22369b;

    /* renamed from: c */
    private static final AbstractC3476bm<Boolean> f22370c;

    /* renamed from: d */
    private static final AbstractC3476bm<Long> f22371d;

    @Override // com.google.android.gms.internal.measurement.AbstractC3686iv
    /* renamed from: a */
    public final boolean mo20017a() {
        return f22368a.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3686iv
    /* renamed from: b */
    public final boolean mo20016b() {
        return f22369b.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3686iv
    /* renamed from: c */
    public final boolean mo20015c() {
        return f22370c.m20726c().booleanValue();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22368a = bsVar.m20718a("measurement.sdk.dynamite.allow_remote_dynamite", false);
        f22369b = bsVar.m20718a("measurement.collection.init_params_control_enabled", true);
        f22370c = bsVar.m20718a("measurement.sdk.dynamite.use_dynamite2", false);
        f22371d = bsVar.m20720a("measurement.id.sdk.dynamite.use_dynamite", 0L);
    }
}
