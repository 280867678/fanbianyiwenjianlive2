package org.eclipse.jetty.server;

import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Map;
import javax.servlet.DispatcherType;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.util.AbstractC20898c;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiMap;
import org.eclipse.jetty.util.UrlEncoded;

/* renamed from: org.eclipse.jetty.server.j */
/* loaded from: classes.dex */
public class C20786j implements RequestDispatcher {

    /* renamed from: q */
    public static final String f64643q = "javax.servlet.include.";

    /* renamed from: r */
    public static final String f64644r = "javax.servlet.forward.";

    /* renamed from: s */
    public static final String f64645s = "org.apache.catalina.jsp_file";

    /* renamed from: t */
    private final C20751d f64646t;

    /* renamed from: u */
    private final String f64647u;

    /* renamed from: v */
    private final String f64648v;

    /* renamed from: w */
    private final String f64649w;

    /* renamed from: x */
    private final String f64650x;

    public C20786j(C20751d dVar, String str, String str2, String str3) {
        this.f64646t = dVar;
        this.f64647u = str;
        this.f64648v = str2;
        this.f64649w = str3;
        this.f64650x = null;
    }

    public C20786j(C20751d dVar, String str) throws IllegalStateException {
        this.f64646t = dVar;
        this.f64650x = str;
        this.f64647u = null;
        this.f64648v = null;
        this.f64649w = null;
    }

    @Override // javax.servlet.RequestDispatcher
    /* renamed from: a */
    public void mo4265a(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        m4264a(servletRequest, servletResponse, DispatcherType.FORWARD);
    }

    /* renamed from: c */
    public void m4260c(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        m4264a(servletRequest, servletResponse, DispatcherType.ERROR);
    }

    @Override // javax.servlet.RequestDispatcher
    /* renamed from: b */
    public void mo4261b(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        C20801s n = servletRequest instanceof C20801s ? (C20801s) servletRequest : AbstractC20675b.m5059a().m5038n();
        if (!(servletRequest instanceof HttpServletRequest)) {
            servletRequest = new C20812x(servletRequest);
        }
        if (!(servletResponse instanceof HttpServletResponse)) {
            servletResponse = new C20813y(servletResponse);
        }
        DispatcherType A = n.mo4195A();
        AbstractC20898c Y = n.m4189Y();
        MultiMap<String> ae = n.m4163ae();
        try {
            n.m4180a(DispatcherType.INCLUDE);
            n.m4167aa().m5067C();
            if (this.f64650x != null) {
                this.f64646t.mo3899a(this.f64650x, n, (HttpServletRequest) servletRequest, (HttpServletResponse) servletResponse);
            } else {
                String str = this.f64649w;
                if (str != null) {
                    if (ae == null) {
                        n.m4191W();
                        ae = n.m4163ae();
                    }
                    MultiMap<String> multiMap = new MultiMap<>();
                    UrlEncoded.decodeTo(str, multiMap, n.mo4146b());
                    if (ae != null && ae.size() > 0) {
                        for (Map.Entry<String, Object> entry : ae.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            for (int i = 0; i < LazyList.size(value); i++) {
                                multiMap.add(key, LazyList.get(value, i));
                            }
                        }
                    }
                    n.m4170a(multiMap);
                }
                C20788b bVar = new C20788b(Y);
                bVar.f64659b = this.f64647u;
                bVar.f64660c = this.f64646t.m4461k();
                bVar.f64661d = null;
                bVar.f64662e = this.f64648v;
                bVar.f64663f = str;
                n.m4169a((AbstractC20898c) bVar);
                this.f64646t.mo3899a(this.f64648v, n, (HttpServletRequest) servletRequest, (HttpServletResponse) servletResponse);
            }
        } finally {
            n.m4169a(Y);
            n.m4167aa().m5066D();
            n.m4170a(ae);
            n.m4180a(A);
        }
    }

