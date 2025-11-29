package com.youdao.sdk.app.other;

import android.os.Looper;
import com.youdao.sdk.common.YouDaoLog;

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
        obj = a(str, objArr);
        if (z) {
            throw new NullPointerException(obj);
        }
        YouDaoLog.e(obj);
        return null;
    }

    private static boolean a(boolean z, String str, Object... objArr) {
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            return true;
        }
        str = a(str, objArr);
        if (z) {
            throw new IllegalStateException(str);
        }
        YouDaoLog.e(str);
        return false;
    }

    private static String a(String str, Object... objArr) {
        str = String.valueOf(str);
        try {
            str = String.format(str, objArr);
            return str;
        } catch (Object[] objArr2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Youdao preconditions had a format exception: ");
            stringBuilder.append(objArr2.getMessage());
            YouDaoLog.e(stringBuilder.toString());
            return str;
        }
    }
}
