package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class b9 implements c9 {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6179a = new s1(n1.a("com.google.android.gms.measurement")).a("measurement.client.firebase_feature_rollout.v1.enable", true);

    @Override // com.google.android.gms.internal.measurement.c9
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.c9
    public final boolean zzb() {
        return f6179a.b().booleanValue();
    }
}
