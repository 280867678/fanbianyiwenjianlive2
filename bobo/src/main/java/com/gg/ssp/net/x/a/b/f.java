package com.gg.ssp.net.x.a.b;

import android.text.TextUtils;
import android.util.Log;
import com.gg.ssp.net.x.a;
import com.microsoft.appcenter.Constants;
import java.util.Locale;

/* compiled from: LogUtil */
public class f {
    public static String a = "x_log";

    private static String a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        String className = stackTraceElement.getClassName();
        String substring = className.substring(className.lastIndexOf(".") + 1);
        String format = String.format(Locale.getDefault(), "%s.%s(L:%d)", substring, stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
        if (TextUtils.isEmpty(a)) {
            return format;
        }
        return a + Constants.COMMON_SCHEMA_PREFIX_SEPARATOR + format;
    }

    public static void a(String str) {
        if (a.a() && !TextUtils.isEmpty(str)) {
            Log.d(a(), str);
        }
    }

    public static void a(String str, Throwable th) {
        if (a.a() && !TextUtils.isEmpty(str)) {
            Log.d(a(), str, th);
        }
    }

    public static void b(String str) {
        if (a.a() && !TextUtils.isEmpty(str)) {
            Log.e(a(), str);
        }
    }

    public static void b(String str, Throwable th) {
        if (a.a() && !TextUtils.isEmpty(str)) {
            Log.e(a(), str, th);
        }
    }

    public static void c(String str) {
        if (a.a() && !TextUtils.isEmpty(str)) {
            Log.w(a(), str);
        }
    }

    public static void c(String str, Throwable th) {
        if (a.a() && !TextUtils.isEmpty(str)) {
            Log.w(a(), str, th);
        }
    }
}
