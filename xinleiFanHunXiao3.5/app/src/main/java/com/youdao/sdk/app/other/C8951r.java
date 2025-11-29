package com.youdao.sdk.app.other;

import android.os.Looper;
import com.youdao.sdk.common.YouDaoLog;
import java.util.IllegalFormatException;

/* renamed from: com.youdao.sdk.app.other.r */
/* loaded from: classes10.dex */
public final class C8951r {
    /* renamed from: a */
    public static void m181a(Object obj, String str) {
        m180a(obj, true, str, "");
    }

    /* renamed from: a */
    public static void m179a(String str) {
        m177a(true, str, "");
    }

    /* renamed from: a */
    private static boolean m180a(Object obj, boolean z, String str, Object... objArr) {
        if (obj != null) {
            return true;
        }
        String a = m178a(str, objArr);
        if (!z) {
            YouDaoLog.m160e(a);
            return false;
        }
        throw new NullPointerException(a);
    }

    /* renamed from: a */
    private static boolean m177a(boolean z, String str, Object... objArr) {
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            return true;
        }
        String a = m178a(str, objArr);
        if (!z) {
            YouDaoLog.m160e(a);
            return false;
        }
        throw new IllegalStateException(a);
    }

    /* renamed from: a */
    private static String m178a(String str, Object... objArr) {
        String valueOf = String.valueOf(str);
        try {
            return String.format(valueOf, objArr);
        } catch (IllegalFormatException e) {
            YouDaoLog.m160e("Youdao preconditions had a format exception: " + e.getMessage());
            return valueOf;
        }
    }
}
