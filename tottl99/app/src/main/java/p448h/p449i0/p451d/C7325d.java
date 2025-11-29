package p448h.p449i0.p451d;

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
import p423f.C7075c;
import p423f.C7118r;
import p423f.p426c0.C7082f;
import p423f.p426c0.C7095p;
import p423f.p426c0.C7096q;
import p423f.p436w.C7190b;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.p449i0.C7313b;
import p448h.p449i0.p452e.AbstractC7335a;
import p448h.p449i0.p452e.C7338d;
import p448h.p449i0.p452e.C7339e;
import p448h.p449i0.p457j.AbstractC7442a;
import p448h.p449i0.p458k.C7462h;
import p462i.AbstractC7543b0;
import p462i.AbstractC7560g;
import p462i.AbstractC7561h;
import p462i.AbstractC7565k;
import p462i.AbstractC7583z;
import p462i.C7570p;

/* renamed from: h.i0.d.d */
/* loaded from: classes2.dex */
public final class C7325d implements Closeable, Flushable {

    /* renamed from: A */
    private long f26751A;

    /* renamed from: B */
    private final C7338d f26752B;

    /* renamed from: D */
    private final AbstractC7442a f26754D;

    /* renamed from: G */
    private final File f26755G;

    /* renamed from: H */
    private final int f26756H;

    /* renamed from: I */
    private final int f26757I;

    /* renamed from: m */
    private long f26758m;

    /* renamed from: n */
    private final File f26759n;

    /* renamed from: o */
    private final File f26760o;

    /* renamed from: p */
    private final File f26761p;

    /* renamed from: q */
    private long f26762q;

    /* renamed from: r */
    private AbstractC7560g f26763r;

    /* renamed from: t */
    private int f26765t;

    /* renamed from: u */
    private boolean f26766u;

    /* renamed from: v */
    private boolean f26767v;

    /* renamed from: w */
    private boolean f26768w;

    /* renamed from: x */
    private boolean f26769x;

    /* renamed from: y */
    private boolean f26770y;

    /* renamed from: z */
    private boolean f26771z;

    /* renamed from: l */
    public static final C7326a f26750l = new C7326a(null);

    /* renamed from: a */
    public static final String f26739a = "journal";

    /* renamed from: b */
    public static final String f26740b = "journal.tmp";

    /* renamed from: c */
    public static final String f26741c = "journal.bkp";

    /* renamed from: d */
    public static final String f26742d = "libcore.io.DiskLruCache";

    /* renamed from: e */
    public static final String f26743e = SdkVersion.MINI_VERSION;

    /* renamed from: f */
    public static final long f26744f = -1;

    /* renamed from: g */
    public static final C7082f f26745g = new C7082f("[a-z0-9_-]{1,120}");

    /* renamed from: h */
    public static final String f26746h = "CLEAN";

    /* renamed from: i */
    public static final String f26747i = "DIRTY";

    /* renamed from: j */
    public static final String f26748j = "REMOVE";

    /* renamed from: k */
    public static final String f26749k = "READ";

    /* renamed from: s */
    private final LinkedHashMap<String, C7329c> f26764s = new LinkedHashMap<>(0, 0.75f, true);

    /* renamed from: C */
    private final C7332e f26753C = new C7332e(C7313b.f26712i + " Cache");

    /* renamed from: h.i0.d.d$a */
    /* loaded from: classes2.dex */
    public static final class C7326a {
        private C7326a() {
        }

        public /* synthetic */ C7326a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: h.i0.d.d$b */
    /* loaded from: classes2.dex */
    public final class C7327b {

        /* renamed from: a */
        private final boolean[] f26772a;

        /* renamed from: b */
        private boolean f26773b;

        /* renamed from: c */
        private final C7329c f26774c;

        /* renamed from: d */
        final /* synthetic */ C7325d f26775d;

        /* renamed from: h.i0.d.d$b$a */
        /* loaded from: classes2.dex */
        public static final class C7328a extends AbstractC7236m implements AbstractC7209l<IOException, C7118r> {

            /* renamed from: c */
            final /* synthetic */ int f26777c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7328a(int i) {
                super(1);
                C7327b.this = r1;
                this.f26777c = i;
            }

