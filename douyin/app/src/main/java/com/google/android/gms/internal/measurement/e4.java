package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.d4;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class e4 implements i5 {

    /* renamed from: a  reason: collision with root package name */
    private static final e4 f6197a = new e4();

    private e4() {
    }

    public static e4 a() {
        return f6197a;
    }

    @Override // com.google.android.gms.internal.measurement.i5
    public final j5 b(Class<?> cls) {
        if (!d4.class.isAssignableFrom(cls)) {
            String valueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Unsupported message type: ".concat(valueOf) : new String("Unsupported message type: "));
        }
        try {
            return (j5) d4.a((Class<d4>) cls.asSubclass(d4.class)).a(d4.e.f6187c, (Object) null, (Object) null);
        } catch (Exception e) {
            String valueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(valueOf2.length() != 0 ? "Unable to get message info for ".concat(valueOf2) : new String("Unable to get message info for "), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.i5
    public final boolean a(Class<?> cls) {
        return d4.class.isAssignableFrom(cls);
    }
}
