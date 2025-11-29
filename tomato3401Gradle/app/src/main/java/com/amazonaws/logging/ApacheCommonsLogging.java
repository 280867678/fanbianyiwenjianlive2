package com.amazonaws.logging;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* loaded from: classes2.dex */
public class ApacheCommonsLogging implements Log {
    private Log log;

    public ApacheCommonsLogging(String str) {
        this.log = LogFactory.getLog(str);
    }

    @Override // com.amazonaws.logging.Log
    public boolean isDebugEnabled() {
        return this.log.isDebugEnabled();
    }

    @Override // com.amazonaws.logging.Log
    public boolean isErrorEnabled() {
        return this.log.isErrorEnabled();
    }

    @Override // com.amazonaws.logging.Log
    public boolean isInfoEnabled() {
        return this.log.isInfoEnabled();
    }

    @Override // com.amazonaws.logging.Log
    public void trace(Object obj) {
        this.log.trace(obj);
    }

    @Override // com.amazonaws.logging.Log
    public void debug(Object obj) {
        this.log.debug(obj);
    }

    @Override // com.amazonaws.logging.Log
    public void debug(Object obj, Throwable th) {
        this.log.debug(obj, th);
    }

    @Override // com.amazonaws.logging.Log
    public void info(Object obj) {
        this.log.info(obj);
    }

    @Override // com.amazonaws.logging.Log
    public void warn(Object obj) {
        this.log.warn(obj);
    }

    @Override // com.amazonaws.logging.Log
    public void warn(Object obj, Throwable th) {
        this.log.warn(obj, th);
    }

    @Override // com.amazonaws.logging.Log
    public void error(Object obj) {
        this.log.error(obj);
    }

    @Override // com.amazonaws.logging.Log
    public void error(Object obj, Throwable th) {
        this.log.error(obj, th);
    }
}
