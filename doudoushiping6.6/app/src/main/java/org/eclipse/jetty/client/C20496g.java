package org.eclipse.jetty.client;

import java.io.IOException;
import java.io.InputStream;
import java.net.UnknownHostException;
import java.util.Enumeration;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.net.ssl.SSLContext;
import org.eclipse.jetty.client.p557a.AbstractC20478a;
import org.eclipse.jetty.client.p557a.AbstractC20484g;
import org.eclipse.jetty.http.AbstractC20533d;
import org.eclipse.jetty.http.C20534e;
import org.eclipse.jetty.http.C20556n;
import org.eclipse.jetty.p561io.Buffers;
import org.eclipse.jetty.util.AbstractC20898c;
import org.eclipse.jetty.util.C20908d;
import org.eclipse.jetty.util.p573b.AbstractC20893e;
import org.eclipse.jetty.util.p573b.AbstractC20896h;
import org.eclipse.jetty.util.p573b.C20886b;
import org.eclipse.jetty.util.p577f.C20932c;
import org.eclipse.jetty.util.p579h.AbstractC20944d;
import org.eclipse.jetty.util.p579h.C20946e;
import org.eclipse.jetty.util.p579h.ExecutorC20939b;

/* renamed from: org.eclipse.jetty.client.g */
/* loaded from: classes.dex */
public class C20496g extends C20886b implements AbstractC20533d, AbstractC20893e, AbstractC20898c {

    /* renamed from: a */
    public static final int f63099a = 0;

    /* renamed from: b */
    public static final int f63100b = 2;

    /* renamed from: c */
    AbstractC20944d f63101c;

    /* renamed from: d */
    AbstractC20498a f63102d;

    /* renamed from: e */
    private int f63103e;

    /* renamed from: f */
    private boolean f63104f;

    /* renamed from: g */
    private boolean f63105g;

    /* renamed from: h */
    private int f63106h;

    /* renamed from: i */
    private int f63107i;

    /* renamed from: j */
    private ConcurrentMap<C20487b, C20500h> f63108j;

    /* renamed from: k */
    private long f63109k;

    /* renamed from: l */
    private long f63110l;

    /* renamed from: m */
    private int f63111m;

    /* renamed from: n */
    private C20946e f63112n;

    /* renamed from: o */
    private C20946e f63113o;

    /* renamed from: p */
    private C20487b f63114p;

    /* renamed from: q */
    private AbstractC20478a f63115q;

    /* renamed from: r */
    private Set<String> f63116r;

    /* renamed from: s */
    private int f63117s;

    /* renamed from: t */
    private int f63118t;

    /* renamed from: u */
    private LinkedList<String> f63119u;

    /* renamed from: v */
    private final C20932c f63120v;

    /* renamed from: w */
    private AbstractC20484g f63121w;

    /* renamed from: x */
    private C20908d f63122x;

    /* renamed from: y */
    private final C20534e f63123y;

    /* renamed from: org.eclipse.jetty.client.g$a */
    /* loaded from: classes.dex */
    interface AbstractC20498a extends AbstractC20896h {
        /* renamed from: a */
        void mo5832a(C20500h hVar) throws IOException;
    }

    /* renamed from: U */
    private void m5952U() {
        if (this.f63103e == 0) {
            this.f63123y.m5748a(Buffers.Type.BYTE_ARRAY);
            this.f63123y.m5747b(Buffers.Type.BYTE_ARRAY);
            this.f63123y.m5746c(Buffers.Type.BYTE_ARRAY);
            this.f63123y.m5745d(Buffers.Type.BYTE_ARRAY);
            return;
        }
        this.f63123y.m5748a(Buffers.Type.DIRECT);
        this.f63123y.m5747b(this.f63104f ? Buffers.Type.DIRECT : Buffers.Type.INDIRECT);
        this.f63123y.m5746c(Buffers.Type.DIRECT);
        this.f63123y.m5745d(this.f63104f ? Buffers.Type.DIRECT : Buffers.Type.INDIRECT);
    }

    public C20496g() {
        this(new C20932c());
    }

