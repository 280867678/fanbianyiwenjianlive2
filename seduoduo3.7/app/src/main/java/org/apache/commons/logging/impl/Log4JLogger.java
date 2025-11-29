package org.apache.commons.logging.impl;

import java.io.Serializable;
import org.apache.commons.logging.Log;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.apache.log4j.Priority;

/* loaded from: classes3.dex */
public class Log4JLogger implements Log, Serializable {

    /* renamed from: a */
    public static final String f42505a = null;

    /* renamed from: b */
    public static final Priority f42506b = null;

    /* renamed from: c */
    public volatile transient Logger f42507c = null;

    /* renamed from: d */
    public final String f42508d = null;

    static {
        throw null;
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: a */
    public void mo2143a(Object obj) {
        m2173g().log(f42505a, Level.DEBUG, obj, (Throwable) null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public void mo2135b(Object obj, Throwable th) {
        m2173g().log(f42505a, Level.DEBUG, obj, th);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public void mo2131c(Object obj, Throwable th) {
        m2173g().log(f42505a, Level.WARN, obj, th);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: d */
    public void mo2128d(Object obj) {
        m2173g().log(f42505a, Level.WARN, obj, (Throwable) null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: e */
    public void mo2126e(Object obj) {
        m2173g().log(f42505a, f42506b, obj, (Throwable) null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: f */
    public boolean mo2125f() {
        return m2173g().isEnabledFor(Level.ERROR);
    }

    /* renamed from: g */
    public Logger m2173g() {
        Logger logger = this.f42507c;
        if (logger == null) {
            synchronized (this) {
                logger = this.f42507c;
                if (logger == null) {
                    logger = Logger.getLogger(this.f42508d);
                    this.f42507c = logger;
                }
            }
        }
        return logger;
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: a */
    public void mo2142a(Object obj, Throwable th) {
        m2173g().log(f42505a, Level.ERROR, obj, th);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public void mo2136b(Object obj) {
        m2173g().log(f42505a, Level.INFO, obj, (Throwable) null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public void mo2132c(Object obj) {
        m2173g().log(f42505a, Level.ERROR, obj, (Throwable) null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: d */
    public boolean mo2129d() {
        return m2173g().isInfoEnabled();
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: e */
    public boolean mo2127e() {
        return m2173g().isEnabledFor(f42506b);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public boolean mo2137b() {
        return m2173g().isEnabledFor(Level.WARN);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public boolean mo2133c() {
        return m2173g().isDebugEnabled();
    }
}
