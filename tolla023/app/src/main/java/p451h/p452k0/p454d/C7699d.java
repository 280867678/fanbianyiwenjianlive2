package p451h.p452k0.p454d;

import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import p426f.C7444c;
import p426f.C7487r;
import p426f.p429c0.C7451f;
import p426f.p429c0.C7464p;
import p426f.p429c0.C7465q;
import p426f.p439w.C7559b;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.p452k0.C7687b;
import p451h.p452k0.p455e.AbstractC7709a;
import p451h.p452k0.p455e.C7712d;
import p451h.p452k0.p455e.C7713e;
import p451h.p452k0.p460j.AbstractC7817a;
import p451h.p452k0.p461k.C7837h;
import p466i.AbstractC7932a0;
import p466i.AbstractC7936c0;
import p466i.AbstractC7953g;
import p466i.AbstractC7954h;
import p466i.AbstractC7959l;
import p466i.C7964q;

/* renamed from: h.k0.d.d */
/* loaded from: classes2.dex */
public final class C7699d implements Closeable, Flushable {

    /* renamed from: A */
    private long f30360A;

    /* renamed from: B */
    private final C7712d f30361B;

    /* renamed from: D */
    private final AbstractC7817a f30363D;

    /* renamed from: G */
    private final File f30364G;

    /* renamed from: H */
    private final int f30365H;

    /* renamed from: I */
    private final int f30366I;

    /* renamed from: m */
    private long f30367m;

    /* renamed from: n */
    private final File f30368n;

    /* renamed from: o */
    private final File f30369o;

    /* renamed from: p */
    private final File f30370p;

    /* renamed from: q */
    private long f30371q;

    /* renamed from: r */
    private AbstractC7953g f30372r;

    /* renamed from: t */
    private int f30374t;

    /* renamed from: u */
    private boolean f30375u;

    /* renamed from: v */
    private boolean f30376v;

    /* renamed from: w */
    private boolean f30377w;

    /* renamed from: x */
    private boolean f30378x;

    /* renamed from: y */
    private boolean f30379y;

    /* renamed from: z */
    private boolean f30380z;

    /* renamed from: l */
    public static final C7700a f30359l = new C7700a(null);

    /* renamed from: a */
    public static final String f30348a = "journal";

    /* renamed from: b */
    public static final String f30349b = "journal.tmp";

    /* renamed from: c */
    public static final String f30350c = "journal.bkp";

    /* renamed from: d */
    public static final String f30351d = "libcore.io.DiskLruCache";

    /* renamed from: e */
    public static final String f30352e = SdkVersion.MINI_VERSION;

    /* renamed from: f */
    public static final long f30353f = -1;

    /* renamed from: g */
    public static final C7451f f30354g = new C7451f("[a-z0-9_-]{1,120}");

    /* renamed from: h */
    public static final String f30355h = "CLEAN";

    /* renamed from: i */
    public static final String f30356i = "DIRTY";

    /* renamed from: j */
    public static final String f30357j = "REMOVE";

    /* renamed from: k */
    public static final String f30358k = "READ";

    /* renamed from: s */
    private final LinkedHashMap<String, C7703c> f30373s = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: C */
    private final C7706e f30362C = new C7706e(C7687b.f30321i + " Cache");

    /* renamed from: h.k0.d.d$a */
    /* loaded from: classes2.dex */
    public static final class C7700a {
        private C7700a() {
        }

        public /* synthetic */ C7700a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: h.k0.d.d$b */
    /* loaded from: classes2.dex */
    public final class C7701b {

        /* renamed from: a */
        private final boolean[] f30381a;

        /* renamed from: b */
        private boolean f30382b;

        /* renamed from: c */
        private final C7703c f30383c;

        /* renamed from: d */
        final /* synthetic */ C7699d f30384d;

        /* renamed from: h.k0.d.d$b$a */
        /* loaded from: classes2.dex */
        public static final class C7702a extends AbstractC7605m implements AbstractC7578l<IOException, C7487r> {

            /* renamed from: c */
            final /* synthetic */ int f30386c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7702a(int i) {
                super(1);
                C7701b.this = r1;
                this.f30386c = i;
            }

