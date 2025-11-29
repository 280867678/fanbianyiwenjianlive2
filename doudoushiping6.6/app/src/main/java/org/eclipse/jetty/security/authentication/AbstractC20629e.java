package org.eclipse.jetty.security.authentication;

import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.eclipse.jetty.security.AbstractC20616a;
import org.eclipse.jetty.security.AbstractC20642k;
import org.eclipse.jetty.security.AbstractC20644m;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.server.p566d.AbstractC20699c;

/* renamed from: org.eclipse.jetty.security.authentication.e */
/* loaded from: classes.dex */
public abstract class AbstractC20629e implements AbstractC20616a {

    /* renamed from: a */
    private boolean f64070a;

    /* renamed from: i */
    protected AbstractC20644m f64071i;

    /* renamed from: j */
    protected AbstractC20642k f64072j;

    /* renamed from: a */
    public AbstractC20671ac mo5304a(String str, Object obj, ServletRequest servletRequest) {
        AbstractC20671ac a = this.f64071i.mo5174a(str, obj);
        if (a == null) {
            return null;
        }
        m5303a((HttpServletRequest) servletRequest, null);
        return a;
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public void mo5302a(AbstractC20616a.AbstractC20617a aVar) {
        this.f64071i = aVar.mo5189d();
        if (this.f64071i != null) {
            this.f64072j = aVar.mo5187e();
            if (this.f64072j != null) {
                this.f64070a = aVar.mo5186f();
                return;
            }
            throw new IllegalStateException("No IdentityService for " + this + " in " + aVar);
        }
        throw new IllegalStateException("No LoginService for " + this + " in " + aVar);
    }

    /* renamed from: k */
    public AbstractC20644m m5301k() {
        return this.f64071i;
    }

    /* renamed from: a */
    protected HttpSession m5303a(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        HttpSession a = httpServletRequest.mo3971a(false);
        if (!(!this.f64070a || a == null || a.mo4931a(AbstractC20699c.f64338l) == Boolean.TRUE)) {
            synchronized (this) {
                a = AbstractC20699c.m4880a(httpServletRequest, a, true);
            }
        }
        return a;
    }
}
