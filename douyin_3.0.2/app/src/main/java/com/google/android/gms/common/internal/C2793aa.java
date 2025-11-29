package com.google.android.gms.common.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.C2950af;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.aa */
/* loaded from: classes.dex */
public final class C2793aa {
    @NonNull
    @KeepForSdk
    /* renamed from: a */
    public static <T> T m19050a(@Nullable T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException("null reference");
    }

    @KeepForSdk
    /* renamed from: a */
    public static String m19048a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Given String is empty or null");
    }

    @KeepForSdk
    /* renamed from: a */
    public static String m19047a(String str, Object obj) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    @NonNull
    @KeepForSdk
    /* renamed from: a */
    public static <T> T m19049a(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    @KeepForSdk
    /* renamed from: a */
    public static int m19055a(int i, Object obj) {
        if (i != 0) {
            return i;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    @KeepForSdk
    /* renamed from: a */
    public static int m19056a(int i) {
        if (i != 0) {
            return i;
        }
        throw new IllegalArgumentException("Given Integer is zero");
    }

    @KeepForSdk
    /* renamed from: a */
    public static long m19053a(long j, Object obj) {
        if (j != 0) {
            return j;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    @KeepForSdk
    /* renamed from: a */
    public static long m19054a(long j) {
        if (j != 0) {
            return j;
        }
        throw new IllegalArgumentException("Given Long is zero");
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m19046a(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m19045a(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m19044a(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public static void m19041b(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public static void m19040b(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    @KeepForSdk
    /* renamed from: b */
    public static void m19042b(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    private C2793aa() {
        throw new AssertionError("Uninstantiable");
    }

    @KeepForSdk
    /* renamed from: b */
    public static void m19043b(String str) {
        if (!C2950af.m18493a()) {
            throw new IllegalStateException(str);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m19057a() {
        m19039c("Must not be called on the main application thread");
    }

    @KeepForSdk
    /* renamed from: c */
    public static void m19039c(String str) {
        if (C2950af.m18493a()) {
            throw new IllegalStateException(str);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m19052a(Handler handler) {
        m19051a(handler, "Must be called on the handler thread");
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m19051a(Handler handler, String str) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException(str);
        }
    }
}
