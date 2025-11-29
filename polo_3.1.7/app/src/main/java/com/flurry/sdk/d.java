package com.flurry.sdk;

import com.flurry.sdk.fy;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static String f1842a;

    /* renamed from: b  reason: collision with root package name */
    public static String f1843b;

    /* renamed from: c  reason: collision with root package name */
    public static String f1844c;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f1845d;

    /* renamed from: e  reason: collision with root package name */
    public static int f1846e;

    public static void a(int i2) {
        f1846e = i2;
    }

    public static void b(String str) {
        f1843b = str;
    }

    public static void c(String str) {
        f1844c = str;
    }

    public static void d() {
        fy.a aVar = fy.a.REASON_FORCE_FLUSH;
        fb.a().a(io.a(aVar.ordinal(), aVar.j));
    }

    public static int a() {
        return f1846e;
    }

    public static String b() {
        return f1844c;
    }

    public static boolean c() {
        return f1845d;
    }

    public static void a(String str) {
        f1842a = str;
    }

    public static void a(boolean z) {
        f1845d = z;
    }
}
