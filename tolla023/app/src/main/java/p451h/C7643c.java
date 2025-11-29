package p451h;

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
import p426f.C7487r;
import p426f.p429c0.C7464p;
import p426f.p429c0.C7465q;
import p426f.p430s.C7506g0;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7613u;
import p451h.C7651c0;
import p451h.C7663e0;
import p451h.C7914v;
import p451h.p452k0.C7687b;
import p451h.p452k0.p454d.AbstractC7695b;
import p451h.p452k0.p454d.C7696c;
import p451h.p452k0.p454d.C7699d;
import p451h.p452k0.p455e.C7713e;
import p451h.p452k0.p457g.C7750f;
import p451h.p452k0.p457g.C7756k;
import p451h.p452k0.p460j.AbstractC7817a;
import p451h.p452k0.p461k.C7837h;
import p466i.AbstractC7932a0;
import p466i.AbstractC7936c0;
import p466i.AbstractC7953g;
import p466i.AbstractC7954h;
import p466i.AbstractC7958k;
import p466i.AbstractC7959l;
import p466i.C7949f;
import p466i.C7955i;
import p466i.C7964q;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.c */
/* loaded from: classes2.dex */
public final class C7643c implements Closeable, Flushable {

    /* renamed from: a */
    public static final C7646b f30063a = new C7646b(null);

    /* renamed from: b */
    private final C7699d f30064b;

    /* renamed from: c */
    private int f30065c;

    /* renamed from: d */
    private int f30066d;

    /* renamed from: e */
    private int f30067e;

    /* renamed from: f */
    private int f30068f;

    /* renamed from: g */
    private int f30069g;

    /* renamed from: h.c$a */
    /* loaded from: classes2.dex */
    public static final class C7644a extends AbstractC7666f0 {

        /* renamed from: a */
        private final AbstractC7954h f30070a;

        /* renamed from: b */
        private final C7699d.C7705d f30071b;

        /* renamed from: c */
        private final String f30072c;

        /* renamed from: d */
        private final String f30073d;

        /* renamed from: h.c$a$a */
        /* loaded from: classes2.dex */
        public static final class C7645a extends AbstractC7959l {

            /* renamed from: c */
            final /* synthetic */ AbstractC7936c0 f30075c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7645a(AbstractC7936c0 abstractC7936c0, AbstractC7936c0 abstractC7936c02) {
                super(abstractC7936c02);
                C7644a.this = r1;
                this.f30075c = abstractC7936c0;
            }

            @Override // p466i.AbstractC7959l, p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                C7644a.this.m1804b().close();
                super.close();
            }
        }

        public C7644a(C7699d.C7705d c7705d, String str, String str2) {
            C7603l.m1980e(c7705d, "snapshot");
            this.f30071b = c7705d;
            this.f30072c = str;
            this.f30073d = str2;
            AbstractC7936c0 m1514d = c7705d.m1514d(1);
            this.f30070a = C7964q.m603d(new C7645a(m1514d, m1514d));
        }

        /* renamed from: b */
        public final C7699d.C7705d m1804b() {
            return this.f30071b;
        }

        @Override // p451h.AbstractC7666f0
        public long contentLength() {
            String str = this.f30073d;
            if (str != null) {
                return C7687b.m1623S(str, -1L);
            }
            return -1L;
        }

        @Override // p451h.AbstractC7666f0
        public C7924y contentType() {
            String str = this.f30072c;
            if (str != null) {
                return C7924y.f31064c.m750b(str);
            }
            return null;
        }

