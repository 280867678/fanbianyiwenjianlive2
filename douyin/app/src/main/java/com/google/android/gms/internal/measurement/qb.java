package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class qb implements nb {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6299a = new s1(n1.a("com.google.android.gms.measurement")).a("measurement.integration.disable_firebase_instance_id", false);

    @Override // com.google.android.gms.internal.measurement.nb
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.nb
    public final boolean zzb() {
        return f6299a.b().booleanValue();
    }
}
