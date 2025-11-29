package org.eclipse.jetty.server;

import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import javax.servlet.ServletInputStream;
import javax.servlet.ServletOutputStream;
import org.eclipse.jetty.http.AbstractC20532c;
import org.eclipse.jetty.http.AbstractC20533d;
import org.eclipse.jetty.http.AbstractC20535f;
import org.eclipse.jetty.http.AbstractC20561s;
import org.eclipse.jetty.http.C20530b;
import org.eclipse.jetty.http.C20538h;
import org.eclipse.jetty.http.C20548i;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.http.C20553l;
import org.eclipse.jetty.http.C20554m;
import org.eclipse.jetty.http.C20558p;
import org.eclipse.jetty.http.C20559q;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.p561io.AbstractC20590c;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.Buffers;
import org.eclipse.jetty.p561io.C20594f;
import org.eclipse.jetty.p561io.C20612s;
import org.eclipse.jetty.p561io.EofException;
import org.eclipse.jetty.server.p565c.AbstractC20690d;
import org.eclipse.jetty.server.p568e.AbstractC20722c;
import org.eclipse.jetty.util.C20966r;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p576e.AbstractC20925e;

/* renamed from: org.eclipse.jetty.server.b */
/* loaded from: classes.dex */
public abstract class AbstractC20675b extends AbstractC20590c {

    /* renamed from: q */
    private static final int f64226q = -2;

    /* renamed from: a */
    protected final AbstractC20741h f64231a;

    /* renamed from: b */
    protected final C20810w f64232b;

    /* renamed from: c */
    protected final C20558p f64233c;

    /* renamed from: d */
    protected final AbstractC20561s f64234d;

    /* renamed from: e */
    protected final C20538h f64235e;

    /* renamed from: f */
    protected final C20801s f64236f;

    /* renamed from: g */
    protected volatile ServletInputStream f64237g;

    /* renamed from: h */
    protected final AbstractC20532c f64238h;

    /* renamed from: i */
    protected final C20538h f64239i;

    /* renamed from: k */
    protected final C20808v f64240k;

    /* renamed from: l */
    protected volatile C20677a f64241l;

    /* renamed from: m */
    protected volatile C20678b f64242m;

    /* renamed from: n */
    protected volatile PrintWriter f64243n;

    /* renamed from: o */
    int f64244o;

    /* renamed from: s */
    private int f64245s;

    /* renamed from: t */
    private Object f64246t;

    /* renamed from: v */
    private String f64248v;

    /* renamed from: p */
    private static final AbstractC20904e f64225p = C20902d.m3444a(AbstractC20675b.class);

    /* renamed from: r */
    private static final ThreadLocal<AbstractC20675b> f64227r = new ThreadLocal<>();

    /* renamed from: u */
    private int f64247u = -2;

    /* renamed from: w */
    private boolean f64249w = false;

    /* renamed from: x */
    private boolean f64250x = false;

    /* renamed from: y */
    private boolean f64251y = false;

    /* renamed from: z */
    private boolean f64252z = false;

    /* renamed from: A */
    private boolean f64228A = false;

    /* renamed from: B */
    private boolean f64229B = false;

    /* renamed from: C */
    private boolean f64230C = false;

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: c */
    public abstract AbstractC20603m mo4533c() throws IOException;

