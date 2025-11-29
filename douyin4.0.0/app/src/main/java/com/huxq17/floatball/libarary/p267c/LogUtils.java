package com.huxq17.floatball.libarary.p267c;

import android.text.TextUtils;
import android.util.Log;

/* renamed from: com.huxq17.floatball.libarary.c.c */
/* loaded from: classes2.dex */
public class LogUtils {

    /* renamed from: a */
    public static String f26593a = "";

    /* renamed from: b */
    public static boolean f26594b = true;

    /* renamed from: c */
    public static boolean f26595c = true;

    /* renamed from: d */
    public static boolean f26596d = true;

    /* renamed from: e */
    public static boolean f26597e = true;

    /* renamed from: f */
    public static boolean f26598f = true;

    /* renamed from: g */
    public static boolean f26599g = true;

    /* renamed from: h */
    public static AbstractC4690a f26600h;

    /* compiled from: LogUtils.java */
    /* renamed from: com.huxq17.floatball.libarary.c.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4690a {
        /* renamed from: a */
        void m14764a(String str, String str2);

        /* renamed from: a */
        void m14763a(String str, String str2, Throwable th);

        /* renamed from: a */
        void m14762a(String str, Throwable th);

        /* renamed from: b */
        void m14761b(String str, String str2);

        /* renamed from: b */
        void m14760b(String str, String str2, Throwable th);

        /* renamed from: b */
        void m14759b(String str, Throwable th);

        /* renamed from: c */
        void m14758c(String str, String str2);

        /* renamed from: c */
        void m14757c(String str, String str2, Throwable th);

        /* renamed from: d */
        void m14756d(String str, String str2);

        /* renamed from: d */
        void m14755d(String str, String str2, Throwable th);

        /* renamed from: e */
        void m14754e(String str, String str2);

        /* renamed from: e */
        void m14753e(String str, String str2, Throwable th);

        /* renamed from: f */
        void m14752f(String str, String str2);

        /* renamed from: f */
        void m14751f(String str, String str2, Throwable th);
    }

    private LogUtils() {
    }

    /* renamed from: a */
    private static String m14779a(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        String format = String.format("%s.%s(L:%d)", className.substring(className.lastIndexOf(".") + 1), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
        if (TextUtils.isEmpty(f26593a)) {
            return format;
        }
        return f26593a + ":" + format;
    }

    /* renamed from: a */
    public static void m14778a(String str) {
        if (f26594b) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14764a(a, str);
            } else {
                Log.d(a, str);
            }
        }
    }

    /* renamed from: a */
    public static void m14777a(String str, Throwable th) {
        if (f26594b) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14763a(a, str, th);
            } else {
                Log.d(a, str, th);
            }
        }
    }

    /* renamed from: b */
    public static void m14775b(String str) {
        if (f26595c) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14761b(a, str);
            } else {
                Log.e(a, str);
            }
        }
    }

    /* renamed from: b */
    public static void m14774b(String str, Throwable th) {
        if (f26595c) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14760b(a, str, th);
            } else {
                Log.e(a, str, th);
            }
        }
    }

    /* renamed from: c */
    public static void m14772c(String str) {
        if (f26596d) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14758c(a, str);
            } else {
                Log.i(a, str);
            }
        }
    }

    /* renamed from: c */
    public static void m14771c(String str, Throwable th) {
        if (f26596d) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14757c(a, str, th);
            } else {
                Log.i(a, str, th);
            }
        }
    }

    /* renamed from: d */
    public static void m14770d(String str) {
        if (f26597e) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14756d(a, str);
            } else {
                Log.v(a, str);
            }
        }
    }

    /* renamed from: d */
    public static void m14769d(String str, Throwable th) {
        if (f26597e) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14755d(a, str, th);
            } else {
                Log.v(a, str, th);
            }
        }
    }

    /* renamed from: e */
    public static void m14768e(String str) {
        if (f26598f) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14754e(a, str);
            } else {
                Log.w(a, str);
            }
        }
    }

    /* renamed from: e */
    public static void m14767e(String str, Throwable th) {
        if (f26598f) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14753e(a, str, th);
            } else {
                Log.w(a, str, th);
            }
        }
    }

    /* renamed from: a */
    public static void m14776a(Throwable th) {
        if (f26598f) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14762a(a, th);
            } else {
                Log.w(a, th);
            }
        }
    }

    /* renamed from: f */
    public static void m14766f(String str) {
        if (f26599g) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14752f(a, str);
            } else {
                Log.wtf(a, str);
            }
        }
    }

    /* renamed from: f */
    public static void m14765f(String str, Throwable th) {
        if (f26599g) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14751f(a, str, th);
            } else {
                Log.wtf(a, str, th);
            }
        }
    }

    /* renamed from: b */
    public static void m14773b(Throwable th) {
        if (f26599g) {
            String a = m14779a(m14780a());
            AbstractC4690a aVar = f26600h;
            if (aVar != null) {
                aVar.m14759b(a, th);
            } else {
                Log.wtf(a, th);
            }
        }
    }

    /* renamed from: a */
    public static StackTraceElement m14780a() {
        return Thread.currentThread().getStackTrace()[4];
    }
}
