package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.it */
/* loaded from: classes.dex */
public final class C3684it implements AbstractC3681iq {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22366a;

    /* renamed from: b */
    private static final AbstractC3476bm<Long> f22367b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3681iq
    /* renamed from: a */
    public final boolean mo20018a() {
        return f22366a.m20726c().booleanValue();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22366a = bsVar.m20718a("measurement.upload_dsid_enabled", false);
        f22367b = bsVar.m20720a("measurement.id.upload_dsid_enabled", 0L);
    }
}
