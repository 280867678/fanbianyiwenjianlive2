package com.google.android.exoplayer2.util;

import android.os.Looper;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* renamed from: com.google.android.exoplayer2.util.a */
/* loaded from: classes3.dex */
public final class C6808a {
    private C6808a() {
    }

    /* renamed from: a */
    public static void m47824a(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: a */
    public static void m47823a(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* renamed from: a */
    public static int m47829a(int i, int i2, int i3) {
        if (i >= i2 && i < i3) {
            return i;
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: b */
    public static void m47822b(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: b */
    public static void m47821b(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    @EnsuresNonNull({"#1"})
    /* renamed from: a */
    public static <T> T m47828a(@AbstractC0209ag T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    @EnsuresNonNull({"#1"})
    /* renamed from: a */
    public static <T> T m47827a(@AbstractC0209ag T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    @EnsuresNonNull({"#1"})
    /* renamed from: a */
    public static String m47826a(@AbstractC0209ag String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException();
    }

    @EnsuresNonNull({"#1"})
    /* renamed from: a */
    public static String m47825a(@AbstractC0209ag String str, Object obj) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    /* renamed from: a */
    public static void m47830a() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("Not in applications main thread");
        }
    }
}
