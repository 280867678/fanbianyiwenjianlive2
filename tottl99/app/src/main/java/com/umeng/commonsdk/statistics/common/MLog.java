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
    public static void m29096d(String str) {
        m29097d(TAG, str, (Throwable) null);
    }

    /* renamed from: d */
    public static void m29097d(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(2, str, str2, th);
        }
    }

    /* renamed from: d */
    public static void m29098d(String str, Throwable th) {
        m29097d(TAG, str, th);
    }

    /* renamed from: d */
    public static void m29099d(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m29097d(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m29097d(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m29106e(th);
        }
    }

    /* renamed from: d */
    public static void m29100d(Throwable th) {
        m29097d(TAG, (String) null, th);
    }

    /* renamed from: d */
    public static void m29101d(Locale locale, String str, Object... objArr) {
        try {
            m29097d(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m29106e(th);
        }
    }

    /* renamed from: e */
    public static void m29102e(String str) {
        m29103e(TAG, str, (Throwable) null);
    }

    /* renamed from: e */
    public static void m29103e(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(5, str, str2, th);
        }
    }

    /* renamed from: e */
    public static void m29104e(String str, Throwable th) {
        m29103e(TAG, str, th);
    }

    /* renamed from: e */
    public static void m29105e(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m29103e(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m29103e(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m29106e(th);
        }
    }

    /* renamed from: e */
    public static void m29106e(Throwable th) {
        m29103e(TAG, (String) null, th);
    }

    /* renamed from: e */
    public static void m29107e(Locale locale, String str, Object... objArr) {
        try {
            m29103e(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m29106e(th);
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
    public static void m29108i(String str) {
        m29109i(TAG, str, (Throwable) null);
    }

    /* renamed from: i */
    public static void m29109i(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(3, str, str2, th);
        }
    }

    /* renamed from: i */
    public static void m29110i(String str, Throwable th) {
        m29109i(TAG, str, th);
    }

    /* renamed from: i */
    public static void m29111i(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m29109i(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m29109i(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m29106e(th);
        }
    }

    /* renamed from: i */
    public static void m29112i(Throwable th) {
        m29109i(TAG, (String) null, th);
    }

    /* renamed from: i */
    public static void m29113i(Locale locale, String str, Object... objArr) {
        try {
            m29109i(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m29106e(th);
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
    public static void m29114v(String str) {
        m29115v(TAG, str, (Throwable) null);
    }

    /* renamed from: v */
    public static void m29115v(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(1, str, str2, th);
        }
    }

    /* renamed from: v */
    public static void m29116v(String str, Throwable th) {
        m29115v(TAG, str, th);
    }

    /* renamed from: v */
    public static void m29117v(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m29115v(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m29115v(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m29106e(th);
        }
    }

    /* renamed from: v */
    public static void m29118v(Throwable th) {
        m29115v(TAG, (String) null, th);
    }

    /* renamed from: v */
    public static void m29119v(Locale locale, String str, Object... objArr) {
        try {
            m29115v(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m29106e(th);
        }
    }

    /* renamed from: w */
    public static void m29120w(String str) {
        m29121w(TAG, str, (Throwable) null);
    }

    /* renamed from: w */
    public static void m29121w(String str, String str2, Throwable th) {
        if (DEBUG) {
            print(4, str, str2, th);
        }
    }

    /* renamed from: w */
    public static void m29122w(String str, Throwable th) {
        m29121w(TAG, str, th);
    }

    /* renamed from: w */
    public static void m29123w(String str, Object... objArr) {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m29121w(TAG, new Formatter().format(str, objArr).toString(), (Throwable) null);
                return;
            }
            if (objArr != null) {
                str2 = (String) objArr[0];
            }
            m29121w(str, str2, (Throwable) null);
        } catch (Throwable th) {
            m29106e(th);
        }
    }

    /* renamed from: w */
    public static void m29124w(Throwable th) {
        m29121w(TAG, (String) null, th);
    }

    /* renamed from: w */
    public static void m29125w(Locale locale, String str, Object... objArr) {
        try {
            m29121w(TAG, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m29106e(th);
        }
    }
}
