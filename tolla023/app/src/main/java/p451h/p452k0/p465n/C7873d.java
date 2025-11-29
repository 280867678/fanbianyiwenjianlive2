package p451h.p452k0.p465n;

import com.just.agentweb.DefaultWebClient;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import p426f.C7487r;
import p426f.p429c0.C7464p;
import p426f.p430s.C7511k;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7608p;
import p426f.p440x.p442c.C7610r;
import p451h.AbstractC7661e;
import p451h.AbstractC7665f;
import p451h.AbstractC7682i0;
import p451h.AbstractC7684j0;
import p451h.AbstractC7902s;
import p451h.C7635a0;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.EnumC7641b0;
import p451h.p452k0.C7687b;
import p451h.p452k0.p455e.AbstractC7709a;
import p451h.p452k0.p455e.C7712d;
import p451h.p452k0.p455e.C7713e;
import p451h.p452k0.p456f.C7720c;
import p451h.p452k0.p456f.C7724e;
import p451h.p452k0.p465n.C7885g;
import p466i.AbstractC7953g;
import p466i.AbstractC7954h;
import p466i.C7955i;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.k0.n.d */
/* loaded from: classes2.dex */
public final class C7873d implements AbstractC7682i0, C7885g.AbstractC7886a {

    /* renamed from: a */
    private static final List<EnumC7641b0> f30889a;

    /* renamed from: b */
    public static final C7875b f30890b = new C7875b(null);

    /* renamed from: A */
    private long f30891A;

    /* renamed from: c */
    private final String f30892c;

    /* renamed from: d */
    private AbstractC7661e f30893d;

    /* renamed from: e */
    private AbstractC7709a f30894e;

    /* renamed from: f */
    private C7885g f30895f;

    /* renamed from: g */
    private C7887h f30896g;

    /* renamed from: h */
    private C7712d f30897h;

    /* renamed from: i */
    private String f30898i;

    /* renamed from: j */
    private AbstractC7877d f30899j;

    /* renamed from: m */
    private long f30902m;

    /* renamed from: n */
    private boolean f30903n;

    /* renamed from: p */
    private String f30905p;

    /* renamed from: q */
    private boolean f30906q;

    /* renamed from: r */
    private int f30907r;

    /* renamed from: s */
    private int f30908s;

    /* renamed from: t */
    private int f30909t;

    /* renamed from: u */
    private boolean f30910u;

    /* renamed from: v */
    private final C7651c0 f30911v;

    /* renamed from: w */
    private final AbstractC7684j0 f30912w;

    /* renamed from: x */
    private final Random f30913x;

    /* renamed from: y */
    private final long f30914y;

    /* renamed from: z */
    private C7882e f30915z;

    /* renamed from: k */
    private final ArrayDeque<C7955i> f30900k = new ArrayDeque<>();

    /* renamed from: l */
    private final ArrayDeque<Object> f30901l = new ArrayDeque<>();

    /* renamed from: o */
    private int f30904o = -1;

    /* renamed from: h.k0.n.d$a */
    /* loaded from: classes2.dex */
    public static final class C7874a {

        /* renamed from: a */
        private final int f30916a;

        /* renamed from: b */
        private final C7955i f30917b;

        /* renamed from: c */
        private final long f30918c;

        public C7874a(int i, C7955i c7955i, long j) {
            this.f30916a = i;
            this.f30917b = c7955i;
            this.f30918c = j;
        }

        /* renamed from: a */
        public final long m940a() {
            return this.f30918c;
        }

        /* renamed from: b */
        public final int m939b() {
            return this.f30916a;
        }

        /* renamed from: c */
        public final C7955i m938c() {
            return this.f30917b;
        }
    }

    /* renamed from: h.k0.n.d$b */
    /* loaded from: classes2.dex */
    public static final class C7875b {
        private C7875b() {
        }

