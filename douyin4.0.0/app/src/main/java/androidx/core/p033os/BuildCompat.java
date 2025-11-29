package androidx.core.p033os;

import android.os.Build;

/* renamed from: androidx.core.os.a */
/* loaded from: classes.dex */
public class BuildCompat {
    private BuildCompat() {
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m39311a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m39310b() {
        return Build.VERSION.SDK_INT >= 25;
    }

    @Deprecated
    /* renamed from: c */
    public static boolean m39309c() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @Deprecated
    /* renamed from: d */
    public static boolean m39308d() {
        return Build.VERSION.SDK_INT >= 27;
    }

    @Deprecated
    /* renamed from: e */
    public static boolean m39307e() {
        return Build.VERSION.SDK_INT >= 28;
    }

    @Deprecated
    /* renamed from: f */
    public static boolean m39306f() {
        return Build.VERSION.SDK_INT >= 29;
    }

    /* renamed from: g */
    public static boolean m39305g() {
        return Build.VERSION.CODENAME.length() == 1 && Build.VERSION.CODENAME.charAt(0) >= 'R' && Build.VERSION.CODENAME.charAt(0) <= 'Z';
    }
}