            @Override // p423f.p437x.p438b.AbstractC7209l
            /* renamed from: a */
            public /* bridge */ /* synthetic */ C7118r mo21298a(IOException iOException) {
                mo25360d(iOException);
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo25360d(IOException iOException) {
                C7234l.m30617e(iOException, "it");
                synchronized (C7327b.this.f26775d) {
                    C7327b.this.mo25356c();
                    C7118r c7118r = C7118r.f26294a;
                }
            }
        }

        public C7327b(C7325d c7325d, C7329c c7329c) {
            C7234l.m30617e(c7329c, "entry");
            this.f26775d = c7325d;
            this.f26774c = c7329c;
            this.f26772a = c7329c.mo25367g() ? null : new boolean[c7325d.mo25346P()];
        }

        /* renamed from: a */
        public final void mo25354a() {
            synchronized (this.f26775d) {
                if (!(!this.f26773b)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (C7234l.m30613a(this.f26774c.mo25362b(), this)) {
                    this.f26775d.mo25339H(this, false);
                }
                this.f26773b = true;
                C7118r c7118r = C7118r.f26294a;
            }
        }

        /* renamed from: b */
        public final void mo25355b() {
            synchronized (this.f26775d) {
                if (!(!this.f26773b)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (C7234l.m30613a(this.f26774c.mo25362b(), this)) {
                    this.f26775d.mo25339H(this, true);
                }
                this.f26773b = true;
                C7118r c7118r = C7118r.f26294a;
            }
        }

        /* renamed from: c */
        public final void mo25356c() {
            if (C7234l.m30613a(this.f26774c.mo25362b(), this)) {
                if (this.f26775d.f26767v) {
                    this.f26775d.mo25339H(this, false);
                } else {
                    this.f26774c.mo25375q(true);
                }
            }
        }

        /* renamed from: d */
        public final C7329c mo25357d() {
            return this.f26774c;
        }

        /* renamed from: e */
        public final boolean[] mo25358e() {
            return this.f26772a;
        }

        /* renamed from: f */
        public final AbstractC7583z mo25359f(int i) {
            synchronized (this.f26775d) {
                if (!this.f26773b) {
                    if (!C7234l.m30613a(this.f26774c.mo25362b(), this)) {
                        return C7570p.m32192b();
                    }
                    if (!this.f26774c.mo25367g()) {
                        boolean[] zArr = this.f26772a;
                        C7234l.m30615c(zArr);
                        zArr[i] = true;
                    }
                    try {
                        return new C7334e(this.f26775d.mo25345O().mo25720b(this.f26774c.mo25363c().get(i)), new C7328a(i));
                    } catch (FileNotFoundException unused) {
                        return C7570p.m32192b();
                    }
                }
                throw new IllegalStateException("Check failed.".toString());
            }
        }
    }

    /* renamed from: h.i0.d.d$c */
    /* loaded from: classes2.dex */
    public final class C7329c {

        /* renamed from: a */
        private final long[] f26778a;

        /* renamed from: b */
        private final List<File> f26779b = new ArrayList();

        /* renamed from: c */
        private final List<File> f26780c = new ArrayList();

        /* renamed from: d */
        private boolean f26781d;

        /* renamed from: e */
        private boolean f26782e;

        /* renamed from: f */
        private C7327b f26783f;

        /* renamed from: g */
        private int f26784g;

        /* renamed from: h */
        private long f26785h;

        /* renamed from: i */
        private final String f26786i;

        /* renamed from: j */
        final /* synthetic */ C7325d f26787j;

        /* renamed from: h.i0.d.d$c$a */
        /* loaded from: classes2.dex */
        public static final class C7330a extends AbstractC7565k {

            /* renamed from: b */
            private boolean f26788b;

            /* renamed from: d */
            final /* synthetic */ AbstractC7543b0 f26790d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7330a(AbstractC7543b0 abstractC7543b0, AbstractC7543b0 abstractC7543b02) {
                super(abstractC7543b02);
                C7329c.this = r1;
                this.f26790d = abstractC7543b0;
            }

            @Override // p462i.AbstractC7565k, p462i.AbstractC7543b0, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                super.close();
                if (!this.f26788b) {
                    this.f26788b = true;
                    synchronized (C7329c.this.f26787j) {
                        C7329c c7329c = C7329c.this;
                        c7329c.mo25372n(c7329c.mo25366f() - 1);
                        if (C7329c.this.mo25366f() == 0 && C7329c.this.mo25369i()) {
                            C7329c c7329c2 = C7329c.this;
                            c7329c2.f26787j.mo25350Y(c7329c2);
                        }
                        C7118r c7118r = C7118r.f26294a;
                    }
                }
            }
        }

        public C7329c(C7325d c7325d, String str) {
            C7234l.m30617e(str, "key");
            this.f26787j = c7325d;
            this.f26786i = str;
            this.f26778a = new long[c7325d.mo25346P()];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            int mo25346P = c7325d.mo25346P();
            for (int i = 0; i < mo25346P; i++) {
                sb.append(i);
                this.f26779b.add(new File(c7325d.mo25344N(), sb.toString()));
                sb.append(".tmp");
                this.f26780c.add(new File(c7325d.mo25344N(), sb.toString()));
                sb.setLength(length);
            }
        }

        /* renamed from: j */
        private final Void m31085j(List<String> list) {
            throw new IOException("unexpected journal line: " + list);
        }

        /* renamed from: k */
        private final AbstractC7543b0 m31086k(int i) {
            AbstractC7543b0 mo25719a = this.f26787j.mo25345O().mo25719a(this.f26779b.get(i));
            if (this.f26787j.f26767v) {
                return mo25719a;
            }
            this.f26784g++;
            return new C7330a(mo25719a, mo25719a);
        }

        /* renamed from: a */
        public final List<File> mo25361a() {
            return this.f26779b;
        }

        /* renamed from: b */
        public final C7327b mo25362b() {
            return this.f26783f;
        }

        /* renamed from: c */
        public final List<File> mo25363c() {
            return this.f26780c;
        }

        /* renamed from: d */
        public final String mo25364d() {
            return this.f26786i;
        }

        /* renamed from: e */
        public final long[] mo25365e() {
            return this.f26778a;
        }

        /* renamed from: f */
        public final int mo25366f() {
            return this.f26784g;
        }

        /* renamed from: g */
        public final boolean mo25367g() {
            return this.f26781d;
        }

        /* renamed from: h */
        public final long mo25368h() {
            return this.f26785h;
        }

        /* renamed from: i */
        public final boolean mo25369i() {
            return this.f26782e;
        }

        /* renamed from: l */
        public final void mo25370l(C7327b c7327b) {
            this.f26783f = c7327b;
        }

        /* renamed from: m */
        public final void mo25371m(List<String> list) {
            C7234l.m30617e(list, "strings");
            if (list.size() != this.f26787j.mo25346P()) {
                m31085j(list);
                throw new C7075c();
            }
            try {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    this.f26778a[i] = Long.parseLong(list.get(i));
                }
            } catch (NumberFormatException unused) {
                m31085j(list);
                throw new C7075c();
            }
        }

