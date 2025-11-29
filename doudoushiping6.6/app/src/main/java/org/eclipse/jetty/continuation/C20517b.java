package org.eclipse.jetty.continuation;

import com.xiaomi.mipush.sdk.C16737c;
import javax.servlet.Filter;
import javax.servlet.FilterConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletResponse;

/* renamed from: org.eclipse.jetty.continuation.b */
/* loaded from: classes.dex */
public class C20517b implements Filter {

    /* renamed from: a */
    static boolean f63178a;

    /* renamed from: b */
    static boolean f63179b;

    /* renamed from: c */
    ServletContext f63180c;

    /* renamed from: d */
    private boolean f63181d;

    /* renamed from: e */
    private boolean f63182e;

    /* renamed from: f */
    private boolean f63183f;

    /* renamed from: g */
    private boolean f63184g;

    /* renamed from: org.eclipse.jetty.continuation.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC20518a extends AbstractC20516a {
        /* renamed from: a */
        boolean mo5817a();

        /* renamed from: b */
        boolean mo5816b(ServletResponse servletResponse);
    }

    @Override // javax.servlet.Filter
    /* renamed from: a */
    public void mo5831a() {
    }

    @Override // javax.servlet.Filter
    /* renamed from: a */
    public void mo5828a(FilterConfig filterConfig) throws ServletException {
        boolean equals = "org.eclipse.jetty.servlet".equals(filterConfig.getClass().getPackage().getName());
        this.f63180c = filterConfig.getServletContext();
        String initParameter = filterConfig.getInitParameter("debug");
        boolean z = false;
        this.f63184g = initParameter != null && Boolean.parseBoolean(initParameter);
        if (this.f63184g) {
            f63179b = true;
        }
        String initParameter2 = filterConfig.getInitParameter("jetty6");
        if (initParameter2 == null) {
            initParameter2 = filterConfig.getInitParameter("partial");
        }
        if (initParameter2 != null) {
            this.f63182e = Boolean.parseBoolean(initParameter2);
        } else {
            this.f63182e = C20520d.f63185a && !equals;
        }
        String initParameter3 = filterConfig.getInitParameter("faux");
        if (initParameter3 != null) {
            this.f63181d = Boolean.parseBoolean(initParameter3);
        } else {
            this.f63181d = !equals && !this.f63182e && this.f63180c.mo4439b() < 3;
        }
        if (this.f63181d || this.f63182e) {
            z = true;
        }
        this.f63183f = z;
        if (this.f63184g) {
            ServletContext servletContext = this.f63180c;
            servletContext.mo4424i("ContinuationFilter  jetty=" + equals + " jetty6=" + this.f63182e + " faux=" + this.f63181d + " filtered=" + this.f63183f + " servlet3=" + C20520d.f63186b);
        }
        f63178a = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
        if (r3.mo5816b(r8) != false) goto L18;
     */
    @Override // javax.servlet.Filter
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo5827a(javax.servlet.ServletRequest r7, javax.servlet.ServletResponse r8, javax.servlet.FilterChain r9) throws java.io.IOException, javax.servlet.ServletException {
        /*
            r6 = this;
            boolean r0 = r6.f63183f
            if (r0 == 0) goto L6c
            java.lang.String r0 = "org.eclipse.jetty.continuation"
            java.lang.Object r1 = r7.mo3907a(r0)
            org.eclipse.jetty.continuation.a r1 = (org.eclipse.jetty.continuation.AbstractC20516a) r1
            boolean r2 = r6.f63181d
            if (r2 == 0) goto L1f
            if (r1 == 0) goto L16
            boolean r2 = r1 instanceof org.eclipse.jetty.continuation.C20521e
            if (r2 != 0) goto L1f
        L16:
            org.eclipse.jetty.continuation.e r1 = new org.eclipse.jetty.continuation.e
            r1.<init>(r7)
            r7.mo4182a(r0, r1)
            goto L21
        L1f:
            org.eclipse.jetty.continuation.b$a r1 = (org.eclipse.jetty.continuation.C20517b.AbstractC20518a) r1
        L21:
            r2 = 0
            r3 = r1
        L23:
            r1 = 0
        L24:
            if (r1 != 0) goto L76
            r1 = 1
            if (r3 == 0) goto L2f
            boolean r4 = r3.mo5816b(r8)     // Catch: java.lang.Throwable -> L43 org.eclipse.jetty.continuation.ContinuationThrowable -> L45
            if (r4 == 0) goto L32
        L2f:
            r9.mo3714a(r7, r8)     // Catch: java.lang.Throwable -> L43 org.eclipse.jetty.continuation.ContinuationThrowable -> L45
        L32:
            if (r3 != 0) goto L3a
            java.lang.Object r3 = r7.mo3907a(r0)
            org.eclipse.jetty.continuation.b$a r3 = (org.eclipse.jetty.continuation.C20517b.AbstractC20518a) r3
        L3a:
            if (r3 == 0) goto L24
            boolean r4 = r3.mo5817a()
            if (r4 == 0) goto L23
            goto L24
        L43:
            r8 = move-exception
            goto L5c
        L45:
            r4 = move-exception
            java.lang.String r5 = "faux"
            r6.m5829a(r5, r4)     // Catch: java.lang.Throwable -> L43
            if (r3 != 0) goto L53
            java.lang.Object r3 = r7.mo3907a(r0)
            org.eclipse.jetty.continuation.b$a r3 = (org.eclipse.jetty.continuation.C20517b.AbstractC20518a) r3
        L53:
            if (r3 == 0) goto L24
            boolean r4 = r3.mo5817a()
            if (r4 == 0) goto L23
            goto L24
        L5c:
            if (r3 != 0) goto L65
            java.lang.Object r7 = r7.mo3907a(r0)
            r3 = r7
            org.eclipse.jetty.continuation.b$a r3 = (org.eclipse.jetty.continuation.C20517b.AbstractC20518a) r3
        L65:
            if (r3 == 0) goto L6b
            boolean r7 = r3.mo5817a()
        L6b:
            throw r8
        L6c:
            r9.mo3714a(r7, r8)     // Catch: org.eclipse.jetty.continuation.ContinuationThrowable -> L70
            goto L76
        L70:
            r7 = move-exception
            java.lang.String r8 = "caught"
            r6.m5829a(r8, r7)
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.continuation.C20517b.mo5827a(javax.servlet.ServletRequest, javax.servlet.ServletResponse, javax.servlet.FilterChain):void");
    }

    /* renamed from: a */
    private void m5830a(String str) {
        if (this.f63184g) {
            this.f63180c.mo4424i(str);
        }
    }

    /* renamed from: a */
    private void m5829a(String str, Throwable th) {
        if (!this.f63184g) {
            return;
        }
        if (th instanceof ContinuationThrowable) {
            ServletContext servletContext = this.f63180c;
            servletContext.mo4424i(str + C16737c.f52579I + th);
            return;
        }
        this.f63180c.mo4441a(str, th);
    }
}
