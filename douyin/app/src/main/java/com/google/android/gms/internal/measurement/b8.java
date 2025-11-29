package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class b8 implements y7 {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6177a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Long> f6178b;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6177a = s1Var.a("measurement.app_launch.event_ordering_fix", false);
        f6178b = s1Var.a("measurement.id.app_launch.event_ordering_fix", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.y7
    public final boolean zza() {
        return f6177a.b().booleanValue();
    }
}
