package p446h.p447i0.p449d;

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
import p421f.C7102c;
import p421f.C7145r;
import p421f.p424c0.C7109f;
import p421f.p424c0.C7122p;
import p421f.p424c0.C7123q;
import p421f.p434w.C7217b;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.p447i0.C7340b;
import p446h.p447i0.p450e.AbstractC7362a;
import p446h.p447i0.p450e.C7365d;
import p446h.p447i0.p450e.C7366e;
import p446h.p447i0.p455j.AbstractC7469a;
import p446h.p447i0.p456k.C7489h;
import p460i.AbstractC7570b0;
import p460i.AbstractC7587g;
import p460i.AbstractC7588h;
import p460i.AbstractC7592k;
import p460i.AbstractC7610z;
import p460i.C7597p;

/* renamed from: h.i0.d.d */
/* loaded from: classes2.dex */
public final class C7352d implements Closeable, Flushable {

    /* renamed from: A */
    private long f29600A;

    /* renamed from: B */
    private final C7365d f29601B;

    /* renamed from: D */
    private final AbstractC7469a f29603D;

    /* renamed from: G */
    private final File f29604G;

    /* renamed from: H */
    private final int f29605H;

    /* renamed from: I */
    private final int f29606I;

    /* renamed from: m */
    private long f29607m;

    /* renamed from: n */
    private final File f29608n;

    /* renamed from: o */
    private final File f29609o;

    /* renamed from: p */
    private final File f29610p;

    /* renamed from: q */
    private long f29611q;

    /* renamed from: r */
    private AbstractC7587g f29612r;

    /* renamed from: t */
    private int f29614t;

    /* renamed from: u */
    private boolean f29615u;

    /* renamed from: v */
    private boolean f29616v;

    /* renamed from: w */
    private boolean f29617w;

    /* renamed from: x */
    private boolean f29618x;

    /* renamed from: y */
    private boolean f29619y;

    /* renamed from: z */
    private boolean f29620z;

    /* renamed from: l */
    public static final C7353a f29599l = new C7353a(null);

    /* renamed from: a */
    public static final String f29588a = "journal";

    /* renamed from: b */
    public static final String f29589b = "journal.tmp";

    /* renamed from: c */
    public static final String f29590c = "journal.bkp";

    /* renamed from: d */
    public static final String f29591d = "libcore.io.DiskLruCache";

    /* renamed from: e */
    public static final String f29592e = SdkVersion.MINI_VERSION;

    /* renamed from: f */
    public static final long f29593f = -1;

    /* renamed from: g */
    public static final C7109f f29594g = new C7109f("[a-z0-9_-]{1,120}");

    /* renamed from: h */
    public static final String f29595h = "CLEAN";

    /* renamed from: i */
    public static final String f29596i = "DIRTY";

    /* renamed from: j */
    public static final String f29597j = "REMOVE";

    /* renamed from: k */
    public static final String f29598k = "READ";

    /* renamed from: s */
    private final LinkedHashMap<String, C7356c> f29613s = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: C */
    private final C7359e f29602C = new C7359e(C7340b.f29561i + " Cache");

    /* renamed from: h.i0.d.d$a */
    /* loaded from: classes2.dex */
    public static final class C7353a {
        private C7353a() {
        }

        public /* synthetic */ C7353a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: h.i0.d.d$b */
    /* loaded from: classes2.dex */
    public final class C7354b {

        /* renamed from: a */
        private final boolean[] f29621a;

        /* renamed from: b */
        private boolean f29622b;

        /* renamed from: c */
        private final C7356c f29623c;

        /* renamed from: d */
        final /* synthetic */ C7352d f29624d;

        /* renamed from: h.i0.d.d$b$a */
        /* loaded from: classes2.dex */
        public static final class C7355a extends AbstractC7263m implements AbstractC7236l<IOException, C7145r> {

            /* renamed from: c */
            final /* synthetic */ int f29626c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7355a(int i) {
                super(1);
                C7354b.this = r1;
                this.f29626c = i;
            }

            @Override // p421f.p435x.p436b.AbstractC7236l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7145r mo336a(IOException iOException) {
                m1433d(iOException);
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m1433d(IOException iOException) {
                C7261l.m1863e(iOException, "it");
                synchronized (C7354b.this.f29624d) {
                    C7354b.this.m1437c();
                    C7145r c7145r = C7145r.f29143a;
                }
            }
        }

