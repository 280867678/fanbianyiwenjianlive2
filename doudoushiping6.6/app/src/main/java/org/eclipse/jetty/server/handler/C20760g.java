package org.eclipse.jetty.server.handler;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.net.URL;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.util.C20934g;
import org.eclipse.jetty.util.C20950k;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p576e.AbstractC20925e;

/* renamed from: org.eclipse.jetty.server.handler.g */
/* loaded from: classes.dex */
public class C20760g extends AbstractC20742a {

    /* renamed from: e */
    private static final AbstractC20904e f64560e = C20902d.m3444a(C20760g.class);

    /* renamed from: b */
    byte[] f64562b;

    /* renamed from: a */
    final long f64561a = (System.currentTimeMillis() / 1000) * 1000;

    /* renamed from: c */
    boolean f64563c = true;

    /* renamed from: d */
    boolean f64564d = true;

    public C20760g() {
        try {
            URL resource = getClass().getClassLoader().getResource("org/eclipse/jetty/favicon.ico");
            if (resource != null) {
                this.f64562b = C20950k.m3078c(AbstractC20925e.m3353a(resource).mo3322f());
            }
        } catch (Exception e) {
            f64560e.mo3407a(e);
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        if (!httpServletResponse.mo4040h() && !sVar.m4149as()) {
            sVar.m4139c(true);
            String E = httpServletRequest.mo3989E();
            if (!this.f64563c || this.f64562b == null || !E.equals("GET") || !httpServletRequest.mo3982M().equals("/favicon.ico")) {
                if (!E.equals("GET") || !httpServletRequest.mo3982M().equals("/")) {
                    httpServletResponse.mo3954c(404);
                    return;
                }
                httpServletResponse.mo3952d(404);
                httpServletResponse.mo4046b("text/html");
                C20934g gVar = new C20934g(1500);
                gVar.write("<HTML>\n<HEAD>\n<TITLE>Error 404 - Not Found");
                gVar.write("</TITLE>\n<BODY>\n<H2>Error 404 - Not Found.</H2>\n");
                gVar.write("No context on this server matched or handled this request.<BR>");
                if (this.f64564d) {
                    gVar.write("Contexts known to this server are: <ul>");
                    C20810w X_ = mo4259X_();
                    AbstractC20789k[] a = X_ == null ? null : X_.mo4258a(C20751d.class);
                    for (int i = 0; a != null && i < a.length; i++) {
                        C20751d dVar = (C20751d) a[i];
                        if (dVar.isRunning()) {
                            gVar.write("<li><a href=\"");
                            if (dVar.m4474f() != null && dVar.m4474f().length > 0) {
                                gVar.write("http://" + dVar.m4474f()[0] + C16737c.f52579I + httpServletRequest.mo4109u());
                            }
                            gVar.write(dVar.m4461k());
                            if (dVar.m4461k().length() > 1 && dVar.m4461k().endsWith("/")) {
                                gVar.write("/");
                            }
                            gVar.write("\">");
                            gVar.write(dVar.m4461k());
                            if (dVar.m4474f() != null && dVar.m4474f().length > 0) {
                                gVar.write("&nbsp;@&nbsp;" + dVar.m4474f()[0] + C16737c.f52579I + httpServletRequest.mo4109u());
                            }
                            gVar.write("&nbsp;--->&nbsp;");
                            gVar.write(dVar.toString());
                            gVar.write("</a></li>\n");
                        } else {
                            gVar.write("<li>");
                            gVar.write(dVar.m4461k());
                            if (dVar.m4474f() != null && dVar.m4474f().length > 0) {
                                gVar.write("&nbsp;@&nbsp;" + dVar.m4474f()[0] + C16737c.f52579I + httpServletRequest.mo4109u());
                            }
                            gVar.write("&nbsp;--->&nbsp;");
                            gVar.write(dVar.toString());
                            if (dVar.isFailed()) {
                                gVar.write(" [failed]");
                            }
                            if (dVar.isStopped()) {
                                gVar.write(" [stopped]");
                            }
                            gVar.write("</li>\n");
                        }
                    }
                }
                for (int i2 = 0; i2 < 10; i2++) {
                    gVar.write("\n<!-- Padding for IE                  -->");
                }
                gVar.write("\n</BODY>\n</HTML>\n");
                gVar.flush();
                httpServletResponse.mo4055a(gVar.m3212b());
                ServletOutputStream c = httpServletResponse.mo4045c();
                gVar.m3214a(c);
                c.close();
            } else if (httpServletRequest.mo3970h("If-Modified-Since") == this.f64561a) {
                httpServletResponse.mo3952d(304);
            } else {
                httpServletResponse.mo3952d(200);
                httpServletResponse.mo4046b("image/x-icon");
                httpServletResponse.mo4055a(this.f64562b.length);
                httpServletResponse.mo3961a("Last-Modified", this.f64561a);
                httpServletResponse.mo3960a("Cache-Control", "max-age=360000,public");
                httpServletResponse.mo4045c().write(this.f64562b);
            }
        }
    }

    /* renamed from: a */
    public boolean m4407a() {
        return this.f64563c;
    }

    /* renamed from: a */
    public void m4406a(boolean z) {
        this.f64563c = z;
    }

    /* renamed from: b */
    public boolean m4405b() {
        return this.f64564d;
    }

    /* renamed from: b */
    public void m4404b(boolean z) {
        this.f64564d = z;
    }
}
