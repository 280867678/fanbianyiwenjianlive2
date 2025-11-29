package p448h;

import java.io.File;
import java.nio.charset.Charset;
import p423f.p426c0.C7079d;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.C7533y;
import p448h.p449i0.C7313b;
import p462i.AbstractC7543b0;
import p462i.AbstractC7560g;
import p462i.C7562i;
import p462i.C7570p;

/* renamed from: h.d0 */
/* loaded from: classes2.dex */
public abstract class AbstractC7286d0 {

    /* renamed from: a */
    public static final C7287a f26522a = new C7287a(null);

    /* renamed from: h.d0$a */
    /* loaded from: classes2.dex */
    public static final class C7287a {

        /* renamed from: h.d0$a$a */
        /* loaded from: classes2.dex */
        public static final class C7288a extends AbstractC7286d0 {

            /* renamed from: b */
            final /* synthetic */ File f26523b;

            /* renamed from: c */
            final /* synthetic */ C7533y f26524c;

            C7288a(File file, C7533y c7533y) {
                this.f26523b = file;
                this.f26524c = c7533y;
            }

            @Override // p448h.AbstractC7286d0
            /* renamed from: a */
            public long mo25220a() {
                return this.f26523b.length();
            }

            @Override // p448h.AbstractC7286d0
            /* renamed from: b */
            public C7533y mo25221b() {
                return this.f26524c;
            }

            @Override // p448h.AbstractC7286d0
            /* renamed from: h */
            public void mo25224h(AbstractC7560g abstractC7560g) {
                AbstractC7543b0 m32200j;
                C7234l.m30617e(abstractC7560g, "sink");
                try {
                    abstractC7560g.mo26019p(C7570p.m32200j(this.f26523b));
                    th = null;
                } finally {
                }
            }
        }

        /* renamed from: h.d0$a$b */
        /* loaded from: classes2.dex */
        public static final class C7289b extends AbstractC7286d0 {

            /* renamed from: b */
            final /* synthetic */ C7562i f26525b;

            /* renamed from: c */
            final /* synthetic */ C7533y f26526c;

            C7289b(C7562i c7562i, C7533y c7533y) {
                this.f26525b = c7562i;
                this.f26526c = c7533y;
            }

            @Override // p448h.AbstractC7286d0
            /* renamed from: a */
            public long mo25220a() {
                return this.f26525b.mo26073s();
            }

            @Override // p448h.AbstractC7286d0
            /* renamed from: b */
            public C7533y mo25221b() {
                return this.f26526c;
            }

            @Override // p448h.AbstractC7286d0
            /* renamed from: h */
            public void mo25224h(AbstractC7560g abstractC7560g) {
                C7234l.m30617e(abstractC7560g, "sink");
                abstractC7560g.mo26030u(this.f26525b);
            }
        }

        /* renamed from: h.d0$a$c */
        /* loaded from: classes2.dex */
        public static final class C7290c extends AbstractC7286d0 {

            /* renamed from: b */
            final /* synthetic */ byte[] f26527b;

            /* renamed from: c */
            final /* synthetic */ C7533y f26528c;

            /* renamed from: d */
            final /* synthetic */ int f26529d;

            /* renamed from: e */
            final /* synthetic */ int f26530e;

            C7290c(byte[] bArr, C7533y c7533y, int i, int i2) {
                this.f26527b = bArr;
                this.f26528c = c7533y;
                this.f26529d = i;
                this.f26530e = i2;
            }

            @Override // p448h.AbstractC7286d0
            /* renamed from: a */
            public long mo25220a() {
                return this.f26529d;
            }

            @Override // p448h.AbstractC7286d0
            /* renamed from: b */
            public C7533y mo25221b() {
                return this.f26528c;
            }

            @Override // p448h.AbstractC7286d0
            /* renamed from: h */
            public void mo25224h(AbstractC7560g abstractC7560g) {
                C7234l.m30617e(abstractC7560g, "sink");
                abstractC7560g.write(this.f26527b, this.f26530e, this.f26529d);
            }
        }

