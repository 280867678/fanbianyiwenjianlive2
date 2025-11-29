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
    public static void m10365d(Locale locale, String str, Object... objArr) {
        try {
            m10369d(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m10360e(th);
        }
    }

    /* renamed from: e */
    public static void m10359e(Locale locale, String str, Object... objArr) {
        try {
            m10363e(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m10360e(th);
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
    public static void m10353i(Locale locale, String str, Object... objArr) {
        try {
            m10357i(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m10360e(th);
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
    public static void m10347v(Locale locale, String str, Object... objArr) {
        try {
            m10351v(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m10360e(th);
        }
    }

    /* renamed from: w */
    public static void m10341w(Locale locale, String str, Object... objArr) {
        try {
            m10345w(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m10360e(th);
        }
    }

    /* renamed from: d */
    public static void m10367d(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m10369d(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m10369d(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m10360e(th);
        }
    }

    /* renamed from: e */
    public static void m10361e(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m10363e(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m10363e(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m10360e(th);
        }
    }

    /* renamed from: i */
    public static void m10355i(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m10357i(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m10357i(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m10360e(th);
        }
    }

    /* renamed from: v */
    public static void m10349v(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m10351v(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m10351v(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m10360e(th);
        }
    }

    /* renamed from: w */
    public static void m10343w(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m10345w(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m10345w(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m10360e(th);
        }
    }

    /* renamed from: d */
    public static void m10366d(Throwable th) {
        m10369d(TAG, (String) null, th);
    }

    /* renamed from: e */
    public static void m10360e(Throwable th) {
        m10363e(TAG, (String) null, th);
    }

    /* renamed from: i */
    public static void m10354i(Throwable th) {
        m10357i(TAG, (String) null, th);
    }

    /* renamed from: v */
    public static void m10348v(Throwable th) {
        m10351v(TAG, (String) null, th);
    }

    /* renamed from: w */
    public static void m10342w(Throwable th) {
        m10345w(TAG, (String) null, th);
    }

    /* renamed from: d */
    public static void m10368d(String str, Throwable th) {
        m10369d(TAG, str, th);
    }

    /* renamed from: e */
    public static void m10362e(String str, Throwable th) {
        m10363e(TAG, str, th);
    }

    /* renamed from: i */
    public static void m10356i(String str, Throwable th) {
        m10357i(TAG, str, th);
    }

    /* renamed from: v */
    public static void m10350v(String str, Throwable th) {
        m10351v(TAG, str, th);
    }

    /* renamed from: w */
    public static void m10344w(String str, Throwable th) {
        m10345w(TAG, str, th);
    }

    /* renamed from: d */
    public static void m10370d(String str) {
        m10369d(TAG, str, (Throwable) null);
    }

    /* renamed from: e */
    public static void m10364e(String str) {
        m10363e(TAG, str, (Throwable) null);
    }

    /* renamed from: i */
    public static void m10358i(String str) {
        m10357i(TAG, str, (Throwable) null);
    }

    /* renamed from: v */
    public static void m10352v(String str) {
        m10351v(TAG, str, (Throwable) null);
    }

    /* renamed from: w */
    public static void m10346w(String str) {
        m10345w(TAG, str, (Throwable) null);
    }

    /* renamed from: d */
    public static void m10369d(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(2, str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m10363e(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(5, str, str2, th);
        }
    }

    /* renamed from: i */
    public static void m10357i(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(3, str, str2, th);
        }
    }

    /* renamed from: v */
    public static void m10351v(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(1, str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m10345w(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(4, str, str2, th);
        }
    }
}
