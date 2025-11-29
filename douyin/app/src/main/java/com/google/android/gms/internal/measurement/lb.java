package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class lb implements mb {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6260a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Boolean> f6261b;

    /* renamed from: c  reason: collision with root package name */
    private static final m1<Boolean> f6262c;

    /* renamed from: d  reason: collision with root package name */
    private static final m1<Boolean> f6263d;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6260a = s1Var.a("measurement.client.sessions.background_sessions_enabled", true);
        f6261b = s1Var.a("measurement.client.sessions.immediate_start_enabled_foreground", true);
        f6262c = s1Var.a("measurement.client.sessions.remove_expired_session_properties_enabled", true);
        f6263d = s1Var.a("measurement.client.sessions.session_id_enabled", true);
    }

    @Override // com.google.android.gms.internal.measurement.mb
    public final boolean c() {
        return f6262c.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.mb
    public final boolean d() {
        return f6263d.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.mb
    public final boolean zza() {
        return f6260a.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.mb
    public final boolean zzb() {
        return f6261b.b().booleanValue();
    }
}
