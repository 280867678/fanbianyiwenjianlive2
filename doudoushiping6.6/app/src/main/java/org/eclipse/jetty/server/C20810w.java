package org.eclipse.jetty.server;

import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.Enumeration;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.C20548i;
import org.eclipse.jetty.http.C20558p;
import org.eclipse.jetty.server.C20681c;
import org.eclipse.jetty.server.handler.C20769l;
import org.eclipse.jetty.server.p565c.C20692f;
import org.eclipse.jetty.util.AbstractC20898c;
import org.eclipse.jetty.util.C20908d;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiException;
import org.eclipse.jetty.util.p573b.AbstractC20896h;
import org.eclipse.jetty.util.p573b.C20888c;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p579h.AbstractC20944d;
import org.eclipse.jetty.util.p579h.C20943c;
import org.eclipse.jetty.util.p579h.ExecutorC20939b;

/* renamed from: org.eclipse.jetty.server.w */
/* loaded from: classes.dex */
public class C20810w extends C20769l implements AbstractC20898c {

    /* renamed from: a */
    private static final AbstractC20904e f64813a = C20902d.m3444a(C20810w.class);

    /* renamed from: b */
    private static final String f64814b;

    /* renamed from: e */
    private AbstractC20944d f64817e;

    /* renamed from: g */
    private AbstractC20741h[] f64818g;

    /* renamed from: h */
    private AbstractC20814z f64819h;

    /* renamed from: l */
    private boolean f64823l;

    /* renamed from: c */
    private final C20888c f64815c = new C20888c();

    /* renamed from: d */
    private final C20908d f64816d = new C20908d();

    /* renamed from: i */
    private boolean f64820i = true;

    /* renamed from: j */
    private boolean f64821j = false;

    /* renamed from: k */
    private int f64822k = 0;

    /* renamed from: m */
    private boolean f64824m = false;

    /* renamed from: n */
    private boolean f64825n = false;

    /* renamed from: o */
    private boolean f64826o = false;

    /* renamed from: org.eclipse.jetty.server.w$a */
    /* loaded from: classes.dex */
    public interface AbstractC20811a extends AbstractC20789k {
        /* renamed from: a */
        void mo3993a(boolean z);
    }

    @Deprecated
    /* renamed from: a */
    public void m4024a(int i) {
    }

    @Deprecated
    /* renamed from: o */
    public int m3996o() {
        return 1;
    }

    static {
        if (C20810w.class.getPackage() == null || !"Eclipse.org - Jetty".equals(C20810w.class.getPackage().getImplementationVendor()) || C20810w.class.getPackage().getImplementationVersion() == null) {
            f64814b = System.getProperty("jetty.version", "8.y.z-SNAPSHOT");
        } else {
            f64814b = C20810w.class.getPackage().getImplementationVersion();
        }
    }

    public C20810w() {
        mo3754a(this);
    }

    public C20810w(int i) {
        mo3754a(this);
        C20692f fVar = new C20692f();
        fVar.mo4615a(i);
        m4016a(new AbstractC20741h[]{fVar});
    }

    public C20810w(InetSocketAddress inetSocketAddress) {
        mo3754a(this);
        C20692f fVar = new C20692f();
        fVar.mo4614a(inetSocketAddress.getHostName());
        fVar.mo4615a(inetSocketAddress.getPort());
        m4016a(new AbstractC20741h[]{fVar});
    }

    /* renamed from: a */
    public static String m4025a() {
        return f64814b;
    }

    /* renamed from: b */
    public C20888c m4015b() {
        return this.f64815c;
    }

    /* renamed from: e */
    public boolean m4007e() {
        return this.f64823l;
    }

    /* renamed from: a */
    public void m4018a(boolean z) {
        if (!z) {
            C20943c.m3147a(this);
        } else if (!this.f64823l && isStarted()) {
            C20943c.m3146a(this);
        }
        this.f64823l = z;
    }

    /* renamed from: f */
    public AbstractC20741h[] m4005f() {
        return this.f64818g;
    }

