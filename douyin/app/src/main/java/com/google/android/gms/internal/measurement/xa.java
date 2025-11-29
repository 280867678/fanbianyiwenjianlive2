package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class xa implements ua {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6373a = new s1(n1.a("com.google.android.gms.measurement")).a("measurement.experiment.enable_experiment_reporting", true);

    @Override // com.google.android.gms.internal.measurement.ua
    public final boolean zza() {
        return f6373a.b().booleanValue();
    }
}
