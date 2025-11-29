package p446h;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.just.agentweb.DefaultWebClient;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import p421f.C7145r;
import p421f.p424c0.C7122p;
import p421f.p424c0.C7123q;
import p421f.p425s.C7164g0;
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.C7270t;
import p446h.C7308c0;
import p446h.C7320e0;
import p446h.C7550v;
import p446h.p447i0.C7340b;
import p446h.p447i0.p449d.AbstractC7348b;
import p446h.p447i0.p449d.C7349c;
import p446h.p447i0.p449d.C7352d;
import p446h.p447i0.p450e.C7366e;
import p446h.p447i0.p452g.C7402f;
import p446h.p447i0.p452g.C7408k;
import p446h.p447i0.p455j.AbstractC7469a;
import p446h.p447i0.p456k.C7489h;
import p460i.AbstractC7570b0;
import p460i.AbstractC7587g;
import p460i.AbstractC7588h;
import p460i.AbstractC7591j;
import p460i.AbstractC7592k;
import p460i.AbstractC7610z;
import p460i.C7584f;
import p460i.C7589i;
import p460i.C7597p;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.c */
/* loaded from: classes2.dex */
public final class C7300c implements Closeable, Flushable {

    /* renamed from: a */
    public static final C7303b f29304a = new C7303b(null);

    /* renamed from: b */
    private final C7352d f29305b;

    /* renamed from: c */
    private int f29306c;

    /* renamed from: d */
    private int f29307d;

    /* renamed from: e */
    private int f29308e;

    /* renamed from: f */
    private int f29309f;

    /* renamed from: g */
    private int f29310g;

    /* renamed from: h.c$a */
    /* loaded from: classes2.dex */
    public static final class C7301a extends AbstractC7323f0 {

        /* renamed from: a */
        private final AbstractC7588h f29311a;

        /* renamed from: b */
        private final C7352d.C7358d f29312b;

        /* renamed from: c */
        private final String f29313c;

        /* renamed from: d */
        private final String f29314d;

        /* renamed from: h.c$a$a */
        /* loaded from: classes2.dex */
        public static final class C7302a extends AbstractC7592k {

            /* renamed from: c */
            final /* synthetic */ AbstractC7570b0 f29316c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7302a(AbstractC7570b0 abstractC7570b0, AbstractC7570b0 abstractC7570b02) {
                super(abstractC7570b02);
                C7301a.this = r1;
                this.f29316c = abstractC7570b0;
            }

            @Override // p460i.AbstractC7592k, p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                C7301a.this.m1690b().close();
                super.close();
            }
        }

        public C7301a(C7352d.C7358d c7358d, String str, String str2) {
            C7261l.m1863e(c7358d, "snapshot");
            this.f29312b = c7358d;
            this.f29313c = str;
            this.f29314d = str2;
            AbstractC7570b0 m1412d = c7358d.m1412d(1);
            this.f29311a = C7597p.m568d(new C7302a(m1412d, m1412d));
        }

        /* renamed from: b */
        public final C7352d.C7358d m1690b() {
            return this.f29312b;
        }

        @Override // p446h.AbstractC7323f0
        public long contentLength() {
            String str = this.f29314d;
            if (str != null) {
                return C7340b.m1521Q(str, -1L);
            }
            return -1L;
        }

        @Override // p446h.AbstractC7323f0
        public C7560y contentType() {
            String str = this.f29313c;
            if (str != null) {
                return C7560y.f30202c.m702b(str);
            }
            return null;
        }

