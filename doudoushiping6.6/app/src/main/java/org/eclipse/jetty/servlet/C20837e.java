package org.eclipse.jetty.servlet;

import com.amazonaws.services.p092s3.internal.Constants;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import javax.servlet.DispatcherType;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletSecurityElement;
import javax.servlet.UnavailableException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.continuation.ContinuationThrowable;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.p561io.EofException;
import org.eclipse.jetty.p561io.RuntimeIOException;
import org.eclipse.jetty.security.AbstractC20642k;
import org.eclipse.jetty.security.AbstractC20652r;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.server.C20812x;
import org.eclipse.jetty.server.C20813y;
import org.eclipse.jetty.server.handler.AbstractC20780s;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.servlet.Holder;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiException;
import org.eclipse.jetty.util.MultiMap;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.servlet.e */
/* loaded from: classes.dex */
public class C20837e extends AbstractC20780s {

    /* renamed from: a */
    public static final String f64909a = "default";

    /* renamed from: d */
    private static final AbstractC20904e f64910d = C20902d.m3444a(C20837e.class);

    /* renamed from: e */
    private C20831d f64913e;

    /* renamed from: g */
    private C20751d.C20757f f64914g;

    /* renamed from: i */
    private C20829c[] f64916i;

    /* renamed from: q */
    private AbstractC20642k f64922q;

    /* renamed from: s */
    private C20844g[] f64924s;

    /* renamed from: u */
    private List<C20829c> f64926u;

    /* renamed from: v */
    private MultiMap<String> f64927v;

    /* renamed from: x */
    private PathMap f64929x;

    /* renamed from: h */
    private C20824b[] f64915h = new C20824b[0];

    /* renamed from: l */
    private int f64917l = -1;

    /* renamed from: m */
    private int f64918m = -1;

    /* renamed from: n */
    private boolean f64919n = true;

    /* renamed from: o */
    private int f64920o = 512;

    /* renamed from: p */
    private boolean f64921p = false;

    /* renamed from: r */
    private C20840f[] f64923r = new C20840f[0];

    /* renamed from: t */
    private final Map<String, C20824b> f64925t = new HashMap();

    /* renamed from: w */
    private final Map<String, C20840f> f64928w = new HashMap();

    /* renamed from: b */
    protected final ConcurrentMap<String, FilterChain>[] f64911b = new ConcurrentMap[31];

    /* renamed from: c */
    protected final Queue<String>[] f64912c = new Queue[31];

