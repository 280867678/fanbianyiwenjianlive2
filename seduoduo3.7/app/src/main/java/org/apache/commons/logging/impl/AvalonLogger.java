package org.apache.commons.logging.impl;

import org.apache.avalon.framework.logger.Logger;
import org.apache.commons.logging.Log;

/* loaded from: classes3.dex */
public class AvalonLogger implements Log {

    /* renamed from: a */
    public final transient Logger f42495a;

    /* renamed from: a */
    public Logger m2179a() {
        return this.f42495a;
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public void mo2135b(Object obj, Throwable th) {
        if (m2179a().isDebugEnabled()) {
            m2179a().debug(String.valueOf(obj), th);
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public void mo2132c(Object obj) {
        if (m2179a().isErrorEnabled()) {
            m2179a().error(String.valueOf(obj));
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: d */
    public boolean mo2129d() {
        return m2179a().isInfoEnabled();
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: e */
    public boolean mo2127e() {
        return m2179a().isDebugEnabled();
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: f */
    public boolean mo2125f() {
        return m2179a().isErrorEnabled();
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: a */
    public void mo2143a(Object obj) {
        if (m2179a().isDebugEnabled()) {
            m2179a().debug(String.valueOf(obj));
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: d */
    public void mo2128d(Object obj) {
        if (m2179a().isWarnEnabled()) {
            m2179a().warn(String.valueOf(obj));
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: e */
    public void mo2126e(Object obj) {
        if (m2179a().isDebugEnabled()) {
            m2179a().debug(String.valueOf(obj));
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public void mo2136b(Object obj) {
        if (m2179a().isInfoEnabled()) {
            m2179a().info(String.valueOf(obj));
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public boolean mo2133c() {
        return m2179a().isDebugEnabled();
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: a */
    public void mo2142a(Object obj, Throwable th) {
        if (m2179a().isErrorEnabled()) {
            m2179a().error(String.valueOf(obj), th);
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: c */
    public void mo2131c(Object obj, Throwable th) {
        if (m2179a().isWarnEnabled()) {
            m2179a().warn(String.valueOf(obj), th);
        }
    }

    @Override // org.apache.commons.logging.Log
    /* renamed from: b */
    public boolean mo2137b() {
        return m2179a().isWarnEnabled();
    }
}
