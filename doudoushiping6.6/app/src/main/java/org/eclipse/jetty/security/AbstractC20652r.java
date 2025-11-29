package org.eclipse.jetty.security;

import java.io.IOException;
import java.security.Principal;
import java.util.Enumeration;
import java.util.EventListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.servlet.DispatcherType;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import org.eclipse.jetty.security.AbstractC20616a;
import org.eclipse.jetty.security.authentication.C20622c;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.AbstractC20727f;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20808v;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.server.handler.C20769l;
import org.eclipse.jetty.server.p566d.AbstractC20699c;
import org.eclipse.jetty.util.p573b.AbstractC20896h;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.security.r */
/* loaded from: classes.dex */
public abstract class AbstractC20652r extends C20769l implements AbstractC20616a.AbstractC20617a {

    /* renamed from: e */
    private AbstractC20616a f64141e;

    /* renamed from: h */
    private String f64143h;

    /* renamed from: i */
    private String f64144i;

    /* renamed from: k */
    private AbstractC20644m f64146k;

    /* renamed from: l */
    private boolean f64147l;

    /* renamed from: m */
    private AbstractC20642k f64148m;

    /* renamed from: c */
    private static final AbstractC20904e f64139c = C20902d.m3444a(AbstractC20652r.class);

    /* renamed from: a */
    public static Principal f64137a = new Principal() { // from class: org.eclipse.jetty.security.r.2
        @Override // java.security.Principal
        public String getName() {
            return null;
        }

        @Override // java.security.Principal
        public String toString() {
            return "No User";
        }
    };

    /* renamed from: b */
    public static Principal f64138b = new Principal() { // from class: org.eclipse.jetty.security.r.3
        @Override // java.security.Principal
        public String getName() {
            return "Nobody";
        }

        @Override // java.security.Principal
        public String toString() {
            return getName();
        }
    };

    /* renamed from: d */
    private boolean f64140d = false;

    /* renamed from: g */
    private AbstractC20616a.AbstractC20618b f64142g = new C20637f();

    /* renamed from: j */
    private final Map<String, String> f64145j = new HashMap();

    /* renamed from: n */
    private boolean f64149n = true;

    /* renamed from: a */
    protected abstract Object mo5205a(String str, C20801s sVar);

    /* renamed from: a */
    protected abstract boolean mo5204a(String str, C20801s sVar, C20808v vVar, Object obj) throws IOException;

    /* renamed from: a */
    protected abstract boolean mo5203a(String str, C20801s sVar, C20808v vVar, Object obj, AbstractC20671ac acVar) throws IOException;

    /* renamed from: a */
    protected abstract boolean mo5196a(C20801s sVar, C20808v vVar, Object obj);

    @Override // org.eclipse.jetty.security.AbstractC20616a.AbstractC20617a
    /* renamed from: e */
    public AbstractC20642k mo5187e() {
        return this.f64148m;
    }

