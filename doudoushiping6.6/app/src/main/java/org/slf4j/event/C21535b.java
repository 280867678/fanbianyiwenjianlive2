package org.slf4j.event;

import java.util.Queue;
import org.slf4j.AbstractC21529c;
import org.slf4j.Marker;
import org.slf4j.helpers.C21546g;

/* renamed from: org.slf4j.event.b */
/* loaded from: classes.dex */
public class C21535b implements AbstractC21529c {

    /* renamed from: b */
    String f66709b;

    /* renamed from: c */
    C21546g f66710c;

    /* renamed from: d */
    Queue<C21537d> f66711d;

    @Override // org.slf4j.AbstractC21529c
    public boolean isDebugEnabled() {
        return true;
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isDebugEnabled(Marker marker) {
        return true;
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isErrorEnabled() {
        return true;
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isErrorEnabled(Marker marker) {
        return true;
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isInfoEnabled() {
        return true;
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isInfoEnabled(Marker marker) {
        return true;
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isTraceEnabled() {
        return true;
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isTraceEnabled(Marker marker) {
        return true;
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isWarnEnabled() {
        return true;
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isWarnEnabled(Marker marker) {
        return true;
    }

    public C21535b(C21546g gVar, Queue<C21537d> queue) {
        this.f66710c = gVar;
        this.f66709b = gVar.getName();
        this.f66711d = queue;
    }

    @Override // org.slf4j.AbstractC21529c
    public String getName() {
        return this.f66709b;
    }

    /* renamed from: a */
    private void m1094a(Level level, String str, Object[] objArr, Throwable th) {
        m1093a(level, null, str, objArr, th);
    }

    /* renamed from: a */
    private void m1093a(Level level, Marker marker, String str, Object[] objArr, Throwable th) {
        C21537d dVar = new C21537d();
        dVar.m1091a(System.currentTimeMillis());
        dVar.m1087a(level);
        dVar.m1086a(this.f66710c);
        dVar.m1090a(this.f66709b);
        dVar.m1083b(str);
        dVar.m1085a(objArr);
        dVar.m1089a(th);
        dVar.m1081c(Thread.currentThread().getName());
        this.f66711d.add(dVar);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str) {
        m1094a(Level.TRACE, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Object obj) {
        m1094a(Level.TRACE, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Object obj, Object obj2) {
        m1094a(Level.TRACE, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Object... objArr) {
        m1094a(Level.TRACE, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Throwable th) {
        m1094a(Level.TRACE, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str) {
        m1093a(Level.TRACE, marker, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str, Object obj) {
        m1093a(Level.TRACE, marker, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str, Object obj, Object obj2) {
        m1093a(Level.TRACE, marker, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str, Object... objArr) {
        m1093a(Level.TRACE, marker, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str, Throwable th) {
        m1093a(Level.TRACE, marker, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str) {
        m1094a(Level.TRACE, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Object obj) {
        m1094a(Level.DEBUG, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Object obj, Object obj2) {
        m1094a(Level.DEBUG, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Object... objArr) {
        m1094a(Level.DEBUG, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Throwable th) {
        m1094a(Level.DEBUG, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str) {
        m1093a(Level.DEBUG, marker, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str, Object obj) {
        m1093a(Level.DEBUG, marker, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str, Object obj, Object obj2) {
        m1093a(Level.DEBUG, marker, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str, Object... objArr) {
        m1093a(Level.DEBUG, marker, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str, Throwable th) {
        m1093a(Level.DEBUG, marker, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str) {
        m1094a(Level.INFO, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Object obj) {
        m1094a(Level.INFO, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Object obj, Object obj2) {
        m1094a(Level.INFO, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Object... objArr) {
        m1094a(Level.INFO, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Throwable th) {
        m1094a(Level.INFO, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str) {
        m1093a(Level.INFO, marker, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str, Object obj) {
        m1093a(Level.INFO, marker, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str, Object obj, Object obj2) {
        m1093a(Level.INFO, marker, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str, Object... objArr) {
        m1093a(Level.INFO, marker, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str, Throwable th) {
        m1093a(Level.INFO, marker, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str) {
        m1094a(Level.WARN, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Object obj) {
        m1094a(Level.WARN, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Object obj, Object obj2) {
        m1094a(Level.WARN, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Object... objArr) {
        m1094a(Level.WARN, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Throwable th) {
        m1094a(Level.WARN, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str) {
        m1094a(Level.WARN, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str, Object obj) {
        m1094a(Level.WARN, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str, Object obj, Object obj2) {
        m1093a(Level.WARN, marker, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str, Object... objArr) {
        m1093a(Level.WARN, marker, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str, Throwable th) {
        m1093a(Level.WARN, marker, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str) {
        m1094a(Level.ERROR, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Object obj) {
        m1094a(Level.ERROR, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Object obj, Object obj2) {
        m1094a(Level.ERROR, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Object... objArr) {
        m1094a(Level.ERROR, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Throwable th) {
        m1094a(Level.ERROR, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str) {
        m1093a(Level.ERROR, marker, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str, Object obj) {
        m1093a(Level.ERROR, marker, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str, Object obj, Object obj2) {
        m1093a(Level.ERROR, marker, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str, Object... objArr) {
        m1093a(Level.ERROR, marker, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str, Throwable th) {
        m1093a(Level.ERROR, marker, str, null, th);
    }
}
