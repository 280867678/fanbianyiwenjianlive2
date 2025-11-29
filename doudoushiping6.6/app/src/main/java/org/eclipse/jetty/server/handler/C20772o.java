package org.eclipse.jetty.server.handler;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.AbstractC20790l;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.util.C20977w;

/* renamed from: org.eclipse.jetty.server.handler.o */
/* loaded from: classes.dex */
public class C20772o extends C20751d {

    /* renamed from: c */
    final C20774a f64591c = new C20774a();

    /* renamed from: d */
    String f64592d;

    /* renamed from: e */
    boolean f64593e;

    /* renamed from: g */
    boolean f64594g;

    /* renamed from: h */
    boolean f64595h;

    /* renamed from: i */
    String f64596i;

    public C20772o() {
        m4365a((AbstractC20789k) this.f64591c);
        m4490b(true);
    }

    public C20772o(AbstractC20790l lVar, String str, String str2) {
        super(lVar, str);
        this.f64592d = str2;
        m4365a((AbstractC20789k) this.f64591c);
    }

    /* renamed from: K */
    public boolean m4352K() {
        return this.f64593e;
    }

    /* renamed from: f */
    public void m4347f(boolean z) {
        this.f64593e = z;
    }

    /* renamed from: L */
    public String m4351L() {
        return this.f64592d;
    }

    /* renamed from: m */
    public void m4344m(String str) {
        this.f64592d = str;
    }

    /* renamed from: M */
    public boolean m4350M() {
        return this.f64595h;
    }

    /* renamed from: g */
    public void m4346g(boolean z) {
        this.f64595h = z;
    }

    /* renamed from: N */
    public boolean m4349N() {
        return this.f64594g;
    }

    /* renamed from: h */
    public void m4345h(boolean z) {
        this.f64594g = z;
    }

    /* renamed from: org.eclipse.jetty.server.handler.o$a */
    /* loaded from: classes.dex */
    private class C20774a extends AbstractC20742a {
        private C20774a() {
        }

        @Override // org.eclipse.jetty.server.AbstractC20789k
        /* renamed from: a */
        public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
            if (C20772o.this.f64592d != null) {
                String str2 = C20772o.this.f64592d;
                if (!C20772o.this.f64593e && httpServletRequest.mo3909F() != null) {
                    str2 = C20977w.m2928a(str2, httpServletRequest.mo3909F());
                }
                StringBuilder sb = C20977w.m2920f(str2) ? new StringBuilder() : sVar.m4160ah();
                sb.append(str2);
                if (!C20772o.this.f64594g && httpServletRequest.mo3986I() != null) {
                    sb.append('?');
                    sb.append(httpServletRequest.mo3986I().replaceAll("\r\n?&=", "!"));
                }
                httpServletResponse.mo3960a("Location", sb.toString());
                if (C20772o.this.f64596i != null) {
                    httpServletResponse.mo3960a("Expires", C20772o.this.f64596i);
                }
                httpServletResponse.mo3952d(C20772o.this.f64595h ? 301 : 302);
                httpServletResponse.mo4055a(0);
                sVar.m4139c(true);
            }
        }
    }

    /* renamed from: O */
    public String m4348O() {
        return this.f64596i;
    }

    /* renamed from: n */
    public void m4343n(String str) {
        this.f64596i = str;
    }
}
