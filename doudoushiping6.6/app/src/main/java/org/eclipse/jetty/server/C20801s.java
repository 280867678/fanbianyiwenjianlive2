package org.eclipse.jetty.server;

import com.alipay.sdk.p086g.C2773a;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.Principal;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.EventListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.servlet.AsyncContext;
import javax.servlet.AsyncListener;
import javax.servlet.DispatcherType;
import javax.servlet.MultipartConfigElement;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletInputStream;
import javax.servlet.ServletRequest;
import javax.servlet.ServletRequestAttributeEvent;
import javax.servlet.ServletRequestAttributeListener;
import javax.servlet.ServletRequestEvent;
import javax.servlet.ServletRequestListener;
import javax.servlet.ServletResponse;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
import org.eclipse.jetty.continuation.AbstractC20516a;
import org.eclipse.jetty.continuation.AbstractC20519c;
import org.eclipse.jetty.http.C20537g;
import org.eclipse.jetty.http.C20538h;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.http.C20554m;
import org.eclipse.jetty.http.C20558p;
import org.eclipse.jetty.http.C20559q;
import org.eclipse.jetty.http.C20560r;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.p561io.p562a.C20565c;
import org.eclipse.jetty.p561io.p562a.C20566d;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.AbstractC20727f;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.util.AbstractC20898c;
import org.eclipse.jetty.util.C20908d;
import org.eclipse.jetty.util.C20950k;
import org.eclipse.jetty.util.C20959n;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiException;
import org.eclipse.jetty.util.MultiMap;
import org.eclipse.jetty.util.UrlEncoded;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.jsoup.helper.C21214b;
import p477jc.cameralibrary.JCameraView;

/* renamed from: org.eclipse.jetty.server.s */
/* loaded from: classes.dex */
public class C20801s implements HttpServletRequest {

    /* renamed from: e */
    public static final String f64716e = "org.eclipse.multipartConfig";

    /* renamed from: f */
    public static final String f64717f = "org.eclipse.multiPartInputStream";

    /* renamed from: g */
    public static final String f64718g = "org.eclipse.multiPartContext";

    /* renamed from: k */
    private static final String f64720k = "org.eclipse.asyncfwd";

    /* renamed from: m */
    private static final int f64722m = 0;

    /* renamed from: n */
    private static final int f64723n = 1;

    /* renamed from: o */
    private static final int f64724o = 2;

    /* renamed from: B */
    private AbstractC20604n f64726B;

    /* renamed from: E */
    private String f64729E;

    /* renamed from: F */
    private MultiMap<String> f64730F;

    /* renamed from: G */
    private boolean f64731G;

    /* renamed from: H */
    private String f64732H;

    /* renamed from: I */
    private int f64733I;

    /* renamed from: K */
    private String f64735K;

    /* renamed from: L */
    private String f64736L;

    /* renamed from: M */
    private BufferedReader f64737M;

    /* renamed from: N */
    private String f64738N;

    /* renamed from: O */
    private String f64739O;

    /* renamed from: P */
    private String f64740P;

    /* renamed from: Q */
    private Object f64741Q;

    /* renamed from: R */
    private String f64742R;

    /* renamed from: T */
    private String f64744T;

    /* renamed from: U */
    private Map<Object, HttpSession> f64745U;

    /* renamed from: W */
    private AbstractC20671ac.AbstractC20673a f64747W;

    /* renamed from: X */
    private String f64748X;

    /* renamed from: Y */
    private String f64749Y;

    /* renamed from: Z */
    private HttpSession f64750Z;

    /* renamed from: aa */
    private AbstractC20666aa f64751aa;

    /* renamed from: ab */
    private long f64752ab;

    /* renamed from: ac */
    private long f64753ac;

    /* renamed from: ad */
    private AbstractC20592e f64754ad;

    /* renamed from: ae */
    private C20558p f64755ae;

    /* renamed from: af */
    private C20959n f64756af;

    /* renamed from: i */
    protected AbstractC20675b f64758i;

    /* renamed from: q */
    private volatile AbstractC20898c f64760q;

    /* renamed from: r */
    private AbstractC20727f f64761r;

    /* renamed from: s */
    private MultiMap<String> f64762s;

    /* renamed from: t */
    private String f64763t;

    /* renamed from: u */
    private C20751d.C20757f f64764u;

    /* renamed from: v */
    private boolean f64765v;

    /* renamed from: w */
    private String f64766w;

    /* renamed from: x */
    private C20785i f64767x;

    /* renamed from: z */
    private DispatcherType f64769z;

    /* renamed from: j */
    private static final AbstractC20904e f64719j = C20902d.m3444a(C20801s.class);

    /* renamed from: l */
    private static final Collection f64721l = Collections.singleton(Locale.getDefault());

    /* renamed from: h */
    protected final C20681c f64757h = new C20681c();

    /* renamed from: p */
    private boolean f64759p = true;

    /* renamed from: y */
    private boolean f64768y = false;

    /* renamed from: A */
    private boolean f64725A = false;

    /* renamed from: C */
    private boolean f64727C = false;

    /* renamed from: D */
    private int f64728D = 0;

    /* renamed from: J */
    private String f64734J = C20559q.f63754c;

    /* renamed from: S */
    private boolean f64743S = false;

    /* renamed from: V */
    private String f64746V = "http";

    /* renamed from: org.eclipse.jetty.server.s$a */
    /* loaded from: classes.dex */
    public static class C20803a implements ServletRequestListener {
        @Override // javax.servlet.ServletRequestListener
        /* renamed from: b */
        public void mo4096b(ServletRequestEvent servletRequestEvent) {
        }

        @Override // javax.servlet.ServletRequestListener
        /* renamed from: a */
        public void mo4097a(ServletRequestEvent servletRequestEvent) {
            C20959n nVar = (C20959n) servletRequestEvent.getServletRequest().mo3907a(C20801s.f64717f);
            if (nVar != null && ((C20751d.C20757f) servletRequestEvent.getServletRequest().mo3907a(C20801s.f64718g)) == servletRequestEvent.getServletContext()) {
                try {
                    nVar.m3055b();
                } catch (MultiException e) {
                    servletRequestEvent.getServletContext().mo4441a("Errors deleting multipart tmp files", (Throwable) e);
                }
            }
        }
    }

