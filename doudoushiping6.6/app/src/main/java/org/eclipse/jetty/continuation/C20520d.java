package org.eclipse.jetty.continuation;

import java.lang.reflect.Constructor;
import javax.servlet.ServletRequest;
import javax.servlet.ServletRequestWrapper;
import javax.servlet.ServletResponse;

/* renamed from: org.eclipse.jetty.continuation.d */
/* loaded from: classes.dex */
public class C20520d {

    /* renamed from: a */
    static final boolean f63185a;

    /* renamed from: b */
    static final boolean f63186b;

    /* renamed from: c */
    static final Class<?> f63187c;

    /* renamed from: d */
    static final Constructor<? extends AbstractC20516a> f63188d;

    /* renamed from: e */
    static final Constructor<? extends AbstractC20516a> f63189e;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Class<?>, java.lang.reflect.Constructor<? extends org.eclipse.jetty.continuation.a>] */
    static {
        Constructor<? extends AbstractC20516a> constructor;
        Constructor<? extends AbstractC20516a> constructor2;
        boolean z;
        Constructor<? extends AbstractC20516a> constructor3 = 0;
        boolean z2 = true;
        int i = 0;
        try {
            if (ServletRequest.class.getMethod("w", new Class[i]) != null) {
                constructor2 = C20520d.class.getClassLoader().loadClass("org.eclipse.jetty.continuation.Servlet3Continuation").asSubclass(AbstractC20516a.class).getConstructor(ServletRequest.class);
                z = true;
            } else {
                constructor2 = constructor3;
                z = false;
            }
        } catch (Exception unused) {
        } finally {
            f63186b = i;
            f63188d = constructor3;
        }
        try {
            Class<?> loadClass = C20520d.class.getClassLoader().loadClass("org.mortbay.util.ajax.Continuation");
            if (loadClass != null) {
                constructor = C20520d.class.getClassLoader().loadClass("org.eclipse.jetty.continuation.Jetty6Continuation").asSubclass(AbstractC20516a.class).getConstructor(ServletRequest.class, loadClass);
            } else {
                constructor = constructor3;
                z2 = false;
            }
        } catch (Exception unused2) {
        } finally {
            f63185a = i;
            f63189e = constructor3;
        }
        try {
            C20520d.class.getClassLoader().loadClass("org.mortbay.util.ajax.WaitingContinuation");
        } catch (Exception unused3) {
            f63187c = constructor3;
        } catch (Throwable th) {
            f63187c = constructor3;
            throw th;
        }
    }

    /* renamed from: a */
    public static AbstractC20516a m5826a(ServletRequest servletRequest) {
        AbstractC20516a newInstance;
        AbstractC20516a aVar = (AbstractC20516a) servletRequest.mo3907a(AbstractC20516a.f63177r_);
        if (aVar != null) {
            return aVar;
        }
        while (servletRequest instanceof ServletRequestWrapper) {
            servletRequest = ((ServletRequestWrapper) servletRequest).m14957S_();
        }
        if (f63186b) {
            try {
                AbstractC20516a newInstance2 = f63188d.newInstance(servletRequest);
                servletRequest.mo4182a(AbstractC20516a.f63177r_, newInstance2);
                return newInstance2;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else if (f63185a) {
            Object a = servletRequest.mo3907a("org.mortbay.jetty.ajax.Continuation");
            if (a != null) {
                try {
                    if (f63187c != null && !f63187c.isInstance(a)) {
                        newInstance = f63189e.newInstance(servletRequest, a);
                        servletRequest.mo4182a(AbstractC20516a.f63177r_, newInstance);
                        return newInstance;
                    }
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            newInstance = new C20521e(servletRequest);
            servletRequest.mo4182a(AbstractC20516a.f63177r_, newInstance);
            return newInstance;
        } else {
            throw new IllegalStateException("!(Jetty || Servlet 3.0 || ContinuationFilter)");
        }
    }

    @Deprecated
    /* renamed from: a */
    public static AbstractC20516a m5825a(ServletRequest servletRequest, ServletResponse servletResponse) {
        return m5826a(servletRequest);
    }
}