        private C7287a() {
        }

        public /* synthetic */ C7287a(C7229g c7229g) {
            this();
        }

        /* renamed from: h */
        public static /* synthetic */ AbstractC7286d0 m30867h(C7287a c7287a, C7533y c7533y, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                i = 0;
            }
            if ((i3 & 8) != 0) {
                i2 = bArr.length;
            }
            return c7287a.mo25229e(c7533y, bArr, i, i2);
        }

        /* renamed from: i */
        public static /* synthetic */ AbstractC7286d0 m30868i(C7287a c7287a, byte[] bArr, C7533y c7533y, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                c7533y = null;
            }
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = bArr.length;
            }
            return c7287a.mo25231g(bArr, c7533y, i, i2);
        }

        /* renamed from: a */
        public final AbstractC7286d0 mo25225a(File file, C7533y c7533y) {
            C7234l.m30617e(file, "$this$asRequestBody");
            return new C7288a(file, c7533y);
        }

        /* renamed from: b */
        public final AbstractC7286d0 mo25226b(String str, C7533y c7533y) {
            C7234l.m30617e(str, "$this$toRequestBody");
            Charset charset = C7079d.f26255a;
            if (c7533y != null) {
                Charset m31964d = C7533y.m31964d(c7533y, null, 1, null);
                if (m31964d == null) {
                    C7533y.C7534a c7534a = C7533y.f27353c;
                    c7533y = c7534a.mo25939b(c7533y + "; charset=utf-8");
                } else {
                    charset = m31964d;
                }
            }
            byte[] bytes = str.getBytes(charset);
            C7234l.m30616d(bytes, "(this as java.lang.String).getBytes(charset)");
            return mo25231g(bytes, c7533y, 0, bytes.length);
        }

        /* renamed from: c */
        public final AbstractC7286d0 mo25227c(C7533y c7533y, String str) {
            C7234l.m30617e(str, "content");
            return mo25226b(str, c7533y);
        }

        /* renamed from: d */
        public final AbstractC7286d0 mo25228d(C7533y c7533y, C7562i c7562i) {
            C7234l.m30617e(c7562i, "content");
            return mo25230f(c7562i, c7533y);
        }

        /* renamed from: e */
        public final AbstractC7286d0 mo25229e(C7533y c7533y, byte[] bArr, int i, int i2) {
            C7234l.m30617e(bArr, "content");
            return mo25231g(bArr, c7533y, i, i2);
        }

        /* renamed from: f */
        public final AbstractC7286d0 mo25230f(C7562i c7562i, C7533y c7533y) {
            C7234l.m30617e(c7562i, "$this$toRequestBody");
            return new C7289b(c7562i, c7533y);
        }

        /* renamed from: g */
        public final AbstractC7286d0 mo25231g(byte[] bArr, C7533y c7533y, int i, int i2) {
            C7234l.m30617e(bArr, "$this$toRequestBody");
            C7313b.m31007i(bArr.length, i, i2);
            return new C7290c(bArr, c7533y, i2, i);
        }
    }

    /* renamed from: c */
    public static final AbstractC7286d0 m30859c(C7533y c7533y, String str) {
        return f26522a.mo25227c(c7533y, str);
    }

    /* renamed from: d */
    public static final AbstractC7286d0 m30860d(C7533y c7533y, C7562i c7562i) {
        return f26522a.mo25228d(c7533y, c7562i);
    }

    /* renamed from: e */
    public static final AbstractC7286d0 m30861e(C7533y c7533y, byte[] bArr) {
        return C7287a.m30867h(f26522a, c7533y, bArr, 0, 0, 12, null);
    }

    /* renamed from: a */
    public long mo25220a() {
        return -1L;
    }

    /* renamed from: b */
    public abstract C7533y mo25221b();

    /* renamed from: f */
    public boolean mo25222f() {
        return false;
    }

    /* renamed from: g */
    public boolean mo25223g() {
        return false;
    }

    /* renamed from: h */
    public abstract void mo25224h(AbstractC7560g abstractC7560g);
}
