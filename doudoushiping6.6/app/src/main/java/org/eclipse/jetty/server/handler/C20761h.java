package org.eclipse.jetty.server.handler;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.C20560r;
import org.eclipse.jetty.http.HttpStatus;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.util.C20934g;

/* renamed from: org.eclipse.jetty.server.handler.h */
/* loaded from: classes.dex */
public class C20761h extends AbstractC20742a {

    /* renamed from: a */
    boolean f64565a = true;

    /* renamed from: b */
    boolean f64566b = true;

    /* renamed from: c */
    String f64567c = "must-revalidate,no-cache,no-store";

    @Override // org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException {
        AbstractC20675b a = AbstractC20675b.m5059a();
        a.m5038n().m4139c(true);
        String E = httpServletRequest.mo3989E();
        if (E.equals("GET") || E.equals("POST") || E.equals("HEAD")) {
            httpServletResponse.mo4046b(C20560r.f63804h);
            String str2 = this.f64567c;
            if (str2 != null) {
                httpServletResponse.mo3960a("Cache-Control", str2);
            }
            C20934g gVar = new C20934g(4096);
            m4399a(httpServletRequest, gVar, a.m5037r().mo3964T_(), a.m5037r().m4031s());
            gVar.flush();
            httpServletResponse.mo4055a(gVar.m3212b());
            gVar.m3214a(httpServletResponse.mo4045c());
            gVar.m3206g();
        }
    }

    /* renamed from: a */
    protected void m4399a(HttpServletRequest httpServletRequest, Writer writer, int i, String str) throws IOException {
        m4397a(httpServletRequest, writer, i, str, this.f64565a);
    }

    /* renamed from: a */
    protected void m4397a(HttpServletRequest httpServletRequest, Writer writer, int i, String str, boolean z) throws IOException {
        if (str == null) {
            str = HttpStatus.m5811b(i);
        }
        String str2 = str;
        writer.write("<html>\n<head>\n");
        m4394b(httpServletRequest, writer, i, str2);
        writer.write("</head>\n<body>");
        m4393b(httpServletRequest, writer, i, str2, z);
        writer.write("\n</body>\n</html>\n");
    }

    /* renamed from: b */
    protected void m4394b(HttpServletRequest httpServletRequest, Writer writer, int i, String str) throws IOException {
        writer.write("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=ISO-8859-1\"/>\n");
        writer.write("<title>Error ");
        writer.write(Integer.toString(i));
        if (this.f64566b) {
            writer.write(32);
            m4402a(writer, str);
        }
        writer.write("</title>\n");
    }

    /* renamed from: b */
    protected void m4393b(HttpServletRequest httpServletRequest, Writer writer, int i, String str, boolean z) throws IOException {
        m4398a(httpServletRequest, writer, i, str, httpServletRequest.mo3982M());
        if (z) {
            m4400a(httpServletRequest, writer);
        }
        writer.write("<hr /><i><small>Powered by Jetty://</small></i>");
        for (int i2 = 0; i2 < 20; i2++) {
            writer.write("<br/>                                                \n");
        }
    }

    /* renamed from: a */
    protected void m4398a(HttpServletRequest httpServletRequest, Writer writer, int i, String str, String str2) throws IOException {
        writer.write("<h2>HTTP ERROR ");
        writer.write(Integer.toString(i));
        writer.write("</h2>\n<p>Problem accessing ");
        m4402a(writer, str2);
        writer.write(". Reason:\n<pre>    ");
        m4402a(writer, str);
        writer.write("</pre></p>");
    }

    /* renamed from: a */
    protected void m4400a(HttpServletRequest httpServletRequest, Writer writer) throws IOException {
        for (Throwable th = (Throwable) httpServletRequest.mo3907a(RequestDispatcher.f59336k); th != null; th = th.getCause()) {
            writer.write("<h3>Caused by:</h3><pre>");
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            printWriter.flush();
            m4402a(writer, stringWriter.getBuffer().toString());
            writer.write("</pre>\n");
        }
    }

    /* renamed from: a */
    public String m4403a() {
        return this.f64567c;
    }

    /* renamed from: a */
    public void m4401a(String str) {
        this.f64567c = str;
    }

    /* renamed from: b */
    public boolean m4395b() {
        return this.f64565a;
    }

    /* renamed from: a */
    public void m4396a(boolean z) {
        this.f64565a = z;
    }

    /* renamed from: b */
    public void m4392b(boolean z) {
        this.f64566b = z;
    }

    /* renamed from: c */
    public boolean m4391c() {
        return this.f64566b;
    }

    /* renamed from: a */
    protected void m4402a(Writer writer, String str) throws IOException {
        if (str != null) {
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt == '&') {
                    writer.write("&amp;");
                } else if (charAt == '<') {
                    writer.write("&lt;");
                } else if (charAt == '>') {
                    writer.write("&gt;");
                } else if (!Character.isISOControl(charAt) || Character.isWhitespace(charAt)) {
                    writer.write(charAt);
                } else {
                    writer.write(63);
                }
            }
        }
    }
}
