package com.youdao.sdk.app.other;

import android.os.Looper;
import com.youdao.sdk.common.YouDaoLog;
import java.util.IllegalFormatException;

/* renamed from: com.youdao.sdk.app.other.r */
/* loaded from: classes14.dex */
public final class C8934r {
    /* renamed from: a */
    public static void m308a(Object obj, String str) {
        m307a(obj, true, str, "");
    }

    /* renamed from: a */
    public static void m306a(String str) {
        m304a(true, str, "");
    }

    /* renamed from: a */
    private static boolean m307a(Object obj, boolean z, String str, Object... objArr) {
        if (obj != null) {
            return true;
        }
        String a = m305a(str, objArr);
        if (!z) {
            YouDaoLog.m287e(a);
            return false;
        }
        throw new NullPointerException(a);
    }

    /* renamed from: a */
    private static boolean m304a(boolean z, String str, Object... objArr) {
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            return true;
        }
        String a = m305a(str, objArr);
        if (!z) {
            YouDaoLog.m287e(a);
            return false;
        }
        throw new IllegalStateException(a);
    }

    /* renamed from: a */
    private static String m305a(String str, Object... objArr) {
        String valueOf = String.valueOf(str);
        try {
            return String.format(valueOf, objArr);
        } catch (IllegalFormatException e) {
            YouDaoLog.m287e("Youdao preconditions had a format exception: " + e.getMessage());
            return valueOf;
        }
    }
}
