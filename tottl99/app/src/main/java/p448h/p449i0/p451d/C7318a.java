package p448h.p449i0.p451d;

import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import p423f.p426c0.C7095p;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.AbstractC7291e;
import p448h.AbstractC7296f0;
import p448h.AbstractC7511s;
import p448h.AbstractC7530x;
import p448h.C7273c;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.C7523v;
import p448h.EnumC7271b0;
import p448h.p449i0.C7313b;
import p448h.p449i0.p451d.C7322c;
import p448h.p449i0.p453f.C7350e;
import p448h.p449i0.p454g.C7374e;
import p448h.p449i0.p454g.C7375f;
import p448h.p449i0.p454g.C7377h;
import p462i.AbstractC7543b0;
import p462i.AbstractC7560g;
import p462i.AbstractC7561h;
import p462i.AbstractC7583z;
import p462i.C7545c0;
import p462i.C7557f;
import p462i.C7570p;

/* renamed from: h.i0.d.a */
/* loaded from: classes2.dex */
public final class C7318a implements AbstractC7530x {

    /* renamed from: a */
    public static final C7319a f26718a = new C7319a(null);

    /* renamed from: c */
    private final C7273c f26719c;

    /* renamed from: h.i0.d.a$a */
    /* loaded from: classes2.dex */
    public static final class C7319a {
        private C7319a() {
        }

        public /* synthetic */ C7319a(C7229g c7229g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public final C7523v m31030c(C7523v c7523v, C7523v c7523v2) {
            boolean m30315m;
            boolean m30328z;
            C7523v.C7524a c7524a = new C7523v.C7524a();
            int size = c7523v.size();
            for (int i = 0; i < size; i++) {
                String mo25865c = c7523v.mo25865c(i);
                String mo25868f = c7523v.mo25868f(i);
                m30315m = C7095p.m30315m("Warning", mo25865c, true);
                if (m30315m) {
                    m30328z = C7095p.m30328z(mo25868f, SdkVersion.MINI_VERSION, false, 2, null);
                    if (m30328z) {
                    }
                }
                if (m31031d(mo25865c) || !m31032e(mo25865c) || c7523v2.mo25864b(mo25865c) == null) {
                    c7524a.mo25877d(mo25865c, mo25868f);
                }
            }
            int size2 = c7523v2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String mo25865c2 = c7523v2.mo25865c(i2);
                if (!m31031d(mo25865c2) && m31032e(mo25865c2)) {
                    c7524a.mo25877d(mo25865c2, c7523v2.mo25868f(i2));
                }
            }
            return c7524a.mo25879f();
        }

        /* renamed from: d */
        private final boolean m31031d(String str) {
            boolean m30315m;
            boolean m30315m2;
            boolean m30315m3;
            m30315m = C7095p.m30315m("Content-Length", str, true);
            if (!m30315m) {
                m30315m2 = C7095p.m30315m("Content-Encoding", str, true);
                if (m30315m2) {
                    return true;
                }
                m30315m3 = C7095p.m30315m("Content-Type", str, true);
                return m30315m3;
            }
            return true;
        }

