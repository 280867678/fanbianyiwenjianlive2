package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class u8 implements v8 {

    /* renamed from: a  reason: collision with root package name */
    private static final m1<Boolean> f6333a;

    /* renamed from: b  reason: collision with root package name */
    private static final m1<Boolean> f6334b;

    /* renamed from: c  reason: collision with root package name */
    private static final m1<Boolean> f6335c;

    /* renamed from: d  reason: collision with root package name */
    private static final m1<Long> f6336d;

    static {
        s1 s1Var = new s1(n1.a("com.google.android.gms.measurement"));
        f6333a = s1Var.a("measurement.sdk.dynamite.allow_remote_dynamite", false);
        f6334b = s1Var.a("measurement.collection.init_params_control_enabled", true);
        f6335c = s1Var.a("measurement.sdk.dynamite.use_dynamite2", false);
        f6336d = s1Var.a("measurement.id.sdk.dynamite.use_dynamite", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.v8
    public final boolean c() {
        return f6335c.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v8
    public final boolean zza() {
        return f6333a.b().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.v8
    public final boolean zzb() {
        return f6334b.b().booleanValue();
    }
}
