package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.d4;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class z4 implements e6 {

    /* renamed from: b  reason: collision with root package name */
    private static final i5 f6381b = new c5();

    /* renamed from: a  reason: collision with root package name */
    private final i5 f6382a;

    public z4() {
        this(new b5(e4.a(), a()));
    }

    @Override // com.google.android.gms.internal.measurement.e6
    public final <T> b6<T> a(Class<T> cls) {
        d6.a((Class<?>) cls);
        j5 b2 = this.f6382a.b(cls);
        if (b2.zzb()) {
            if (d4.class.isAssignableFrom(cls)) {
                return r5.a(d6.c(), t3.a(), b2.c());
            }
            return r5.a(d6.a(), t3.b(), b2.c());
        } else if (d4.class.isAssignableFrom(cls)) {
            if (a(b2)) {
                return p5.a(cls, b2, v5.b(), v4.b(), d6.c(), t3.a(), g5.b());
            }
            return p5.a(cls, b2, v5.b(), v4.b(), d6.c(), (s3<?>) null, g5.b());
        } else if (a(b2)) {
            return p5.a(cls, b2, v5.a(), v4.a(), d6.a(), t3.b(), g5.a());
        } else {
            return p5.a(cls, b2, v5.a(), v4.a(), d6.b(), (s3<?>) null, g5.a());
        }
    }

    private z4(i5 i5Var) {
        this.f6382a = (i5) f4.a(i5Var, "messageInfoFactory");
    }

    private static boolean a(j5 j5Var) {
        return j5Var.zza() == d4.e.i;
    }

    private static i5 a() {
        try {
            return (i5) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f6381b;
        }
    }
}
