package p448h;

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
import p423f.C7118r;
import p423f.p426c0.C7095p;
import p423f.p426c0.C7096q;
import p423f.p427s.C7137g0;
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.C7243t;
import p448h.C7281c0;
import p448h.C7293e0;
import p448h.C7523v;
import p448h.p449i0.C7313b;
import p448h.p449i0.p451d.AbstractC7321b;
import p448h.p449i0.p451d.C7322c;
import p448h.p449i0.p451d.C7325d;
import p448h.p449i0.p452e.C7339e;
import p448h.p449i0.p454g.C7375f;
import p448h.p449i0.p454g.C7381k;
import p448h.p449i0.p457j.AbstractC7442a;
import p448h.p449i0.p458k.C7462h;
import p462i.AbstractC7543b0;
import p462i.AbstractC7560g;
import p462i.AbstractC7561h;
import p462i.AbstractC7564j;
import p462i.AbstractC7565k;
import p462i.AbstractC7583z;
import p462i.C7557f;
import p462i.C7562i;
import p462i.C7570p;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.c */
/* loaded from: classes2.dex */
public final class C7273c implements Closeable, Flushable {

    /* renamed from: a */
    public static final C7276b f26455a = new C7276b(null);

    /* renamed from: b */
    private final C7325d f26456b;

    /* renamed from: c */
    private int f26457c;

    /* renamed from: d */
    private int f26458d;

    /* renamed from: e */
    private int f26459e;

    /* renamed from: f */
    private int f26460f;

    /* renamed from: g */
    private int f26461g;

    /* renamed from: h.c$a */
    /* loaded from: classes2.dex */
    public static final class C7274a extends AbstractC7296f0 {

        /* renamed from: a */
        private final AbstractC7561h f26462a;

        /* renamed from: b */
        private final C7325d.C7331d f26463b;

        /* renamed from: c */
        private final String f26464c;

        /* renamed from: d */
        private final String f26465d;

        /* renamed from: h.c$a$a */
        /* loaded from: classes2.dex */
        public static final class C7275a extends AbstractC7565k {

            /* renamed from: c */
            final /* synthetic */ AbstractC7543b0 f26467c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7275a(AbstractC7543b0 abstractC7543b0, AbstractC7543b0 abstractC7543b02) {
                super(abstractC7543b02);
                C7274a.this = r1;
                this.f26467c = abstractC7543b0;
            }

            @Override // p462i.AbstractC7565k, p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                C7274a.this.mo25168b().close();
                super.close();
            }
        }

        public C7274a(C7325d.C7331d c7331d, String str, String str2) {
            C7234l.m30617e(c7331d, "snapshot");
            this.f26463b = c7331d;
            this.f26464c = str;
            this.f26465d = str2;
            AbstractC7543b0 mo25380d = c7331d.mo25380d(1);
            this.f26462a = C7570p.m32194d(new C7275a(mo25380d, mo25380d));
        }

        /* renamed from: b */
        public final C7325d.C7331d mo25168b() {
            return this.f26463b;
        }

        @Override // p448h.AbstractC7296f0
        public long contentLength() {
            String str = this.f26465d;
            if (str != null) {
                return C7313b.m30993Q(str, -1L);
            }
            return -1L;
        }

        @Override // p448h.AbstractC7296f0
        public C7533y contentType() {
            String str = this.f26464c;
            if (str != null) {
                return C7533y.f27353c.mo25939b(str);
            }
            return null;
        }

