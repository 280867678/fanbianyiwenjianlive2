package org.apache.commons.logging.impl;

import java.io.Serializable;
import org.apache.commons.logging.Log;
import org.apache.log.Hierarchy;
import org.apache.log.Logger;

/* loaded from: classes3.dex */
public class LogKitLogger implements Log, Serializable {

    /* renamed from: a */
    public volatile transient Logger f42530a;

    /* renamed from: b */
    public String f42531b;

    @Override // org.apache.commons.logging.Log
    /* renamed from: a */
    public void mo2143a(Object obj) {
        if (obj != null) {
            m2147g().debug(String.valueOf(obj));
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public void mo2135b(Object obj, Throwable th) {
        if (obj != null) {
            m2147g().debug(String.valueOf(obj), th);
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public void mo2131c(Object obj, Throwable th) {
        if (obj != null) {
            m2147g().warn(String.valueOf(obj), th);
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: d */
    public void mo2128d(Object obj) {
        if (obj != null) {
            m2147g().warn(String.valueOf(obj));
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: e */
    public void mo2126e(Object obj) {
        mo2143a(obj);
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: f */
    public boolean mo2125f() {
        return m2147g().isErrorEnabled();
    }

    /* renamed from: g */
    public Logger m2147g() {
        Logger logger = this.f42530a;
        if (logger == null) {
            synchronized (this) {
                logger = this.f42530a;
                if (logger == null) {
                    logger = Hierarchy.getDefaultHierarchy().getLoggerFor(this.f42531b);
                    this.f42530a = logger;
                }
            }
        }
        return logger;
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: a */
    public void mo2142a(Object obj, Throwable th) {
        if (obj != null) {
            m2147g().error(String.valueOf(obj), th);
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public void mo2136b(Object obj) {
        if (obj != null) {
            m2147g().info(String.valueOf(obj));
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public void mo2132c(Object obj) {
        if (obj != null) {
            m2147g().error(String.valueOf(obj));
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: d */
    public boolean mo2129d() {
        return m2147g().isInfoEnabled();
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: e */
    public boolean mo2127e() {
        return m2147g().isDebugEnabled();
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public boolean mo2137b() {
        return m2147g().isWarnEnabled();
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public boolean mo2133c() {
        return m2147g().isDebugEnabled();
    }
}