            @Override // p426f.p440x.p441b.AbstractC7578l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7487r mo368a(IOException iOException) {
                m1535d(iOException);
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m1535d(IOException iOException) {
                C7603l.m1980e(iOException, "it");
                synchronized (C7701b.this.f30384d) {
                    C7701b.this.m1539c();
                    C7487r c7487r = C7487r.f29901a;
                }
            }
        }

        public C7701b(C7699d c7699d, C7703c c7703c) {
            C7603l.m1980e(c7703c, "entry");
            this.f30384d = c7699d;
            this.f30383c = c7703c;
            this.f30381a = c7703c.m1528g() ? null : new boolean[c7699d.m1557R()];
        }

        /* renamed from: a */
        public final void m1541a() {
            synchronized (this.f30384d) {
                if (!(!this.f30382b)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (C7603l.m1984a(this.f30383c.m1533b(), this)) {
                    this.f30384d.m1565J(this, false);
                }
                this.f30382b = true;
                C7487r c7487r = C7487r.f29901a;
            }
        }

        /* renamed from: b */
        public final void m1540b() {
            synchronized (this.f30384d) {
                if (!(!this.f30382b)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (C7603l.m1984a(this.f30383c.m1533b(), this)) {
                    this.f30384d.m1565J(this, true);
                }
                this.f30382b = true;
                C7487r c7487r = C7487r.f29901a;
            }
        }

        /* renamed from: c */
        public final void m1539c() {
            if (C7603l.m1984a(this.f30383c.m1533b(), this)) {
                if (this.f30384d.f30376v) {
                    this.f30384d.m1565J(this, false);
                } else {
                    this.f30383c.m1518q(true);
                }
            }
        }

        /* renamed from: d */
        public final C7703c m1538d() {
            return this.f30383c;
        }

        /* renamed from: e */
        public final boolean[] m1537e() {
            return this.f30381a;
        }

        /* renamed from: f */
        public final AbstractC7932a0 m1536f(int i) {
            synchronized (this.f30384d) {
                if (!this.f30382b) {
                    if (!C7603l.m1984a(this.f30383c.m1533b(), this)) {
                        return C7964q.m605b();
                    }
                    if (!this.f30383c.m1528g()) {
                        boolean[] zArr = this.f30381a;
                        C7603l.m1982c(zArr);
                        zArr[i] = true;
                    }
                    try {
                        return new C7708e(this.f30384d.m1558Q().mo1059b(this.f30383c.m1532c().get(i)), new C7702a(i));
                    } catch (FileNotFoundException unused) {
                        return C7964q.m605b();
                    }
                }
                throw new IllegalStateException("Check failed.".toString());
            }
        }
    }

    /* renamed from: h.k0.d.d$c */
    /* loaded from: classes2.dex */
    public final class C7703c {

        /* renamed from: a */
        private final long[] f30387a;

        /* renamed from: b */
        private final List<File> f30388b = new ArrayList();

        /* renamed from: c */
        private final List<File> f30389c = new ArrayList();

        /* renamed from: d */
        private boolean f30390d;

        /* renamed from: e */
        private boolean f30391e;

        /* renamed from: f */
        private C7701b f30392f;

        /* renamed from: g */
        private int f30393g;

        /* renamed from: h */
        private long f30394h;

        /* renamed from: i */
        private final String f30395i;

        /* renamed from: j */
        final /* synthetic */ C7699d f30396j;

        /* renamed from: h.k0.d.d$c$a */
        /* loaded from: classes2.dex */
        public static final class C7704a extends AbstractC7959l {

            /* renamed from: b */
            private boolean f30397b;

            /* renamed from: d */
            final /* synthetic */ AbstractC7936c0 f30399d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7704a(AbstractC7936c0 abstractC7936c0, AbstractC7936c0 abstractC7936c02) {
                super(abstractC7936c02);
                C7703c.this = r1;
                this.f30399d = abstractC7936c0;
            }

            @Override // p466i.AbstractC7959l, p466i.AbstractC7936c0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                super.close();
                if (!this.f30397b) {
                    this.f30397b = true;
                    synchronized (C7703c.this.f30396j) {
                        C7703c c7703c = C7703c.this;
                        c7703c.m1521n(c7703c.m1529f() - 1);
                        if (C7703c.this.m1529f() == 0 && C7703c.this.m1526i()) {
                            C7703c c7703c2 = C7703c.this;
                            c7703c2.f30396j.m1548a0(c7703c2);
                        }
                        C7487r c7487r = C7487r.f29901a;
                    }
                }
            }
        }

        public C7703c(C7699d c7699d, String str) {
            C7603l.m1980e(str, "key");
            this.f30396j = c7699d;
            this.f30395i = str;
            this.f30387a = new long[c7699d.m1557R()];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            int m1557R = c7699d.m1557R();
            for (int i = 0; i < m1557R; i++) {
                sb.append(i);
                this.f30388b.add(new File(c7699d.m1559P(), sb.toString()));
                sb.append(".tmp");
                this.f30389c.add(new File(c7699d.m1559P(), sb.toString()));
                sb.setLength(length);
            }
        }

        /* renamed from: j */
        private final Void m1525j(List<String> list) {
            throw new IOException("unexpected journal line: " + list);
        }

        /* renamed from: k */
        private final AbstractC7936c0 m1524k(int i) {
            AbstractC7936c0 mo1060a = this.f30396j.m1558Q().mo1060a(this.f30388b.get(i));
            if (this.f30396j.f30376v) {
                return mo1060a;
            }
            this.f30393g++;
            return new C7704a(mo1060a, mo1060a);
        }

        /* renamed from: a */
        public final List<File> m1534a() {
            return this.f30388b;
        }

        /* renamed from: b */
        public final C7701b m1533b() {
            return this.f30392f;
        }

        /* renamed from: c */
        public final List<File> m1532c() {
            return this.f30389c;
        }

        /* renamed from: d */
        public final String m1531d() {
            return this.f30395i;
        }

        /* renamed from: e */
        public final long[] m1530e() {
            return this.f30387a;
        }

        /* renamed from: f */
        public final int m1529f() {
            return this.f30393g;
        }

        /* renamed from: g */
        public final boolean m1528g() {
            return this.f30390d;
        }

        /* renamed from: h */
        public final long m1527h() {
            return this.f30394h;
        }

        /* renamed from: i */
        public final boolean m1526i() {
            return this.f30391e;
        }

        /* renamed from: l */
        public final void m1523l(C7701b c7701b) {
            this.f30392f = c7701b;
        }

        /* renamed from: m */
        public final void m1522m(List<String> list) {
            C7603l.m1980e(list, "strings");
            if (list.size() != this.f30396j.m1557R()) {
                m1525j(list);
                throw new C7444c();
            }
            try {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    this.f30387a[i] = Long.parseLong(list.get(i));
                }
            } catch (NumberFormatException unused) {
                m1525j(list);
                throw new C7444c();
            }
        }