        @Override // p448h.AbstractC7296f0
        public AbstractC7561h source() {
            return this.f26462a;
        }
    }

    /* renamed from: h.c$b */
    /* loaded from: classes2.dex */
    public static final class C7276b {
        private C7276b() {
        }

        public /* synthetic */ C7276b(C7229g c7229g) {
            this();
        }

        /* renamed from: d */
        private final Set<String> m30804d(C7523v c7523v) {
            Set<String> m30438b;
            boolean m30315m;
            List<String> m30363i0;
            CharSequence m30372r0;
            Comparator<String> m30316n;
            int size = c7523v.size();
            TreeSet treeSet = null;
            for (int i = 0; i < size; i++) {
                m30315m = C7095p.m30315m("Vary", c7523v.mo25865c(i), true);
                if (m30315m) {
                    String mo25868f = c7523v.mo25868f(i);
                    if (treeSet == null) {
                        m30316n = C7095p.m30316n(C7243t.f26356a);
                        treeSet = new TreeSet(m30316n);
                    }
                    m30363i0 = C7096q.m30363i0(mo25868f, new char[]{','}, false, 0, 6, null);
                    for (String str : m30363i0) {
                        Objects.requireNonNull(str, "null cannot be cast to non-null type kotlin.CharSequence");
                        m30372r0 = C7096q.m30372r0(str);
                        treeSet.add(m30372r0.toString());
                    }
                }
            }
            if (treeSet != null) {
                return treeSet;
            }
            m30438b = C7137g0.m30438b();
            return m30438b;
        }

        /* renamed from: e */
        private final C7523v m30805e(C7523v c7523v, C7523v c7523v2) {
            Set<String> m30804d = m30804d(c7523v2);
            if (m30804d.isEmpty()) {
                return C7313b.f26705b;
            }
            C7523v.C7524a c7524a = new C7523v.C7524a();
            int size = c7523v.size();
            for (int i = 0; i < size; i++) {
                String mo25865c = c7523v.mo25865c(i);
                if (m30804d.contains(mo25865c)) {
                    c7524a.mo25874a(mo25865c, c7523v.mo25868f(i));
                }
            }
            return c7524a.mo25879f();
        }

        /* renamed from: a */
        public final boolean mo25170a(C7293e0 c7293e0) {
            C7234l.m30617e(c7293e0, "$this$hasVaryAll");
            return m30804d(c7293e0.mo25243I()).contains("*");
        }

        /* renamed from: b */
        public final String mo25171b(C7526w c7526w) {
            C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            return C7562i.f27404b.mo26082d(c7526w.toString()).mo26066l().mo26063i();
        }

        /* renamed from: c */
        public final int mo25172c(AbstractC7561h abstractC7561h) {
            C7234l.m30617e(abstractC7561h, "source");
            try {
                long mo26010j = abstractC7561h.mo26010j();
                String mo26026s = abstractC7561h.mo26026s();
                if (mo26010j >= 0 && mo26010j <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
                    if (!(mo26026s.length() > 0)) {
                        return (int) mo26010j;
                    }
                }
                throw new IOException("expected an int but was \"" + mo26010j + mo26026s + '\"');
            } catch (NumberFormatException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: f */
        public final C7523v mo25173f(C7293e0 c7293e0) {
            C7234l.m30617e(c7293e0, "$this$varyHeaders");
            C7293e0 mo25246L = c7293e0.mo25246L();
            C7234l.m30615c(mo25246L);
            return m30805e(mo25246L.mo25251Q().mo25188f(), c7293e0.mo25243I());
        }

        /* renamed from: g */
        public final boolean mo25174g(C7293e0 c7293e0, C7523v c7523v, C7281c0 c7281c0) {
            C7234l.m30617e(c7293e0, "cachedResponse");
            C7234l.m30617e(c7523v, "cachedRequest");
            C7234l.m30617e(c7281c0, "newRequest");
            Set<String> m30804d = m30804d(c7293e0.mo25243I());
            if (!(m30804d instanceof Collection) || !m30804d.isEmpty()) {
                for (String str : m30804d) {
                    if (!C7234l.m30613a(c7523v.mo25869g(str), c7281c0.mo25187e(str))) {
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
    public static final class C7277c {

        /* renamed from: a */
        private static final String f26468a;

        /* renamed from: b */
        private static final String f26469b;

        /* renamed from: c */
        public static final C7278a f26470c = new C7278a(null);

        /* renamed from: d */
        private final String f26471d;

        /* renamed from: e */
        private final C7523v f26472e;

        /* renamed from: f */
        private final String f26473f;

        /* renamed from: g */
        private final EnumC7271b0 f26474g;

        /* renamed from: h */
        private final int f26475h;

        /* renamed from: i */
        private final String f26476i;

        /* renamed from: j */
        private final C7523v f26477j;

        /* renamed from: k */
        private final C7518u f26478k;

        /* renamed from: l */
        private final long f26479l;

        /* renamed from: m */
        private final long f26480m;

        /* renamed from: h.c$c$a */
        /* loaded from: classes2.dex */
        public static final class C7278a {
            private C7278a() {
            }

            public /* synthetic */ C7278a(C7229g c7229g) {
                this();
            }
        }

        static {
            C7462h.C7463a c7463a;
            StringBuilder sb = new StringBuilder();
            sb.append(C7462h.f27232c.mo25766g().mo25761g());
            sb.append("-Sent-Millis");
            f26468a = sb.toString();
            f26469b = c7463a.mo25766g().mo25761g() + "-Received-Millis";
        }

        public C7277c(C7293e0 c7293e0) {
            C7234l.m30617e(c7293e0, "response");
            this.f26471d = c7293e0.mo25251Q().mo25193k().toString();
            this.f26472e = C7273c.f26455a.mo25173f(c7293e0);
            this.f26473f = c7293e0.mo25251Q().mo25190h();
            this.f26474g = c7293e0.mo25249O();
            this.f26475h = c7293e0.mo25238C();
            this.f26476i = c7293e0.mo25245K();
            this.f26477j = c7293e0.mo25243I();
            this.f26478k = c7293e0.mo25240E();
            this.f26479l = c7293e0.mo25252R();
            this.f26480m = c7293e0.mo25250P();
        }

        public C7277c(AbstractC7543b0 abstractC7543b0) {
            C7518u c7518u;
            C7234l.m30617e(abstractC7543b0, "rawSource");
            try {
                AbstractC7561h m32194d = C7570p.m32194d(abstractC7543b0);
                this.f26471d = m32194d.mo26026s();
                this.f26473f = m32194d.mo26026s();
                C7523v.C7524a c7524a = new C7523v.C7524a();
                int mo25172c = C7273c.f26455a.mo25172c(m32194d);
                boolean z = false;
                for (int i = 0; i < mo25172c; i++) {
                    c7524a.mo25876c(m32194d.mo26026s());
                }
                this.f26472e = c7524a.mo25879f();
                C7381k mo25543a = C7381k.f26952a.mo25543a(m32194d.mo26026s());
                this.f26474g = mo25543a.f26953b;
                this.f26475h = mo25543a.f26954c;
                this.f26476i = mo25543a.f26955d;
                C7523v.C7524a c7524a2 = new C7523v.C7524a();
                int mo25172c2 = C7273c.f26455a.mo25172c(m32194d);
                for (int i2 = 0; i2 < mo25172c2; i2++) {
                    c7524a2.mo25876c(m32194d.mo26026s());
                }
                String str = f26468a;
                String mo25880g = c7524a2.mo25880g(str);
                String str2 = f26469b;
                String mo25880g2 = c7524a2.mo25880g(str2);
                c7524a2.mo25882i(str);
                c7524a2.mo25882i(str2);
                long j = 0;
                this.f26479l = mo25880g != null ? Long.parseLong(mo25880g) : 0L;
                this.f26480m = mo25880g2 != null ? Long.parseLong(mo25880g2) : j;
                this.f26477j = c7524a2.mo25879f();
                if (m30811a()) {
                    String mo26026s = m32194d.mo26026s();
                    if (mo26026s.length() > 0 ? true : z) {
                        throw new IOException("expected \"\" but was \"" + mo26026s + '\"');
                    }
                    c7518u = C7518u.f27317a.mo25860b(!m32194d.mo26004h() ? EnumC7307h0.Companion.mo25325a(m32194d.mo26026s()) : EnumC7307h0.SSL_3_0, C7309i.f26686r1.mo25330b(m32194d.mo26026s()), m30812c(m32194d), m30812c(m32194d));
                } else {
                    c7518u = null;
                }
                this.f26478k = c7518u;
            } finally {
                abstractC7543b0.close();
            }
        }

        /* renamed from: a */
        private final boolean m30811a() {
            boolean m30328z;
            m30328z = C7095p.m30328z(this.f26471d, DefaultWebClient.HTTPS_SCHEME, false, 2, null);
            return m30328z;
        }

        /* renamed from: c */
        private final List<Certificate> m30812c(AbstractC7561h abstractC7561h) {
            List<Certificate> m30485f;
            int mo25172c = C7273c.f26455a.mo25172c(abstractC7561h);
            if (mo25172c == -1) {
                m30485f = C7143l.m30485f();
                return m30485f;
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(mo25172c);
                for (int i = 0; i < mo25172c; i++) {
                    String mo26026s = abstractC7561h.mo26026s();
                    C7557f c7557f = new C7557f();
                    C7562i mo26079a = C7562i.f27404b.mo26079a(mo26026s);
                    C7234l.m30615c(mo26079a);
                    c7557f.mo26030u(mo26079a);
                    arrayList.add(certificateFactory.generateCertificate(c7557f.mo26041z()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: e */
        private final void m30813e(AbstractC7560g abstractC7560g, List<? extends Certificate> list) {
            try {
                abstractC7560g.mo26039x(list.size()).writeByte(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    byte[] encoded = list.get(i).getEncoded();
                    C7562i.C7563a c7563a = C7562i.f27404b;
                    C7234l.m30616d(encoded, "bytes");
                    abstractC7560g.mo26015m(C7562i.C7563a.m32158f(c7563a, encoded, 0, 0, 3, null).mo26052a()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: b */
        public final boolean mo25175b(C7281c0 c7281c0, C7293e0 c7293e0) {
            C7234l.m30617e(c7281c0, "request");
            C7234l.m30617e(c7293e0, "response");
            return C7234l.m30613a(this.f26471d, c7281c0.mo25193k().toString()) && C7234l.m30613a(this.f26473f, c7281c0.mo25190h()) && C7273c.f26455a.mo25174g(c7293e0, this.f26472e, c7281c0);
        }

        /* renamed from: d */
        public final C7293e0 mo25176d(C7325d.C7331d c7331d) {
            C7234l.m30617e(c7331d, "snapshot");
            String mo25864b = this.f26477j.mo25864b("Content-Type");
            String mo25864b2 = this.f26477j.mo25864b("Content-Length");
            return new C7293e0.C7294a().mo25274s(new C7281c0.C7282a().mo25203i(this.f26471d).mo25199e(this.f26473f, null).mo25198d(this.f26472e).mo25195a()).mo25271p(this.f26474g).mo25262g(this.f26475h).mo25268m(this.f26476i).mo25266k(this.f26477j).mo25259b(new C7274a(c7331d, mo25864b, mo25864b2)).mo25264i(this.f26478k).mo25275t(this.f26479l).mo25272q(this.f26480m).mo25260c();
        }

        /* renamed from: f */
        public final void mo25177f(C7325d.C7327b c7327b) {
            C7234l.m30617e(c7327b, "editor");
            AbstractC7560g m32193c = C7570p.m32193c(c7327b.mo25359f(0));
            try {
                m32193c.mo26015m(this.f26471d).writeByte(10);
                m32193c.mo26015m(this.f26473f).writeByte(10);
                m32193c.mo26039x(this.f26472e.size()).writeByte(10);
                int size = this.f26472e.size();
                for (int i = 0; i < size; i++) {
                    m32193c.mo26015m(this.f26472e.mo25865c(i)).mo26015m(": ").mo26015m(this.f26472e.mo25868f(i)).writeByte(10);
                }
                m32193c.mo26015m(new C7381k(this.f26474g, this.f26475h, this.f26476i).toString()).writeByte(10);
                m32193c.mo26039x(this.f26477j.size() + 2).writeByte(10);
                int size2 = this.f26477j.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    m32193c.mo26015m(this.f26477j.mo25865c(i2)).mo26015m(": ").mo26015m(this.f26477j.mo25868f(i2)).writeByte(10);
                }
                m32193c.mo26015m(f26468a).mo26015m(": ").mo26039x(this.f26479l).writeByte(10);
                m32193c.mo26015m(f26469b).mo26015m(": ").mo26039x(this.f26480m).writeByte(10);
                if (m30811a()) {
                    m32193c.writeByte(10);
                    C7518u c7518u = this.f26478k;
                    C7234l.m30615c(c7518u);
                    m32193c.mo26015m(c7518u.mo25852a().mo25326c()).writeByte(10);
                    m30813e(m32193c, this.f26478k.mo25854d());
                    m30813e(m32193c, this.f26478k.mo25853c());
                    m32193c.mo26015m(this.f26478k.mo25855e().javaName()).writeByte(10);
                }
                C7118r c7118r = C7118r.f26294a;
                th = null;
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h.c$d */
    /* loaded from: classes2.dex */
    public final class C7279d implements AbstractC7321b {

        /* renamed from: a */
        private final AbstractC7583z f26481a;

        /* renamed from: b */
        private final AbstractC7583z f26482b;

        /* renamed from: c */
        private boolean f26483c;

        /* renamed from: d */
        private final C7325d.C7327b f26484d;

        /* renamed from: e */
        final /* synthetic */ C7273c f26485e;

        /* renamed from: h.c$d$a */
        /* loaded from: classes2.dex */
        public static final class C7280a extends AbstractC7564j {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7280a(AbstractC7583z abstractC7583z) {
                super(abstractC7583z);
                C7279d.this = r1;
            }

            @Override // p462i.AbstractC7564j, p462i.AbstractC7583z, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                synchronized (C7279d.this.f26485e) {
                    if (C7279d.this.mo25180d()) {
                        return;
                    }
                    C7279d.this.mo25181e(true);
                    C7273c c7273c = C7279d.this.f26485e;
                    c7273c.mo25160F(c7273c.mo25156B() + 1);
                    super.close();
                    C7279d.this.f26484d.mo25355b();
                }
            }
        }

        public C7279d(C7273c c7273c, C7325d.C7327b c7327b) {
            C7234l.m30617e(c7327b, "editor");
            this.f26485e = c7273c;
            this.f26484d = c7327b;
            AbstractC7583z mo25359f = c7327b.mo25359f(1);
            this.f26481a = mo25359f;
            this.f26482b = new C7280a(mo25359f);
        }

        @Override // p448h.p449i0.p451d.AbstractC7321b
        /* renamed from: a */
        public void mo25178a() {
            synchronized (this.f26485e) {
                if (this.f26483c) {
                    return;
                }
                this.f26483c = true;
                C7273c c7273c = this.f26485e;
                c7273c.mo25159E(c7273c.mo25167l() + 1);
                C7313b.m31008j(this.f26481a);
                try {
                    this.f26484d.mo25354a();
                } catch (IOException unused) {
                }
            }
        }

        @Override // p448h.p449i0.p451d.AbstractC7321b
        /* renamed from: b */
        public AbstractC7583z mo25179b() {
            return this.f26482b;
        }

        /* renamed from: d */
        public final boolean mo25180d() {
            return this.f26483c;
        }

        /* renamed from: e */
        public final void mo25181e(boolean z) {
            this.f26483c = z;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7273c(File file, long j) {
        this(file, j, AbstractC7442a.f27198a);
        C7234l.m30617e(file, "directory");
    }

    public C7273c(File file, long j, AbstractC7442a abstractC7442a) {
        C7234l.m30617e(file, "directory");
        C7234l.m30617e(abstractC7442a, "fileSystem");
        this.f26456b = new C7325d(abstractC7442a, file, 201105, 2, j, C7339e.f26813a);
    }

    /* renamed from: b */
    private final void m30792b(C7325d.C7327b c7327b) {
        if (c7327b != null) {
            try {
                c7327b.mo25354a();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: B */
    public final int mo25156B() {
        return this.f26457c;
    }

    /* renamed from: C */
    public final AbstractC7321b mo25157C(C7293e0 c7293e0) {
        C7325d.C7327b c7327b;
        C7234l.m30617e(c7293e0, "response");
        String mo25190h = c7293e0.mo25251Q().mo25190h();
        if (C7375f.f26936a.mo25525a(c7293e0.mo25251Q().mo25190h())) {
            try {
                mo25158D(c7293e0.mo25251Q());
            } catch (IOException unused) {
            }
            return null;
        } else if (!C7234l.m30613a(mo25190h, "GET")) {
            return null;
        } else {
            C7276b c7276b = f26455a;
            if (c7276b.mo25170a(c7293e0)) {
                return null;
            }
            C7277c c7277c = new C7277c(c7293e0);
            try {
                c7327b = C7325d.m31053K(this.f26456b, c7276b.mo25171b(c7293e0.mo25251Q().mo25193k()), 0L, 2, null);
                if (c7327b == null) {
                    return null;
                }
                try {
                    c7277c.mo25177f(c7327b);
                    return new C7279d(this, c7327b);
                } catch (IOException unused2) {
                    m30792b(c7327b);
                    return null;
                }
            } catch (IOException unused3) {
                c7327b = null;
            }
        }
    }

    /* renamed from: D */
    public final void mo25158D(C7281c0 c7281c0) {
        C7234l.m30617e(c7281c0, "request");
        this.f26456b.mo25349X(f26455a.mo25171b(c7281c0.mo25193k()));
    }

    /* renamed from: E */
    public final void mo25159E(int i) {
        this.f26458d = i;
    }

    /* renamed from: F */
    public final void mo25160F(int i) {
        this.f26457c = i;
    }

    /* renamed from: G */
    public final synchronized void mo25161G() {
        this.f26460f++;
    }

    /* renamed from: H */
    public final synchronized void mo25162H(C7322c c7322c) {
        C7234l.m30617e(c7322c, "cacheStrategy");
        this.f26461g++;
        if (c7322c.mo25336b() != null) {
            this.f26459e++;
        } else if (c7322c.mo25335a() != null) {
            this.f26460f++;
        }
    }

    /* renamed from: I */
    public final void mo25163I(C7293e0 c7293e0, C7293e0 c7293e02) {
        C7234l.m30617e(c7293e0, "cached");
        C7234l.m30617e(c7293e02, "network");
        C7277c c7277c = new C7277c(c7293e02);
        AbstractC7296f0 mo25253b = c7293e0.mo25253b();
        Objects.requireNonNull(mo25253b, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        C7325d.C7327b c7327b = null;
        try {
            c7327b = ((C7274a) mo25253b).mo25168b().mo25378b();
            if (c7327b == null) {
                return;
            }
            c7277c.mo25177f(c7327b);
            c7327b.mo25355b();
        } catch (IOException unused) {
            m30792b(c7327b);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f26456b.close();
    }

    /* renamed from: d */
    public final C7293e0 mo25165d(C7281c0 c7281c0) {
        C7234l.m30617e(c7281c0, "request");
        try {
            C7325d.C7331d mo25342L = this.f26456b.mo25342L(f26455a.mo25171b(c7281c0.mo25193k()));
            if (mo25342L != null) {
                try {
                    C7277c c7277c = new C7277c(mo25342L.mo25380d(0));
                    C7293e0 mo25176d = c7277c.mo25176d(mo25342L);
                    if (c7277c.mo25175b(c7281c0, mo25176d)) {
                        return mo25176d;
                    }
                    AbstractC7296f0 mo25253b = mo25176d.mo25253b();
                    if (mo25253b != null) {
                        C7313b.m31008j(mo25253b);
                    }
                    return null;
                } catch (IOException unused) {
                    C7313b.m31008j(mo25342L);
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f26456b.flush();
    }

    /* renamed from: l */
    public final int mo25167l() {
        return this.f26458d;
    }
}
