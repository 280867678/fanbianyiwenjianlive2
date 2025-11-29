package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class z9 implements v9 {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6392a = new s1(n1.a("com.google.android.gms.measurement")).a("measurement.ga.ga_app_id", false);

    @Override // com.google.android.gms.internal.measurement.v9
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.v9
    public final boolean zzb() {
        return f6392a.b().booleanValue();
    }
}