    /* renamed from: a */
    public void m4022a(AbstractC20741h hVar) {
        m4016a((AbstractC20741h[]) LazyList.addToArray(m4005f(), hVar, AbstractC20741h.class));
    }

    /* renamed from: b */
    public void m4012b(AbstractC20741h hVar) {
        m4016a((AbstractC20741h[]) LazyList.removeFromArray(m4005f(), hVar));
    }

    /* renamed from: a */
    public void m4016a(AbstractC20741h[] hVarArr) {
        if (hVarArr != null) {
            for (AbstractC20741h hVar : hVarArr) {
                hVar.mo4610a(this);
            }
        }
        this.f64815c.m3474a((Object) this, (Object[]) this.f64818g, (Object[]) hVarArr, "connector");
        this.f64818g = hVarArr;
    }

    /* renamed from: g */
    public AbstractC20944d m4003g() {
        return this.f64817e;
    }

    /* renamed from: a */
    public void m4019a(AbstractC20944d dVar) {
        AbstractC20944d dVar2 = this.f64817e;
        if (dVar2 != null) {
            mo3485b(dVar2);
        }
        this.f64815c.m3476a((Object) this, (Object) this.f64817e, (Object) dVar, "threadpool", false);
        this.f64817e = dVar;
        AbstractC20944d dVar3 = this.f64817e;
        if (dVar3 != null) {
            mo3492a((Object) dVar3);
        }
    }

    /* renamed from: h */
    public boolean m4002h() {
        return this.f64824m;
    }

    /* renamed from: b */
    public void m4010b(boolean z) {
        this.f64824m = z;
    }

    /* renamed from: i */
    public boolean m4001i() {
        return this.f64825n;
    }

