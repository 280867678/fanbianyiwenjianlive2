package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgj {

    /* renamed from: a */
    public static final Class<?> f20506a = m23790a("libcore.io.Memory");

    /* renamed from: b */
    public static final boolean f20507b;

    static {
        f20507b = m23790a("org.robolectric.Robolectric") != null;
    }

    /* renamed from: a */
    public static boolean m23791a() {
        return f20506a != null && !f20507b;
    }

    /* renamed from: b */
    public static Class<?> m23789b() {
        return f20506a;
    }

    /* renamed from: a */
    public static <T> Class<T> m23790a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