    /* renamed from: a */
    public void m5200a(AbstractC20642k kVar) {
        if (!isStarted()) {
            this.f64148m = kVar;
            return;
        }
        throw new IllegalStateException("Started");
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a.AbstractC20617a
    /* renamed from: d */
    public AbstractC20644m mo5189d() {
        return this.f64146k;
    }

    /* renamed from: a */
    public void m5199a(AbstractC20644m mVar) {
        if (!isStarted()) {
            this.f64146k = mVar;
            this.f64147l = false;
            return;
        }
        throw new IllegalStateException("Started");
    }

    /* renamed from: i */
    public AbstractC20616a m5185i() {
        return this.f64141e;
    }

    /* renamed from: a */
    public void m5201a(AbstractC20616a aVar) {
        if (!isStarted()) {
            this.f64141e = aVar;
            return;
        }
        throw new IllegalStateException("Started");
    }

    /* renamed from: j */
    public AbstractC20616a.AbstractC20618b m5184j() {
        return this.f64142g;
    }

    /* renamed from: a */
    public void m5202a(AbstractC20616a.AbstractC20618b bVar) {
        if (!isRunning()) {
            this.f64142g = bVar;
            return;
        }
        throw new IllegalStateException("running");
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a.AbstractC20617a
    /* renamed from: b */
    public String mo5195b() {
        return this.f64143h;
    }

    /* renamed from: b */
    public void m5194b(String str) {
        if (!isRunning()) {
            this.f64143h = str;
            return;
        }
        throw new IllegalStateException("running");
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a.AbstractC20617a
    /* renamed from: a */
    public String mo5207a() {
        return this.f64144i;
    }

    /* renamed from: c */
    public void m5191c(String str) {
        if (!isRunning()) {
            this.f64144i = str;
            return;
        }
        throw new IllegalStateException("running");
    }

    /* renamed from: k */
    public boolean m5183k() {
        return this.f64140d;
    }

    /* renamed from: b */
    public void m5193b(boolean z) {
        if (!isRunning()) {
            this.f64140d = z;
            return;
        }
        throw new IllegalStateException("running");
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a.AbstractC20617a
    /* renamed from: d_ */
    public String mo5188d_(String str) {
        return this.f64145j.get(str);
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a.AbstractC20617a
    /* renamed from: c */
    public Set<String> mo5192c() {
        return this.f64145j.keySet();
    }

    /* renamed from: a */
    public String m5206a(String str, String str2) {
        if (!isRunning()) {
            return this.f64145j.put(str, str2);
        }
        throw new IllegalStateException("running");
    }

    /* renamed from: l */
    protected AbstractC20644m m5182l() {
        List<AbstractC20644m> e = mo4259X_().m3482e(AbstractC20644m.class);
        String b = mo5195b();
        if (b != null) {
            for (AbstractC20644m mVar : e) {
                if (mVar.mo5169e() != null && mVar.mo5169e().equals(b)) {
                    return mVar;
                }
            }
            return null;
        } else if (e.size() == 1) {
            return (AbstractC20644m) e.get(0);
        } else {
            return null;
        }
    }

    /* renamed from: n */
    protected AbstractC20642k m5181n() {
        return (AbstractC20642k) mo4259X_().m3480f((Class<Object>) AbstractC20642k.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        AbstractC20616a.AbstractC20618b bVar;
        C20751d.C20757f a = C20751d.m4513a();
        if (a != null) {
            Enumeration i = a.mo4425i();
            while (i != null && i.hasMoreElements()) {
                String str = (String) i.nextElement();
                if (str.startsWith("org.eclipse.jetty.security.") && mo5188d_(str) == null) {
                    m5206a(str, a.mo4420k(str));
                }
            }
            a.m4416s().m4506a((EventListener) new HttpSessionListener() { // from class: org.eclipse.jetty.security.r.1
                @Override // javax.servlet.http.HttpSessionListener
                /* renamed from: b */
                public void mo5178b(HttpSessionEvent httpSessionEvent) {
                }

                @Override // javax.servlet.http.HttpSessionListener
                /* renamed from: a */
                public void mo5179a(HttpSessionEvent httpSessionEvent) {
                    C20801s n;
                    AbstractC20675b a2 = AbstractC20675b.m5059a();
                    if (a2 != null && (n = a2.m5038n()) != null && n.mo4117q()) {
                        httpSessionEvent.getSession().mo4717a(AbstractC20699c.f64338l, Boolean.TRUE);
                    }
                }
            });
        }
        if (this.f64146k == null) {
            this.f64146k = m5182l();
            if (this.f64146k != null) {
                this.f64147l = true;
            }
        }
        if (this.f64148m == null) {
            AbstractC20644m mVar = this.f64146k;
            if (mVar != null) {
                this.f64148m = mVar.mo5168f();
            }
            if (this.f64148m == null) {
                this.f64148m = m5181n();
            }
            if (this.f64148m == null && this.f64143h != null) {
                this.f64148m = new C20638g();
            }
        }
        AbstractC20644m mVar2 = this.f64146k;
        if (mVar2 != null) {
            if (mVar2.mo5168f() == null) {
                this.f64146k.mo5173a(this.f64148m);
            } else if (this.f64146k.mo5168f() != this.f64148m) {
                throw new IllegalStateException("LoginService has different IdentityService to " + this);
            }
        }
        if (!this.f64147l) {
            AbstractC20644m mVar3 = this.f64146k;
            if (mVar3 instanceof AbstractC20896h) {
                ((AbstractC20896h) mVar3).start();
            }
        }
        if (!(this.f64141e != null || (bVar = this.f64142g) == null || this.f64148m == null)) {
            this.f64141e = bVar.mo5256a(mo4259X_(), C20751d.m4513a(), this, this.f64148m, this.f64146k);
            AbstractC20616a aVar = this.f64141e;
            if (aVar != null) {
                this.f64144i = aVar.mo5290a();
            }
        }
        AbstractC20616a aVar2 = this.f64141e;
        if (aVar2 != null) {
            aVar2.mo5302a(this);
            AbstractC20616a aVar3 = this.f64141e;
            if (aVar3 instanceof AbstractC20896h) {
                ((AbstractC20896h) aVar3).start();
            }
        } else if (this.f64143h != null) {
            AbstractC20904e eVar = f64139c;
            eVar.mo3414a("No ServerAuthentication for " + this, new Object[0]);
            throw new IllegalStateException("No ServerAuthentication");
        }
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        super.doStop();
        if (!this.f64147l) {
            AbstractC20644m mVar = this.f64146k;
            if (mVar instanceof AbstractC20896h) {
                ((AbstractC20896h) mVar).stop();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.eclipse.jetty.security.r$4 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C206564 {

        /* renamed from: a */
        static final /* synthetic */ int[] f64151a = new int[DispatcherType.values().length];

        static {
            try {
                f64151a[DispatcherType.REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f64151a[DispatcherType.ASYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f64151a[DispatcherType.FORWARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    protected boolean m5197a(C20801s sVar) {
        int i = C206564.f64151a[sVar.mo4195A().ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        if (i != 3 || !this.f64140d || sVar.mo3907a("org.eclipse.jetty.server.welcome") == null) {
            return false;
        }
        sVar.mo4134e("org.eclipse.jetty.server.welcome");
        return true;
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a.AbstractC20617a
    /* renamed from: f */
    public boolean mo5186f() {
        return this.f64149n;
    }

    /* renamed from: c */
    public void m5190c(boolean z) {
        this.f64149n = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [org.eclipse.jetty.security.k] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        Throwable th;
        HttpServletResponse httpServletResponse2;
        ServerAuthException e;
        Object obj;
        AbstractC20727f.AbstractC20738f fVar;
        Object obj2;
        HttpServletRequest httpServletRequest2 = httpServletRequest;
        HttpServletResponse httpServletResponse3 = httpServletResponse;
        C20808v ag = sVar.m4161ag();
        AbstractC20789k J = m4366J();
        if (J != null) {
            AbstractC20616a aVar = this.f64141e;
            if (m5197a(sVar)) {
                Object a = mo5205a(str, sVar);
                if (mo5204a(str, sVar, ag, a)) {
                    boolean a2 = mo5196a(sVar, ag, a);
                    if (!a2 || aVar != null) {
                        Object obj3 = null;
                        try {
                            try {
                                AbstractC20727f Z = sVar.m4188Z();
                                if (Z == null || Z == AbstractC20727f.f64476d) {
                                    Z = aVar == null ? AbstractC20727f.f64475c : aVar.mo5289a(httpServletRequest2, httpServletResponse3, a2);
                                }
                                if (Z instanceof AbstractC20727f.AbstractC20739g) {
                                    httpServletRequest2 = ((AbstractC20727f.AbstractC20739g) Z).m4639a();
                                    httpServletResponse3 = ((AbstractC20727f.AbstractC20739g) Z).m4638b();
                                }
                                HttpServletRequest httpServletRequest3 = httpServletRequest2;
                                httpServletResponse2 = httpServletResponse3;
                                try {
                                    if (Z instanceof AbstractC20727f.AbstractC20736d) {
                                        sVar.m4139c(true);
                                        obj = 0;
                                    } else {
                                        obj = Z instanceof AbstractC20727f.AbstractC20738f;
                                        try {
                                            if (obj != 0) {
                                                AbstractC20727f.AbstractC20738f fVar2 = (AbstractC20727f.AbstractC20738f) Z;
                                                sVar.m4172a(Z);
                                                Object a3 = this.f64148m != null ? this.f64148m.mo5242a(fVar2.getUserIdentity()) : null;
                                                if (a2) {
                                                    try {
                                                        fVar = fVar2;
                                                        Object obj4 = a3;
                                                        try {
                                                            if (!mo5203a(str, sVar, ag, a, fVar2.getUserIdentity())) {
                                                                httpServletResponse2.mo3963a(403, "!role");
                                                                sVar.m4139c(true);
                                                                AbstractC20642k kVar = this.f64148m;
                                                                if (kVar != null) {
                                                                    kVar.mo5245a(obj4);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            obj2 = obj4;
                                                        } catch (ServerAuthException e2) {
                                                            e = e2;
                                                            obj = obj4;
                                                            obj3 = obj;
                                                            httpServletResponse2.mo3963a(500, e.getMessage());
                                                            AbstractC20642k kVar2 = this.f64148m;
                                                            if (kVar2 != null) {
                                                                kVar2.mo5245a(obj3);
                                                                return;
                                                            }
                                                            return;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            obj = obj4;
                                                            obj3 = obj;
                                                            AbstractC20642k kVar3 = this.f64148m;
                                                            if (kVar3 != null) {
                                                                kVar3.mo5245a(obj3);
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (ServerAuthException e3) {
                                                        e = e3;
                                                        obj = a3;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        obj = a3;
                                                    }
                                                } else {
                                                    fVar = fVar2;
                                                    obj2 = a3;
                                                }
                                                J.mo3899a(str, sVar, httpServletRequest3, httpServletResponse2);
                                                obj = obj2;
                                                if (aVar != null) {
                                                    aVar.mo5288a(httpServletRequest3, httpServletResponse2, a2, fVar);
                                                    obj = obj2;
                                                }
                                            } else if (Z instanceof AbstractC20727f.AbstractC20734b) {
                                                C20622c cVar = (C20622c) Z;
                                                sVar.m4172a(Z);
                                                try {
                                                    J.mo3899a(str, sVar, httpServletRequest3, httpServletResponse2);
                                                    obj = cVar.m5314a();
                                                    if (aVar != null) {
                                                        AbstractC20727f Z2 = sVar.m4188Z();
                                                        if (Z2 instanceof AbstractC20727f.AbstractC20738f) {
                                                            aVar.mo5288a(httpServletRequest3, httpServletResponse2, a2, (AbstractC20727f.AbstractC20738f) Z2);
                                                            obj = obj;
                                                        } else {
                                                            aVar.mo5288a(httpServletRequest3, httpServletResponse2, a2, null);
                                                            obj = obj;
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    cVar.m5314a();
                                                    throw th4;
                                                }
                                            } else {
                                                sVar.m4172a(Z);
                                                Object a4 = this.f64148m != null ? this.f64148m.mo5242a((AbstractC20671ac) null) : null;
                                                J.mo3899a(str, sVar, httpServletRequest3, httpServletResponse2);
                                                obj = a4;
                                                if (aVar != null) {
                                                    aVar.mo5288a(httpServletRequest3, httpServletResponse2, a2, null);
                                                    obj = a4;
                                                }
                                            }
                                        } catch (ServerAuthException e4) {
                                            e = e4;
                                        } catch (Throwable th5) {
                                            th = th5;
                                        }
                                    }
                                    ?? r0 = this.f64148m;
                                    if (r0 != 0) {
                                        r0.mo5245a(obj);
                                    }
                                } catch (ServerAuthException e5) {
                                    e = e5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (ServerAuthException e6) {
                            e = e6;
                            httpServletResponse2 = httpServletResponse3;
                        }
                    } else {
                        f64139c.mo3414a("No authenticator for: " + a, new Object[0]);
                        if (!sVar.m4149as()) {
                            httpServletResponse3.mo3954c(403);
                            sVar.m4139c(true);
                        }
                    }
                } else if (!sVar.m4149as()) {
                    httpServletResponse3.mo3954c(403);
                    sVar.m4139c(true);
                }
            } else {
                J.mo3899a(str, sVar, httpServletRequest2, httpServletResponse3);
            }
        }
    }

    /* renamed from: o */
    public static AbstractC20652r m5180o() {
        C20751d.C20757f a = C20751d.m4513a();
        if (a == null) {
            return null;
        }
        return (AbstractC20652r) a.m4416s().mo4257b((Class<AbstractC20789k>) AbstractC20652r.class);
    }

    /* renamed from: a */
    public void m5198a(AbstractC20727f.AbstractC20738f fVar) {
        f64139c.mo3394c("logout {}", fVar);
        AbstractC20644m d = mo5189d();
        if (d != null) {
            d.mo5170b(fVar.getUserIdentity());
        }
        AbstractC20642k e = mo5187e();
        if (e != null) {
            e.mo5245a((Object) null);
        }
    }

    /* renamed from: org.eclipse.jetty.security.r$a */
    /* loaded from: classes.dex */
    public class C20657a implements Principal {
        @Override // java.security.Principal
        public String getName() {
            return null;
        }

        @Override // java.security.Principal
        public String toString() {
            return "NOT CHECKED";
        }

        public C20657a() {
        }

        /* renamed from: a */
        public AbstractC20652r m5177a() {
            return AbstractC20652r.this;
        }
    }
}
