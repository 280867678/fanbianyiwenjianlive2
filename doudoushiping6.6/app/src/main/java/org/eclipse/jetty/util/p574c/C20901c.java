package org.eclipse.jetty.util.p574c;

import org.slf4j.AbstractC21529c;
import org.slf4j.Marker;
import org.slf4j.helpers.C21543d;
import org.slf4j.p600a.AbstractC21524a;

/* renamed from: org.eclipse.jetty.util.c.c */
/* loaded from: classes.dex */
class C20901c implements AbstractC21529c {

    /* renamed from: b */
    private static final int f65075b = 10;

    /* renamed from: c */
    private static final int f65076c = 40;

    /* renamed from: d */
    private static final int f65077d = 20;

    /* renamed from: e */
    private static final int f65078e = 0;

    /* renamed from: f */
    private static final int f65079f = 30;

    /* renamed from: g */
    private static final String f65080g = C20906g.class.getName();

    /* renamed from: h */
    private final AbstractC21524a f65081h;

    public C20901c(AbstractC21524a aVar) {
        this.f65081h = aVar;
    }

    @Override // org.slf4j.AbstractC21529c
    public String getName() {
        return this.f65081h.getName();
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isTraceEnabled() {
        return this.f65081h.isTraceEnabled();
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str) {
        m3446a(null, 0, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Object obj) {
        m3446a(null, 0, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Object obj, Object obj2) {
        m3446a(null, 0, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Object[] objArr) {
        m3446a(null, 0, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Throwable th) {
        m3446a(null, 0, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isTraceEnabled(Marker marker) {
        return this.f65081h.isTraceEnabled(marker);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str) {
        m3446a(marker, 0, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str, Object obj) {
        m3446a(marker, 0, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str, Object obj, Object obj2) {
        m3446a(marker, 0, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str, Object[] objArr) {
        m3446a(marker, 0, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str, Throwable th) {
        m3446a(marker, 0, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isDebugEnabled() {
        return this.f65081h.isDebugEnabled();
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str) {
        m3446a(null, 10, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Object obj) {
        m3446a(null, 10, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Object obj, Object obj2) {
        m3446a(null, 10, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Object[] objArr) {
        m3446a(null, 10, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Throwable th) {
        m3446a(null, 10, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isDebugEnabled(Marker marker) {
        return this.f65081h.isDebugEnabled(marker);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str) {
        m3446a(marker, 10, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str, Object obj) {
        m3446a(marker, 10, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str, Object obj, Object obj2) {
        m3446a(marker, 10, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str, Object[] objArr) {
        m3446a(marker, 10, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str, Throwable th) {
        m3446a(marker, 10, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isInfoEnabled() {
        return this.f65081h.isInfoEnabled();
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str) {
        m3446a(null, 20, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Object obj) {
        m3446a(null, 20, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Object obj, Object obj2) {
        m3446a(null, 20, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Object[] objArr) {
        m3446a(null, 20, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Throwable th) {
        m3446a(null, 20, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isInfoEnabled(Marker marker) {
        return this.f65081h.isInfoEnabled(marker);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str) {
        m3446a(marker, 20, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str, Object obj) {
        m3446a(marker, 20, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str, Object obj, Object obj2) {
        m3446a(marker, 20, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str, Object[] objArr) {
        m3446a(marker, 20, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str, Throwable th) {
        m3446a(marker, 20, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isWarnEnabled() {
        return this.f65081h.isWarnEnabled();
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str) {
        m3446a(null, 30, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Object obj) {
        m3446a(null, 30, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Object[] objArr) {
        m3446a(null, 30, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Object obj, Object obj2) {
        m3446a(null, 30, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Throwable th) {
        m3446a(null, 30, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isWarnEnabled(Marker marker) {
        return this.f65081h.isWarnEnabled(marker);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str) {
        m3446a(marker, 30, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str, Object obj) {
        m3446a(marker, 30, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str, Object obj, Object obj2) {
        m3446a(marker, 30, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str, Object[] objArr) {
        m3446a(marker, 30, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str, Throwable th) {
        m3446a(marker, 30, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isErrorEnabled() {
        return this.f65081h.isErrorEnabled();
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str) {
        m3446a(null, 40, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Object obj) {
        m3446a(null, 40, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Object obj, Object obj2) {
        m3446a(null, 40, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Object[] objArr) {
        m3446a(null, 40, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Throwable th) {
        m3446a(null, 40, str, null, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isErrorEnabled(Marker marker) {
        return this.f65081h.isErrorEnabled(marker);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str) {
        m3446a(marker, 40, str, null, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str, Object obj) {
        m3446a(marker, 40, str, new Object[]{obj}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str, Object obj, Object obj2) {
        m3446a(marker, 40, str, new Object[]{obj, obj2}, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str, Object[] objArr) {
        m3446a(marker, 40, str, objArr, null);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str, Throwable th) {
        m3446a(marker, 40, str, null, th);
    }

    public String toString() {
        return this.f65081h.toString();
    }

    /* renamed from: a */
    private void m3446a(Marker marker, int i, String str, Object[] objArr, Throwable th) {
        if (objArr == null) {
            this.f65081h.m1125a(marker, f65080g, i, str, null, th);
            return;
        }
        if ((this.f65081h.isTraceEnabled() ? 0 : this.f65081h.isDebugEnabled() ? 10 : this.f65081h.isInfoEnabled() ? 20 : this.f65081h.isWarnEnabled() ? 30 : 40) <= i) {
            this.f65081h.m1125a(marker, f65080g, i, C21543d.m1058a(str, objArr).m1064a(), null, th);
        }
    }
}