        /* renamed from: n */
        public final void mo25372n(int i) {
            this.f26784g = i;
        }

        /* renamed from: o */
        public final void mo25373o(boolean z) {
            this.f26781d = z;
        }

        /* renamed from: p */
        public final void mo25374p(long j) {
            this.f26785h = j;
        }

        /* renamed from: q */
        public final void mo25375q(boolean z) {
            this.f26782e = z;
        }

        /* renamed from: r */
        public final C7331d mo25376r() {
            C7325d c7325d = this.f26787j;
            if (C7313b.f26711h && !Thread.holdsLock(c7325d)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread currentThread = Thread.currentThread();
                C7234l.m30616d(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(" MUST hold lock on ");
                sb.append(c7325d);
                throw new AssertionError(sb.toString());
            } else if (!this.f26781d) {
                return null;
            } else {
                if (!this.f26787j.f26767v && (this.f26783f != null || this.f26782e)) {
                    return null;
                }
                ArrayList<AbstractC7543b0> arrayList = new ArrayList();
                long[] jArr = (long[]) this.f26778a.clone();
                try {
                    int mo25346P = this.f26787j.mo25346P();
                    for (int i = 0; i < mo25346P; i++) {
                        arrayList.add(m31086k(i));
                    }
                    return new C7331d(this.f26787j, this.f26786i, this.f26785h, arrayList, jArr);
                } catch (FileNotFoundException unused) {
                    for (AbstractC7543b0 abstractC7543b0 : arrayList) {
                        C7313b.m31008j(abstractC7543b0);
                    }
                    try {
                        this.f26787j.mo25350Y(this);
                    } catch (IOException unused2) {
                    }
                    return null;
                }
            }
        }

        /* renamed from: s */
        public final void mo25377s(AbstractC7560g abstractC7560g) {
            C7234l.m30617e(abstractC7560g, "writer");
            for (long j : this.f26778a) {
                abstractC7560g.writeByte(32).mo26039x(j);
            }
        }
    }

