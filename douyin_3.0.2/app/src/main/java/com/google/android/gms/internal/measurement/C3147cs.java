package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cs */
/* loaded from: classes.dex */
final class C3147cs {

    /* renamed from: a */
    private static final Class<?> f20036a = m18098a("libcore.io.Memory");

    /* renamed from: b */
    private static final boolean f20037b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m18099a() {
        return f20036a != null && !f20037b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Class<?> m18097b() {
        return f20036a;
    }

    /* renamed from: a */
    private static <T> Class<T> m18098a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static {
        f20037b = m18098a("org.robolectric.Robolectric") != null;
    }
}
