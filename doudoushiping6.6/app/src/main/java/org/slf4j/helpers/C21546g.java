package org.slf4j.helpers;

import com.one.cucumber.utils.C10723w;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;
import org.slf4j.AbstractC21529c;
import org.slf4j.Marker;
import org.slf4j.event.AbstractC21536c;
import org.slf4j.event.C21535b;
import org.slf4j.event.C21537d;

/* renamed from: org.slf4j.helpers.g */
/* loaded from: classes.dex */
public class C21546g implements AbstractC21529c {

    /* renamed from: b */
    private final String f66736b;

    /* renamed from: c */
    private volatile AbstractC21529c f66737c;

    /* renamed from: d */
    private Boolean f66738d;

    /* renamed from: e */
    private Method f66739e;

    /* renamed from: f */
    private C21535b f66740f;

    /* renamed from: g */
    private Queue<C21537d> f66741g;

    /* renamed from: h */
    private final boolean f66742h;

    public C21546g(String str, Queue<C21537d> queue, boolean z) {
        this.f66736b = str;
        this.f66741g = queue;
        this.f66742h = z;
    }

    @Override // org.slf4j.AbstractC21529c
    public String getName() {
        return this.f66736b;
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isTraceEnabled() {
        return m1036a().isTraceEnabled();
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str) {
        m1036a().trace(str);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Object obj) {
        m1036a().trace(str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Object obj, Object obj2) {
        m1036a().trace(str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Object... objArr) {
        m1036a().trace(str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(String str, Throwable th) {
        m1036a().trace(str, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isTraceEnabled(Marker marker) {
        return m1036a().isTraceEnabled(marker);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str) {
        m1036a().trace(marker, str);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str, Object obj) {
        m1036a().trace(marker, str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str, Object obj, Object obj2) {
        m1036a().trace(marker, str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str, Object... objArr) {
        m1036a().trace(marker, str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void trace(Marker marker, String str, Throwable th) {
        m1036a().trace(marker, str, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isDebugEnabled() {
        return m1036a().isDebugEnabled();
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str) {
        m1036a().debug(str);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Object obj) {
        m1036a().debug(str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Object obj, Object obj2) {
        m1036a().debug(str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Object... objArr) {
        m1036a().debug(str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(String str, Throwable th) {
        m1036a().debug(str, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isDebugEnabled(Marker marker) {
        return m1036a().isDebugEnabled(marker);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str) {
        m1036a().debug(marker, str);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str, Object obj) {
        m1036a().debug(marker, str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str, Object obj, Object obj2) {
        m1036a().debug(marker, str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str, Object... objArr) {
        m1036a().debug(marker, str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void debug(Marker marker, String str, Throwable th) {
        m1036a().debug(marker, str, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isInfoEnabled() {
        return m1036a().isInfoEnabled();
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str) {
        m1036a().info(str);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Object obj) {
        m1036a().info(str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Object obj, Object obj2) {
        m1036a().info(str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Object... objArr) {
        m1036a().info(str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(String str, Throwable th) {
        m1036a().info(str, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isInfoEnabled(Marker marker) {
        return m1036a().isInfoEnabled(marker);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str) {
        m1036a().info(marker, str);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str, Object obj) {
        m1036a().info(marker, str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str, Object obj, Object obj2) {
        m1036a().info(marker, str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str, Object... objArr) {
        m1036a().info(marker, str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void info(Marker marker, String str, Throwable th) {
        m1036a().info(marker, str, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isWarnEnabled() {
        return m1036a().isWarnEnabled();
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str) {
        m1036a().warn(str);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Object obj) {
        m1036a().warn(str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Object obj, Object obj2) {
        m1036a().warn(str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Object... objArr) {
        m1036a().warn(str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(String str, Throwable th) {
        m1036a().warn(str, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isWarnEnabled(Marker marker) {
        return m1036a().isWarnEnabled(marker);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str) {
        m1036a().warn(marker, str);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str, Object obj) {
        m1036a().warn(marker, str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str, Object obj, Object obj2) {
        m1036a().warn(marker, str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str, Object... objArr) {
        m1036a().warn(marker, str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void warn(Marker marker, String str, Throwable th) {
        m1036a().warn(marker, str, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isErrorEnabled() {
        return m1036a().isErrorEnabled();
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str) {
        m1036a().error(str);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Object obj) {
        m1036a().error(str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Object obj, Object obj2) {
        m1036a().error(str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Object... objArr) {
        m1036a().error(str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(String str, Throwable th) {
        m1036a().error(str, th);
    }

    @Override // org.slf4j.AbstractC21529c
    public boolean isErrorEnabled(Marker marker) {
        return m1036a().isErrorEnabled(marker);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str) {
        m1036a().error(marker, str);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str, Object obj) {
        m1036a().error(marker, str, obj);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str, Object obj, Object obj2) {
        m1036a().error(marker, str, obj, obj2);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str, Object... objArr) {
        m1036a().error(marker, str, objArr);
    }

    @Override // org.slf4j.AbstractC21529c
    public void error(Marker marker, String str, Throwable th) {
        m1036a().error(marker, str, th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f66736b.equals(((C21546g) obj).f66736b);
    }

    public int hashCode() {
        return this.f66736b.hashCode();
    }

    /* renamed from: a */
    AbstractC21529c m1036a() {
        if (this.f66737c != null) {
            return this.f66737c;
        }
        if (this.f66742h) {
            return NOPLogger.NOP_LOGGER;
        }
        return m1030e();
    }

    /* renamed from: e */
    private AbstractC21529c m1030e() {
        if (this.f66740f == null) {
            this.f66740f = new C21535b(this, this.f66741g);
        }
        return this.f66740f;
    }

    /* renamed from: a */
    public void m1035a(AbstractC21529c cVar) {
        this.f66737c = cVar;
    }

    /* renamed from: b */
    public boolean m1033b() {
        Boolean bool = this.f66738d;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f66739e = this.f66737c.getClass().getMethod(C10723w.f36403b, AbstractC21536c.class);
            this.f66738d = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f66738d = Boolean.FALSE;
        }
        return this.f66738d.booleanValue();
    }

    /* renamed from: a */
    public void m1034a(AbstractC21536c cVar) {
        if (m1033b()) {
            try {
                this.f66739e.invoke(this.f66737c, cVar);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    /* renamed from: c */
    public boolean m1032c() {
        return this.f66737c == null;
    }

    /* renamed from: d */
    public boolean m1031d() {
        return this.f66737c instanceof NOPLogger;
    }
}