    public C20496g(C20932c cVar) {
        this.f63103e = 2;
        this.f63104f = true;
        this.f63105g = true;
        this.f63106h = Integer.MAX_VALUE;
        this.f63107i = Integer.MAX_VALUE;
        this.f63108j = new ConcurrentHashMap();
        this.f63109k = 20000L;
        this.f63110l = 320000L;
        this.f63111m = 75000;
        this.f63112n = new C20946e();
        this.f63113o = new C20946e();
        this.f63117s = 3;
        this.f63118t = 20;
        this.f63122x = new C20908d();
        this.f63123y = new C20534e();
        this.f63120v = cVar;
        mo3492a(this.f63120v);
        mo3492a(this.f63123y);
    }

    /* renamed from: a */
    public boolean m5950a() {
        return this.f63105g;
    }

    /* renamed from: a */
    public void m5936a(boolean z) {
        this.f63105g = z;
    }

    /* renamed from: a */
    public void m5940a(C20504k kVar) throws IOException {
        boolean a = C20556n.f63713d.mo5405a(kVar.getScheme());
        kVar.setStatus(1);
        m5942a(kVar.getAddress(), a).m5880a(kVar);
    }

    /* renamed from: b */
    public AbstractC20944d m5935b() {
        return this.f63101c;
    }

