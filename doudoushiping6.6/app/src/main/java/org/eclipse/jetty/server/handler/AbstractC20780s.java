package org.eclipse.jetty.server.handler;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20801s;

/* renamed from: org.eclipse.jetty.server.handler.s */
/* loaded from: classes.dex */
public abstract class AbstractC20780s extends C20769l {

    /* renamed from: a */
    private static final ThreadLocal<AbstractC20780s> f64614a = new ThreadLocal<>();

    /* renamed from: j */
    protected AbstractC20780s f64615j;

    /* renamed from: k */
    protected AbstractC20780s f64616k;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: P */
    public boolean m4316P() {
        return false;
    }

    /* renamed from: b */
    public abstract void mo3735b(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException;

    /* renamed from: c */
    public abstract void mo3729c(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        try {
            this.f64615j = f64614a.get();
            if (this.f64615j == null) {
                f64614a.set(this);
            }
            super.doStart();
            this.f64616k = (AbstractC20780s) mo4257b((Class<AbstractC20789k>) AbstractC20780s.class);
        } finally {
            if (this.f64615j == null) {
                f64614a.set(null);
            }
        }
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public final void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        if (this.f64615j == null) {
            mo3735b(str, sVar, httpServletRequest, httpServletResponse);
        } else {
            mo3729c(str, sVar, httpServletRequest, httpServletResponse);
        }
    }

    /* renamed from: d */
    public final void m4315d(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        AbstractC20780s sVar2 = this.f64616k;
        if (sVar2 != null) {
            sVar2.mo3735b(str, sVar, httpServletRequest, httpServletResponse);
            return;
        }
        AbstractC20780s sVar3 = this.f64615j;
        if (sVar3 != null) {
            sVar3.mo3729c(str, sVar, httpServletRequest, httpServletResponse);
        } else {
            mo3729c(str, sVar, httpServletRequest, httpServletResponse);
        }
    }

    /* renamed from: e */
    public final void m4314e(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        AbstractC20780s sVar2 = this.f64616k;
        if (sVar2 != null && sVar2 == this.f64586f) {
            this.f64616k.mo3729c(str, sVar, httpServletRequest, httpServletResponse);
        } else if (this.f64586f != null) {
            this.f64586f.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
        }
    }
}