    /* renamed from: c */
    public void m4009c(boolean z) {
        this.f64825n = z;
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    protected void doStart() throws Exception {
        int i = 0;
        if (m4007e()) {
            C20943c.m3146a(this);
        }
        C20667ab.m5101a().m5076f();
        AbstractC20904e eVar = f64813a;
        eVar.mo3400b("jetty-" + f64814b, new Object[0]);
        C20548i.m5661a(f64814b);
        MultiException multiException = new MultiException();
        if (this.f64817e == null) {
            m4019a((AbstractC20944d) new ExecutorC20939b());
        }
        try {
            super.doStart();
        } catch (Throwable th) {
            multiException.add(th);
        }
        if (this.f64818g != null && multiException.size() == 0) {
            while (true) {
                AbstractC20741h[] hVarArr = this.f64818g;
                if (i >= hVarArr.length) {
                    break;
                }
                try {
                    hVarArr[i].start();
                } catch (Throwable th2) {
                    multiException.add(th2);
                }
                i++;
            }
        }
        if (m4002h()) {
            m3487an();
        }
        multiException.ifExceptionThrow();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:2|(1:4)|5|(6:7|(2:9|(2:10|(5:12|40|13|46|16)(1:44)))(0)|17|(2:20|18)|47|21)|22|(5:24|(2:25|(4:38|27|49|30)(0))|31|34|(2:36|37)(1:50))(0)|42|31|34|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0079, code lost:
        r0.add(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void doStop() throws java.lang.Exception {
        /*
            r9 = this;
            boolean r0 = r9.m4001i()
            if (r0 == 0) goto L9
            r9.m3487an()
        L9:
            org.eclipse.jetty.util.MultiException r0 = new org.eclipse.jetty.util.MultiException
            r0.<init>()
            int r1 = r9.f64822k
            if (r1 <= 0) goto L5d
            org.eclipse.jetty.server.h[] r1 = r9.f64818g
            java.lang.String r2 = "Graceful shutdown {}"
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L3a
            int r1 = r1.length
        L1b:
            int r5 = r1 + (-1)
            if (r1 <= 0) goto L3a
            org.eclipse.jetty.util.c.e r1 = org.eclipse.jetty.server.C20810w.f64813a
            java.lang.Object[] r6 = new java.lang.Object[r4]
            org.eclipse.jetty.server.h[] r7 = r9.f64818g
            r7 = r7[r5]
            r6[r3] = r7
            r1.mo3400b(r2, r6)
            org.eclipse.jetty.server.h[] r1 = r9.f64818g     // Catch: java.lang.Throwable -> L34
            r1 = r1[r5]     // Catch: java.lang.Throwable -> L34
            r1.mo4236ad()     // Catch: java.lang.Throwable -> L34
            goto L38
        L34:
            r1 = move-exception
            r0.add(r1)
        L38:
            r1 = r5
            goto L1b
        L3a:
            java.lang.Class<org.eclipse.jetty.server.w$a> r1 = org.eclipse.jetty.server.C20810w.AbstractC20811a.class
            org.eclipse.jetty.server.k[] r1 = r9.mo4258a(r1)
            r5 = 0
        L41:
            int r6 = r1.length
            if (r5 >= r6) goto L57
            r6 = r1[r5]
            org.eclipse.jetty.server.w$a r6 = (org.eclipse.jetty.server.C20810w.AbstractC20811a) r6
            org.eclipse.jetty.util.c.e r7 = org.eclipse.jetty.server.C20810w.f64813a
            java.lang.Object[] r8 = new java.lang.Object[r4]
            r8[r3] = r6
            r7.mo3400b(r2, r8)
            r6.mo3993a(r4)
            int r5 = r5 + 1
            goto L41
        L57:
            int r1 = r9.f64822k
            long r1 = (long) r1
            java.lang.Thread.sleep(r1)
        L5d:
            org.eclipse.jetty.server.h[] r1 = r9.f64818g
            if (r1 == 0) goto L74
            int r1 = r1.length
        L62:
            int r2 = r1 + (-1)
            if (r1 <= 0) goto L74
            org.eclipse.jetty.server.h[] r1 = r9.f64818g     // Catch: java.lang.Throwable -> L6e
            r1 = r1[r2]     // Catch: java.lang.Throwable -> L6e
            r1.stop()     // Catch: java.lang.Throwable -> L6e
            goto L72
        L6e:
            r1 = move-exception
            r0.add(r1)
        L72:
            r1 = r2
            goto L62
        L74:
            super.doStop()     // Catch: java.lang.Throwable -> L78
            goto L7c
        L78:
            r1 = move-exception
            r0.add(r1)
        L7c:
            r0.ifExceptionThrow()
            boolean r0 = r9.m4007e()
            if (r0 == 0) goto L88
            org.eclipse.jetty.util.p579h.C20943c.m3147a(r9)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.C20810w.doStop():void");
    }

    /* renamed from: a */
    public void m4023a(AbstractC20675b bVar) throws IOException, ServletException {
        String F = bVar.m5038n().mo3909F();
        C20801s n = bVar.m5038n();
        C20808v r = bVar.m5037r();
        if (f64813a.mo3403b()) {
            AbstractC20904e eVar = f64813a;
            eVar.mo3394c("REQUEST " + F + " on " + bVar, new Object[0]);
            mo3899a(F, n, n, r);
            AbstractC20904e eVar2 = f64813a;
            eVar2.mo3394c("RESPONSE " + F + ConstantUtils.PLACEHOLDER_STR_TWO + bVar.m5037r().mo3964T_() + " handled=" + n.m4149as(), new Object[0]);
            return;
        }
        mo3899a(F, n, n, r);
    }

    /* renamed from: b */
    public void m4013b(AbstractC20675b bVar) throws IOException, ServletException {
        C20681c X = bVar.m5038n().m4190X();
        C20681c.C20683a p = X.m4978p();
        C20801s n = bVar.m5038n();
        String h = p.m4960h();
        if (h != null) {
            C20558p pVar = new C20558p(C20977w.m2928a(p.m4961g().mo4446a(), h));
            n.m4176a(pVar);
            n.m4100y(null);
            n.m4114r(n.mo3982M());
            if (pVar.mo5609j() != null) {
                n.m4192C(pVar.mo5609j());
            }
        }
        String F = n.mo3909F();
        HttpServletRequest httpServletRequest = (HttpServletRequest) X.mo5009a();
        HttpServletResponse httpServletResponse = (HttpServletResponse) X.mo4995b();
        if (f64813a.mo3403b()) {
            AbstractC20904e eVar = f64813a;
            eVar.mo3394c("REQUEST " + F + " on " + bVar, new Object[0]);
            mo3899a(F, n, httpServletRequest, httpServletResponse);
            AbstractC20904e eVar2 = f64813a;
            eVar2.mo3394c("RESPONSE " + F + ConstantUtils.PLACEHOLDER_STR_TWO + bVar.m5037r().mo3964T_(), new Object[0]);
            return;
        }
        mo3899a(F, n, httpServletRequest, httpServletResponse);
    }

    /* renamed from: j */
    public void m4000j() throws InterruptedException {
        m4003g().join();
    }

    /* renamed from: k */
    public AbstractC20814z m3999k() {
        return this.f64819h;
    }

    /* renamed from: a */
    public void m4021a(AbstractC20814z zVar) {
        AbstractC20814z zVar2 = this.f64819h;
        if (zVar2 != null) {
            mo3485b((Object) zVar2);
        }
        this.f64815c.m3476a((Object) this, (Object) this.f64819h, (Object) zVar, "sessionIdManager", false);
        this.f64819h = zVar;
        AbstractC20814z zVar3 = this.f64819h;
        if (zVar3 != null) {
            mo3492a((Object) zVar3);
        }
    }

    /* renamed from: d */
    public void m4008d(boolean z) {
        this.f64820i = z;
    }

    /* renamed from: l */
    public boolean m3998l() {
        return this.f64820i;
    }

    /* renamed from: e */
    public void m4006e(boolean z) {
        this.f64821j = z;
    }

    /* renamed from: n */
    public boolean m3997n() {
        return this.f64821j;
    }

    @Deprecated
    /* renamed from: a */
    public void m4020a(AbstractC20896h hVar) {
        mo3492a((Object) hVar);
    }

    @Override // org.eclipse.jetty.util.p573b.C20886b
    /* renamed from: a */
    public boolean mo3492a(Object obj) {
        if (!super.mo3492a(obj)) {
            return false;
        }
        this.f64815c.m3478a(obj);
        return true;
    }

    @Deprecated
    /* renamed from: b */
    public void m4011b(AbstractC20896h hVar) {
        mo3485b((Object) hVar);
    }

    @Override // org.eclipse.jetty.util.p573b.C20886b
    /* renamed from: b */
    public boolean mo3485b(Object obj) {
        if (!super.mo3485b(obj)) {
            return false;
        }
        this.f64815c.m3471b(obj);
        return true;
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: d */
    public void mo3378d() {
        this.f64816d.mo3378d();
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: a */
    public Object mo3385a(String str) {
        return this.f64816d.mo3385a(str);
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: c */
    public Enumeration mo3379c() {
        return C20908d.m3383a(this.f64816d);
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: b */
    public void mo3381b(String str) {
        this.f64816d.mo3381b(str);
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: a */
    public void mo3384a(String str, Object obj) {
        this.f64816d.mo3384a(str, obj);
    }

    /* renamed from: s */
    public int m3995s() {
        return this.f64822k;
    }

    /* renamed from: b */
    public void m4014b(int i) {
        this.f64822k = i;
    }

    public String toString() {
        return getClass().getName() + "@" + Integer.toHexString(hashCode());
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20745b, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        mo3495a(appendable);
        m3493a(appendable, str, C20976v.m2934a(mo4256p()), m3489al(), C20976v.m2934a(this.f64818g));
    }

    /* renamed from: t */
    public boolean m3994t() {
        return this.f64826o;
    }

    /* renamed from: f */
    public void m4004f(boolean z) {
        this.f64826o = z;
    }

    /* renamed from: a */
    public static void m4017a(String... strArr) throws Exception {
        System.err.println(m4025a());
    }
}