    /* renamed from: a */
    public void m5939a(AbstractC20944d dVar) {
        mo3485b(this.f63101c);
        this.f63101c = dVar;
        mo3492a((Object) this.f63101c);
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: a */
    public Object mo3385a(String str) {
        return this.f63122x.mo3385a(str);
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: c */
    public Enumeration mo3379c() {
        return this.f63122x.mo3379c();
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: b */
    public void mo3381b(String str) {
        this.f63122x.mo3381b(str);
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: a */
    public void mo3384a(String str, Object obj) {
        this.f63122x.mo3384a(str, obj);
    }

    @Override // org.eclipse.jetty.util.AbstractC20898c
    /* renamed from: d */
    public void mo3378d() {
        this.f63122x.mo3378d();
    }

    /* renamed from: a */
    public C20500h m5942a(C20487b bVar, boolean z) throws IOException {
        Set<String> set;
        if (bVar != null) {
            C20500h hVar = this.f63108j.get(bVar);
            if (hVar != null) {
                return hVar;
            }
            C20500h hVar2 = new C20500h(this, bVar, z);
            if (this.f63114p != null && ((set = this.f63116r) == null || !set.contains(bVar.m5978a()))) {
                hVar2.m5882a(this.f63114p);
                AbstractC20478a aVar = this.f63115q;
                if (aVar != null) {
                    hVar2.m5886a(aVar);
                }
            }
            C20500h putIfAbsent = this.f63108j.putIfAbsent(bVar, hVar2);
            return putIfAbsent != null ? putIfAbsent : hVar2;
        }
        throw new UnknownHostException("Remote socket address cannot be null.");
    }

    /* renamed from: a */
    public void m5938a(C20946e.C20947a aVar) {
        this.f63112n.m3137a(aVar);
    }

    /* renamed from: a */
    public void m5937a(C20946e.C20947a aVar, long j) {
        C20946e eVar = this.f63112n;
        eVar.m3136a(aVar, j - eVar.m3139a());
    }

    /* renamed from: b */
    public void m5930b(C20946e.C20947a aVar) {
        this.f63113o.m3137a(aVar);
    }

    /* renamed from: c */
    public void m5926c(C20946e.C20947a aVar) {
        aVar.m3115e();
    }

    /* renamed from: e */
    public boolean m5923e() {
        return this.f63104f;
    }

    /* renamed from: a */
    public void m5944a(AbstractC20484g gVar) {
        this.f63121w = gVar;
    }

    /* renamed from: f */
    public AbstractC20484g m5920f() {
        return this.f63121w;
    }

    /* renamed from: g */
    public boolean m5917g() {
        return this.f63121w != null;
    }

    /* renamed from: c */
    public void m5927c(String str) {
        if (this.f63119u == null) {
            this.f63119u = new LinkedList<>();
        }
        this.f63119u.add(str);
    }

    /* renamed from: h */
    public LinkedList<String> m5914h() {
        return this.f63119u;
    }

    /* renamed from: b */
    public void m5929b(boolean z) {
        this.f63104f = z;
        m5952U();
    }

    /* renamed from: i */
    public int m5912i() {
        return this.f63103e;
    }

    /* renamed from: a */
    public void m5949a(int i) {
        this.f63103e = i;
        m5952U();
    }

    /* renamed from: j */
    public int m5910j() {
        return this.f63106h;
    }

    /* renamed from: b */
    public void m5934b(int i) {
        this.f63106h = i;
    }

    /* renamed from: k */
    public int m5908k() {
        return this.f63107i;
    }

    /* renamed from: c */
    public void m5928c(int i) {
        this.f63107i = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        m5952U();
        this.f63112n.m3138a(this.f63110l);
        this.f63112n.m3134b();
        this.f63113o.m3138a(this.f63109k);
        this.f63113o.m3134b();
        if (this.f63101c == null) {
            C20499b bVar = new C20499b();
            bVar.mo3143c(16);
            bVar.m3176a(true);
            bVar.m3178a("HttpClient");
            this.f63101c = bVar;
            m3491a((Object) this.f63101c, true);
        }
        this.f63102d = this.f63103e == 2 ? new C20510m(this) : new C20514n(this);
        m3491a((Object) this.f63102d, true);
        super.doStart();
        this.f63101c.dispatch(new Runnable() { // from class: org.eclipse.jetty.client.g.1
            @Override // java.lang.Runnable
            public void run() {
                while (C20496g.this.isRunning()) {
                    C20496g.this.f63112n.m3130c(System.currentTimeMillis());
                    C20496g.this.f63113o.m3130c(C20496g.this.f63112n.m3131c());
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        for (C20500h hVar : this.f63108j.values()) {
            hVar.m5858p();
        }
        this.f63112n.m3127f();
        this.f63113o.m3127f();
        super.doStop();
        AbstractC20944d dVar = this.f63101c;
        if (dVar instanceof C20499b) {
            mo3485b(dVar);
            this.f63101c = null;
        }
        mo3485b(this.f63102d);
    }

    /* renamed from: l */
    protected SSLContext m5906l() {
        return this.f63120v.m3308C();
    }

    /* renamed from: n */
    public C20932c m5903n() {
        return this.f63120v;
    }

    /* renamed from: o */
    public long m5901o() {
        return this.f63109k;
    }

    /* renamed from: a */
    public void m5948a(long j) {
        this.f63109k = j;
    }

    @Deprecated
    /* renamed from: p */
    public int m5899p() {
        return Long.valueOf(m5951U_()).intValue();
    }

    @Deprecated
    /* renamed from: d */
    public void m5925d(int i) {
        m5933b(i);
    }

    /* renamed from: U_ */
    public long m5951U_() {
        return this.f63110l;
    }

    /* renamed from: b */
    public void m5933b(long j) {
        this.f63110l = j;
    }

    /* renamed from: r */
    public int m5898r() {
        return this.f63111m;
    }

    /* renamed from: e */
    public void m5922e(int i) {
        this.f63111m = i;
    }

    /* renamed from: s */
    public C20487b m5897s() {
        return this.f63114p;
    }

    /* renamed from: a */
    public void m5943a(C20487b bVar) {
        this.f63114p = bVar;
    }

    /* renamed from: t */
    public AbstractC20478a m5896t() {
        return this.f63115q;
    }

    /* renamed from: a */
    public void m5945a(AbstractC20478a aVar) {
        this.f63115q = aVar;
    }

    /* renamed from: u */
    public boolean m5895u() {
        return this.f63114p != null;
    }

    /* renamed from: v */
    public Set<String> m5894v() {
        return this.f63116r;
    }

    /* renamed from: a */
    public void m5946a(Set<String> set) {
        this.f63116r = set;
    }

    /* renamed from: w */
    public int m5893w() {
        return this.f63117s;
    }

    /* renamed from: f */
    public void m5919f(int i) {
        this.f63117s = i;
    }

    /* renamed from: x */
    public int m5892x() {
        return this.f63118t;
    }

    /* renamed from: g */
    public void m5916g(int i) {
        this.f63118t = i;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: y */
    public int mo5109y() {
        return this.f63123y.mo5109y();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: h */
    public void mo5130h(int i) {
        this.f63123y.mo5130h(i);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: z */
    public int mo5108z() {
        return this.f63123y.mo5108z();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: i */
    public void mo5127i(int i) {
        this.f63123y.mo5127i(i);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: A */
    public int mo5165A() {
        return this.f63123y.mo5165A();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: j */
    public void mo5124j(int i) {
        this.f63123y.mo5124j(i);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: B */
    public int mo5164B() {
        return this.f63123y.mo5164B();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: k */
    public void mo5122k(int i) {
        this.f63123y.mo5122k(i);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: C */
    public Buffers.Type mo5163C() {
        return this.f63123y.mo5163C();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: D */
    public Buffers.Type mo5162D() {
        return this.f63123y.mo5162D();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: E */
    public Buffers.Type mo5161E() {
        return this.f63123y.mo5161E();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: F */
    public Buffers.Type mo5160F() {
        return this.f63123y.mo5160F();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: a */
    public void mo5152a(Buffers buffers) {
        this.f63123y.mo5152a(buffers);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: b */
    public void mo5145b(Buffers buffers) {
        this.f63123y.mo5145b(buffers);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: G */
    public Buffers mo5159G() {
        return this.f63123y.mo5159G();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: H */
    public Buffers mo5158H() {
        return this.f63123y.mo5158H();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: l */
    public void mo5120l(int i) {
        this.f63123y.mo5120l(i);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: I */
    public int mo5157I() {
        return this.f63123y.mo5157I();
    }

    @Deprecated
    /* renamed from: J */
    public String m5963J() {
        return this.f63120v.m3242k();
    }

    @Deprecated
    /* renamed from: d */
    public void m5924d(String str) {
        this.f63120v.m3256f(str);
    }

    @Deprecated
    /* renamed from: K */
    public InputStream m5962K() {
        return this.f63120v.m3236n();
    }

    @Deprecated
    /* renamed from: a */
    public void m5947a(InputStream inputStream) {
        this.f63120v.m3278b(inputStream);
    }

    @Deprecated
    /* renamed from: L */
    public String m5961L() {
        return this.f63120v.m3261e();
    }

    @Deprecated
    /* renamed from: e */
    public void m5921e(String str) {
        this.f63120v.m3291a(str);
    }

    @Deprecated
    /* renamed from: M */
    public InputStream m5960M() {
        return this.f63120v.m3247i();
    }

    @Deprecated
    /* renamed from: b */
    public void m5932b(InputStream inputStream) {
        this.f63120v.m3293a(inputStream);
    }

    @Deprecated
    /* renamed from: f */
    public void m5918f(String str) {
        this.f63120v.m3246i(str);
    }

    @Deprecated
    /* renamed from: g */
    public void m5915g(String str) {
        this.f63120v.m3243j(str);
    }

    @Deprecated
    /* renamed from: h */
    public void m5913h(String str) {
        this.f63120v.m3241k(str);
    }

    @Deprecated
    /* renamed from: N */
    public String m5959N() {
        return this.f63120v.m3250h();
    }

    @Deprecated
    /* renamed from: i */
    public void m5911i(String str) {
        this.f63120v.m3264d(str);
    }

    @Deprecated
    /* renamed from: O */
    public String m5958O() {
        return this.f63120v.m3238m();
    }

    @Deprecated
    /* renamed from: j */
    public void m5909j(String str) {
        this.f63120v.m3249h(str);
    }

    @Deprecated
    /* renamed from: P */
    public String m5957P() {
        return this.f63120v.m3220x();
    }

    @Deprecated
    /* renamed from: k */
    public void m5907k(String str) {
        this.f63120v.m3233o(str);
    }

    @Deprecated
    /* renamed from: Q */
    public String m5956Q() {
        return this.f63120v.m3219y();
    }

    @Deprecated
    /* renamed from: l */
    public void m5905l(String str) {
        this.f63120v.m3231p(str);
    }

    @Deprecated
    /* renamed from: R */
    public String m5955R() {
        return this.f63120v.m3222v();
    }

    @Deprecated
    /* renamed from: m */
    public void m5904m(String str) {
        this.f63120v.m3237m(str);
    }

    @Deprecated
    /* renamed from: S */
    public String m5954S() {
        return this.f63120v.m3223u();
    }

    @Deprecated
    /* renamed from: n */
    public void m5902n(String str) {
        this.f63120v.m3239l(str);
    }

    @Deprecated
    /* renamed from: T */
    public String m5953T() {
        return this.f63120v.m3221w();
    }

    @Deprecated
    /* renamed from: o */
    public void m5900o(String str) {
        this.f63120v.m3235n(str);
    }

    /* renamed from: org.eclipse.jetty.client.g$b */
    /* loaded from: classes.dex */
    private static class C20499b extends ExecutorC20939b {
        private C20499b() {
        }
    }
}
