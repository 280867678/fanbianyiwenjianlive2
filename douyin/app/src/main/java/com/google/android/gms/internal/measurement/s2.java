package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class s2 {

    /* renamed from: a  reason: collision with root package name */
    private static final Class<?> f6315a = a("libcore.io.Memory");

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f6316b;

    static {
        f6316b = a("org.robolectric.Robolectric") != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a() {
        return f6315a != null && !f6316b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Class<?> b() {
        return f6315a;
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
