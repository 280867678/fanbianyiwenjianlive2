package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.jn */
/* loaded from: classes.dex */
public final class C3342jn implements AbstractC3343jo {

    /* renamed from: a */
    private static final AbstractC3113bm<Boolean> f20368a;

    /* renamed from: b */
    private static final AbstractC3113bm<Boolean> f20369b;

    @Override // com.google.android.gms.internal.measurement.AbstractC3343jo
    /* renamed from: a */
    public final boolean mo17407a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3343jo
    /* renamed from: b */
    public final boolean mo17406b() {
        return f20368a.m18141c().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3343jo
    /* renamed from: c */
    public final boolean mo17405c() {
        return f20369b.m18141c().booleanValue();
    }

    static {
        C3119bs bsVar = new C3119bs(C3114bn.m18139a("com.google.android.gms.measurement"));
        f20368a = bsVar.m18133a("measurement.client.sessions.check_on_startup", true);
        f20369b = bsVar.m18133a("measurement.client.sessions.start_session_before_view_screen", true);
    }
}