    /* renamed from: h.i0.d.d$d */
    /* loaded from: classes2.dex */
    public final class C7331d implements Closeable {

        /* renamed from: a */
        private final String f26791a;

        /* renamed from: b */
        private final long f26792b;

        /* renamed from: c */
        private final List<AbstractC7543b0> f26793c;

        /* renamed from: d */
        private final long[] f26794d;

        /* renamed from: e */
        final /* synthetic */ C7325d f26795e;

        /* JADX WARN: Multi-variable type inference failed */
        public C7331d(C7325d c7325d, String str, long j, List<? extends AbstractC7543b0> list, long[] jArr) {
            C7234l.m30617e(str, "key");
            C7234l.m30617e(list, "sources");
            C7234l.m30617e(jArr, "lengths");
            this.f26795e = c7325d;
            this.f26791a = str;
            this.f26792b = j;
            this.f26793c = list;
            this.f26794d = jArr;
        }

        /* renamed from: b */
        public final C7327b mo25378b() {
            return this.f26795e.mo25341J(this.f26791a, this.f26792b);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (AbstractC7543b0 abstractC7543b0 : this.f26793c) {
                C7313b.m31008j(abstractC7543b0);
            }
        }

        /* renamed from: d */
        public final AbstractC7543b0 mo25380d(int i) {
            return this.f26793c.get(i);
        }
    }

    /* renamed from: h.i0.d.d$e */
    /* loaded from: classes2.dex */
    public static final class C7332e extends AbstractC7335a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7332e(String str) {
            super(str, false, 2, null);
            C7325d.this = r3;
        }

        @Override // p448h.p449i0.p452e.AbstractC7335a
        /* renamed from: f */
        public long mo25381f() {
            synchronized (C7325d.this) {
                if (!C7325d.this.f26768w || C7325d.this.mo25343M()) {
                    return -1L;
                }
                try {
                    C7325d.this.mo25351a0();
                } catch (IOException unused) {
                    C7325d.this.f26770y = true;
                }
                try {
                    if (C7325d.this.m31054R()) {
                        C7325d.this.mo25348W();
                        C7325d.this.f26765t = 0;
                    }
                } catch (IOException unused2) {
                    C7325d.this.f26771z = true;
                    C7325d.this.f26763r = C7570p.m32193c(C7570p.m32192b());
                }
                return -1L;
            }
        }
    }

