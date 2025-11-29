package com.umeng.socialize.utils;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;
import com.umeng.socialize.Config;

/* renamed from: com.umeng.socialize.utils.c */
/* loaded from: classes5.dex */
public class C16504c {

    /* renamed from: a */
    public static final String f51706a = "umengsocial";

    /* renamed from: b */
    public static final String f51707b = "6.7.1umeng_tool----";

    /* renamed from: c */
    public static final String f51708c = "6.7.1net_test----";

    /* renamed from: d */
    public static boolean f51709d = true;

    /* renamed from: e */
    private static boolean f51710e;

    /* renamed from: a */
    public static void m22581a(String str, String str2) {
        if (f51709d && Config.DEBUG) {
            Log.i(str, str2);
        }
    }

    /* renamed from: a */
    public static void m22580a(String str, String str2, Exception exc) {
        if (f51709d && Config.DEBUG) {
            Log.i(str, exc.toString() + ":  [" + str2 + "]");
        }
    }

    /* renamed from: b */
    public static void m22577b(String str, String str2) {
        if (f51709d && Config.DEBUG) {
            Log.e(str, str2);
        }
    }

    /* renamed from: b */
    public static void m22576b(String str, String str2, Exception exc) {
        StackTraceElement[] stackTrace;
        Log.e(str, exc.toString() + ":  [" + str2 + "]");
        for (StackTraceElement stackTraceElement : exc.getStackTrace()) {
            Log.e(str, "        at\t " + stackTraceElement.toString());
        }
    }

    /* renamed from: c */
    public static void m22574c(String str, String str2) {
        if (f51709d && Config.DEBUG) {
            Log.d(str, str2);
        }
    }

    /* renamed from: c */
    public static void m22573c(String str, String str2, Exception exc) {
        if (f51709d && Config.DEBUG) {
            Log.d(str, exc.toString() + ":  [" + str2 + "]");
        }
    }

    /* renamed from: d */
    public static void m22571d(String str, String str2) {
        if (f51709d && Config.DEBUG) {
            Log.v(str, str2);
        }
    }

    /* renamed from: d */
    public static void m22570d(String str, String str2, Exception exc) {
        if (f51709d && Config.DEBUG) {
            Log.v(str, exc.toString() + ":  [" + str2 + "]");
        }
    }

    /* renamed from: e */
    public static void m22568e(String str, String str2) {
        if (f51709d && Config.DEBUG) {
            Log.w(str, str2);
        }
    }

    /* renamed from: e */
    public static void m22567e(String str, String str2, Exception exc) {
        StackTraceElement[] stackTrace;
        if (f51709d && Config.DEBUG) {
            Log.w(str, exc.toString() + ":  [" + str2 + "]");
            for (StackTraceElement stackTraceElement : exc.getStackTrace()) {
                Log.w(str, "        at\t " + stackTraceElement.toString());
            }
        }
    }

    /* renamed from: a */
    public static void m22582a(String str) {
        if (f51709d && Config.DEBUG) {
            Log.i(f51706a, str);
        }
    }

    /* renamed from: b */
    public static void m22578b(String str) {
        if (f51709d && Config.DEBUG) {
            Log.e(f51706a, str);
        }
    }

    /* renamed from: c */
    public static void m22575c(String str) {
        m22578b(f51707b + str);
    }

    /* renamed from: d */
    public static void m22572d(String str) {
        m22566f(f51707b + str);
    }

    /* renamed from: e */
    public static void m22569e(String str) {
        if (f51709d) {
            Log.e(f51706a, str);
        }
    }

    /* renamed from: f */
    public static void m22566f(String str) {
        if (f51709d && Config.DEBUG) {
            Log.d(f51706a, str);
        }
    }

    /* renamed from: g */
    public static void m22564g(String str) {
        if (f51709d && Config.DEBUG) {
            Log.v(f51706a, str);
        }
    }

    /* renamed from: h */
    public static void m22563h(String str) {
        if (f51709d && Config.DEBUG) {
            Log.w(f51706a, str);
        }
    }

    /* renamed from: i */
    public static void m22562i(String str) {
        if (f51710e) {
            Log.d(f51708c, str);
        }
    }

    /* renamed from: a */
    public static void m22583a(Context context, String str) {
        if (f51709d && Config.DEBUG) {
            Toast.makeText(context, str, 1).show();
        }
    }

    /* renamed from: f */
    public static void m22565f(String str, String str2) {
        if (Config.DEBUG) {
            m22566f("6.7.1umeng_tool--------------------问题---------------");
            m22566f(f51707b + str);
            m22566f("6.7.1umeng_tool--------------------解决方案------------");
            m22566f("6.7.1umeng_tool----请访问：" + str2);
            m22566f("6.7.1umeng_tool----|-------------------------------|");
        }
    }

    /* renamed from: a */
    public static void m22579a(String str, String str2, String str3) {
        if (Config.DEBUG) {
            m22566f("6.7.1umeng_tool--------------------" + str + "---------------");
            StringBuilder sb = new StringBuilder();
            sb.append(f51707b);
            sb.append(str2);
            m22566f(sb.toString());
            m22566f("6.7.1umeng_tool--------------------解决方案------------");
            m22566f("6.7.1umeng_tool----请访问：" + str3);
            m22566f("6.7.1umeng_tool----|-------------------------------|");
        }
    }
}