        /* renamed from: n */
        public final void m1521n(int i) {
            this.f30393g = i;
        }

        /* renamed from: o */
        public final void m1520o(boolean z) {
            this.f30390d = z;
        }

        /* renamed from: p */
        public final void m1519p(long j) {
            this.f30394h = j;
        }

        /* renamed from: q */
        public final void m1518q(boolean z) {
            this.f30391e = z;
        }

        /* renamed from: r */
        public final C7705d m1517r() {
            C7699d c7699d = this.f30396j;
            if (C7687b.f30320h && !Thread.holdsLock(c7699d)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread currentThread = Thread.currentThread();
                C7603l.m1981d(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(" MUST hold lock on ");
                sb.append(c7699d);
                throw new AssertionError(sb.toString());
            } else if (!this.f30390d) {
                return null;
            } else {
                if (!this.f30396j.f30376v && (this.f30392f != null || this.f30391e)) {
                    return null;
                }
                ArrayList<AbstractC7936c0> arrayList = new ArrayList();
                long[] jArr = (long[]) this.f30387a.clone();
                try {
                    int m1557R = this.f30396j.m1557R();
                    for (int i = 0; i < m1557R; i++) {
                        arrayList.add(m1524k(i));
                    }
                    return new C7705d(this.f30396j, this.f30395i, this.f30394h, arrayList, jArr);
                } catch (FileNotFoundException unused) {
                    for (AbstractC7936c0 abstractC7936c0 : arrayList) {
                        C7687b.m1608j(abstractC7936c0);
                    }
                    try {
                        this.f30396j.m1548a0(this);
                    } catch (IOException unused2) {
                    }
                    return null;
                }
            }
        }

        /* renamed from: s */
        public final void m1516s(AbstractC7953g abstractC7953g) {
            C7603l.m1980e(abstractC7953g, "writer");
            for (long j : this.f30387a) {
                abstractC7953g.writeByte(32).mo562z(j);
            }
        }
    }