        public /* synthetic */ C7875b(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: h.k0.n.d$c */
    /* loaded from: classes2.dex */
    public static final class C7876c {

        /* renamed from: a */
        private final int f30919a;

        /* renamed from: b */
        private final C7955i f30920b;

        public C7876c(int i, C7955i c7955i) {
            C7603l.m1980e(c7955i, "data");
            this.f30919a = i;
            this.f30920b = c7955i;
        }

        /* renamed from: a */
        public final C7955i m937a() {
            return this.f30920b;
        }

        /* renamed from: b */
        public final int m936b() {
            return this.f30919a;
        }
    }

    /* renamed from: h.k0.n.d$d */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7877d implements Closeable {

        /* renamed from: a */
        private final boolean f30921a;

        /* renamed from: b */
        private final AbstractC7954h f30922b;

        /* renamed from: c */
        private final AbstractC7953g f30923c;

        public AbstractC7877d(boolean z, AbstractC7954h abstractC7954h, AbstractC7953g abstractC7953g) {
            C7603l.m1980e(abstractC7954h, "source");
            C7603l.m1980e(abstractC7953g, "sink");
            this.f30921a = z;
            this.f30922b = abstractC7954h;
            this.f30923c = abstractC7953g;
        }

        /* renamed from: b */
        public final boolean m935b() {
            return this.f30921a;
        }

        /* renamed from: d */
        public final AbstractC7953g m934d() {
            return this.f30923c;
        }

        /* renamed from: n */
        public final AbstractC7954h m933n() {
            return this.f30922b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.k0.n.d$e */
    /* loaded from: classes2.dex */
    public final class C7878e extends AbstractC7709a {
        public C7878e() {
            super(C7873d.this.f30898i + " writer", false, 2, null);
        }

        @Override // p451h.p452k0.p455e.AbstractC7709a
        /* renamed from: f */
        public long mo932f() {
            try {
                return C7873d.this.m942v() ? 0L : -1L;
            } catch (IOException e) {
                C7873d.this.m949o(e, null);
                return -1L;
            }
        }
    }

    /* renamed from: h.k0.n.d$f */
    /* loaded from: classes2.dex */
    public static final class C7879f implements AbstractC7665f {

        /* renamed from: b */
        final /* synthetic */ C7651c0 f30926b;

        C7879f(C7651c0 c7651c0) {
            this.f30926b = c7651c0;
        }

        @Override // p451h.AbstractC7665f
        /* renamed from: c */
        public void mo355c(AbstractC7661e abstractC7661e, C7663e0 c7663e0) {
            C7603l.m1980e(abstractC7661e, "call");
            C7603l.m1980e(c7663e0, "response");
            C7720c m1730F = c7663e0.m1730F();
            try {
                C7873d.this.m952l(c7663e0, m1730F);
                C7603l.m1982c(m1730F);
                AbstractC7877d m1460m = m1730F.m1460m();
                C7882e m930a = C7882e.f30944a.m930a(c7663e0.m1725K());
                C7873d.this.f30915z = m930a;
                if (!C7873d.this.m946r(m930a)) {
                    synchronized (C7873d.this) {
                        C7873d.this.f30901l.clear();
                        C7873d.this.mo957e(1010, "unexpected Sec-WebSocket-Extensions in response header");
                    }
                }
                try {
                    C7873d.this.m947q(C7687b.f30321i + " WebSocket " + this.f30926b.m1777k().m811p(), m1460m);
                    C7873d.this.m948p().mo1648f(C7873d.this, c7663e0);
                    C7873d.this.m945s();
                } catch (Exception e) {
                    C7873d.this.m949o(e, null);
                }
            } catch (IOException e2) {
                if (m1730F != null) {
                    m1730F.m1452u();
                }
                C7873d.this.m949o(e2, c7663e0);
                C7687b.m1608j(c7663e0);
            }
        }

        @Override // p451h.AbstractC7665f
        /* renamed from: d */
        public void mo354d(AbstractC7661e abstractC7661e, IOException iOException) {
            C7603l.m1980e(abstractC7661e, "call");
            C7603l.m1980e(iOException, "e");
            C7873d.this.m949o(iOException, null);
        }
    }

    /* renamed from: h.k0.n.d$g */
    /* loaded from: classes2.dex */
    public static final class C7880g extends AbstractC7709a {

        /* renamed from: e */
        final /* synthetic */ String f30927e;

        /* renamed from: f */
        final /* synthetic */ long f30928f;

        /* renamed from: g */
        final /* synthetic */ C7873d f30929g;

        /* renamed from: h */
        final /* synthetic */ String f30930h;

        /* renamed from: i */
        final /* synthetic */ AbstractC7877d f30931i;

        /* renamed from: j */
        final /* synthetic */ C7882e f30932j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7880g(String str, String str2, long j, C7873d c7873d, String str3, AbstractC7877d abstractC7877d, C7882e c7882e) {
            super(str2, false, 2, null);
            this.f30927e = str;
            this.f30928f = j;
            this.f30929g = c7873d;
            this.f30930h = str3;
            this.f30931i = abstractC7877d;
            this.f30932j = c7882e;
        }

        @Override // p451h.p452k0.p455e.AbstractC7709a
        /* renamed from: f */
        public long mo932f() {
            this.f30929g.m941w();
            return this.f30928f;
        }
    }

    /* renamed from: h.k0.n.d$h */
    /* loaded from: classes2.dex */
    public static final class C7881h extends AbstractC7709a {

        /* renamed from: e */
        final /* synthetic */ String f30933e;

        /* renamed from: f */
        final /* synthetic */ boolean f30934f;

        /* renamed from: g */
        final /* synthetic */ C7873d f30935g;

        /* renamed from: h */
        final /* synthetic */ C7887h f30936h;

        /* renamed from: i */
        final /* synthetic */ C7955i f30937i;

        /* renamed from: j */
        final /* synthetic */ C7610r f30938j;

        /* renamed from: k */
        final /* synthetic */ C7608p f30939k;

        /* renamed from: l */
        final /* synthetic */ C7610r f30940l;

        /* renamed from: m */
        final /* synthetic */ C7610r f30941m;

        /* renamed from: n */
        final /* synthetic */ C7610r f30942n;

        /* renamed from: o */
        final /* synthetic */ C7610r f30943o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7881h(String str, boolean z, String str2, boolean z2, C7873d c7873d, C7887h c7887h, C7955i c7955i, C7610r c7610r, C7608p c7608p, C7610r c7610r2, C7610r c7610r3, C7610r c7610r4, C7610r c7610r5) {
            super(str2, z2);
            this.f30933e = str;
            this.f30934f = z;
            this.f30935g = c7873d;
            this.f30936h = c7887h;
            this.f30937i = c7955i;
            this.f30938j = c7610r;
            this.f30939k = c7608p;
            this.f30940l = c7610r2;
            this.f30941m = c7610r3;
            this.f30942n = c7610r4;
            this.f30943o = c7610r5;
        }

        @Override // p451h.p452k0.p455e.AbstractC7709a
        /* renamed from: f */
        public long mo932f() {
            this.f30935g.cancel();
            return -1L;
        }
    }

    static {
        List<EnumC7641b0> m2105b;
        m2105b = C7511k.m2105b(EnumC7641b0.HTTP_1_1);
        f30889a = m2105b;
    }

    public C7873d(C7713e c7713e, C7651c0 c7651c0, AbstractC7684j0 abstractC7684j0, Random random, long j, C7882e c7882e, long j2) {
        C7603l.m1980e(c7713e, "taskRunner");
        C7603l.m1980e(c7651c0, "originalRequest");
        C7603l.m1980e(abstractC7684j0, "listener");
        C7603l.m1980e(random, "random");
        this.f30911v = c7651c0;
        this.f30912w = abstractC7684j0;
        this.f30913x = random;
        this.f30914y = j;
        this.f30915z = c7882e;
        this.f30891A = j2;
        this.f30897h = c7713e.m1481i();
        if (!C7603l.m1984a("GET", c7651c0.m1780h())) {
            throw new IllegalArgumentException(("Request must be GET: " + c7651c0.m1780h()).toString());
        }
        C7955i.C7956a c7956a = C7955i.f31122b;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        C7487r c7487r = C7487r.f29901a;
        this.f30892c = C7955i.C7956a.m627f(c7956a, bArr, 0, 0, 3, null).mo528a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public final boolean m946r(C7882e c7882e) {
        if (!c7882e.f30950g && c7882e.f30946c == null) {
            Integer num = c7882e.f30948e;
            if (num == null) {
                return true;
            }
            int intValue = num.intValue();
            return 8 <= intValue && 15 >= intValue;
        }
        return false;
    }

    /* renamed from: t */
    private final void m944t() {
        if (!C7687b.f30320h || Thread.holdsLock(this)) {
            AbstractC7709a abstractC7709a = this.f30894e;
            if (abstractC7709a == null) {
                return;
            }
            C7712d.m1494j(this.f30897h, abstractC7709a, 0L, 2, null);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        C7603l.m1981d(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    /* renamed from: u */
    private final synchronized boolean m943u(C7955i c7955i, int i) {
        if (!this.f30906q && !this.f30903n) {
            if (this.f30902m + c7955i.m635s() > 16777216) {
                mo957e(DefaultWebClient.DERECT_OPEN_OTHER_PAGE, null);
                return false;
            }
            this.f30902m += c7955i.m635s();
            this.f30901l.add(new C7876c(i, c7955i));
            m944t();
            return true;
        }
        return false;
    }

    @Override // p451h.AbstractC7682i0
    /* renamed from: S */
    public C7651c0 mo959S() {
        return this.f30911v;
    }

    @Override // p451h.AbstractC7682i0
    /* renamed from: a */
    public boolean mo958a(String str) {
        C7603l.m1980e(str, "text");
        return m943u(C7955i.f31122b.m629d(str), 1);
    }

    @Override // p451h.p452k0.p465n.C7885g.AbstractC7886a
    /* renamed from: b */
    public void mo920b(C7955i c7955i) {
        C7603l.m1980e(c7955i, "bytes");
        this.f30912w.mo1649e(this, c7955i);
    }

    @Override // p451h.p452k0.p465n.C7885g.AbstractC7886a
    /* renamed from: c */
    public void mo919c(String str) {
        C7603l.m1980e(str, "text");
        this.f30912w.mo1650d(this, str);
    }

    @Override // p451h.AbstractC7682i0
    public void cancel() {
        AbstractC7661e abstractC7661e = this.f30893d;
        C7603l.m1982c(abstractC7661e);
        abstractC7661e.cancel();
    }

    @Override // p451h.p452k0.p465n.C7885g.AbstractC7886a
    /* renamed from: d */
    public synchronized void mo918d(C7955i c7955i) {
        C7603l.m1980e(c7955i, "payload");
        if (!this.f30906q && (!this.f30903n || !this.f30901l.isEmpty())) {
            this.f30900k.add(c7955i);
            m944t();
            this.f30908s++;
        }
    }

    @Override // p451h.AbstractC7682i0
    /* renamed from: e */
    public boolean mo957e(int i, String str) {
        return m951m(i, str, 60000L);
    }

    @Override // p451h.p452k0.p465n.C7885g.AbstractC7886a
    /* renamed from: f */
    public synchronized void mo917f(C7955i c7955i) {
        C7603l.m1980e(c7955i, "payload");
        this.f30909t++;
        this.f30910u = false;
    }

    @Override // p451h.p452k0.p465n.C7885g.AbstractC7886a
    /* renamed from: g */
    public void mo916g(int i, String str) {
        AbstractC7877d abstractC7877d;
        C7885g c7885g;
        C7887h c7887h;
        C7603l.m1980e(str, "reason");
        boolean z = true;
        if (i != -1) {
            synchronized (this) {
                if (this.f30904o != -1) {
                    z = false;
                }
                if (!z) {
                    throw new IllegalStateException("already closed".toString());
                }
                this.f30904o = i;
                this.f30905p = str;
                abstractC7877d = null;
                if (!this.f30903n || !this.f30901l.isEmpty()) {
                    c7885g = null;
                    c7887h = null;
                } else {
                    AbstractC7877d abstractC7877d2 = this.f30899j;
                    this.f30899j = null;
                    c7885g = this.f30895f;
                    this.f30895f = null;
                    c7887h = this.f30896g;
                    this.f30896g = null;
                    this.f30897h.m1490n();
                    abstractC7877d = abstractC7877d2;
                }
                C7487r c7487r = C7487r.f29901a;
            }
            try {
                this.f30912w.mo1652b(this, i, str);
                if (abstractC7877d != null) {
                    this.f30912w.mo1653a(this, i, str);
                }
                if (c7887h == null) {
                    return;
                }
                return;
            } finally {
                if (abstractC7877d != null) {
                    C7687b.m1608j(abstractC7877d);
                }
                if (c7885g != null) {
                    C7687b.m1608j(c7885g);
                }
                if (c7887h != null) {
                    C7687b.m1608j(c7887h);
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    /* renamed from: l */
    public final void m952l(C7663e0 c7663e0, C7720c c7720c) {
        boolean m2271m;
        boolean m2271m2;
        C7603l.m1980e(c7663e0, "response");
        if (c7663e0.m1731E() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + c7663e0.m1731E() + ' ' + c7663e0.m1723M() + '\'');
        }
        String m1726J = C7663e0.m1726J(c7663e0, "Connection", null, 2, null);
        m2271m = C7464p.m2271m("Upgrade", m1726J, true);
        if (!m2271m) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + m1726J + '\'');
        }
        String m1726J2 = C7663e0.m1726J(c7663e0, "Upgrade", null, 2, null);
        m2271m2 = C7464p.m2271m("websocket", m1726J2, true);
        if (!m2271m2) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + m1726J2 + '\'');
        }
        String m1726J3 = C7663e0.m1726J(c7663e0, "Sec-WebSocket-Accept", null, 2, null);
        C7955i.C7956a c7956a = C7955i.f31122b;
        String mo528a = c7956a.m629d(this.f30892c + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").m637q().mo528a();
        if (!(!C7603l.m1984a(mo528a, m1726J3))) {
            if (c7720c == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + mo528a + "' but was '" + m1726J3 + '\'');
    }

    /* renamed from: m */
    public final synchronized boolean m951m(int i, String str, long j) {
        C7884f.f30951a.m927c(i);
        C7955i c7955i = null;
        if (str != null) {
            c7955i = C7955i.f31122b.m629d(str);
            if (!(((long) c7955i.m635s()) <= 123)) {
                throw new IllegalArgumentException(("reason.size() > 123: " + str).toString());
            }
        }
        if (!this.f30906q && !this.f30903n) {
            this.f30903n = true;
            this.f30901l.add(new C7874a(i, c7955i, j));
            m944t();
            return true;
        }
        return false;
    }

    /* renamed from: n */
    public final void m950n(C7635a0 c7635a0) {
        C7603l.m1980e(c7635a0, "client");
        if (this.f30911v.m1784d("Sec-WebSocket-Extensions") != null) {
            m949o(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return;
        }
        C7635a0 m1842c = c7635a0.m1863y().m1838g(AbstractC7902s.NONE).m1849M(f30889a).m1842c();
        C7651c0 m1776a = this.f30911v.m1779i().m1774c("Upgrade", "websocket").m1774c("Connection", "Upgrade").m1774c("Sec-WebSocket-Key", this.f30892c).m1774c("Sec-WebSocket-Version", "13").m1774c("Sec-WebSocket-Extensions", "permessage-deflate").m1776a();
        C7724e c7724e = new C7724e(m1842c, m1776a, true);
        this.f30893d = c7724e;
        C7603l.m1982c(c7724e);
        c7724e.mo1436V(new C7879f(m1776a));
    }

    /* renamed from: o */
    public final void m949o(Exception exc, C7663e0 c7663e0) {
        C7603l.m1980e(exc, "e");
        synchronized (this) {
            if (this.f30906q) {
                return;
            }
            this.f30906q = true;
            AbstractC7877d abstractC7877d = this.f30899j;
            this.f30899j = null;
            C7885g c7885g = this.f30895f;
            this.f30895f = null;
            C7887h c7887h = this.f30896g;
            this.f30896g = null;
            this.f30897h.m1490n();
            C7487r c7487r = C7487r.f29901a;
            try {
                this.f30912w.mo1651c(this, exc, c7663e0);
            } finally {
                if (abstractC7877d != null) {
                    C7687b.m1608j(abstractC7877d);
                }
                if (c7885g != null) {
                    C7687b.m1608j(c7885g);
                }
                if (c7887h != null) {
                    C7687b.m1608j(c7887h);
                }
            }
        }
    }

    /* renamed from: p */
    public final AbstractC7684j0 m948p() {
        return this.f30912w;
    }

    /* renamed from: q */
    public final void m947q(String str, AbstractC7877d abstractC7877d) {
        C7603l.m1980e(str, "name");
        C7603l.m1980e(abstractC7877d, IjkMediaMeta.IJKM_KEY_STREAMS);
        C7882e c7882e = this.f30915z;
        C7603l.m1982c(c7882e);
        synchronized (this) {
            this.f30898i = str;
            this.f30899j = abstractC7877d;
            this.f30896g = new C7887h(abstractC7877d.m935b(), abstractC7877d.m934d(), this.f30913x, c7882e.f30945b, c7882e.m931a(abstractC7877d.m935b()), this.f30891A);
            this.f30894e = new C7878e();
            long j = this.f30914y;
            if (j != 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                String str2 = str + " ping";
                this.f30897h.m1495i(new C7880g(str2, str2, nanos, this, str, abstractC7877d, c7882e), nanos);
            }
            if (!this.f30901l.isEmpty()) {
                m944t();
            }
            C7487r c7487r = C7487r.f29901a;
        }
        this.f30895f = new C7885g(abstractC7877d.m935b(), abstractC7877d.m933n(), this, c7882e.f30945b, c7882e.m931a(!abstractC7877d.m935b()));
    }

    /* renamed from: s */
    public final void m945s() {
        while (this.f30904o == -1) {
            C7885g c7885g = this.f30895f;
            C7603l.m1982c(c7885g);
            c7885g.m923b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fb A[Catch: all -> 0x01af, TRY_ENTER, TryCatch #4 {all -> 0x01af, blocks: (B:25:0x00fb, B:37:0x0106, B:40:0x0110, B:41:0x0120, B:43:0x012f, B:45:0x0134, B:46:0x013b, B:47:0x013c, B:51:0x0142, B:42:0x0121), top: B:23:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0106 A[Catch: all -> 0x01af, TryCatch #4 {all -> 0x01af, blocks: (B:25:0x00fb, B:37:0x0106, B:40:0x0110, B:41:0x0120, B:43:0x012f, B:45:0x0134, B:46:0x013b, B:47:0x013c, B:51:0x0142, B:42:0x0121), top: B:23:0x00f9 }] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object, h.k0.n.h] */
    /* JADX WARN: Type inference failed for: r1v13, types: [f.x.c.r] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15, types: [T, h.k0.n.d$d] */
    /* JADX WARN: Type inference failed for: r2v16, types: [T, h.k0.n.g] */
    /* JADX WARN: Type inference failed for: r2v17, types: [T, h.k0.n.h] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v16, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [i.i] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.String] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m942v() {
        C7955i c7955i;
        C7887h c7887h;
        C7610r c7610r;
        C7610r c7610r2;
        C7610r c7610r3;
        C7610r c7610r4;
        C7608p c7608p;
        C7610r c7610r5;
        C7610r c7610r6;
        C7610r c7610r7;
        C7610r c7610r8;
        AbstractC7877d abstractC7877d;
        C7885g c7885g;
        C7887h c7887h2;
        C7610r c7610r9 = new C7610r();
        c7610r9.f29961a = null;
        C7608p c7608p2 = new C7608p();
        c7608p2.f29959a = -1;
        C7610r c7610r10 = new C7610r();
        c7610r10.f29961a = null;
        C7610r c7610r11 = new C7610r();
        c7610r11.f29961a = null;
        C7610r c7610r12 = new C7610r();
        c7610r12.f29961a = null;
        C7610r c7610r13 = new C7610r();
        c7610r13.f29961a = null;
        synchronized (this) {
            if (this.f30906q) {
                return false;
            }
            C7887h c7887h3 = this.f30896g;
            C7955i poll = this.f30900k.poll();
            try {
                if (poll == null) {
                    ?? poll2 = this.f30901l.poll();
                    c7610r9.f29961a = poll2;
                    if (poll2 instanceof C7874a) {
                        int i = this.f30904o;
                        c7608p2.f29959a = i;
                        c7610r10.f29961a = this.f30905p;
                        if (i != -1) {
                            c7610r11.f29961a = this.f30899j;
                            this.f30899j = null;
                            c7610r12.f29961a = this.f30895f;
                            this.f30895f = null;
                            c7610r13.f29961a = this.f30896g;
                            this.f30896g = null;
                            this.f30897h.m1490n();
                        } else {
                            T t = c7610r9.f29961a;
                            if (t == 0) {
                                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Close");
                            }
                            long m940a = ((C7874a) t).m940a();
                            String str = this.f30898i + " cancel";
                            c7955i = poll;
                            c7887h = c7887h3;
                            c7610r = c7610r13;
                            c7610r2 = c7610r12;
                            c7610r3 = c7610r11;
                            c7610r4 = c7610r10;
                            c7608p = c7608p2;
                            this.f30897h.m1495i(new C7881h(str, true, str, true, this, c7887h3, poll, c7610r9, c7608p2, c7610r10, c7610r11, c7610r2, c7610r), TimeUnit.MILLISECONDS.toNanos(m940a));
                        }
                    } else {
                        c7955i = poll;
                        c7887h = c7887h3;
                        c7610r = c7610r13;
                        c7610r2 = c7610r12;
                        c7610r3 = c7610r11;
                        c7610r4 = c7610r10;
                        c7608p = c7608p2;
                        if (poll2 == 0) {
                            return false;
                        }
                    }
                    C7487r c7487r = C7487r.f29901a;
                    c7610r5 = c7955i;
                    if (c7610r5 == 0) {
                        C7603l.m1982c(c7887h);
                        c7887h.m914E(c7610r5);
                    } else {
                        c7610r7 = c7887h;
                        T t2 = c7610r9.f29961a;
                        if (!(t2 instanceof C7876c)) {
                            c7610r6 = t2 instanceof C7874a;
                            try {
                                if (c7610r6 == 0) {
                                    throw new AssertionError();
                                }
                                if (t2 == 0) {
                                    throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Close");
                                }
                                C7874a c7874a = (C7874a) t2;
                                C7603l.m1982c(c7610r7);
                                c7610r7.m913b(c7874a.m939b(), c7874a.m938c());
                                c7610r7 = c7610r3;
                                try {
                                    AbstractC7877d abstractC7877d2 = (AbstractC7877d) c7610r7.f29961a;
                                    c7610r8 = c7610r7;
                                    if (abstractC7877d2 != null) {
                                        AbstractC7684j0 abstractC7684j0 = this.f30912w;
                                        int i2 = c7608p.f29959a;
                                        String str2 = (String) c7610r4.f29961a;
                                        C7603l.m1982c(str2);
                                        abstractC7684j0.mo1653a(this, i2, str2);
                                        c7610r8 = c7610r7;
                                    }
                                    abstractC7877d = (AbstractC7877d) c7610r8.f29961a;
                                    if (abstractC7877d != null) {
                                        C7687b.m1608j(abstractC7877d);
                                    }
                                    c7885g = (C7885g) c7610r2.f29961a;
                                    if (c7885g != null) {
                                        C7687b.m1608j(c7885g);
                                    }
                                    c7887h2 = (C7887h) c7610r.f29961a;
                                    if (c7887h2 != null) {
                                        C7687b.m1608j(c7887h2);
                                    }
                                    return true;
                                } catch (Throwable th) {
                                    th = th;
                                    c7610r5 = c7610r;
                                    c7610r6 = c7610r2;
                                    AbstractC7877d abstractC7877d3 = (AbstractC7877d) c7610r7.f29961a;
                                    if (abstractC7877d3 != null) {
                                        C7687b.m1608j(abstractC7877d3);
                                    }
                                    C7885g c7885g2 = (C7885g) c7610r6.f29961a;
                                    if (c7885g2 != null) {
                                        C7687b.m1608j(c7885g2);
                                    }
                                    C7887h c7887h4 = (C7887h) c7610r5.f29961a;
                                    if (c7887h4 != null) {
                                        C7687b.m1608j(c7887h4);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else if (t2 == 0) {
                            throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Message");
                        } else {
                            C7876c c7876c = (C7876c) t2;
                            C7603l.m1982c(c7610r7);
                            c7610r7.m911n(c7876c.m936b(), c7876c.m937a());
                            synchronized (this) {
                                this.f30902m -= c7876c.m937a().m635s();
                            }
                        }
                    }
                    c7610r8 = c7610r3;
                    abstractC7877d = (AbstractC7877d) c7610r8.f29961a;
                    if (abstractC7877d != null) {
                    }
                    c7885g = (C7885g) c7610r2.f29961a;
                    if (c7885g != null) {
                    }
                    c7887h2 = (C7887h) c7610r.f29961a;
                    if (c7887h2 != null) {
                    }
                    return true;
                }
                if (c7610r5 == 0) {
                }
                c7610r8 = c7610r3;
                abstractC7877d = (AbstractC7877d) c7610r8.f29961a;
                if (abstractC7877d != null) {
                }
                c7885g = (C7885g) c7610r2.f29961a;
                if (c7885g != null) {
                }
                c7887h2 = (C7887h) c7610r.f29961a;
                if (c7887h2 != null) {
                }
                return true;
            } catch (Throwable th3) {
                th = th3;
                c7610r5 = c7610r;
                c7610r6 = c7610r2;
                c7610r7 = c7610r3;
            }
            c7955i = poll;
            c7887h = c7887h3;
            c7610r = c7610r13;
            c7610r2 = c7610r12;
            c7610r3 = c7610r11;
            c7610r4 = c7610r10;
            c7608p = c7608p2;
            C7487r c7487r2 = C7487r.f29901a;
            c7610r5 = c7955i;
        }
    }

    /* renamed from: w */
    public final void m941w() {
        synchronized (this) {
            if (this.f30906q) {
                return;
            }
            C7887h c7887h = this.f30896g;
            if (c7887h == null) {
                return;
            }
            int i = this.f30910u ? this.f30907r : -1;
            this.f30907r++;
            this.f30910u = true;
            C7487r c7487r = C7487r.f29901a;
            if (i == -1) {
                try {
                    c7887h.m915D(C7955i.f31121a);
                    return;
                } catch (IOException e) {
                    m949o(e, null);
                    return;
                }
            }
            m949o(new SocketTimeoutException("sent ping but didn't receive pong within " + this.f30914y + "ms (after " + (i - 1) + " successful ping/pongs)"), null);
        }
    }
}
