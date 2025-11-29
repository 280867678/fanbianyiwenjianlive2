package org.eclipse.jetty.server.p566d;

import java.io.IOException;
import java.util.EnumSet;
import java.util.EventListener;
import javax.servlet.DispatcherType;
import javax.servlet.ServletException;
import javax.servlet.SessionTrackingMode;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.eclipse.jetty.http.C20537g;
import org.eclipse.jetty.server.AbstractC20666aa;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.server.handler.AbstractC20780s;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.d.i */
/* loaded from: classes.dex */
public class C20716i extends AbstractC20780s {

    /* renamed from: a */
    static final AbstractC20904e f64448a = C20902d.m3423e("org.eclipse.jetty.server.session");

    /* renamed from: b */
    public static final EnumSet<SessionTrackingMode> f64449b = EnumSet.of(SessionTrackingMode.COOKIE, SessionTrackingMode.URL);

    /* renamed from: c */
    private AbstractC20666aa f64450c;

    public C20716i() {
        this(new C20704e());
    }

    public C20716i(AbstractC20666aa aaVar) {
        m4699a(aaVar);
    }

    /* renamed from: a */
    public AbstractC20666aa m4701a() {
        return this.f64450c;
    }

    /* renamed from: a */
    public void m4699a(AbstractC20666aa aaVar) {
        if (!isStarted()) {
            AbstractC20666aa aaVar2 = this.f64450c;
            if (mo4259X_() != null) {
                mo4259X_().m4015b().m3476a((Object) this, (Object) aaVar2, (Object) aaVar, "sessionManager", true);
            }
            if (aaVar != null) {
                aaVar.mo4874a(this);
            }
            this.f64450c = aaVar;
            if (aaVar2 != null) {
                aaVar2.mo4874a((C20716i) null);
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3754a(C20810w wVar) {
        C20810w X_ = mo4259X_();
        if (!(X_ == null || X_ == wVar)) {
            X_.m4015b().m3476a((Object) this, (Object) this.f64450c, (Object) null, "sessionManager", true);
        }
        super.mo3754a(wVar);
        if (wVar != null && wVar != X_) {
            wVar.m4015b().m3476a((Object) this, (Object) null, (Object) this.f64450c, "sessionManager", true);
        }
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20780s, org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    protected void doStart() throws Exception {
        this.f64450c.start();
        super.doStart();
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    protected void doStop() throws Exception {
        this.f64450c.stop();
        super.doStop();
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20780s
    /* renamed from: b */
    public void mo3735b(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        Throwable th;
        HttpSession httpSession;
        AbstractC20666aa aaVar;
        HttpSession httpSession2;
        HttpSession httpSession3 = null;
        try {
            aaVar = sVar.m4157ak();
            try {
                httpSession = sVar.mo3971a(false);
                try {
                    if (aaVar != this.f64450c) {
                        sVar.m4175a(this.f64450c);
                        sVar.m4177a((HttpSession) null);
                        m4698a(sVar, httpServletRequest);
                    }
                    if (this.f64450c != null) {
                        httpSession2 = sVar.mo3971a(false);
                        if (httpSession2 == null) {
                            httpSession2 = sVar.m4184a((Object) this.f64450c);
                            if (httpSession2 != null) {
                                sVar.m4177a(httpSession2);
                            }
                        } else if (httpSession2 != httpSession) {
                            try {
                                C20537g a = this.f64450c.mo4877a(httpSession2, httpServletRequest.mo4117q());
                                if (a != null) {
                                    sVar.m4161ag().m4050a(a);
                                }
                                httpSession3 = httpSession2;
                            } catch (Throwable th2) {
                                th = th2;
                                httpSession3 = httpSession2;
                                if (httpSession3 != null) {
                                    this.f64450c.mo4858d(httpSession3);
                                }
                                HttpSession a2 = sVar.mo3971a(false);
                                if (!(a2 == null || httpSession != null || a2 == httpSession3)) {
                                    this.f64450c.mo4858d(a2);
                                }
                                if (!(aaVar == null || aaVar == this.f64450c)) {
                                    sVar.m4175a(aaVar);
                                    sVar.m4177a(httpSession);
                                }
                                throw th;
                            }
                        }
                    } else {
                        httpSession2 = null;
                    }
                    if (f64448a.mo3403b()) {
                        f64448a.mo3394c("sessionManager=" + this.f64450c, new Object[0]);
                        f64448a.mo3394c("session=" + httpSession2, new Object[0]);
                    }
                    if (this.f64616k != null) {
                        this.f64616k.mo3735b(str, sVar, httpServletRequest, httpServletResponse);
                    } else if (this.f64615j != null) {
                        this.f64615j.mo3729c(str, sVar, httpServletRequest, httpServletResponse);
                    } else {
                        mo3729c(str, sVar, httpServletRequest, httpServletResponse);
                    }
                    if (httpSession3 != null) {
                        this.f64450c.mo4858d(httpSession3);
                    }
                    HttpSession a3 = sVar.mo3971a(false);
                    if (!(a3 == null || httpSession != null || a3 == httpSession3)) {
                        this.f64450c.mo4858d(a3);
                    }
                    if (aaVar != null && aaVar != this.f64450c) {
                        sVar.m4175a(aaVar);
                        sVar.m4177a(httpSession);
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                httpSession = null;
            }
        } catch (Throwable th5) {
            th = th5;
            aaVar = null;
            httpSession = null;
        }
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20780s
    /* renamed from: c */
    public void mo3729c(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        if (m4316P()) {
            m4314e(str, sVar, httpServletRequest, httpServletResponse);
        } else if (this.f64616k != null && this.f64616k == this.f64586f) {
            this.f64616k.mo3729c(str, sVar, httpServletRequest, httpServletResponse);
        } else if (this.f64586f != null) {
            this.f64586f.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
        }
    }

    /* renamed from: a */
    protected void m4698a(C20801s sVar, HttpServletRequest httpServletRequest) {
        boolean z;
        int indexOf;
        char charAt;
        Cookie[] C;
        String L = httpServletRequest.mo3983L();
        AbstractC20666aa a = m4701a();
        if (L != null && a != null) {
            HttpSession a2 = a.mo4884a(L);
            if (a2 != null && a.mo4879a(a2)) {
                sVar.m4177a(a2);
            }
        } else if (DispatcherType.REQUEST.equals(sVar.mo4195A())) {
            HttpSession httpSession = null;
            boolean z2 = true;
            if (this.f64450c.mo4852h() && (C = httpServletRequest.mo3991C()) != null && C.length > 0) {
                String a3 = a.mo4848l().mo4831a();
                String str = L;
                HttpSession httpSession2 = null;
                int i = 0;
                boolean z3 = false;
                while (true) {
                    if (i >= C.length) {
                        z = z3;
                        L = str;
                        httpSession = httpSession2;
                        break;
                    }
                    if (a3.equalsIgnoreCase(C[i].getName())) {
                        String value = C[i].getValue();
                        f64448a.mo3394c("Got Session ID {} from cookie", value);
                        if (value != null) {
                            HttpSession a4 = a.mo4884a(value);
                            if (a4 != null && a.mo4879a(a4)) {
                                L = value;
                                httpSession = a4;
                                z = true;
                                break;
                            }
                            httpSession2 = a4;
                        } else {
                            f64448a.mo3414a("null session id from cookie", new Object[0]);
                        }
                        str = value;
                        z3 = true;
                    }
                    i++;
                }
            } else {
                z = false;
            }
            if (L == null || httpSession == null) {
                String M = httpServletRequest.mo3982M();
                String g = a.mo4853g();
                if (g != null && (indexOf = M.indexOf(g)) >= 0) {
                    int length = indexOf + g.length();
                    int i2 = length;
                    while (i2 < M.length() && (charAt = M.charAt(i2)) != ';' && charAt != '#' && charAt != '?' && charAt != '/') {
                        i2++;
                    }
                    L = M.substring(length, i2);
                    httpSession = a.mo4884a(L);
                    if (f64448a.mo3403b()) {
                        f64448a.mo3394c("Got Session ID {} from URL", L);
                    }
                    z = false;
                }
            }
            sVar.m4102x(L);
            if (L == null || !z) {
                z2 = false;
            }
            sVar.m4136d(z2);
            if (httpSession != null && a.mo4879a(httpSession)) {
                sVar.m4177a(httpSession);
            }
        }
    }

    /* renamed from: a */
    public void m4700a(EventListener eventListener) {
        AbstractC20666aa aaVar = this.f64450c;
        if (aaVar != null) {
            aaVar.mo4883a(eventListener);
        }
    }

    /* renamed from: b */
    public void m4697b() {
        AbstractC20666aa aaVar = this.f64450c;
        if (aaVar != null) {
            aaVar.mo4863c();
        }
    }
}