    /* renamed from: a */
    public static C20801s m4178a(HttpServletRequest httpServletRequest) {
        if (httpServletRequest instanceof C20801s) {
            return (C20801s) httpServletRequest;
        }
        return AbstractC20675b.m5059a().m5038n();
    }

    public C20801s() {
    }

    public C20801s(AbstractC20675b bVar) {
        m4173a(bVar);
    }

    /* renamed from: a */
    public void m4181a(EventListener eventListener) {
        if (eventListener instanceof ServletRequestAttributeListener) {
            this.f64741Q = LazyList.add(this.f64741Q, eventListener);
        }
        if (eventListener instanceof AbstractC20519c) {
            throw new IllegalArgumentException(eventListener.getClass().toString());
        } else if (eventListener instanceof AsyncListener) {
            throw new IllegalArgumentException(eventListener.getClass().toString());
        }
    }

    /* renamed from: W */
    public void m4191W() {
        int c;
        int i;
        int i2;
        if (this.f64762s == null) {
            this.f64762s = new MultiMap<>(16);
        }
        if (!this.f64731G) {
            this.f64731G = true;
            try {
                if (this.f64755ae != null && this.f64755ae.mo5608k()) {
                    if (this.f64735K == null) {
                        this.f64755ae.mo5625a(this.f64762s);
                    } else {
                        try {
                            this.f64755ae.mo5624a(this.f64762s, this.f64735K);
                        } catch (UnsupportedEncodingException e) {
                            if (f64719j.mo3403b()) {
                                f64719j.mo3407a(e);
                            } else {
                                f64719j.mo3414a(e.toString(), new Object[0]);
                            }
                        }
                    }
                }
                String b = mo4146b();
                String d = mo4138d();
                if (d != null && d.length() > 0) {
                    d = C20538h.m5727a(d, (Map<String, String>) null);
                    if ("application/x-www-form-urlencoded".equalsIgnoreCase(d) && this.f64728D == 0 && (("POST".equals(mo3989E()) || "PUT".equals(mo3989E())) && (c = mo4141c()) != 0)) {
                        try {
                            if (this.f64764u != null) {
                                i2 = this.f64764u.m4416s().m4518E();
                                i = this.f64764u.m4416s().m4517F();
                            } else {
                                i2 = -1;
                                i = -1;
                            }
                            if (i2 < 0) {
                                Object a = this.f64758i.m5042j().mo4616a().mo3385a("org.eclipse.jetty.server.Request.maxFormContentSize");
                                if (a == null) {
                                    i2 = JCameraView.MEDIA_QUALITY_DESPAIR;
                                } else if (a instanceof Number) {
                                    i2 = ((Number) a).intValue();
                                } else if (a instanceof String) {
                                    i2 = Integer.valueOf((String) a).intValue();
                                }
                            }
                            if (i < 0) {
                                Object a2 = this.f64758i.m5042j().mo4616a().mo3385a("org.eclipse.jetty.server.Request.maxFormKeys");
                                if (a2 == null) {
                                    i = 1000;
                                } else if (a2 instanceof Number) {
                                    i = ((Number) a2).intValue();
                                } else if (a2 instanceof String) {
                                    i = Integer.valueOf((String) a2).intValue();
                                }
                            }
                            if (c > i2 && i2 > 0) {
                                throw new IllegalStateException("Form too large " + c + ">" + i2);
                            }
                            ServletInputStream e2 = mo4135e();
                            MultiMap<String> multiMap = this.f64762s;
                            if (c >= 0) {
                                i2 = -1;
                            }
                            UrlEncoded.decodeTo(e2, multiMap, b, i2, i);
                        } catch (IOException e3) {
                            if (f64719j.mo3403b()) {
                                f64719j.mo3407a(e3);
                            } else {
                                f64719j.mo3414a(e3.toString(), new Object[0]);
                            }
                        }
                    }
                }
                if (this.f64730F == null) {
                    this.f64730F = this.f64762s;
                } else if (this.f64730F != this.f64762s) {
                    for (Map.Entry<String, Object> entry : this.f64762s.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        for (int i3 = 0; i3 < LazyList.size(value); i3++) {
                            this.f64730F.add(key, LazyList.get(value, i3));
                        }
                    }
                }
                if (d != null && d.length() > 0 && d.startsWith(C21214b.f65834d) && mo3907a(f64716e) != null) {
                    try {
                        mo3974V();
                    } catch (IOException e4) {
                        if (f64719j.mo3403b()) {
                            f64719j.mo3407a(e4);
                        } else {
                            f64719j.mo3414a(e4.toString(), new Object[0]);
                        }
                    } catch (ServletException e5) {
                        if (f64719j.mo3403b()) {
                            f64719j.mo3407a(e5);
                        } else {
                            f64719j.mo3414a(e5.toString(), new Object[0]);
                        }
                    }
                }
                if (this.f64730F == null) {
                    this.f64730F = this.f64762s;
                }
            } finally {
                if (this.f64730F == null) {
                    this.f64730F = this.f64762s;
                }
            }
        }
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: z */
    public AsyncContext mo4099z() {
        if (!this.f64757h.mo4982l() || this.f64757h.m5014F()) {
            return this.f64757h;
        }
        throw new IllegalStateException(this.f64757h.m4974t());
    }

    /* renamed from: X */
    public C20681c m4190X() {
        return this.f64757h;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: a */
    public Object mo3907a(String str) {
        if ("org.eclipse.jetty.io.EndPoint.maxIdleTime".equalsIgnoreCase(str)) {
            return new Long(m4167aa().m5474q().mo5378w());
        }
        Object a = this.f64760q == null ? null : this.f64760q.mo3385a(str);
        return (a != null || !AbstractC20516a.f63177r_.equals(str)) ? a : this.f64757h;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: a */
    public Enumeration mo4187a() {
        if (this.f64760q == null) {
            return Collections.enumeration(Collections.EMPTY_LIST);
        }
        return C20908d.m3383a(this.f64760q);
    }

    /* renamed from: Y */
    public AbstractC20898c m4189Y() {
        if (this.f64760q == null) {
            this.f64760q = new C20908d();
        }
        return this.f64760q;
    }

    /* renamed from: Z */
    public AbstractC20727f m4188Z() {
        return this.f64761r;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: B */
    public String mo3992B() {
        AbstractC20727f fVar = this.f64761r;
        if (fVar instanceof AbstractC20727f.AbstractC20734b) {
            m4172a(((AbstractC20727f.AbstractC20734b) fVar).mo4641a(this));
        }
        AbstractC20727f fVar2 = this.f64761r;
        if (fVar2 instanceof AbstractC20727f.AbstractC20738f) {
            return ((AbstractC20727f.AbstractC20738f) fVar2).getAuthMethod();
        }
        return null;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: b */
    public String mo4146b() {
        return this.f64763t;
    }

    /* renamed from: aa */
    public AbstractC20675b m4167aa() {
        return this.f64758i;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: c */
    public int mo4141c() {
        return (int) this.f64758i.m5041k().m5695f(C20552k.f63583bz);
    }

    /* renamed from: ab */
    public long m4166ab() {
        AbstractC20675b bVar = this.f64758i;
        if (bVar == null || bVar.m5048b() == null) {
            return -1L;
        }
        return ((C20554m) this.f64758i.m5048b()).m5641b();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: d */
    public String mo4138d() {
        return this.f64758i.m5041k().m5713b(C20552k.f63547bP);
    }

    /* renamed from: ac */
    public C20751d.C20757f m4165ac() {
        return this.f64764u;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: H */
    public String mo3987H() {
        return this.f64766w;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: C */
    public Cookie[] mo3991C() {
        if (this.f64768y) {
            C20785i iVar = this.f64767x;
            if (iVar == null) {
                return null;
            }
            return iVar.m4270a();
        }
        this.f64768y = true;
        Enumeration<String> d = this.f64758i.m5041k().m5701d(C20552k.f63611cx);
        if (d != null) {
            if (this.f64767x == null) {
                this.f64767x = new C20785i();
            }
            while (d.hasMoreElements()) {
                this.f64767x.m4269a(d.nextElement());
            }
        }
        C20785i iVar2 = this.f64767x;
        if (iVar2 == null) {
            return null;
        }
        return iVar2.m4270a();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: h */
    public long mo3970h(String str) {
        return this.f64758i.m5041k().m5691h(str);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: A */
    public DispatcherType mo4195A() {
        return this.f64769z;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: i */
    public String mo3969i(String str) {
        return this.f64758i.m5041k().m5709c(str);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: D */
    public Enumeration mo3990D() {
        return this.f64758i.m5041k().m5718b();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: j */
    public Enumeration mo3968j(String str) {
        Enumeration<String> e = this.f64758i.m5041k().m5699e(str);
        return e == null ? Collections.enumeration(Collections.EMPTY_LIST) : e;
    }

    /* renamed from: ad */
    public int m4164ad() {
        return this.f64728D;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: e */
    public ServletInputStream mo4135e() throws IOException {
        int i = this.f64728D;
        if (i == 0 || i == 1) {
            this.f64728D = 1;
            return this.f64758i.m5036s();
        }
        throw new IllegalStateException("READER");
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: k */
    public int mo3967k(String str) {
        return (int) this.f64758i.m5041k().m5693g(str);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: t */
    public String mo4111t() {
        AbstractC20604n nVar = this.f64726B;
        if (nVar == null) {
            return null;
        }
        return nVar.mo5388m();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: o */
    public Locale mo4121o() {
        String str;
        Enumeration<String> a = this.f64758i.m5041k().m5730a(C20552k.f63635y, C20538h.f63365d);
        if (a == null || !a.hasMoreElements()) {
            return Locale.getDefault();
        }
        List a2 = C20538h.m5725a(a);
        if (a2.size() == 0) {
            return Locale.getDefault();
        }
        if (a2.size() <= 0) {
            return Locale.getDefault();
        }
        String a3 = C20538h.m5727a((String) a2.get(0), (Map<String, String>) null);
        int indexOf = a3.indexOf(45);
        if (indexOf > -1) {
            str = a3.substring(indexOf + 1).trim();
            a3 = a3.substring(0, indexOf).trim();
        } else {
            str = "";
        }
        return new Locale(a3, str);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: p */
    public Enumeration mo4119p() {
        String str;
        Enumeration<String> a = this.f64758i.m5041k().m5730a(C20552k.f63635y, C20538h.f63365d);
        if (a == null || !a.hasMoreElements()) {
            return Collections.enumeration(f64721l);
        }
        List a2 = C20538h.m5725a(a);
        if (a2.size() == 0) {
            return Collections.enumeration(f64721l);
        }
        int size = a2.size();
        Object obj = null;
        for (int i = 0; i < size; i++) {
            String a3 = C20538h.m5727a((String) a2.get(i), (Map<String, String>) null);
            int indexOf = a3.indexOf(45);
            if (indexOf > -1) {
                str = a3.substring(indexOf + 1).trim();
                a3 = a3.substring(0, indexOf).trim();
            } else {
                str = "";
            }
            obj = LazyList.add(LazyList.ensureSize(obj, size), new Locale(a3, str));
        }
        if (LazyList.size(obj) == 0) {
            return Collections.enumeration(f64721l);
        }
        return Collections.enumeration(LazyList.getList(obj));
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: s */
    public String mo4113s() {
        AbstractC20604n nVar = this.f64726B;
        if (nVar == null) {
            return null;
        }
        if (this.f64725A) {
            return nVar.mo5387n();
        }
        String m = nVar.mo5388m();
        if (m == null || m.indexOf(58) < 0) {
            return m;
        }
        return "[" + m + "]";
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: u */
    public int mo4109u() {
        AbstractC20604n nVar = this.f64726B;
        if (nVar == null) {
            return 0;
        }
        return nVar.mo5386o();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: E */
    public String mo3989E() {
        return this.f64729E;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: c */
    public String mo4140c(String str) {
        if (!this.f64731G) {
            m4191W();
        }
        return (String) this.f64730F.getValue(str, 0);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: g */
    public Map mo4131g() {
        if (!this.f64731G) {
            m4191W();
        }
        return Collections.unmodifiableMap(this.f64730F.toStringArrayMap());
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: f */
    public Enumeration mo4133f() {
        if (!this.f64731G) {
            m4191W();
        }
        return Collections.enumeration(this.f64730F.keySet());
    }

    /* renamed from: ae */
    public MultiMap<String> m4163ae() {
        return this.f64730F;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: d */
    public String[] mo4137d(String str) {
        if (!this.f64731G) {
            m4191W();
        }
        List values = this.f64730F.getValues(str);
        if (values == null) {
            return null;
        }
        return (String[]) values.toArray(new String[values.size()]);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: F */
    public String mo3909F() {
        return this.f64732H;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: G */
    public String mo3988G() {
        C20751d.C20757f fVar;
        String str = this.f64732H;
        if (str == null || (fVar = this.f64764u) == null) {
            return null;
        }
        return fVar.mo4422j(str);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: h */
    public String mo4129h() {
        return this.f64734J;
    }

    /* renamed from: af */
    public String m4162af() {
        return this.f64735K;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: I */
    public String mo3986I() {
        C20558p pVar;
        if (this.f64736L == null && (pVar = this.f64755ae) != null) {
            String str = this.f64735K;
            if (str == null) {
                this.f64736L = pVar.mo5609j();
            } else {
                this.f64736L = pVar.m5617c(str);
            }
        }
        return this.f64736L;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: l */
    public BufferedReader mo4125l() throws IOException {
        int i = this.f64728D;
        if (i != 0 && i != 2) {
            throw new IllegalStateException("STREAMED");
        } else if (this.f64728D == 2) {
            return this.f64737M;
        } else {
            String b = mo4146b();
            if (b == null) {
                b = C20975u.f65395d;
            }
            if (this.f64737M == null || !b.equalsIgnoreCase(this.f64738N)) {
                final ServletInputStream e = mo4135e();
                this.f64738N = b;
                this.f64737M = new BufferedReader(new InputStreamReader(e, b)) { // from class: org.eclipse.jetty.server.s.1
                    @Override // java.io.BufferedReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
                    public void close() throws IOException {
                        e.close();
                    }
                };
            }
            this.f64728D = 2;
            return this.f64737M;
        }
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: g */
    public String mo4130g(String str) {
        C20751d.C20757f fVar = this.f64764u;
        if (fVar == null) {
            return null;
        }
        return fVar.mo4422j(str);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: m */
    public String mo4124m() {
        String str = this.f64739O;
        if (str != null) {
            return str;
        }
        AbstractC20604n nVar = this.f64726B;
        if (nVar == null) {
            return null;
        }
        return nVar.mo5385p();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: n */
    public String mo4123n() {
        if (!this.f64725A) {
            return mo4124m();
        }
        String str = this.f64740P;
        if (str != null) {
            return str;
        }
        AbstractC20604n nVar = this.f64726B;
        if (nVar == null) {
            return null;
        }
        return nVar.mo5384q();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: r */
    public int mo4115r() {
        AbstractC20604n nVar = this.f64726B;
        if (nVar == null) {
            return 0;
        }
        return nVar.mo5383r();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: J */
    public String mo3985J() {
        Principal K = mo3984K();
        if (K == null) {
            return null;
        }
        return K.getName();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: f */
    public RequestDispatcher mo4132f(String str) {
        if (str == null || this.f64764u == null) {
            return null;
        }
        String str2 = "/";
        if (!str.startsWith(str2)) {
            String a = C20977w.m2928a(this.f64749Y, this.f64732H);
            int lastIndexOf = a.lastIndexOf(str2);
            if (lastIndexOf > 1) {
                str2 = a.substring(0, lastIndexOf + 1);
            }
            str = C20977w.m2928a(str2, str);
        }
        return this.f64764u.mo4429f(str);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: L */
    public String mo3983L() {
        return this.f64742R;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: M */
    public String mo3982M() {
        C20558p pVar;
        if (this.f64744T == null && (pVar = this.f64755ae) != null) {
            this.f64744T = pVar.mo5612g();
        }
        return this.f64744T;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: N */
    public StringBuffer mo3981N() {
        StringBuffer stringBuffer = new StringBuffer(48);
        synchronized (stringBuffer) {
            String i = mo4128i();
            int k = mo4126k();
            stringBuffer.append(i);
            stringBuffer.append("://");
            stringBuffer.append(mo4127j());
            if (this.f64733I > 0 && ((i.equalsIgnoreCase("http") && k != 80) || (i.equalsIgnoreCase("https") && k != 443))) {
                stringBuffer.append(':');
                stringBuffer.append(this.f64733I);
            }
            stringBuffer.append(mo3982M());
        }
        return stringBuffer;
    }

    /* renamed from: ag */
    public C20808v m4161ag() {
        return this.f64758i.f64240k;
    }

    /* renamed from: ah */
    public StringBuilder m4160ah() {
        StringBuilder sb = new StringBuilder(48);
        String i = mo4128i();
        int k = mo4126k();
        sb.append(i);
        sb.append("://");
        sb.append(mo4127j());
        if (k > 0 && ((i.equalsIgnoreCase("http") && k != 80) || (i.equalsIgnoreCase("https") && k != 443))) {
            sb.append(':');
            sb.append(k);
        }
        return sb;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: i */
    public String mo4128i() {
        return this.f64746V;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
        if (r5.f64748X == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008f, code lost:
        if (r5.f64733I >= 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:
        r5.f64748X = org.eclipse.jetty.p561io.C20597h.m5409d(r0);
        r5.f64733I = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009c, code lost:
        return r5.f64748X;
     */
    @Override // javax.servlet.ServletRequest
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String mo4127j() {
        /*
            r5 = this;
            java.lang.String r0 = r5.f64748X
            if (r0 == 0) goto L5
            return r0
        L5:
            org.eclipse.jetty.http.p r0 = r5.f64755ae
            if (r0 == 0) goto Ld0
            java.lang.String r0 = r0.mo5618c()
            r5.f64748X = r0
            org.eclipse.jetty.http.p r0 = r5.f64755ae
            int r0 = r0.mo5615d()
            r5.f64733I = r0
            java.lang.String r0 = r5.f64748X
            if (r0 == 0) goto L1c
            return r0
        L1c:
            org.eclipse.jetty.server.b r0 = r5.f64758i
            org.eclipse.jetty.http.h r0 = r0.m5041k()
            org.eclipse.jetty.io.e r1 = org.eclipse.jetty.http.C20552k.f63578bu
            org.eclipse.jetty.io.e r0 = r0.m5706c(r1)
            if (r0 == 0) goto L9d
            int r1 = r0.mo5437s()
        L2e:
            int r2 = r1 + (-1)
            int r3 = r0.mo5444j()
            if (r1 <= r3) goto L89
            byte r1 = r0.mo5353i(r2)
            r1 = r1 & 255(0xff, float:3.57E-43)
            char r1 = (char) r1
            r3 = 58
            if (r1 == r3) goto L47
            r3 = 93
            if (r1 == r3) goto L89
            r1 = r2
            goto L2e
        L47:
            int r1 = r0.mo5444j()
            int r3 = r0.mo5444j()
            int r3 = r2 - r3
            org.eclipse.jetty.io.e r1 = r0.mo5362a(r1, r3)
            java.lang.String r1 = org.eclipse.jetty.p561io.C20597h.m5409d(r1)
            r5.f64748X = r1
            int r1 = r2 + 1
            r3 = 1
            int r4 = r0.mo5437s()     // Catch: java.lang.NumberFormatException -> L6f
            int r4 = r4 - r2
            int r4 = r4 - r3
            org.eclipse.jetty.io.e r0 = r0.mo5362a(r1, r4)     // Catch: java.lang.NumberFormatException -> L6f
            int r0 = org.eclipse.jetty.p561io.C20597h.m5417a(r0)     // Catch: java.lang.NumberFormatException -> L6f
            r5.f64733I = r0     // Catch: java.lang.NumberFormatException -> L6f
            goto L7f
        L6f:
            org.eclipse.jetty.server.b r0 = r5.f64758i     // Catch: java.io.IOException -> L82
            if (r0 == 0) goto L7f
            org.eclipse.jetty.server.b r0 = r5.f64758i     // Catch: java.io.IOException -> L82
            org.eclipse.jetty.http.c r0 = r0.f64238h     // Catch: java.io.IOException -> L82
            r1 = 400(0x190, float:5.6E-43)
            java.lang.String r2 = "Bad Host header"
            r4 = 0
            r0.mo5766a(r1, r2, r4, r3)     // Catch: java.io.IOException -> L82
        L7f:
            java.lang.String r0 = r5.f64748X
            return r0
        L82:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L89:
            java.lang.String r1 = r5.f64748X
            if (r1 == 0) goto L91
            int r1 = r5.f64733I
            if (r1 >= 0) goto L9a
        L91:
            java.lang.String r0 = org.eclipse.jetty.p561io.C20597h.m5409d(r0)
            r5.f64748X = r0
            r0 = 0
            r5.f64733I = r0
        L9a:
            java.lang.String r0 = r5.f64748X
            return r0
        L9d:
            org.eclipse.jetty.server.b r0 = r5.f64758i
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r5.mo4113s()
            r5.f64748X = r0
            int r0 = r5.mo4109u()
            r5.f64733I = r0
            java.lang.String r0 = r5.f64748X
            if (r0 == 0) goto Lbc
            java.lang.String r1 = "0.0.0.0"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lbc
            java.lang.String r0 = r5.f64748X
            return r0
        Lbc:
            java.net.InetAddress r0 = java.net.InetAddress.getLocalHost()     // Catch: java.net.UnknownHostException -> Lc7
            java.lang.String r0 = r0.getHostAddress()     // Catch: java.net.UnknownHostException -> Lc7
            r5.f64748X = r0     // Catch: java.net.UnknownHostException -> Lc7
            goto Lcd
        Lc7:
            r0 = move-exception
            org.eclipse.jetty.util.c.e r1 = org.eclipse.jetty.server.C20801s.f64719j
            r1.mo3390d(r0)
        Lcd:
            java.lang.String r0 = r5.f64748X
            return r0
        Ld0:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No uri"
            r0.<init>(r1)
            goto Ld9
        Ld8:
            throw r0
        Ld9:
            goto Ld8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.C20801s.mo4127j():java.lang.String");
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: k */
    public int mo4126k() {
        C20558p pVar;
        if (this.f64733I <= 0) {
            if (this.f64748X == null) {
                mo4127j();
            }
            if (this.f64733I <= 0) {
                if (this.f64748X == null || (pVar = this.f64755ae) == null) {
                    AbstractC20604n nVar = this.f64726B;
                    this.f64733I = nVar == null ? 0 : nVar.mo5386o();
                } else {
                    this.f64733I = pVar.mo5615d();
                }
            }
        }
        int i = this.f64733I;
        return i <= 0 ? mo4128i().equalsIgnoreCase("https") ? 443 : 80 : i;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: v */
    public ServletContext mo4107v() {
        return this.f64764u;
    }

    /* renamed from: ai */
    public String m4159ai() {
        AbstractC20671ac.AbstractC20673a aVar = this.f64747W;
        if (aVar != null) {
            return aVar.m5070b();
        }
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: O */
    public String mo3908O() {
        if (this.f64749Y == null) {
            this.f64749Y = "";
        }
        return this.f64749Y;
    }

    /* renamed from: aj */
    public ServletResponse m4158aj() {
        return this.f64758i.m5037r();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: P */
    public HttpSession mo3980P() {
        return mo3971a(true);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: a */
    public HttpSession mo3971a(boolean z) {
        HttpSession httpSession = this.f64750Z;
        if (httpSession != null) {
            AbstractC20666aa aaVar = this.f64751aa;
            if (aaVar == null || aaVar.mo4879a(httpSession)) {
                return this.f64750Z;
            }
            this.f64750Z = null;
        }
        if (!z) {
            return null;
        }
        AbstractC20666aa aaVar2 = this.f64751aa;
        if (aaVar2 != null) {
            this.f64750Z = aaVar2.mo4881a(this);
            C20537g a = this.f64751aa.mo4878a(this.f64750Z, mo3987H(), mo4117q());
            if (a != null) {
                this.f64758i.m5037r().m4050a(a);
            }
            return this.f64750Z;
        }
        throw new IllegalStateException("No SessionManager");
    }

    /* renamed from: ak */
    public AbstractC20666aa m4157ak() {
        return this.f64751aa;
    }

    /* renamed from: al */
    public long m4156al() {
        return this.f64752ab;
    }

    /* renamed from: am */
    public AbstractC20592e m4155am() {
        if (this.f64754ad == null && this.f64752ab > 0) {
            this.f64754ad = C20538h.f63364c.m5419a(this.f64752ab);
        }
        return this.f64754ad;
    }

    /* renamed from: an */
    public C20558p m4154an() {
        return this.f64755ae;
    }

    /* renamed from: ao */
    public AbstractC20671ac m4153ao() {
        AbstractC20727f fVar = this.f64761r;
        if (fVar instanceof AbstractC20727f.AbstractC20734b) {
            m4172a(((AbstractC20727f.AbstractC20734b) fVar).mo4641a(this));
        }
        AbstractC20727f fVar2 = this.f64761r;
        if (fVar2 instanceof AbstractC20727f.AbstractC20738f) {
            return ((AbstractC20727f.AbstractC20738f) fVar2).getUserIdentity();
        }
        return null;
    }

    /* renamed from: ap */
    public AbstractC20671ac m4152ap() {
        AbstractC20727f fVar = this.f64761r;
        if (fVar instanceof AbstractC20727f.AbstractC20738f) {
            return ((AbstractC20727f.AbstractC20738f) fVar).getUserIdentity();
        }
        return null;
    }

    /* renamed from: aq */
    public AbstractC20671ac.AbstractC20673a m4151aq() {
        return this.f64747W;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: K */
    public Principal mo3984K() {
        AbstractC20727f fVar = this.f64761r;
        if (fVar instanceof AbstractC20727f.AbstractC20734b) {
            m4172a(((AbstractC20727f.AbstractC20734b) fVar).mo4641a(this));
        }
        AbstractC20727f fVar2 = this.f64761r;
        if (fVar2 instanceof AbstractC20727f.AbstractC20738f) {
            return ((AbstractC20727f.AbstractC20738f) fVar2).getUserIdentity().mo5071b();
        }
        return null;
    }

    /* renamed from: ar */
    public long m4150ar() {
        return this.f64753ac;
    }

    /* renamed from: as */
    public boolean m4149as() {
        return this.f64727C;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: x */
    public boolean mo4103x() {
        return this.f64757h.m5014F();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: y */
    public boolean mo4101y() {
        return this.f64759p;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: R */
    public boolean mo3978R() {
        return this.f64742R != null && this.f64743S;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: T */
    public boolean mo3976T() {
        return this.f64742R != null && !this.f64743S;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: S */
    public boolean mo3977S() {
        return this.f64742R != null && !this.f64743S;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: Q */
    public boolean mo3979Q() {
        HttpSession a;
        return (this.f64742R == null || (a = mo3971a(false)) == null || !this.f64751aa.mo4859d().mo3936c(this.f64742R).equals(this.f64751aa.mo4861c(a))) ? false : true;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: q */
    public boolean mo4117q() {
        return this.f64758i.m5050a(this);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: l */
    public boolean mo3966l(String str) {
        AbstractC20727f fVar = this.f64761r;
        if (fVar instanceof AbstractC20727f.AbstractC20734b) {
            m4172a(((AbstractC20727f.AbstractC20734b) fVar).mo4641a(this));
        }
        AbstractC20727f fVar2 = this.f64761r;
        if (fVar2 instanceof AbstractC20727f.AbstractC20738f) {
            return ((AbstractC20727f.AbstractC20738f) fVar2).isUserInRole(this.f64747W, str);
        }
        return false;
    }

    /* renamed from: a */
    public HttpSession m4184a(Object obj) {
        Map<Object, HttpSession> map = this.f64745U;
        if (map == null) {
            return null;
        }
        return map.get(obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: at */
    public void m4148at() {
        if (this.f64728D == 2) {
            try {
                int read = this.f64737M.read();
                while (read != -1) {
                    read = this.f64737M.read();
                }
            } catch (Exception e) {
                f64719j.mo3390d(e);
                this.f64737M = null;
            }
        }
        m4172a(AbstractC20727f.f64476d);
        this.f64757h.m4970x();
        this.f64759p = true;
        this.f64727C = false;
        if (this.f64764u == null) {
            if (this.f64760q != null) {
                this.f64760q.mo3378d();
            }
            this.f64763t = null;
            this.f64766w = null;
            C20785i iVar = this.f64767x;
            if (iVar != null) {
                iVar.m4267b();
            }
            this.f64768y = false;
            this.f64764u = null;
            this.f64748X = null;
            this.f64729E = null;
            this.f64732H = null;
            this.f64733I = 0;
            this.f64734J = C20559q.f63754c;
            this.f64735K = null;
            this.f64736L = null;
            this.f64742R = null;
            this.f64743S = false;
            this.f64750Z = null;
            this.f64751aa = null;
            this.f64744T = null;
            this.f64747W = null;
            this.f64746V = "http";
            this.f64749Y = null;
            this.f64752ab = 0L;
            this.f64754ad = null;
            this.f64755ae = null;
            MultiMap<String> multiMap = this.f64762s;
            if (multiMap != null) {
                multiMap.clear();
            }
            this.f64730F = null;
            this.f64731G = false;
            this.f64728D = 0;
            Map<Object, HttpSession> map = this.f64745U;
            if (map != null) {
                map.clear();
            }
            this.f64745U = null;
            this.f64756af = null;
            return;
        }
        throw new IllegalStateException("Request in context!");
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: e */
    public void mo4134e(String str) {
        Object a = this.f64760q == null ? null : this.f64760q.mo3385a(str);
        if (this.f64760q != null) {
            this.f64760q.mo3381b(str);
        }
        if (!(a == null || this.f64741Q == null)) {
            ServletRequestAttributeEvent servletRequestAttributeEvent = new ServletRequestAttributeEvent(this.f64764u, this, str, a);
            int size = LazyList.size(this.f64741Q);
            for (int i = 0; i < size; i++) {
                ServletRequestAttributeListener servletRequestAttributeListener = (ServletRequestAttributeListener) LazyList.get(this.f64741Q, i);
                if (servletRequestAttributeListener instanceof ServletRequestAttributeListener) {
                    servletRequestAttributeListener.m14959b(servletRequestAttributeEvent);
                }
            }
        }
    }

    /* renamed from: b */
    public void m4143b(EventListener eventListener) {
        this.f64741Q = LazyList.remove(this.f64741Q, eventListener);
    }

    /* renamed from: a */
    public void m4183a(Object obj, HttpSession httpSession) {
        if (this.f64745U == null) {
            this.f64745U = new HashMap();
        }
        this.f64745U.put(obj, httpSession);
    }

    /* renamed from: b */
    public void m4142b(boolean z) {
        this.f64759p = z;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: a */
    public void mo4182a(String str, Object obj) {
        String str2 = null;
        Object a = this.f64760q == null ? null : this.f64760q.mo3385a(str);
        if (str.startsWith("org.eclipse.jetty.")) {
            if ("org.eclipse.jetty.server.Request.queryEncoding".equals(str)) {
                if (obj != null) {
                    str2 = obj.toString();
                }
                m4110t(str2);
            } else if ("org.eclipse.jetty.server.sendContent".equals(str)) {
                try {
                    ((AbstractC20675b.C20677a) m4158aj().mo4045c()).m5029a(obj);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else if ("org.eclipse.jetty.server.ResponseBuffer".equals(str)) {
                try {
                    ByteBuffer byteBuffer = (ByteBuffer) obj;
                    synchronized (byteBuffer) {
                        ((AbstractC20675b.C20677a) m4158aj().mo4045c()).m5028a((AbstractC20592e) (byteBuffer.isDirect() ? new C20565c(byteBuffer, true) : new C20566d(byteBuffer, true)));
                    }
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            } else if ("org.eclipse.jetty.io.EndPoint.maxIdleTime".equalsIgnoreCase(str)) {
                try {
                    m4167aa().m5474q().mo5393a(Integer.valueOf(obj.toString()).intValue());
                } catch (IOException e3) {
                    throw new RuntimeException(e3);
                }
            }
        }
        if (this.f64760q == null) {
            this.f64760q = new C20908d();
        }
        this.f64760q.mo3384a(str, obj);
        if (this.f64741Q != null) {
            ServletRequestAttributeEvent servletRequestAttributeEvent = new ServletRequestAttributeEvent(this.f64764u, this, str, a == null ? obj : a);
            int size = LazyList.size(this.f64741Q);
            for (int i = 0; i < size; i++) {
                ServletRequestAttributeListener servletRequestAttributeListener = (ServletRequestAttributeListener) LazyList.get(this.f64741Q, i);
                if (servletRequestAttributeListener instanceof ServletRequestAttributeListener) {
                    ServletRequestAttributeListener servletRequestAttributeListener2 = servletRequestAttributeListener;
                    if (a == null) {
                        servletRequestAttributeListener2.m14960a(servletRequestAttributeEvent);
                    } else if (obj == null) {
                        servletRequestAttributeListener2.m14959b(servletRequestAttributeEvent);
                    } else {
                        servletRequestAttributeListener2.m14958c(servletRequestAttributeEvent);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m4169a(AbstractC20898c cVar) {
        this.f64760q = cVar;
    }

    /* renamed from: a */
    public void m4172a(AbstractC20727f fVar) {
        this.f64761r = fVar;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: b */
    public void mo4144b(String str) throws UnsupportedEncodingException {
        if (this.f64728D == 0) {
            this.f64763t = str;
            if (!C20975u.m2957d(str)) {
                "".getBytes(str);
            }
        }
    }

    /* renamed from: n */
    public void m4122n(String str) {
        this.f64763t = str;
    }

    /* renamed from: a */
    protected final void m4173a(AbstractC20675b bVar) {
        this.f64758i = bVar;
        this.f64757h.m4996a(bVar);
        this.f64726B = bVar.m5474q();
        this.f64725A = bVar.m5039m();
    }

    /* renamed from: o */
    public void m4120o(String str) {
        this.f64758i.m5041k().m5720a(C20552k.f63547bP, str);
    }

    /* renamed from: a */
    public void m4171a(C20751d.C20757f fVar) {
        this.f64765v = this.f64764u != fVar;
        this.f64764u = fVar;
    }

    /* renamed from: au */
    public boolean m4147au() {
        boolean z = this.f64765v;
        this.f64765v = false;
        return z;
    }

    /* renamed from: p */
    public void m4118p(String str) {
        this.f64766w = str;
    }

    /* renamed from: a */
    public void m4168a(Cookie[] cookieArr) {
        if (this.f64767x == null) {
            this.f64767x = new C20785i();
        }
        this.f64767x.m4268a(cookieArr);
    }

    /* renamed from: a */
    public void m4180a(DispatcherType dispatcherType) {
        this.f64769z = dispatcherType;
    }

    /* renamed from: c */
    public void m4139c(boolean z) {
        this.f64727C = z;
    }

    /* renamed from: q */
    public void m4116q(String str) {
        this.f64729E = str;
    }

    /* renamed from: a */
    public void m4170a(MultiMap<String> multiMap) {
        if (multiMap == null) {
            multiMap = this.f64762s;
        }
        this.f64730F = multiMap;
        if (this.f64731G && this.f64730F == null) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: r */
    public void m4114r(String str) {
        this.f64732H = str;
    }

    /* renamed from: s */
    public void m4112s(String str) {
        this.f64734J = str;
    }

    /* renamed from: t */
    public void m4110t(String str) {
        this.f64735K = str;
        this.f64736L = null;
    }

    /* renamed from: u */
    public void m4108u(String str) {
        this.f64736L = str;
        this.f64735K = null;
    }

    /* renamed from: v */
    public void m4106v(String str) {
        this.f64739O = str;
    }

    /* renamed from: w */
    public void m4104w(String str) {
        this.f64740P = str;
    }

    /* renamed from: x */
    public void m4102x(String str) {
        this.f64742R = str;
    }

    /* renamed from: d */
    public void m4136d(boolean z) {
        this.f64743S = z;
    }

    /* renamed from: y */
    public void m4100y(String str) {
        this.f64744T = str;
    }

    /* renamed from: z */
    public void m4098z(String str) {
        this.f64746V = str;
    }

    /* renamed from: A */
    public void m4194A(String str) {
        this.f64748X = str;
    }

    /* renamed from: a */
    public void m4186a(int i) {
        this.f64733I = i;
    }

    /* renamed from: B */
    public void m4193B(String str) {
        this.f64749Y = str;
    }

    /* renamed from: a */
    public void m4177a(HttpSession httpSession) {
        this.f64750Z = httpSession;
    }

    /* renamed from: a */
    public void m4175a(AbstractC20666aa aaVar) {
        this.f64751aa = aaVar;
    }

    /* renamed from: a */
    public void m4185a(long j) {
        this.f64752ab = j;
    }

    /* renamed from: a */
    public void m4176a(C20558p pVar) {
        this.f64755ae = pVar;
    }

    /* renamed from: a */
    public void m4174a(AbstractC20671ac.AbstractC20673a aVar) {
        this.f64747W = aVar;
    }

    /* renamed from: b */
    public void m4145b(long j) {
        this.f64753ac = j;
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: w */
    public AsyncContext mo4105w() throws IllegalStateException {
        if (this.f64759p) {
            this.f64757h.m5010J();
            return this.f64757h;
        }
        throw new IllegalStateException("!asyncSupported");
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: a */
    public AsyncContext mo4179a(ServletRequest servletRequest, ServletResponse servletResponse) throws IllegalStateException {
        if (this.f64759p) {
            this.f64757h.m4999a(this.f64764u, servletRequest, servletResponse);
            return this.f64757h;
        }
        throw new IllegalStateException("!asyncSupported");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f64727C ? "[" : "(");
        sb.append(mo3989E());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(this.f64755ae);
        sb.append(this.f64727C ? "]@" : ")@");
        sb.append(hashCode());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(super.toString());
        return sb.toString();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: a */
    public boolean mo3972a(HttpServletResponse httpServletResponse) throws IOException, ServletException {
        AbstractC20727f fVar = this.f64761r;
        if (fVar instanceof AbstractC20727f.AbstractC20734b) {
            m4172a(((AbstractC20727f.AbstractC20734b) fVar).mo4640a(this, httpServletResponse));
            return !(this.f64761r instanceof AbstractC20727f.AbstractC20736d);
        }
        httpServletResponse.mo3954c(401);
        return false;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: m */
    public Part mo3965m(String str) throws IOException, ServletException {
        mo3974V();
        return this.f64756af.m3058a(str);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: V */
    public Collection<Part> mo3974V() throws IOException, ServletException {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        if (mo4138d() == null || !mo4138d().startsWith(C21214b.f65834d)) {
            throw new ServletException("Content-Type != multipart/form-data");
        }
        if (this.f64756af == null) {
            this.f64756af = (C20959n) mo3907a(f64717f);
        }
        if (this.f64756af == null) {
            MultipartConfigElement multipartConfigElement = (MultipartConfigElement) mo3907a(f64716e);
            if (multipartConfigElement != null) {
                ServletInputStream e = mo4135e();
                String d = mo4138d();
                C20751d.C20757f fVar = this.f64764u;
                this.f64756af = new C20959n(e, d, multipartConfigElement, fVar != null ? (File) fVar.mo4419l(ServletContext.f59342a) : null);
                mo4182a(f64717f, this.f64756af);
                mo4182a(f64718g, this.f64764u);
                Iterator<Part> it2 = this.f64756af.m3053c().iterator();
                while (it2.hasNext()) {
                    C20959n.C20962b bVar = (C20959n.C20962b) it2.next();
                    if (bVar.m3031m() == null) {
                        String a = bVar.mo3045b() != null ? C20560r.m5601a(new C20599j(bVar.mo3045b())) : null;
                        InputStream a2 = bVar.mo3050a();
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                C20950k.m3083b(a2, byteArrayOutputStream);
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                if (a == null) {
                                    a = "UTF-8";
                                }
                                String str = new String(byteArray, a);
                                mo4140c("");
                                m4163ae().add(bVar.mo3043c(), str);
                                C20950k.m3091a(byteArrayOutputStream);
                                C20950k.m3084b(a2);
                            } catch (Throwable th2) {
                                th = th2;
                                C20950k.m3091a(byteArrayOutputStream);
                                C20950k.m3084b(a2);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            byteArrayOutputStream = null;
                        }
                    }
                }
            } else {
                throw new IllegalStateException("No multipart config for servlet");
            }
        }
        return this.f64756af.m3053c();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: a */
    public void mo3973a(String str, String str2) throws ServletException {
        AbstractC20727f fVar = this.f64761r;
        if (fVar instanceof AbstractC20727f.AbstractC20734b) {
            this.f64761r = ((AbstractC20727f.AbstractC20734b) fVar).mo4642a(str, str2, this);
            if (this.f64761r == null) {
                throw new ServletException();
            }
            return;
        }
        throw new ServletException("Authenticated as " + this.f64761r);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: U */
    public void mo3975U() throws ServletException {
        AbstractC20727f fVar = this.f64761r;
        if (fVar instanceof AbstractC20727f.AbstractC20738f) {
            ((AbstractC20727f.AbstractC20738f) fVar).logout();
        }
        this.f64761r = AbstractC20727f.f64475c;
    }

    /* renamed from: C */
    public void m4192C(String str) {
        boolean z;
        MultiMap<String> multiMap = new MultiMap<>();
        UrlEncoded.decodeTo(str, multiMap, "UTF-8");
        if (!this.f64731G) {
            m4191W();
        }
        MultiMap<String> multiMap2 = this.f64730F;
        if (multiMap2 == null || multiMap2.size() <= 0) {
            z = false;
        } else {
            z = false;
            for (Map.Entry<String, Object> entry : this.f64730F.entrySet()) {
                String key = entry.getKey();
                if (multiMap.containsKey(key)) {
                    z = true;
                }
                Object value = entry.getValue();
                for (int i = 0; i < LazyList.size(value); i++) {
                    multiMap.add(key, LazyList.get(value, i));
                }
            }
        }
        String str2 = this.f64736L;
        if (str2 != null && str2.length() > 0) {
            if (z) {
                StringBuilder sb = new StringBuilder();
                MultiMap multiMap3 = new MultiMap();
                UrlEncoded.decodeTo(this.f64736L, multiMap3, m4162af());
                MultiMap multiMap4 = new MultiMap();
                UrlEncoded.decodeTo(str, multiMap4, "UTF-8");
                for (Map.Entry entry2 : multiMap3.entrySet()) {
                    String str3 = (String) entry2.getKey();
                    if (!multiMap4.containsKey(str3)) {
                        Object value2 = entry2.getValue();
                        for (int i2 = 0; i2 < LazyList.size(value2); i2++) {
                            sb.append(C2773a.f5664b);
                            sb.append(str3);
                            sb.append("=");
                            sb.append(LazyList.get(value2, i2));
                        }
                    }
                }
                str = str + ((Object) sb);
            } else {
                str = str + C2773a.f5664b + this.f64736L;
            }
        }
        m4170a(multiMap);
        m4108u(str);
    }
}
