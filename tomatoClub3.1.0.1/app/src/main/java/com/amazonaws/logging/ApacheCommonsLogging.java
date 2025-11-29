package com.amazonaws.logging;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* loaded from: classes.dex */
public class ApacheCommonsLogging implements Log {
    private Log a;

    public ApacheCommonsLogging(Class cls) {
        this.a = LogFactory.getLog(cls);
    }

    @Override // com.amazonaws.logging.Log
    public void a(Object obj) {
        this.a.debug(obj);
    }

    @Override // com.amazonaws.logging.Log
    public void b(Object obj) {
        this.a.info(obj);
    }

    @Override // com.amazonaws.logging.Log
    public void c(Object obj) {
        this.a.warn(obj);
    }

    @Override // com.amazonaws.logging.Log
    public void d(Object obj) {
        this.a.error(obj);
    }

    @Override // com.amazonaws.logging.Log
    public void e(Object obj) {
        this.a.trace(obj);
    }

    @Override // com.amazonaws.logging.Log
    public boolean isDebugEnabled() {
        return this.a.isDebugEnabled();
    }

    @Override // com.amazonaws.logging.Log
    public boolean isErrorEnabled() {
        return this.a.isErrorEnabled();
    }

    @Override // com.amazonaws.logging.Log
    public boolean isInfoEnabled() {
        return this.a.isInfoEnabled();
    }

    @Override // com.amazonaws.logging.Log
    public void a(Object obj, Throwable th) {
        this.a.debug(obj, th);
    }

    @Override // com.amazonaws.logging.Log
    public void b(Object obj, Throwable th) {
        this.a.warn(obj, th);
    }

    @Override // com.amazonaws.logging.Log
    public void c(Object obj, Throwable th) {
        this.a.error(obj, th);
    }

    public ApacheCommonsLogging(String str) {
        this.a = LogFactory.getLog(str);
    }
}
