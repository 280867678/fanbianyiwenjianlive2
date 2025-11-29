package com.tencent.wxop.stat.common;

import android.util.Log;
import com.tencent.wxop.stat.AbstractC13425g;
import com.tencent.wxop.stat.StatConfig;
import com.xiaomi.mipush.sdk.C16737c;

/* loaded from: classes5.dex */
public final class StatLogger {

    /* renamed from: a */
    private String f46844a;

    /* renamed from: b */
    private boolean f46845b;

    /* renamed from: c */
    private int f46846c;

    public StatLogger() {
        this.f46844a = "default";
        this.f46845b = true;
        this.f46846c = 2;
    }

    public StatLogger(String str) {
        this.f46844a = "default";
        this.f46845b = true;
        this.f46846c = 2;
        this.f46844a = str;
    }

    /* renamed from: a */
    private String m26289a() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace == null) {
            return null;
        }
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (!stackTraceElement.isNativeMethod() && !stackTraceElement.getClassName().equals(Thread.class.getName()) && !stackTraceElement.getClassName().equals(getClass().getName())) {
                return "[" + Thread.currentThread().getName() + "(" + Thread.currentThread().getId() + "): " + stackTraceElement.getFileName() + C16737c.f52579I + stackTraceElement.getLineNumber() + "]";
            }
        }
        return null;
    }

    /* renamed from: d */
    public final void m26288d(Object obj) {
        if (isDebugEnable()) {
            debug(obj);
        }
    }

    public final void debug(Object obj) {
        String str;
        if (this.f46846c <= 3) {
            String a = m26289a();
            if (a == null) {
                str = obj.toString();
            } else {
                str = a + " - " + obj;
            }
            Log.d(this.f46844a, str);
            AbstractC13425g customLogger = StatConfig.getCustomLogger();
            if (customLogger != null) {
                customLogger.m26165e(str);
            }
        }
    }

    /* renamed from: e */
    public final void m26287e(Object obj) {
        if (isDebugEnable()) {
            error(obj);
        }
    }

    /* renamed from: e */
    public final void m26286e(Throwable th) {
        if (isDebugEnable()) {
            error(th);
        }
    }

    public final void error(Object obj) {
        String str;
        if (this.f46846c <= 6) {
            String a = m26289a();
            if (a == null) {
                str = obj.toString();
            } else {
                str = a + " - " + obj;
            }
            Log.e(this.f46844a, str);
            AbstractC13425g customLogger = StatConfig.getCustomLogger();
            if (customLogger != null) {
                customLogger.m26166d(str);
            }
        }
    }

    public final void error(Throwable th) {
        if (this.f46846c <= 6) {
            Log.e(this.f46844a, "", th);
            AbstractC13425g customLogger = StatConfig.getCustomLogger();
            if (customLogger != null) {
                customLogger.m26166d(th);
            }
        }
    }

    public final int getLogLevel() {
        return this.f46846c;
    }

    /* renamed from: i */
    public final void m26285i(Object obj) {
        if (isDebugEnable()) {
            info(obj);
        }
    }

    public final void info(Object obj) {
        String str;
        if (this.f46846c <= 4) {
            String a = m26289a();
            if (a == null) {
                str = obj.toString();
            } else {
                str = a + " - " + obj;
            }
            Log.i(this.f46844a, str);
            AbstractC13425g customLogger = StatConfig.getCustomLogger();
            if (customLogger != null) {
                customLogger.m26169a(str);
            }
        }
    }

    public final boolean isDebugEnable() {
        return this.f46845b;
    }

    public final void setDebugEnable(boolean z) {
        this.f46845b = z;
    }

    public final void setLogLevel(int i) {
        this.f46846c = i;
    }

    public final void setTag(String str) {
        this.f46844a = str;
    }

    /* renamed from: v */
    public final void m26284v(Object obj) {
        if (isDebugEnable()) {
            verbose(obj);
        }
    }

    public final void verbose(Object obj) {
        String str;
        if (this.f46846c <= 2) {
            String a = m26289a();
            if (a == null) {
                str = obj.toString();
            } else {
                str = a + " - " + obj;
            }
            Log.v(this.f46844a, str);
            AbstractC13425g customLogger = StatConfig.getCustomLogger();
            if (customLogger != null) {
                customLogger.m26168b(str);
            }
        }
    }

    /* renamed from: w */
    public final void m26283w(Object obj) {
        if (isDebugEnable()) {
            warn(obj);
        }
    }

    public final void warn(Object obj) {
        String str;
        if (this.f46846c <= 5) {
            String a = m26289a();
            if (a == null) {
                str = obj.toString();
            } else {
                str = a + " - " + obj;
            }
            Log.w(this.f46844a, str);
            AbstractC13425g customLogger = StatConfig.getCustomLogger();
            if (customLogger != null) {
                customLogger.m26167c(str);
            }
        }
    }
}
