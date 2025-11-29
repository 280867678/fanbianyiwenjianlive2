package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.jn */
/* loaded from: classes.dex */
public final class C3705jn implements AbstractC3706jo {

    /* renamed from: a */
    private static final AbstractC3476bm<Boolean> f22394a;

    /* renamed from: b */
    private static final AbstractC3476bm<Boolean> f22395b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3706jo
    /* renamed from: a */
    public final boolean mo19992a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3706jo
    /* renamed from: b */
    public final boolean mo19991b() {
        return f22394a.m20726c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3706jo
    /* renamed from: c */
    public final boolean mo19990c() {
        return f22395b.m20726c().booleanValue();
    }

    static {
        C3482bs bsVar = new C3482bs(C3477bn.m20724a("com.google.android.gms.measurement"));
        f22394a = bsVar.m20718a("measurement.client.sessions.check_on_startup", true);
        f22395b = bsVar.m20718a("measurement.client.sessions.start_session_before_view_screen", true);
    }
}
