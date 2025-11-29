package com.google.android.gms.common.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.C3313af;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.aa */
/* loaded from: classes.dex */
public final class C3156aa {
    @NonNull
    @KeepForSdk
    /* renamed from: a */
    public static <T> T m21635a(@Nullable T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException("null reference");
    }

    @KeepForSdk
    /* renamed from: a */
    public static String m21633a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Given String is empty or null");
    }

    @KeepForSdk
    /* renamed from: a */
    public static String m21632a(String str, Object obj) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    @NonNull
    @KeepForSdk
    /* renamed from: a */
    public static <T> T m21634a(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    @KeepForSdk
    /* renamed from: a */
    public static int m21640a(int i, Object obj) {
        if (i != 0) {
            return i;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    @KeepForSdk
    /* renamed from: a */
    public static int m21641a(int i) {
        if (i != 0) {
            return i;
        }
        throw new IllegalArgumentException("Given Integer is zero");
    }

    @KeepForSdk
    /* renamed from: a */
    public static long m21638a(long j, Object obj) {
        if (j != 0) {
            return j;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    @KeepForSdk
    /* renamed from: a */
    public static long m21639a(long j) {
        if (j != 0) {
            return j;
        }
        throw new IllegalArgumentException("Given Long is zero");
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m21631a(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m21630a(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m21629a(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public static void m21626b(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public static void m21625b(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public static void m21627b(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    private C3156aa() {
        throw new AssertionError("Uninstantiable");
    }

    @KeepForSdk
    /* renamed from: b */
    public static void m21628b(String str) {
        if (!C3313af.m21078a()) {
            throw new IllegalStateException(str);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m21642a() {
        m21624c("Must not be called on the main application thread");
    }

    @KeepForSdk
    /* renamed from: c */
    public static void m21624c(String str) {
        if (C3313af.m21078a()) {
            throw new IllegalStateException(str);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m21637a(Handler handler) {
        m21636a(handler, "Must be called on the handler thread");
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m21636a(Handler handler, String str) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException(str);
        }
    }
}
