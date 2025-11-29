package com.umeng.commonsdk.statistics.common;

import android.text.TextUtils;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes.dex */
public class ULog {
    public static boolean DEBUG = false;
    private static final int LEVEL_DEBUG = 2;
    private static final int LEVEL_ERROR = 5;
    private static final int LEVEL_INFO = 3;
    private static final int LEVEL_VERBOSE = 1;
    private static final int LEVEL_WARN = 4;
    private static int LOG_MAXLENGTH = 2000;
    private static String TAG = "ULog";

    private ULog() {
    }

    /* renamed from: d */
    public static void m3140d(String str) {
        m3139d(TAG, str, (Throwable) null);
    }

    /* renamed from: d */
    public static void m3139d(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(2, str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m3138d(String str, Throwable th) {
        m3139d(TAG, str, th);
    }

    /* renamed from: d */
    public static void m3137d(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3139d(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3139d(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3130e(th);
        }
    }

    /* renamed from: d */
    public static void m3136d(Throwable th) {
        m3139d(TAG, (String) null, th);
    }

    /* renamed from: d */
    public static void m3135d(Locale locale, String str, Object... objArr) {
        try {
            m3139d(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3130e(th);
        }
    }

    /* renamed from: e */
    public static void m3134e(String str) {
        m3133e(TAG, str, (Throwable) null);
    }

    /* renamed from: e */
    public static void m3133e(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(5, str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m3132e(String str, Throwable th) {
        m3133e(TAG, str, th);
    }

    /* renamed from: e */
    public static void m3131e(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3133e(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3133e(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3130e(th);
        }
    }

    /* renamed from: e */
    public static void m3130e(Throwable th) {
        m3133e(TAG, (String) null, th);
    }

    /* renamed from: e */
    public static void m3129e(Locale locale, String str, Object... objArr) {
        try {
            m3133e(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3130e(th);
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
    public static void m3128i(String str) {
        m3127i(TAG, str, (Throwable) null);
    }

    /* renamed from: i */
    public static void m3127i(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(3, str, str2, th);
        }
    }

    /* renamed from: i */
    public static void m3126i(String str, Throwable th) {
        m3127i(TAG, str, th);
    }

    /* renamed from: i */
    public static void m3125i(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3127i(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3127i(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3130e(th);
        }
    }

    /* renamed from: i */
    public static void m3124i(Throwable th) {
        m3127i(TAG, (String) null, th);
    }

    /* renamed from: i */
    public static void m3123i(Locale locale, String str, Object... objArr) {
        try {
            m3127i(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3130e(th);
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
    public static void m3122v(String str) {
        m3121v(TAG, str, (Throwable) null);
    }

    /* renamed from: v */
    public static void m3121v(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(1, str, str2, th);
        }
    }

    /* renamed from: v */
    public static void m3120v(String str, Throwable th) {
        m3121v(TAG, str, th);
    }

    /* renamed from: v */
    public static void m3119v(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3121v(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3121v(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3130e(th);
        }
    }

    /* renamed from: v */
    public static void m3118v(Throwable th) {
        m3121v(TAG, (String) null, th);
    }

    /* renamed from: v */
    public static void m3117v(Locale locale, String str, Object... objArr) {
        try {
            m3121v(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3130e(th);
        }
    }

    /* renamed from: w */
    public static void m3116w(String str) {
        m3115w(TAG, str, (Throwable) null);
    }

    /* renamed from: w */
    public static void m3115w(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(4, str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m3114w(String str, Throwable th) {
        m3115w(TAG, str, th);
    }

    /* renamed from: w */
    public static void m3113w(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3115w(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3115w(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3130e(th);
        }
    }

    /* renamed from: w */
    public static void m3112w(Throwable th) {
        m3115w(TAG, (String) null, th);
    }

    /* renamed from: w */
    public static void m3111w(Locale locale, String str, Object... objArr) {
        try {
            m3115w(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3130e(th);
        }
    }
}
