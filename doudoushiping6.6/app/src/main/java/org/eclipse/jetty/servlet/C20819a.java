package org.eclipse.jetty.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.C20786j;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.server.handler.C20761h;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.servlet.a */
/* loaded from: classes.dex */
public class C20819a extends C20761h {

    /* renamed from: d */
    public static final String f64848d = "org.eclipse.jetty.server.error_page";

    /* renamed from: e */
    public static final String f64849e = "org.eclipse.jetty.server.error_page.global";

    /* renamed from: g */
    private static final AbstractC20904e f64850g = C20902d.m3444a(C20819a.class);

    /* renamed from: f */
    protected ServletContext f64851f;

    /* renamed from: h */
    private final Map<String, String> f64852h = new HashMap();

    /* renamed from: i */
    private final List<C20820a> f64853i = new ArrayList();

    @Override // org.eclipse.jetty.server.handler.C20761h, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException {
        String str2;
        Integer num;
        String E = httpServletRequest.mo3989E();
        if (E.equals("GET") || E.equals("POST") || E.equals("HEAD")) {
            if (this.f64852h != null) {
                String str3 = null;
                Class<?> cls = (Class) httpServletRequest.mo3907a(RequestDispatcher.f59337l);
                if (ServletException.class.equals(cls) && (str3 = this.f64852h.get(cls.getName())) == null) {
                    Throwable th = (Throwable) httpServletRequest.mo3907a(RequestDispatcher.f59336k);
                    while (th instanceof ServletException) {
                        th = ((ServletException) th).getRootCause();
                    }
                    if (th != null) {
                        cls = th.getClass();
                    }
                }
                while (str3 == null && cls != null) {
                    str3 = this.f64852h.get(cls.getName());
                    cls = cls.getSuperclass();
                }
                if (str3 == null && (num = (Integer) httpServletRequest.mo3907a(RequestDispatcher.f59341p)) != null && (str3 = this.f64852h.get(Integer.toString(num.intValue()))) == null && this.f64853i != null) {
                    int i = 0;
                    while (true) {
                        if (i >= this.f64853i.size()) {
                            break;
                        }
                        C20820a aVar = this.f64853i.get(i);
                        if (aVar.m3895a(num.intValue())) {
                            str3 = aVar.m3896a();
                            break;
                        }
                        i++;
                    }
                }
                if (str3 == null) {
                    str3 = this.f64852h.get(f64849e);
                }
                if (str3 != null && ((str2 = (String) httpServletRequest.mo3907a(f64848d)) == null || !str2.equals(str3))) {
                    httpServletRequest.mo4182a(f64848d, (Object) str3);
                    C20786j jVar = (C20786j) this.f64851f.mo4429f(str3);
                    try {
                        if (jVar != null) {
                            jVar.m4260c(httpServletRequest, httpServletResponse);
                            return;
                        }
                        AbstractC20904e eVar = f64850g;
                        eVar.mo3414a("No error page " + str3, new Object[0]);
                    } catch (ServletException e) {
                        f64850g.mo3415a(C20902d.f65082a, e);
                        return;
                    }
                }
            }
            super.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
            return;
        }
        AbstractC20675b.m5059a().m5038n().m4139c(true);
    }

    /* renamed from: d */
    public Map<String, String> m3897d() {
        return this.f64852h;
    }

    /* renamed from: a */
    public void m3898a(Map<String, String> map) {
        this.f64852h.clear();
        if (map != null) {
            this.f64852h.putAll(map);
        }
    }

    /* renamed from: a */
    public void m3901a(Class<? extends Throwable> cls, String str) {
        this.f64852h.put(cls.getName(), str);
    }

    /* renamed from: a */
    public void m3900a(String str, String str2) {
        this.f64852h.put(str, str2);
    }

    /* renamed from: a */
    public void m3902a(int i, String str) {
        this.f64852h.put(Integer.toString(i), str);
    }

    /* renamed from: a */
    public void m3903a(int i, int i2, String str) {
        this.f64853i.add(new C20820a(i, i2, str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        super.doStart();
        this.f64851f = C20751d.m4513a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        super.doStop();
    }

    /* renamed from: org.eclipse.jetty.servlet.a$a */
    /* loaded from: classes.dex */
    private class C20820a {

        /* renamed from: b */
        private int f64855b;

        /* renamed from: c */
        private int f64856c;

        /* renamed from: d */
        private String f64857d;

        C20820a(int i, int i2, String str) throws IllegalArgumentException {
            if (i <= i2) {
                this.f64855b = i;
                this.f64856c = i2;
                this.f64857d = str;
                return;
            }
            throw new IllegalArgumentException("from>to");
        }

        /* renamed from: a */
        boolean m3895a(int i) {
            return i >= this.f64855b && i <= this.f64856c;
        }

        /* renamed from: a */
        String m3896a() {
            return this.f64857d;
        }

        public String toString() {
            return "from: " + this.f64855b + ",to: " + this.f64856c + ",uri: " + this.f64857d;
        }
    }
}
