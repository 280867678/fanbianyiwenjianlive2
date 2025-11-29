package org.eclipse.jetty.server.handler;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.AccessController;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.EventListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.servlet.DispatcherType;
import javax.servlet.Filter;
import javax.servlet.FilterRegistration;
import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextAttributeEvent;
import javax.servlet.ServletContextAttributeListener;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration;
import javax.servlet.ServletRequestAttributeListener;
import javax.servlet.ServletRequestEvent;
import javax.servlet.ServletRequestListener;
import javax.servlet.SessionCookieConfig;
import javax.servlet.SessionTrackingMode;
import javax.servlet.descriptor.JspConfigDescriptor;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.C20560r;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.AbstractC20790l;
import org.eclipse.jetty.server.C20786j;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.util.AbstractC20898c;
import org.eclipse.jetty.util.C20908d;
import org.eclipse.jetty.util.C20958m;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.p573b.AbstractC20893e;
import org.eclipse.jetty.util.p573b.C20886b;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p576e.AbstractC20925e;

/* renamed from: org.eclipse.jetty.server.handler.d */
/* loaded from: classes.dex */
public class C20751d extends AbstractC20780s implements C20810w.AbstractC20811a, AbstractC20898c {

    /* renamed from: M */
    private static final int f64509M = 0;

    /* renamed from: N */
    private static final int f64510N = 1;

    /* renamed from: O */
    private static final int f64511O = 2;

    /* renamed from: P */
    private static final int f64512P = 3;

    /* renamed from: a */
    public static final String f64513a = "org.eclipse.jetty.server.context.ManagedAttributes";

    /* renamed from: c */
    private static final AbstractC20904e f64514c = C20902d.m3444a(C20751d.class);

    /* renamed from: d */
    private static final ThreadLocal<C20757f> f64515d = new ThreadLocal<>();

    /* renamed from: A */
    private boolean f64516A;

    /* renamed from: B */
    private Object f64517B;

    /* renamed from: C */
    private Object f64518C;

    /* renamed from: D */
    private Object f64519D;

    /* renamed from: E */
    private Object f64520E;

    /* renamed from: F */
    private Object f64521F;

    /* renamed from: G */
    private Map<String, Object> f64522G;

    /* renamed from: H */
    private String[] f64523H;

    /* renamed from: I */
    private final CopyOnWriteArrayList<AbstractC20752a> f64524I;

    /* renamed from: J */
    private boolean f64525J;

    /* renamed from: K */
    private boolean f64526K;

    /* renamed from: L */
    private volatile int f64527L;

    /* renamed from: b */
    protected C20757f f64528b;

    /* renamed from: e */
    private final C20908d f64529e;

    /* renamed from: g */
    private final C20908d f64530g;

    /* renamed from: h */
    private final Map<String, String> f64531h;

    /* renamed from: i */
    private ClassLoader f64532i;

    /* renamed from: l */
    private String f64533l;

    /* renamed from: m */
    private String f64534m;

    /* renamed from: n */
    private AbstractC20925e f64535n;

    /* renamed from: o */
    private C20560r f64536o;

    /* renamed from: p */
    private Map<String, String> f64537p;

    /* renamed from: q */
    private String[] f64538q;

    /* renamed from: r */
    private C20761h f64539r;

    /* renamed from: s */
    private String[] f64540s;

    /* renamed from: t */
    private Set<String> f64541t;

    /* renamed from: u */
    private EventListener[] f64542u;

    /* renamed from: v */
    private AbstractC20904e f64543v;

    /* renamed from: w */
    private boolean f64544w;

    /* renamed from: x */
    private int f64545x;

    /* renamed from: y */
    private int f64546y;

    /* renamed from: z */
    private boolean f64547z;