    /* renamed from: a */
    protected void m4264a(ServletRequest servletRequest, ServletResponse servletResponse, DispatcherType dispatcherType) throws ServletException, IOException {
        C20801s n = servletRequest instanceof C20801s ? (C20801s) servletRequest : AbstractC20675b.m5059a().m5038n();
        C20808v ag = n.m4161ag();
        servletResponse.mo4041g();
        ag.m4032r();
        if (!(servletRequest instanceof HttpServletRequest)) {
            servletRequest = new C20812x(servletRequest);
        }
        if (!(servletResponse instanceof HttpServletResponse)) {
            servletResponse = new C20813y(servletResponse);
        }
        boolean as = n.m4149as();
        String M = n.mo3982M();
        String H = n.mo3987H();
        String O = n.mo3908O();
        String F = n.mo3909F();
        String I = n.mo3986I();
        AbstractC20898c Y = n.m4189Y();
        DispatcherType A = n.mo4195A();
        MultiMap<String> ae = n.m4163ae();
        try {
            n.m4139c(false);
            n.m4180a(dispatcherType);
            if (this.f64650x != null) {
                this.f64646t.mo3899a(this.f64650x, n, (HttpServletRequest) servletRequest, (HttpServletResponse) servletResponse);
            } else {
                String str = this.f64649w;
                if (str != null) {
                    if (ae == null) {
                        n.m4191W();
                        ae = n.m4163ae();
                    }
                    n.m4192C(str);
                }
                C20787a aVar = new C20787a(Y);
                if (Y.mo3385a(RequestDispatcher.f59326a) != null) {
                    aVar.f64655e = (String) Y.mo3385a(RequestDispatcher.f59328c);
                    aVar.f64656f = (String) Y.mo3385a(RequestDispatcher.f59330e);
                    aVar.f64652b = (String) Y.mo3385a(RequestDispatcher.f59326a);
                    aVar.f64653c = (String) Y.mo3385a(RequestDispatcher.f59327b);
                    aVar.f64654d = (String) Y.mo3385a(RequestDispatcher.f59329d);
                } else {
                    aVar.f64655e = F;
                    aVar.f64656f = I;
                    aVar.f64652b = M;
                    aVar.f64653c = H;
                    aVar.f64654d = O;
                }
                n.m4100y(this.f64647u);
                n.m4118p(this.f64646t.m4461k());
                n.m4193B(null);
                n.m4114r(this.f64647u);
                n.m4169a((AbstractC20898c) aVar);
                this.f64646t.mo3899a(this.f64648v, n, (HttpServletRequest) servletRequest, (HttpServletResponse) servletResponse);
                if (!n.m4190X().m5014F()) {
                    m4263a(servletResponse, n);
                }
            }
        } finally {
            n.m4139c(as);
            n.m4100y(M);
            n.m4118p(H);
            n.m4193B(O);
            n.m4114r(F);
            n.m4169a(Y);
            n.m4170a(ae);
            n.m4108u(I);
            n.m4180a(A);
        }
    }