    /* renamed from: h.k0.d.d$d */
    /* loaded from: classes2.dex */
    public final class C7705d implements Closeable {

        /* renamed from: a */
        private final String f30400a;

        /* renamed from: b */
        private final long f30401b;

        /* renamed from: c */
        private final List<AbstractC7936c0> f30402c;

        /* renamed from: d */
        private final long[] f30403d;

        /* renamed from: e */
        final /* synthetic */ C7699d f30404e;

        /* JADX WARN: Multi-variable type inference failed */
        public C7705d(C7699d c7699d, String str, long j, List<? extends AbstractC7936c0> list, long[] jArr) {
            C7603l.m1980e(str, "key");
            C7603l.m1980e(list, "sources");
            C7603l.m1980e(jArr, "lengths");
            this.f30404e = c7699d;
            this.f30400a = str;
            this.f30401b = j;
            this.f30402c = list;
            this.f30403d = jArr;
        }

        /* renamed from: b */
        public final C7701b m1515b() {
            return this.f30404e.m1563L(this.f30400a, this.f30401b);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (AbstractC7936c0 abstractC7936c0 : this.f30402c) {
                C7687b.m1608j(abstractC7936c0);
            }
        }

        /* renamed from: d */
        public final AbstractC7936c0 m1514d(int i) {
            return this.f30402c.get(i);
        }
    }

    /* renamed from: h.k0.d.d$e */
    /* loaded from: classes2.dex */
    public static final class C7706e extends AbstractC7709a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7706e(String str) {
            super(str, false, 2, null);
            C7699d.this = r3;
        }

        @Override // p451h.p452k0.p455e.AbstractC7709a
        /* renamed from: f */
        public long mo932f() {
            synchronized (C7699d.this) {
                if (!C7699d.this.f30377w || C7699d.this.m1560O()) {
                    return -1L;
                }
                try {
                    C7699d.this.m1545c0();
                } catch (IOException unused) {
                    C7699d.this.f30379y = true;
                }
                try {
                    if (C7699d.this.m1555T()) {
                        C7699d.this.m1550Y();
                        C7699d.this.f30374t = 0;
                    }
                } catch (IOException unused2) {
                    C7699d.this.f30380z = true;
                    C7699d.this.f30372r = C7964q.m604c(C7964q.m605b());
                }
                return -1L;
            }
        }
    }