    /* renamed from: b */
    public Object m3738b() {
        return null;
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3754a(C20810w wVar) {
        C20810w X_ = mo4259X_();
        if (!(X_ == null || X_ == wVar)) {
            mo4259X_().m4015b().m3473a((Object) this, (Object[]) this.f64915h, (Object[]) null, "filter", true);
            mo4259X_().m4015b().m3473a((Object) this, (Object[]) this.f64916i, (Object[]) null, "filterMapping", true);
            mo4259X_().m4015b().m3473a((Object) this, (Object[]) this.f64923r, (Object[]) null, "servlet", true);
            mo4259X_().m4015b().m3473a((Object) this, (Object[]) this.f64924s, (Object[]) null, "servletMapping", true);
        }
        super.mo3754a(wVar);
        if (wVar != null && X_ != wVar) {
            wVar.m4015b().m3473a((Object) this, (Object[]) null, (Object[]) this.f64915h, "filter", true);
            wVar.m4015b().m3473a((Object) this, (Object[]) null, (Object[]) this.f64916i, "filterMapping", true);
            wVar.m4015b().m3473a((Object) this, (Object[]) null, (Object[]) this.f64923r, "servlet", true);
            wVar.m4015b().m3473a((Object) this, (Object[]) null, (Object[]) this.f64924s, "servletMapping", true);
        }
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20780s, org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    protected synchronized void doStart() throws Exception {
        AbstractC20652r rVar;
        this.f64914g = C20751d.m4513a();
        this.f64913e = (C20831d) (this.f64914g == null ? null : this.f64914g.m4416s());
        if (!(this.f64913e == null || (rVar = (AbstractC20652r) this.f64913e.mo4257b((Class<AbstractC20789k>) AbstractC20652r.class)) == null)) {
            this.f64922q = rVar.mo5187e();
        }
        m3719l();
        m3718n();
        if (this.f64919n) {
            this.f64911b[1] = new ConcurrentHashMap();
            this.f64911b[2] = new ConcurrentHashMap();
            this.f64911b[4] = new ConcurrentHashMap();
            this.f64911b[8] = new ConcurrentHashMap();
            this.f64911b[16] = new ConcurrentHashMap();
            this.f64912c[1] = new ConcurrentLinkedQueue();
            this.f64912c[2] = new ConcurrentLinkedQueue();
            this.f64912c[4] = new ConcurrentLinkedQueue();
            this.f64912c[8] = new ConcurrentLinkedQueue();
            this.f64912c[16] = new ConcurrentLinkedQueue();
        }
        super.doStart();
        if (this.f64913e == null || !(this.f64913e instanceof C20831d)) {
            m3721j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00af A[Catch: all -> 0x012f, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0013, B:8:0x001a, B:10:0x0023, B:11:0x002a, B:13:0x0036, B:14:0x0047, B:16:0x004d, B:18:0x0065, B:19:0x0069, B:21:0x0072, B:23:0x008f, B:26:0x0095, B:28:0x009c, B:30:0x00af, B:33:0x00b6, B:35:0x00bf, B:36:0x00c6, B:38:0x00d2, B:39:0x00e3, B:41:0x00e9, B:43:0x0101, B:44:0x0105, B:46:0x010e), top: B:55:0x0001, inners: #0, #1 }] */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected synchronized void doStop() throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.servlet.C20837e.doStop():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC20642k m3768a() {
        return this.f64922q;
    }

    /* renamed from: c */
    public C20829c[] m3731c() {
        return this.f64916i;
    }

    /* renamed from: d */
    public C20824b[] m3728d() {
        return this.f64915h;
    }

    /* renamed from: a */
    public PathMap.C20526a m3763a(String str) {
        PathMap pathMap = this.f64929x;
        if (pathMap == null) {
            return null;
        }
        return pathMap.getMatch(str);
    }

    /* renamed from: e */
    public ServletContext m3726e() {
        return this.f64914g;
    }

    /* renamed from: f */
    public C20844g[] m3725f() {
        return this.f64924s;
    }

    /* renamed from: b */
    public C20844g m3737b(String str) {
        C20844g[] gVarArr = this.f64924s;
        if (gVarArr == null) {
            return null;
        }
        C20844g gVar = null;
        for (C20844g gVar2 : gVarArr) {
            String[] a = gVar2.m3661a();
            if (a != null) {
                C20844g gVar3 = gVar;
                for (String str2 : a) {
                    if (str.equals(str2)) {
                        gVar3 = gVar2;
                    }
                }
                gVar = gVar3;
            }
        }
        return gVar;
    }

    /* renamed from: g */
    public C20840f[] m3724g() {
        return this.f64923r;
    }

    /* renamed from: c */
    public C20840f m3730c(String str) {
        return this.f64928w.get(str);
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20780s
    /* renamed from: b */
    public void mo3735b(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        AbstractC20671ac.AbstractC20673a aVar;
        String O = sVar.mo3908O();
        String F = sVar.mo3909F();
        DispatcherType A = sVar.mo4195A();
        AbstractC20671ac.AbstractC20673a aVar2 = null;
        if (str.startsWith("/")) {
            PathMap.C20526a a = m3763a(str);
            if (a != null) {
                aVar = (C20840f) a.getValue();
                String str2 = (String) a.getKey();
                String a2 = a.m5804a() != null ? a.m5804a() : PathMap.pathMatch(str2, str);
                String pathInfo = PathMap.pathInfo(str2, str);
                if (DispatcherType.INCLUDE.equals(A)) {
                    sVar.mo4182a(RequestDispatcher.f59334i, (Object) a2);
                    sVar.mo4182a(RequestDispatcher.f59333h, (Object) pathInfo);
                } else {
                    sVar.m4193B(a2);
                    sVar.m4114r(pathInfo);
                }
            } else {
                aVar = aVar2;
            }
        } else {
            aVar = (C20840f) this.f64928w.get(str);
        }
        if (f64910d.mo3403b()) {
            f64910d.mo3394c("servlet {}|{}|{} -> {}", sVar.mo3987H(), sVar.mo3908O(), sVar.mo3909F(), aVar);
        }
        try {
            aVar2 = sVar.m4151aq();
            sVar.m4174a(aVar);
            if (m4316P()) {
                m4315d(str, sVar, httpServletRequest, httpServletResponse);
            } else if (this.f64616k != null) {
                this.f64616k.mo3735b(str, sVar, httpServletRequest, httpServletResponse);
            } else if (this.f64615j != null) {
                this.f64615j.mo3729c(str, sVar, httpServletRequest, httpServletResponse);
            } else {
                mo3729c(str, sVar, httpServletRequest, httpServletResponse);
            }
        } finally {
            if (aVar2 != null) {
                sVar.m4174a(aVar2);
            }
            if (!DispatcherType.INCLUDE.equals(A)) {
                sVar.m4193B(O);
                sVar.m4114r(F);
            }
        }
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20780s
    /* renamed from: c */
    public void mo3729c(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        C20829c[] cVarArr;
        C20829c[] cVarArr2;
        DispatcherType A = sVar.mo4195A();
        C20840f fVar = (C20840f) sVar.m4151aq();
        FilterChain filterChain = null;
        if (str.startsWith("/")) {
            if (!(fVar == null || (cVarArr2 = this.f64916i) == null || cVarArr2.length <= 0)) {
                filterChain = m3755a(sVar, str, fVar);
            }
        } else if (!(fVar == null || (cVarArr = this.f64916i) == null || cVarArr.length <= 0)) {
            filterChain = m3755a(sVar, (String) null, fVar);
        }
        f64910d.mo3394c("chain={}", filterChain);
        try {
            try {
                try {
                    if (fVar != null) {
                        ServletRequest S_ = httpServletRequest instanceof C20812x ? ((C20812x) httpServletRequest).m14957S_() : httpServletRequest;
                        ServletResponse k = httpServletResponse instanceof C20813y ? ((C20813y) httpServletResponse).m14950k() : httpServletResponse;
                        if (filterChain != null) {
                            filterChain.mo3714a(S_, k);
                        } else {
                            fVar.m3700a(sVar, S_, k);
                        }
                    } else if (m4366J() == null) {
                        m3756a(httpServletRequest, httpServletResponse);
                    } else {
                        m4314e(str, sVar, httpServletRequest, httpServletResponse);
                    }
                } catch (RuntimeIOException e) {
                    throw e;
                } catch (Exception e2) {
                    e = e2;
                    if (!DispatcherType.REQUEST.equals(A) && !DispatcherType.ASYNC.equals(A)) {
                        if (e instanceof IOException) {
                            throw ((IOException) e);
                        } else if (e instanceof RuntimeException) {
                            throw ((RuntimeException) e);
                        } else if (e instanceof ServletException) {
                            throw ((ServletException) e);
                        }
                    }
                    if (e instanceof UnavailableException) {
                        f64910d.mo3393c(e);
                    } else if (e instanceof ServletException) {
                        f64910d.mo3407a(e);
                        Throwable rootCause = ((ServletException) e).getRootCause();
                        if (rootCause != null) {
                            e = rootCause;
                        }
                    }
                    if (e instanceof HttpException) {
                        throw ((HttpException) e);
                    } else if (e instanceof RuntimeIOException) {
                        throw ((RuntimeIOException) e);
                    } else if (!(e instanceof EofException)) {
                        if (f64910d.mo3403b()) {
                            f64910d.mo3415a(httpServletRequest.mo3982M(), e);
                            f64910d.mo3394c(httpServletRequest.toString(), new Object[0]);
                        } else {
                            if (!(e instanceof IOException) && !(e instanceof UnavailableException)) {
                                f64910d.mo3415a(httpServletRequest.mo3982M(), e);
                            }
                            f64910d.mo3395c(httpServletRequest.mo3982M(), e);
                        }
                        if (!httpServletResponse.mo4040h()) {
                            httpServletRequest.mo4182a(RequestDispatcher.f59337l, e.getClass());
                            httpServletRequest.mo4182a(RequestDispatcher.f59336k, e);
                            if (!(e instanceof UnavailableException)) {
                                httpServletResponse.mo3954c(500);
                            } else if (((UnavailableException) e).isPermanent()) {
                                httpServletResponse.mo3954c(404);
                            } else {
                                httpServletResponse.mo3954c(503);
                            }
                        } else {
                            AbstractC20904e eVar = f64910d;
                            eVar.mo3394c("Response already committed for handling " + e, new Object[0]);
                        }
                        if (fVar == null) {
                        }
                    } else {
                        throw ((EofException) e);
                    }
                }
            } catch (ContinuationThrowable e3) {
                throw e3;
            } catch (Error e4) {
                if (!DispatcherType.REQUEST.equals(A) && !DispatcherType.ASYNC.equals(A)) {
                    throw e4;
                }
                AbstractC20904e eVar2 = f64910d;
                eVar2.mo3415a("Error for " + httpServletRequest.mo3982M(), e4);
                if (f64910d.mo3403b()) {
                    f64910d.mo3394c(httpServletRequest.toString(), new Object[0]);
                }
                if (!httpServletResponse.mo4040h()) {
                    httpServletRequest.mo4182a(RequestDispatcher.f59337l, e4.getClass());
                    httpServletRequest.mo4182a(RequestDispatcher.f59336k, e4);
                    httpServletResponse.mo3954c(500);
                } else {
                    f64910d.mo3395c("Response already committed for handling ", e4);
                }
                if (fVar == null) {
                }
            } catch (EofException e5) {
                throw e5;
            }
        } finally {
            if (fVar != null) {
                sVar.m4139c(true);
            }
        }
    }

    /* renamed from: a */
    private FilterChain m3755a(C20801s sVar, String str, C20840f fVar) {
        Object obj;
        MultiMap<String> multiMap;
        ConcurrentMap<String, FilterChain>[] concurrentMapArr;
        FilterChain filterChain;
        String b = str == null ? fVar.m3925b() : str;
        int a = C20829c.m3875a(sVar.mo4195A());
        if (!(!this.f64919n || (concurrentMapArr = this.f64911b) == null || (filterChain = concurrentMapArr[a].get(b)) == null)) {
            return filterChain;
        }
        C20838a aVar = null;
        if (str == null || this.f64926u == null) {
            obj = null;
        } else {
            obj = null;
            for (int i = 0; i < this.f64926u.size(); i++) {
                C20829c cVar = this.f64926u.get(i);
                if (cVar.m3877a(str, a)) {
                    obj = LazyList.add(obj, cVar.m3872b());
                }
            }
        }
        if (fVar != null && (multiMap = this.f64927v) != null && multiMap.size() > 0 && this.f64927v.size() > 0) {
            Object obj2 = this.f64927v.get(fVar.m3925b());
            for (int i2 = 0; i2 < LazyList.size(obj2); i2++) {
                C20829c cVar2 = (C20829c) LazyList.get(obj2, i2);
                if (cVar2.m3879a(a)) {
                    obj = LazyList.add(obj, cVar2.m3872b());
                }
            }
            Object obj3 = this.f64927v.get("*");
            for (int i3 = 0; i3 < LazyList.size(obj3); i3++) {
                C20829c cVar3 = (C20829c) LazyList.get(obj3, i3);
                if (cVar3.m3879a(a)) {
                    obj = LazyList.add(obj, cVar3.m3872b());
                }
            }
        }
        if (obj == null) {
            return null;
        }
        if (this.f64919n) {
            if (LazyList.size(obj) > 0) {
                aVar = new C20838a(obj, fVar);
            }
            ConcurrentMap<String, FilterChain> concurrentMap = this.f64911b[a];
            Queue<String> queue = this.f64912c[a];
            while (true) {
                if (this.f64920o <= 0 || concurrentMap.size() < this.f64920o) {
                    break;
                }
                String poll = queue.poll();
                if (poll == null) {
                    concurrentMap.clear();
                    break;
                }
                concurrentMap.remove(poll);
            }
            concurrentMap.put(b, aVar);
            queue.add(b);
            return aVar;
        } else if (LazyList.size(obj) > 0) {
            return new C20839b(sVar, obj, fVar);
        } else {
            return null;
        }
    }

    /* renamed from: t */
    private void m3715t() {
        Queue<String>[] queueArr = this.f64912c;
        if (queueArr[1] != null) {
            queueArr[1].clear();
            this.f64912c[2].clear();
            this.f64912c[4].clear();
            this.f64912c[8].clear();
            this.f64912c[16].clear();
            this.f64911b[1].clear();
            this.f64911b[2].clear();
            this.f64911b[4].clear();
            this.f64911b[8].clear();
            this.f64911b[16].clear();
        }
    }

    /* renamed from: h */
    public boolean m3723h() {
        C20840f[] g;
        if (!isStarted()) {
            return false;
        }
        for (C20840f fVar : m3724g()) {
            if (!(fVar == null || fVar.m3680y())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m3743a(boolean z) {
        this.f64921p = z;
    }

    /* renamed from: i */
    public boolean m3722i() {
        return this.f64921p;
    }

    /* renamed from: j */
    public void m3721j() throws Exception {
        MultiException multiException = new MultiException();
        if (this.f64915h != null) {
            int i = 0;
            while (true) {
                C20824b[] bVarArr = this.f64915h;
                if (i >= bVarArr.length) {
                    break;
                }
                bVarArr[i].start();
                i++;
            }
        }
        C20840f[] fVarArr = this.f64923r;
        if (fVarArr != null) {
            C20840f[] fVarArr2 = (C20840f[]) fVarArr.clone();
            Arrays.sort(fVarArr2);
            for (int i2 = 0; i2 < fVarArr2.length; i2++) {
                try {
                } catch (Throwable th) {
                    f64910d.mo3395c(C20902d.f65082a, th);
                    multiException.add(th);
                }
                if (fVarArr2[i2].m3919f() == null && fVarArr2[i2].m3685t() != null) {
                    C20840f fVar = (C20840f) this.f64929x.match(fVarArr2[i2].m3685t());
                    if (!(fVar == null || fVar.m3919f() == null)) {
                        fVarArr2[i2].m3924b(fVar.m3919f());
                    }
                    multiException.add(new IllegalStateException("No forced path servlet for " + fVarArr2[i2].m3685t()));
                }
                fVarArr2[i2].start();
            }
            multiException.ifExceptionThrow();
        }
    }

    /* renamed from: k */
    public boolean m3720k() {
        return this.f64919n;
    }

    /* renamed from: a */
    public C20840f m3753a(Holder.Source source) {
        return new C20840f(source);
    }

    /* renamed from: a */
    public C20840f m3762a(String str, String str2) {
        C20840f a = m3753a(Holder.Source.EMBEDDED);
        a.m3921d(str + C16737c.f52603s + LazyList.size(this.f64923r));
        a.m3924b(str);
        m3745a(a, str2);
        return a;
    }

    /* renamed from: a */
    public C20840f m3766a(Class<? extends Servlet> cls, String str) {
        C20840f a = m3753a(Holder.Source.EMBEDDED);
        a.m3931a((Class) cls);
        m3745a(a, str);
        return a;
    }

    /* renamed from: a */
    public void m3745a(C20840f fVar, String str) {
        C20840f[] g = m3724g();
        if (g != null) {
            g = (C20840f[]) g.clone();
        }
        try {
            m3740a((C20840f[]) LazyList.addToArray(g, fVar, C20840f.class));
            C20844g gVar = new C20844g();
            gVar.m3655b(fVar.m3925b());
            gVar.m3659a(str);
            m3739a((C20844g[]) LazyList.addToArray(m3725f(), gVar, C20844g.class));
        } catch (Exception e) {
            m3740a(g);
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public void m3746a(C20840f fVar) {
        m3740a((C20840f[]) LazyList.addToArray(m3724g(), fVar, C20840f.class));
    }

    /* renamed from: a */
    public void m3744a(C20844g gVar) {
        m3739a((C20844g[]) LazyList.addToArray(m3725f(), gVar, C20844g.class));
    }

    /* renamed from: a */
    public Set<String> m3757a(ServletRegistration.Dynamic dynamic, ServletSecurityElement servletSecurityElement) {
        C20831d dVar = this.f64913e;
        if (dVar != null) {
            return dVar.m3848a(dynamic, servletSecurityElement);
        }
        return Collections.emptySet();
    }

    /* renamed from: b */
    public C20824b m3734b(Holder.Source source) {
        return new C20824b(source);
    }

    /* renamed from: d */
    public C20824b m3727d(String str) {
        return this.f64925t.get(str);
    }

    /* renamed from: a */
    public C20824b m3764a(Class<? extends Filter> cls, String str, EnumSet<DispatcherType> enumSet) {
        C20824b b = m3734b(Holder.Source.EMBEDDED);
        b.m3931a((Class) cls);
        m3750a(b, str, enumSet);
        return b;
    }

    /* renamed from: a */
    public C20824b m3760a(String str, String str2, EnumSet<DispatcherType> enumSet) {
        C20824b b = m3734b(Holder.Source.EMBEDDED);
        b.m3921d(str + C16737c.f52603s + this.f64915h.length);
        b.m3924b(str);
        m3750a(b, str2, enumSet);
        return b;
    }

    /* renamed from: a */
    public void m3750a(C20824b bVar, String str, EnumSet<DispatcherType> enumSet) {
        C20824b[] d = m3728d();
        if (d != null) {
            d = (C20824b[]) d.clone();
        }
        try {
            m3742a((C20824b[]) LazyList.addToArray(d, bVar, C20824b.class));
            C20829c cVar = new C20829c();
            cVar.m3870b(bVar.m3925b());
            cVar.m3867c(str);
            cVar.m3876a(enumSet);
            m3748a(cVar);
        } catch (Error e) {
            m3742a(d);
            throw e;
        } catch (RuntimeException e2) {
            m3742a(d);
            throw e2;
        }
    }

    /* renamed from: a */
    public C20824b m3765a(Class<? extends Filter> cls, String str, int i) {
        C20824b b = m3734b(Holder.Source.EMBEDDED);
        b.m3931a((Class) cls);
        m3751a(b, str, i);
        return b;
    }

    /* renamed from: a */
    public C20824b m3761a(String str, String str2, int i) {
        C20824b b = m3734b(Holder.Source.EMBEDDED);
        b.m3921d(str + C16737c.f52603s + this.f64915h.length);
        b.m3924b(str);
        m3751a(b, str2, i);
        return b;
    }

    /* renamed from: a */
    public void m3751a(C20824b bVar, String str, int i) {
        C20824b[] d = m3728d();
        if (d != null) {
            d = (C20824b[]) d.clone();
        }
        try {
            m3742a((C20824b[]) LazyList.addToArray(d, bVar, C20824b.class));
            C20829c cVar = new C20829c();
            cVar.m3870b(bVar.m3925b());
            cVar.m3867c(str);
            cVar.m3871b(i);
            m3748a(cVar);
        } catch (Error e) {
            m3742a(d);
            throw e;
        } catch (RuntimeException e2) {
            m3742a(d);
            throw e2;
        }
    }

    /* renamed from: b */
    public C20824b m3736b(String str, String str2, EnumSet<DispatcherType> enumSet) {
        return m3760a(str, str2, enumSet);
    }

    /* renamed from: a */
    public void m3749a(C20824b bVar, C20829c cVar) {
        if (bVar != null) {
            m3742a((C20824b[]) LazyList.addToArray(m3728d(), bVar, C20824b.class));
        }
        if (cVar != null) {
            m3748a(cVar);
        }
    }

    /* renamed from: a */
    public void m3752a(C20824b bVar) {
        if (bVar != null) {
            m3742a((C20824b[]) LazyList.addToArray(m3728d(), bVar, C20824b.class));
        }
    }

    /* renamed from: a */
    public void m3748a(C20829c cVar) {
        if (cVar != null) {
            Holder.Source d = cVar.m3872b() == null ? null : cVar.m3872b().m3922d();
            C20829c[] c = m3731c();
            if (c == null || c.length == 0) {
                m3741a(m3747a(cVar, 0, false));
                if (d != null && d == Holder.Source.JAVAX_API) {
                    this.f64918m = 0;
                }
            } else if (d == null || Holder.Source.JAVAX_API != d) {
                int i = this.f64918m;
                if (i < 0) {
                    m3741a(m3747a(cVar, c.length - 1, false));
                    return;
                }
                C20829c[] a = m3747a(cVar, i, true);
                this.f64918m++;
                m3741a(a);
            } else {
                m3741a(m3747a(cVar, c.length - 1, false));
                if (this.f64918m < 0) {
                    this.f64918m = m3731c().length - 1;
                }
            }
        }
    }

    /* renamed from: b */
    public void m3733b(C20829c cVar) {
        if (cVar != null) {
            Holder.Source d = cVar.m3872b().m3922d();
            C20829c[] c = m3731c();
            if (c == null || c.length == 0) {
                m3741a(m3747a(cVar, 0, false));
                if (d != null && Holder.Source.JAVAX_API == d) {
                    this.f64917l = 0;
                    return;
                }
                return;
            }
            if (d == null || Holder.Source.JAVAX_API != d) {
                m3741a(m3747a(cVar, 0, true));
            } else {
                int i = this.f64917l;
                if (i < 0) {
                    this.f64917l = 0;
                    m3741a(m3747a(cVar, 0, true));
                } else {
                    C20829c[] a = m3747a(cVar, i, false);
                    this.f64917l++;
                    m3741a(a);
                }
            }
            int i2 = this.f64918m;
            if (i2 >= 0) {
                this.f64918m = i2 + 1;
            }
        }
    }

    /* renamed from: a */
    protected C20829c[] m3747a(C20829c cVar, int i, boolean z) {
        if (i >= 0) {
            C20829c[] c = m3731c();
            if (c == null || c.length == 0) {
                return new C20829c[]{cVar};
            }
            C20829c[] cVarArr = new C20829c[c.length + 1];
            if (z) {
                System.arraycopy(c, 0, cVarArr, 0, i);
                cVarArr[i] = cVar;
                System.arraycopy(c, i, cVarArr, i + 1, c.length - i);
            } else {
                int i2 = i + 1;
                System.arraycopy(c, 0, cVarArr, 0, i2);
                cVarArr[i2] = cVar;
                if (c.length > i2) {
                    System.arraycopy(c, i2, cVarArr, i + 2, c.length - i2);
                }
            }
            return cVarArr;
        }
        throw new IllegalArgumentException("FilterMapping insertion pos < 0");
    }

    /* renamed from: l */
    protected synchronized void m3719l() {
        this.f64925t.clear();
        if (this.f64915h != null) {
            for (int i = 0; i < this.f64915h.length; i++) {
                this.f64925t.put(this.f64915h[i].m3925b(), this.f64915h[i]);
                this.f64915h[i].m3927a(this);
            }
        }
        this.f64928w.clear();
        if (this.f64923r != null) {
            for (int i2 = 0; i2 < this.f64923r.length; i2++) {
                this.f64928w.put(this.f64923r[i2].m3925b(), this.f64923r[i2]);
                this.f64923r[i2].m3927a(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0110 A[Catch: all -> 0x01d2, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000d, B:7:0x001c, B:9:0x0021, B:11:0x0033, B:13:0x0044, B:14:0x004d, B:16:0x0057, B:17:0x0060, B:19:0x0063, B:21:0x0067, B:22:0x0072, B:23:0x0075, B:24:0x0078, B:25:0x0096, B:26:0x0097, B:28:0x009b, B:31:0x00a0, B:32:0x00a6, B:34:0x00ab, B:36:0x00bd, B:38:0x00c3, B:40:0x00cd, B:41:0x00d6, B:43:0x00d9, B:45:0x00dd, B:46:0x00e2, B:47:0x00e5, B:48:0x00e8, B:49:0x0106, B:50:0x0107, B:51:0x010a, B:52:0x010c, B:54:0x0110, B:55:0x0113, B:57:0x0117, B:59:0x011d, B:61:0x0126, B:63:0x012e, B:64:0x01b0, B:66:0x01b4, B:68:0x01bc, B:70:0x01c0, B:72:0x01c6, B:76:0x01cc, B:77:0x01d1), top: B:80:0x0001, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012e A[Catch: all -> 0x01d2, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:6:0x000d, B:7:0x001c, B:9:0x0021, B:11:0x0033, B:13:0x0044, B:14:0x004d, B:16:0x0057, B:17:0x0060, B:19:0x0063, B:21:0x0067, B:22:0x0072, B:23:0x0075, B:24:0x0078, B:25:0x0096, B:26:0x0097, B:28:0x009b, B:31:0x00a0, B:32:0x00a6, B:34:0x00ab, B:36:0x00bd, B:38:0x00c3, B:40:0x00cd, B:41:0x00d6, B:43:0x00d9, B:45:0x00dd, B:46:0x00e2, B:47:0x00e5, B:48:0x00e8, B:49:0x0106, B:50:0x0107, B:51:0x010a, B:52:0x010c, B:54:0x0110, B:55:0x0113, B:57:0x0117, B:59:0x011d, B:61:0x0126, B:63:0x012e, B:64:0x01b0, B:66:0x01b4, B:68:0x01bc, B:70:0x01c0, B:72:0x01c6, B:76:0x01cc, B:77:0x01d1), top: B:80:0x0001, inners: #1 }] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected synchronized void m3718n() {
        /*
            Method dump skipped, instructions count: 471
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.servlet.C20837e.m3718n():void");
    }

    /* renamed from: a */
    protected void m3756a(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException {
        if (f64910d.mo3403b()) {
            AbstractC20904e eVar = f64910d;
            eVar.mo3394c("Not Found " + httpServletRequest.mo3982M(), new Object[0]);
        }
    }

    /* renamed from: b */
    public void m3732b(boolean z) {
        this.f64919n = z;
    }

    /* renamed from: a */
    public void m3741a(C20829c[] cVarArr) {
        if (mo4259X_() != null) {
            mo4259X_().m4015b().m3473a((Object) this, (Object[]) this.f64916i, (Object[]) cVarArr, "filterMapping", true);
        }
        this.f64916i = cVarArr;
        m3718n();
        m3715t();
    }

    /* renamed from: a */
    public synchronized void m3742a(C20824b[] bVarArr) {
        if (mo4259X_() != null) {
            mo4259X_().m4015b().m3473a((Object) this, (Object[]) this.f64915h, (Object[]) bVarArr, "filter", true);
        }
        this.f64915h = bVarArr;
        m3719l();
        m3715t();
    }

    /* renamed from: a */
    public void m3739a(C20844g[] gVarArr) {
        if (mo4259X_() != null) {
            mo4259X_().m4015b().m3473a((Object) this, (Object[]) this.f64924s, (Object[]) gVarArr, "servletMapping", true);
        }
        this.f64924s = gVarArr;
        m3718n();
        m3715t();
    }

    /* renamed from: a */
    public synchronized void m3740a(C20840f[] fVarArr) {
        if (mo4259X_() != null) {
            mo4259X_().m4015b().m3473a((Object) this, (Object[]) this.f64923r, (Object[]) fVarArr, "servlet", true);
        }
        this.f64923r = fVarArr;
        m3719l();
        m3715t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.servlet.e$a */
    /* loaded from: classes.dex */
    public class C20838a implements FilterChain {

        /* renamed from: a */
        C20824b f64930a;

        /* renamed from: b */
        C20838a f64931b;

        /* renamed from: c */
        C20840f f64932c;

        C20838a(Object obj, C20840f fVar) {
            if (LazyList.size(obj) > 0) {
                this.f64930a = (C20824b) LazyList.get(obj, 0);
                this.f64931b = new C20838a(LazyList.remove(obj, 0), fVar);
                return;
            }
            this.f64932c = fVar;
        }

        @Override // javax.servlet.FilterChain
        /* renamed from: a */
        public void mo3714a(ServletRequest servletRequest, ServletResponse servletResponse) throws IOException, ServletException {
            C20801s n = servletRequest instanceof C20801s ? (C20801s) servletRequest : AbstractC20675b.m5059a().m5038n();
            if (this.f64930a != null) {
                if (C20837e.f64910d.mo3403b()) {
                    AbstractC20904e eVar = C20837e.f64910d;
                    eVar.mo3394c("call filter " + this.f64930a, new Object[0]);
                }
                Filter a = this.f64930a.m3892a();
                if (this.f64930a.m3913l()) {
                    a.mo5827a(servletRequest, servletResponse, this.f64931b);
                } else if (n.mo4101y()) {
                    try {
                        n.m4142b(false);
                        a.mo5827a(servletRequest, servletResponse, this.f64931b);
                    } finally {
                        n.m4142b(true);
                    }
                } else {
                    a.mo5827a(servletRequest, servletResponse, this.f64931b);
                }
            } else {
                HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
                if (this.f64932c != null) {
                    if (C20837e.f64910d.mo3403b()) {
                        AbstractC20904e eVar2 = C20837e.f64910d;
                        eVar2.mo3394c("call servlet " + this.f64932c, new Object[0]);
                    }
                    this.f64932c.m3700a(n, servletRequest, servletResponse);
                } else if (C20837e.this.m4366J() == null) {
                    C20837e.this.m3756a(httpServletRequest, (HttpServletResponse) servletResponse);
                } else {
                    C20837e.this.m4314e(C20977w.m2928a(httpServletRequest.mo3908O(), httpServletRequest.mo3909F()), n, httpServletRequest, (HttpServletResponse) servletResponse);
                }
            }
        }

        public String toString() {
            if (this.f64930a != null) {
                return this.f64930a + "->" + this.f64931b.toString();
            }
            C20840f fVar = this.f64932c;
            return fVar != null ? fVar.toString() : Constants.f8361n;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.servlet.e$b */
    /* loaded from: classes.dex */
    public class C20839b implements FilterChain {

        /* renamed from: a */
        final C20801s f64934a;

        /* renamed from: b */
        final Object f64935b;

        /* renamed from: c */
        final C20840f f64936c;

        /* renamed from: d */
        int f64937d = 0;

        C20839b(C20801s sVar, Object obj, C20840f fVar) {
            this.f64934a = sVar;
            this.f64935b = obj;
            this.f64936c = fVar;
        }

        @Override // javax.servlet.FilterChain
        /* renamed from: a */
        public void mo3714a(ServletRequest servletRequest, ServletResponse servletResponse) throws IOException, ServletException {
            if (C20837e.f64910d.mo3403b()) {
                AbstractC20904e eVar = C20837e.f64910d;
                eVar.mo3394c("doFilter " + this.f64937d, new Object[0]);
            }
            if (this.f64937d < LazyList.size(this.f64935b)) {
                Object obj = this.f64935b;
                int i = this.f64937d;
                this.f64937d = i + 1;
                C20824b bVar = (C20824b) LazyList.get(obj, i);
                if (C20837e.f64910d.mo3403b()) {
                    AbstractC20904e eVar2 = C20837e.f64910d;
                    eVar2.mo3394c("call filter " + bVar, new Object[0]);
                }
                Filter a = bVar.m3892a();
                if (bVar.m3913l() || !this.f64934a.mo4101y()) {
                    a.mo5827a(servletRequest, servletResponse, this);
                    return;
                }
                try {
                    this.f64934a.m4142b(false);
                    a.mo5827a(servletRequest, servletResponse, this);
                } finally {
                    this.f64934a.m4142b(true);
                }
            } else {
                HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
                if (this.f64936c != null) {
                    if (C20837e.f64910d.mo3403b()) {
                        AbstractC20904e eVar3 = C20837e.f64910d;
                        eVar3.mo3394c("call servlet " + this.f64936c, new Object[0]);
                    }
                    this.f64936c.m3700a(this.f64934a, servletRequest, servletResponse);
                } else if (C20837e.this.m4366J() == null) {
                    C20837e.this.m3756a(httpServletRequest, (HttpServletResponse) servletResponse);
                } else {
                    C20837e.this.m4314e(C20977w.m2928a(httpServletRequest.mo3908O(), httpServletRequest.mo3909F()), servletRequest instanceof C20801s ? (C20801s) servletRequest : AbstractC20675b.m5059a().m5038n(), httpServletRequest, (HttpServletResponse) servletResponse);
                }
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < LazyList.size(this.f64935b); i++) {
                sb.append(LazyList.get(this.f64935b, i).toString());
                sb.append("->");
            }
            sb.append(this.f64936c);
            return sb.toString();
        }
    }

    /* renamed from: o */
    public int m3717o() {
        return this.f64920o;
    }

    /* renamed from: a */
    public void m3767a(int i) {
        this.f64920o = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m3758a(Servlet servlet) {
        C20831d dVar = this.f64913e;
        if (dVar != null) {
            dVar.m3850a(servlet);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m3759a(Filter filter) {
        C20831d dVar = this.f64913e;
        if (dVar != null) {
            dVar.m3851a(filter);
        }
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20745b, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        super.mo3495a(appendable);
        m3493a(appendable, str, C20976v.m2934a(mo4256p()), m3489al(), C20976v.m2934a(m3731c()), C20976v.m2934a(m3728d()), C20976v.m2934a(m3725f()), C20976v.m2934a(m3724g()));
    }
}