        public C7354b(C7352d c7352d, C7356c c7356c) {
            C7261l.m1863e(c7356c, "entry");
            this.f29624d = c7352d;
            this.f29623c = c7356c;
            this.f29621a = c7356c.m1426g() ? null : new boolean[c7352d.m1455P()];
        }

        /* renamed from: a */
        public final void m1439a() {
            synchronized (this.f29624d) {
                if (!(!this.f29622b)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (C7261l.m1867a(this.f29623c.m1431b(), this)) {
                    this.f29624d.m1463H(this, false);
                }
                this.f29622b = true;
                C7145r c7145r = C7145r.f29143a;
            }
        }

        /* renamed from: b */
        public final void m1438b() {
            synchronized (this.f29624d) {
                if (!(!this.f29622b)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (C7261l.m1867a(this.f29623c.m1431b(), this)) {
                    this.f29624d.m1463H(this, true);
                }
                this.f29622b = true;
                C7145r c7145r = C7145r.f29143a;
            }
        }

        /* renamed from: c */
        public final void m1437c() {
            if (C7261l.m1867a(this.f29623c.m1431b(), this)) {
                if (this.f29624d.f29616v) {
                    this.f29624d.m1463H(this, false);
                } else {
                    this.f29623c.m1416q(true);
                }
            }
        }

        /* renamed from: d */
        public final C7356c m1436d() {
            return this.f29623c;
        }

        /* renamed from: e */
        public final boolean[] m1435e() {
            return this.f29621a;
        }

        /* renamed from: f */
        public final AbstractC7610z m1434f(int i) {
            synchronized (this.f29624d) {
                if (!this.f29622b) {
                    if (!C7261l.m1867a(this.f29623c.m1431b(), this)) {
                        return C7597p.m570b();
                    }
                    if (!this.f29623c.m1426g()) {
                        boolean[] zArr = this.f29621a;
                        C7261l.m1865c(zArr);
                        zArr[i] = true;
                    }
                    try {
                        return new C7361e(this.f29624d.m1456O().mo959b(this.f29623c.m1430c().get(i)), new C7355a(i));
                    } catch (FileNotFoundException unused) {
                        return C7597p.m570b();
                    }
                }
                throw new IllegalStateException("Check failed.".toString());
            }
        }
    }

    /* renamed from: h.i0.d.d$c */
    /* loaded from: classes2.dex */
    public final class C7356c {

        /* renamed from: a */
        private final long[] f29627a;

        /* renamed from: b */
        private final List<File> f29628b = new ArrayList();

        /* renamed from: c */
        private final List<File> f29629c = new ArrayList();

        /* renamed from: d */
        private boolean f29630d;

        /* renamed from: e */
        private boolean f29631e;

        /* renamed from: f */
        private C7354b f29632f;

        /* renamed from: g */
        private int f29633g;

        /* renamed from: h */
        private long f29634h;

        /* renamed from: i */
        private final String f29635i;

        /* renamed from: j */
        final /* synthetic */ C7352d f29636j;

        /* renamed from: h.i0.d.d$c$a */
        /* loaded from: classes2.dex */
        public static final class C7357a extends AbstractC7592k {

            /* renamed from: b */
            private boolean f29637b;

            /* renamed from: d */
            final /* synthetic */ AbstractC7570b0 f29639d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7357a(AbstractC7570b0 abstractC7570b0, AbstractC7570b0 abstractC7570b02) {
                super(abstractC7570b02);
                C7356c.this = r1;
                this.f29639d = abstractC7570b0;
            }

            @Override // p460i.AbstractC7592k, p460i.AbstractC7570b0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                super.close();
                if (!this.f29637b) {
                    this.f29637b = true;
                    synchronized (C7356c.this.f29636j) {
                        C7356c c7356c = C7356c.this;
                        c7356c.m1419n(c7356c.m1427f() - 1);
                        if (C7356c.this.m1427f() == 0 && C7356c.this.m1424i()) {
                            C7356c c7356c2 = C7356c.this;
                            c7356c2.f29636j.m1446Y(c7356c2);
                        }
                        C7145r c7145r = C7145r.f29143a;
                    }
                }
            }
        }

        public C7356c(C7352d c7352d, String str) {
            C7261l.m1863e(str, "key");
            this.f29636j = c7352d;
            this.f29635i = str;
            this.f29627a = new long[c7352d.m1455P()];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            int m1455P = c7352d.m1455P();
            for (int i = 0; i < m1455P; i++) {
                sb.append(i);
                this.f29628b.add(new File(c7352d.m1457N(), sb.toString()));
                sb.append(".tmp");
                this.f29629c.add(new File(c7352d.m1457N(), sb.toString()));
                sb.setLength(length);
            }
        }

        /* renamed from: j */
        private final Void m1423j(List<String> list) {
            throw new IOException("unexpected journal line: " + list);
        }

        /* renamed from: k */
        private final AbstractC7570b0 m1422k(int i) {
            AbstractC7570b0 mo960a = this.f29636j.m1456O().mo960a(this.f29628b.get(i));
            if (this.f29636j.f29616v) {
                return mo960a;
            }
            this.f29633g++;
            return new C7357a(mo960a, mo960a);
        }

        /* renamed from: a */
        public final List<File> m1432a() {
            return this.f29628b;
        }

        /* renamed from: b */
        public final C7354b m1431b() {
            return this.f29632f;
        }

        /* renamed from: c */
        public final List<File> m1430c() {
            return this.f29629c;
        }

        /* renamed from: d */
        public final String m1429d() {
            return this.f29635i;
        }

        /* renamed from: e */
        public final long[] m1428e() {
            return this.f29627a;
        }

        /* renamed from: f */
        public final int m1427f() {
            return this.f29633g;
        }

        /* renamed from: g */
        public final boolean m1426g() {
            return this.f29630d;
        }

        /* renamed from: h */
        public final long m1425h() {
            return this.f29634h;
        }

        /* renamed from: i */
        public final boolean m1424i() {
            return this.f29631e;
        }

        /* renamed from: l */
        public final void m1421l(C7354b c7354b) {
            this.f29632f = c7354b;
        }

        /* renamed from: m */
        public final void m1420m(List<String> list) {
            C7261l.m1863e(list, "strings");
            if (list.size() != this.f29636j.m1455P()) {
                m1423j(list);
                throw new C7102c();
            }
            try {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    this.f29627a[i] = Long.parseLong(list.get(i));
                }
            } catch (NumberFormatException unused) {
                m1423j(list);
                throw new C7102c();
            }
        }

