package com.umeng.commonsdk.statistics.common;

import android.text.TextUtils;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes2.dex */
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
    public static void m3269d(String str) {
        m3268d(TAG, str, (Throwable) null);
    }

    /* renamed from: d */
    public static void m3268d(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(2, str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m3267d(String str, Throwable th) {
        m3268d(TAG, str, th);
    }

    /* renamed from: d */
    public static void m3266d(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3268d(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3268d(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3259e(th);
        }
    }

    /* renamed from: d */
    public static void m3265d(Throwable th) {
        m3268d(TAG, (String) null, th);
    }

    /* renamed from: d */
    public static void m3264d(Locale locale, String str, Object... objArr) {
        try {
            m3268d(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3259e(th);
        }
    }

    /* renamed from: e */
    public static void m3263e(String str) {
        m3262e(TAG, str, (Throwable) null);
    }

    /* renamed from: e */
    public static void m3262e(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(5, str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m3261e(String str, Throwable th) {
        m3262e(TAG, str, th);
    }

    /* renamed from: e */
    public static void m3260e(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3262e(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3262e(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3259e(th);
        }
    }

    /* renamed from: e */
    public static void m3259e(Throwable th) {
        m3262e(TAG, (String) null, th);
    }

    /* renamed from: e */
    public static void m3258e(Locale locale, String str, Object... objArr) {
        try {
            m3262e(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3259e(th);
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
    public static void m3257i(String str) {
        m3256i(TAG, str, (Throwable) null);
    }

    /* renamed from: i */
    public static void m3256i(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(3, str, str2, th);
        }
    }

    /* renamed from: i */
    public static void m3255i(String str, Throwable th) {
        m3256i(TAG, str, th);
    }

    /* renamed from: i */
    public static void m3254i(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3256i(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3256i(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3259e(th);
        }
    }

    /* renamed from: i */
    public static void m3253i(Throwable th) {
        m3256i(TAG, (String) null, th);
    }

    /* renamed from: i */
    public static void m3252i(Locale locale, String str, Object... objArr) {
        try {
            m3256i(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3259e(th);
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
    public static void m3251v(String str) {
        m3250v(TAG, str, (Throwable) null);
    }

    /* renamed from: v */
    public static void m3250v(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(1, str, str2, th);
        }
    }

    /* renamed from: v */
    public static void m3249v(String str, Throwable th) {
        m3250v(TAG, str, th);
    }

    /* renamed from: v */
    public static void m3248v(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3250v(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3250v(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3259e(th);
        }
    }

    /* renamed from: v */
    public static void m3247v(Throwable th) {
        m3250v(TAG, (String) null, th);
    }

    /* renamed from: v */
    public static void m3246v(Locale locale, String str, Object... objArr) {
        try {
            m3250v(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3259e(th);
        }
    }

    /* renamed from: w */
    public static void m3245w(String str) {
        m3244w(TAG, str, (Throwable) null);
    }

    /* renamed from: w */
    public static void m3244w(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(4, str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m3243w(String str, Throwable th) {
        m3244w(TAG, str, th);
    }

    /* renamed from: w */
    public static void m3242w(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m3244w(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m3244w(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m3259e(th);
        }
    }

    /* renamed from: w */
    public static void m3241w(Throwable th) {
        m3244w(TAG, (String) null, th);
    }

    /* renamed from: w */
    public static void m3240w(Locale locale, String str, Object... objArr) {
        try {
            m3244w(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m3259e(th);
        }
    }
}
