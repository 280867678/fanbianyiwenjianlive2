package org.eclipse.jetty.security.authentication;

import java.io.IOException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.security.C20661v;
import org.eclipse.jetty.security.ServerAuthException;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.server.AbstractC20727f;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.security.Constraint;

/* renamed from: org.eclipse.jetty.security.authentication.h */
/* loaded from: classes.dex */
public class C20632h extends AbstractC20629e {

    /* renamed from: a */
    private static final AbstractC20904e f64079a = C20902d.m3444a(C20632h.class);

    /* renamed from: b */
    private String f64080b;

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public boolean mo5288a(ServletRequest servletRequest, ServletResponse servletResponse, boolean z, AbstractC20727f.AbstractC20738f fVar) throws ServerAuthException {
        return true;
    }

    public C20632h() {
        this.f64080b = Constraint.__SPNEGO_AUTH;
    }

    public C20632h(String str) {
        this.f64080b = Constraint.__SPNEGO_AUTH;
        this.f64080b = str;
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public String mo5290a() {
        return this.f64080b;
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public AbstractC20727f mo5289a(ServletRequest servletRequest, ServletResponse servletResponse, boolean z) throws ServerAuthException {
        AbstractC20671ac a;
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;
        String i = ((HttpServletRequest) servletRequest).mo3969i("Authorization");
        if (!z) {
            return new C20622c(this);
        }
        if (i == null) {
            try {
                if (C20622c.m5313a(httpServletResponse)) {
                    return AbstractC20727f.f64475c;
                }
                f64079a.mo3394c("SpengoAuthenticator: sending challenge", new Object[0]);
                httpServletResponse.mo3960a(C20552k.f63509ae, C20552k.f63621k);
                httpServletResponse.mo3954c(401);
                return AbstractC20727f.f64477e;
            } catch (IOException e) {
                throw new ServerAuthException(e);
            }
        } else if (i == null || !i.startsWith(C20552k.f63621k) || (a = mo5304a((String) null, i.substring(10), servletRequest)) == null) {
            return AbstractC20727f.f64475c;
        } else {
            return new C20661v(mo5290a(), a);
        }
    }
}