    /* renamed from: a */
    private void m4263a(ServletResponse servletResponse, C20801s sVar) throws IOException {
        if (sVar.m4161ag().m4034p()) {
            try {
                servletResponse.mo4044d().close();
            } catch (IllegalStateException unused) {
                servletResponse.mo4045c().close();
            }
        } else {
            try {
                servletResponse.mo4045c().close();
            } catch (IllegalStateException unused2) {
                servletResponse.mo4044d().close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.server.j$a */
    /* loaded from: classes.dex */
    public class C20787a implements AbstractC20898c {

        /* renamed from: a */
        final AbstractC20898c f64651a;

        /* renamed from: b */
        String f64652b;

        /* renamed from: c */
        String f64653c;

        /* renamed from: d */
        String f64654d;

        /* renamed from: e */
        String f64655e;

        /* renamed from: f */
        String f64656f;

        C20787a(AbstractC20898c cVar) {
            this.f64651a = cVar;
        }

        @Override // org.eclipse.jetty.util.AbstractC20898c
        /* renamed from: a */
        public Object mo3385a(String str) {
            if (C20786j.this.f64650x == null) {
                if (str.equals(RequestDispatcher.f59328c)) {
                    return this.f64655e;
                }
                if (str.equals(RequestDispatcher.f59326a)) {
                    return this.f64652b;
                }
                if (str.equals(RequestDispatcher.f59329d)) {
                    return this.f64654d;
                }
                if (str.equals(RequestDispatcher.f59327b)) {
                    return this.f64653c;
                }
                if (str.equals(RequestDispatcher.f59330e)) {
                    return this.f64656f;
                }
            }
            if (str.startsWith(C20786j.f64643q)) {
                return null;
            }
            return this.f64651a.mo3385a(str);
        }

        @Override // org.eclipse.jetty.util.AbstractC20898c
        /* renamed from: c */
        public Enumeration mo3379c() {
            HashSet hashSet = new HashSet();
            Enumeration<String> c = this.f64651a.mo3379c();
            while (c.hasMoreElements()) {
                String nextElement = c.nextElement();
                if (!nextElement.startsWith(C20786j.f64643q) && !nextElement.startsWith(C20786j.f64644r)) {
                    hashSet.add(nextElement);
                }
            }
            if (C20786j.this.f64650x == null) {
                if (this.f64655e != null) {
                    hashSet.add(RequestDispatcher.f59328c);
                } else {
                    hashSet.remove(RequestDispatcher.f59328c);
                }
                hashSet.add(RequestDispatcher.f59326a);
                hashSet.add(RequestDispatcher.f59329d);
                hashSet.add(RequestDispatcher.f59327b);
                if (this.f64656f != null) {
                    hashSet.add(RequestDispatcher.f59330e);
                } else {
                    hashSet.remove(RequestDispatcher.f59330e);
                }
            }
            return Collections.enumeration(hashSet);
        }

        @Override // org.eclipse.jetty.util.AbstractC20898c
        /* renamed from: a */
        public void mo3384a(String str, Object obj) {
            if (C20786j.this.f64650x != null || !str.startsWith("javax.servlet.")) {
                if (obj == null) {
                    this.f64651a.mo3381b(str);
                } else {
                    this.f64651a.mo3384a(str, obj);
                }
            } else if (str.equals(RequestDispatcher.f59328c)) {
                this.f64655e = (String) obj;
            } else if (str.equals(RequestDispatcher.f59326a)) {
                this.f64652b = (String) obj;
            } else if (str.equals(RequestDispatcher.f59329d)) {
                this.f64654d = (String) obj;
            } else if (str.equals(RequestDispatcher.f59327b)) {
                this.f64653c = (String) obj;
            } else if (str.equals(RequestDispatcher.f59330e)) {
                this.f64656f = (String) obj;
            } else if (obj == null) {
                this.f64651a.mo3381b(str);
            } else {
                this.f64651a.mo3384a(str, obj);
            }
        }

        public String toString() {
            return "FORWARD+" + this.f64651a.toString();
        }

        @Override // org.eclipse.jetty.util.AbstractC20898c
        /* renamed from: d */
        public void mo3378d() {
            throw new IllegalStateException();
        }

        @Override // org.eclipse.jetty.util.AbstractC20898c
        /* renamed from: b */
        public void mo3381b(String str) {
            mo3384a(str, null);
        }
    }

    /* renamed from: org.eclipse.jetty.server.j$b */
    /* loaded from: classes.dex */
    private class C20788b implements AbstractC20898c {

        /* renamed from: a */
        final AbstractC20898c f64658a;

        /* renamed from: b */
        String f64659b;

        /* renamed from: c */
        String f64660c;

        /* renamed from: d */
        String f64661d;

        /* renamed from: e */
        String f64662e;

        /* renamed from: f */
        String f64663f;

        C20788b(AbstractC20898c cVar) {
            this.f64658a = cVar;
        }

        @Override // org.eclipse.jetty.util.AbstractC20898c
        /* renamed from: a */
        public Object mo3385a(String str) {
            if (C20786j.this.f64650x == null) {
                if (str.equals(RequestDispatcher.f59333h)) {
                    return this.f64662e;
                }
                if (str.equals(RequestDispatcher.f59334i)) {
                    return this.f64661d;
                }
                if (str.equals(RequestDispatcher.f59332g)) {
                    return this.f64660c;
                }
                if (str.equals(RequestDispatcher.f59335j)) {
                    return this.f64663f;
                }
                if (str.equals(RequestDispatcher.f59331f)) {
                    return this.f64659b;
                }
            } else if (str.startsWith(C20786j.f64643q)) {
                return null;
            }
            return this.f64658a.mo3385a(str);
        }

        @Override // org.eclipse.jetty.util.AbstractC20898c
        /* renamed from: c */
        public Enumeration mo3379c() {
            HashSet hashSet = new HashSet();
            Enumeration<String> c = this.f64658a.mo3379c();
            while (c.hasMoreElements()) {
                String nextElement = c.nextElement();
                if (!nextElement.startsWith(C20786j.f64643q)) {
                    hashSet.add(nextElement);
                }
            }
            if (C20786j.this.f64650x == null) {
                if (this.f64662e != null) {
                    hashSet.add(RequestDispatcher.f59333h);
                } else {
                    hashSet.remove(RequestDispatcher.f59333h);
                }
                hashSet.add(RequestDispatcher.f59331f);
                hashSet.add(RequestDispatcher.f59334i);
                hashSet.add(RequestDispatcher.f59332g);
                if (this.f64663f != null) {
                    hashSet.add(RequestDispatcher.f59335j);
                } else {
                    hashSet.remove(RequestDispatcher.f59335j);
                }
            }
            return Collections.enumeration(hashSet);
        }

        @Override // org.eclipse.jetty.util.AbstractC20898c
        /* renamed from: a */
        public void mo3384a(String str, Object obj) {
            if (C20786j.this.f64650x != null || !str.startsWith("javax.servlet.")) {
                if (obj == null) {
                    this.f64658a.mo3381b(str);
                } else {
                    this.f64658a.mo3384a(str, obj);
                }
            } else if (str.equals(RequestDispatcher.f59333h)) {
                this.f64662e = (String) obj;
            } else if (str.equals(RequestDispatcher.f59331f)) {
                this.f64659b = (String) obj;
            } else if (str.equals(RequestDispatcher.f59334i)) {
                this.f64661d = (String) obj;
            } else if (str.equals(RequestDispatcher.f59332g)) {
                this.f64660c = (String) obj;
            } else if (str.equals(RequestDispatcher.f59335j)) {
                this.f64663f = (String) obj;
            } else if (obj == null) {
                this.f64658a.mo3381b(str);
            } else {
                this.f64658a.mo3384a(str, obj);
            }
        }

        public String toString() {
            return "INCLUDE+" + this.f64658a.toString();
        }

        @Override // org.eclipse.jetty.util.AbstractC20898c
        /* renamed from: d */
        public void mo3378d() {
            throw new IllegalStateException();
        }

        @Override // org.eclipse.jetty.util.AbstractC20898c
        /* renamed from: b */
        public void mo3381b(String str) {
            mo3384a(str, null);
        }
    }
}
