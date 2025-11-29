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
    public static void m29126d(String str) {
        m29127d(TAG, str, (Throwable) null);
    }

    /* renamed from: d */
    public static void m29127d(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(2, str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m29128d(String str, Throwable th) {
        m29127d(TAG, str, th);
    }

    /* renamed from: d */
    public static void m29129d(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m29127d(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m29127d(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m29136e(th);
        }
    }

    /* renamed from: d */
    public static void m29130d(Throwable th) {
        m29127d(TAG, (String) null, th);
    }

    /* renamed from: d */
    public static void m29131d(Locale locale, String str, Object... objArr) {
        try {
            m29127d(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m29136e(th);
        }
    }

    /* renamed from: e */
    public static void m29132e(String str) {
        m29133e(TAG, str, (Throwable) null);
    }

    /* renamed from: e */
    public static void m29133e(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(5, str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m29134e(String str, Throwable th) {
        m29133e(TAG, str, th);
    }

    /* renamed from: e */
    public static void m29135e(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m29133e(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m29133e(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m29136e(th);
        }
    }

    /* renamed from: e */
    public static void m29136e(Throwable th) {
        m29133e(TAG, (String) null, th);
    }

    /* renamed from: e */
    public static void m29137e(Locale locale, String str, Object... objArr) {
        try {
            m29133e(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m29136e(th);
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
    public static void m29138i(String str) {
        m29139i(TAG, str, (Throwable) null);
    }

    /* renamed from: i */
    public static void m29139i(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(3, str, str2, th);
        }
    }

    /* renamed from: i */
    public static void m29140i(String str, Throwable th) {
        m29139i(TAG, str, th);
    }

    /* renamed from: i */
    public static void m29141i(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m29139i(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m29139i(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m29136e(th);
        }
    }

    /* renamed from: i */
    public static void m29142i(Throwable th) {
        m29139i(TAG, (String) null, th);
    }

    /* renamed from: i */
    public static void m29143i(Locale locale, String str, Object... objArr) {
        try {
            m29139i(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m29136e(th);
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
    public static void m29144v(String str) {
        m29145v(TAG, str, (Throwable) null);
    }

    /* renamed from: v */
    public static void m29145v(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(1, str, str2, th);
        }
    }

    /* renamed from: v */
    public static void m29146v(String str, Throwable th) {
        m29145v(TAG, str, th);
    }

    /* renamed from: v */
    public static void m29147v(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m29145v(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m29145v(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m29136e(th);
        }
    }

    /* renamed from: v */
    public static void m29148v(Throwable th) {
        m29145v(TAG, (String) null, th);
    }

    /* renamed from: v */
    public static void m29149v(Locale locale, String str, Object... objArr) {
        try {
            m29145v(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m29136e(th);
        }
    }

    /* renamed from: w */
    public static void m29150w(String str) {
        m29151w(TAG, str, (Throwable) null);
    }

    /* renamed from: w */
    public static void m29151w(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(4, str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m29152w(String str, Throwable th) {
        m29151w(TAG, str, th);
    }

    /* renamed from: w */
    public static void m29153w(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m29151w(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m29151w(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m29136e(th);
        }
    }

    /* renamed from: w */
    public static void m29154w(Throwable th) {
        m29151w(TAG, (String) null, th);
    }

    /* renamed from: w */
    public static void m29155w(Locale locale, String str, Object... objArr) {
        try {
            m29151w(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m29136e(th);
        }
    }
}