        /* renamed from: n */
        public final void m1419n(int i) {
            this.f29633g = i;
        }

        /* renamed from: o */
        public final void m1418o(boolean z) {
            this.f29630d = z;
        }

        /* renamed from: p */
        public final void m1417p(long j) {
            this.f29634h = j;
        }

        /* renamed from: q */
        public final void m1416q(boolean z) {
            this.f29631e = z;
        }

        /* renamed from: r */
        public final C7358d m1415r() {
            C7352d c7352d = this.f29636j;
            if (C7340b.f29560h && !Thread.holdsLock(c7352d)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread currentThread = Thread.currentThread();
                C7261l.m1864d(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(" MUST hold lock on ");
                sb.append(c7352d);
                throw new AssertionError(sb.toString());
            } else if (!this.f29630d) {
                return null;
            } else {
                if (!this.f29636j.f29616v && (this.f29632f != null || this.f29631e)) {
                    return null;
                }
                ArrayList<AbstractC7570b0> arrayList = new ArrayList();
                long[] jArr = (long[]) this.f29627a.clone();
                try {
                    int m1455P = this.f29636j.m1455P();
                    for (int i = 0; i < m1455P; i++) {
                        arrayList.add(m1422k(i));
                    }
                    return new C7358d(this.f29636j, this.f29635i, this.f29634h, arrayList, jArr);
                } catch (FileNotFoundException unused) {
                    for (AbstractC7570b0 abstractC7570b0 : arrayList) {
                        C7340b.m1506j(abstractC7570b0);
                    }
                    try {
                        this.f29636j.m1446Y(this);
                    } catch (IOException unused2) {
                    }
                    return null;
                }
            }
        }

        /* renamed from: s */
        public final void m1414s(AbstractC7587g abstractC7587g) {
            C7261l.m1863e(abstractC7587g, "writer");
            for (long j : this.f29627a) {
                abstractC7587g.writeByte(32).mo530x(j);
            }
        }
    }

