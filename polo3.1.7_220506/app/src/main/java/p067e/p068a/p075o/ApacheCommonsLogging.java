package p067e.p068a.p075o;

import com.amazonaws.logging.LogFactory;
import org.apache.commons.logging.Log;

/* renamed from: e.a.o.b */
/* loaded from: classes.dex */
public class ApacheCommonsLogging implements Log {

    /* renamed from: a */
    public Log f11865a;

    /* renamed from: b */
    public LogFactory.Level f11866b = null;

    public ApacheCommonsLogging(String str) {
        this.f11865a = org.apache.commons.logging.LogFactory.getLog(str);
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: a */
    public boolean mo10793a() {
        return this.f11865a.isDebugEnabled() && (m10794d() == null || m10794d().getValue() <= LogFactory.Level.DEBUG.getValue());
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: b */
    public boolean mo10790b() {
        return this.f11865a.isErrorEnabled() && (m10794d() == null || m10794d().getValue() <= LogFactory.Level.ERROR.getValue());
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: c */
    public boolean mo10787c() {
        return this.f11865a.isInfoEnabled() && (m10794d() == null || m10794d().getValue() <= LogFactory.Level.INFO.getValue());
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: d */
    public void mo10784d(Object obj) {
        if (m10794d() == null || m10794d().getValue() <= LogFactory.Level.ERROR.getValue()) {
            this.f11865a.error(obj);
        }
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: e */
    public void mo10783e(Object obj) {
        if (m10794d() == null || m10794d().getValue() <= LogFactory.Level.TRACE.getValue()) {
            this.f11865a.trace(obj);
        }
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: a */
    public void mo10792a(Object obj) {
        if (m10794d() == null || m10794d().getValue() <= LogFactory.Level.DEBUG.getValue()) {
            this.f11865a.debug(obj);
        }
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: b */
    public void mo10789b(Object obj) {
        if (m10794d() == null || m10794d().getValue() <= LogFactory.Level.INFO.getValue()) {
            this.f11865a.info(obj);
        }
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: c */
    public void mo10786c(Object obj) {
        if (m10794d() == null || m10794d().getValue() <= LogFactory.Level.WARN.getValue()) {
            this.f11865a.warn(obj);
        }
    }

    /* renamed from: d */
    public final LogFactory.Level m10794d() {
        LogFactory.Level level = this.f11866b;
        return level != null ? level : LogFactory.m21442b();
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: a */
    public void mo10791a(Object obj, Throwable th) {
        if (m10794d() == null || m10794d().getValue() <= LogFactory.Level.DEBUG.getValue()) {
            this.f11865a.debug(obj, th);
        }
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: b */
    public void mo10788b(Object obj, Throwable th) {
        if (m10794d() == null || m10794d().getValue() <= LogFactory.Level.WARN.getValue()) {
            this.f11865a.warn(obj, th);
        }
    }

    @Override // p067e.p068a.p075o.Log
    /* renamed from: c */
    public void mo10785c(Object obj, Throwable th) {
        if (m10794d() == null || m10794d().getValue() <= LogFactory.Level.ERROR.getValue()) {
            this.f11865a.error(obj, th);
        }
    }
}
