package org.eclipse.jetty.server.handler;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.util.p573b.AbstractC20884a;

/* renamed from: org.eclipse.jetty.server.handler.m */
/* loaded from: classes.dex */
public class C20770m extends AbstractC20745b {

    /* renamed from: a */
    private volatile AbstractC20789k f64587a;

    /* renamed from: a */
    public AbstractC20789k m4363a() {
        return this.f64587a;
    }

    @Override // org.eclipse.jetty.server.AbstractC20790l
    /* renamed from: p */
    public AbstractC20789k[] mo4256p() {
        return new AbstractC20789k[]{this.f64587a};
    }

    /* renamed from: a */
    public void m4361a(AbstractC20789k kVar) {
        if (kVar != null) {
            try {
                AbstractC20789k kVar2 = this.f64587a;
                this.f64587a = kVar;
                C20810w X_ = mo4259X_();
                kVar.mo3754a(X_);
                mo3492a((Object) kVar);
                if (X_ != null) {
                    X_.m4015b().m3477a(this, kVar2, kVar, "handler");
                }
                if (kVar2 != null) {
                    mo3485b(kVar2);
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            throw new IllegalArgumentException("Parameter handler is null.");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        super.doStop();
    }

    @Override // org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        if (this.f64587a != null && isStarted()) {
            this.f64587a.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
        }
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3754a(C20810w wVar) {
        C20810w X_ = mo4259X_();
        if (wVar != X_) {
            if (!isRunning()) {
                super.mo3754a(wVar);
                AbstractC20789k a = m4363a();
                if (a != null) {
                    a.mo3754a(wVar);
                }
                if (wVar != null && wVar != X_) {
                    wVar.m4015b().m3477a(this, (Object) null, this.f64587a, "handler");
                    return;
                }
                return;
            }
            throw new IllegalStateException(AbstractC20884a.RUNNING);
        }
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20745b
    /* renamed from: a */
    protected Object mo4362a(Object obj, Class cls) {
        return m4583a(this.f64587a, obj, cls);
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20892d, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: q */
    public void mo3455q() {
        if (isStopped()) {
            AbstractC20789k a = m4363a();
            if (a != null) {
                m4361a((AbstractC20789k) null);
                a.mo3455q();
            }
            super.mo3455q();
            return;
        }
        throw new IllegalStateException("!STOPPED");
    }
}