    /* renamed from: h.i0.d.d$d */
    /* loaded from: classes2.dex */
    public final class C7358d implements Closeable {

        /* renamed from: a */
        private final String f29640a;

        /* renamed from: b */
        private final long f29641b;

        /* renamed from: c */
        private final List<AbstractC7570b0> f29642c;

        /* renamed from: d */
        private final long[] f29643d;

        /* renamed from: e */
        final /* synthetic */ C7352d f29644e;

        /* JADX WARN: Multi-variable type inference failed */
        public C7358d(C7352d c7352d, String str, long j, List<? extends AbstractC7570b0> list, long[] jArr) {
            C7261l.m1863e(str, "key");
            C7261l.m1863e(list, "sources");
            C7261l.m1863e(jArr, "lengths");
            this.f29644e = c7352d;
            this.f29640a = str;
            this.f29641b = j;
            this.f29642c = list;
            this.f29643d = jArr;
        }

        /* renamed from: b */
        public final C7354b m1413b() {
            return this.f29644e.m1461J(this.f29640a, this.f29641b);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (AbstractC7570b0 abstractC7570b0 : this.f29642c) {
                C7340b.m1506j(abstractC7570b0);
            }
        }

        /* renamed from: d */
        public final AbstractC7570b0 m1412d(int i) {
            return this.f29642c.get(i);
        }
    }

    /* renamed from: h.i0.d.d$e */
    /* loaded from: classes2.dex */
    public static final class C7359e extends AbstractC7362a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7359e(String str) {
            super(str, false, 2, null);
            C7352d.this = r3;
        }

        @Override // p446h.p447i0.p450e.AbstractC7362a
        /* renamed from: f */
        public long mo1081f() {
            synchronized (C7352d.this) {
                if (!C7352d.this.f29617w || C7352d.this.m1458M()) {
                    return -1L;
                }
                try {
                    C7352d.this.m1444a0();
                } catch (IOException unused) {
                    C7352d.this.f29619y = true;
                }
                try {
                    if (C7352d.this.m1453R()) {
                        C7352d.this.m1448W();
                        C7352d.this.f29614t = 0;
                    }
                } catch (IOException unused2) {
                    C7352d.this.f29620z = true;
                    C7352d.this.f29612r = C7597p.m569c(C7597p.m570b());
                }
                return -1L;
            }
        }
    }

