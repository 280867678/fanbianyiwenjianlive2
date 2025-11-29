package org.apache.commons.logging.impl;

import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.logging.Log;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes3.dex */
public class Jdk14Logger implements Log, Serializable {

    /* renamed from: a */
    public static final Level f42502a = Level.FINE;

    /* renamed from: b */
    public transient Logger f42503b;

    /* renamed from: c */
    public String f42504c;

    /* renamed from: a */
    public void m2175a(Level level, String str, Throwable th) {
        Logger g = m2174g();
        if (g.isLoggable(level)) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            String str2 = this.f42504c;
            String methodName = (stackTrace == null || stackTrace.length <= 2) ? IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN : stackTrace[2].getMethodName();
            if (th == null) {
                g.logp(level, str2, methodName, str);
            } else {
                g.logp(level, str2, methodName, str, th);
            }
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public void mo2135b(Object obj, Throwable th) {
        m2175a(Level.FINE, String.valueOf(obj), th);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public void mo2132c(Object obj) {
        m2175a(Level.SEVERE, String.valueOf(obj), null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: d */
    public boolean mo2129d() {
        return m2174g().isLoggable(Level.INFO);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: e */
    public boolean mo2127e() {
        return m2174g().isLoggable(Level.FINEST);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: f */
    public boolean mo2125f() {
        return m2174g().isLoggable(Level.SEVERE);
    }

    /* renamed from: g */
    public Logger m2174g() {
        if (this.f42503b == null) {
            this.f42503b = Logger.getLogger(this.f42504c);
        }
        return this.f42503b;
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public void mo2136b(Object obj) {
        m2175a(Level.INFO, String.valueOf(obj), null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public boolean mo2133c() {
        return m2174g().isLoggable(Level.FINE);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: d */
    public void mo2128d(Object obj) {
        m2175a(Level.WARNING, String.valueOf(obj), null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: e */
    public void mo2126e(Object obj) {
        m2175a(Level.FINEST, String.valueOf(obj), null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public boolean mo2137b() {
        return m2174g().isLoggable(Level.WARNING);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public void mo2131c(Object obj, Throwable th) {
        m2175a(Level.WARNING, String.valueOf(obj), th);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: a */
    public void mo2143a(Object obj) {
        m2175a(Level.FINE, String.valueOf(obj), null);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: a */
    public void mo2142a(Object obj, Throwable th) {
        m2175a(Level.SEVERE, String.valueOf(obj), th);
    }
}