        /* renamed from: e */
        private final boolean m31032e(String str) {
            boolean m30315m;
            boolean m30315m2;
            boolean m30315m3;
            boolean m30315m4;
            boolean m30315m5;
            boolean m30315m6;
            boolean m30315m7;
            boolean m30315m8;
            m30315m = C7095p.m30315m("Connection", str, true);
            if (!m30315m) {
                m30315m2 = C7095p.m30315m("Keep-Alive", str, true);
                if (!m30315m2) {
                    m30315m3 = C7095p.m30315m("Proxy-Authenticate", str, true);
                    if (!m30315m3) {
                        m30315m4 = C7095p.m30315m("Proxy-Authorization", str, true);
                        if (!m30315m4) {
                            m30315m5 = C7095p.m30315m("TE", str, true);
                            if (!m30315m5) {
                                m30315m6 = C7095p.m30315m("Trailers", str, true);
                                if (!m30315m6) {
                                    m30315m7 = C7095p.m30315m("Transfer-Encoding", str, true);
                                    if (!m30315m7) {
                                        m30315m8 = C7095p.m30315m("Upgrade", str, true);
                                        if (!m30315m8) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public final C7293e0 m31033f(C7293e0 c7293e0) {
            return (c7293e0 != null ? c7293e0.mo25253b() : null) != null ? c7293e0.mo25247M().mo25259b(null).mo25260c() : c7293e0;
        }
    }

    /* renamed from: h.i0.d.a$b */
    /* loaded from: classes2.dex */
    public static final class C7320b implements AbstractC7543b0 {

        /* renamed from: a */
        private boolean f26720a;

        /* renamed from: b */
        final /* synthetic */ AbstractC7561h f26721b;

        /* renamed from: c */
        final /* synthetic */ AbstractC7321b f26722c;

        /* renamed from: d */
        final /* synthetic */ AbstractC7560g f26723d;

        C7320b(AbstractC7561h abstractC7561h, AbstractC7321b abstractC7321b, AbstractC7560g abstractC7560g) {
            this.f26721b = abstractC7561h;
            this.f26722c = abstractC7321b;
            this.f26723d = abstractC7560g;
        }

        @Override // p462i.AbstractC7543b0
        /* renamed from: c */
        public long mo25333c(C7557f c7557f, long j) {
            C7234l.m30617e(c7557f, "sink");
            try {
                long mo25333c = this.f26721b.mo25333c(c7557f, j);
                if (mo25333c != -1) {
                    c7557f.mo25972D(this.f26723d.mo25998e(), c7557f.mo25987X() - mo25333c, mo25333c);
                    this.f26723d.mo26007i();
                    return mo25333c;
                }
                if (!this.f26720a) {
                    this.f26720a = true;
                    this.f26723d.close();
                }
                return -1L;
            } catch (IOException e) {
                if (!this.f26720a) {
                    this.f26720a = true;
                    this.f26722c.mo25178a();
                }
                throw e;
            }
        }

        @Override // p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f26720a && !C7313b.m31014p(this, 100, TimeUnit.MILLISECONDS)) {
                this.f26720a = true;
                this.f26722c.mo25178a();
            }
            this.f26721b.close();
        }

        @Override // p462i.AbstractC7543b0
        /* renamed from: f */
        public C7545c0 mo25334f() {
            return this.f26721b.mo25334f();
        }
    }

    public C7318a(C7273c c7273c) {
        this.f26719c = c7273c;
    }

    /* renamed from: a */
    private final C7293e0 m31027a(AbstractC7321b abstractC7321b, C7293e0 c7293e0) {
        if (abstractC7321b == null) {
            return c7293e0;
        }
        AbstractC7583z mo25179b = abstractC7321b.mo25179b();
        AbstractC7296f0 mo25253b = c7293e0.mo25253b();
        C7234l.m30615c(mo25253b);
        C7320b c7320b = new C7320b(mo25253b.source(), abstractC7321b, C7570p.m32193c(mo25179b));
        return c7293e0.mo25247M().mo25259b(new C7377h(C7293e0.m30890H(c7293e0, "Content-Type", null, 2, null), c7293e0.mo25253b().contentLength(), C7570p.m32194d(c7320b))).mo25260c();
    }

    @Override // p448h.AbstractC7530x
    public C7293e0 intercept(AbstractC7530x.AbstractC7531a abstractC7531a) {
        AbstractC7511s abstractC7511s;
        AbstractC7296f0 mo25253b;
        AbstractC7296f0 mo25253b2;
        C7234l.m30617e(abstractC7531a, "chain");
        AbstractC7291e call = abstractC7531a.call();
        C7273c c7273c = this.f26719c;
        C7350e c7350e = null;
        C7293e0 mo25165d = c7273c != null ? c7273c.mo25165d(abstractC7531a.mo25528S()) : null;
        C7322c mo25338b = new C7322c.C7324b(System.currentTimeMillis(), abstractC7531a.mo25528S(), mo25165d).mo25338b();
        C7281c0 mo25336b = mo25338b.mo25336b();
        C7293e0 mo25335a = mo25338b.mo25335a();
        C7273c c7273c2 = this.f26719c;
        if (c7273c2 != null) {
            c7273c2.mo25162H(mo25338b);
        }
        if (call instanceof C7350e) {
            c7350e = call;
        }
        C7350e c7350e2 = c7350e;
        if (c7350e2 == null || (abstractC7511s = c7350e2.mo25451m()) == null) {
            abstractC7511s = AbstractC7511s.NONE;
        }
        if (mo25165d != null && mo25335a == null && (mo25253b2 = mo25165d.mo25253b()) != null) {
            C7313b.m31008j(mo25253b2);
        }
        if (mo25336b == null && mo25335a == null) {
            C7293e0 mo25260c = new C7293e0.C7294a().mo25274s(abstractC7531a.mo25528S()).mo25271p(EnumC7271b0.HTTP_1_1).mo25262g(504).mo25268m("Unsatisfiable Request (only-if-cached)").mo25259b(C7313b.f26706c).mo25275t(-1L).mo25272q(System.currentTimeMillis()).mo25260c();
            abstractC7511s.satisfactionFailure(call, mo25260c);
            return mo25260c;
        } else if (mo25336b == null) {
            C7234l.m30615c(mo25335a);
            C7293e0 mo25260c2 = mo25335a.mo25247M().mo25261d(f26718a.m31033f(mo25335a)).mo25260c();
            abstractC7511s.cacheHit(call, mo25260c2);
            return mo25260c2;
        } else {
            if (mo25335a != null) {
                abstractC7511s.cacheConditionalHit(call, mo25335a);
            } else if (this.f26719c != null) {
                abstractC7511s.cacheMiss(call);
            }
            try {
                C7293e0 mo25529a = abstractC7531a.mo25529a(mo25336b);
                if (mo25529a == null && mo25165d != null && mo25253b != null) {
                }
                if (mo25335a != null) {
                    if (mo25529a != null && mo25529a.mo25238C() == 304) {
                        C7293e0.C7294a mo25247M = mo25335a.mo25247M();
                        C7319a c7319a = f26718a;
                        C7293e0 mo25260c3 = mo25247M.mo25266k(c7319a.m31030c(mo25335a.mo25243I(), mo25529a.mo25243I())).mo25275t(mo25529a.mo25252R()).mo25272q(mo25529a.mo25250P()).mo25261d(c7319a.m31033f(mo25335a)).mo25269n(c7319a.m31033f(mo25529a)).mo25260c();
                        AbstractC7296f0 mo25253b3 = mo25529a.mo25253b();
                        C7234l.m30615c(mo25253b3);
                        mo25253b3.close();
                        C7273c c7273c3 = this.f26719c;
                        C7234l.m30615c(c7273c3);
                        c7273c3.mo25161G();
                        this.f26719c.mo25163I(mo25335a, mo25260c3);
                        abstractC7511s.cacheHit(call, mo25260c3);
                        return mo25260c3;
                    }
                    AbstractC7296f0 mo25253b4 = mo25335a.mo25253b();
                    if (mo25253b4 != null) {
                        C7313b.m31008j(mo25253b4);
                    }
                }
                C7234l.m30615c(mo25529a);
                C7293e0.C7294a mo25247M2 = mo25529a.mo25247M();
                C7319a c7319a2 = f26718a;
                C7293e0 mo25260c4 = mo25247M2.mo25261d(c7319a2.m31033f(mo25335a)).mo25269n(c7319a2.m31033f(mo25529a)).mo25260c();
                if (this.f26719c != null) {
                    if (C7374e.m31299b(mo25260c4) && C7322c.f26724a.mo25337a(mo25260c4, mo25336b)) {
                        C7293e0 m31027a = m31027a(this.f26719c.mo25157C(mo25260c4), mo25260c4);
                        if (mo25335a != null) {
                            abstractC7511s.cacheMiss(call);
                        }
                        return m31027a;
                    } else if (C7375f.f26936a.mo25525a(mo25336b.mo25190h())) {
                        try {
                            this.f26719c.mo25158D(mo25336b);
                        } catch (IOException unused) {
                        }
                    }
                }
                return mo25260c4;
            } finally {
                if (mo25165d != null && (mo25253b = mo25165d.mo25253b()) != null) {
                    C7313b.m31008j(mo25253b);
                }
            }
        }
    }
}
