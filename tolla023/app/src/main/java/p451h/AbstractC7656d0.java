package p451h;

import java.io.File;
import java.nio.charset.Charset;
import p426f.p429c0.C7448d;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.C7924y;
import p451h.p452k0.C7687b;
import p466i.AbstractC7936c0;
import p466i.AbstractC7953g;
import p466i.C7955i;
import p466i.C7964q;

/* renamed from: h.d0 */
/* loaded from: classes2.dex */
public abstract class AbstractC7656d0 {

    /* renamed from: a */
    public static final C7657a f30130a = new C7657a(null);

    /* renamed from: h.d0$a */
    /* loaded from: classes2.dex */
    public static final class C7657a {

        /* renamed from: h.d0$a$a */
        /* loaded from: classes2.dex */
        public static final class C7658a extends AbstractC7656d0 {

            /* renamed from: b */
            final /* synthetic */ File f30131b;

            /* renamed from: c */
            final /* synthetic */ C7924y f30132c;

            C7658a(File file, C7924y c7924y) {
                this.f30131b = file;
                this.f30132c = c7924y;
            }

            @Override // p451h.AbstractC7656d0
            /* renamed from: a */
            public long mo317a() {
                return this.f30131b.length();
            }

            @Override // p451h.AbstractC7656d0
            /* renamed from: b */
            public C7924y mo316b() {
                return this.f30132c;
            }

            @Override // p451h.AbstractC7656d0
            /* renamed from: i */
            public void mo315i(AbstractC7953g abstractC7953g) {
                AbstractC7936c0 m597j;
                C7603l.m1980e(abstractC7953g, "sink");
                try {
                    abstractC7953g.mo565r(C7964q.m597j(this.f30131b));
                    th = null;
                } finally {
                }
            }
        }

        /* renamed from: h.d0$a$b */
        /* loaded from: classes2.dex */
        public static final class C7659b extends AbstractC7656d0 {

            /* renamed from: b */
            final /* synthetic */ C7955i f30133b;

            /* renamed from: c */
            final /* synthetic */ C7924y f30134c;

            C7659b(C7955i c7955i, C7924y c7924y) {
                this.f30133b = c7955i;
                this.f30134c = c7924y;
            }

            @Override // p451h.AbstractC7656d0
            /* renamed from: a */
            public long mo317a() {
                return this.f30133b.m635s();
            }

            @Override // p451h.AbstractC7656d0
            /* renamed from: b */
            public C7924y mo316b() {
                return this.f30134c;
            }

            @Override // p451h.AbstractC7656d0
            /* renamed from: i */
            public void mo315i(AbstractC7953g abstractC7953g) {
                C7603l.m1980e(abstractC7953g, "sink");
                abstractC7953g.mo563w(this.f30133b);
            }
        }

        /* renamed from: h.d0$a$c */
        /* loaded from: classes2.dex */
        public static final class C7660c extends AbstractC7656d0 {

            /* renamed from: b */
            final /* synthetic */ byte[] f30135b;

            /* renamed from: c */
            final /* synthetic */ C7924y f30136c;

            /* renamed from: d */
            final /* synthetic */ int f30137d;

            /* renamed from: e */
            final /* synthetic */ int f30138e;

            C7660c(byte[] bArr, C7924y c7924y, int i, int i2) {
                this.f30135b = bArr;
                this.f30136c = c7924y;
                this.f30137d = i;
                this.f30138e = i2;
            }

            @Override // p451h.AbstractC7656d0
            /* renamed from: a */
            public long mo317a() {
                return this.f30137d;
            }

            @Override // p451h.AbstractC7656d0
            /* renamed from: b */
            public C7924y mo316b() {
                return this.f30136c;
            }

            @Override // p451h.AbstractC7656d0
            /* renamed from: i */
            public void mo315i(AbstractC7953g abstractC7953g) {
                C7603l.m1980e(abstractC7953g, "sink");
                abstractC7953g.write(this.f30135b, this.f30138e, this.f30137d);
            }
        }

        private C7657a() {
        }

        public /* synthetic */ C7657a(C7598g c7598g) {
            this();
        }

        /* renamed from: i */
        public static /* synthetic */ AbstractC7656d0 m1736i(C7657a c7657a, String str, C7924y c7924y, int i, Object obj) {
            if ((i & 1) != 0) {
                c7924y = null;
            }
            return c7657a.m1743b(str, c7924y);
        }

