package org.eclipse.jetty.servlet;

import com.google.android.exoplayer2.C6240h;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EventListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import javax.servlet.MultipartConfigElement;
import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletSecurityElement;
import javax.servlet.SingleThreadModel;
import javax.servlet.UnavailableException;
import org.eclipse.jetty.security.AbstractC20642k;
import org.eclipse.jetty.security.AbstractC20651q;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.server.C20786j;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.servlet.C20831d;
import org.eclipse.jetty.servlet.Holder;
import org.eclipse.jetty.util.C20958m;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.servlet.f */
/* loaded from: classes.dex */
public class C20840f extends Holder<Servlet> implements Comparable, AbstractC20671ac.AbstractC20673a {

    /* renamed from: k */
    private int f64941k;

    /* renamed from: l */
    private boolean f64942l;

    /* renamed from: m */
    private Map<String, String> f64943m;

    /* renamed from: n */
    private String f64944n;

    /* renamed from: o */
    private String f64945o;

    /* renamed from: p */
    private AbstractC20651q f64946p;

    /* renamed from: q */
    private AbstractC20642k f64947q;

    /* renamed from: r */
    private ServletRegistration.Dynamic f64948r;

    /* renamed from: s */
    private transient Servlet f64949s;

    /* renamed from: t */
    private transient C20841a f64950t;

    /* renamed from: u */
    private transient long f64951u;

    /* renamed from: v */
    private transient boolean f64952v;

    /* renamed from: w */
    private transient UnavailableException f64953w;

    /* renamed from: j */
    private static final AbstractC20904e f64940j = C20902d.m3444a(C20840f.class);

    /* renamed from: i */
    public static final Map<String, String> f64939i = Collections.emptyMap();

    public C20840f() {
        this(Holder.Source.EMBEDDED);
    }

    public C20840f(Holder.Source source) {
        super(source);
        this.f64942l = false;
        this.f64952v = true;
    }

    public C20840f(Servlet servlet) {
        this(Holder.Source.EMBEDDED);
        m3702a(servlet);
    }

    public C20840f(String str, Class<? extends Servlet> cls) {
        this(Holder.Source.EMBEDDED);
        m3921d(str);
        m3931a((Class) cls);
    }

    public C20840f(String str, Servlet servlet) {
        this(Holder.Source.EMBEDDED);
        m3921d(str);
        m3702a(servlet);
    }

    public C20840f(Class<? extends Servlet> cls) {
        this(Holder.Source.EMBEDDED);
        m3931a((Class) cls);
    }

    /* renamed from: p */
    public UnavailableException m3689p() {
        return this.f64953w;
    }

    /* renamed from: a */
    public synchronized void m3702a(Servlet servlet) {
        if (servlet != null) {
            if (!(servlet instanceof SingleThreadModel)) {
                this.f64833e = true;
                this.f64949s = servlet;
                m3931a((Class) servlet.getClass());
                if (m3925b() == null) {
                    m3921d(servlet.getClass().getName() + C16737c.f52603s + super.hashCode());
                }
            }
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: q */
    public int m3688q() {
        return this.f64941k;
    }

    /* renamed from: a */
    public void m3705a(int i) {
        this.f64942l = true;
        this.f64941k = i;
    }

    /* renamed from: r */
    public boolean m3687r() {
        return this.f64942l;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof C20840f)) {
            return 1;
        }
        C20840f fVar = (C20840f) obj;
        int i = 0;
        if (fVar == this) {
            return 0;
        }
        int i2 = fVar.f64941k;
        int i3 = this.f64941k;
        if (i2 < i3) {
            return 1;
        }
        if (i2 > i3) {
            return -1;
        }
        if (!(this.f64831c == null || fVar.f64831c == null)) {
            i = this.f64831c.compareTo(fVar.f64831c);
        }
        if (i == 0) {
            i = this.f64835g.compareTo(fVar.f64835g);
        }
        return i == 0 ? hashCode() > obj.hashCode() ? 1 : -1 : i;
    }

    public boolean equals(Object obj) {
        return compareTo(obj) == 0;
    }