    /* renamed from: a */
    public static AbstractC20675b m5059a() {
        return f64227r.get();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m5051a(AbstractC20675b bVar) {
        f64227r.set(bVar);
    }

    public AbstractC20675b(AbstractC20741h hVar, AbstractC20604n nVar, C20810w wVar) {
        super(nVar);
        this.f64233c = "UTF-8".equals(C20977w.f65414f) ? new C20558p() : new C20530b(C20977w.f65414f);
        this.f64231a = hVar;
        AbstractC20533d dVar = (AbstractC20533d) this.f64231a;
        this.f64234d = m5055a(dVar.mo5159G(), nVar, new C20679c());
        this.f64235e = new C20538h();
        this.f64239i = new C20538h();
        this.f64236f = new C20801s(this);
        this.f64240k = new C20808v(this);
        this.f64238h = m5056a(dVar.mo5158H(), nVar);
        this.f64238h.mo5762a(wVar.m3998l());
        this.f64232b = wVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC20675b(AbstractC20741h hVar, AbstractC20604n nVar, C20810w wVar, AbstractC20561s sVar, AbstractC20532c cVar, C20801s sVar2) {
        super(nVar);
        this.f64233c = C20977w.f65414f.equals("UTF-8") ? new C20558p() : new C20530b(C20977w.f65414f);
        this.f64231a = hVar;
        this.f64234d = sVar;
        this.f64235e = new C20538h();
        this.f64239i = new C20538h();
        this.f64236f = sVar2;
        this.f64240k = new C20808v(this);
        this.f64238h = cVar;
        this.f64238h.mo5762a(wVar.m3998l());
        this.f64232b = wVar;
    }

    /* renamed from: a */
    protected C20554m m5055a(Buffers buffers, AbstractC20604n nVar, C20554m.AbstractC20555a aVar) {
        return new C20554m(buffers, nVar, aVar);
    }

    /* renamed from: a */
    protected C20548i m5056a(Buffers buffers, AbstractC20604n nVar) {
        return new C20548i(buffers, nVar);
    }

    /* renamed from: b */
    public AbstractC20561s m5048b() {
        return this.f64234d;
    }

    /* renamed from: g */
    public int m5045g() {
        return this.f64245s;
    }

    /* renamed from: h */
    public C20810w m5044h() {
        return this.f64232b;
    }

    /* renamed from: i */
    public Object m5043i() {
        return this.f64246t;
    }

    /* renamed from: a */
    public void m5058a(Object obj) {
        this.f64246t = obj;
    }

    /* renamed from: j */
    public AbstractC20741h m5042j() {
        return this.f64231a;
    }

    /* renamed from: k */
    public C20538h m5041k() {
        return this.f64235e;
    }

    /* renamed from: l */
    public C20538h m5040l() {
        return this.f64239i;
    }

    /* renamed from: a */
    public boolean m5050a(C20801s sVar) {
        AbstractC20741h hVar = this.f64231a;
        return hVar != null && hVar.mo4607b(sVar);
    }

    /* renamed from: b */
    public boolean m5046b(C20801s sVar) {
        AbstractC20741h hVar = this.f64231a;
        return hVar != null && hVar.mo4611a(sVar);
    }

    /* renamed from: m */
    public boolean m5039m() {
        return this.f64231a.mo4617Y_();
    }

    /* renamed from: n */
    public C20801s m5038n() {
        return this.f64236f;
    }

    /* renamed from: r */
    public C20808v m5037r() {
        return this.f64240k;
    }

    /* renamed from: s */
    public ServletInputStream m5036s() throws IOException {
        if (this.f64250x) {
            if (((C20554m) this.f64234d).m5631q() == null || ((C20554m) this.f64234d).m5631q().mo5441o() < 2) {
                if (!this.f64238h.mo5753m()) {
                    ((C20548i) this.f64238h).m5654f(100);
                } else {
                    throw new IllegalStateException("Committed before 100 Continues");
                }
            }
            this.f64250x = false;
        }
        if (this.f64237g == null) {
            this.f64237g = new C20791m(this);
        }
        return this.f64237g;
    }

    /* renamed from: t */
    public ServletOutputStream m5035t() {
        if (this.f64241l == null) {
            this.f64241l = new C20677a();
        }
        return this.f64241l;
    }

    /* renamed from: a */
    public PrintWriter m5057a(String str) {
        m5035t();
        if (this.f64242m == null) {
            this.f64242m = new C20678b();
            if (this.f64232b.m3994t()) {
                this.f64243n = new C20612s(this.f64242m);
            } else {
                this.f64243n = new PrintWriter(this.f64242m) { // from class: org.eclipse.jetty.server.b.1
                    @Override // java.io.PrintWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                        synchronized (this.lock) {
                            try {
                                this.out.close();
                            } catch (IOException unused) {
                                setError();
                            }
                        }
                    }
                };
            }
        }
        this.f64242m.m4248a(str);
        return this.f64243n;
    }

