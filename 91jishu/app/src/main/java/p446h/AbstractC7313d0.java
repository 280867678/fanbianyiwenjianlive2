package p446h;

import java.io.File;
import java.nio.charset.Charset;
import p421f.p424c0.C7106d;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.C7560y;
import p446h.p447i0.C7340b;
import p460i.AbstractC7570b0;
import p460i.AbstractC7587g;
import p460i.C7589i;
import p460i.C7597p;

/* renamed from: h.d0 */
/* loaded from: classes2.dex */
public abstract class AbstractC7313d0 {

    /* renamed from: a */
    public static final C7314a f29371a = new C7314a(null);

    /* renamed from: h.d0$a */
    /* loaded from: classes2.dex */
    public static final class C7314a {

        /* renamed from: h.d0$a$a */
        /* loaded from: classes2.dex */
        public static final class C7315a extends AbstractC7313d0 {

            /* renamed from: b */
            final /* synthetic */ File f29372b;

            /* renamed from: c */
            final /* synthetic */ C7560y f29373c;

            C7315a(File file, C7560y c7560y) {
                this.f29372b = file;
                this.f29373c = c7560y;
            }

            @Override // p446h.AbstractC7313d0
            /* renamed from: a */
            public long mo285a() {
                return this.f29372b.length();
            }

            @Override // p446h.AbstractC7313d0
            /* renamed from: b */
            public C7560y mo284b() {
                return this.f29373c;
            }

            @Override // p446h.AbstractC7313d0
            /* renamed from: h */
            public void mo283h(AbstractC7587g abstractC7587g) {
                AbstractC7570b0 m562j;
                C7261l.m1863e(abstractC7587g, "sink");
                try {
                    abstractC7587g.mo533p(C7597p.m562j(this.f29372b));
                    th = null;
                } finally {
                }
            }
        }

        /* renamed from: h.d0$a$b */
        /* loaded from: classes2.dex */
        public static final class C7316b extends AbstractC7313d0 {

            /* renamed from: b */
            final /* synthetic */ C7589i f29374b;

            /* renamed from: c */
            final /* synthetic */ C7560y f29375c;

            C7316b(C7589i c7589i, C7560y c7560y) {
                this.f29374b = c7589i;
                this.f29375c = c7560y;
            }

            @Override // p446h.AbstractC7313d0
            /* renamed from: a */
            public long mo285a() {
                return this.f29374b.m597s();
            }

            @Override // p446h.AbstractC7313d0
            /* renamed from: b */
            public C7560y mo284b() {
                return this.f29375c;
            }

            @Override // p446h.AbstractC7313d0
            /* renamed from: h */
            public void mo283h(AbstractC7587g abstractC7587g) {
                C7261l.m1863e(abstractC7587g, "sink");
                abstractC7587g.mo531u(this.f29374b);
            }
        }

        /* renamed from: h.d0$a$c */
        /* loaded from: classes2.dex */
        public static final class C7317c extends AbstractC7313d0 {

            /* renamed from: b */
            final /* synthetic */ byte[] f29376b;

            /* renamed from: c */
            final /* synthetic */ C7560y f29377c;

            /* renamed from: d */
            final /* synthetic */ int f29378d;

            /* renamed from: e */
            final /* synthetic */ int f29379e;

            C7317c(byte[] bArr, C7560y c7560y, int i, int i2) {
                this.f29376b = bArr;
                this.f29377c = c7560y;
                this.f29378d = i;
                this.f29379e = i2;
            }

            @Override // p446h.AbstractC7313d0
            /* renamed from: a */
            public long mo285a() {
                return this.f29378d;
            }

            @Override // p446h.AbstractC7313d0
            /* renamed from: b */
            public C7560y mo284b() {
                return this.f29377c;
            }

            @Override // p446h.AbstractC7313d0
            /* renamed from: h */
            public void mo283h(AbstractC7587g abstractC7587g) {
                C7261l.m1863e(abstractC7587g, "sink");
                abstractC7587g.write(this.f29376b, this.f29379e, this.f29378d);
            }
        }

