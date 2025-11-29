package com.tencent.qcloud.core.logger;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class QCloudLogger {
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    public static final List<LogAdapter> logAdapters = new ArrayList();
    public static final AndroidLogcatAdapter logcatAdapter = new AndroidLogcatAdapter();

    static {
        logAdapters.add(logcatAdapter);
    }

    public static void addAdapter(LogAdapter logAdapter) {
        if (logAdapter != null) {
            synchronized (LogAdapter.class) {
                boolean z = false;
                Iterator<LogAdapter> it = logAdapters.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().getClass().equals(logAdapter.getClass())) {
                            z = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (!z) {
                    logAdapters.add(logAdapter);
                }
            }
        }
    }

    /* renamed from: d */
    public static void m12412d(String str, String str2, Object... objArr) {
        print(3, str, null, str2, objArr);
    }

    /* renamed from: e */
    public static void m12410e(String str, String str2, Object... objArr) {
        print(6, str, null, str2, objArr);
    }

    public static <T extends LogAdapter> T getAdapter(Class<T> cls) {
        synchronized (LogAdapter.class) {
            Iterator<LogAdapter> it = logAdapters.iterator();
            while (it.hasNext()) {
                T t = (T) it.next();
                if (t.getClass().equals(cls)) {
                    return t;
                }
            }
            return null;
        }
    }

    /* renamed from: i */
    public static void m12408i(String str, String str2, Object... objArr) {
        print(4, str, null, str2, objArr);
    }

    public static boolean isLoggableOnLogcat(int i, String str) {
        return logcatAdapter.isLoggable(i, str);
    }

    public static void print(int i, String str, Throwable th, String str2, Object... objArr) {
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    str2 = String.format(str2, objArr);
                }
            } catch (Exception unused) {
                str2 = str2 + ": !!!! Log format exception: ";
            }
        }
        synchronized (LogAdapter.class) {
            for (LogAdapter logAdapter : logAdapters) {
                if (logAdapter.isLoggable(i, str)) {
                    logAdapter.log(i, str, str2, th);
                }
            }
        }
    }

    /* renamed from: v */
    public static void m12406v(String str, String str2, Object... objArr) {
        print(2, str, null, str2, objArr);
    }

    /* renamed from: w */
    public static void m12404w(String str, String str2, Object... objArr) {
        print(5, str, null, str2, objArr);
    }

    /* renamed from: d */
    public static void m12411d(String str, Throwable th, String str2, Object... objArr) {
        print(3, str, th, str2, objArr);
    }

    /* renamed from: e */
    public static void m12409e(String str, Throwable th, String str2, Object... objArr) {
        print(6, str, th, str2, objArr);
    }

    /* renamed from: i */
    public static void m12407i(String str, Throwable th, String str2, Object... objArr) {
        print(4, str, th, str2, objArr);
    }

    /* renamed from: v */
    public static void m12405v(String str, Throwable th, String str2, Object... objArr) {
        print(2, str, th, str2, objArr);
    }

    /* renamed from: w */
    public static void m12403w(String str, Throwable th, String str2, Object... objArr) {
        print(5, str, th, str2, objArr);
    }
}
