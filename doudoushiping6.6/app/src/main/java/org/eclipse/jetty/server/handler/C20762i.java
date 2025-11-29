package org.eclipse.jetty.server.handler;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPOutputStream;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.continuation.AbstractC20516a;
import org.eclipse.jetty.continuation.AbstractC20519c;
import org.eclipse.jetty.continuation.C20520d;
import org.eclipse.jetty.http.p559a.AbstractC20528a;
import org.eclipse.jetty.http.p559a.AbstractC20529b;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.handler.i */
/* loaded from: classes.dex */
public class C20762i extends C20769l {

    /* renamed from: g */
    private static final AbstractC20904e f64568g = C20902d.m3444a(C20762i.class);

    /* renamed from: a */
    protected Set<String> f64569a;

    /* renamed from: b */
    protected Set<String> f64570b;

    /* renamed from: c */
    protected int f64571c = 8192;

    /* renamed from: d */
    protected int f64572d = 256;

    /* renamed from: e */
    protected String f64573e = "Accept-Encoding, User-Agent";

    /* renamed from: a */
    public Set<String> m4390a() {
        return this.f64569a;
    }

    /* renamed from: a */
    public void m4386a(Set<String> set) {
        this.f64569a = set;
    }

    /* renamed from: a */
    public void m4387a(String str) {
        if (str != null) {
            this.f64569a = new HashSet();
            StringTokenizer stringTokenizer = new StringTokenizer(str, C16737c.f52602r, false);
            while (stringTokenizer.hasMoreTokens()) {
                this.f64569a.add(stringTokenizer.nextToken());
            }
        }
    }

    /* renamed from: b */
    public Set<String> m4384b() {
        return this.f64570b;
    }

    /* renamed from: b */
    public void m4381b(Set<String> set) {
        this.f64570b = set;
    }

    /* renamed from: b */
    public void m4382b(String str) {
        if (str != null) {
            this.f64570b = new HashSet();
            StringTokenizer stringTokenizer = new StringTokenizer(str, C16737c.f52602r, false);
            while (stringTokenizer.hasMoreTokens()) {
                this.f64570b.add(stringTokenizer.nextToken());
            }
        }
    }

    /* renamed from: c */
    public String m4380c() {
        return this.f64573e;
    }

    /* renamed from: c */
    public void m4379c(String str) {
        this.f64573e = str;
    }

    /* renamed from: d */
    public int m4378d() {
        return this.f64571c;
    }

    /* renamed from: a */
    public void m4389a(int i) {
        this.f64571c = i;
    }

    /* renamed from: e */
    public int m4377e() {
        return this.f64572d;
    }

    /* renamed from: b */
    public void m4383b(int i) {
        this.f64572d = i;
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        if (this.f64586f != null && isStarted()) {
            String i = httpServletRequest.mo3969i("accept-encoding");
            if (i == null || i.indexOf("gzip") < 0 || httpServletResponse.mo3953c("Content-Encoding") || "HEAD".equalsIgnoreCase(httpServletRequest.mo3989E())) {
                this.f64586f.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
                return;
            }
            if (this.f64570b != null) {
                if (this.f64570b.contains(httpServletRequest.mo3969i("User-Agent"))) {
                    this.f64586f.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
                    return;
                }
            }
            final AbstractC20529b a = m4385a(httpServletRequest, httpServletResponse);
            try {
                this.f64586f.mo3899a(str, sVar, httpServletRequest, a);
                AbstractC20516a a2 = C20520d.m5826a(httpServletRequest);
                if (!a2.mo4985i() || !a2.mo4981m()) {
                    a.m5771r();
                } else {
                    a2.mo4997a(new AbstractC20519c() { // from class: org.eclipse.jetty.server.handler.i.1
                        @Override // org.eclipse.jetty.continuation.AbstractC20519c
                        /* renamed from: b */
                        public void mo4271b(AbstractC20516a aVar) {
                        }

                        @Override // org.eclipse.jetty.continuation.AbstractC20519c
                        /* renamed from: a */
                        public void mo4272a(AbstractC20516a aVar) {
                            try {
                                a.m5771r();
                            } catch (IOException e) {
                                C20762i.f64568g.mo3407a(e);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                AbstractC20516a a3 = C20520d.m5826a(httpServletRequest);
                if (a3.mo4985i() && a3.mo4981m()) {
                    a3.mo4997a(new AbstractC20519c() { // from class: org.eclipse.jetty.server.handler.i.1
                        @Override // org.eclipse.jetty.continuation.AbstractC20519c
                        /* renamed from: b */
                        public void mo4271b(AbstractC20516a aVar) {
                        }

                        @Override // org.eclipse.jetty.continuation.AbstractC20519c
                        /* renamed from: a */
                        public void mo4272a(AbstractC20516a aVar) {
                            try {
                                a.m5771r();
                            } catch (IOException e) {
                                C20762i.f64568g.mo3407a(e);
                            }
                        }
                    });
                } else if (!httpServletResponse.mo4040h()) {
                    a.mo4041g();
                    a.m5772q();
                } else {
                    a.m5771r();
                }
                throw th;
            }
        }
    }

    /* renamed from: a */
    protected AbstractC20529b m4385a(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        return new AbstractC20529b(httpServletRequest, httpServletResponse) { // from class: org.eclipse.jetty.server.handler.i.2
            {
                super.m5778a(C20762i.this.f64569a);
                super.mo4047b(C20762i.this.f64571c);
                super.m5777e(C20762i.this.f64572d);
            }

            @Override // org.eclipse.jetty.http.p559a.AbstractC20529b
            /* renamed from: a */
            protected AbstractC20528a mo4374a(HttpServletRequest httpServletRequest2, HttpServletResponse httpServletResponse2) throws IOException {
                return new AbstractC20528a("gzip", httpServletRequest2, this, C20762i.this.f64573e) { // from class: org.eclipse.jetty.server.handler.i.2.1
                    @Override // org.eclipse.jetty.http.p559a.AbstractC20528a
                    /* renamed from: h */
                    protected DeflaterOutputStream mo4373h() throws IOException {
                        return new GZIPOutputStream(this.f63316c.mo4045c(), C20762i.this.f64571c);
                    }
                };
            }

            @Override // org.eclipse.jetty.http.p559a.AbstractC20529b
            /* renamed from: a */
            protected PrintWriter mo4375a(OutputStream outputStream, String str) throws UnsupportedEncodingException {
                return C20762i.this.m4388a(outputStream, str);
            }
        };
    }

    /* renamed from: a */
    protected PrintWriter m4388a(OutputStream outputStream, String str) throws UnsupportedEncodingException {
        return str == null ? new PrintWriter(outputStream) : new PrintWriter(new OutputStreamWriter(outputStream, str));
    }
}