        /* renamed from: j */
        public static /* synthetic */ AbstractC7656d0 m1735j(C7657a c7657a, C7924y c7924y, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                i = 0;
            }
            if ((i3 & 8) != 0) {
                i2 = bArr.length;
            }
            return c7657a.m1739f(c7924y, bArr, i, i2);
        }

        /* renamed from: k */
        public static /* synthetic */ AbstractC7656d0 m1734k(C7657a c7657a, byte[] bArr, C7924y c7924y, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                c7924y = null;
            }
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = bArr.length;
            }
            return c7657a.m1737h(bArr, c7924y, i, i2);
        }

        /* renamed from: a */
        public final AbstractC7656d0 m1744a(File file, C7924y c7924y) {
            C7603l.m1980e(file, "$this$asRequestBody");
            return new C7658a(file, c7924y);
        }

        /* renamed from: b */
        public final AbstractC7656d0 m1743b(String str, C7924y c7924y) {
            C7603l.m1980e(str, "$this$toRequestBody");
            Charset charset = C7448d.f29862a;
            if (c7924y != null) {
                Charset m756d = C7924y.m756d(c7924y, null, 1, null);
                if (m756d == null) {
                    C7924y.C7925a c7925a = C7924y.f31064c;
                    c7924y = c7925a.m750b(c7924y + "; charset=utf-8");
                } else {
                    charset = m756d;
                }
            }
            byte[] bytes = str.getBytes(charset);
            C7603l.m1981d(bytes, "(this as java.lang.String).getBytes(charset)");
            return m1737h(bytes, c7924y, 0, bytes.length);
        }

        /* renamed from: c */
        public final AbstractC7656d0 m1742c(C7924y c7924y, File file) {
            C7603l.m1980e(file, "file");
            return m1744a(file, c7924y);
        }

        /* renamed from: d */
        public final AbstractC7656d0 m1741d(C7924y c7924y, String str) {
            C7603l.m1980e(str, "content");
            return m1743b(str, c7924y);
        }

        /* renamed from: e */
        public final AbstractC7656d0 m1740e(C7924y c7924y, C7955i c7955i) {
            C7603l.m1980e(c7955i, "content");
            return m1738g(c7955i, c7924y);
        }

        /* renamed from: f */
        public final AbstractC7656d0 m1739f(C7924y c7924y, byte[] bArr, int i, int i2) {
            C7603l.m1980e(bArr, "content");
            return m1737h(bArr, c7924y, i, i2);
        }

        /* renamed from: g */
        public final AbstractC7656d0 m1738g(C7955i c7955i, C7924y c7924y) {
            C7603l.m1980e(c7955i, "$this$toRequestBody");
            return new C7659b(c7955i, c7924y);
        }

        /* renamed from: h */
        public final AbstractC7656d0 m1737h(byte[] bArr, C7924y c7924y, int i, int i2) {
            C7603l.m1980e(bArr, "$this$toRequestBody");
            C7687b.m1609i(bArr.length, i, i2);
            return new C7660c(bArr, c7924y, i2, i);
        }
    }

    /* renamed from: c */
    public static final AbstractC7656d0 m1750c(C7924y c7924y, File file) {
        return f30130a.m1742c(c7924y, file);
    }

    /* renamed from: d */
    public static final AbstractC7656d0 m1749d(C7924y c7924y, String str) {
        return f30130a.m1741d(c7924y, str);
    }

    /* renamed from: e */
    public static final AbstractC7656d0 m1748e(C7924y c7924y, C7955i c7955i) {
        return f30130a.m1740e(c7924y, c7955i);
    }

    /* renamed from: f */
    public static final AbstractC7656d0 m1747f(C7924y c7924y, byte[] bArr) {
        return C7657a.m1735j(f30130a, c7924y, bArr, 0, 0, 12, null);
    }

    /* renamed from: a */
    public long mo317a() {
        return -1L;
    }

    /* renamed from: b */
    public abstract C7924y mo316b();

    /* renamed from: g */
    public boolean m1746g() {
        return false;
    }

    /* renamed from: h */
    public boolean m1745h() {
        return false;
    }

    /* renamed from: i */
    public abstract void mo315i(AbstractC7953g abstractC7953g);
}
