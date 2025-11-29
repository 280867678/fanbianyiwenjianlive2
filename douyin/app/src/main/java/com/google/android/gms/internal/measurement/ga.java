package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class ga implements ha {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6217a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Boolean> f6218b;

    /* renamed from: c  reason: collision with root package name */
    private static final m1<Boolean> f6219c;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6217a = s1Var.a("measurement.lifecycle.app_backgrounded_engagement", false);
        f6218b = s1Var.a("measurement.lifecycle.app_backgrounded_tracking", false);
        f6219c = s1Var.a("measurement.lifecycle.app_in_background_parameter", false);
    }

    @Override // com.google.android.gms.internal.measurement.ha
    public final boolean c() {
        return f6219c.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ha
    public final boolean zza() {
        return f6217a.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ha
    public final boolean zzb() {
        return f6218b.b().booleanValue();
    }
}
