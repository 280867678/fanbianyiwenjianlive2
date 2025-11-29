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
    public static void m10335d(Locale locale, String str, Object... objArr) {
        try {
            m10339d(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m10330e(th);
        }
    }

    /* renamed from: e */
    public static void m10329e(Locale locale, String str, Object... objArr) {
        try {
            m10333e(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m10330e(th);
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
    public static void m10323i(Locale locale, String str, Object... objArr) {
        try {
            m10327i(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m10330e(th);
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
                    i2 = LOG_MAXLENGTH + i2;
                    i3++;
                    i4 = i2;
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
            } else if (i == 5) {
                Log.e(str, stackTrace);
            }
        }
    }

    /* renamed from: v */
    public static void m10317v(Locale locale, String str, Object... objArr) {
        try {
            m10321v(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m10330e(th);
        }
    }

    /* renamed from: w */
    public static void m10311w(Locale locale, String str, Object... objArr) {
        try {
            m10315w(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m10330e(th);
        }
    }

    /* renamed from: d */
    public static void m10337d(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m10339d(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m10339d(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m10330e(th);
        }
    }

    /* renamed from: e */
    public static void m10331e(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m10333e(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m10333e(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m10330e(th);
        }
    }

    /* renamed from: i */
    public static void m10325i(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m10327i(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m10327i(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m10330e(th);
        }
    }

    /* renamed from: v */
    public static void m10319v(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m10321v(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m10321v(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m10330e(th);
        }
    }

    /* renamed from: w */
    public static void m10313w(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m10315w(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m10315w(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m10330e(th);
        }
    }

    /* renamed from: d */
    public static void m10336d(Throwable th) {
        m10339d(TAG, (String) null, th);
    }

    /* renamed from: e */
    public static void m10330e(Throwable th) {
        m10333e(TAG, (String) null, th);
    }

    /* renamed from: i */
    public static void m10324i(Throwable th) {
        m10327i(TAG, (String) null, th);
    }

    /* renamed from: v */
    public static void m10318v(Throwable th) {
        m10321v(TAG, (String) null, th);
    }

    /* renamed from: w */
    public static void m10312w(Throwable th) {
        m10315w(TAG, (String) null, th);
    }

    /* renamed from: d */
    public static void m10338d(String str, Throwable th) {
        m10339d(TAG, str, th);
    }

    /* renamed from: e */
    public static void m10332e(String str, Throwable th) {
        m10333e(TAG, str, th);
    }

    /* renamed from: i */
    public static void m10326i(String str, Throwable th) {
        m10327i(TAG, str, th);
    }

    /* renamed from: v */
    public static void m10320v(String str, Throwable th) {
        m10321v(TAG, str, th);
    }

    /* renamed from: w */
    public static void m10314w(String str, Throwable th) {
        m10315w(TAG, str, th);
    }

    /* renamed from: d */
    public static void m10340d(String str) {
        m10339d(TAG, str, (Throwable) null);
    }

    /* renamed from: e */
    public static void m10334e(String str) {
        m10333e(TAG, str, (Throwable) null);
    }

    /* renamed from: i */
    public static void m10328i(String str) {
        m10327i(TAG, str, (Throwable) null);
    }

    /* renamed from: v */
    public static void m10322v(String str) {
        m10321v(TAG, str, (Throwable) null);
    }

    /* renamed from: w */
    public static void m10316w(String str) {
        m10315w(TAG, str, (Throwable) null);
    }

    /* renamed from: d */
    public static void m10339d(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(2, str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m10333e(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(5, str, str2, th);
        }
    }

    /* renamed from: i */
    public static void m10327i(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(3, str, str2, th);
        }
    }

    /* renamed from: v */
    public static void m10321v(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(1, str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m10315w(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(4, str, str2, th);
        }
    }
}
