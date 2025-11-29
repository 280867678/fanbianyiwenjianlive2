package androidx.core.p030os;

import android.os.Build;

/* renamed from: androidx.core.os.a */
/* loaded from: classes.dex */
public class BuildCompat {
    private BuildCompat() {
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m35538a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m35537b() {
        return Build.VERSION.SDK_INT >= 25;
    }

    @Deprecated
    /* renamed from: c */
    public static boolean m35536c() {
        return Build.VERSION.SDK_INT >= 26;
    }

    @Deprecated
    /* renamed from: d */
    public static boolean m35535d() {
        return Build.VERSION.SDK_INT >= 27;
    }

    @Deprecated
    /* renamed from: e */
    public static boolean m35534e() {
        return Build.VERSION.SDK_INT >= 28;
    }

    /* renamed from: f */
    public static boolean m35533f() {
        return Build.VERSION.CODENAME.length() == 1 && Build.VERSION.CODENAME.charAt(0) >= 'Q' && Build.VERSION.CODENAME.charAt(0) <= 'Z';
    }
}
