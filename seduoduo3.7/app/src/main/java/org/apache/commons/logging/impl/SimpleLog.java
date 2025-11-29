package org.apache.commons.logging.impl;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogConfigurationException;

/* loaded from: classes3.dex */
public class SimpleLog implements Log, Serializable {

    /* renamed from: a */
    public static final Properties f42534a = new Properties();

    /* renamed from: b */
    public static volatile boolean f42535b;

    /* renamed from: c */
    public static volatile boolean f42536c;

    /* renamed from: d */
    public static volatile boolean f42537d;

    /* renamed from: e */
    public static volatile String f42538e;

    /* renamed from: f */
    public static DateFormat f42539f;

    /* renamed from: g */
    public static /* synthetic */ Class f42540g;

    /* renamed from: h */
    public static /* synthetic */ Class f42541h;

    /* renamed from: i */
    public volatile String f42542i;

    /* renamed from: j */
    public volatile int f42543j;

    /* renamed from: k */
    public volatile String f42544k;

    static {
        f42535b = false;
        f42536c = true;
        f42537d = false;
        f42538e = "yyyy/MM/dd HH:mm:ss:SSS zzz";
        f42539f = null;
        InputStream b = m2134b("simplelog.properties");
        if (b != null) {
            try {
                f42534a.load(b);
                b.close();
            } catch (IOException unused) {
            }
        }
        f42535b = m2139a("org.apache.commons.logging.simplelog.showlogname", f42535b);
        f42536c = m2139a("org.apache.commons.logging.simplelog.showShortLogname", f42536c);
        f42537d = m2139a("org.apache.commons.logging.simplelog.showdatetime", f42537d);
        if (f42537d) {
            f42538e = m2140a("org.apache.commons.logging.simplelog.dateTimeFormat", f42538e);
            try {
                f42539f = new SimpleDateFormat(f42538e);
            } catch (IllegalArgumentException unused2) {
                f42538e = "yyyy/MM/dd HH:mm:ss:SSS zzz";
                f42539f = new SimpleDateFormat(f42538e);
            }
        }
    }

    /* renamed from: a */
    public static String m2140a(String str, String str2) {
        String c = m2130c(str);
        return c == null ? str2 : c;
    }

    /* renamed from: c */
    public static String m2130c(String str) {
        String str2;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        return str2 == null ? f42534a.getProperty(str) : str2;
    }

    /* renamed from: h */
    public static ClassLoader m2123h() {
        Class cls;
        ClassLoader classLoader = null;
        try {
            if (f42540g == null) {
                cls = m2141a("java.lang.Thread");
                f42540g = cls;
            } else {
                cls = f42540g;
            }
            try {
                classLoader = (ClassLoader) cls.getMethod("getContextClassLoader", null).invoke(Thread.currentThread(), null);
            } catch (InvocationTargetException e) {
                if (!(e.getTargetException() instanceof SecurityException)) {
                    throw new LogConfigurationException("Unexpected InvocationTargetException", e.getTargetException());
                }
            }
        } catch (IllegalAccessException | NoSuchMethodException unused) {
        }
        if (classLoader != null) {
            return classLoader;
        }
        Class cls2 = f42541h;
        if (cls2 == null) {
            cls2 = m2141a("org.apache.commons.logging.impl.SimpleLog");
            f42541h = cls2;
        }
        return cls2.getClassLoader();
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public final void mo2135b(Object obj, Throwable th) {
        if (m2145a(2)) {
            m2144a(2, obj, th);
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: d */
    public final void mo2128d(Object obj) {
        if (m2145a(4)) {
            m2144a(4, obj, null);
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: e */
    public final void mo2126e(Object obj) {
        if (m2145a(1)) {
            m2144a(1, obj, null);
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: f */
    public final boolean mo2125f() {
        return m2145a(5);
    }

    /* renamed from: a */
    public static boolean m2139a(String str, boolean z) {
        String c = m2130c(str);
        return c == null ? z : "true".equalsIgnoreCase(c);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public final void mo2136b(Object obj) {
        if (m2145a(3)) {
            m2144a(3, obj, null);
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public final void mo2131c(Object obj, Throwable th) {
        if (m2145a(4)) {
            m2144a(4, obj, th);
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: d */
    public final boolean mo2129d() {
        return m2145a(3);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: e */
    public final boolean mo2127e() {
        return m2145a(1);
    }

    /* renamed from: a */
    public void m2144a(int i, Object obj, Throwable th) {
        String format;
        StringBuffer stringBuffer = new StringBuffer();
        if (f42537d) {
            Date date = new Date();
            synchronized (f42539f) {
                format = f42539f.format(date);
            }
            stringBuffer.append(format);
            stringBuffer.append(" ");
        }
        switch (i) {
            case 1:
                stringBuffer.append("[TRACE] ");
                break;
            case 2:
                stringBuffer.append("[DEBUG] ");
                break;
            case 3:
                stringBuffer.append("[INFO] ");
                break;
            case 4:
                stringBuffer.append("[WARN] ");
                break;
            case 5:
                stringBuffer.append("[ERROR] ");
                break;
            case 6:
                stringBuffer.append("[FATAL] ");
                break;
        }
        if (f42536c) {
            if (this.f42544k == null) {
                String substring = this.f42542i.substring(this.f42542i.lastIndexOf(".") + 1);
                this.f42544k = substring.substring(substring.lastIndexOf("/") + 1);
            }
            stringBuffer.append(String.valueOf(this.f42544k));
            stringBuffer.append(" - ");
        } else if (f42535b) {
            stringBuffer.append(String.valueOf(this.f42542i));
            stringBuffer.append(" - ");
        }
        stringBuffer.append(String.valueOf(obj));
        if (th != null) {
            stringBuffer.append(" <");
            stringBuffer.append(th.toString());
            stringBuffer.append(">");
            StringWriter stringWriter = new StringWriter(1024);
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            printWriter.close();
            stringBuffer.append(stringWriter.toString());
        }
        m2138a(stringBuffer);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public final boolean mo2137b() {
        return m2145a(4);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public final void mo2132c(Object obj) {
        if (m2145a(5)) {
            m2144a(5, obj, null);
        }
    }

    /* renamed from: b */
    public static InputStream m2134b(final String str) {
        return (InputStream) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.commons.logging.impl.SimpleLog.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                ClassLoader h = SimpleLog.m2123h();
                if (h != null) {
                    return h.getResourceAsStream(str);
                }
                return ClassLoader.getSystemResourceAsStream(str);
            }
        });
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public final boolean mo2133c() {
        return m2145a(2);
    }

    /* renamed from: a */
    public void m2138a(StringBuffer stringBuffer) {
        System.err.println(stringBuffer.toString());
    }

    /* renamed from: a */
    public boolean m2145a(int i) {
        return i >= this.f42543j;
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: a */
    public final void mo2143a(Object obj) {
        if (m2145a(2)) {
            m2144a(2, obj, null);
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: a */
    public final void mo2142a(Object obj, Throwable th) {
        if (m2145a(5)) {
            m2144a(5, obj, th);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Class m2141a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }
}
