package org.eclipse.jetty.server.handler;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.handler.t */
/* loaded from: classes.dex */
public class C20781t extends AbstractC20742a {

    /* renamed from: a */
    private static final AbstractC20904e f64617a = C20902d.m3444a(C20781t.class);

    /* renamed from: b */
    private final String f64618b;

    /* renamed from: c */
    private final C20810w f64619c;

    /* renamed from: d */
    private boolean f64620d = false;

    public C20781t(C20810w wVar, String str) {
        this.f64619c = wVar;
        this.f64618b = str;
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [org.eclipse.jetty.server.handler.t$1] */
    @Override // org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        if (str.equals("/shutdown")) {
            if (!httpServletRequest.mo3989E().equals("POST")) {
                httpServletResponse.mo3954c(400);
            } else if (!m4307c(httpServletRequest)) {
                AbstractC20904e eVar = f64617a;
                eVar.mo3414a("Unauthorized shutdown attempt from " + m4312a(httpServletRequest), new Object[0]);
                httpServletResponse.mo3954c(401);
            } else if (!m4308b(httpServletRequest)) {
                AbstractC20904e eVar2 = f64617a;
                eVar2.mo3414a("Unauthorized shutdown attempt from " + m4312a(httpServletRequest), new Object[0]);
                httpServletResponse.mo3954c(401);
            } else {
                AbstractC20904e eVar3 = f64617a;
                eVar3.mo3400b("Shutting down by request from " + m4312a(httpServletRequest), new Object[0]);
                new Thread() { // from class: org.eclipse.jetty.server.handler.t.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            C20781t.this.m4309b();
                        } catch (InterruptedException e) {
                            C20781t.f64617a.mo3390d(e);
                        } catch (Exception e2) {
                            throw new RuntimeException("Shutting down server", e2);
                        }
                    }
                }.start();
            }
        }
    }

    /* renamed from: b */
    private boolean m4308b(HttpServletRequest httpServletRequest) {
        return "127.0.0.1".equals(m4312a(httpServletRequest));
    }

    /* renamed from: a */
    protected String m4312a(HttpServletRequest httpServletRequest) {
        return httpServletRequest.mo4124m();
    }

    /* renamed from: c */
    private boolean m4307c(HttpServletRequest httpServletRequest) {
        return this.f64618b.equals(httpServletRequest.mo4140c("token"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4309b() throws Exception {
        this.f64619c.stop();
        if (this.f64620d) {
            System.exit(0);
        }
    }

    /* renamed from: a */
    public void m4310a(boolean z) {
        this.f64620d = z;
    }
}