    public int hashCode() {
        return this.f64835g == null ? System.identityHashCode(this) : this.f64835g.hashCode();
    }

    /* renamed from: b */
    public synchronized void m3697b(String str, String str2) {
        if (this.f64943m == null) {
            this.f64943m = new HashMap();
        }
        this.f64943m.put(str, str2);
    }

    /* renamed from: e */
    public String m3693e(String str) {
        String str2;
        Map<String, String> map = this.f64943m;
        return (map == null || (str2 = map.get(str)) == null) ? str : str2;
    }

    /* renamed from: s */
    public Map<String, String> m3686s() {
        Map<String, String> map = this.f64943m;
        return map == null ? f64939i : map;
    }

    /* renamed from: t */
    public String m3685t() {
        return this.f64944n;
    }

    /* renamed from: f */
    public void m3692f(String str) {
        this.f64944n = str;
    }

    /* renamed from: u */
    public boolean m3684u() {
        return this.f64952v;
    }

    /* renamed from: b */
    public void m3695b(boolean z) {
        this.f64952v = z;
    }

    @Override // org.eclipse.jetty.servlet.Holder, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        String str;
        this.f64951u = 0L;
        if (this.f64952v) {
            try {
                super.doStart();
                try {
                    m3681x();
                    this.f64947q = this.f64836h.m3768a();
                    AbstractC20642k kVar = this.f64947q;
                    if (!(kVar == null || (str = this.f64945o) == null)) {
                        this.f64946p = kVar.mo5244a(str);
                    }
                    this.f64950t = new C20841a();
                    if (this.f64829a != null && SingleThreadModel.class.isAssignableFrom(this.f64829a)) {
                        this.f64949s = new C20843c();
                    }
                    if (this.f64833e || this.f64942l) {
                        try {
                            m3708F();
                        } catch (Exception e) {
                            if (this.f64836h.m3722i()) {
                                f64940j.mo3390d(e);
                                return;
                            }
                            throw e;
                        }
                    }
                } catch (UnavailableException e2) {
                    m3701a(e2);
                    if (this.f64836h.m3722i()) {
                        f64940j.mo3390d(e2);
                        return;
                    }
                    throw e2;
                }
            } catch (UnavailableException e3) {
                m3701a(e3);
                if (this.f64836h.m3722i()) {
                    f64940j.mo3390d(e3);
                    return;
                }
                throw e3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
    @Override // org.eclipse.jetty.servlet.Holder, org.eclipse.jetty.util.p573b.AbstractC20884a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void doStop() throws java.lang.Exception {
        /*
            r5 = this;
            javax.servlet.Servlet r0 = r5.f64949s
            r1 = 0
            if (r0 == 0) goto L4b
            org.eclipse.jetty.security.k r0 = r5.f64947q     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            if (r0 == 0) goto L18
            org.eclipse.jetty.security.k r0 = r5.f64947q     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            org.eclipse.jetty.security.k r2 = r5.f64947q     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            org.eclipse.jetty.server.ac r2 = r2.mo5246a()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            org.eclipse.jetty.security.q r3 = r5.f64946p     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            java.lang.Object r0 = r0.mo5241a(r2, r3)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            goto L19
        L18:
            r0 = r1
        L19:
            javax.servlet.Servlet r2 = r5.f64949s     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            r5.mo3704a(r2)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L2b
            org.eclipse.jetty.security.k r2 = r5.f64947q
            if (r2 == 0) goto L4b
            r2.mo5240b(r0)
            goto L4b
        L26:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L43
        L2b:
            r2 = move-exception
            r4 = r2
            r2 = r0
            r0 = r4
            goto L34
        L30:
            r0 = move-exception
            goto L43
        L32:
            r0 = move-exception
            r2 = r1
        L34:
            org.eclipse.jetty.util.c.e r3 = org.eclipse.jetty.servlet.C20840f.f64940j     // Catch: java.lang.Throwable -> L41
            r3.mo3407a(r0)     // Catch: java.lang.Throwable -> L41
            org.eclipse.jetty.security.k r0 = r5.f64947q
            if (r0 == 0) goto L4b
            r0.mo5240b(r2)
            goto L4b
        L41:
            r0 = move-exception
            r1 = r2
        L43:
            org.eclipse.jetty.security.k r2 = r5.f64947q
            if (r2 == 0) goto L4a
            r2.mo5240b(r1)
        L4a:
            throw r0
        L4b:
            boolean r0 = r5.f64833e
            if (r0 != 0) goto L51
            r5.f64949s = r1
        L51:
            r5.f64950t = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.servlet.C20840f.doStop():void");
    }

    @Override // org.eclipse.jetty.servlet.Holder
    /* renamed from: a */
    public void mo3704a(Object obj) throws Exception {
        if (obj != null) {
            Servlet servlet = (Servlet) obj;
            m3914k().m3758a(servlet);
            servlet.destroy();
        }
    }

    /* renamed from: v */
    public synchronized Servlet m3683v() throws ServletException {
        if (this.f64951u != 0) {
            if (this.f64951u < 0 || (this.f64951u > 0 && System.currentTimeMillis() < this.f64951u)) {
                throw this.f64953w;
            }
            this.f64951u = 0L;
            this.f64953w = null;
        }
        if (this.f64949s == null) {
            m3708F();
        }
        return this.f64949s;
    }

    /* renamed from: w */
    public Servlet m3682w() {
        return this.f64949s;
    }

    /* renamed from: x */
    public void m3681x() throws UnavailableException {
        if (this.f64829a == null || !Servlet.class.isAssignableFrom(this.f64829a)) {
            throw new UnavailableException("Servlet " + this.f64829a + " is not a javax.servlet.Servlet");
        }
    }

    /* renamed from: y */
    public boolean m3680y() {
        if (isStarted() && this.f64951u == 0) {
            return true;
        }
        try {
            m3683v();
        } catch (Exception e) {
            f64940j.mo3390d(e);
        }
        return isStarted() && this.f64951u == 0;
    }

    /* renamed from: a */
    private void m3701a(UnavailableException unavailableException) {
        if (this.f64953w != unavailableException || this.f64951u == 0) {
            this.f64836h.m3726e().mo4441a("unavailable", (Throwable) unavailableException);
            this.f64953w = unavailableException;
            this.f64951u = -1L;
            if (unavailableException.isPermanent()) {
                this.f64951u = -1L;
            } else if (this.f64953w.getUnavailableSeconds() > 0) {
                this.f64951u = System.currentTimeMillis() + (this.f64953w.getUnavailableSeconds() * 1000);
            } else {
                this.f64951u = System.currentTimeMillis() + C6240h.f19327a;
            }
        }
    }

    /* renamed from: a */
    private void m3703a(final Throwable th) {
        if (th instanceof UnavailableException) {
            m3701a((UnavailableException) th);
            return;
        }
        ServletContext e = this.f64836h.m3726e();
        if (e == null) {
            f64940j.mo3401b("unavailable", th);
        } else {
            e.mo4441a("unavailable", th);
        }
        final String valueOf = String.valueOf(th);
        this.f64953w = new UnavailableException(valueOf, -1) { // from class: org.eclipse.jetty.servlet.ServletHolder$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                initCause(th);
            }
        };
        this.f64951u = -1L;
    }

    /* renamed from: F */
    private void m3708F() throws ServletException {
        Object obj;
        Throwable th;
        UnavailableException e;
        ServletException e2;
        Exception e3;
        Object obj2;
        try {
            try {
                if (this.f64949s == null) {
                    this.f64949s = m3710D();
                }
                if (this.f64950t == null) {
                    this.f64950t = new C20841a();
                }
                if (this.f64947q != null) {
                    obj2 = this.f64947q.mo5241a(this.f64947q.mo5246a(), this.f64946p);
                } else {
                    obj2 = null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (m3707G()) {
                    m3679z();
                }
                m3713A();
                this.f64949s.init(this.f64950t);
                AbstractC20642k kVar = this.f64947q;
                if (kVar != null) {
                    kVar.mo5240b(obj2);
                }
            } catch (UnavailableException e4) {
                e = e4;
                m3701a(e);
                this.f64949s = null;
                this.f64950t = null;
                throw e;
            } catch (ServletException e5) {
                e2 = e5;
                m3703a(e2.getCause() == null ? e2 : e2.getCause());
                this.f64949s = null;
                this.f64950t = null;
                throw e2;
            } catch (Exception e6) {
                e3 = e6;
                m3703a((Throwable) e3);
                this.f64949s = null;
                this.f64950t = null;
                throw new ServletException(toString(), e3);
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
                AbstractC20642k kVar2 = this.f64947q;
                if (kVar2 != null) {
                    kVar2.mo5240b(obj);
                }
                throw th;
            }
        } catch (UnavailableException e7) {
            e = e7;
        } catch (ServletException e8) {
            e2 = e8;
        } catch (Exception e9) {
            e3 = e9;
        } catch (Throwable th4) {
            th = th4;
            obj = null;
        }
    }

    /* renamed from: z */
    protected void m3679z() throws Exception {
        C20751d s = ((C20751d.C20757f) m3914k().m3726e()).m4416s();
        s.mo3384a("org.apache.catalina.jsp_classpath", (Object) s.m4463j());
        m3929a("com.sun.appserv.jsp.classpath", C20958m.m3061a(s.m4465i().getParent()));
        if ("?".equals(m3930a("classpath"))) {
            String j = s.m4463j();
            AbstractC20904e eVar = f64940j;
            eVar.mo3394c("classpath=" + j, new Object[0]);
            if (j != null) {
                m3929a("classpath", j);
            }
        }
    }

    /* renamed from: A */
    protected void m3713A() throws Exception {
        if (((C20842b) m3711C()).m3662g() != null) {
            ((C20751d.C20757f) m3914k().m3726e()).m4416s().m4506a((EventListener) new C20801s.C20803a());
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20671ac.AbstractC20673a
    /* renamed from: a */
    public String mo3706a() {
        return this.f64950t.getServletContext().mo4446a();
    }

    @Override // org.eclipse.jetty.server.AbstractC20671ac.AbstractC20673a
    /* renamed from: c */
    public Map<String, String> mo3694c() {
        return this.f64943m;
    }

    /* renamed from: B */
    public String m3712B() {
        return this.f64945o;
    }

    /* renamed from: g */
    public void m3691g(String str) {
        this.f64945o = str;
    }

    /* renamed from: a */
    public void m3700a(C20801s sVar, ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, UnavailableException, IOException {
        if (this.f64829a != null) {
            Servlet servlet = this.f64949s;
            synchronized (this) {
                if (isStarted()) {
                    if (this.f64951u != 0 || !this.f64942l) {
                        servlet = m3683v();
                    }
                    if (servlet == null) {
                        throw new UnavailableException("Could not instantiate " + this.f64829a);
                    }
                } else {
                    throw new UnavailableException("Servlet not initialized", -1);
                }
            }
            Object obj = null;
            boolean y = sVar.mo4101y();
            try {
                try {
                    if (this.f64944n != null) {
                        servletRequest.mo4182a(C20786j.f64645s, this.f64944n);
                    }
                    if (this.f64947q != null) {
                        obj = this.f64947q.mo5241a(sVar.m4152ap(), this.f64946p);
                    }
                    if (!m3913l()) {
                        sVar.m4142b(false);
                    }
                    MultipartConfigElement g = ((C20842b) m3711C()).m3662g();
                    if (g != null) {
                        servletRequest.mo4182a(C20801s.f64716e, g);
                    }
                    servlet.service(servletRequest, servletResponse);
                    sVar.m4142b(y);
                    AbstractC20642k kVar = this.f64947q;
                    if (kVar != null) {
                        kVar.mo5240b(obj);
                    }
                } catch (UnavailableException e) {
                    m3701a(e);
                    throw this.f64953w;
                }
            } catch (Throwable th) {
                sVar.m4142b(y);
                AbstractC20642k kVar2 = this.f64947q;
                if (kVar2 != null) {
                    kVar2.mo5240b(obj);
                }
                servletRequest.mo4182a(RequestDispatcher.f59340o, m3925b());
                throw th;
            }
        } else {
            throw new UnavailableException("Servlet Not Initialized");
        }
    }

    /* renamed from: G */
    private boolean m3707G() {
        Servlet servlet = this.f64949s;
        boolean z = false;
        if (servlet == null) {
            return false;
        }
        for (Class<?> cls = servlet.getClass(); cls != null && !z; cls = cls.getSuperclass()) {
            z = m3690h(cls.getName());
        }
        return z;
    }

    /* renamed from: h */
    private boolean m3690h(String str) {
        if (str == null) {
            return false;
        }
        return "org.apache.jasper.servlet.JspServlet".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: org.eclipse.jetty.servlet.f$a */
    /* loaded from: classes.dex */
    public class C20841a extends Holder<Servlet>.C20816a implements ServletConfig {
        protected C20841a() {
            super();
        }

        @Override // javax.servlet.ServletConfig
        public String getServletName() {
            return C20840f.this.m3925b();
        }
    }

    /* renamed from: org.eclipse.jetty.servlet.f$b */
    /* loaded from: classes.dex */
    public class C20842b extends Holder<Servlet>.C20817b implements ServletRegistration.Dynamic {

        /* renamed from: a */
        protected MultipartConfigElement f64955a;

        public C20842b() {
            super();
        }

        @Override // org.eclipse.jetty.servlet.Holder.C20817b, javax.servlet.Registration
        /* renamed from: a */
        public /* bridge */ /* synthetic */ String mo3676a(String str) {
            return super.mo3676a(str);
        }

        @Override // org.eclipse.jetty.servlet.Holder.C20817b, javax.servlet.Registration
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Set mo3674a(Map map) {
            return super.mo3674a(map);
        }

        @Override // org.eclipse.jetty.servlet.Holder.C20817b, javax.servlet.Registration.Dynamic
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo3671a(boolean z) {
            super.mo3671a(z);
        }

        @Override // org.eclipse.jetty.servlet.Holder.C20817b, javax.servlet.Registration
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo3675a(String str, String str2) {
            return super.mo3675a(str, str2);
        }

        @Override // org.eclipse.jetty.servlet.Holder.C20817b, javax.servlet.Registration
        /* renamed from: c */
        public /* bridge */ /* synthetic */ String mo3667c() {
            return super.mo3667c();
        }

        @Override // org.eclipse.jetty.servlet.Holder.C20817b
        /* renamed from: c */
        public /* bridge */ /* synthetic */ void mo3666c(String str) {
            super.mo3666c(str);
        }

        @Override // org.eclipse.jetty.servlet.Holder.C20817b, javax.servlet.Registration
        /* renamed from: d */
        public /* bridge */ /* synthetic */ String mo3665d() {
            return super.mo3665d();
        }

        @Override // org.eclipse.jetty.servlet.Holder.C20817b, javax.servlet.Registration
        /* renamed from: e */
        public /* bridge */ /* synthetic */ Map mo3664e() {
            return super.mo3664e();
        }

        @Override // javax.servlet.ServletRegistration
        /* renamed from: a */
        public Set<String> mo3670a(String... strArr) {
            C20840f.this.m3912n();
            HashSet hashSet = null;
            for (String str : strArr) {
                C20844g b = C20840f.this.f64836h.m3737b(str);
                if (b != null && !b.m3654c()) {
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(str);
                }
            }
            if (hashSet != null) {
                return hashSet;
            }
            C20844g gVar = new C20844g();
            gVar.m3655b(C20840f.this.m3925b());
            gVar.m3657a(strArr);
            C20840f.this.f64836h.m3744a(gVar);
            return Collections.emptySet();
        }

        @Override // javax.servlet.ServletRegistration
        /* renamed from: a */
        public Collection<String> mo3678a() {
            String[] a;
            C20844g[] f = C20840f.this.f64836h.m3725f();
            ArrayList arrayList = new ArrayList();
            if (f != null) {
                for (C20844g gVar : f) {
                    if (gVar.m3656b().equals(mo3667c()) && (a = gVar.m3661a()) != null && a.length > 0) {
                        arrayList.addAll(Arrays.asList(a));
                    }
                }
            }
            return arrayList;
        }

        @Override // javax.servlet.ServletRegistration
        /* renamed from: b */
        public String mo3669b() {
            return C20840f.this.f64945o;
        }

        @Override // javax.servlet.ServletRegistration.Dynamic
        /* renamed from: a */
        public void mo3677a(int i) {
            C20840f.this.m3912n();
            C20840f.this.m3705a(i);
        }

        /* renamed from: f */
        public int m3663f() {
            return C20840f.this.m3688q();
        }

        @Override // javax.servlet.ServletRegistration.Dynamic
        /* renamed from: a */
        public void mo3673a(MultipartConfigElement multipartConfigElement) {
            this.f64955a = multipartConfigElement;
        }

        /* renamed from: g */
        public MultipartConfigElement m3662g() {
            return this.f64955a;
        }

        @Override // javax.servlet.ServletRegistration.Dynamic
        /* renamed from: b */
        public void mo3668b(String str) {
            C20840f.this.f64945o = str;
        }

        @Override // javax.servlet.ServletRegistration.Dynamic
        /* renamed from: a */
        public Set<String> mo3672a(ServletSecurityElement servletSecurityElement) {
            return C20840f.this.f64836h.m3757a(this, servletSecurityElement);
        }
    }

    /* renamed from: C */
    public ServletRegistration.Dynamic m3711C() {
        if (this.f64948r == null) {
            this.f64948r = new C20842b();
        }
        return this.f64948r;
    }

    /* renamed from: org.eclipse.jetty.servlet.f$c */
    /* loaded from: classes.dex */
    private class C20843c implements Servlet {

        /* renamed from: a */
        Stack<Servlet> f64957a;

        @Override // javax.servlet.Servlet
        public String getServletInfo() {
            return null;
        }

        private C20843c() {
            this.f64957a = new Stack<>();
        }

        @Override // javax.servlet.Servlet
        public void destroy() {
            synchronized (this) {
                while (this.f64957a.size() > 0) {
                    try {
                        this.f64957a.pop().destroy();
                    } catch (Exception e) {
                        C20840f.f64940j.mo3407a(e);
                    }
                }
            }
        }

        @Override // javax.servlet.Servlet
        public ServletConfig getServletConfig() {
            return C20840f.this.f64950t;
        }

        @Override // javax.servlet.Servlet
        public void init(ServletConfig servletConfig) throws ServletException {
            synchronized (this) {
                if (this.f64957a.size() == 0) {
                    try {
                        Servlet D = C20840f.this.m3710D();
                        D.init(servletConfig);
                        this.f64957a.push(D);
                    } catch (ServletException e) {
                        throw e;
                    } catch (Exception e2) {
                        throw new ServletException(e2);
                    }
                }
            }
        }

        @Override // javax.servlet.Servlet
        public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
            Servlet D;
            synchronized (this) {
                if (this.f64957a.size() > 0) {
                    D = this.f64957a.pop();
                } else {
                    try {
                        D = C20840f.this.m3710D();
                        D.init(C20840f.this.f64950t);
                    } catch (ServletException e) {
                        throw e;
                    } catch (Exception e2) {
                        throw new ServletException(e2);
                    }
                }
            }
            try {
                D.service(servletRequest, servletResponse);
                synchronized (this) {
                    this.f64957a.push(D);
                }
            } catch (Throwable th) {
                synchronized (this) {
                    this.f64957a.push(D);
                    throw th;
                }
            }
        }
    }

    /* renamed from: D */
    protected Servlet m3710D() throws ServletException, IllegalAccessException, InstantiationException {
        try {
            ServletContext e = m3914k().m3726e();
            if (e == null) {
                return m3918g().newInstance();
            }
            return ((C20831d.C20832a) e).mo3833a((Class<Servlet>) m3918g());
        } catch (ServletException e2) {
            Throwable rootCause = e2.getRootCause();
            if (rootCause instanceof InstantiationException) {
                throw ((InstantiationException) rootCause);
            } else if (rootCause instanceof IllegalAccessException) {
                throw ((IllegalAccessException) rootCause);
            } else {
                throw e2;
            }
        }
    }
}