    /* renamed from: org.eclipse.jetty.server.handler.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC20752a {
        /* renamed from: a */
        boolean mo4447a(String str, AbstractC20925e eVar);
    }

    /* renamed from: b */
    public void mo3840b(EventListener eventListener) {
    }

    /* renamed from: a */
    public static C20757f m4513a() {
        return f64515d.get();
    }

    public C20751d() {
        this.f64533l = "/";
        this.f64545x = Integer.getInteger("org.eclipse.jetty.server.Request.maxFormKeys", -1).intValue();
        this.f64546y = Integer.getInteger("org.eclipse.jetty.server.Request.maxFormContentSize", -1).intValue();
        this.f64547z = false;
        this.f64516A = false;
        this.f64524I = new CopyOnWriteArrayList<>();
        this.f64525J = false;
        this.f64526K = true;
        this.f64528b = new C20757f();
        this.f64529e = new C20908d();
        this.f64530g = new C20908d();
        this.f64531h = new HashMap();
        m4503a((AbstractC20752a) new C20753b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C20751d(C20757f fVar) {
        this.f64533l = "/";
        this.f64545x = Integer.getInteger("org.eclipse.jetty.server.Request.maxFormKeys", -1).intValue();
        this.f64546y = Integer.getInteger("org.eclipse.jetty.server.Request.maxFormContentSize", -1).intValue();
        this.f64547z = false;
        this.f64516A = false;
        this.f64524I = new CopyOnWriteArrayList<>();
        this.f64525J = false;
        this.f64526K = true;
        this.f64528b = fVar;
        this.f64529e = new C20908d();
        this.f64530g = new C20908d();
        this.f64531h = new HashMap();
        m4503a((AbstractC20752a) new C20753b());
    }

    public C20751d(String str) {
        this();
        m4478e(str);
    }

    public C20751d(AbstractC20790l lVar, String str) {
        this();
        m4478e(str);
        if (lVar instanceof C20769l) {
            ((C20769l) lVar).m4365a((AbstractC20789k) this);
        } else if (lVar instanceof C20766j) {
            ((C20766j) lVar).m4371a((AbstractC20789k) this);
        }
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20745b, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        mo3495a(appendable);
        m3493a(appendable, str, Collections.singletonList(new C20756e(m4465i())), C20976v.m2934a(mo4256p()), m3489al(), this.f64531h.entrySet(), this.f64529e.m3382b(), this.f64530g.m3382b());
    }

    /* renamed from: b */
    public C20757f m4495b() {
        return this.f64528b;
    }

    /* renamed from: e */
    public boolean m4479e() {
        return this.f64544w;
    }

    /* renamed from: b */
    public void m4490b(boolean z) {
        this.f64544w = z;
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3754a(C20810w wVar) {
        if (this.f64539r != null) {
            C20810w X_ = mo4259X_();
            if (!(X_ == null || X_ == wVar)) {
                X_.m4015b().m3476a((Object) this, (Object) this.f64539r, (Object) null, "error", true);
            }
            super.mo3754a(wVar);
            if (!(wVar == null || wVar == X_)) {
                wVar.m4015b().m3476a((Object) this, (Object) null, (Object) this.f64539r, "error", true);
            }
            this.f64539r.mo3754a(wVar);
            return;
        }
        super.mo3754a(wVar);
    }

    /* renamed from: a */
    public void m4497a(String[] strArr) {
        if (strArr == null) {
            this.f64540s = strArr;
            return;
        }
        this.f64540s = new String[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            this.f64540s[i] = m4457m(strArr[i]);
        }
    }

    /* renamed from: b */
    public void m4489b(String[] strArr) {
        ArrayList arrayList;
        if (strArr != null) {
            String[] strArr2 = this.f64540s;
            if (strArr2 != null) {
                arrayList = new ArrayList(Arrays.asList(strArr2));
            } else {
                arrayList = new ArrayList();
            }
            for (String str : strArr) {
                String m = m4457m(str);
                if (!arrayList.contains(m)) {
                    arrayList.add(m);
                }
            }
            this.f64540s = (String[]) arrayList.toArray(new String[0]);
        }
    }

    /* renamed from: c */
    public void m4484c(String[] strArr) {
        String[] strArr2;
        if (strArr != null && (strArr2 = this.f64540s) != null && strArr2.length != 0) {
            ArrayList arrayList = new ArrayList(Arrays.asList(strArr2));
            for (String str : strArr) {
                String m = m4457m(str);
                if (arrayList.contains(m)) {
                    arrayList.remove(m);
                }
            }
            if (arrayList.isEmpty()) {
                this.f64540s = null;
            } else {
                this.f64540s = (String[]) arrayList.toArray(new String[0]);
            }
        }
    }

    /* renamed from: f */
    public String[] m4474f() {
        return this.f64540s;
    }

    /* renamed from: g */
    public String[] m4470g() {
        Set<String> set = this.f64541t;
        if (set == null || set.size() == 0) {
            return null;
        }
        Set<String> set2 = this.f64541t;
        return (String[]) set2.toArray(new String[set2.size()]);
    }

    /* renamed from: d */
    public void m4480d(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            this.f64541t = null;
        } else {
            this.f64541t = new HashSet(Arrays.asList(strArr));
        }
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: a */
    public Object mo3385a(String str) {
        return this.f64529e.mo3385a(str);
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: c */
    public Enumeration mo3379c() {
        return C20908d.m3383a(this.f64529e);
    }

    /* renamed from: h */
    public AbstractC20898c m4467h() {
        return this.f64529e;
    }

    /* renamed from: i */
    public ClassLoader m4465i() {
        return this.f64532i;
    }

    /* renamed from: j */
    public String m4463j() {
        ClassLoader classLoader = this.f64532i;
        if (classLoader == null || !(classLoader instanceof URLClassLoader)) {
            return null;
        }
        URL[] uRLs = ((URLClassLoader) classLoader).getURLs();
        StringBuilder sb = new StringBuilder();
        for (URL url : uRLs) {
            try {
                File e = m4507a(url).mo3323e();
                if (e != null && e.exists()) {
                    if (sb.length() > 0) {
                        sb.append(File.pathSeparatorChar);
                    }
                    sb.append(e.getAbsolutePath());
                }
            } catch (IOException e2) {
                f64514c.mo3393c(e2);
            }
        }
        if (sb.length() == 0) {
            return null;
        }
        return sb.toString();
    }

    /* renamed from: k */
    public String m4461k() {
        return this.f64533l;
    }

    /* renamed from: c */
    public String m4488c(String str) {
        return this.f64531h.get(str);
    }

    /* renamed from: a */
    public String m4509a(String str, String str2) {
        return this.f64531h.put(str, str2);
    }

    /* renamed from: l */
    public Enumeration m4459l() {
        return Collections.enumeration(this.f64531h.keySet());
    }

    /* renamed from: n */
    public Map<String, String> m4456n() {
        return this.f64531h;
    }

    /* renamed from: o */
    public String m4455o() {
        return this.f64534m;
    }

    /* renamed from: s */
    public EventListener[] m4454s() {
        return this.f64542u;
    }

    /* renamed from: a */
    public void m4496a(EventListener[] eventListenerArr) {
        this.f64517B = null;
        this.f64518C = null;
        this.f64519D = null;
        this.f64520E = null;
        this.f64542u = eventListenerArr;
        for (int i = 0; eventListenerArr != null && i < eventListenerArr.length; i++) {
            EventListener eventListener = this.f64542u[i];
            if (eventListener instanceof ServletContextListener) {
                this.f64517B = LazyList.add(this.f64517B, eventListener);
            }
            if (eventListener instanceof ServletContextAttributeListener) {
                this.f64518C = LazyList.add(this.f64518C, eventListener);
            }
            if (eventListener instanceof ServletRequestListener) {
                this.f64519D = LazyList.add(this.f64519D, eventListener);
            }
            if (eventListener instanceof ServletRequestAttributeListener) {
                this.f64520E = LazyList.add(this.f64520E, eventListener);
            }
        }
    }

    /* renamed from: a */
    public void m4506a(EventListener eventListener) {
        if (!isStarted() && !isStarting()) {
            this.f64521F = LazyList.add(this.f64521F, eventListener);
        }
        m4496a((EventListener[]) LazyList.addToArray(m4454s(), eventListener, EventListener.class));
    }

    /* renamed from: t */
    public boolean m4453t() {
        boolean z;
        synchronized (this) {
            z = !this.f64525J;
        }
        return z;
    }

    @Override // org.eclipse.jetty.server.C20810w.AbstractC20811a
    /* renamed from: a */
    public void mo3993a(boolean z) {
        synchronized (this) {
            this.f64525J = z;
            this.f64527L = isRunning() ? this.f64525J ? 2 : this.f64526K ? 1 : 3 : 0;
        }
    }

    /* renamed from: u */
    public boolean m4452u() {
        boolean z;
        synchronized (this) {
            z = this.f64526K;
        }
        return z;
    }

    /* renamed from: c */
    public void m4485c(boolean z) {
        synchronized (this) {
            this.f64526K = z;
            this.f64527L = isRunning() ? this.f64525J ? 2 : this.f64526K ? 1 : 3 : 0;
        }
    }

    /* renamed from: v */
    public AbstractC20904e m4451v() {
        return this.f64543v;
    }

    /* renamed from: a */
    public void m4500a(AbstractC20904e eVar) {
        this.f64543v = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0085  */
    @Override // org.eclipse.jetty.server.handler.AbstractC20780s, org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void doStart() throws java.lang.Exception {
        /*
            r6 = this;
            r0 = 0
            r6.f64527L = r0
            java.lang.String r0 = r6.f64533l
            if (r0 == 0) goto L89
            java.lang.String r0 = r6.m4455o()
            if (r0 != 0) goto L12
            java.lang.String r0 = r6.m4461k()
            goto L16
        L12:
            java.lang.String r0 = r6.m4455o()
        L16:
            org.eclipse.jetty.util.c.e r0 = org.eclipse.jetty.util.p574c.C20902d.m3423e(r0)
            r6.f64543v = r0
            r0 = 0
            java.lang.ClassLoader r1 = r6.f64532i     // Catch: java.lang.Throwable -> L79
            if (r1 == 0) goto L32
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L79
            java.lang.ClassLoader r2 = r1.getContextClassLoader()     // Catch: java.lang.Throwable -> L2f
            java.lang.ClassLoader r3 = r6.f64532i     // Catch: java.lang.Throwable -> L77
            r1.setContextClassLoader(r3)     // Catch: java.lang.Throwable -> L77
            goto L34
        L2f:
            r3 = move-exception
            r2 = r0
            goto L7c
        L32:
            r1 = r0
            r2 = r1
        L34:
            org.eclipse.jetty.http.r r3 = r6.f64536o     // Catch: java.lang.Throwable -> L77
            if (r3 != 0) goto L3f
            org.eclipse.jetty.http.r r3 = new org.eclipse.jetty.http.r     // Catch: java.lang.Throwable -> L77
            r3.<init>()     // Catch: java.lang.Throwable -> L77
            r6.f64536o = r3     // Catch: java.lang.Throwable -> L77
        L3f:
            java.lang.ThreadLocal<org.eclipse.jetty.server.handler.d$f> r3 = org.eclipse.jetty.server.handler.C20751d.f64515d     // Catch: java.lang.Throwable -> L77
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L77
            org.eclipse.jetty.server.handler.d$f r3 = (org.eclipse.jetty.server.handler.C20751d.C20757f) r3     // Catch: java.lang.Throwable -> L77
            java.lang.ThreadLocal<org.eclipse.jetty.server.handler.d$f> r0 = org.eclipse.jetty.server.handler.C20751d.f64515d     // Catch: java.lang.Throwable -> L72
            org.eclipse.jetty.server.handler.d$f r4 = r6.f64528b     // Catch: java.lang.Throwable -> L72
            r0.set(r4)     // Catch: java.lang.Throwable -> L72
            r6.mo3834w()     // Catch: java.lang.Throwable -> L72
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L72
            boolean r0 = r6.f64525J     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L58
            r0 = 2
            goto L5f
        L58:
            boolean r0 = r6.f64526K     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L5e
            r0 = 1
            goto L5f
        L5e:
            r0 = 3
        L5f:
            r6.f64527L = r0     // Catch: java.lang.Throwable -> L6f
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6f
            java.lang.ThreadLocal<org.eclipse.jetty.server.handler.d$f> r0 = org.eclipse.jetty.server.handler.C20751d.f64515d
            r0.set(r3)
            java.lang.ClassLoader r0 = r6.f64532i
            if (r0 == 0) goto L6e
            r1.setContextClassLoader(r2)
        L6e:
            return
        L6f:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L6f
            throw r0     // Catch: java.lang.Throwable -> L72
        L72:
            r0 = move-exception
            r5 = r3
            r3 = r0
            r0 = r5
            goto L7c
        L77:
            r3 = move-exception
            goto L7c
        L79:
            r3 = move-exception
            r1 = r0
            r2 = r1
        L7c:
            java.lang.ThreadLocal<org.eclipse.jetty.server.handler.d$f> r4 = org.eclipse.jetty.server.handler.C20751d.f64515d
            r4.set(r0)
            java.lang.ClassLoader r0 = r6.f64532i
            if (r0 == 0) goto L88
            r1.setContextClassLoader(r2)
        L88:
            throw r3
        L89:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Null contextPath"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.handler.C20751d.doStart():void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public void mo3834w() throws Exception {
        String str = this.f64531h.get(f64513a);
        if (str != null) {
            this.f64522G = new HashMap();
            for (String str2 : str.split(C16737c.f52602r)) {
                this.f64522G.put(str2, null);
            }
            Enumeration j = this.f64528b.mo4423j();
            while (j.hasMoreElements()) {
                String str3 = (String) j.nextElement();
                m4493b(str3, this.f64528b.mo4419l(str3));
            }
        }
        super.doStart();
        C20761h hVar = this.f64539r;
        if (hVar != null) {
            hVar.start();
        }
        if (this.f64517B != null) {
            ServletContextEvent servletContextEvent = new ServletContextEvent(this.f64528b);
            for (int i = 0; i < LazyList.size(this.f64517B); i++) {
                mo3849a((ServletContextListener) LazyList.get(this.f64517B, i), servletContextEvent);
            }
        }
    }

    /* renamed from: a */
    public void mo3849a(ServletContextListener servletContextListener, ServletContextEvent servletContextEvent) {
        servletContextListener.mo3884a(servletContextEvent);
    }

    /* renamed from: b */
    public void mo3839b(ServletContextListener servletContextListener, ServletContextEvent servletContextEvent) {
        servletContextListener.mo3881b(servletContextEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void doStop() throws java.lang.Exception {
        /*
            r11 = this;
            java.lang.String r0 = "stopped {}"
            r1 = 0
            r11.f64527L = r1
            java.lang.ThreadLocal<org.eclipse.jetty.server.handler.d$f> r2 = org.eclipse.jetty.server.handler.C20751d.f64515d
            java.lang.Object r2 = r2.get()
            org.eclipse.jetty.server.handler.d$f r2 = (org.eclipse.jetty.server.handler.C20751d.C20757f) r2
            java.lang.ThreadLocal<org.eclipse.jetty.server.handler.d$f> r3 = org.eclipse.jetty.server.handler.C20751d.f64515d
            org.eclipse.jetty.server.handler.d$f r4 = r11.f64528b
            r3.set(r4)
            r3 = 1
            r4 = 0
            java.lang.ClassLoader r5 = r11.f64532i     // Catch: java.lang.Throwable -> La2
            if (r5 == 0) goto L2e
            java.lang.Thread r5 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> La2
            java.lang.ClassLoader r6 = r5.getContextClassLoader()     // Catch: java.lang.Throwable -> L28
            java.lang.ClassLoader r7 = r11.f64532i     // Catch: java.lang.Throwable -> La0
            r5.setContextClassLoader(r7)     // Catch: java.lang.Throwable -> La0
            goto L30
        L28:
            r6 = move-exception
            r10 = r6
            r6 = r4
            r4 = r10
            goto La6
        L2e:
            r5 = r4
            r6 = r5
        L30:
            super.doStop()     // Catch: java.lang.Throwable -> La0
            java.lang.Object r7 = r11.f64517B     // Catch: java.lang.Throwable -> La0
            if (r7 == 0) goto L55
            javax.servlet.ServletContextEvent r7 = new javax.servlet.ServletContextEvent     // Catch: java.lang.Throwable -> La0
            org.eclipse.jetty.server.handler.d$f r8 = r11.f64528b     // Catch: java.lang.Throwable -> La0
            r7.<init>(r8)     // Catch: java.lang.Throwable -> La0
            java.lang.Object r8 = r11.f64517B     // Catch: java.lang.Throwable -> La0
            int r8 = org.eclipse.jetty.util.LazyList.size(r8)     // Catch: java.lang.Throwable -> La0
        L44:
            int r9 = r8 + (-1)
            if (r8 <= 0) goto L55
            java.lang.Object r8 = r11.f64517B     // Catch: java.lang.Throwable -> La0
            java.lang.Object r8 = org.eclipse.jetty.util.LazyList.get(r8, r9)     // Catch: java.lang.Throwable -> La0
            javax.servlet.ServletContextListener r8 = (javax.servlet.ServletContextListener) r8     // Catch: java.lang.Throwable -> La0
            r8.mo3881b(r7)     // Catch: java.lang.Throwable -> La0
            r8 = r9
            goto L44
        L55:
            java.lang.Object r7 = r11.f64521F     // Catch: java.lang.Throwable -> La0
            java.lang.Class<java.util.EventListener> r8 = java.util.EventListener.class
            java.lang.Object r7 = org.eclipse.jetty.util.LazyList.toArray(r7, r8)     // Catch: java.lang.Throwable -> La0
            java.util.EventListener[] r7 = (java.util.EventListener[]) r7     // Catch: java.lang.Throwable -> La0
            java.util.EventListener[] r7 = (java.util.EventListener[]) r7     // Catch: java.lang.Throwable -> La0
            r11.m4496a(r7)     // Catch: java.lang.Throwable -> La0
            r11.f64521F = r4     // Catch: java.lang.Throwable -> La0
            org.eclipse.jetty.server.handler.h r7 = r11.f64539r     // Catch: java.lang.Throwable -> La0
            if (r7 == 0) goto L6f
            org.eclipse.jetty.server.handler.h r7 = r11.f64539r     // Catch: java.lang.Throwable -> La0
            r7.stop()     // Catch: java.lang.Throwable -> La0
        L6f:
            org.eclipse.jetty.server.handler.d$f r7 = r11.f64528b     // Catch: java.lang.Throwable -> La0
            java.util.Enumeration r7 = r7.mo4423j()     // Catch: java.lang.Throwable -> La0
        L75:
            boolean r8 = r7.hasMoreElements()     // Catch: java.lang.Throwable -> La0
            if (r8 == 0) goto L85
            java.lang.Object r8 = r7.nextElement()     // Catch: java.lang.Throwable -> La0
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> La0
            r11.m4493b(r8, r4)     // Catch: java.lang.Throwable -> La0
            goto L75
        L85:
            org.eclipse.jetty.util.c.e r4 = org.eclipse.jetty.server.handler.C20751d.f64514c
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r1] = r11
            r4.mo3400b(r0, r3)
            java.lang.ThreadLocal<org.eclipse.jetty.server.handler.d$f> r0 = org.eclipse.jetty.server.handler.C20751d.f64515d
            r0.set(r2)
            java.lang.ClassLoader r0 = r11.f64532i
            if (r0 == 0) goto L9a
            r5.setContextClassLoader(r6)
        L9a:
            org.eclipse.jetty.util.d r0 = r11.f64530g
            r0.mo3378d()
            return
        La0:
            r4 = move-exception
            goto La6
        La2:
            r5 = move-exception
            r6 = r4
            r4 = r5
            r5 = r6
        La6:
            org.eclipse.jetty.util.c.e r7 = org.eclipse.jetty.server.handler.C20751d.f64514c
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r1] = r11
            r7.mo3400b(r0, r3)
            java.lang.ThreadLocal<org.eclipse.jetty.server.handler.d$f> r0 = org.eclipse.jetty.server.handler.C20751d.f64515d
            r0.set(r2)
            java.lang.ClassLoader r0 = r11.f64532i
            if (r0 == 0) goto Lbb
            r5.setContextClassLoader(r6)
        Lbb:
            goto Lbd
        Lbc:
            throw r4
        Lbd:
            goto Lbc
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.handler.C20751d.doStop():void");
    }

    /* renamed from: a */
    public boolean m4508a(String str, C20801s sVar, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        String K;
        DispatcherType A = sVar.mo4195A();
        int i = this.f64527L;
        if (!(i == 0 || i == 2)) {
            if (i == 3) {
                sVar.m4139c(true);
                httpServletResponse.mo3954c(503);
            } else if (DispatcherType.REQUEST.equals(A) && sVar.m4149as()) {
                return false;
            } else {
                String[] strArr = this.f64540s;
                if (strArr != null && strArr.length > 0) {
                    String m = m4457m(sVar.mo4127j());
                    boolean z = false;
                    int i2 = 0;
                    while (!z) {
                        String[] strArr2 = this.f64540s;
                        if (i2 >= strArr2.length) {
                            break;
                        }
                        String str2 = strArr2[i2];
                        if (str2 != null) {
                            if (str2.startsWith("*.")) {
                                z = str2.regionMatches(true, 2, m, m.indexOf(".") + 1, str2.length() - 2);
                            } else {
                                z = str2.equalsIgnoreCase(m);
                            }
                        }
                        i2++;
                    }
                    if (!z) {
                        return false;
                    }
                }
                Set<String> set = this.f64541t;
                if (set != null && set.size() > 0 && ((K = AbstractC20675b.m5059a().m5042j().mo4632K()) == null || !this.f64541t.contains(K))) {
                    return false;
                }
                if (this.f64533l.length() > 1) {
                    if (!str.startsWith(this.f64533l)) {
                        return false;
                    }
                    if (str.length() > this.f64533l.length() && str.charAt(this.f64533l.length()) != '/') {
                        return false;
                    }
                    if (!this.f64544w && this.f64533l.length() == str.length()) {
                        sVar.m4139c(true);
                        if (sVar.mo3986I() != null) {
                            httpServletResponse.mo3947h(C20977w.m2928a(sVar.mo3982M(), "/") + "?" + sVar.mo3986I());
                        } else {
                            httpServletResponse.mo3947h(C20977w.m2928a(sVar.mo3982M(), "/"));
                        }
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:2|(1:4)|5|(14:(5:7|(4:17|(1:19)(1:20)|21|(1:23)(2:24|(2:26|(1:28))(2:29|(1:31)(3:32|33|(16:35|85|38|90|39|88|40|87|41|(3:45|(1:47)(1:48)|49)|50|(1:52)|53|(1:55)(2:56|(1:58)(2:59|(1:61)(1:62)))|63|(4:65|(1:67)|68|69)(1:92))))))(1:15)|16|33|(0))(1:36)|90|39|88|40|87|41|(4:43|45|(0)(0)|49)|50|(0)|53|(0)(0)|63|(0)(0))|37|85|38|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0170, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0171, code lost:
        r6 = null;
        r7 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec A[Catch: all -> 0x0166, TryCatch #1 {all -> 0x0166, blocks: (B:41:0x00c9, B:43:0x00dd, B:45:0x00e3, B:47:0x00ec, B:48:0x00f2, B:49:0x00f7, B:50:0x00fe, B:52:0x0106, B:53:0x0128, B:55:0x012e, B:56:0x0132, B:58:0x0136, B:59:0x013c, B:61:0x0140, B:62:0x0146), top: B:87:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f2 A[Catch: all -> 0x0166, TryCatch #1 {all -> 0x0166, blocks: (B:41:0x00c9, B:43:0x00dd, B:45:0x00e3, B:47:0x00ec, B:48:0x00f2, B:49:0x00f7, B:50:0x00fe, B:52:0x0106, B:53:0x0128, B:55:0x012e, B:56:0x0132, B:58:0x0136, B:59:0x013c, B:61:0x0140, B:62:0x0146), top: B:87:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0106 A[Catch: all -> 0x0166, TryCatch #1 {all -> 0x0166, blocks: (B:41:0x00c9, B:43:0x00dd, B:45:0x00e3, B:47:0x00ec, B:48:0x00f2, B:49:0x00f7, B:50:0x00fe, B:52:0x0106, B:53:0x0128, B:55:0x012e, B:56:0x0132, B:58:0x0136, B:59:0x013c, B:61:0x0140, B:62:0x0146), top: B:87:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012e A[Catch: all -> 0x0166, TryCatch #1 {all -> 0x0166, blocks: (B:41:0x00c9, B:43:0x00dd, B:45:0x00e3, B:47:0x00ec, B:48:0x00f2, B:49:0x00f7, B:50:0x00fe, B:52:0x0106, B:53:0x0128, B:55:0x012e, B:56:0x0132, B:58:0x0136, B:59:0x013c, B:61:0x0140, B:62:0x0146), top: B:87:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0132 A[Catch: all -> 0x0166, TryCatch #1 {all -> 0x0166, blocks: (B:41:0x00c9, B:43:0x00dd, B:45:0x00e3, B:47:0x00ec, B:48:0x00f2, B:49:0x00f7, B:50:0x00fe, B:52:0x0106, B:53:0x0128, B:55:0x012e, B:56:0x0132, B:58:0x0136, B:59:0x013c, B:61:0x0140, B:62:0x0146), top: B:87:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    @Override // org.eclipse.jetty.server.handler.AbstractC20780s
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo3735b(java.lang.String r18, org.eclipse.jetty.server.C20801s r19, javax.servlet.http.HttpServletRequest r20, javax.servlet.http.HttpServletResponse r21) throws java.io.IOException, javax.servlet.ServletException {
        /*
            Method dump skipped, instructions count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.handler.C20751d.mo3735b(java.lang.String, org.eclipse.jetty.server.s, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse):void");
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20780s
    /* renamed from: c */
    public void mo3729c(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        DispatcherType A = sVar.mo4195A();
        boolean au = sVar.m4147au();
        try {
            if (au) {
                try {
                    if (this.f64520E != null) {
                        int size = LazyList.size(this.f64520E);
                        for (int i = 0; i < size; i++) {
                            sVar.m4181a((EventListener) LazyList.get(this.f64520E, i));
                        }
                    }
                    if (this.f64519D != null) {
                        int size2 = LazyList.size(this.f64519D);
                        ServletRequestEvent servletRequestEvent = new ServletRequestEvent(this.f64528b, httpServletRequest);
                        for (int i2 = 0; i2 < size2; i2++) {
                            ((ServletRequestListener) LazyList.get(this.f64519D, i2)).mo4096b(servletRequestEvent);
                        }
                    }
                } catch (HttpException e) {
                    f64514c.mo3393c(e);
                    sVar.m4139c(true);
                    httpServletResponse.mo3963a(e.getStatus(), e.getReason());
                    if (au) {
                        if (this.f64519D != null) {
                            ServletRequestEvent servletRequestEvent2 = new ServletRequestEvent(this.f64528b, httpServletRequest);
                            int size3 = LazyList.size(this.f64519D);
                            while (true) {
                                int i3 = size3 - 1;
                                if (size3 <= 0) {
                                    break;
                                }
                                ((ServletRequestListener) LazyList.get(this.f64519D, i3)).mo4097a(servletRequestEvent2);
                                size3 = i3;
                            }
                        }
                        Object obj = this.f64520E;
                        if (obj != null) {
                            int size4 = LazyList.size(obj);
                            while (true) {
                                int i4 = size4 - 1;
                                if (size4 > 0) {
                                    sVar.m4143b((EventListener) LazyList.get(this.f64520E, i4));
                                    size4 = i4;
                                } else {
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
            if (DispatcherType.REQUEST.equals(A) && m4483d(str)) {
                throw new HttpException(404);
            }
            if (m4316P()) {
                m4314e(str, sVar, httpServletRequest, httpServletResponse);
            } else if (this.f64616k != null && this.f64616k == this.f64586f) {
                this.f64616k.mo3729c(str, sVar, httpServletRequest, httpServletResponse);
            } else if (this.f64586f != null) {
                this.f64586f.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
            }
            if (au) {
                if (this.f64519D != null) {
                    ServletRequestEvent servletRequestEvent3 = new ServletRequestEvent(this.f64528b, httpServletRequest);
                    int size5 = LazyList.size(this.f64519D);
                    while (true) {
                        int i5 = size5 - 1;
                        if (size5 <= 0) {
                            break;
                        }
                        ((ServletRequestListener) LazyList.get(this.f64519D, i5)).mo4097a(servletRequestEvent3);
                        size5 = i5;
                    }
                }
                Object obj2 = this.f64520E;
                if (obj2 != null) {
                    int size6 = LazyList.size(obj2);
                    while (true) {
                        int i6 = size6 - 1;
                        if (size6 > 0) {
                            sVar.m4143b((EventListener) LazyList.get(this.f64520E, i6));
                            size6 = i6;
                        } else {
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            if (au) {
                if (this.f64519D != null) {
                    ServletRequestEvent servletRequestEvent4 = new ServletRequestEvent(this.f64528b, httpServletRequest);
                    int size7 = LazyList.size(this.f64519D);
                    while (true) {
                        int i7 = size7 - 1;
                        if (size7 <= 0) {
                            break;
                        }
                        ((ServletRequestListener) LazyList.get(this.f64519D, i7)).mo4097a(servletRequestEvent4);
                        size7 = i7;
                    }
                }
                Object obj3 = this.f64520E;
                if (obj3 != null) {
                    int size8 = LazyList.size(obj3);
                    while (true) {
                        int i8 = size8 - 1;
                        if (size8 <= 0) {
                            break;
                        }
                        sVar.m4143b((EventListener) LazyList.get(this.f64520E, i8));
                        size8 = i8;
                    }
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public void m4510a(Runnable runnable) {
        Throwable th;
        Thread thread;
        C20757f fVar;
        ClassLoader classLoader = null;
        try {
            fVar = f64515d.get();
            try {
                f64515d.set(this.f64528b);
                if (this.f64532i != null) {
                    thread = Thread.currentThread();
                    try {
                        classLoader = thread.getContextClassLoader();
                        thread.setContextClassLoader(this.f64532i);
                    } catch (Throwable th2) {
                        th = th2;
                        f64515d.set(fVar);
                        if (classLoader != null) {
                            thread.setContextClassLoader(classLoader);
                        }
                        throw th;
                    }
                } else {
                    thread = null;
                }
                runnable.run();
                f64515d.set(fVar);
                if (classLoader != null) {
                    thread.setContextClassLoader(classLoader);
                }
            } catch (Throwable th3) {
                th = th3;
                thread = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fVar = null;
            thread = null;
        }
    }

    /* renamed from: d */
    public boolean m4483d(String str) {
        boolean z = false;
        if (str != null && this.f64523H != null) {
            while (str.startsWith("//")) {
                str = C20977w.m2921e(str);
            }
            int i = 0;
            while (!z) {
                String[] strArr = this.f64523H;
                if (i >= strArr.length) {
                    break;
                }
                i++;
                z = C20975u.m2972a(str, strArr[i]);
            }
        }
        return z;
    }

    /* renamed from: e */
    public void m4475e(String[] strArr) {
        if (strArr == null) {
            this.f64523H = null;
            return;
        }
        this.f64523H = new String[strArr.length];
        System.arraycopy(strArr, 0, this.f64523H, 0, strArr.length);
    }

    /* renamed from: x */
    public String[] m4450x() {
        String[] strArr = this.f64523H;
        if (strArr == null) {
            return null;
        }
        String[] strArr2 = new String[strArr.length];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        return strArr2;
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: b */
    public void mo3381b(String str) {
        m4493b(str, (Object) null);
        this.f64529e.mo3381b(str);
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: a */
    public void mo3384a(String str, Object obj) {
        m4493b(str, obj);
        this.f64529e.mo3384a(str, obj);
    }

    /* renamed from: a */
    public void m4499a(AbstractC20898c cVar) {
        this.f64529e.mo3378d();
        this.f64529e.m3380b(cVar);
        Enumeration<String> c = this.f64529e.mo3379c();
        while (c.hasMoreElements()) {
            String nextElement = c.nextElement();
            m4493b(nextElement, cVar.mo3385a(nextElement));
        }
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: d */
    public void mo3378d() {
        Enumeration<String> c = this.f64529e.mo3379c();
        while (c.hasMoreElements()) {
            m4493b(c.nextElement(), (Object) null);
        }
        this.f64529e.mo3378d();
    }

    /* renamed from: b */
    public void m4493b(String str, Object obj) {
        Map<String, Object> map = this.f64522G;
        if (map != null && map.containsKey(str)) {
            m4487c(str, obj);
        }
    }

    /* renamed from: c */
    public void m4487c(String str, Object obj) {
        mo4259X_().m4015b().m3476a((Object) this, this.f64522G.put(str, obj), obj, str, true);
    }

    /* renamed from: a */
    public void m4511a(ClassLoader classLoader) {
        this.f64532i = classLoader;
    }

    /* renamed from: e */
    public void m4478e(String str) {
        if (str == null || str.length() <= 1 || !str.endsWith("/")) {
            this.f64533l = str;
            if (mo4259X_() == null) {
                return;
            }
            if (mo4259X_().isStarting() || mo4259X_().isStarted()) {
                AbstractC20789k[] a = mo4259X_().mo4258a(C20758e.class);
                for (int i = 0; a != null && i < a.length; i++) {
                    ((C20758e) a[i]).m4414a();
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("ends with /");
    }

    /* renamed from: f */
    public void m4473f(String str) {
        this.f64534m = str;
    }

    /* renamed from: y */
    public AbstractC20925e m4449y() {
        AbstractC20925e eVar = this.f64535n;
        if (eVar == null) {
            return null;
        }
        return eVar;
    }

    /* renamed from: z */
    public String m4448z() {
        AbstractC20925e eVar = this.f64535n;
        if (eVar == null) {
            return null;
        }
        return eVar.toString();
    }

    /* renamed from: a */
    public void m4498a(AbstractC20925e eVar) {
        this.f64535n = eVar;
    }

    /* renamed from: g */
    public void m4469g(String str) {
        try {
            m4498a(m4460k(str));
        } catch (Exception e) {
            f64514c.mo3414a(e.toString(), new Object[0]);
            f64514c.mo3393c(e);
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: A */
    public boolean m4522A() {
        return this.f64516A;
    }

    /* renamed from: d */
    public void m4481d(boolean z) {
        this.f64516A = z;
    }

    /* renamed from: B */
    public C20560r m4521B() {
        if (this.f64536o == null) {
            this.f64536o = new C20560r();
        }
        return this.f64536o;
    }

    /* renamed from: a */
    public void m4504a(C20560r rVar) {
        this.f64536o = rVar;
    }

    /* renamed from: f */
    public void m4471f(String[] strArr) {
        this.f64538q = strArr;
    }

    /* renamed from: C */
    public String[] m4520C() {
        return this.f64538q;
    }

    /* renamed from: D */
    public C20761h m4519D() {
        return this.f64539r;
    }

    /* renamed from: a */
    public void m4501a(C20761h hVar) {
        if (hVar != null) {
            hVar.mo3754a(mo4259X_());
        }
        if (mo4259X_() != null) {
            mo4259X_().m4015b().m3476a((Object) this, (Object) this.f64539r, (Object) hVar, "errorHandler", true);
        }
        this.f64539r = hVar;
    }

    /* renamed from: E */
    public int m4518E() {
        return this.f64546y;
    }

    /* renamed from: a */
    public void m4512a(int i) {
        this.f64546y = i;
    }

    /* renamed from: F */
    public int m4517F() {
        return this.f64545x;
    }

    /* renamed from: b */
    public void m4494b(int i) {
        this.f64545x = i;
    }

    /* renamed from: G */
    public boolean m4516G() {
        return this.f64547z;
    }

    /* renamed from: e */
    public void m4476e(boolean z) {
        this.f64547z = z;
    }

    public String toString() {
        String name;
        String[] f = m4474f();
        StringBuilder sb = new StringBuilder();
        Package r2 = getClass().getPackage();
        if (!(r2 == null || (name = r2.getName()) == null || name.length() <= 0)) {
            for (String str : name.split("\\.")) {
                sb.append(str.charAt(0));
                sb.append('.');
            }
        }
        sb.append(getClass().getSimpleName());
        sb.append('{');
        sb.append(m4461k());
        sb.append(',');
        sb.append(m4449y());
        if (f != null && f.length > 0) {
            sb.append(',');
            sb.append(f[0]);
        }
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: h */
    public synchronized Class<?> m4466h(String str) throws ClassNotFoundException {
        if (str == null) {
            return null;
        }
        if (this.f64532i == null) {
            return C20958m.m3064a(getClass(), str);
        }
        return this.f64532i.loadClass(str);
    }

    /* renamed from: b */
    public void m4492b(String str, String str2) {
        if (this.f64537p == null) {
            this.f64537p = new HashMap();
        }
        this.f64537p.put(str, str2);
    }

    /* renamed from: i */
    public String m4464i(String str) {
        Map<String, String> map = this.f64537p;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: a */
    public String m4505a(Locale locale) {
        Map<String, String> map = this.f64537p;
        if (map == null) {
            return null;
        }
        String str = map.get(locale.toString());
        return str == null ? this.f64537p.get(locale.getLanguage()) : str;
    }

    /* renamed from: j */
    public AbstractC20925e m4462j(String str) throws MalformedURLException {
        if (str == null || !str.startsWith("/")) {
            throw new MalformedURLException(str);
        } else if (this.f64535n == null) {
            return null;
        } else {
            try {
                String d = C20977w.m2922d(str);
                AbstractC20925e a = this.f64535n.mo3329a(d);
                if (this.f64516A || a.mo3340k() == null) {
                    return a;
                }
                if (f64514c.mo3403b()) {
                    AbstractC20904e eVar = f64514c;
                    eVar.mo3394c("Aliased resource: " + a + "~=" + a.mo3340k(), new Object[0]);
                }
                Iterator<AbstractC20752a> it2 = this.f64524I.iterator();
                while (it2.hasNext()) {
                    AbstractC20752a next = it2.next();
                    if (next.mo4447a(d, a)) {
                        if (f64514c.mo3403b()) {
                            AbstractC20904e eVar2 = f64514c;
                            eVar2.mo3394c("Aliased resource: " + a + " approved by " + next, new Object[0]);
                        }
                        return a;
                    }
                }
                return null;
            } catch (Exception e) {
                f64514c.mo3390d(e);
                return null;
            }
        }
    }

    /* renamed from: a */
    public AbstractC20925e m4507a(URL url) throws IOException {
        return AbstractC20925e.m3353a(url);
    }

    /* renamed from: k */
    public AbstractC20925e m4460k(String str) throws IOException {
        return AbstractC20925e.m3345c(str);
    }

    /* renamed from: l */
    public Set<String> m4458l(String str) {
        try {
            String d = C20977w.m2922d(str);
            AbstractC20925e j = m4462j(d);
            if (j != null && j.mo3330a()) {
                if (!d.endsWith("/")) {
                    d = d + "/";
                }
                String[] i = j.mo3319i();
                if (i != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < i.length; i2++) {
                        hashSet.add(d + i[i2]);
                    }
                    return hashSet;
                }
            }
        } catch (Exception e) {
            f64514c.mo3390d(e);
        }
        return Collections.emptySet();
    }

    /* renamed from: m */
    private String m4457m(String str) {
        if (str == null) {
            return null;
        }
        return str.endsWith(".") ? str.substring(0, str.length() - 1) : str;
    }

    /* renamed from: a */
    public void m4503a(AbstractC20752a aVar) {
        this.f64524I.add(aVar);
    }

    /* renamed from: H */
    public List<AbstractC20752a> m4515H() {
        return this.f64524I;
    }

    /* renamed from: org.eclipse.jetty.server.handler.d$f */
    /* loaded from: classes.dex */
    public class C20757f implements ServletContext {

        /* renamed from: g */
        private static final String f64549g = "Unimplemented - use org.eclipse.jetty.servlet.ServletContextHandler";

        /* renamed from: c */
        protected int f64550c = 3;

        /* renamed from: d */
        protected int f64551d = 0;

        /* renamed from: e */
        protected boolean f64552e = true;

        /* renamed from: a */
        public void mo3826a(JspConfigDescriptor jspConfigDescriptor) {
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: b */
        public int mo4439b() {
            return 3;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: c */
        public int mo4436c() {
            return 0;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: g */
        public RequestDispatcher mo3818g(String str) {
            return null;
        }

        @Override // javax.servlet.ServletContext
        @Deprecated
        /* renamed from: h */
        public Servlet mo4426h(String str) throws ServletException {
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public C20757f() {
        }

        /* renamed from: s */
        public C20751d m4416s() {
            return C20751d.this;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: a */
        public ServletContext mo4443a(String str) {
            String str2;
            C20757f fVar = this;
            ArrayList arrayList = new ArrayList();
            AbstractC20789k[] a = C20751d.this.mo4259X_().mo4258a(C20751d.class);
            int length = a.length;
            int i = 0;
            String str3 = null;
            while (i < length) {
                AbstractC20789k kVar = a[i];
                if (kVar != null) {
                    C20751d dVar = (C20751d) kVar;
                    String k = dVar.m4461k();
                    if (str.equals(k) || ((str.startsWith(k) && str.charAt(k.length()) == '/') || "/".equals(k))) {
                        if (C20751d.this.m4474f() == null || C20751d.this.m4474f().length <= 0) {
                            if (str3 == null || k.length() > str3.length()) {
                                arrayList.clear();
                                str3 = k;
                            }
                            if (str3.equals(k)) {
                                arrayList.add(dVar);
                            }
                        } else if (dVar.m4474f() != null && dVar.m4474f().length > 0) {
                            String[] f = C20751d.this.m4474f();
                            int length2 = f.length;
                            String str4 = str3;
                            int i2 = 0;
                            while (i2 < length2) {
                                String str5 = f[i2];
                                String str6 = str4;
                                for (String str7 : dVar.m4474f()) {
                                    if (str5.equals(str7)) {
                                        if (str6 == null || k.length() > str6.length()) {
                                            arrayList.clear();
                                            str2 = k;
                                        } else {
                                            str2 = str6;
                                        }
                                        if (str2.equals(k)) {
                                            arrayList.add(dVar);
                                        }
                                        str6 = str2;
                                    }
                                }
                                i2++;
                                str4 = str6;
                            }
                            str3 = str4;
                        }
                    }
                }
                i++;
                fVar = this;
            }
            if (arrayList.size() > 0) {
                return ((C20751d) arrayList.get(0)).f64528b;
            }
            String str8 = null;
            for (AbstractC20789k kVar2 : a) {
                if (kVar2 != null) {
                    C20751d dVar2 = (C20751d) kVar2;
                    String k2 = dVar2.m4461k();
                    if (str.equals(k2) || ((str.startsWith(k2) && str.charAt(k2.length()) == '/') || "/".equals(k2))) {
                        if (str8 == null || k2.length() > str8.length()) {
                            arrayList.clear();
                            str8 = k2;
                        }
                        if (str8.equals(k2)) {
                            arrayList.add(dVar2);
                        }
                    }
                }
            }
            if (arrayList.size() > 0) {
                return ((C20751d) arrayList.get(0)).f64528b;
            }
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: b */
        public String mo4437b(String str) {
            AbstractC20592e a;
            if (C20751d.this.f64536o == null || (a = C20751d.this.f64536o.m5604a(str)) == null) {
                return null;
            }
            return a.toString();
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: f */
        public RequestDispatcher mo4429f(String str) {
            String str2;
            if (str == null || !str.startsWith("/")) {
                return null;
            }
            try {
                int indexOf = str.indexOf(63);
                if (indexOf > 0) {
                    str2 = str.substring(indexOf + 1);
                    str = str.substring(0, indexOf);
                } else {
                    str2 = null;
                }
                String d = C20977w.m2922d(C20977w.m2924b(str));
                if (d != null) {
                    return new C20786j(C20751d.this, C20977w.m2928a(mo4446a(), str), d, str2);
                }
            } catch (Exception e) {
                C20751d.f64514c.mo3390d(e);
            }
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: j */
        public String mo4422j(String str) {
            File e;
            if (str == null) {
                return null;
            }
            if (str.length() == 0) {
                str = "/";
            } else if (str.charAt(0) != '/') {
                str = "/" + str;
            }
            try {
                AbstractC20925e j = C20751d.this.m4462j(str);
                if (!(j == null || (e = j.mo3323e()) == null)) {
                    return e.getCanonicalPath();
                }
            } catch (Exception e2) {
                C20751d.f64514c.mo3390d(e2);
            }
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: d */
        public URL mo4433d(String str) throws MalformedURLException {
            AbstractC20925e j = C20751d.this.m4462j(str);
            if (j == null || !j.mo3330a()) {
                return null;
            }
            return j.mo3316p();
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: e */
        public InputStream mo4431e(String str) {
            try {
                URL d = mo4433d(str);
                if (d == null) {
                    return null;
                }
                return AbstractC20925e.m3353a(d).mo3322f();
            } catch (Exception e) {
                C20751d.f64514c.mo3390d(e);
                return null;
            }
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: c */
        public Set mo4435c(String str) {
            return C20751d.this.m4458l(str);
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: h */
        public String mo4427h() {
            return "jetty/" + C20810w.m4025a();
        }

        @Override // javax.servlet.ServletContext
        @Deprecated
        /* renamed from: g */
        public Enumeration mo4428g() {
            return Collections.enumeration(Collections.EMPTY_LIST);
        }

        @Override // javax.servlet.ServletContext
        @Deprecated
        /* renamed from: f */
        public Enumeration mo4430f() {
            return Collections.enumeration(Collections.EMPTY_LIST);
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: a */
        public void mo4444a(Exception exc, String str) {
            C20751d.this.f64543v.mo3415a(str, exc);
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: i */
        public void mo4424i(String str) {
            C20751d.this.f64543v.mo3400b(str, new Object[0]);
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: a */
        public void mo4441a(String str, Throwable th) {
            C20751d.this.f64543v.mo3415a(str, th);
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: k */
        public String mo4420k(String str) {
            return C20751d.this.m4488c(str);
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: i */
        public Enumeration mo4425i() {
            return C20751d.this.m4459l();
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: l */
        public synchronized Object mo4419l(String str) {
            Object a;
            a = C20751d.this.mo3385a(str);
            if (a == null && C20751d.this.f64530g != null) {
                a = C20751d.this.f64530g.mo3385a(str);
            }
            return a;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: j */
        public synchronized Enumeration mo4423j() {
            HashSet hashSet;
            hashSet = new HashSet();
            if (C20751d.this.f64530g != null) {
                Enumeration<String> c = C20751d.this.f64530g.mo3379c();
                while (c.hasMoreElements()) {
                    hashSet.add(c.nextElement());
                }
            }
            Enumeration<String> c2 = C20751d.this.f64529e.mo3379c();
            while (c2.hasMoreElements()) {
                hashSet.add(c2.nextElement());
            }
            return Collections.enumeration(hashSet);
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: a */
        public synchronized void mo4442a(String str, Object obj) {
            C20751d.this.m4493b(str, obj);
            Object a = C20751d.this.f64530g.mo3385a(str);
            if (obj == null) {
                C20751d.this.f64530g.mo3381b(str);
            } else {
                C20751d.this.f64530g.mo3384a(str, obj);
            }
            if (C20751d.this.f64518C != null) {
                ServletContextAttributeEvent servletContextAttributeEvent = new ServletContextAttributeEvent(C20751d.this.f64528b, str, a == null ? obj : a);
                for (int i = 0; i < LazyList.size(C20751d.this.f64518C); i++) {
                    ServletContextAttributeListener servletContextAttributeListener = (ServletContextAttributeListener) LazyList.get(C20751d.this.f64518C, i);
                    if (a == null) {
                        servletContextAttributeListener.m14977a(servletContextAttributeEvent);
                    } else if (obj == null) {
                        servletContextAttributeListener.m14976b(servletContextAttributeEvent);
                    } else {
                        servletContextAttributeListener.m14975c(servletContextAttributeEvent);
                    }
                }
            }
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: m */
        public synchronized void mo4418m(String str) {
            C20751d.this.m4493b(str, (Object) null);
            if (C20751d.this.f64530g == null) {
                C20751d.this.f64529e.mo3381b(str);
                return;
            }
            Object a = C20751d.this.f64530g.mo3385a(str);
            C20751d.this.f64530g.mo3381b(str);
            if (!(a == null || C20751d.this.f64518C == null)) {
                ServletContextAttributeEvent servletContextAttributeEvent = new ServletContextAttributeEvent(C20751d.this.f64528b, str, a);
                for (int i = 0; i < LazyList.size(C20751d.this.f64518C); i++) {
                    ((ServletContextAttributeListener) LazyList.get(C20751d.this.f64518C, i)).m14976b(servletContextAttributeEvent);
                }
            }
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: k */
        public String mo4421k() {
            String o = C20751d.this.m4455o();
            return o == null ? C20751d.this.m4461k() : o;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: a */
        public String mo4446a() {
            return (C20751d.this.f64533l == null || !C20751d.this.f64533l.equals("/")) ? C20751d.this.f64533l : "";
        }

        public String toString() {
            return "ServletContext@" + C20751d.this.toString();
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: a */
        public boolean mo3831a(String str, String str2) {
            if (C20751d.this.m4488c(str) != null) {
                return false;
            }
            C20751d.this.m4456n().put(str, str2);
            return true;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: b */
        public FilterRegistration.Dynamic mo3823b(String str, Class<? extends Filter> cls) {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: a */
        public FilterRegistration.Dynamic mo3830a(String str, Filter filter) {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: c */
        public FilterRegistration.Dynamic mo3820c(String str, String str2) {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: a */
        public ServletRegistration.Dynamic mo3832a(String str, Class<? extends Servlet> cls) {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: a */
        public ServletRegistration.Dynamic mo3829a(String str, Servlet servlet) {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: b */
        public ServletRegistration.Dynamic mo3822b(String str, String str2) {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: b */
        public <T extends Filter> T mo3824b(Class<T> cls) throws ServletException {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: a */
        public <T extends Servlet> T mo3833a(Class<T> cls) throws ServletException {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: o */
        public Set<SessionTrackingMode> mo3813o() {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: p */
        public Set<SessionTrackingMode> mo3811p() {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: o */
        public FilterRegistration mo3812o(String str) {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: m */
        public Map<String, ? extends FilterRegistration> mo3816m() {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: n */
        public ServletRegistration mo3814n(String str) {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: l */
        public Map<String, ? extends ServletRegistration> mo3817l() {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: n */
        public SessionCookieConfig mo3815n() {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: a */
        public void mo3827a(Set<SessionTrackingMode> set) {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // javax.servlet.ServletContext
        /* renamed from: p */
        public void mo3810p(String str) {
            if (this.f64552e) {
                try {
                    mo3821c((Class<? extends EventListener>) (C20751d.this.f64532i == null ? C20958m.m3064a(C20751d.class, str) : C20751d.this.f64532i.loadClass(str)));
                } catch (ClassNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: a */
        public <T extends EventListener> void mo3828a(T t) {
            if (this.f64552e) {
                C20751d.this.m4506a((EventListener) t);
                C20751d.this.mo3840b((EventListener) t);
                return;
            }
            throw new UnsupportedOperationException();
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: c */
        public void mo3821c(Class<? extends EventListener> cls) {
            if (this.f64552e) {
                try {
                    EventListener d = mo3819d((Class<EventListener>) cls);
                    C20751d.this.m4506a(d);
                    C20751d.this.mo3840b(d);
                } catch (ServletException e) {
                    throw new IllegalArgumentException(e);
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: d */
        public <T extends EventListener> T mo3819d(Class<T> cls) throws ServletException {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new ServletException(e);
            } catch (InstantiationException e2) {
                throw new ServletException(e2);
            }
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: r */
        public ClassLoader mo4417r() {
            AccessController.checkPermission(new RuntimePermission("getClassLoader"));
            return C20751d.this.f64532i;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: d */
        public int mo4434d() {
            return this.f64550c;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: e */
        public int mo4432e() {
            return this.f64551d;
        }

        /* renamed from: a */
        public void m4445a(int i) {
            this.f64550c = i;
        }

        /* renamed from: b */
        public void m4438b(int i) {
            this.f64551d = i;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: q */
        public JspConfigDescriptor mo3809q() {
            C20751d.f64514c.mo3414a(f64549g, new Object[0]);
            return null;
        }

        @Override // javax.servlet.ServletContext
        /* renamed from: a */
        public void mo3825a(String... strArr) {
            if (!C20751d.this.isStarting()) {
                throw new IllegalStateException();
            } else if (!this.f64552e) {
                throw new UnsupportedOperationException();
            }
        }

        /* renamed from: a */
        public void m4440a(boolean z) {
            this.f64552e = z;
        }

        /* renamed from: t */
        public boolean m4415t() {
            return this.f64552e;
        }
    }

    /* renamed from: org.eclipse.jetty.server.handler.d$e */
    /* loaded from: classes.dex */
    private static class C20756e implements AbstractC20893e {

        /* renamed from: a */
        final ClassLoader f64548a;

        C20756e(ClassLoader classLoader) {
            this.f64548a = classLoader;
        }

        @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
        /* renamed from: m */
        public String mo3150m() {
            return C20886b.m3490a((AbstractC20893e) this);
        }

        @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
        /* renamed from: a */
        public void mo3151a(Appendable appendable, String str) throws IOException {
            Object parent;
            appendable.append(String.valueOf(this.f64548a)).append("\n");
            ClassLoader classLoader = this.f64548a;
            if (classLoader != null && (parent = classLoader.getParent()) != null) {
                if (!(parent instanceof AbstractC20893e)) {
                    parent = new C20756e((ClassLoader) parent);
                }
                ClassLoader classLoader2 = this.f64548a;
                if (classLoader2 instanceof URLClassLoader) {
                    C20886b.m3493a(appendable, str, C20976v.m2934a(((URLClassLoader) classLoader2).getURLs()), Collections.singleton(parent));
                } else {
                    C20886b.m3493a(appendable, str, Collections.singleton(parent));
                }
            }
        }
    }

    /* renamed from: org.eclipse.jetty.server.handler.d$d */
    /* loaded from: classes.dex */
    public static class C20755d implements AbstractC20752a {
        @Override // org.eclipse.jetty.server.handler.C20751d.AbstractC20752a
        /* renamed from: a */
        public boolean mo4447a(String str, AbstractC20925e eVar) {
            int lastIndexOf = str.lastIndexOf(46);
            if (lastIndexOf < 0) {
                return false;
            }
            return eVar.toString().endsWith(str.substring(lastIndexOf));
        }
    }

    /* renamed from: org.eclipse.jetty.server.handler.d$c */
    /* loaded from: classes.dex */
    public static class C20754c implements AbstractC20752a {
        @Override // org.eclipse.jetty.server.handler.C20751d.AbstractC20752a
        /* renamed from: a */
        public boolean mo4447a(String str, AbstractC20925e eVar) {
            int lastIndexOf = str.lastIndexOf(47);
            if (lastIndexOf < 0 || lastIndexOf == str.length() - 1) {
                return false;
            }
            return eVar.toString().endsWith(str.substring(lastIndexOf));
        }
    }

    /* renamed from: org.eclipse.jetty.server.handler.d$b */
    /* loaded from: classes.dex */
    public static class C20753b implements AbstractC20752a {
        @Override // org.eclipse.jetty.server.handler.C20751d.AbstractC20752a
        /* renamed from: a */
        public boolean mo4447a(String str, AbstractC20925e eVar) {
            int lastIndexOf = str.lastIndexOf(47);
            if (lastIndexOf < 0 || eVar.mo3330a()) {
                return false;
            }
            return eVar.mo3340k().toString().endsWith(str.substring(lastIndexOf));
        }
    }
}
