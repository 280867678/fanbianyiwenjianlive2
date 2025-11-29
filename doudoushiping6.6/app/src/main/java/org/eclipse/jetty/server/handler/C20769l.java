package org.eclipse.jetty.server.handler;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.util.p573b.AbstractC20884a;

/* renamed from: org.eclipse.jetty.server.handler.l */
/* loaded from: classes.dex */
public class C20769l extends AbstractC20745b {

    /* renamed from: f */
    protected AbstractC20789k f64586f;

    /* renamed from: J */
    public AbstractC20789k m4366J() {
        return this.f64586f;
    }

    @Override // org.eclipse.jetty.server.AbstractC20790l
    /* renamed from: p */
    public AbstractC20789k[] mo4256p() {
        AbstractC20789k kVar = this.f64586f;
        return kVar == null ? new AbstractC20789k[0] : new AbstractC20789k[]{kVar};
    }

    /* renamed from: a */
    public void m4365a(AbstractC20789k kVar) {
        if (!isStarted()) {
            AbstractC20789k kVar2 = this.f64586f;
            this.f64586f = kVar;
            if (kVar != null) {
                kVar.mo3754a(mo4259X_());
            }
            if (mo4259X_() != null) {
                mo4259X_().m4015b().m3477a(this, kVar2, kVar, "handler");
                return;
            }
            return;
        }
        throw new IllegalStateException(AbstractC20884a.STARTED);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        AbstractC20789k kVar = this.f64586f;
        if (kVar != null) {
            kVar.start();
        }
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        AbstractC20789k kVar = this.f64586f;
        if (kVar != null) {
            kVar.stop();
        }
        super.doStop();
    }

    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        if (this.f64586f != null && isStarted()) {
            this.f64586f.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
        }
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3754a(C20810w wVar) {
        C20810w X_ = mo4259X_();
        if (wVar != X_) {
            if (!isStarted()) {
                super.mo3754a(wVar);
                AbstractC20789k J = m4366J();
                if (J != null) {
                    J.mo3754a(wVar);
                }
                if (wVar != null && wVar != X_) {
                    wVar.m4015b().m3477a(this, (Object) null, this.f64586f, "handler");
                    return;
                }
                return;
            }
            throw new IllegalStateException(AbstractC20884a.STARTED);
        }
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20745b
    /* renamed from: a */
    protected Object mo4362a(Object obj, Class cls) {
        return m4583a(this.f64586f, obj, cls);
    }

    /* renamed from: c */
    public <H extends AbstractC20789k> H m4364c(Class<H> cls) {
        C20769l lVar = this;
        while (lVar != null) {
            if (cls.isInstance(lVar)) {
                return lVar;
            }
            AbstractC20789k J = lVar.m4366J();
            if (!(J instanceof C20769l)) {
                return null;
            }
            lVar = (C20769l) J;
        }
        return null;
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20892d, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: q */
    public void mo3455q() {
        if (isStopped()) {
            AbstractC20789k J = m4366J();
            if (J != null) {
                m4365a((AbstractC20789k) null);
                J.mo3455q();
            }
            super.mo3455q();
            return;
        }
        throw new IllegalStateException("!STOPPED");
    }
}
