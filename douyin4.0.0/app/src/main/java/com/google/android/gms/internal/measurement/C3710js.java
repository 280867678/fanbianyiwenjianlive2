package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.js */
/* loaded from: classes.dex */
public final class C3710js implements AbstractC3707jp {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22400a;

    /* renamed from: b */
    private static final AbstractC3476bm<Boolean> f22401b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3707jp
    /* renamed from: a */
    public final boolean mo19986a() {
        return f22400a.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3707jp
    /* renamed from: b */
    public final boolean mo19985b() {
        return f22401b.m20726c().booleanValue();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22400a = bsVar.m20718a("measurement.collection.efficient_engagement_reporting_enabled", false);
        f22401b = bsVar.m20718a("measurement.collection.redundant_engagement_removal_enabled", false);
    }
}
