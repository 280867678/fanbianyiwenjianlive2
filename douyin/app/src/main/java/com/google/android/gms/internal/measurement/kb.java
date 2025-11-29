package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class kb implements hb {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6253a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Boolean> f6254b;

    /* renamed from: c  reason: collision with root package name */
    private static final m1<Boolean> f6255c;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6253a = s1Var.a("measurement.service.sessions.remove_disabled_session_number", true);
        f6254b = s1Var.a("measurement.service.sessions.session_number_enabled", true);
        f6255c = s1Var.a("measurement.service.sessions.session_number_backfill_enabled", true);
    }

    @Override // com.google.android.gms.internal.measurement.hb
    public final boolean c() {
        return f6255c.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.hb
    public final boolean zza() {
        return f6253a.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.hb
    public final boolean zzb() {
        return f6254b.b().booleanValue();
    }
}
