package com.umeng.commonsdk.statistics.common;

import android.text.TextUtils;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes2.dex */
public class MLog {
    public static boolean DEBUG = false;
    private static final int LEVEL_DEBUG = 2;
    private static final int LEVEL_ERROR = 5;
    private static final int LEVEL_INFO = 3;
    private static final int LEVEL_VERBOSE = 1;
    private static final int LEVEL_WARN = 4;
    private static int LOG_MAXLENGTH = 2000;
    private static String TAG = "MobclickAgent";

    private MLog() {
    }

    /* renamed from: d */
    public static void m3299d(String str) {
        m3298d(TAG, str, (Throwable) null);
    }

    /* renamed from: d */
    public static void m3298d(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(2, str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m3297d(String str, Throwable th) {
        m3298d(TAG, str, th);
    }

    /* renamed from: d */
    public static void m3296d(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3298d(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3298d(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3289e(th);
        }
    }

    /* renamed from: d */
    public static void m3295d(Throwable th) {
        m3298d(TAG, (String) null, th);
    }

    /* renamed from: d */
    public static void m3294d(Locale locale, String str, Object... objArr) {
        try {
            m3298d(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3289e(th);
        }
    }

    /* renamed from: e */
    public static void m3293e(String str) {
        m3292e(TAG, str, (Throwable) null);
    }

    /* renamed from: e */
    public static void m3292e(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(5, str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m3291e(String str, Throwable th) {
        m3292e(TAG, str, th);
    }

    /* renamed from: e */
    public static void m3290e(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3292e(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3292e(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3289e(th);
        }
    }

    /* renamed from: e */
    public static void m3289e(Throwable th) {
        m3292e(TAG, (String) null, th);
    }

    /* renamed from: e */
    public static void m3288e(Locale locale, String str, Object... objArr) {
        try {
            m3292e(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3289e(th);
        }
    }

    public static String getStackTrace(Throwable th) {
        PrintWriter printWriter;
        StringWriter stringWriter = null;
        try {
            StringWriter stringWriter2 = new StringWriter();
            try {
                printWriter = new PrintWriter(stringWriter2);
                try {
                    th.printStackTrace(printWriter);
                    printWriter.flush();
                    stringWriter2.flush();
                    String stringWriter3 = stringWriter2.toString();
                    try {
                        stringWriter2.close();
                    } catch (Throwable unused) {
                    }
                    printWriter.close();
                    return stringWriter3;
                } catch (Throwable unused2) {
                    stringWriter = stringWriter2;
                    if (stringWriter != null) {
                        try {
                            stringWriter.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    if (printWriter != null) {
                        printWriter.close();
                    }
                    return "";
                }
            } catch (Throwable unused4) {
                printWriter = null;
            }
        } catch (Throwable unused5) {
            printWriter = null;
        }
    }

    /* renamed from: i */
    public static void m3287i(String str) {
        m3286i(TAG, str, (Throwable) null);
    }

    /* renamed from: i */
    public static void m3286i(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(3, str, str2, th);
        }
    }

    /* renamed from: i */
    public static void m3285i(String str, Throwable th) {
        m3286i(TAG, str, th);
    }

    /* renamed from: i */
    public static void m3284i(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3286i(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3286i(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3289e(th);
        }
    }

    /* renamed from: i */
    public static void m3283i(Throwable th) {
        m3286i(TAG, (String) null, th);
    }

    /* renamed from: i */
    public static void m3282i(Locale locale, String str, Object... objArr) {
        try {
            m3286i(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3289e(th);
        }
    }

    private static void print(int i, String str, String str2, Throwable th) {
        if (!TextUtils.isEmpty(str2)) {
            int length = str2.length();
            int i2 = LOG_MAXLENGTH;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= 100) {
                    break;
                } else if (length > i2) {
                    if (i == 1) {
                        Log.v(str, str2.substring(i4, i2));
                    } else if (i == 2) {
                        Log.d(str, str2.substring(i4, i2));
                    } else if (i == 3) {
                        Log.i(str, str2.substring(i4, i2));
                    } else if (i == 4) {
                        Log.w(str, str2.substring(i4, i2));
                    } else if (i == 5) {
                        Log.e(str, str2.substring(i4, i2));
                    }
                    i3++;
                    i4 = i2;
                    i2 = LOG_MAXLENGTH + i2;
                } else if (i == 1) {
                    Log.v(str, str2.substring(i4, length));
                } else if (i == 2) {
                    Log.d(str, str2.substring(i4, length));
                } else if (i == 3) {
                    Log.i(str, str2.substring(i4, length));
                } else if (i == 4) {
                    Log.w(str, str2.substring(i4, length));
                } else if (i == 5) {
                    Log.e(str, str2.substring(i4, length));
                }
            }
        }
        if (th != null) {
            String stackTrace = getStackTrace(th);
            if (TextUtils.isEmpty(stackTrace)) {
                return;
            }
            if (i == 1) {
                Log.v(str, stackTrace);
            } else if (i == 2) {
                Log.d(str, stackTrace);
            } else if (i == 3) {
                Log.i(str, stackTrace);
            } else if (i == 4) {
                Log.w(str, stackTrace);
            } else if (i != 5) {
            } else {
                Log.e(str, stackTrace);
            }
        }
    }

    /* renamed from: v */
    public static void m3281v(String str) {
        m3280v(TAG, str, (Throwable) null);
    }

    /* renamed from: v */
    public static void m3280v(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(1, str, str2, th);
        }
    }

    /* renamed from: v */
    public static void m3279v(String str, Throwable th) {
        m3280v(TAG, str, th);
    }

    /* renamed from: v */
    public static void m3278v(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3280v(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3280v(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3289e(th);
        }
    }

    /* renamed from: v */
    public static void m3277v(Throwable th) {
        m3280v(TAG, (String) null, th);
    }

    /* renamed from: v */
    public static void m3276v(Locale locale, String str, Object... objArr) {
        try {
            m3280v(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3289e(th);
        }
    }

    /* renamed from: w */
    public static void m3275w(String str) {
        m3274w(TAG, str, (Throwable) null);
    }

    /* renamed from: w */
    public static void m3274w(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(4, str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m3273w(String str, Throwable th) {
        m3274w(TAG, str, th);
    }

    /* renamed from: w */
    public static void m3272w(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3274w(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3274w(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3289e(th);
        }
    }

    /* renamed from: w */
    public static void m3271w(Throwable th) {
        m3274w(TAG, (String) null, th);
    }

    /* renamed from: w */
    public static void m3270w(Locale locale, String str, Object... objArr) {
        try {
            m3274w(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3289e(th);
        }
    }
}
