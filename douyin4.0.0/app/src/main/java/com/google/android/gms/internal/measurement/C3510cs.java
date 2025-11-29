package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cs */
/* loaded from: classes.dex */
final class C3510cs {

    /* renamed from: a */
    private static final Class<?> f22062a = m20683a("libcore.io.Memory");

    /* renamed from: b */
    private static final boolean f22063b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m20684a() {
        return f22062a != null && !f22063b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Class<?> m20682b() {
        return f22062a;
    }

    /* renamed from: a */
    private static <T> Class<T> m20683a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static {
        f22063b = m20683a("org.robolectric.Robolectric") != null;
    }
}
