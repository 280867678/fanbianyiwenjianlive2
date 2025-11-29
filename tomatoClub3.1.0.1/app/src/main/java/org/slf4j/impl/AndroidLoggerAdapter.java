package org.slf4j.impl;

import android.util.Log;
import org.slf4j.helpers.MarkerIgnoringBase;
import org.slf4j.helpers.a;
import org.slf4j.helpers.b;

/* loaded from: classes2.dex */
class AndroidLoggerAdapter extends MarkerIgnoringBase {
    private static final long serialVersionUID = -1227274521521287937L;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AndroidLoggerAdapter(String str) {
        this.name = str;
    }

    private void a(int i, String str, Object... objArr) {
        if (a(i)) {
            a a = b.a(str, objArr);
            b(i, a.a(), a.b());
        }
    }

    private void b(int i, String str, Throwable th) {
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        Log.println(i, this.name, str);
    }

    @Override // org.slf4j.b
    public void debug(String str) {
        a(3, str, (Throwable) null);
    }

    @Override // org.slf4j.b
    public void error(String str) {
        a(6, str, (Throwable) null);
    }

    @Override // org.slf4j.b
    public void info(String str) {
        a(4, str, (Throwable) null);
    }

    @Override // org.slf4j.b
    public boolean isDebugEnabled() {
        return a(3);
    }

    @Override // org.slf4j.b
    public boolean isErrorEnabled() {
        return a(6);
    }

    @Override // org.slf4j.b
    public boolean isInfoEnabled() {
        return a(4);
    }

    @Override // org.slf4j.b
    public boolean isTraceEnabled() {
        return a(2);
    }

    @Override // org.slf4j.b
    public boolean isWarnEnabled() {
        return a(5);
    }

    @Override // org.slf4j.b
    public void trace(String str) {
        a(2, str, (Throwable) null);
    }

    @Override // org.slf4j.b
    public void warn(String str) {
        a(5, str, (Throwable) null);
    }

    @Override // org.slf4j.b
    public void debug(String str, Object obj) {
        a(3, str, obj);
    }

    @Override // org.slf4j.b
    public void error(String str, Object obj) {
        a(6, str, obj);
    }

    @Override // org.slf4j.b
    public void info(String str, Object obj) {
        a(4, str, obj);
    }

    @Override // org.slf4j.b
    public void trace(String str, Object obj) {
        a(2, str, obj);
    }

    @Override // org.slf4j.b
    public void warn(String str, Object obj) {
        a(5, str, obj);
    }

    @Override // org.slf4j.b
    public void debug(String str, Object obj, Object obj2) {
        a(3, str, obj, obj2);
    }

    @Override // org.slf4j.b
    public void error(String str, Object obj, Object obj2) {
        a(6, str, obj, obj2);
    }

    @Override // org.slf4j.b
    public void info(String str, Object obj, Object obj2) {
        a(4, str, obj, obj2);
    }

    @Override // org.slf4j.b
    public void trace(String str, Object obj, Object obj2) {
        a(2, str, obj, obj2);
    }

    @Override // org.slf4j.b
    public void warn(String str, Object obj, Object obj2) {
        a(5, str, obj, obj2);
    }

    private void a(int i, String str, Throwable th) {
        if (a(i)) {
            b(i, str, th);
        }
    }

    @Override // org.slf4j.b
    public void debug(String str, Object... objArr) {
        a(3, str, objArr);
    }

    @Override // org.slf4j.b
    public void error(String str, Object... objArr) {
        a(6, str, objArr);
    }

    @Override // org.slf4j.b
    public void info(String str, Object... objArr) {
        a(4, str, objArr);
    }

    @Override // org.slf4j.b
    public void trace(String str, Object... objArr) {
        a(2, str, objArr);
    }

    @Override // org.slf4j.b
    public void warn(String str, Object... objArr) {
        a(5, str, objArr);
    }

    @Override // org.slf4j.b
    public void debug(String str, Throwable th) {
        a(2, str, th);
    }

    @Override // org.slf4j.b
    public void error(String str, Throwable th) {
        a(6, str, th);
    }

    @Override // org.slf4j.b
    public void info(String str, Throwable th) {
        a(4, str, th);
    }

    @Override // org.slf4j.b
    public void trace(String str, Throwable th) {
        a(2, str, th);
    }

    @Override // org.slf4j.b
    public void warn(String str, Throwable th) {
        a(5, str, th);
    }

    private boolean a(int i) {
        return Log.isLoggable(this.name, i);
    }
}
