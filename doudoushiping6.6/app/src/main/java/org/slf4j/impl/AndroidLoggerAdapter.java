package org.slf4j.impl;

import android.util.Log;
import org.slf4j.helpers.C21542c;
import org.slf4j.helpers.C21543d;
import org.slf4j.helpers.MarkerIgnoringBase;

/* loaded from: classes.dex */
class AndroidLoggerAdapter extends MarkerIgnoringBase {
    private static final long serialVersionUID = -1227274521521287937L;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AndroidLoggerAdapter(String str) {
        this.name = str;
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isTraceEnabled() {
        return m1017a(2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str) {
        m1016a(2, str, (Throwable) null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Object obj) {
        m1015a(2, str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Object obj, Object obj2) {
        m1015a(2, str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Object... objArr) {
        m1015a(2, str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Throwable th) {
        m1016a(2, str, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isDebugEnabled() {
        return m1017a(3);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str) {
        m1016a(3, str, (Throwable) null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Object obj) {
        m1015a(3, str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Object obj, Object obj2) {
        m1015a(3, str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Object... objArr) {
        m1015a(3, str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Throwable th) {
        m1016a(2, str, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isInfoEnabled() {
        return m1017a(4);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str) {
        m1016a(4, str, (Throwable) null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Object obj) {
        m1015a(4, str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Object obj, Object obj2) {
        m1015a(4, str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Object... objArr) {
        m1015a(4, str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Throwable th) {
        m1016a(4, str, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isWarnEnabled() {
        return m1017a(5);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str) {
        m1016a(5, str, (Throwable) null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Object obj) {
        m1015a(5, str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Object obj, Object obj2) {
        m1015a(5, str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Object... objArr) {
        m1015a(5, str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Throwable th) {
        m1016a(5, str, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isErrorEnabled() {
        return m1017a(6);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str) {
        m1016a(6, str, (Throwable) null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Object obj) {
        m1015a(6, str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Object obj, Object obj2) {
        m1015a(6, str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Object... objArr) {
        m1015a(6, str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Throwable th) {
        m1016a(6, str, th);
    }

    /* renamed from: a */
    private void m1015a(int i, String str, Object... objArr) {
        if (m1017a(i)) {
            C21542c a = C21543d.m1058a(str, objArr);
            m1014b(i, a.m1064a(), a.m1062c());
        }
    }

    /* renamed from: a */
    private void m1016a(int i, String str, Throwable th) {
        if (m1017a(i)) {
            m1014b(i, str, th);
        }
    }

    /* renamed from: a */
    private boolean m1017a(int i) {
        return Log.isLoggable(this.name, i);
    }

    /* renamed from: b */
    private void m1014b(int i, String str, Throwable th) {
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        Log.println(i, this.name, str);
    }
}
