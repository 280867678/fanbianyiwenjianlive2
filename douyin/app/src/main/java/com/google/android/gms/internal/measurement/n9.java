package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class n9 implements o9 {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6277a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Boolean> f6278b;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6277a = s1Var.a("measurement.client.sessions.check_on_startup", true);
        f6278b = s1Var.a("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // com.google.android.gms.internal.measurement.o9
    public final boolean c() {
        return f6278b.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.o9
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.o9
    public final boolean zzb() {
        return f6277a.b().booleanValue();
    }
}
