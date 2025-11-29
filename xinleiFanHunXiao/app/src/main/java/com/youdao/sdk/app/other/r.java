package com.youdao.sdk.app.other;

import android.os.Looper;
import com.youdao.sdk.common.YouDaoLog;
import java.util.IllegalFormatException;

/* loaded from: classes14.dex */
public final class r {
    public static void a(Object obj, String str) {
        a(obj, true, str, "");
    }

    public static void a(String str) {
        a(true, str, "");
    }

    private static boolean a(Object obj, boolean z, String str, Object... objArr) {
        if (obj != null) {
            return true;
        }
        String a = a(str, objArr);
        if (!z) {
            YouDaoLog.e(a);
            return false;
        }
        throw new NullPointerException(a);
    }

    private static boolean a(boolean z, String str, Object... objArr) {
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            return true;
        }
        String a = a(str, objArr);
        if (!z) {
            YouDaoLog.e(a);
            return false;
        }
        throw new IllegalStateException(a);
    }

    private static String a(String str, Object... objArr) {
        String valueOf = String.valueOf(str);
        try {
            return String.format(valueOf, objArr);
        } catch (IllegalFormatException e) {
            YouDaoLog.e("Youdao preconditions had a format exception: " + e.getMessage());
            return valueOf;
        }
    }
}