    /* renamed from: h.i0.d.d$f */
    /* loaded from: classes2.dex */
    public static final class C7333f extends AbstractC7236m implements AbstractC7209l<IOException, C7118r> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7333f() {
            super(1);
            C7325d.this = r1;
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ C7118r mo21298a(IOException iOException) {
            mo25382d(iOException);
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo25382d(IOException iOException) {
            C7234l.m30617e(iOException, "it");
            C7325d c7325d = C7325d.this;
            if (!C7313b.f26711h || Thread.holdsLock(c7325d)) {
                C7325d.this.f26766u = true;
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(c7325d);
            throw new AssertionError(sb.toString());
        }
    }

    public C7325d(AbstractC7442a abstractC7442a, File file, int i, int i2, long j, C7339e c7339e) {
        C7234l.m30617e(abstractC7442a, "fileSystem");
        C7234l.m30617e(file, "directory");
        C7234l.m30617e(c7339e, "taskRunner");
        this.f26754D = abstractC7442a;
        this.f26755G = file;
        this.f26756H = i;
        this.f26757I = i2;
        this.f26758m = j;
        boolean z = false;
        this.f26752B = c7339e.mo25410i();
        if (j > 0) {
            if (!(i2 > 0 ? true : z)) {
                throw new IllegalArgumentException("valueCount <= 0".toString());
            }
            this.f26759n = new File(file, f26739a);
            this.f26760o = new File(file, f26740b);
            this.f26761p = new File(file, f26741c);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0".toString());
    }

    /* renamed from: G */
    private final synchronized void m31052G() {
        if (!(!this.f26769x)) {
            throw new IllegalStateException("cache is closed".toString());
        }
    }

    /* renamed from: K */
    public static /* synthetic */ C7327b m31053K(C7325d c7325d, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = f26744f;
        }
        return c7325d.mo25341J(str, j);
    }

    /* renamed from: R */
    public final boolean m31054R() {
        int i = this.f26765t;
        return i >= 2000 && i >= this.f26764s.size();
    }

    /* renamed from: S */
    private final AbstractC7560g m31055S() {
        return C7570p.m32193c(new C7334e(this.f26754D.mo25725g(this.f26759n), new C7333f()));
    }

    /* renamed from: T */
    private final void m31056T() {
        this.f26754D.mo25724f(this.f26760o);
        Iterator<C7329c> it = this.f26764s.values().iterator();
        while (it.hasNext()) {
            C7329c next = it.next();
            C7234l.m30616d(next, "i.next()");
            C7329c c7329c = next;
            int i = 0;
            if (c7329c.mo25362b() == null) {
                int i2 = this.f26757I;
                while (i < i2) {
                    this.f26762q += c7329c.mo25365e()[i];
                    i++;
                }
            } else {
                c7329c.mo25370l(null);
                int i3 = this.f26757I;
                while (i < i3) {
                    this.f26754D.mo25724f(c7329c.mo25361a().get(i));
                    this.f26754D.mo25724f(c7329c.mo25363c().get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* renamed from: U */
    private final void m31057U() {
        AbstractC7561h m32194d = C7570p.m32194d(this.f26754D.mo25719a(this.f26759n));
        try {
            String mo26026s = m32194d.mo26026s();
            String mo26026s2 = m32194d.mo26026s();
            String mo26026s3 = m32194d.mo26026s();
            String mo26026s4 = m32194d.mo26026s();
            String mo26026s5 = m32194d.mo26026s();
            boolean z = true;
            if (!(!C7234l.m30613a(f26742d, mo26026s)) && !(!C7234l.m30613a(f26743e, mo26026s2)) && !(!C7234l.m30613a(String.valueOf(this.f26756H), mo26026s3)) && !(!C7234l.m30613a(String.valueOf(this.f26757I), mo26026s4))) {
                int i = 0;
                if (mo26026s5.length() <= 0) {
                    z = false;
                }
                if (!z) {
                    while (true) {
                        try {
                            m31058V(m32194d.mo26026s());
                            i++;
                        } catch (EOFException unused) {
                            this.f26765t = i - this.f26764s.size();
                            if (!m32194d.mo26004h()) {
                                mo25348W();
                            } else {
                                this.f26763r = m31055S();
                            }
                            C7118r c7118r = C7118r.f26294a;
                            th = null;
                            return;
                        }
                    }
                }
            }
            throw new IOException("unexpected journal header: [" + mo26026s + ", " + mo26026s2 + ", " + mo26026s4 + ", " + mo26026s5 + ']');
        } finally {
        }
    }

    /* renamed from: V */
    private final void m31058V(String str) {
        int m30343O;
        int m30343O2;
        String substring;
        boolean m30328z;
        boolean m30328z2;
        boolean m30328z3;
        List<String> m30363i0;
        boolean m30328z4;
        m30343O = C7096q.m30343O(str, ' ', 0, false, 6, null);
        if (m30343O == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = m30343O + 1;
        m30343O2 = C7096q.m30343O(str, ' ', i, false, 4, null);
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        if (m30343O2 == -1) {
            substring = str.substring(i);
            C7234l.m30616d(substring, "(this as java.lang.String).substring(startIndex)");
            String str2 = f26748j;
            if (m30343O == str2.length()) {
                m30328z4 = C7095p.m30328z(str, str2, false, 2, null);
                if (m30328z4) {
                    this.f26764s.remove(substring);
                    return;
                }
            }
        } else {
            substring = str.substring(i, m30343O2);
            C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        C7329c c7329c = this.f26764s.get(substring);
        if (c7329c == null) {
            c7329c = new C7329c(this, substring);
            this.f26764s.put(substring, c7329c);
        }
        if (m30343O2 != -1) {
            String str3 = f26746h;
            if (m30343O == str3.length()) {
                m30328z3 = C7095p.m30328z(str, str3, false, 2, null);
                if (m30328z3) {
                    Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
                    String substring2 = str.substring(m30343O2 + 1);
                    C7234l.m30616d(substring2, "(this as java.lang.String).substring(startIndex)");
                    m30363i0 = C7096q.m30363i0(substring2, new char[]{' '}, false, 0, 6, null);
                    c7329c.mo25373o(true);
                    c7329c.mo25370l(null);
                    c7329c.mo25371m(m30363i0);
                    return;
                }
            }
        }
        if (m30343O2 == -1) {
            String str4 = f26747i;
            if (m30343O == str4.length()) {
                m30328z2 = C7095p.m30328z(str, str4, false, 2, null);
                if (m30328z2) {
                    c7329c.mo25370l(new C7327b(this, c7329c));
                    return;
                }
            }
        }
        if (m30343O2 == -1) {
            String str5 = f26749k;
            if (m30343O == str5.length()) {
                m30328z = C7095p.m30328z(str, str5, false, 2, null);
                if (m30328z) {
                    return;
                }
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* renamed from: Z */
    private final boolean m31059Z() {
        for (C7329c c7329c : this.f26764s.values()) {
            if (!c7329c.mo25369i()) {
                C7234l.m30616d(c7329c, "toEvict");
                mo25350Y(c7329c);
                return true;
            }
        }
        return false;
    }

    /* renamed from: b0 */
    private final void m31061b0(String str) {
        if (f26745g.mo24811a(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    /* renamed from: H */
    public final synchronized void mo25339H(C7327b c7327b, boolean z) {
        C7234l.m30617e(c7327b, "editor");
        C7329c mo25357d = c7327b.mo25357d();
        if (C7234l.m30613a(mo25357d.mo25362b(), c7327b)) {
            if (z && !mo25357d.mo25367g()) {
                int i = this.f26757I;
                for (int i2 = 0; i2 < i; i2++) {
                    boolean[] mo25358e = c7327b.mo25358e();
                    C7234l.m30615c(mo25358e);
                    if (!mo25358e[i2]) {
                        c7327b.mo25354a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                    } else if (!this.f26754D.mo25722d(mo25357d.mo25363c().get(i2))) {
                        c7327b.mo25354a();
                        return;
                    }
                }
            }
            int i3 = this.f26757I;
            for (int i4 = 0; i4 < i3; i4++) {
                File file = mo25357d.mo25363c().get(i4);
                if (!z || mo25357d.mo25369i()) {
                    this.f26754D.mo25724f(file);
                } else if (this.f26754D.mo25722d(file)) {
                    File file2 = mo25357d.mo25361a().get(i4);
                    this.f26754D.mo25723e(file, file2);
                    long j = mo25357d.mo25365e()[i4];
                    long mo25726h = this.f26754D.mo25726h(file2);
                    mo25357d.mo25365e()[i4] = mo25726h;
                    this.f26762q = (this.f26762q - j) + mo25726h;
                }
            }
            mo25357d.mo25370l(null);
            if (mo25357d.mo25369i()) {
                mo25350Y(mo25357d);
                return;
            }
            this.f26765t++;
            AbstractC7560g abstractC7560g = this.f26763r;
            C7234l.m30615c(abstractC7560g);
            if (!mo25357d.mo25367g() && !z) {
                this.f26764s.remove(mo25357d.mo25364d());
                abstractC7560g.mo26015m(f26748j).writeByte(32);
                abstractC7560g.mo26015m(mo25357d.mo25364d());
                abstractC7560g.writeByte(10);
                abstractC7560g.flush();
                if (this.f26762q <= this.f26758m || m31054R()) {
                    C7338d.m31121j(this.f26752B, this.f26753C, 0L, 2, null);
                }
                return;
            }
            mo25357d.mo25373o(true);
            abstractC7560g.mo26015m(f26746h).writeByte(32);
            abstractC7560g.mo26015m(mo25357d.mo25364d());
            mo25357d.mo25377s(abstractC7560g);
            abstractC7560g.writeByte(10);
            if (z) {
                long j2 = this.f26751A;
                this.f26751A = 1 + j2;
                mo25357d.mo25374p(j2);
            }
            abstractC7560g.flush();
            if (this.f26762q <= this.f26758m) {
            }
            C7338d.m31121j(this.f26752B, this.f26753C, 0L, 2, null);
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    /* renamed from: I */
    public final void mo25340I() {
        close();
        this.f26754D.mo25721c(this.f26755G);
    }

    /* renamed from: J */
    public final synchronized C7327b mo25341J(String str, long j) {
        C7234l.m30617e(str, "key");
        mo25347Q();
        m31052G();
        m31061b0(str);
        C7329c c7329c = this.f26764s.get(str);
        if (j == f26744f || (c7329c != null && c7329c.mo25368h() == j)) {
            if ((c7329c != null ? c7329c.mo25362b() : null) != null) {
                return null;
            }
            if (c7329c != null && c7329c.mo25366f() != 0) {
                return null;
            }
            if (!this.f26770y && !this.f26771z) {
                AbstractC7560g abstractC7560g = this.f26763r;
                C7234l.m30615c(abstractC7560g);
                abstractC7560g.mo26015m(f26747i).writeByte(32).mo26015m(str).writeByte(10);
                abstractC7560g.flush();
                if (this.f26766u) {
                    return null;
                }
                if (c7329c == null) {
                    c7329c = new C7329c(this, str);
                    this.f26764s.put(str, c7329c);
                }
                C7327b c7327b = new C7327b(this, c7329c);
                c7329c.mo25370l(c7327b);
                return c7327b;
            }
            C7338d.m31121j(this.f26752B, this.f26753C, 0L, 2, null);
            return null;
        }
        return null;
    }

    /* renamed from: L */
    public final synchronized C7331d mo25342L(String str) {
        C7234l.m30617e(str, "key");
        mo25347Q();
        m31052G();
        m31061b0(str);
        C7329c c7329c = this.f26764s.get(str);
        if (c7329c != null) {
            C7234l.m30616d(c7329c, "lruEntries[key] ?: return null");
            C7331d mo25376r = c7329c.mo25376r();
            if (mo25376r == null) {
                return null;
            }
            this.f26765t++;
            AbstractC7560g abstractC7560g = this.f26763r;
            C7234l.m30615c(abstractC7560g);
            abstractC7560g.mo26015m(f26749k).writeByte(32).mo26015m(str).writeByte(10);
            if (m31054R()) {
                C7338d.m31121j(this.f26752B, this.f26753C, 0L, 2, null);
            }
            return mo25376r;
        }
        return null;
    }

    /* renamed from: M */
    public final boolean mo25343M() {
        return this.f26769x;
    }

    /* renamed from: N */
    public final File mo25344N() {
        return this.f26755G;
    }

    /* renamed from: O */
    public final AbstractC7442a mo25345O() {
        return this.f26754D;
    }

    /* renamed from: P */
    public final int mo25346P() {
        return this.f26757I;
    }

    /* renamed from: Q */
    public final synchronized void mo25347Q() {
        if (C7313b.f26711h && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread currentThread = Thread.currentThread();
            C7234l.m30616d(currentThread, "Thread.currentThread()");
            sb.append(currentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        if (this.f26768w) {
            return;
        }
        if (this.f26754D.mo25722d(this.f26761p)) {
            if (this.f26754D.mo25722d(this.f26759n)) {
                this.f26754D.mo25724f(this.f26761p);
            } else {
                this.f26754D.mo25723e(this.f26761p, this.f26759n);
            }
        }
        this.f26767v = C7313b.m30979C(this.f26754D, this.f26761p);
        if (this.f26754D.mo25722d(this.f26759n)) {
            try {
                m31057U();
                m31056T();
                this.f26768w = true;
                return;
            } catch (IOException e) {
                C7462h mo25766g = C7462h.f27232c.mo25766g();
                mo25766g.mo25762k("DiskLruCache " + this.f26755G + " is corrupt: " + e.getMessage() + ", removing", 5, e);
                mo25340I();
                this.f26769x = false;
            }
        }
        mo25348W();
        this.f26768w = true;
    }

    /* renamed from: W */
    public final synchronized void mo25348W() {
        AbstractC7560g abstractC7560g = this.f26763r;
        if (abstractC7560g != null) {
            abstractC7560g.close();
        }
        AbstractC7560g m32193c = C7570p.m32193c(this.f26754D.mo25720b(this.f26760o));
        m32193c.mo26015m(f26742d).writeByte(10);
        m32193c.mo26015m(f26743e).writeByte(10);
        m32193c.mo26039x(this.f26756H).writeByte(10);
        m32193c.mo26039x(this.f26757I).writeByte(10);
        m32193c.writeByte(10);
        for (C7329c c7329c : this.f26764s.values()) {
            if (c7329c.mo25362b() != null) {
                m32193c.mo26015m(f26747i).writeByte(32);
                m32193c.mo26015m(c7329c.mo25364d());
            } else {
                m32193c.mo26015m(f26746h).writeByte(32);
                m32193c.mo26015m(c7329c.mo25364d());
                c7329c.mo25377s(m32193c);
            }
            m32193c.writeByte(10);
        }
        C7118r c7118r = C7118r.f26294a;
        C7190b.m30588a(m32193c, null);
        if (this.f26754D.mo25722d(this.f26759n)) {
            this.f26754D.mo25723e(this.f26759n, this.f26761p);
        }
        this.f26754D.mo25723e(this.f26760o, this.f26759n);
        this.f26754D.mo25724f(this.f26761p);
        this.f26763r = m31055S();
        this.f26766u = false;
        this.f26771z = false;
    }

    /* renamed from: X */
    public final synchronized boolean mo25349X(String str) {
        C7234l.m30617e(str, "key");
        mo25347Q();
        m31052G();
        m31061b0(str);
        C7329c c7329c = this.f26764s.get(str);
        if (c7329c != null) {
            C7234l.m30616d(c7329c, "lruEntries[key] ?: return false");
            boolean mo25350Y = mo25350Y(c7329c);
            if (mo25350Y && this.f26762q <= this.f26758m) {
                this.f26770y = false;
            }
            return mo25350Y;
        }
        return false;
    }

    /* renamed from: Y */
    public final boolean mo25350Y(C7329c c7329c) {
        AbstractC7560g abstractC7560g;
        C7234l.m30617e(c7329c, "entry");
        if (!this.f26767v) {
            if (c7329c.mo25366f() > 0 && (abstractC7560g = this.f26763r) != null) {
                abstractC7560g.mo26015m(f26747i);
                abstractC7560g.writeByte(32);
                abstractC7560g.mo26015m(c7329c.mo25364d());
                abstractC7560g.writeByte(10);
                abstractC7560g.flush();
            }
            if (c7329c.mo25366f() > 0 || c7329c.mo25362b() != null) {
                c7329c.mo25375q(true);
                return true;
            }
        }
        C7327b mo25362b = c7329c.mo25362b();
        if (mo25362b != null) {
            mo25362b.mo25356c();
        }
        int i = this.f26757I;
        for (int i2 = 0; i2 < i; i2++) {
            this.f26754D.mo25724f(c7329c.mo25361a().get(i2));
            this.f26762q -= c7329c.mo25365e()[i2];
            c7329c.mo25365e()[i2] = 0;
        }
        this.f26765t++;
        AbstractC7560g abstractC7560g2 = this.f26763r;
        if (abstractC7560g2 != null) {
            abstractC7560g2.mo26015m(f26748j);
            abstractC7560g2.writeByte(32);
            abstractC7560g2.mo26015m(c7329c.mo25364d());
            abstractC7560g2.writeByte(10);
        }
        this.f26764s.remove(c7329c.mo25364d());
        if (m31054R()) {
            C7338d.m31121j(this.f26752B, this.f26753C, 0L, 2, null);
        }
        return true;
    }

    /* renamed from: a0 */
    public final void mo25351a0() {
        while (this.f26762q > this.f26758m) {
            if (!m31059Z()) {
                return;
            }
        }
        this.f26770y = false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        C7329c[] c7329cArr;
        C7327b mo25362b;
        if (this.f26768w && !this.f26769x) {
            Collection<C7329c> values = this.f26764s.values();
            C7234l.m30616d(values, "lruEntries.values");
            Object[] array = values.toArray(new C7329c[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            for (C7329c c7329c : (C7329c[]) array) {
                if (c7329c.mo25362b() != null && (mo25362b = c7329c.mo25362b()) != null) {
                    mo25362b.mo25356c();
                }
            }
            mo25351a0();
            AbstractC7560g abstractC7560g = this.f26763r;
            C7234l.m30615c(abstractC7560g);
            abstractC7560g.close();
            this.f26763r = null;
            this.f26769x = true;
            return;
        }
        this.f26769x = true;
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (!this.f26768w) {
            return;
        }
        m31052G();
        mo25351a0();
        AbstractC7560g abstractC7560g = this.f26763r;
        C7234l.m30615c(abstractC7560g);
        abstractC7560g.flush();
    }
}
