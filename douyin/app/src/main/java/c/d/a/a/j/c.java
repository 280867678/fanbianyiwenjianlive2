package c.d.a.a.j;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: LogUtils.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static String f2774a = "";

    /* renamed from: b  reason: collision with root package name */
    public static boolean f2775b = true;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f2776c = true;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f2777d = true;
    public static boolean e = true;
    public static boolean f = true;
    public static boolean g = true;
    public static a h;

    /* compiled from: LogUtils.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(String str, String str2);

        void a(String str, String str2, Throwable th);

        void a(String str, Throwable th);

        void b(String str, String str2);

        void b(String str, String str2, Throwable th);

        void b(String str, Throwable th);

        void c(String str, String str2);

        void c(String str, String str2, Throwable th);

        void d(String str, String str2);

        void d(String str, String str2, Throwable th);

        void e(String str, String str2);

        void e(String str, String str2, Throwable th);

        void f(String str, String str2);

        void f(String str, String str2, Throwable th);
    }

    private c() {
    }

    private static String a(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        String format = String.format("%s.%s(L:%d)", className.substring(className.lastIndexOf(".") + 1), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
        if (TextUtils.isEmpty(f2774a)) {
            return format;
        }
        return f2774a + ":" + format;
    }

    public static void b(String str) {
        if (f2776c) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.b(a2, str);
            } else {
                Log.e(a2, str);
            }
        }
    }

    public static void c(String str) {
        if (f2777d) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.e(a2, str);
            } else {
                Log.i(a2, str);
            }
        }
    }

    public static void d(String str) {
        if (e) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.c(a2, str);
            } else {
                Log.v(a2, str);
            }
        }
    }

    public static void e(String str) {
        if (f) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.a(a2, str);
            } else {
                Log.w(a2, str);
            }
        }
    }

    public static void f(String str) {
        if (g) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.f(a2, str);
            } else {
                Log.wtf(a2, str);
            }
        }
    }

    public static void a(String str) {
        if (f2775b) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.d(a2, str);
            } else {
                Log.d(a2, str);
            }
        }
    }

    public static void b(String str, Throwable th) {
        if (f2776c) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.b(a2, str, th);
            } else {
                Log.e(a2, str, th);
            }
        }
    }

    public static void c(String str, Throwable th) {
        if (f2777d) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.e(a2, str, th);
            } else {
                Log.i(a2, str, th);
            }
        }
    }

    public static void d(String str, Throwable th) {
        if (e) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.c(a2, str, th);
            } else {
                Log.v(a2, str, th);
            }
        }
    }

    public static void e(String str, Throwable th) {
        if (f) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.a(a2, str, th);
            } else {
                Log.w(a2, str, th);
            }
        }
    }

    public static void f(String str, Throwable th) {
        if (g) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.f(a2, str, th);
            } else {
                Log.wtf(a2, str, th);
            }
        }
    }

    public static void a(String str, Throwable th) {
        if (f2775b) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.d(a2, str, th);
            } else {
                Log.d(a2, str, th);
            }
        }
    }

    public static void b(Throwable th) {
        if (g) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.b(a2, th);
            } else {
                Log.wtf(a2, th);
            }
        }
    }

    public static void a(Throwable th) {
        if (f) {
            String a2 = a(a());
            a aVar = h;
            if (aVar != null) {
                aVar.a(a2, th);
            } else {
                Log.w(a2, th);
            }
        }
    }

    public static StackTraceElement a() {
        return Thread.currentThread().getStackTrace()[4];
    }
}
