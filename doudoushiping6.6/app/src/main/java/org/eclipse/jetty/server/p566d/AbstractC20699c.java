package org.eclipse.jetty.server.p566d;

import com.alipay.sdk.util.C2794j;
import io.reactivex.annotations.AbstractC17760g;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.EventListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.servlet.SessionCookieConfig;
import javax.servlet.SessionTrackingMode;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionAttributeListener;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionContext;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import org.eclipse.jetty.http.C20537g;
import org.eclipse.jetty.server.AbstractC20666aa;
import org.eclipse.jetty.server.AbstractC20814z;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p578g.C20935a;
import org.eclipse.jetty.util.p578g.C20936b;

/* renamed from: org.eclipse.jetty.server.d.c */
/* loaded from: classes.dex */
public abstract class AbstractC20699c extends AbstractC20884a implements AbstractC20666aa {

    /* renamed from: l */
    public static final String f64338l = "org.eclipse.jetty.security.sessionKnownOnlytoAuthenticated";

    /* renamed from: m */
    public static final int f64339m = 628992000;

    /* renamed from: B */
    protected String f64342B;

    /* renamed from: C */
    protected String f64343C;

    /* renamed from: E */
    protected int f64345E;

    /* renamed from: F */
    protected boolean f64346F;

    /* renamed from: G */
    protected boolean f64347G;

    /* renamed from: H */
    protected String f64348H;

    /* renamed from: I */
    public Set<SessionTrackingMode> f64349I;

    /* renamed from: M */
    private boolean f64353M;

    /* renamed from: p */
    protected C20716i f64357p;

    /* renamed from: r */
    protected AbstractC20814z f64359r;

    /* renamed from: w */
    protected ClassLoader f64364w;

    /* renamed from: x */
    protected C20751d.C20757f f64365x;

    /* renamed from: j */
    static final AbstractC20904e f64337j = C20716i.f64448a;

    /* renamed from: n */
    static final HttpSessionContext f64340n = new HttpSessionContext() { // from class: org.eclipse.jetty.server.d.c.1
        @Override // javax.servlet.http.HttpSessionContext
        /* renamed from: a */
        public HttpSession mo4832a(String str) {
            return null;
        }

        @Override // javax.servlet.http.HttpSessionContext
        /* renamed from: a */
        public Enumeration mo4833a() {
            return Collections.enumeration(Collections.EMPTY_LIST);
        }
    };

    /* renamed from: k */
    public Set<SessionTrackingMode> f64355k = Collections.unmodifiableSet(new HashSet(Arrays.asList(SessionTrackingMode.COOKIE, SessionTrackingMode.URL)));

    /* renamed from: L */
    private boolean f64352L = true;

    /* renamed from: o */
    protected int f64356o = -1;

    /* renamed from: q */
    protected boolean f64358q = false;

    /* renamed from: s */
    protected boolean f64360s = false;

    /* renamed from: t */
    protected boolean f64361t = true;

    /* renamed from: u */
    protected final List<HttpSessionAttributeListener> f64362u = new CopyOnWriteArrayList();

    /* renamed from: v */
    protected final List<HttpSessionListener> f64363v = new CopyOnWriteArrayList();

    /* renamed from: y */
    protected String f64366y = AbstractC20666aa.f64208b;

    /* renamed from: z */
    protected String f64367z = AbstractC20666aa.f64210d;

    /* renamed from: A */
    protected String f64341A = C2794j.f5764b + this.f64367z + "=";

    /* renamed from: D */
    protected int f64344D = -1;

    /* renamed from: J */
    protected final C20935a f64350J = new C20935a();

    /* renamed from: K */
    protected final C20936b f64351K = new C20936b();

    /* renamed from: N */
    private SessionCookieConfig f64354N = new SessionCookieConfig() { // from class: org.eclipse.jetty.server.d.c.2
        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: d */
        public String mo4822d() {
            return AbstractC20699c.this.f64348H;
        }

        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: b */
        public String mo4827b() {
            return AbstractC20699c.this.f64342B;
        }

        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: g */
        public int mo4818g() {
            return AbstractC20699c.this.f64344D;
        }

        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: a */
        public String mo4831a() {
            return AbstractC20699c.this.f64366y;
        }

        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: c */
        public String mo4824c() {
            return AbstractC20699c.this.f64343C;
        }

        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: e */
        public boolean mo4820e() {
            return AbstractC20699c.this.f64358q;
        }

        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: f */
        public boolean mo4819f() {
            return AbstractC20699c.this.f64360s;
        }

        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: d */
        public void mo4821d(String str) {
            AbstractC20699c.this.f64348H = str;
        }

        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: b */
        public void mo4826b(String str) {
            AbstractC20699c.this.f64342B = str;
        }

        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: a */
        public void mo4828a(boolean z) {
            AbstractC20699c.this.f64358q = z;
        }

        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: a */
        public void mo4830a(int i) {
            AbstractC20699c.this.f64344D = i;
        }

        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: a */
        public void mo4829a(String str) {
            AbstractC20699c.this.f64366y = str;
        }

        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: c */
        public void mo4823c(String str) {
            AbstractC20699c.this.f64343C = str;
        }

        @Override // javax.servlet.SessionCookieConfig
        /* renamed from: b */
        public void mo4825b(boolean z) {
            AbstractC20699c.this.f64360s = z;
        }
    };

