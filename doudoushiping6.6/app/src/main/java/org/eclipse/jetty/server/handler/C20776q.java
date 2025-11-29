package org.eclipse.jetty.server.handler;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.continuation.AbstractC20516a;
import org.eclipse.jetty.continuation.AbstractC20519c;
import org.eclipse.jetty.server.AbstractC20804t;
import org.eclipse.jetty.server.C20681c;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20808v;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.handler.q */
/* loaded from: classes.dex */
public class C20776q extends C20769l {

    /* renamed from: a */
    private static final AbstractC20904e f64598a = C20902d.m3444a(C20776q.class);

    /* renamed from: b */
    private AbstractC20804t f64599b;

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, final C20801s sVar, HttpServletRequest httpServletRequest, final HttpServletResponse httpServletResponse) throws IOException, ServletException {
        C20681c X = sVar.m4190X();
        if (!X.mo4982l()) {
            sVar.m4145b(System.currentTimeMillis());
        }
        try {
            super.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
            if (!X.m5013G()) {
                this.f64599b.mo4095a(sVar, (C20808v) httpServletResponse);
            } else if (X.mo4982l()) {
                X.mo4997a(new AbstractC20519c() { // from class: org.eclipse.jetty.server.handler.q.1
                    @Override // org.eclipse.jetty.continuation.AbstractC20519c
                    /* renamed from: b */
                    public void mo4271b(AbstractC20516a aVar) {
                    }

                    @Override // org.eclipse.jetty.continuation.AbstractC20519c
                    /* renamed from: a */
                    public void mo4272a(AbstractC20516a aVar) {
                        C20776q.this.f64599b.mo4095a(sVar, (C20808v) httpServletResponse);
                    }
                });
            }
        } catch (Throwable th) {
            if (!X.m5013G()) {
                this.f64599b.mo4095a(sVar, (C20808v) httpServletResponse);
            } else if (X.mo4982l()) {
                X.mo4997a(new AbstractC20519c() { // from class: org.eclipse.jetty.server.handler.q.1
                    @Override // org.eclipse.jetty.continuation.AbstractC20519c
                    /* renamed from: b */
                    public void mo4271b(AbstractC20516a aVar) {
                    }

                    @Override // org.eclipse.jetty.continuation.AbstractC20519c
                    /* renamed from: a */
                    public void mo4272a(AbstractC20516a aVar) {
                        C20776q.this.f64599b.mo4095a(sVar, (C20808v) httpServletResponse);
                    }
                });
            }
            throw th;
        }
    }

    /* renamed from: a */
    public void m4340a(AbstractC20804t tVar) {
        try {
            if (this.f64599b != null) {
                this.f64599b.stop();
            }
        } catch (Exception e) {
            f64598a.mo3407a(e);
        }
        if (mo4259X_() != null) {
            mo4259X_().m4015b().m3476a((Object) this, (Object) this.f64599b, (Object) tVar, "logimpl", true);
        }
        this.f64599b = tVar;
        try {
            if (isStarted() && this.f64599b != null) {
                this.f64599b.start();
            }
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3754a(C20810w wVar) {
        if (this.f64599b != null) {
            if (!(mo4259X_() == null || mo4259X_() == wVar)) {
                mo4259X_().m4015b().m3476a((Object) this, (Object) this.f64599b, (Object) null, "logimpl", true);
            }
            super.mo3754a(wVar);
            if (wVar != null && wVar != mo4259X_()) {
                wVar.m4015b().m3476a((Object) this, (Object) null, (Object) this.f64599b, "logimpl", true);
                return;
            }
            return;
        }
        super.mo3754a(wVar);
    }

    /* renamed from: a */
    public AbstractC20804t m4342a() {
        return this.f64599b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        if (this.f64599b == null) {
            f64598a.mo3414a("!RequestLog", new Object[0]);
            this.f64599b = new C20778a();
        }
        super.doStart();
        this.f64599b.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        super.doStop();
        this.f64599b.stop();
        if (this.f64599b instanceof C20778a) {
            this.f64599b = null;
        }
    }

    /* renamed from: org.eclipse.jetty.server.handler.q$a */
    /* loaded from: classes.dex */
    private static class C20778a extends AbstractC20884a implements AbstractC20804t {
        @Override // org.eclipse.jetty.server.AbstractC20804t
        /* renamed from: a */
        public void mo4095a(C20801s sVar, C20808v vVar) {
        }

        private C20778a() {
        }
    }
}
