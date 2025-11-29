package com.slzhibo.library.p018ui.view.widget.pop.util.log;

import android.text.TextUtils;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p429e.LogPrinterParser;

/* renamed from: com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog */
/* loaded from: classes2.dex */
public class PopupLog {

    /* renamed from: a */
    public static final AtomicBoolean f9162a = new AtomicBoolean(false);

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog$LogMethod */
    /* loaded from: classes2.dex */
    public enum LogMethod {
        i,
        d,
        w,
        e,
        v
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog$a */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C2964a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9168a = new int[LogMethod.values().length];

        static {
            try {
                f9168a[LogMethod.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9168a[LogMethod.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9168a[LogMethod.i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9168a[LogMethod.v.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9168a[LogMethod.w.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public static void m13486a(LogMethod logMethod, String str, Object... objArr) {
        if (m13480b()) {
            try {
                String b = m13477b(objArr);
                if (b.length() <= 4000) {
                    m13487a(logMethod, str, b);
                    return;
                }
                while (b.length() > 4000) {
                    b = b.replace(b.substring(0, 4000), "");
                    m13487a(logMethod, str, b);
                }
                m13487a(logMethod, str, b);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public static String m13477b(Object... objArr) {
        return m13479b(LogPrinterParser.m1642a(objArr));
    }

    /* renamed from: c */
    public static void m13476c(String str, Object... objArr) {
        m13486a(LogMethod.i, str, objArr);
    }

    /* renamed from: b */
    public static String m13479b(String str) {
        String str2;
        int i;
        StackTraceElement a = m13488a();
        String str3 = "unknown";
        if (a != null) {
            str3 = a.getFileName();
            str2 = a.getMethodName();
            i = a.getLineNumber();
        } else {
            i = -1;
            str2 = str3;
        }
        StringBuilder sb = new StringBuilder();
        String a2 = m13484a(str);
        sb.append("  (");
        sb.append(str3);
        sb.append(":");
        sb.append(i);
        sb.append(") #");
        sb.append(str2);
        sb.append("：");
        sb.append('\n');
        sb.append(a2);
        return sb.toString();
    }

    /* renamed from: a */
    public static void m13487a(LogMethod logMethod, String str, String str2) {
        if (m13480b()) {
            int i = C2964a.f9168a[logMethod.ordinal()];
            if (i == 1) {
                Log.d(str, str2);
            } else if (i == 2) {
                Log.e(str, str2);
            } else if (i == 3) {
                Log.i(str, str2);
            } else if (i == 4) {
                Log.v(str, str2);
            } else if (i != 5) {
                Log.i(str, str2);
            } else {
                Log.w(str, str2);
            }
        }
    }

    /* renamed from: a */
    public static StackTraceElement m13488a() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int a = m13481a(stackTrace, PopupLog.class);
        if (a == -1 && (a = m13481a(stackTrace, Logger.class)) == -1 && (a = m13481a(stackTrace, Log.class)) == -1) {
            return null;
        }
        return stackTrace[a];
    }

    /* renamed from: b */
    public static boolean m13480b() {
        return f9162a.get();
    }

    /* renamed from: b */
    public static void m13478b(String str, Object... objArr) {
        m13486a(LogMethod.e, str, objArr);
    }

    /* renamed from: a */
    public static int m13481a(StackTraceElement[] stackTraceElementArr, Class cls) {
        int i = -1;
        for (int i2 = 0; i2 < stackTraceElementArr.length; i2++) {
            if (TextUtils.equals(stackTraceElementArr[i2].getClassName(), cls.getName())) {
                i = i2;
            } else if (i > -1) {
                break;
            }
        }
        if (i == -1) {
            return i;
        }
        int i3 = i + 1;
        return i3 >= stackTraceElementArr.length ? stackTraceElementArr.length - 1 : i3;
    }

    /* renamed from: a */
    public static String m13484a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "json为空";
        }
        try {
            if (str.startsWith("{")) {
                str = "\n================JSON================\n" + new JSONObject(str).toString(2) + "\n================JSON================\n";
            } else if (str.startsWith("[")) {
                str = "\n================JSONARRAY================\n" + new JSONArray(str).toString(4) + "\n================JSONARRAY================\n";
            }
        } catch (JSONException unused) {
        }
        return str;
    }

    /* renamed from: a */
    public static void m13485a(Object obj) {
        m13476c("BasePopup", obj);
    }

    /* renamed from: a */
    public static void m13483a(String str, Object... objArr) {
        m13486a(LogMethod.d, str, objArr);
    }

    /* renamed from: a */
    public static void m13482a(Object... objArr) {
        m13478b("BasePopup", objArr);
    }
}
