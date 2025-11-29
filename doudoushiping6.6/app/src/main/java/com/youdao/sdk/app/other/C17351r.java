package com.youdao.sdk.app.other;

import android.os.Looper;
import com.youdao.sdk.p449a.C17316h;
import java.util.IllegalFormatException;

/* renamed from: com.youdao.sdk.app.other.r */
/* loaded from: classes5.dex */
public final class C17351r {
    /* renamed from: a */
    public static void m18659a(Object obj, String str) {
        m18658a(obj, true, str, "");
    }

    /* renamed from: a */
    public static void m18657a(String str) {
        m18655a(true, str, "");
    }

    /* renamed from: a */
    private static boolean m18658a(Object obj, boolean z, String str, Object... objArr) {
        if (obj != null) {
            return true;
        }
        String a = m18656a(str, objArr);
        if (!z) {
            C17316h.m18781f(a);
            return false;
        }
        throw new NullPointerException(a);
    }

    /* renamed from: a */
    private static boolean m18655a(boolean z, String str, Object... objArr) {
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            return true;
        }
        String a = m18656a(str, objArr);
        if (!z) {
            C17316h.m18781f(a);
            return false;
        }
        throw new IllegalStateException(a);
    }

    /* renamed from: a */
    private static String m18656a(String str, Object... objArr) {
        String valueOf = String.valueOf(str);
        try {
            return String.format(valueOf, objArr);
        } catch (IllegalFormatException e) {
            C17316h.m18781f("Youdao preconditions had a format exception: " + e.getMessage());
            return valueOf;
        }
    }
}