    /* renamed from: org.eclipse.jetty.server.d.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC20702a extends HttpSession {
        /* renamed from: l */
        AbstractC20696a mo4817l();
    }

    /* renamed from: G */
    protected abstract void mo4751G() throws Exception;

    /* renamed from: a */
    protected abstract void mo4744a(AbstractC20696a aVar);

    /* renamed from: b */
    protected abstract AbstractC20696a mo4739b(HttpServletRequest httpServletRequest);

    /* renamed from: d */
    public abstract AbstractC20696a mo4734d(String str);

    /* renamed from: e */
    protected abstract boolean mo4732e(String str);

    @Deprecated
    /* renamed from: v */
    public int m4838v() {
        return 0;
    }

    /* renamed from: a */
    public static HttpSession m4880a(HttpServletRequest httpServletRequest, HttpSession httpSession, boolean z) {
        HashMap hashMap = new HashMap();
        Enumeration<String> g = httpSession.mo4915g();
        while (g.hasMoreElements()) {
            String nextElement = g.nextElement();
            hashMap.put(nextElement, httpSession.mo4931a(nextElement));
            httpSession.mo4712c(nextElement);
        }
        httpSession.mo4913i();
        HttpSession a = httpServletRequest.mo3971a(true);
        if (z) {
            a.mo4717a(f64338l, Boolean.TRUE);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            a.mo4717a((String) entry.getKey(), entry.getValue());
        }
        return a;
    }

    public AbstractC20699c() {
        mo4882a(this.f64355k);
    }

    /* renamed from: n */
    public C20751d.C20757f m4846n() {
        return this.f64365x;
    }

    /* renamed from: o */
    public C20751d m4845o() {
        return this.f64365x.m4416s();
    }

    /* renamed from: p */
    public String m4844p() {
        return this.f64343C;
    }

    /* renamed from: q */
    public int m4843q() {
        return this.f64344D;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: a */
    public C20537g mo4877a(HttpSession httpSession, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        AbstractC20696a l = ((AbstractC20702a) httpSession).mo4817l();
        if (!l.mo4715b(currentTimeMillis) || !mo4852h()) {
            return null;
        }
        if (!l.m4903x() && (mo4848l().mo4818g() <= 0 || m4837w() <= 0 || (currentTimeMillis - l.m4908p()) / 1000 <= m4837w())) {
            return null;
        }
        C20751d.C20757f fVar = this.f64365x;
        C20537g a = mo4878a(httpSession, fVar == null ? "/" : fVar.mo4446a(), z);
        l.mo4702z();
        l.m4929a(false);
        return a;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: a */
    public void mo4883a(EventListener eventListener) {
        if (eventListener instanceof HttpSessionAttributeListener) {
            this.f64362u.add((HttpSessionAttributeListener) eventListener);
        }
        if (eventListener instanceof HttpSessionListener) {
            this.f64363v.add((HttpSessionListener) eventListener);
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: c */
    public void mo4863c() {
        this.f64362u.clear();
        this.f64363v.clear();
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: d */
    public void mo4858d(HttpSession httpSession) {
        ((AbstractC20702a) httpSession).mo4817l().mo4704t();
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        String k;
        this.f64365x = C20751d.m4513a();
        this.f64364w = Thread.currentThread().getContextClassLoader();
        if (this.f64359r == null) {
            C20810w X_ = m4894B().mo4259X_();
            synchronized (X_) {
                this.f64359r = X_.m3999k();
                if (this.f64359r == null) {
                    this.f64359r = new C20703d();
                    X_.m4021a(this.f64359r);
                }
            }
        }
        if (!this.f64359r.isStarted()) {
            this.f64359r.start();
        }
        C20751d.C20757f fVar = this.f64365x;
        if (fVar != null) {
            String k2 = fVar.mo4420k(AbstractC20666aa.f64207a);
            if (k2 != null) {
                this.f64366y = k2;
            }
            String k3 = this.f64365x.mo4420k(AbstractC20666aa.f64209c);
            if (k3 != null) {
                mo4869b(k3);
            }
            if (this.f64344D == -1 && (k = this.f64365x.mo4420k(AbstractC20666aa.f64215i)) != null) {
                this.f64344D = Integer.parseInt(k.trim());
            }
            if (this.f64342B == null) {
                this.f64342B = this.f64365x.mo4420k(AbstractC20666aa.f64212f);
            }
            if (this.f64343C == null) {
                this.f64343C = this.f64365x.mo4420k(AbstractC20666aa.f64214h);
            }
            String k4 = this.f64365x.mo4420k(AbstractC20666aa.f64211e);
            if (k4 != null) {
                this.f64347G = Boolean.parseBoolean(k4);
            }
        }
        super.doStart();
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        super.doStop();
        mo4751G();
        this.f64364w = null;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: a */
    public boolean mo4885a() {
        return this.f64358q;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: a */
    public HttpSession mo4884a(String str) {
        AbstractC20696a d = mo4734d(mo4859d().mo3936c(str));
        if (d != null && !d.m4907q().equals(str)) {
            d.m4929a(true);
        }
        return d;
    }

    /* renamed from: r */
    public AbstractC20814z m4842r() {
        return mo4859d();
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: d */
    public AbstractC20814z mo4859d() {
        return this.f64359r;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: b */
    public int mo4871b() {
        return this.f64356o;
    }

    @Deprecated
    /* renamed from: s */
    public int m4841s() {
        return m4840t();
    }

    /* renamed from: t */
    public int m4840t() {
        return (int) this.f64350J.m3198d();
    }

    /* renamed from: u */
    public int m4839u() {
        return (int) this.f64350J.m3196f();
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    @Deprecated
    /* renamed from: e */
    public AbstractC20814z mo4856e() {
        return mo4859d();
    }

    /* renamed from: w */
    public int m4837w() {
        return this.f64345E;
    }

    /* renamed from: x */
    public boolean m4836x() {
        return this.f64360s;
    }

    /* renamed from: y */
    public boolean m4835y() {
        return this.f64361t;
    }

    /* renamed from: b */
    public void m4864b(boolean z) {
        this.f64361t = z;
    }

    /* renamed from: z */
    public String m4834z() {
        return this.f64366y;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: a */
    public C20537g mo4878a(HttpSession httpSession, String str, boolean z) {
        C20537g gVar;
        if (!mo4852h()) {
            return null;
        }
        String str2 = this.f64343C;
        if (str2 != null) {
            str = str2;
        }
        if (str == null || str.length() == 0) {
            str = "/";
        }
        String str3 = str;
        String b = mo4867b(httpSession);
        if (this.f64348H == null) {
            gVar = new C20537g(this.f64366y, b, this.f64342B, str3, this.f64354N.mo4818g(), this.f64354N.mo4820e(), this.f64354N.mo4819f() || (m4835y() && z));
        } else {
            gVar = new C20537g(this.f64366y, b, this.f64342B, str3, this.f64354N.mo4818g(), this.f64354N.mo4820e(), this.f64354N.mo4819f() || (m4835y() && z), this.f64348H, 1);
        }
        return gVar;
    }

    /* renamed from: A */
    public String m4895A() {
        return this.f64342B;
    }

    /* renamed from: B */
    public C20716i m4894B() {
        return this.f64357p;
    }

    /* renamed from: C */
    public Map m4893C() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: D */
    public int mo4752D() {
        return (int) this.f64350J.m3197e();
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: f */
    public String mo4854f() {
        return this.f64367z;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: g */
    public String mo4853g() {
        return this.f64341A;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: h */
    public boolean mo4852h() {
        return this.f64352L;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: a */
    public boolean mo4879a(HttpSession httpSession) {
        return ((AbstractC20702a) httpSession).mo4817l().m4902y();
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: c */
    public String mo4861c(HttpSession httpSession) {
        return ((AbstractC20702a) httpSession).mo4817l().m4906r();
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: b */
    public String mo4867b(HttpSession httpSession) {
        return ((AbstractC20702a) httpSession).mo4817l().m4907q();
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: a */
    public HttpSession mo4881a(HttpServletRequest httpServletRequest) {
        AbstractC20696a b = mo4739b(httpServletRequest);
        b.mo4790a(this.f64356o);
        m4875a(b, true);
        return b;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: b */
    public void mo4868b(EventListener eventListener) {
        if (eventListener instanceof HttpSessionAttributeListener) {
            this.f64362u.remove(eventListener);
        }
        if (eventListener instanceof HttpSessionListener) {
            this.f64363v.remove(eventListener);
        }
    }

    @Deprecated
    /* renamed from: E */
    public void m4892E() {
        m4891F();
    }

    /* renamed from: F */
    public void m4891F() {
        this.f64350J.m3203a(mo4752D());
        this.f64351K.m3195a();
    }

    /* renamed from: c */
    public void m4860c(boolean z) {
        this.f64358q = z;
    }

    /* renamed from: b */
    public void m4865b(AbstractC20814z zVar) {
        mo4873a(zVar);
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: a */
    public void mo4873a(AbstractC20814z zVar) {
        this.f64359r = zVar;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: a */
    public void mo4806a(int i) {
        this.f64356o = i;
    }

    /* renamed from: b */
    public void m4870b(int i) {
        this.f64345E = i;
    }

    /* renamed from: c */
    public void m4862c(String str) {
        this.f64366y = str;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: a */
    public void mo4874a(C20716i iVar) {
        this.f64357p = iVar;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: b */
    public void mo4869b(String str) {
        String str2 = null;
        this.f64367z = (str == null || AbstractC17760g.f56392a.equals(str)) ? null : str;
        if (str != null && !AbstractC17760g.f56392a.equals(str)) {
            str2 = C2794j.f5764b + this.f64367z + "=";
        }
        this.f64341A = str2;
    }

    /* renamed from: d */
    public void m4857d(boolean z) {
        this.f64352L = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m4875a(AbstractC20696a aVar, boolean z) {
        synchronized (this.f64359r) {
            this.f64359r.mo3939a(aVar);
            mo4744a(aVar);
        }
        if (z) {
            this.f64350J.m3202b();
            if (this.f64363v != null) {
                HttpSessionEvent httpSessionEvent = new HttpSessionEvent(aVar);
                for (HttpSessionListener httpSessionListener : this.f64363v) {
                    httpSessionListener.mo5179a(httpSessionEvent);
                }
            }
        }
    }

    /* renamed from: H */
    public boolean m4890H() {
        return this.f64346F;
    }

    /* renamed from: e */
    public void m4855e(boolean z) {
        this.f64346F = z;
    }

    /* renamed from: b */
    public void m4866b(HttpSession httpSession, boolean z) {
        mo4738b(((AbstractC20702a) httpSession).mo4817l(), z);
    }

    /* renamed from: b */
    public void mo4738b(AbstractC20696a aVar, boolean z) {
        if (mo4732e(aVar.m4906r())) {
            this.f64350J.m3200c();
            C20936b bVar = this.f64351K;
            double currentTimeMillis = System.currentTimeMillis() - aVar.mo4933a();
            Double.isNaN(currentTimeMillis);
            bVar.m3194a(Math.round(currentTimeMillis / 1000.0d));
            this.f64359r.mo3937b(aVar);
            if (z) {
                this.f64359r.mo3938b(aVar.m4906r());
            }
            if (z && this.f64363v != null) {
                HttpSessionEvent httpSessionEvent = new HttpSessionEvent(aVar);
                for (HttpSessionListener httpSessionListener : this.f64363v) {
                    httpSessionListener.mo5178b(httpSessionEvent);
                }
            }
        }
    }

    /* renamed from: I */
    public long m4889I() {
        return this.f64351K.m3193b();
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: j */
    public Set<SessionTrackingMode> mo4850j() {
        return this.f64355k;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: k */
    public Set<SessionTrackingMode> mo4849k() {
        return Collections.unmodifiableSet(this.f64349I);
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: a */
    public void mo4882a(Set<SessionTrackingMode> set) {
        this.f64349I = new HashSet(set);
        this.f64352L = this.f64349I.contains(SessionTrackingMode.COOKIE);
        this.f64353M = this.f64349I.contains(SessionTrackingMode.URL);
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: i */
    public boolean mo4851i() {
        return this.f64353M;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: l */
    public SessionCookieConfig mo4848l() {
        return this.f64354N;
    }

    /* renamed from: J */
    public long m4888J() {
        return this.f64351K.m3192c();
    }

    /* renamed from: K */
    public double m4887K() {
        return this.f64351K.m3190e();
    }

    /* renamed from: L */
    public double m4886L() {
        return this.f64351K.m3188g();
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: m */
    public boolean mo4847m() {
        return this.f64347G;
    }

    @Override // org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: a */
    public void mo4872a(boolean z) {
        this.f64347G = z;
    }

    /* renamed from: a */
    public void m4876a(AbstractC20696a aVar, String str, Object obj, Object obj2) {
        if (!this.f64362u.isEmpty()) {
            HttpSessionBindingEvent httpSessionBindingEvent = new HttpSessionBindingEvent(aVar, str, obj == null ? obj2 : obj);
            for (HttpSessionAttributeListener httpSessionAttributeListener : this.f64362u) {
                if (obj == null) {
                    httpSessionAttributeListener.m14904a(httpSessionBindingEvent);
                } else if (obj2 == null) {
                    httpSessionAttributeListener.m14903b(httpSessionBindingEvent);
                } else {
                    httpSessionAttributeListener.m14902c(httpSessionBindingEvent);
                }
            }
        }
    }
}
