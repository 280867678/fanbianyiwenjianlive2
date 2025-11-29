package org.apache.commons.logging.impl;

import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import org.apache.commons.logging.Log;

/* loaded from: classes3.dex */
public class Jdk13LumberjackLogger implements Log, Serializable {

    /* renamed from: a */
    public static final Level f42496a = Level.FINE;

    /* renamed from: b */
    public transient Logger f42497b;

    /* renamed from: c */
    public String f42498c;

    /* renamed from: d */
    public String f42499d;

    /* renamed from: e */
    public String f42500e;

    /* renamed from: f */
    public boolean f42501f;

    /* renamed from: a */
    public final void m2178a(Level level, String str, Throwable th) {
        if (m2176h().isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, str);
            if (!this.f42501f) {
                m2177g();
            }
            logRecord.setSourceClassName(this.f42499d);
            logRecord.setSourceMethodName(this.f42500e);
            if (th != null) {
                logRecord.setThrown(th);
            }
            m2176h().log(logRecord);
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public void mo2135b(Object obj, Throwable th) {
        m2178a(Level.FINE, String.valueOf(obj), th);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public void mo2132c(Object obj) {
        m2178a(Level.SEVERE, String.valueOf(obj), null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: d */
    public boolean mo2129d() {
        return m2176h().isLoggable(Level.INFO);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: e */
    public boolean mo2127e() {
        return m2176h().isLoggable(Level.FINEST);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: f */
    public boolean mo2125f() {
        return m2176h().isLoggable(Level.SEVERE);
    }

    /* renamed from: g */
    public final void m2177g() {
        try {
            Throwable th = new Throwable();
            th.fillInStackTrace();
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            StringTokenizer stringTokenizer = new StringTokenizer(stringWriter.getBuffer().toString(), "\n");
            stringTokenizer.nextToken();
            String nextToken = stringTokenizer.nextToken();
            while (nextToken.indexOf(getClass().getName()) == -1) {
                nextToken = stringTokenizer.nextToken();
            }
            while (nextToken.indexOf(getClass().getName()) >= 0) {
                nextToken = stringTokenizer.nextToken();
            }
            String substring = nextToken.substring(nextToken.indexOf("at ") + 3, nextToken.indexOf(40));
            int lastIndexOf = substring.lastIndexOf(46);
            this.f42499d = substring.substring(0, lastIndexOf);
            this.f42500e = substring.substring(lastIndexOf + 1);
        } catch (Exception unused) {
        }
        this.f42501f = true;
    }

    /* renamed from: h */
    public Logger m2176h() {
        if (this.f42497b == null) {
            this.f42497b = Logger.getLogger(this.f42498c);
        }
        return this.f42497b;
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public void mo2136b(Object obj) {
        m2178a(Level.INFO, String.valueOf(obj), null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public boolean mo2133c() {
        return m2176h().isLoggable(Level.FINE);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: d */
    public void mo2128d(Object obj) {
        m2178a(Level.WARNING, String.valueOf(obj), null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: e */
    public void mo2126e(Object obj) {
        m2178a(Level.FINEST, String.valueOf(obj), null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public boolean mo2137b() {
        return m2176h().isLoggable(Level.WARNING);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public void mo2131c(Object obj, Throwable th) {
        m2178a(Level.WARNING, String.valueOf(obj), th);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: a */
    public void mo2143a(Object obj) {
        m2178a(Level.FINE, String.valueOf(obj), null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: a */
    public void mo2142a(Object obj, Throwable th) {
        m2178a(Level.SEVERE, String.valueOf(obj), th);
    }
}
