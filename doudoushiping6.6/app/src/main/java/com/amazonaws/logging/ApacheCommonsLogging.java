package com.amazonaws.logging;

import com.amazonaws.logging.LogFactory;
import org.apache.commons.logging.Log;

/* loaded from: classes2.dex */
public class ApacheCommonsLogging implements Log {

    /* renamed from: a */
    private Class f6418a;

    /* renamed from: b */
    private String f6419b;

    /* renamed from: c */
    private Log f6420c;

    /* renamed from: d */
    private LogFactory.Level f6421d = null;

    public ApacheCommonsLogging(Class cls) {
        this.f6418a = cls;
        this.f6420c = org.apache.commons.logging.LogFactory.getLog(cls);
    }

    public ApacheCommonsLogging(String str) {
        this.f6419b = str;
        this.f6420c = org.apache.commons.logging.LogFactory.getLog(str);
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: a */
    public boolean mo65855a() {
        return this.f6420c.isDebugEnabled() && (m65856f() == null || m65856f().getValue() <= LogFactory.Level.DEBUG.getValue());
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: b */
    public boolean mo65851b() {
        return this.f6420c.isErrorEnabled() && (m65856f() == null || m65856f().getValue() <= LogFactory.Level.ERROR.getValue());
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: c */
    public boolean mo65848c() {
        return this.f6420c.isInfoEnabled() && (m65856f() == null || m65856f().getValue() <= LogFactory.Level.INFO.getValue());
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: d */
    public boolean mo65845d() {
        return this.f6420c.isTraceEnabled() && (m65856f() == null || m65856f().getValue() <= LogFactory.Level.TRACE.getValue());
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: e */
    public boolean mo65842e() {
        return this.f6420c.isWarnEnabled() && (m65856f() == null || m65856f().getValue() <= LogFactory.Level.WARN.getValue());
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: a */
    public void mo65853a(Object obj) {
        if (m65856f() == null || m65856f().getValue() <= LogFactory.Level.TRACE.getValue()) {
            this.f6420c.trace(obj);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: a */
    public void mo65852a(Object obj, Throwable th) {
        if (m65856f() == null || m65856f().getValue() <= LogFactory.Level.TRACE.getValue()) {
            this.f6420c.trace(obj, th);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: b */
    public void mo65850b(Object obj) {
        if (m65856f() == null || m65856f().getValue() <= LogFactory.Level.DEBUG.getValue()) {
            this.f6420c.debug(obj);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: b */
    public void mo65849b(Object obj, Throwable th) {
        if (m65856f() == null || m65856f().getValue() <= LogFactory.Level.DEBUG.getValue()) {
            this.f6420c.debug(obj, th);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: c */
    public void mo65847c(Object obj) {
        if (m65856f() == null || m65856f().getValue() <= LogFactory.Level.INFO.getValue()) {
            this.f6420c.info(obj);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: c */
    public void mo65846c(Object obj, Throwable th) {
        if (m65856f() == null || m65856f().getValue() <= LogFactory.Level.INFO.getValue()) {
            this.f6420c.info(obj, th);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: d */
    public void mo65844d(Object obj) {
        if (m65856f() == null || m65856f().getValue() <= LogFactory.Level.WARN.getValue()) {
            this.f6420c.warn(obj);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: d */
    public void mo65843d(Object obj, Throwable th) {
        if (m65856f() == null || m65856f().getValue() <= LogFactory.Level.WARN.getValue()) {
            this.f6420c.warn(obj, th);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: e */
    public void mo65841e(Object obj) {
        if (m65856f() == null || m65856f().getValue() <= LogFactory.Level.ERROR.getValue()) {
            this.f6420c.error(obj);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: e */
    public void mo65840e(Object obj, Throwable th) {
        if (m65856f() == null || m65856f().getValue() <= LogFactory.Level.ERROR.getValue()) {
            this.f6420c.error(obj, th);
        }
    }

    @Override // com.amazonaws.logging.Log
    /* renamed from: a */
    public void mo65854a(LogFactory.Level level) {
        this.f6421d = level;
    }

    /* renamed from: f */
    private LogFactory.Level m65856f() {
        LogFactory.Level level = this.f6421d;
        return level != null ? level : LogFactory.m65839a();
    }
}
