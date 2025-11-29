package com.umeng.commonsdk.statistics.common;

import android.text.TextUtils;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes.dex */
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
    public static void m3170d(String str) {
        m3169d(TAG, str, (Throwable) null);
    }

    /* renamed from: d */
    public static void m3169d(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(2, str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m3168d(String str, Throwable th) {
        m3169d(TAG, str, th);
    }

    /* renamed from: d */
    public static void m3167d(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3169d(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3169d(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3160e(th);
        }
    }

    /* renamed from: d */
    public static void m3166d(Throwable th) {
        m3169d(TAG, (String) null, th);
    }

    /* renamed from: d */
    public static void m3165d(Locale locale, String str, Object... objArr) {
        try {
            m3169d(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3160e(th);
        }
    }

    /* renamed from: e */
    public static void m3164e(String str) {
        m3163e(TAG, str, (Throwable) null);
    }

    /* renamed from: e */
    public static void m3163e(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(5, str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m3162e(String str, Throwable th) {
        m3163e(TAG, str, th);
    }

    /* renamed from: e */
    public static void m3161e(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3163e(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3163e(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3160e(th);
        }
    }

    /* renamed from: e */
    public static void m3160e(Throwable th) {
        m3163e(TAG, (String) null, th);
    }

    /* renamed from: e */
    public static void m3159e(Locale locale, String str, Object... objArr) {
        try {
            m3163e(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3160e(th);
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
    public static void m3158i(String str) {
        m3157i(TAG, str, (Throwable) null);
    }

    /* renamed from: i */
    public static void m3157i(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(3, str, str2, th);
        }
    }

    /* renamed from: i */
    public static void m3156i(String str, Throwable th) {
        m3157i(TAG, str, th);
    }

    /* renamed from: i */
    public static void m3155i(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3157i(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3157i(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3160e(th);
        }
    }

    /* renamed from: i */
    public static void m3154i(Throwable th) {
        m3157i(TAG, (String) null, th);
    }

    /* renamed from: i */
    public static void m3153i(Locale locale, String str, Object... objArr) {
        try {
            m3157i(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3160e(th);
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
    public static void m3152v(String str) {
        m3151v(TAG, str, (Throwable) null);
    }

    /* renamed from: v */
    public static void m3151v(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(1, str, str2, th);
        }
    }

    /* renamed from: v */
    public static void m3150v(String str, Throwable th) {
        m3151v(TAG, str, th);
    }

    /* renamed from: v */
    public static void m3149v(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3151v(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3151v(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3160e(th);
        }
    }

    /* renamed from: v */
    public static void m3148v(Throwable th) {
        m3151v(TAG, (String) null, th);
    }

    /* renamed from: v */
    public static void m3147v(Locale locale, String str, Object... objArr) {
        try {
            m3151v(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3160e(th);
        }
    }

    /* renamed from: w */
    public static void m3146w(String str) {
        m3145w(TAG, str, (Throwable) null);
    }

    /* renamed from: w */
    public static void m3145w(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(4, str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m3144w(String str, Throwable th) {
        m3145w(TAG, str, th);
    }

    /* renamed from: w */
    public static void m3143w(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3145w(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3145w(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3160e(th);
        }
    }

    /* renamed from: w */
    public static void m3142w(Throwable th) {
        m3145w(TAG, (String) null, th);
    }

    /* renamed from: w */
    public static void m3141w(Locale locale, String str, Object... objArr) {
        try {
            m3145w(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3160e(th);
        }
    }
}