    /* renamed from: u */
    public boolean m5034u() {
        return this.f64238h.mo5753m();
    }

    /* renamed from: v */
    public boolean m5033v() {
        return this.f64230C;
    }

    /* renamed from: w */
    public void mo4937w() {
        this.f64234d.mo5593o();
        this.f64234d.mo5592p();
        this.f64235e.m5704d();
        this.f64236f.m4148at();
        this.f64238h.mo5656d();
        this.f64238h.mo5758e();
        this.f64239i.m5704d();
        this.f64240k.m4037m();
        this.f64233c.m5606m();
        this.f64242m = null;
        this.f64230C = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0204, code lost:
        if (r16.f64232b != null) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0206, code lost:
        r7 = true;
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0195, code lost:
        if (r16.f64232b != null) goto L109;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0298 A[Catch: all -> 0x02a1, TryCatch #1 {all -> 0x02a1, blocks: (B:151:0x0287, B:153:0x0298, B:155:0x029e, B:156:0x02a0), top: B:220:0x0287 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo4637x() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 979
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.AbstractC20675b.mo4637x():void");
    }

    /* renamed from: a */
    public void m5049a(boolean z) throws IOException {
        if (!this.f64238h.mo5753m()) {
            this.f64238h.mo5767a(this.f64240k.mo3964T_(), this.f64240k.m4031s());
            try {
                if (this.f64250x && this.f64240k.mo3964T_() != 100) {
                    this.f64238h.mo5759c(false);
                }
                this.f64238h.mo5660a(this.f64239i, z);
            } catch (RuntimeException e) {
                AbstractC20904e eVar = f64225p;
                eVar.mo3414a("header full: " + e, new Object[0]);
                this.f64240k.mo4039i();
                this.f64238h.mo5656d();
                this.f64238h.mo5767a(500, (String) null);
                this.f64238h.mo5660a(this.f64239i, true);
                this.f64238h.mo5651v();
                throw new HttpException(500);
            }
        }
        if (z) {
            this.f64238h.mo5651v();
        }
    }

    /* renamed from: y */
    public void m5032y() throws IOException {
        if (!this.f64238h.mo5753m()) {
            this.f64238h.mo5767a(this.f64240k.mo3964T_(), this.f64240k.m4031s());
            try {
                this.f64238h.mo5660a(this.f64239i, true);
            } catch (RuntimeException e) {
                AbstractC20904e eVar = f64225p;
                eVar.mo3414a("header full: " + e, new Object[0]);
                f64225p.mo3393c(e);
                this.f64240k.mo4039i();
                this.f64238h.mo5656d();
                this.f64238h.mo5767a(500, (String) null);
                this.f64238h.mo5660a(this.f64239i, true);
                this.f64238h.mo5651v();
                throw new HttpException(500);
            }
        }
        this.f64238h.mo5651v();
    }

    /* renamed from: z */
    public void m5031z() throws IOException {
        try {
            m5049a(false);
            this.f64238h.mo5650w();
        } catch (IOException e) {
            if (!(e instanceof EofException)) {
                throw new EofException(e);
            }
        }
    }

    /* renamed from: A */
    public AbstractC20532c m5069A() {
        return this.f64238h;
    }

    /* renamed from: B */
    public boolean m5068B() {
        return this.f64244o > 0;
    }

    /* renamed from: C */
    public void m5067C() {
        this.f64244o++;
    }

    /* renamed from: D */
    public void m5066D() {
        this.f64244o--;
        if (this.f64241l != null) {
            this.f64241l.m4250e();
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: d */
    public boolean mo4531d() {
        return this.f64238h.mo5754l() && (this.f64234d.mo5598g() || this.f64229B);
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: e */
    public boolean mo4530e() {
        return this.f64236f.m4190X().mo4985i();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: f */
    public void mo4529f() {
        f64225p.mo3394c("closed {}", this);
    }

    /* renamed from: E */
    public boolean m5065E() {
        return this.f64250x;
    }

    /* renamed from: F */
    public boolean m5064F() {
        return this.f64251y;
    }

    /* renamed from: G */
    public int m5063G() {
        if (this.f64231a.mo4609ab() && this.f63967j.mo5378w() == this.f64231a.mo4602e()) {
            return this.f64231a.mo4601g();
        }
        if (this.f63967j.mo5378w() > 0) {
            return this.f63967j.mo5378w();
        }
        return this.f64231a.mo4602e();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20590c
    public String toString() {
        return String.format("%s,g=%s,p=%s,r=%d", super.toString(), this.f64238h, this.f64234d, Integer.valueOf(this.f64245s));
    }

    /* renamed from: a */
    protected void m5052a(AbstractC20592e eVar, AbstractC20592e eVar2, AbstractC20592e eVar3) throws IOException {
        AbstractC20592e c = eVar2.mo5453c();
        this.f64228A = false;
        this.f64249w = false;
        this.f64250x = false;
        this.f64251y = false;
        this.f64229B = false;
        this.f64248v = null;
        if (this.f64236f.m4156al() == 0) {
            this.f64236f.m4185a(System.currentTimeMillis());
        }
        this.f64236f.m4116q(eVar.toString());
        try {
            this.f64252z = false;
            int d = C20553l.f63657s.m5423d(eVar);
            if (d == 3) {
                this.f64252z = true;
                this.f64233c.m5622a(c.mo5365A(), c.mo5444j(), c.mo5441o());
            } else if (d != 8) {
                this.f64233c.m5622a(c.mo5365A(), c.mo5444j(), c.mo5441o());
            } else {
                this.f64233c.m5619b(c.mo5365A(), c.mo5444j(), c.mo5441o());
            }
            this.f64236f.m4176a(this.f64233c);
            if (eVar3 == null) {
                this.f64236f.m4112s("");
                this.f64247u = 9;
                return;
            }
            C20594f.C20595a a = C20559q.f63758g.m5430a(eVar3);
            if (a != null) {
                this.f64247u = C20559q.f63758g.m5423d(a);
                if (this.f64247u <= 0) {
                    this.f64247u = 10;
                }
                this.f64236f.m4112s(a.toString());
                return;
            }
            throw new HttpException(400, null);
        } catch (Exception e) {
            f64225p.mo3393c(e);
            if (e instanceof HttpException) {
                throw ((HttpException) e);
            }
            throw new HttpException(400, null, e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
        if (r0 != 40) goto L37;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void m5053a(org.eclipse.jetty.p561io.AbstractC20592e r8, org.eclipse.jetty.p561io.AbstractC20592e r9) throws java.io.IOException {
        /*
            r7 = this;
            org.eclipse.jetty.http.k r0 = org.eclipse.jetty.http.C20552k.f63577bt
            int r0 = r0.m5423d(r8)
            r1 = 16
            if (r0 == r1) goto L8a
            r1 = 21
            if (r0 == r1) goto L83
            r1 = 24
            r2 = 1
            if (r0 == r1) goto L21
            r1 = 27
            if (r0 == r1) goto L1d
            r1 = 40
            if (r0 == r1) goto L83
            goto L96
        L1d:
            r7.f64228A = r2
            goto L96
        L21:
            int r0 = r7.f64247u
            r1 = 11
            if (r0 < r1) goto L96
            org.eclipse.jetty.http.j r0 = org.eclipse.jetty.http.C20551j.f63448w
            org.eclipse.jetty.io.e r9 = r0.m5426b(r9)
            org.eclipse.jetty.http.j r0 = org.eclipse.jetty.http.C20551j.f63448w
            int r0 = r0.m5423d(r9)
            r1 = 6
            if (r0 == r1) goto L7c
            r3 = 7
            if (r0 == r3) goto L75
            java.lang.String r0 = r9.toString()
            java.lang.String r4 = ","
            java.lang.String[] r0 = r0.split(r4)
            r4 = 0
        L44:
            if (r0 == 0) goto L96
            int r5 = r0.length
            if (r4 >= r5) goto L96
            org.eclipse.jetty.http.j r5 = org.eclipse.jetty.http.C20551j.f63448w
            r6 = r0[r4]
            java.lang.String r6 = r6.trim()
            org.eclipse.jetty.io.f$a r5 = r5.m5432a(r6)
            if (r5 != 0) goto L5a
            r7.f64249w = r2
            goto L72
        L5a:
            int r5 = r5.m5422C()
            if (r5 == r1) goto L6c
            if (r5 == r3) goto L65
            r7.f64249w = r2
            goto L72
        L65:
            org.eclipse.jetty.http.c r5 = r7.f64238h
            boolean r5 = r5 instanceof org.eclipse.jetty.http.C20548i
            r7.f64251y = r5
            goto L72
        L6c:
            org.eclipse.jetty.http.c r5 = r7.f64238h
            boolean r5 = r5 instanceof org.eclipse.jetty.http.C20548i
            r7.f64250x = r5
        L72:
            int r4 = r4 + 1
            goto L44
        L75:
            org.eclipse.jetty.http.c r0 = r7.f64238h
            boolean r0 = r0 instanceof org.eclipse.jetty.http.C20548i
            r7.f64251y = r0
            goto L96
        L7c:
            org.eclipse.jetty.http.c r0 = r7.f64238h
            boolean r0 = r0 instanceof org.eclipse.jetty.http.C20548i
            r7.f64250x = r0
            goto L96
        L83:
            org.eclipse.jetty.http.j r0 = org.eclipse.jetty.http.C20551j.f63448w
            org.eclipse.jetty.io.e r9 = r0.m5426b(r9)
            goto L96
        L8a:
            org.eclipse.jetty.io.f r0 = org.eclipse.jetty.http.C20560r.f63811o
            org.eclipse.jetty.io.e r9 = r0.m5426b(r9)
            java.lang.String r0 = org.eclipse.jetty.http.C20560r.m5601a(r9)
            r7.f64248v = r0
        L96:
            org.eclipse.jetty.http.h r0 = r7.f64235e
            r0.m5711b(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.AbstractC20675b.m5053a(org.eclipse.jetty.io.e, org.eclipse.jetty.io.e):void");
    }

    /* renamed from: H */
    protected void m5062H() throws IOException {
        if (this.f63967j.mo5390f()) {
            this.f63967j.mo4644j();
            return;
        }
        this.f64245s++;
        this.f64238h.mo5760c(this.f64247u);
        switch (this.f64247u) {
            case 10:
                this.f64238h.mo5761b(this.f64252z);
                if (this.f64234d.mo5595j()) {
                    this.f64239i.m5711b(C20552k.f63532bA, C20551j.f63419B);
                    this.f64238h.mo5759c(true);
                } else if (C20553l.f63646h.equals(this.f64236f.mo3989E())) {
                    this.f64238h.mo5759c(true);
                    this.f64234d.mo5599b(true);
                }
                if (this.f64232b.m3997n()) {
                    this.f64238h.mo5763a(this.f64236f.m4155am());
                    break;
                }
                break;
            case 11:
                this.f64238h.mo5761b(this.f64252z);
                if (!this.f64234d.mo5595j()) {
                    this.f64239i.m5711b(C20552k.f63532bA, C20551j.f63449x);
                    this.f64238h.mo5759c(false);
                }
                if (this.f64232b.m3997n()) {
                    this.f64238h.mo5763a(this.f64236f.m4155am());
                }
                if (!this.f64228A) {
                    f64225p.mo3394c("!host {}", this);
                    this.f64238h.mo5767a(400, (String) null);
                    this.f64239i.m5719a(C20552k.f63532bA, C20551j.f63449x);
                    this.f64238h.mo5660a(this.f64239i, true);
                    this.f64238h.mo5651v();
                    return;
                } else if (this.f64249w) {
                    f64225p.mo3394c("!expectation {}", this);
                    this.f64238h.mo5767a(417, (String) null);
                    this.f64239i.m5719a(C20552k.f63532bA, C20551j.f63449x);
                    this.f64238h.mo5660a(this.f64239i, true);
                    this.f64238h.mo5651v();
                    return;
                }
                break;
        }
        String str = this.f64248v;
        if (str != null) {
            this.f64236f.m4122n(str);
        }
        if ((((C20554m) this.f64234d).m5646a() > 0 || ((C20554m) this.f64234d).m5635f()) && !this.f64250x) {
            this.f64229B = true;
        } else {
            mo4637x();
        }
    }

    /* renamed from: a */
    protected void m5054a(AbstractC20592e eVar) throws IOException {
        if (this.f64229B) {
            this.f64229B = false;
            mo4637x();
        }
    }

    /* renamed from: b */
    public void m5047b(long j) throws IOException {
        if (this.f64229B) {
            this.f64229B = false;
            mo4637x();
        }
    }

    /* renamed from: I */
    public void m5061I() {
        this.f64230C = true;
    }

    /* renamed from: org.eclipse.jetty.server.b$c */
    /* loaded from: classes.dex */
    private class C20679c extends C20554m.AbstractC20555a {
        private C20679c() {
        }

        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: a */
        public void mo5021a(AbstractC20592e eVar, AbstractC20592e eVar2, AbstractC20592e eVar3) throws IOException {
            AbstractC20675b.this.m5052a(eVar, eVar2, eVar3);
        }

        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: a */
        public void mo5022a(AbstractC20592e eVar, AbstractC20592e eVar2) throws IOException {
            AbstractC20675b.this.m5053a(eVar, eVar2);
        }

        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: a */
        public void mo5026a() throws IOException {
            AbstractC20675b.this.m5062H();
        }

        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: a */
        public void mo5024a(AbstractC20592e eVar) throws IOException {
            AbstractC20675b.this.m5054a(eVar);
        }

        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: a */
        public void mo5025a(long j) throws IOException {
            AbstractC20675b.this.m5047b(j);
        }

        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: a */
        public void mo5023a(AbstractC20592e eVar, int i, AbstractC20592e eVar2) {
            if (AbstractC20675b.f64225p.mo3403b()) {
                AbstractC20904e eVar3 = AbstractC20675b.f64225p;
                eVar3.mo3394c("Bad request!: " + eVar + ConstantUtils.PLACEHOLDER_STR_ONE + i + ConstantUtils.PLACEHOLDER_STR_ONE + eVar2, new Object[0]);
            }
        }

        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: b */
        public void mo5020b() {
            AbstractC20675b.this.m5061I();
        }
    }

    /* renamed from: org.eclipse.jetty.server.b$a */
    /* loaded from: classes.dex */
    public class C20677a extends C20792n {
        C20677a() {
            super(AbstractC20675b.this);
        }

        @Override // org.eclipse.jetty.server.C20792n, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!m4251d()) {
                if (AbstractC20675b.this.m5068B() || this.f64669c.mo5753m()) {
                    AbstractC20675b.this.m5031z();
                } else {
                    AbstractC20675b.this.m5049a(true);
                }
                super.close();
            }
        }

        @Override // org.eclipse.jetty.server.C20792n, java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            if (!this.f64669c.mo5753m()) {
                AbstractC20675b.this.m5049a(false);
            }
            super.flush();
        }

        @Override // org.eclipse.jetty.server.C20792n, javax.servlet.ServletOutputStream
        /* renamed from: a */
        public void mo4027a(String str) throws IOException {
            if (!m4251d()) {
                AbstractC20675b.this.m5057a((String) null).print(str);
                return;
            }
            throw new IOException("Closed");
        }

        /* renamed from: a */
        public void m5028a(AbstractC20592e eVar) throws IOException {
            ((C20548i) this.f64669c).m5657b(eVar);
        }

        /* renamed from: a */
        public void m5029a(Object obj) throws IOException {
            if (m4251d()) {
                throw new IOException("Closed");
            } else if (!this.f64669c.mo5751t()) {
                AbstractC20925e eVar = null;
                if (obj instanceof AbstractC20535f) {
                    AbstractC20535f fVar = (AbstractC20535f) obj;
                    AbstractC20592e a = fVar.mo4070a();
                    if (a != null && !AbstractC20675b.this.f64239i.m5722a(C20552k.f63547bP)) {
                        String o = AbstractC20675b.this.f64240k.m4035o();
                        if (o == null) {
                            AbstractC20675b.this.f64239i.m5711b(C20552k.f63547bP, a);
                        } else if (a instanceof C20594f.C20595a) {
                            C20594f.C20595a a2 = ((C20594f.C20595a) a).m5421a((Object) o);
                            if (a2 != null) {
                                AbstractC20675b.this.f64239i.m5719a(C20552k.f63547bP, a2);
                            } else {
                                C20538h hVar = AbstractC20675b.this.f64239i;
                                AbstractC20592e eVar2 = C20552k.f63547bP;
                                hVar.m5720a(eVar2, a + ";charset=" + C20966r.m3014a(o, ";= "));
                            }
                        } else {
                            C20538h hVar2 = AbstractC20675b.this.f64239i;
                            AbstractC20592e eVar3 = C20552k.f63547bP;
                            hVar2.m5720a(eVar3, a + ";charset=" + C20966r.m3014a(o, ";= "));
                        }
                    }
                    if (fVar.mo4064g() > 0) {
                        AbstractC20675b.this.f64239i.m5721a(C20552k.f63583bz, fVar.mo4064g());
                    }
                    AbstractC20592e b = fVar.mo4069b();
                    long b2 = fVar.mo4065f().mo3327b();
                    if (b != null) {
                        AbstractC20675b.this.f64239i.m5719a(C20552k.f63549bR, b);
                    } else if (!(fVar.mo4065f() == null || b2 == -1)) {
                        AbstractC20675b.this.f64239i.m5705c(C20552k.f63549bR, b2);
                    }
                    AbstractC20592e e = fVar.mo4066e();
                    if (e != null) {
                        AbstractC20675b.this.f64239i.m5719a(C20552k.f63603cp, e);
                    }
                    AbstractC20592e d = (AbstractC20675b.this.f64231a instanceof AbstractC20690d) && ((AbstractC20690d) AbstractC20675b.this.f64231a).mo4949ag() && !(AbstractC20675b.this.f64231a instanceof AbstractC20722c) ? fVar.mo4067d() : fVar.mo4068c();
                    obj = d == null ? fVar.mo4063h() : d;
                } else if (obj instanceof AbstractC20925e) {
                    eVar = (AbstractC20925e) obj;
                    AbstractC20675b.this.f64239i.m5705c(C20552k.f63549bR, eVar.mo3327b());
                    obj = eVar.mo3322f();
                }
                if (obj instanceof AbstractC20592e) {
                    this.f64669c.mo5659a((AbstractC20592e) obj, true);
                    AbstractC20675b.this.m5049a(true);
                } else if (obj instanceof InputStream) {
                    InputStream inputStream = (InputStream) obj;
                    try {
                        int a3 = this.f64669c.m5797h().mo5407a(inputStream, this.f64669c.mo5653q());
                        while (a3 >= 0) {
                            this.f64669c.m5792r();
                            AbstractC20675b.this.f64241l.flush();
                            a3 = this.f64669c.m5797h().mo5407a(inputStream, this.f64669c.mo5653q());
                        }
                        this.f64669c.m5792r();
                        AbstractC20675b.this.f64241l.flush();
                        if (eVar != null) {
                            eVar.aq_();
                        } else {
                            inputStream.close();
                        }
                    } catch (Throwable th) {
                        if (eVar != null) {
                            eVar.aq_();
                        } else {
                            inputStream.close();
                        }
                        throw th;
                    }
                } else {
                    throw new IllegalArgumentException("unknown content type?");
                }
            } else {
                throw new IllegalStateException("!empty");
            }
        }
    }

    /* renamed from: org.eclipse.jetty.server.b$b */
    /* loaded from: classes.dex */
    public class C20678b extends C20793o {
        C20678b() {
            super(AbstractC20675b.this.f64241l);
        }
    }
}