    /* renamed from: h.i0.d.d$f */
    /* loaded from: classes2.dex */
    public static final class C7360f extends AbstractC7263m implements AbstractC7236l<IOException, C7145r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7360f() {
            super(1);
            C7352d.this = r1;
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7145r mo336a(IOException iOException) {
            m1411d(iOException);
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m1411d(IOException iOException) {
            C7261l.m1863e(iOException, "it");
            C7352d c7352d = C7352d.this;
            if (!C7340b.f29560h || Thread.holdsLock(c7352d)) {
                C7352d.this.f29615u = true;
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(c7352d);
            throw new AssertionError(sb.toString());
        }
    }

    public C7352d(AbstractC7469a abstractC7469a, File file, int i, int i2, long j, C7366e c7366e) {
        C7261l.m1863e(abstractC7469a, "fileSystem");
        C7261l.m1863e(file, "directory");
        C7261l.m1863e(c7366e, "taskRunner");
        this.f29603D = abstractC7469a;
        this.f29604G = file;
        this.f29605H = i;
        this.f29606I = i2;
        this.f29607m = j;
        boolean z = false;
        this.f29601B = c7366e.m1379i();
        if (j > 0) {
            if (!(i2 > 0 ? true : z)) {
                throw new IllegalArgumentException("valueCount <= 0".toString());
            }
            this.f29608n = new File(file, f29588a);
            this.f29609o = new File(file, f29589b);
            this.f29610p = new File(file, f29590c);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0".toString());
    }

    /* renamed from: G */
    private final synchronized void m1464G() {
        if (!(!this.f29618x)) {
            throw new IllegalStateException("cache is closed".toString());
        }
    }

    /* renamed from: K */
    public static /* synthetic */ C7354b m1460K(C7352d c7352d, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = f29593f;
        }
        return c7352d.m1461J(str, j);
    }

    /* renamed from: R */
    public final boolean m1453R() {
        int i = this.f29614t;
        return i >= 2000 && i >= this.f29613s.size();
    }

    /* renamed from: S */
    private final AbstractC7587g m1452S() {
        return C7597p.m569c(new C7361e(this.f29603D.mo954g(this.f29608n), new C7360f()));
    }

    /* renamed from: T */
    private final void m1451T() {
        this.f29603D.mo955f(this.f29609o);
        Iterator<C7356c> it = this.f29613s.values().iterator();
        while (it.hasNext()) {
            C7356c next = it.next();
            C7261l.m1864d(next, "i.next()");
            C7356c c7356c = next;
            int i = 0;
            if (c7356c.m1431b() == null) {
                int i2 = this.f29606I;
                while (i < i2) {
                    this.f29611q += c7356c.m1428e()[i];
                    i++;
                }
            } else {
                c7356c.m1421l(null);
                int i3 = this.f29606I;
                while (i < i3) {
                    this.f29603D.mo955f(c7356c.m1432a().get(i));
                    this.f29603D.mo955f(c7356c.m1430c().get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: U */
    private final void m1450U() {
        AbstractC7588h m568d = C7597p.m568d(this.f29603D.mo960a(this.f29608n));
        try {
            String mo514s = m568d.mo514s();
            String mo514s2 = m568d.mo514s();
            String mo514s3 = m568d.mo514s();
            String mo514s4 = m568d.mo514s();
            String mo514s5 = m568d.mo514s();
            boolean z = true;
            if (!(!C7261l.m1867a(f29591d, mo514s)) && !(!C7261l.m1867a(f29592e, mo514s2)) && !(!C7261l.m1867a(String.valueOf(this.f29605H), mo514s3)) && !(!C7261l.m1867a(String.valueOf(this.f29606I), mo514s4))) {
                int i = 0;
                if (mo514s5.length() <= 0) {
                    z = false;
                }
                if (!z) {
                    while (true) {
                        try {
                            m1449V(m568d.mo514s());
                            i++;
                        } catch (EOFException unused) {
                            this.f29614t = i - this.f29613s.size();
                            if (!m568d.mo520h()) {
                                m1448W();
                            } else {
                                this.f29612r = m1452S();
                            }
                            C7145r c7145r = C7145r.f29143a;
                            th = null;
                            return;
                        }
                    }
                }
            }
            throw new IOException("unexpected journal header: [" + mo514s + ", " + mo514s2 + ", " + mo514s4 + ", " + mo514s5 + ']');
        } finally {
        }
    }

    /* renamed from: V */
    private final void m1449V(String str) {
        int m2117O;
        int m2117O2;
        String substring;
        boolean m2132z;
        boolean m2132z2;
        boolean m2132z3;
        List<String> m2097i0;
        boolean m2132z4;
        m2117O = C7123q.m2117O(str, ' ', 0, false, 6, null);
        if (m2117O == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = m2117O + 1;
        m2117O2 = C7123q.m2117O(str, ' ', i, false, 4, null);
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        if (m2117O2 == -1) {
            substring = str.substring(i);
            C7261l.m1864d(substring, "(this as java.lang.String).substring(startIndex)");
            String str2 = f29597j;
            if (m2117O == str2.length()) {
                m2132z4 = C7122p.m2132z(str, str2, false, 2, null);
                if (m2132z4) {
                    this.f29613s.remove(substring);
                    return;
                }
            }
        } else {
            substring = str.substring(i, m2117O2);
            C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        C7356c c7356c = this.f29613s.get(substring);
        if (c7356c == null) {
            c7356c = new C7356c(this, substring);
            this.f29613s.put(substring, c7356c);
        }
        if (m2117O2 != -1) {
            String str3 = f29595h;
            if (m2117O == str3.length()) {
                m2132z3 = C7122p.m2132z(str, str3, false, 2, null);
                if (m2132z3) {
                    Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                    String substring2 = str.substring(m2117O2 + 1);
                    C7261l.m1864d(substring2, "(this as java.lang.String).substring(startIndex)");
                    m2097i0 = C7123q.m2097i0(substring2, new char[]{' '}, false, 0, 6, null);
                    c7356c.m1418o(true);
                    c7356c.m1421l(null);
                    c7356c.m1420m(m2097i0);
                    return;
                }
            }
        }
        if (m2117O2 == -1) {
            String str4 = f29596i;
            if (m2117O == str4.length()) {
                m2132z2 = C7122p.m2132z(str, str4, false, 2, null);
                if (m2132z2) {
                    c7356c.m1421l(new C7354b(this, c7356c));
                    return;
                }
            }
        }
        if (m2117O2 == -1) {
            String str5 = f29598k;
            if (m2117O == str5.length()) {
                m2132z = C7122p.m2132z(str, str5, false, 2, null);
                if (m2132z) {
                    return;
                }
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* renamed from: Z */
    private final boolean m1445Z() {
        for (C7356c c7356c : this.f29613s.values()) {
            if (!c7356c.m1424i()) {
                C7261l.m1864d(c7356c, "toEvict");
                m1446Y(c7356c);
                return true;
            }
        }
        return false;
    }

    /* renamed from: b0 */
    private final void m1442b0(String str) {
        if (f29594g.m2190a(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    /* renamed from: H */
    public final synchronized void m1463H(C7354b c7354b, boolean z) {
        C7261l.m1863e(c7354b, "editor");
        C7356c m1436d = c7354b.m1436d();
        if (C7261l.m1867a(m1436d.m1431b(), c7354b)) {
            if (z && !m1436d.m1426g()) {
                int i = this.f29606I;
                for (int i2 = 0; i2 < i; i2++) {
                    boolean[] m1435e = c7354b.m1435e();
                    C7261l.m1865c(m1435e);
                    if (!m1435e[i2]) {
                        c7354b.m1439a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                    } else if (!this.f29603D.mo957d(m1436d.m1430c().get(i2))) {
                        c7354b.m1439a();
                        return;
                    }
                }
            }
            int i3 = this.f29606I;
            for (int i4 = 0; i4 < i3; i4++) {
                File file = m1436d.m1430c().get(i4);
                if (!z || m1436d.m1424i()) {
                    this.f29603D.mo955f(file);
                } else if (this.f29603D.mo957d(file)) {
                    File file2 = m1436d.m1432a().get(i4);
                    this.f29603D.mo956e(file, file2);
                    long j = m1436d.m1428e()[i4];
                    long mo953h = this.f29603D.mo953h(file2);
                    m1436d.m1428e()[i4] = mo953h;
                    this.f29611q = (this.f29611q - j) + mo953h;
                }
            }
            m1436d.m1421l(null);
            if (m1436d.m1424i()) {
                m1446Y(m1436d);
                return;
            }
            this.f29614t++;
            AbstractC7587g abstractC7587g = this.f29612r;
            C7261l.m1865c(abstractC7587g);
            if (!m1436d.m1426g() && !z) {
                this.f29613s.remove(m1436d.m1429d());
                abstractC7587g.mo534m(f29597j).writeByte(32);
                abstractC7587g.mo534m(m1436d.m1429d());
                abstractC7587g.writeByte(10);
                abstractC7587g.flush();
                if (this.f29611q <= this.f29607m || m1453R()) {
                    C7365d.m1392j(this.f29601B, this.f29602C, 0L, 2, null);
                }
                return;
            }
            m1436d.m1418o(true);
            abstractC7587g.mo534m(f29595h).writeByte(32);
            abstractC7587g.mo534m(m1436d.m1429d());
            m1436d.m1414s(abstractC7587g);
            abstractC7587g.writeByte(10);
            if (z) {
                long j2 = this.f29600A;
                this.f29600A = 1 + j2;
                m1436d.m1417p(j2);
            }
            abstractC7587g.flush();
            if (this.f29611q <= this.f29607m) {
            }
            C7365d.m1392j(this.f29601B, this.f29602C, 0L, 2, null);
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /* renamed from: I */
    public final void m1462I() {
        close();
        this.f29603D.mo958c(this.f29604G);
    }

    /* renamed from: J */
    public final synchronized C7354b m1461J(String str, long j) {
        C7261l.m1863e(str, "key");
        m1454Q();
        m1464G();
        m1442b0(str);
        C7356c c7356c = this.f29613s.get(str);
        if (j == f29593f || (c7356c != null && c7356c.m1425h() == j)) {
            if ((c7356c != null ? c7356c.m1431b() : null) != null) {
                return null;
            }
            if (c7356c != null && c7356c.m1427f() != 0) {
                return null;
            }
            if (!this.f29619y && !this.f29620z) {
                AbstractC7587g abstractC7587g = this.f29612r;
                C7261l.m1865c(abstractC7587g);
                abstractC7587g.mo534m(f29596i).writeByte(32).mo534m(str).writeByte(10);
                abstractC7587g.flush();
                if (this.f29615u) {
                    return null;
                }
                if (c7356c == null) {
                    c7356c = new C7356c(this, str);
                    this.f29613s.put(str, c7356c);
                }
                C7354b c7354b = new C7354b(this, c7356c);
                c7356c.m1421l(c7354b);
                return c7354b;
            }
            C7365d.m1392j(this.f29601B, this.f29602C, 0L, 2, null);
            return null;
        }
        return null;
    }

    /* renamed from: L */
    public final synchronized C7358d m1459L(String str) {
        C7261l.m1863e(str, "key");
        m1454Q();
        m1464G();
        m1442b0(str);
        C7356c c7356c = this.f29613s.get(str);
        if (c7356c != null) {
            C7261l.m1864d(c7356c, "lruEntries[key] ?: return null");
            C7358d m1415r = c7356c.m1415r();
            if (m1415r == null) {
                return null;
            }
            this.f29614t++;
            AbstractC7587g abstractC7587g = this.f29612r;
            C7261l.m1865c(abstractC7587g);
            abstractC7587g.mo534m(f29598k).writeByte(32).mo534m(str).writeByte(10);
            if (m1453R()) {
                C7365d.m1392j(this.f29601B, this.f29602C, 0L, 2, null);
            }
            return m1415r;
        }
        return null;
    }

    /* renamed from: M */
    public final boolean m1458M() {
        return this.f29618x;
    }

    /* renamed from: N */
    public final File m1457N() {
        return this.f29604G;
    }

    /* renamed from: O */
    public final AbstractC7469a m1456O() {
        return this.f29603D;
    }

    /* renamed from: P */
    public final int m1455P() {
        return this.f29606I;
    }

    /* renamed from: Q */
    public final synchronized void m1454Q() {
        if (C7340b.f29560h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7261l.m1864d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        if (this.f29617w) {
            return;
        }
        if (this.f29603D.mo957d(this.f29610p)) {
            if (this.f29603D.mo957d(this.f29608n)) {
                this.f29603D.mo955f(this.f29610p);
            } else {
                this.f29603D.mo956e(this.f29610p, this.f29608n);
            }
        }
        this.f29616v = C7340b.m1535C(this.f29603D, this.f29610p);
        if (this.f29603D.mo957d(this.f29608n)) {
            try {
                m1450U();
                m1451T();
                this.f29617w = true;
                return;
            } catch (IOException e) {
                C7489h m908g = C7489h.f30081c.m908g();
                m908g.m920k("DiskLruCache " + this.f29604G + " is corrupt: " + e.getMessage() + ", removing", 5, e);
                m1462I();
                this.f29618x = false;
            }
        }
        m1448W();
        this.f29617w = true;
    }

    /* renamed from: W */
    public final synchronized void m1448W() {
        AbstractC7587g abstractC7587g = this.f29612r;
        if (abstractC7587g != null) {
            abstractC7587g.close();
        }
        AbstractC7587g m569c = C7597p.m569c(this.f29603D.mo959b(this.f29609o));
        m569c.mo534m(f29591d).writeByte(10);
        m569c.mo534m(f29592e).writeByte(10);
        m569c.mo530x(this.f29605H).writeByte(10);
        m569c.mo530x(this.f29606I).writeByte(10);
        m569c.writeByte(10);
        for (C7356c c7356c : this.f29613s.values()) {
            if (c7356c.m1431b() != null) {
                m569c.mo534m(f29596i).writeByte(32);
                m569c.mo534m(c7356c.m1429d());
            } else {
                m569c.mo534m(f29595h).writeByte(32);
                m569c.mo534m(c7356c.m1429d());
                c7356c.m1414s(m569c);
            }
            m569c.writeByte(10);
        }
        C7145r c7145r = C7145r.f29143a;
        C7217b.m1887a(m569c, null);
        if (this.f29603D.mo957d(this.f29608n)) {
            this.f29603D.mo956e(this.f29608n, this.f29610p);
        }
        this.f29603D.mo956e(this.f29609o, this.f29608n);
        this.f29603D.mo955f(this.f29610p);
        this.f29612r = m1452S();
        this.f29615u = false;
        this.f29620z = false;
    }

    /* renamed from: X */
    public final synchronized boolean m1447X(String str) {
        C7261l.m1863e(str, "key");
        m1454Q();
        m1464G();
        m1442b0(str);
        C7356c c7356c = this.f29613s.get(str);
        if (c7356c != null) {
            C7261l.m1864d(c7356c, "lruEntries[key] ?: return false");
            boolean m1446Y = m1446Y(c7356c);
            if (m1446Y && this.f29611q <= this.f29607m) {
                this.f29619y = false;
            }
            return m1446Y;
        }
        return false;
    }

    /* renamed from: Y */
    public final boolean m1446Y(C7356c c7356c) {
        AbstractC7587g abstractC7587g;
        C7261l.m1863e(c7356c, "entry");
        if (!this.f29616v) {
            if (c7356c.m1427f() > 0 && (abstractC7587g = this.f29612r) != null) {
                abstractC7587g.mo534m(f29596i);
                abstractC7587g.writeByte(32);
                abstractC7587g.mo534m(c7356c.m1429d());
                abstractC7587g.writeByte(10);
                abstractC7587g.flush();
            }
            if (c7356c.m1427f() > 0 || c7356c.m1431b() != null) {
                c7356c.m1416q(true);
                return true;
            }
        }
        C7354b m1431b = c7356c.m1431b();
        if (m1431b != null) {
            m1431b.m1437c();
        }
        int i = this.f29606I;
        for (int i2 = 0; i2 < i; i2++) {
            this.f29603D.mo955f(c7356c.m1432a().get(i2));
            this.f29611q -= c7356c.m1428e()[i2];
            c7356c.m1428e()[i2] = 0;
        }
        this.f29614t++;
        AbstractC7587g abstractC7587g2 = this.f29612r;
        if (abstractC7587g2 != null) {
            abstractC7587g2.mo534m(f29597j);
            abstractC7587g2.writeByte(32);
            abstractC7587g2.mo534m(c7356c.m1429d());
            abstractC7587g2.writeByte(10);
        }
        this.f29613s.remove(c7356c.m1429d());
        if (m1453R()) {
            C7365d.m1392j(this.f29601B, this.f29602C, 0L, 2, null);
        }
        return true;
    }

    /* renamed from: a0 */
    public final void m1444a0() {
        while (this.f29611q > this.f29607m) {
            if (!m1445Z()) {
                return;
            }
        }
        this.f29619y = false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        C7356c[] c7356cArr;
        C7354b m1431b;
        if (this.f29617w && !this.f29618x) {
            Collection<C7356c> values = this.f29613s.values();
            C7261l.m1864d(values, "lruEntries.values");
            Object[] array = values.toArray(new C7356c[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            for (C7356c c7356c : (C7356c[]) array) {
                if (c7356c.m1431b() != null && (m1431b = c7356c.m1431b()) != null) {
                    m1431b.m1437c();
                }
            }
            m1444a0();
            AbstractC7587g abstractC7587g = this.f29612r;
            C7261l.m1865c(abstractC7587g);
            abstractC7587g.close();
            this.f29612r = null;
            this.f29618x = true;
            return;
        }
        this.f29618x = true;
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (!this.f29617w) {
            return;
        }
        m1464G();
        m1444a0();
        AbstractC7587g abstractC7587g = this.f29612r;
        C7261l.m1865c(abstractC7587g);
        abstractC7587g.flush();
    }
}
