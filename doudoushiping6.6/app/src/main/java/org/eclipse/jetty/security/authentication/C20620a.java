package org.eclipse.jetty.security.authentication;

import co.tinode.tinodesdk.model.AuthScheme;
import java.io.IOException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import kotlin.text.C19749ac;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.security.C20661v;
import org.eclipse.jetty.security.ServerAuthException;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.server.AbstractC20727f;
import org.eclipse.jetty.util.C20919e;
import org.eclipse.jetty.util.C20975u;

/* renamed from: org.eclipse.jetty.security.authentication.a */
/* loaded from: classes.dex */
public class C20620a extends AbstractC20629e {
    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public String mo5290a() {
        return "BASIC";
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public boolean mo5288a(ServletRequest servletRequest, ServletResponse servletResponse, boolean z, AbstractC20727f.AbstractC20738f fVar) throws ServerAuthException {
        return true;
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public AbstractC20727f mo5289a(ServletRequest servletRequest, ServletResponse servletResponse, boolean z) throws ServerAuthException {
        int indexOf;
        String b;
        int indexOf2;
        AbstractC20671ac a;
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;
        String i = httpServletRequest.mo3969i("Authorization");
        try {
            if (!z) {
                return new C20622c(this);
            }
            if (i != null && (indexOf = i.indexOf(32)) > 0 && AuthScheme.LOGIN_BASIC.equalsIgnoreCase(i.substring(0, indexOf)) && (indexOf2 = (b = C20919e.m3365b(i.substring(indexOf + 1), C20975u.f65395d)).indexOf(58)) > 0 && (a = mo5304a(b.substring(0, indexOf2), b.substring(indexOf2 + 1), httpServletRequest)) != null) {
                return new C20661v(mo5290a(), a);
            }
            if (C20622c.m5313a(httpServletResponse)) {
                return AbstractC20727f.f64475c;
            }
            httpServletResponse.mo3960a(C20552k.f63509ae, "basic realm=\"" + this.f64071i.mo5169e() + C19749ac.f60351a);
            httpServletResponse.mo3954c(401);
            return AbstractC20727f.f64477e;
        } catch (IOException e) {
            throw new ServerAuthException(e);
        }
    }
}