    /* renamed from: h.k0.d.d$f */
    /* loaded from: classes2.dex */
    public static final class C7707f extends AbstractC7605m implements AbstractC7578l<IOException, C7487r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7707f() {
            super(1);
            C7699d.this = r1;
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7487r mo368a(IOException iOException) {
            m1513d(iOException);
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m1513d(IOException iOException) {
            C7603l.m1980e(iOException, "it");
            C7699d c7699d = C7699d.this;
            if (!C7687b.f30320h || Thread.holdsLock(c7699d)) {
                C7699d.this.f30375u = true;
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(c7699d);
            throw new AssertionError(sb.toString());
        }
    }

    public C7699d(AbstractC7817a abstractC7817a, File file, int i, int i2, long j, C7713e c7713e) {
        C7603l.m1980e(abstractC7817a, "fileSystem");
        C7603l.m1980e(file, "directory");
        C7603l.m1980e(c7713e, "taskRunner");
        this.f30363D = abstractC7817a;
        this.f30364G = file;
        this.f30365H = i;
        this.f30366I = i2;
        this.f30367m = j;
        boolean z = false;
        this.f30361B = c7713e.m1481i();
        if (j > 0) {
            if (!(i2 > 0 ? true : z)) {
                throw new IllegalArgumentException("valueCount <= 0".toString());
            }
            this.f30368n = new File(file, f30348a);
            this.f30369o = new File(file, f30349b);
            this.f30370p = new File(file, f30350c);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0".toString());
    }

    /* renamed from: I */
    private final synchronized void m1566I() {
        if (!(!this.f30378x)) {
            throw new IllegalStateException("cache is closed".toString());
        }
    }

    /* renamed from: M */
    public static /* synthetic */ C7701b m1562M(C7699d c7699d, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = f30353f;
        }
        return c7699d.m1563L(str, j);
    }

    /* renamed from: T */
    public final boolean m1555T() {
        int i = this.f30374t;
        return i >= 2000 && i >= this.f30373s.size();
    }

    /* renamed from: U */
    private final AbstractC7953g m1554U() {
        return C7964q.m604c(new C7708e(this.f30363D.mo1054g(this.f30368n), new C7707f()));
    }

    /* renamed from: V */
    private final void m1553V() {
        this.f30363D.mo1055f(this.f30369o);
        Iterator<C7703c> it = this.f30373s.values().iterator();
        while (it.hasNext()) {
            C7703c next = it.next();
            C7603l.m1981d(next, "i.next()");
            C7703c c7703c = next;
            int i = 0;
            if (c7703c.m1533b() == null) {
                int i2 = this.f30366I;
                while (i < i2) {
                    this.f30371q += c7703c.m1530e()[i];
                    i++;
                }
            } else {
                c7703c.m1523l(null);
                int i3 = this.f30366I;
                while (i < i3) {
                    this.f30363D.mo1055f(c7703c.m1534a().get(i));
                    this.f30363D.mo1055f(c7703c.m1532c().get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: W */
    private final void m1552W() {
        AbstractC7954h m603d = C7964q.m603d(this.f30363D.mo1060a(this.f30368n));
        try {
            String mo543u = m603d.mo543u();
            String mo543u2 = m603d.mo543u();
            String mo543u3 = m603d.mo543u();
            String mo543u4 = m603d.mo543u();
            String mo543u5 = m603d.mo543u();
            boolean z = true;
            if (!(!C7603l.m1984a(f30351d, mo543u)) && !(!C7603l.m1984a(f30352e, mo543u2)) && !(!C7603l.m1984a(String.valueOf(this.f30365H), mo543u3)) && !(!C7603l.m1984a(String.valueOf(this.f30366I), mo543u4))) {
                int i = 0;
                if (mo543u5.length() <= 0) {
                    z = false;
                }
                if (!z) {
                    while (true) {
                        try {
                            m1551X(m603d.mo543u());
                            i++;
                        } catch (EOFException unused) {
                            this.f30374t = i - this.f30373s.size();
                            if (!m603d.mo550i()) {
                                m1550Y();
                            } else {
                                this.f30372r = m1554U();
                            }
                            C7487r c7487r = C7487r.f29901a;
                            th = null;
                            return;
                        }
                    }
                }
            }
            throw new IOException("unexpected journal header: [" + mo543u + ", " + mo543u2 + ", " + mo543u4 + ", " + mo543u5 + ']');
        } finally {
        }
    }

    /* renamed from: X */
    private final void m1551X(String str) {
        int m2243P;
        int m2243P2;
        String substring;
        boolean m2274A;
        boolean m2274A2;
        boolean m2274A3;
        List<String> m2221l0;
        boolean m2274A4;
        m2243P = C7465q.m2243P(str, ' ', 0, false, 6, null);
        if (m2243P == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = m2243P + 1;
        m2243P2 = C7465q.m2243P(str, ' ', i, false, 4, null);
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        if (m2243P2 == -1) {
            substring = str.substring(i);
            C7603l.m1981d(substring, "(this as java.lang.String).substring(startIndex)");
            String str2 = f30357j;
            if (m2243P == str2.length()) {
                m2274A4 = C7464p.m2274A(str, str2, false, 2, null);
                if (m2274A4) {
                    this.f30373s.remove(substring);
                    return;
                }
            }
        } else {
            substring = str.substring(i, m2243P2);
            C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        C7703c c7703c = this.f30373s.get(substring);
        if (c7703c == null) {
            c7703c = new C7703c(this, substring);
            this.f30373s.put(substring, c7703c);
        }
        if (m2243P2 != -1) {
            String str3 = f30355h;
            if (m2243P == str3.length()) {
                m2274A3 = C7464p.m2274A(str, str3, false, 2, null);
                if (m2274A3) {
                    Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                    String substring2 = str.substring(m2243P2 + 1);
                    C7603l.m1981d(substring2, "(this as java.lang.String).substring(startIndex)");
                    m2221l0 = C7465q.m2221l0(substring2, new char[]{' '}, false, 0, 6, null);
                    c7703c.m1520o(true);
                    c7703c.m1523l(null);
                    c7703c.m1522m(m2221l0);
                    return;
                }
            }
        }
        if (m2243P2 == -1) {
            String str4 = f30356i;
            if (m2243P == str4.length()) {
                m2274A2 = C7464p.m2274A(str, str4, false, 2, null);
                if (m2274A2) {
                    c7703c.m1523l(new C7701b(this, c7703c));
                    return;
                }
            }
        }
        if (m2243P2 == -1) {
            String str5 = f30358k;
            if (m2243P == str5.length()) {
                m2274A = C7464p.m2274A(str, str5, false, 2, null);
                if (m2274A) {
                    return;
                }
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* renamed from: b0 */
    private final boolean m1546b0() {
        for (C7703c c7703c : this.f30373s.values()) {
            if (!c7703c.m1526i()) {
                C7603l.m1981d(c7703c, "toEvict");
                m1548a0(c7703c);
                return true;
            }
        }
        return false;
    }

    /* renamed from: d0 */
    private final void m1543d0(String str) {
        if (f30354g.m2319a(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    /* renamed from: J */
    public final synchronized void m1565J(C7701b c7701b, boolean z) {
        C7603l.m1980e(c7701b, "editor");
        C7703c m1538d = c7701b.m1538d();
        if (C7603l.m1984a(m1538d.m1533b(), c7701b)) {
            if (z && !m1538d.m1528g()) {
                int i = this.f30366I;
                for (int i2 = 0; i2 < i; i2++) {
                    boolean[] m1537e = c7701b.m1537e();
                    C7603l.m1982c(m1537e);
                    if (!m1537e[i2]) {
                        c7701b.m1541a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                    } else if (!this.f30363D.mo1057d(m1538d.m1532c().get(i2))) {
                        c7701b.m1541a();
                        return;
                    }
                }
            }
            int i3 = this.f30366I;
            for (int i4 = 0; i4 < i3; i4++) {
                File file = m1538d.m1532c().get(i4);
                if (!z || m1538d.m1526i()) {
                    this.f30363D.mo1055f(file);
                } else if (this.f30363D.mo1057d(file)) {
                    File file2 = m1538d.m1534a().get(i4);
                    this.f30363D.mo1056e(file, file2);
                    long j = m1538d.m1530e()[i4];
                    long mo1053h = this.f30363D.mo1053h(file2);
                    m1538d.m1530e()[i4] = mo1053h;
                    this.f30371q = (this.f30371q - j) + mo1053h;
                }
            }
            m1538d.m1523l(null);
            if (m1538d.m1526i()) {
                m1548a0(m1538d);
                return;
            }
            this.f30374t++;
            AbstractC7953g abstractC7953g = this.f30372r;
            C7603l.m1982c(abstractC7953g);
            if (!m1538d.m1528g() && !z) {
                this.f30373s.remove(m1538d.m1531d());
                abstractC7953g.mo567o(f30357j).writeByte(32);
                abstractC7953g.mo567o(m1538d.m1531d());
                abstractC7953g.writeByte(10);
                abstractC7953g.flush();
                if (this.f30371q <= this.f30367m || m1555T()) {
                    C7712d.m1494j(this.f30361B, this.f30362C, 0L, 2, null);
                }
                return;
            }
            m1538d.m1520o(true);
            abstractC7953g.mo567o(f30355h).writeByte(32);
            abstractC7953g.mo567o(m1538d.m1531d());
            m1538d.m1516s(abstractC7953g);
            abstractC7953g.writeByte(10);
            if (z) {
                long j2 = this.f30360A;
                this.f30360A = 1 + j2;
                m1538d.m1519p(j2);
            }
            abstractC7953g.flush();
            if (this.f30371q <= this.f30367m) {
            }
            C7712d.m1494j(this.f30361B, this.f30362C, 0L, 2, null);
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /* renamed from: K */
    public final void m1564K() {
        close();
        this.f30363D.mo1058c(this.f30364G);
    }

    /* renamed from: L */
    public final synchronized C7701b m1563L(String str, long j) {
        C7603l.m1980e(str, "key");
        m1556S();
        m1566I();
        m1543d0(str);
        C7703c c7703c = this.f30373s.get(str);
        if (j == f30353f || (c7703c != null && c7703c.m1527h() == j)) {
            if ((c7703c != null ? c7703c.m1533b() : null) != null) {
                return null;
            }
            if (c7703c != null && c7703c.m1529f() != 0) {
                return null;
            }
            if (!this.f30379y && !this.f30380z) {
                AbstractC7953g abstractC7953g = this.f30372r;
                C7603l.m1982c(abstractC7953g);
                abstractC7953g.mo567o(f30356i).writeByte(32).mo567o(str).writeByte(10);
                abstractC7953g.flush();
                if (this.f30375u) {
                    return null;
                }
                if (c7703c == null) {
                    c7703c = new C7703c(this, str);
                    this.f30373s.put(str, c7703c);
                }
                C7701b c7701b = new C7701b(this, c7703c);
                c7703c.m1523l(c7701b);
                return c7701b;
            }
            C7712d.m1494j(this.f30361B, this.f30362C, 0L, 2, null);
            return null;
        }
        return null;
    }

    /* renamed from: N */
    public final synchronized C7705d m1561N(String str) {
        C7603l.m1980e(str, "key");
        m1556S();
        m1566I();
        m1543d0(str);
        C7703c c7703c = this.f30373s.get(str);
        if (c7703c != null) {
            C7603l.m1981d(c7703c, "lruEntries[key] ?: return null");
            C7705d m1517r = c7703c.m1517r();
            if (m1517r == null) {
                return null;
            }
            this.f30374t++;
            AbstractC7953g abstractC7953g = this.f30372r;
            C7603l.m1982c(abstractC7953g);
            abstractC7953g.mo567o(f30358k).writeByte(32).mo567o(str).writeByte(10);
            if (m1555T()) {
                C7712d.m1494j(this.f30361B, this.f30362C, 0L, 2, null);
            }
            return m1517r;
        }
        return null;
    }

    /* renamed from: O */
    public final boolean m1560O() {
        return this.f30378x;
    }

    /* renamed from: P */
    public final File m1559P() {
        return this.f30364G;
    }

    /* renamed from: Q */
    public final AbstractC7817a m1558Q() {
        return this.f30363D;
    }

    /* renamed from: R */
    public final int m1557R() {
        return this.f30366I;
    }

    /* renamed from: S */
    public final synchronized void m1556S() {
        if (C7687b.f30320h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7603l.m1981d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        if (this.f30377w) {
            return;
        }
        if (this.f30363D.mo1057d(this.f30370p)) {
            if (this.f30363D.mo1057d(this.f30368n)) {
                this.f30363D.mo1055f(this.f30370p);
            } else {
                this.f30363D.mo1056e(this.f30370p, this.f30368n);
            }
        }
        this.f30376v = C7687b.m1639C(this.f30363D, this.f30370p);
        if (this.f30363D.mo1057d(this.f30368n)) {
            try {
                m1552W();
                m1553V();
                this.f30377w = true;
                return;
            } catch (IOException e) {
                C7837h m1008g = C7837h.f30844c.m1008g();
                m1008g.m1020k("DiskLruCache " + this.f30364G + " is corrupt: " + e.getMessage() + ", removing", 5, e);
                m1564K();
                this.f30378x = false;
            }
        }
        m1550Y();
        this.f30377w = true;
    }

    /* renamed from: Y */
    public final synchronized void m1550Y() {
        AbstractC7953g abstractC7953g = this.f30372r;
        if (abstractC7953g != null) {
            abstractC7953g.close();
        }
        AbstractC7953g m604c = C7964q.m604c(this.f30363D.mo1059b(this.f30369o));
        m604c.mo567o(f30351d).writeByte(10);
        m604c.mo567o(f30352e).writeByte(10);
        m604c.mo562z(this.f30365H).writeByte(10);
        m604c.mo562z(this.f30366I).writeByte(10);
        m604c.writeByte(10);
        for (C7703c c7703c : this.f30373s.values()) {
            if (c7703c.m1533b() != null) {
                m604c.mo567o(f30356i).writeByte(32);
                m604c.mo567o(c7703c.m1531d());
            } else {
                m604c.mo567o(f30355h).writeByte(32);
                m604c.mo567o(c7703c.m1531d());
                c7703c.m1516s(m604c);
            }
            m604c.writeByte(10);
        }
        C7487r c7487r = C7487r.f29901a;
        C7559b.m2004a(m604c, null);
        if (this.f30363D.mo1057d(this.f30368n)) {
            this.f30363D.mo1056e(this.f30368n, this.f30370p);
        }
        this.f30363D.mo1056e(this.f30369o, this.f30368n);
        this.f30363D.mo1055f(this.f30370p);
        this.f30372r = m1554U();
        this.f30375u = false;
        this.f30380z = false;
    }

    /* renamed from: Z */
    public final synchronized boolean m1549Z(String str) {
        C7603l.m1980e(str, "key");
        m1556S();
        m1566I();
        m1543d0(str);
        C7703c c7703c = this.f30373s.get(str);
        if (c7703c != null) {
            C7603l.m1981d(c7703c, "lruEntries[key] ?: return false");
            boolean m1548a0 = m1548a0(c7703c);
            if (m1548a0 && this.f30371q <= this.f30367m) {
                this.f30379y = false;
            }
            return m1548a0;
        }
        return false;
    }

    /* renamed from: a0 */
    public final boolean m1548a0(C7703c c7703c) {
        AbstractC7953g abstractC7953g;
        C7603l.m1980e(c7703c, "entry");
        if (!this.f30376v) {
            if (c7703c.m1529f() > 0 && (abstractC7953g = this.f30372r) != null) {
                abstractC7953g.mo567o(f30356i);
                abstractC7953g.writeByte(32);
                abstractC7953g.mo567o(c7703c.m1531d());
                abstractC7953g.writeByte(10);
                abstractC7953g.flush();
            }
            if (c7703c.m1529f() > 0 || c7703c.m1533b() != null) {
                c7703c.m1518q(true);
                return true;
            }
        }
        C7701b m1533b = c7703c.m1533b();
        if (m1533b != null) {
            m1533b.m1539c();
        }
        int i = this.f30366I;
        for (int i2 = 0; i2 < i; i2++) {
            this.f30363D.mo1055f(c7703c.m1534a().get(i2));
            this.f30371q -= c7703c.m1530e()[i2];
            c7703c.m1530e()[i2] = 0;
        }
        this.f30374t++;
        AbstractC7953g abstractC7953g2 = this.f30372r;
        if (abstractC7953g2 != null) {
            abstractC7953g2.mo567o(f30357j);
            abstractC7953g2.writeByte(32);
            abstractC7953g2.mo567o(c7703c.m1531d());
            abstractC7953g2.writeByte(10);
        }
        this.f30373s.remove(c7703c.m1531d());
        if (m1555T()) {
            C7712d.m1494j(this.f30361B, this.f30362C, 0L, 2, null);
        }
        return true;
    }

    /* renamed from: c0 */
    public final void m1545c0() {
        while (this.f30371q > this.f30367m) {
            if (!m1546b0()) {
                return;
            }
        }
        this.f30379y = false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        C7703c[] c7703cArr;
        C7701b m1533b;
        if (this.f30377w && !this.f30378x) {
            Collection<C7703c> values = this.f30373s.values();
            C7603l.m1981d(values, "lruEntries.values");
            Object[] array = values.toArray(new C7703c[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            for (C7703c c7703c : (C7703c[]) array) {
                if (c7703c.m1533b() != null && (m1533b = c7703c.m1533b()) != null) {
                    m1533b.m1539c();
                }
            }
            m1545c0();
            AbstractC7953g abstractC7953g = this.f30372r;
            C7603l.m1982c(abstractC7953g);
            abstractC7953g.close();
            this.f30372r = null;
            this.f30378x = true;
            return;
        }
        this.f30378x = true;
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (!this.f30377w) {
            return;
        }
        m1566I();
        m1545c0();
        AbstractC7953g abstractC7953g = this.f30372r;
        C7603l.m1982c(abstractC7953g);
        abstractC7953g.flush();
    }
}