        @Override // p446h.AbstractC7323f0
        public AbstractC7588h source() {
            return this.f29311a;
        }
    }

    /* renamed from: h.c$b */
    /* loaded from: classes2.dex */
    public static final class C7303b {
        private C7303b() {
        }

        public /* synthetic */ C7303b(C7256g c7256g) {
            this();
        }

        /* renamed from: d */
        private final Set<String> m1686d(C7550v c7550v) {
            Set<String> m2028b;
            boolean m2145m;
            List<String> m2097i0;
            CharSequence m2088r0;
            Comparator<String> m2144n;
            int size = c7550v.size();
            TreeSet treeSet = null;
            for (int i = 0; i < size; i++) {
                m2145m = C7122p.m2145m("Vary", c7550v.m800c(i), true);
                if (m2145m) {
                    String m797f = c7550v.m797f(i);
                    if (treeSet == null) {
                        m2144n = C7122p.m2144n(C7270t.f29205a);
                        treeSet = new TreeSet(m2144n);
                    }
                    m2097i0 = C7123q.m2097i0(m797f, new char[]{','}, false, 0, 6, null);
                    for (String str : m2097i0) {
                        Objects.requireNonNull(str, "null cannot be cast to non-null type kotlin.CharSequence");
                        m2088r0 = C7123q.m2088r0(str);
                        treeSet.add(m2088r0.toString());
                    }
                }
            }
            if (treeSet != null) {
                return treeSet;
            }
            m2028b = C7164g0.m2028b();
            return m2028b;
        }

        /* renamed from: e */
        private final C7550v m1685e(C7550v c7550v, C7550v c7550v2) {
            Set<String> m1686d = m1686d(c7550v2);
            if (m1686d.isEmpty()) {
                return C7340b.f29554b;
            }
            C7550v.C7551a c7551a = new C7550v.C7551a();
            int size = c7550v.size();
            for (int i = 0; i < size; i++) {
                String m800c = c7550v.m800c(i);
                if (m1686d.contains(m800c)) {
                    c7551a.m795a(m800c, c7550v.m797f(i));
                }
            }
            return c7551a.m790f();
        }

        /* renamed from: a */
        public final boolean m1689a(C7320e0 c7320e0) {
            C7261l.m1863e(c7320e0, "$this$hasVaryAll");
            return m1686d(c7320e0.m1614I()).contains("*");
        }

        /* renamed from: b */
        public final String m1688b(C7553w c7553w) {
            C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            return C7589i.f30253b.m591d(c7553w.toString()).m602l().mo495i();
        }

        /* renamed from: c */
        public final int m1687c(AbstractC7588h abstractC7588h) {
            C7261l.m1863e(abstractC7588h, "source");
            try {
                long mo519j = abstractC7588h.mo519j();
                String mo514s = abstractC7588h.mo514s();
                if (mo519j >= 0 && mo519j <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
                    if (!(mo514s.length() > 0)) {
                        return (int) mo519j;
                    }
                }
                throw new IOException("expected an int but was \"" + mo519j + mo514s + '\"');
            } catch (NumberFormatException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: f */
        public final C7550v m1684f(C7320e0 c7320e0) {
            C7261l.m1863e(c7320e0, "$this$varyHeaders");
            C7320e0 m1611L = c7320e0.m1611L();
            C7261l.m1865c(m1611L);
            return m1685e(m1611L.m1606Q().m1668f(), c7320e0.m1614I());
        }

        /* renamed from: g */
        public final boolean m1683g(C7320e0 c7320e0, C7550v c7550v, C7308c0 c7308c0) {
            C7261l.m1863e(c7320e0, "cachedResponse");
            C7261l.m1863e(c7550v, "cachedRequest");
            C7261l.m1863e(c7308c0, "newRequest");
            Set<String> m1686d = m1686d(c7320e0.m1614I());
            if (!(m1686d instanceof Collection) || !m1686d.isEmpty()) {
                for (String str : m1686d) {
                    if (!C7261l.m1867a(c7550v.m796g(str), c7308c0.m1669e(str))) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.c$c */
    /* loaded from: classes2.dex */
    public static final class C7304c {

        /* renamed from: a */
        private static final String f29317a;

        /* renamed from: b */
        private static final String f29318b;

        /* renamed from: c */
        public static final C7305a f29319c = new C7305a(null);

        /* renamed from: d */
        private final String f29320d;

        /* renamed from: e */
        private final C7550v f29321e;

        /* renamed from: f */
        private final String f29322f;

        /* renamed from: g */
        private final EnumC7298b0 f29323g;

        /* renamed from: h */
        private final int f29324h;

        /* renamed from: i */
        private final String f29325i;

        /* renamed from: j */
        private final C7550v f29326j;

        /* renamed from: k */
        private final C7545u f29327k;

        /* renamed from: l */
        private final long f29328l;

        /* renamed from: m */
        private final long f29329m;

        /* renamed from: h.c$c$a */
        /* loaded from: classes2.dex */
        public static final class C7305a {
            private C7305a() {
            }

            public /* synthetic */ C7305a(C7256g c7256g) {
                this();
            }
        }

        static {
            C7489h.C7490a c7490a;
            StringBuilder sb = new StringBuilder();
            sb.append(C7489h.f30081c.m908g().m924g());
            sb.append("-Sent-Millis");
            f29317a = sb.toString();
            f29318b = c7490a.m908g().m924g() + "-Received-Millis";
        }

        public C7304c(C7320e0 c7320e0) {
            C7261l.m1863e(c7320e0, "response");
            this.f29320d = c7320e0.m1606Q().m1663k().toString();
            this.f29321e = C7300c.f29304a.m1684f(c7320e0);
            this.f29322f = c7320e0.m1606Q().m1666h();
            this.f29323g = c7320e0.m1608O();
            this.f29324h = c7320e0.m1620C();
            this.f29325i = c7320e0.m1612K();
            this.f29326j = c7320e0.m1614I();
            this.f29327k = c7320e0.m1618E();
            this.f29328l = c7320e0.m1605R();
            this.f29329m = c7320e0.m1607P();
        }

        public C7304c(AbstractC7570b0 abstractC7570b0) {
            C7545u c7545u;
            C7261l.m1863e(abstractC7570b0, "rawSource");
            try {
                AbstractC7588h m568d = C7597p.m568d(abstractC7570b0);
                this.f29320d = m568d.mo514s();
                this.f29322f = m568d.mo514s();
                C7550v.C7551a c7551a = new C7550v.C7551a();
                int m1687c = C7300c.f29304a.m1687c(m568d);
                boolean z = false;
                for (int i = 0; i < m1687c; i++) {
                    c7551a.m793c(m568d.mo514s());
                }
                this.f29321e = c7551a.m790f();
                C7408k m1213a = C7408k.f29801a.m1213a(m568d.mo514s());
                this.f29323g = m1213a.f29802b;
                this.f29324h = m1213a.f29803c;
                this.f29325i = m1213a.f29804d;
                C7550v.C7551a c7551a2 = new C7550v.C7551a();
                int m1687c2 = C7300c.f29304a.m1687c(m568d);
                for (int i2 = 0; i2 < m1687c2; i2++) {
                    c7551a2.m793c(m568d.mo514s());
                }
                String str = f29317a;
                String m789g = c7551a2.m789g(str);
                String str2 = f29318b;
                String m789g2 = c7551a2.m789g(str2);
                c7551a2.m787i(str);
                c7551a2.m787i(str2);
                long j = 0;
                this.f29328l = m789g != null ? Long.parseLong(m789g) : 0L;
                this.f29329m = m789g2 != null ? Long.parseLong(m789g2) : j;
                this.f29326j = c7551a2.m790f();
                if (m1682a()) {
                    String mo514s = m568d.mo514s();
                    if (mo514s.length() > 0 ? true : z) {
                        throw new IOException("expected \"\" but was \"" + mo514s + '\"');
                    }
                    c7545u = C7545u.f30166a.m807b(!m568d.mo520h() ? EnumC7334h0.Companion.m1552a(m568d.mo514s()) : EnumC7334h0.SSL_3_0, C7336i.f29535r1.m1546b(m568d.mo514s()), m1680c(m568d), m1680c(m568d));
                } else {
                    c7545u = null;
                }
                this.f29327k = c7545u;
            } finally {
                abstractC7570b0.close();
            }
        }

        /* renamed from: a */
        private final boolean m1682a() {
            boolean m2132z;
            m2132z = C7122p.m2132z(this.f29320d, DefaultWebClient.HTTPS_SCHEME, false, 2, null);
            return m2132z;
        }

        /* renamed from: c */
        private final List<Certificate> m1680c(AbstractC7588h abstractC7588h) {
            List<Certificate> m1981f;
            int m1687c = C7300c.f29304a.m1687c(abstractC7588h);
            if (m1687c == -1) {
                m1981f = C7170l.m1981f();
                return m1981f;
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(m1687c);
                for (int i = 0; i < m1687c; i++) {
                    String mo514s = abstractC7588h.mo514s();
                    C7584f c7584f = new C7584f();
                    C7589i m594a = C7589i.f30253b.m594a(mo514s);
                    C7261l.m1865c(m594a);
                    c7584f.mo531u(m594a);
                    arrayList.add(certificateFactory.generateCertificate(c7584f.mo509z()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: e */
        private final void m1678e(AbstractC7587g abstractC7587g, List<? extends Certificate> list) {
            try {
                abstractC7587g.mo530x(list.size()).writeByte(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    byte[] encoded = list.get(i).getEncoded();
                    C7589i.C7590a c7590a = C7589i.f30253b;
                    C7261l.m1864d(encoded, "bytes");
                    abstractC7587g.mo534m(C7589i.C7590a.m589f(c7590a, encoded, 0, 0, 3, null).mo498a()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: b */
        public final boolean m1681b(C7308c0 c7308c0, C7320e0 c7320e0) {
            C7261l.m1863e(c7308c0, "request");
            C7261l.m1863e(c7320e0, "response");
            return C7261l.m1867a(this.f29320d, c7308c0.m1663k().toString()) && C7261l.m1867a(this.f29322f, c7308c0.m1666h()) && C7300c.f29304a.m1683g(c7320e0, this.f29321e, c7308c0);
        }

        /* renamed from: d */
        public final C7320e0 m1679d(C7352d.C7358d c7358d) {
            C7261l.m1863e(c7358d, "snapshot");
            String m801b = this.f29326j.m801b("Content-Type");
            String m801b2 = this.f29326j.m801b("Content-Length");
            return new C7320e0.C7321a().m1583s(new C7308c0.C7309a().m1654i(this.f29320d).m1658e(this.f29322f, null).m1659d(this.f29321e).m1662a()).m1586p(this.f29323g).m1595g(this.f29324h).m1589m(this.f29325i).m1591k(this.f29326j).m1600b(new C7301a(c7358d, m801b, m801b2)).m1593i(this.f29327k).m1582t(this.f29328l).m1585q(this.f29329m).m1599c();
        }

        /* renamed from: f */
        public final void m1677f(C7352d.C7354b c7354b) {
            C7261l.m1863e(c7354b, "editor");
            AbstractC7587g m569c = C7597p.m569c(c7354b.m1434f(0));
            try {
                m569c.mo534m(this.f29320d).writeByte(10);
                m569c.mo534m(this.f29322f).writeByte(10);
                m569c.mo530x(this.f29321e.size()).writeByte(10);
                int size = this.f29321e.size();
                for (int i = 0; i < size; i++) {
                    m569c.mo534m(this.f29321e.m800c(i)).mo534m(": ").mo534m(this.f29321e.m797f(i)).writeByte(10);
                }
                m569c.mo534m(new C7408k(this.f29323g, this.f29324h, this.f29325i).toString()).writeByte(10);
                m569c.mo530x(this.f29326j.size() + 2).writeByte(10);
                int size2 = this.f29326j.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    m569c.mo534m(this.f29326j.m800c(i2)).mo534m(": ").mo534m(this.f29326j.m797f(i2)).writeByte(10);
                }
                m569c.mo534m(f29317a).mo534m(": ").mo530x(this.f29328l).writeByte(10);
                m569c.mo534m(f29318b).mo534m(": ").mo530x(this.f29329m).writeByte(10);
                if (m1682a()) {
                    m569c.writeByte(10);
                    C7545u c7545u = this.f29327k;
                    C7261l.m1865c(c7545u);
                    m569c.mo534m(c7545u.m813a().m1549c()).writeByte(10);
                    m1678e(m569c, this.f29327k.m810d());
                    m1678e(m569c, this.f29327k.m811c());
                    m569c.mo534m(this.f29327k.m809e().javaName()).writeByte(10);
                }
                C7145r c7145r = C7145r.f29143a;
                th = null;
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.c$d */
    /* loaded from: classes2.dex */
    public final class C7306d implements AbstractC7348b {

        /* renamed from: a */
        private final AbstractC7610z f29330a;

        /* renamed from: b */
        private final AbstractC7610z f29331b;

        /* renamed from: c */
        private boolean f29332c;

        /* renamed from: d */
        private final C7352d.C7354b f29333d;

        /* renamed from: e */
        final /* synthetic */ C7300c f29334e;

        /* renamed from: h.c$d$a */
        /* loaded from: classes2.dex */
        public static final class C7307a extends AbstractC7591j {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7307a(AbstractC7610z abstractC7610z) {
                super(abstractC7610z);
                C7306d.this = r1;
            }

            @Override // p460i.AbstractC7591j, p460i.AbstractC7610z, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                synchronized (C7306d.this.f29334e) {
                    if (C7306d.this.m1675d()) {
                        return;
                    }
                    C7306d.this.m1674e(true);
                    C7300c c7300c = C7306d.this.f29334e;
                    c7300c.m1697F(c7300c.m1701B() + 1);
                    super.close();
                    C7306d.this.f29333d.m1438b();
                }
            }
        }

        public C7306d(C7300c c7300c, C7352d.C7354b c7354b) {
            C7261l.m1863e(c7354b, "editor");
            this.f29334e = c7300c;
            this.f29333d = c7354b;
            AbstractC7610z m1434f = c7354b.m1434f(1);
            this.f29330a = m1434f;
            this.f29331b = new C7307a(m1434f);
        }

        @Override // p446h.p447i0.p449d.AbstractC7348b
        /* renamed from: a */
        public void mo1480a() {
            synchronized (this.f29334e) {
                if (this.f29332c) {
                    return;
                }
                this.f29332c = true;
                C7300c c7300c = this.f29334e;
                c7300c.m1698E(c7300c.m1691l() + 1);
                C7340b.m1506j(this.f29330a);
                try {
                    this.f29333d.m1439a();
                } catch (IOException unused) {
                }
            }
        }

        @Override // p446h.p447i0.p449d.AbstractC7348b
        /* renamed from: b */
        public AbstractC7610z mo1479b() {
            return this.f29331b;
        }

        /* renamed from: d */
        public final boolean m1675d() {
            return this.f29332c;
        }

        /* renamed from: e */
        public final void m1674e(boolean z) {
            this.f29332c = z;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7300c(File file, long j) {
        this(file, j, AbstractC7469a.f30047a);
        C7261l.m1863e(file, "directory");
    }

    public C7300c(File file, long j, AbstractC7469a abstractC7469a) {
        C7261l.m1863e(file, "directory");
        C7261l.m1863e(abstractC7469a, "fileSystem");
        this.f29305b = new C7352d(abstractC7469a, file, 201105, 2, j, C7366e.f29662a);
    }

    /* renamed from: b */
    private final void m1693b(C7352d.C7354b c7354b) {
        if (c7354b != null) {
            try {
                c7354b.m1439a();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: B */
    public final int m1701B() {
        return this.f29306c;
    }

    /* renamed from: C */
    public final AbstractC7348b m1700C(C7320e0 c7320e0) {
        C7352d.C7354b c7354b;
        C7261l.m1863e(c7320e0, "response");
        String m1666h = c7320e0.m1606Q().m1666h();
        if (C7402f.f29785a.m1236a(c7320e0.m1606Q().m1666h())) {
            try {
                m1699D(c7320e0.m1606Q());
            } catch (IOException unused) {
            }
            return null;
        } else if (!C7261l.m1867a(m1666h, "GET")) {
            return null;
        } else {
            C7303b c7303b = f29304a;
            if (c7303b.m1689a(c7320e0)) {
                return null;
            }
            C7304c c7304c = new C7304c(c7320e0);
            try {
                c7354b = C7352d.m1460K(this.f29305b, c7303b.m1688b(c7320e0.m1606Q().m1663k()), 0L, 2, null);
                if (c7354b == null) {
                    return null;
                }
                try {
                    c7304c.m1677f(c7354b);
                    return new C7306d(this, c7354b);
                } catch (IOException unused2) {
                    m1693b(c7354b);
                    return null;
                }
            } catch (IOException unused3) {
                c7354b = null;
            }
        }
    }

    /* renamed from: D */
    public final void m1699D(C7308c0 c7308c0) {
        C7261l.m1863e(c7308c0, "request");
        this.f29305b.m1447X(f29304a.m1688b(c7308c0.m1663k()));
    }

    /* renamed from: E */
    public final void m1698E(int i) {
        this.f29307d = i;
    }

    /* renamed from: F */
    public final void m1697F(int i) {
        this.f29306c = i;
    }

    /* renamed from: G */
    public final synchronized void m1696G() {
        this.f29309f++;
    }

    /* renamed from: H */
    public final synchronized void m1695H(C7349c c7349c) {
        C7261l.m1863e(c7349c, "cacheStrategy");
        this.f29310g++;
        if (c7349c.m1477b() != null) {
            this.f29308e++;
        } else if (c7349c.m1478a() != null) {
            this.f29309f++;
        }
    }

    /* renamed from: I */
    public final void m1694I(C7320e0 c7320e0, C7320e0 c7320e02) {
        C7261l.m1863e(c7320e0, "cached");
        C7261l.m1863e(c7320e02, "network");
        C7304c c7304c = new C7304c(c7320e02);
        AbstractC7323f0 m1604b = c7320e0.m1604b();
        Objects.requireNonNull(m1604b, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        C7352d.C7354b c7354b = null;
        try {
            c7354b = ((C7301a) m1604b).m1690b().m1413b();
            if (c7354b == null) {
                return;
            }
            c7304c.m1677f(c7354b);
            c7354b.m1438b();
        } catch (IOException unused) {
            m1693b(c7354b);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f29305b.close();
    }

    /* renamed from: d */
    public final C7320e0 m1692d(C7308c0 c7308c0) {
        C7261l.m1863e(c7308c0, "request");
        try {
            C7352d.C7358d m1459L = this.f29305b.m1459L(f29304a.m1688b(c7308c0.m1663k()));
            if (m1459L != null) {
                try {
                    C7304c c7304c = new C7304c(m1459L.m1412d(0));
                    C7320e0 m1679d = c7304c.m1679d(m1459L);
                    if (c7304c.m1681b(c7308c0, m1679d)) {
                        return m1679d;
                    }
                    AbstractC7323f0 m1604b = m1679d.m1604b();
                    if (m1604b != null) {
                        C7340b.m1506j(m1604b);
                    }
                    return null;
                } catch (IOException unused) {
                    C7340b.m1506j(m1459L);
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f29305b.flush();
    }

    /* renamed from: l */
    public final int m1691l() {
        return this.f29307d;
    }
}
