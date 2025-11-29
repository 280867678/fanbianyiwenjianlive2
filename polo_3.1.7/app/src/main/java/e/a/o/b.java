package e.a.o;

import com.amazonaws.logging.LogFactory;
import org.apache.commons.logging.Log;

/* compiled from: ApacheCommonsLogging.java */
/* loaded from: classes.dex */
public class b implements c {

    /* renamed from: a  reason: collision with root package name */
    public Log f7645a;

    /* renamed from: b  reason: collision with root package name */
    public LogFactory.Level f7646b = null;

    public b(String str) {
        this.f7645a = org.apache.commons.logging.LogFactory.getLog(str);
    }

    @Override // e.a.o.c
    public boolean a() {
        return this.f7645a.isDebugEnabled() && (d() == null || d().getValue() <= LogFactory.Level.DEBUG.getValue());
    }

    @Override // e.a.o.c
    public boolean b() {
        return this.f7645a.isErrorEnabled() && (d() == null || d().getValue() <= LogFactory.Level.ERROR.getValue());
    }

    @Override // e.a.o.c
    public boolean c() {
        return this.f7645a.isInfoEnabled() && (d() == null || d().getValue() <= LogFactory.Level.INFO.getValue());
    }

    @Override // e.a.o.c
    public void d(Object obj) {
        if (d() == null || d().getValue() <= LogFactory.Level.ERROR.getValue()) {
            this.f7645a.error(obj);
        }
    }

    @Override // e.a.o.c
    public void e(Object obj) {
        if (d() == null || d().getValue() <= LogFactory.Level.TRACE.getValue()) {
            this.f7645a.trace(obj);
        }
    }

    @Override // e.a.o.c
    public void a(Object obj) {
        if (d() == null || d().getValue() <= LogFactory.Level.DEBUG.getValue()) {
            this.f7645a.debug(obj);
        }
    }

    @Override // e.a.o.c
    public void b(Object obj) {
        if (d() == null || d().getValue() <= LogFactory.Level.INFO.getValue()) {
            this.f7645a.info(obj);
        }
    }

    @Override // e.a.o.c
    public void c(Object obj) {
        if (d() == null || d().getValue() <= LogFactory.Level.WARN.getValue()) {
            this.f7645a.warn(obj);
        }
    }

    public final LogFactory.Level d() {
        LogFactory.Level level = this.f7646b;
        return level != null ? level : LogFactory.b();
    }

    @Override // e.a.o.c
    public void a(Object obj, Throwable th) {
        if (d() == null || d().getValue() <= LogFactory.Level.DEBUG.getValue()) {
            this.f7645a.debug(obj, th);
        }
    }

    @Override // e.a.o.c
    public void b(Object obj, Throwable th) {
        if (d() == null || d().getValue() <= LogFactory.Level.WARN.getValue()) {
            this.f7645a.warn(obj, th);
        }
    }

    @Override // e.a.o.c
    public void c(Object obj, Throwable th) {
        if (d() == null || d().getValue() <= LogFactory.Level.ERROR.getValue()) {
            this.f7645a.error(obj, th);
        }
    }
}