        private C7314a() {
        }

        public /* synthetic */ C7314a(C7256g c7256g) {
            this();
        }

        /* renamed from: h */
        public static /* synthetic */ AbstractC7313d0 m1624h(C7314a c7314a, C7560y c7560y, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                i = 0;
            }
            if ((i3 & 8) != 0) {
                i2 = bArr.length;
            }
            return c7314a.m1627e(c7560y, bArr, i, i2);
        }

        /* renamed from: i */
        public static /* synthetic */ AbstractC7313d0 m1623i(C7314a c7314a, byte[] bArr, C7560y c7560y, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                c7560y = null;
            }
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = bArr.length;
            }
            return c7314a.m1625g(bArr, c7560y, i, i2);
        }

        /* renamed from: a */
        public final AbstractC7313d0 m1631a(File file, C7560y c7560y) {
            C7261l.m1863e(file, "$this$asRequestBody");
            return new C7315a(file, c7560y);
        }

        /* renamed from: b */
        public final AbstractC7313d0 m1630b(String str, C7560y c7560y) {
            C7261l.m1863e(str, "$this$toRequestBody");
            Charset charset = C7106d.f29104a;
            if (c7560y != null) {
                Charset m708d = C7560y.m708d(c7560y, null, 1, null);
                if (m708d == null) {
                    C7560y.C7561a c7561a = C7560y.f30202c;
                    c7560y = c7561a.m702b(c7560y + "; charset=utf-8");
                } else {
                    charset = m708d;
                }
            }
            byte[] bytes = str.getBytes(charset);
            C7261l.m1864d(bytes, "(this as java.lang.String).getBytes(charset)");
            return m1625g(bytes, c7560y, 0, bytes.length);
        }

        /* renamed from: c */
        public final AbstractC7313d0 m1629c(C7560y c7560y, String str) {
            C7261l.m1863e(str, "content");
            return m1630b(str, c7560y);
        }

        /* renamed from: d */
        public final AbstractC7313d0 m1628d(C7560y c7560y, C7589i c7589i) {
            C7261l.m1863e(c7589i, "content");
            return m1626f(c7589i, c7560y);
        }

        /* renamed from: e */
        public final AbstractC7313d0 m1627e(C7560y c7560y, byte[] bArr, int i, int i2) {
            C7261l.m1863e(bArr, "content");
            return m1625g(bArr, c7560y, i, i2);
        }

        /* renamed from: f */
        public final AbstractC7313d0 m1626f(C7589i c7589i, C7560y c7560y) {
            C7261l.m1863e(c7589i, "$this$toRequestBody");
            return new C7316b(c7589i, c7560y);
        }

        /* renamed from: g */
        public final AbstractC7313d0 m1625g(byte[] bArr, C7560y c7560y, int i, int i2) {
            C7261l.m1863e(bArr, "$this$toRequestBody");
            C7340b.m1507i(bArr.length, i, i2);
            return new C7317c(bArr, c7560y, i2, i);
        }
    }

    /* renamed from: c */
    public static final AbstractC7313d0 m1636c(C7560y c7560y, String str) {
        return f29371a.m1629c(c7560y, str);
    }

    /* renamed from: d */
    public static final AbstractC7313d0 m1635d(C7560y c7560y, C7589i c7589i) {
        return f29371a.m1628d(c7560y, c7589i);
    }

    /* renamed from: e */
    public static final AbstractC7313d0 m1634e(C7560y c7560y, byte[] bArr) {
        return C7314a.m1624h(f29371a, c7560y, bArr, 0, 0, 12, null);
    }

    /* renamed from: a */
    public long mo285a() {
        return -1L;
    }

    /* renamed from: b */
    public abstract C7560y mo284b();

    /* renamed from: f */
    public boolean m1633f() {
        return false;
    }

    /* renamed from: g */
    public boolean m1632g() {
        return false;
    }

    /* renamed from: h */
    public abstract void mo283h(AbstractC7587g abstractC7587g);
}