        @Override // p451h.AbstractC7666f0
        public AbstractC7954h source() {
            return this.f30070a;
        }
    }

    /* renamed from: h.c$b */
    /* loaded from: classes2.dex */
    public static final class C7646b {
        private C7646b() {
        }

        public /* synthetic */ C7646b(C7598g c7598g) {
            this();
        }

        /* renamed from: d */
        private final Set<String> m1800d(C7914v c7914v) {
            Set<String> m2151b;
            boolean m2271m;
            List<String> m2221l0;
            CharSequence m2212u0;
            Comparator<String> m2269o;
            int size = c7914v.size();
            TreeSet treeSet = null;
            for (int i = 0; i < size; i++) {
                m2271m = C7464p.m2271m("Vary", c7914v.m848c(i), true);
                if (m2271m) {
                    String m845f = c7914v.m845f(i);
                    if (treeSet == null) {
                        m2269o = C7464p.m2269o(C7613u.f29964a);
                        treeSet = new TreeSet(m2269o);
                    }
                    m2221l0 = C7465q.m2221l0(m845f, new char[]{','}, false, 0, 6, null);
                    for (String str : m2221l0) {
                        Objects.requireNonNull(str, "null cannot be cast to non-null type kotlin.CharSequence");
                        m2212u0 = C7465q.m2212u0(str);
                        treeSet.add(m2212u0.toString());
                    }
                }
            }
            if (treeSet != null) {
                return treeSet;
            }
            m2151b = C7506g0.m2151b();
            return m2151b;
        }

        /* renamed from: e */
        private final C7914v m1799e(C7914v c7914v, C7914v c7914v2) {
            Set<String> m1800d = m1800d(c7914v2);
            if (m1800d.isEmpty()) {
                return C7687b.f30314b;
            }
            C7914v.C7915a c7915a = new C7914v.C7915a();
            int size = c7914v.size();
            for (int i = 0; i < size; i++) {
                String m848c = c7914v.m848c(i);
                if (m1800d.contains(m848c)) {
                    c7915a.m843a(m848c, c7914v.m845f(i));
                }
            }
            return c7915a.m838f();
        }

        /* renamed from: a */
        public final boolean m1803a(C7663e0 c7663e0) {
            C7603l.m1980e(c7663e0, "$this$hasVaryAll");
            return m1800d(c7663e0.m1725K()).contains("*");
        }

        /* renamed from: b */
        public final String m1802b(C7917w c7917w) {
            C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            return C7955i.f31122b.m629d(c7917w.toString()).m640l().mo525i();
        }

        /* renamed from: c */
        public final int m1801c(AbstractC7954h abstractC7954h) {
            C7603l.m1980e(abstractC7954h, "source");
            try {
                long mo548l = abstractC7954h.mo548l();
                String mo543u = abstractC7954h.mo543u();
                if (mo548l >= 0 && mo548l <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
                    if (!(mo543u.length() > 0)) {
                        return (int) mo548l;
                    }
                }
                throw new IOException("expected an int but was \"" + mo548l + mo543u + '\"');
            } catch (NumberFormatException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: f */
        public final C7914v m1798f(C7663e0 c7663e0) {
            C7603l.m1980e(c7663e0, "$this$varyHeaders");
            C7663e0 m1722N = c7663e0.m1722N();
            C7603l.m1982c(m1722N);
            return m1799e(m1722N.m1717S().m1782f(), c7663e0.m1725K());
        }

        /* renamed from: g */
        public final boolean m1797g(C7663e0 c7663e0, C7914v c7914v, C7651c0 c7651c0) {
            C7603l.m1980e(c7663e0, "cachedResponse");
            C7603l.m1980e(c7914v, "cachedRequest");
            C7603l.m1980e(c7651c0, "newRequest");
            Set<String> m1800d = m1800d(c7663e0.m1725K());
            if (!(m1800d instanceof Collection) || !m1800d.isEmpty()) {
                for (String str : m1800d) {
                    if (!C7603l.m1984a(c7914v.m844g(str), c7651c0.m1783e(str))) {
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
    public static final class C7647c {

        /* renamed from: a */
        private static final String f30076a;

        /* renamed from: b */
        private static final String f30077b;

        /* renamed from: c */
        public static final C7648a f30078c = new C7648a(null);

        /* renamed from: d */
        private final String f30079d;

        /* renamed from: e */
        private final C7914v f30080e;

        /* renamed from: f */
        private final String f30081f;

        /* renamed from: g */
        private final EnumC7641b0 f30082g;

        /* renamed from: h */
        private final int f30083h;

        /* renamed from: i */
        private final String f30084i;

        /* renamed from: j */
        private final C7914v f30085j;

        /* renamed from: k */
        private final C7909u f30086k;

        /* renamed from: l */
        private final long f30087l;

        /* renamed from: m */
        private final long f30088m;

        /* renamed from: h.c$c$a */
        /* loaded from: classes2.dex */
        public static final class C7648a {
            private C7648a() {
            }

            public /* synthetic */ C7648a(C7598g c7598g) {
                this();
            }
        }

        static {
            C7837h.C7838a c7838a;
            StringBuilder sb = new StringBuilder();
            sb.append(C7837h.f30844c.m1008g().m1024g());
            sb.append("-Sent-Millis");
            f30076a = sb.toString();
            f30077b = c7838a.m1008g().m1024g() + "-Received-Millis";
        }

        public C7647c(C7663e0 c7663e0) {
            C7603l.m1980e(c7663e0, "response");
            this.f30079d = c7663e0.m1717S().m1777k().toString();
            this.f30080e = C7643c.f30063a.m1798f(c7663e0);
            this.f30081f = c7663e0.m1717S().m1780h();
            this.f30082g = c7663e0.m1719Q();
            this.f30083h = c7663e0.m1731E();
            this.f30084i = c7663e0.m1723M();
            this.f30085j = c7663e0.m1725K();
            this.f30086k = c7663e0.m1729G();
            this.f30087l = c7663e0.m1716T();
            this.f30088m = c7663e0.m1718R();
        }

        public C7647c(AbstractC7936c0 abstractC7936c0) {
            C7909u c7909u;
            C7603l.m1980e(abstractC7936c0, "rawSource");
            try {
                AbstractC7954h m603d = C7964q.m603d(abstractC7936c0);
                this.f30079d = m603d.mo543u();
                this.f30081f = m603d.mo543u();
                C7914v.C7915a c7915a = new C7914v.C7915a();
                int m1801c = C7643c.f30063a.m1801c(m603d);
                boolean z = false;
                for (int i = 0; i < m1801c; i++) {
                    c7915a.m841c(m603d.mo543u());
                }
                this.f30080e = c7915a.m838f();
                C7756k m1312a = C7756k.f30564a.m1312a(m603d.mo543u());
                this.f30082g = m1312a.f30565b;
                this.f30083h = m1312a.f30566c;
                this.f30084i = m1312a.f30567d;
                C7914v.C7915a c7915a2 = new C7914v.C7915a();
                int m1801c2 = C7643c.f30063a.m1801c(m603d);
                for (int i2 = 0; i2 < m1801c2; i2++) {
                    c7915a2.m841c(m603d.mo543u());
                }
                String str = f30076a;
                String m837g = c7915a2.m837g(str);
                String str2 = f30077b;
                String m837g2 = c7915a2.m837g(str2);
                c7915a2.m835i(str);
                c7915a2.m835i(str2);
                long j = 0;
                this.f30087l = m837g != null ? Long.parseLong(m837g) : 0L;
                this.f30088m = m837g2 != null ? Long.parseLong(m837g2) : j;
                this.f30085j = c7915a2.m838f();
                if (m1796a()) {
                    String mo543u = m603d.mo543u();
                    if (mo543u.length() > 0 ? true : z) {
                        throw new IOException("expected \"\" but was \"" + mo543u + '\"');
                    }
                    c7909u = C7909u.f31028a.m855b(!m603d.mo550i() ? EnumC7677h0.Companion.m1663a(m603d.mo543u()) : EnumC7677h0.SSL_3_0, C7679i.f30294r1.m1657b(m603d.mo543u()), m1794c(m603d), m1794c(m603d));
                } else {
                    c7909u = null;
                }
                this.f30086k = c7909u;
            } finally {
                abstractC7936c0.close();
            }
        }

        /* renamed from: a */
        private final boolean m1796a() {
            boolean m2274A;
            m2274A = C7464p.m2274A(this.f30079d, DefaultWebClient.HTTPS_SCHEME, false, 2, null);
            return m2274A;
        }

        /* renamed from: c */
        private final List<Certificate> m1794c(AbstractC7954h abstractC7954h) {
            List<Certificate> m2100g;
            int m1801c = C7643c.f30063a.m1801c(abstractC7954h);
            if (m1801c == -1) {
                m2100g = C7512l.m2100g();
                return m2100g;
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(m1801c);
                for (int i = 0; i < m1801c; i++) {
                    String mo543u = abstractC7954h.mo543u();
                    C7949f c7949f = new C7949f();
                    C7955i m632a = C7955i.f31122b.m632a(mo543u);
                    C7603l.m1982c(m632a);
                    c7949f.mo563w(m632a);
                    arrayList.add(certificateFactory.generateCertificate(c7949f.mo560B()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: e */
        private final void m1792e(AbstractC7953g abstractC7953g, List<? extends Certificate> list) {
            try {
                abstractC7953g.mo562z(list.size()).writeByte(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    byte[] encoded = list.get(i).getEncoded();
                    C7955i.C7956a c7956a = C7955i.f31122b;
                    C7603l.m1981d(encoded, "bytes");
                    abstractC7953g.mo567o(C7955i.C7956a.m627f(c7956a, encoded, 0, 0, 3, null).mo528a()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: b */
        public final boolean m1795b(C7651c0 c7651c0, C7663e0 c7663e0) {
            C7603l.m1980e(c7651c0, "request");
            C7603l.m1980e(c7663e0, "response");
            return C7603l.m1984a(this.f30079d, c7651c0.m1777k().toString()) && C7603l.m1984a(this.f30081f, c7651c0.m1780h()) && C7643c.f30063a.m1797g(c7663e0, this.f30080e, c7651c0);
        }

        /* renamed from: d */
        public final C7663e0 m1793d(C7699d.C7705d c7705d) {
            C7603l.m1980e(c7705d, "snapshot");
            String m849b = this.f30085j.m849b("Content-Type");
            String m849b2 = this.f30085j.m849b("Content-Length");
            return new C7663e0.C7664a().m1694s(new C7651c0.C7652a().m1768i(this.f30079d).m1772e(this.f30081f, null).m1773d(this.f30080e).m1776a()).m1697p(this.f30082g).m1706g(this.f30083h).m1700m(this.f30084i).m1702k(this.f30085j).m1711b(new C7644a(c7705d, m849b, m849b2)).m1704i(this.f30086k).m1693t(this.f30087l).m1696q(this.f30088m).m1710c();
        }

        /* renamed from: f */
        public final void m1791f(C7699d.C7701b c7701b) {
            C7603l.m1980e(c7701b, "editor");
            AbstractC7953g m604c = C7964q.m604c(c7701b.m1536f(0));
            try {
                m604c.mo567o(this.f30079d).writeByte(10);
                m604c.mo567o(this.f30081f).writeByte(10);
                m604c.mo562z(this.f30080e.size()).writeByte(10);
                int size = this.f30080e.size();
                for (int i = 0; i < size; i++) {
                    m604c.mo567o(this.f30080e.m848c(i)).mo567o(": ").mo567o(this.f30080e.m845f(i)).writeByte(10);
                }
                m604c.mo567o(new C7756k(this.f30082g, this.f30083h, this.f30084i).toString()).writeByte(10);
                m604c.mo562z(this.f30085j.size() + 2).writeByte(10);
                int size2 = this.f30085j.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    m604c.mo567o(this.f30085j.m848c(i2)).mo567o(": ").mo567o(this.f30085j.m845f(i2)).writeByte(10);
                }
                m604c.mo567o(f30076a).mo567o(": ").mo562z(this.f30087l).writeByte(10);
                m604c.mo567o(f30077b).mo567o(": ").mo562z(this.f30088m).writeByte(10);
                if (m1796a()) {
                    m604c.writeByte(10);
                    C7909u c7909u = this.f30086k;
                    C7603l.m1982c(c7909u);
                    m604c.mo567o(c7909u.m861a().m1660c()).writeByte(10);
                    m1792e(m604c, this.f30086k.m858d());
                    m1792e(m604c, this.f30086k.m859c());
                    m604c.mo567o(this.f30086k.m857e().javaName()).writeByte(10);
                }
                C7487r c7487r = C7487r.f29901a;
                th = null;
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.c$d */
    /* loaded from: classes2.dex */
    public final class C7649d implements AbstractC7695b {

        /* renamed from: a */
        private final AbstractC7932a0 f30089a;

        /* renamed from: b */
        private final AbstractC7932a0 f30090b;

        /* renamed from: c */
        private boolean f30091c;

        /* renamed from: d */
        private final C7699d.C7701b f30092d;

        /* renamed from: e */
        final /* synthetic */ C7643c f30093e;

        /* renamed from: h.c$d$a */
        /* loaded from: classes2.dex */
        public static final class C7650a extends AbstractC7958k {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7650a(AbstractC7932a0 abstractC7932a0) {
                super(abstractC7932a0);
                C7649d.this = r1;
            }

            @Override // p466i.AbstractC7958k, p466i.AbstractC7932a0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                synchronized (C7649d.this.f30093e) {
                    if (C7649d.this.m1789d()) {
                        return;
                    }
                    C7649d.this.m1788e(true);
                    C7643c c7643c = C7649d.this.f30093e;
                    c7643c.m1811H(c7643c.m1815D() + 1);
                    super.close();
                    C7649d.this.f30092d.m1540b();
                }
            }
        }

        public C7649d(C7643c c7643c, C7699d.C7701b c7701b) {
            C7603l.m1980e(c7701b, "editor");
            this.f30093e = c7643c;
            this.f30092d = c7701b;
            AbstractC7932a0 m1536f = c7701b.m1536f(1);
            this.f30089a = m1536f;
            this.f30090b = new C7650a(m1536f);
        }

        @Override // p451h.p452k0.p454d.AbstractC7695b
        /* renamed from: a */
        public void mo1582a() {
            synchronized (this.f30093e) {
                if (this.f30091c) {
                    return;
                }
                this.f30091c = true;
                C7643c c7643c = this.f30093e;
                c7643c.m1812G(c7643c.m1805n() + 1);
                C7687b.m1608j(this.f30089a);
                try {
                    this.f30092d.m1541a();
                } catch (IOException unused) {
                }
            }
        }

        @Override // p451h.p452k0.p454d.AbstractC7695b
        /* renamed from: b */
        public AbstractC7932a0 mo1581b() {
            return this.f30090b;
        }

        /* renamed from: d */
        public final boolean m1789d() {
            return this.f30091c;
        }

        /* renamed from: e */
        public final void m1788e(boolean z) {
            this.f30091c = z;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7643c(File file, long j) {
        this(file, j, AbstractC7817a.f30810a);
        C7603l.m1980e(file, "directory");
    }

    public C7643c(File file, long j, AbstractC7817a abstractC7817a) {
        C7603l.m1980e(file, "directory");
        C7603l.m1980e(abstractC7817a, "fileSystem");
        this.f30064b = new C7699d(abstractC7817a, file, 201105, 2, j, C7713e.f30422a);
    }

    /* renamed from: b */
    private final void m1807b(C7699d.C7701b c7701b) {
        if (c7701b != null) {
            try {
                c7701b.m1541a();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: D */
    public final int m1815D() {
        return this.f30065c;
    }

    /* renamed from: E */
    public final AbstractC7695b m1814E(C7663e0 c7663e0) {
        C7699d.C7701b c7701b;
        C7603l.m1980e(c7663e0, "response");
        String m1780h = c7663e0.m1717S().m1780h();
        if (C7750f.f30548a.m1335a(c7663e0.m1717S().m1780h())) {
            try {
                m1813F(c7663e0.m1717S());
            } catch (IOException unused) {
            }
            return null;
        } else if (!C7603l.m1984a(m1780h, "GET")) {
            return null;
        } else {
            C7646b c7646b = f30063a;
            if (c7646b.m1803a(c7663e0)) {
                return null;
            }
            C7647c c7647c = new C7647c(c7663e0);
            try {
                c7701b = C7699d.m1562M(this.f30064b, c7646b.m1802b(c7663e0.m1717S().m1777k()), 0L, 2, null);
                if (c7701b == null) {
                    return null;
                }
                try {
                    c7647c.m1791f(c7701b);
                    return new C7649d(this, c7701b);
                } catch (IOException unused2) {
                    m1807b(c7701b);
                    return null;
                }
            } catch (IOException unused3) {
                c7701b = null;
            }
        }
    }

    /* renamed from: F */
    public final void m1813F(C7651c0 c7651c0) {
        C7603l.m1980e(c7651c0, "request");
        this.f30064b.m1549Z(f30063a.m1802b(c7651c0.m1777k()));
    }

    /* renamed from: G */
    public final void m1812G(int i) {
        this.f30066d = i;
    }

    /* renamed from: H */
    public final void m1811H(int i) {
        this.f30065c = i;
    }

    /* renamed from: I */
    public final synchronized void m1810I() {
        this.f30068f++;
    }

    /* renamed from: J */
    public final synchronized void m1809J(C7696c c7696c) {
        C7603l.m1980e(c7696c, "cacheStrategy");
        this.f30069g++;
        if (c7696c.m1579b() != null) {
            this.f30067e++;
        } else if (c7696c.m1580a() != null) {
            this.f30068f++;
        }
    }

    /* renamed from: K */
    public final void m1808K(C7663e0 c7663e0, C7663e0 c7663e02) {
        C7603l.m1980e(c7663e0, "cached");
        C7603l.m1980e(c7663e02, "network");
        C7647c c7647c = new C7647c(c7663e02);
        AbstractC7666f0 m1715b = c7663e0.m1715b();
        Objects.requireNonNull(m1715b, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        C7699d.C7701b c7701b = null;
        try {
            c7701b = ((C7644a) m1715b).m1804b().m1515b();
            if (c7701b == null) {
                return;
            }
            c7647c.m1791f(c7701b);
            c7701b.m1540b();
        } catch (IOException unused) {
            m1807b(c7701b);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30064b.close();
    }

    /* renamed from: d */
    public final C7663e0 m1806d(C7651c0 c7651c0) {
        C7603l.m1980e(c7651c0, "request");
        try {
            C7699d.C7705d m1561N = this.f30064b.m1561N(f30063a.m1802b(c7651c0.m1777k()));
            if (m1561N != null) {
                try {
                    C7647c c7647c = new C7647c(m1561N.m1514d(0));
                    C7663e0 m1793d = c7647c.m1793d(m1561N);
                    if (c7647c.m1795b(c7651c0, m1793d)) {
                        return m1793d;
                    }
                    AbstractC7666f0 m1715b = m1793d.m1715b();
                    if (m1715b != null) {
                        C7687b.m1608j(m1715b);
                    }
                    return null;
                } catch (IOException unused) {
                    C7687b.m1608j(m1561N);
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f30064b.flush();
    }

    /* renamed from: n */
    public final int m1805n() {
        return this.f30066d;
    }
}
