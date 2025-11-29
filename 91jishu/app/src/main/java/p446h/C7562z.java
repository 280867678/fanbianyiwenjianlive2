package p446h;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.C7550v;
import p446h.C7560y;
import p446h.p447i0.C7340b;
import p460i.AbstractC7587g;
import p460i.C7584f;
import p460i.C7589i;

/* renamed from: h.z */
/* loaded from: classes2.dex */
public final class C7562z extends AbstractC7313d0 {

    /* renamed from: b */
    public static final C7560y f30207b;

    /* renamed from: c */
    public static final C7560y f30208c;

    /* renamed from: d */
    public static final C7560y f30209d;

    /* renamed from: e */
    public static final C7560y f30210e;

    /* renamed from: f */
    public static final C7560y f30211f;

    /* renamed from: i */
    private static final byte[] f30214i;

    /* renamed from: k */
    private final C7560y f30216k;

    /* renamed from: l */
    private long f30217l = -1;

    /* renamed from: m */
    private final C7589i f30218m;

    /* renamed from: n */
    private final C7560y f30219n;

    /* renamed from: o */
    private final List<C7565c> f30220o;

    /* renamed from: j */
    public static final C7564b f30215j = new C7564b(null);

    /* renamed from: g */
    private static final byte[] f30212g = {(byte) 58, (byte) 32};

    /* renamed from: h */
    private static final byte[] f30213h = {(byte) 13, (byte) 10};

    /* renamed from: h.z$a */
    /* loaded from: classes2.dex */
    public static final class C7563a {

        /* renamed from: a */
        private final C7589i f30221a;

        /* renamed from: b */
        private C7560y f30222b;

        /* renamed from: c */
        private final List<C7565c> f30223c;

        public C7563a() {
            this(null, 1, null);
        }

        public C7563a(String str) {
            C7261l.m1863e(str, "boundary");
            this.f30221a = C7589i.f30253b.m591d(str);
            this.f30222b = C7562z.f30207b;
            this.f30223c = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ C7563a(String str, int i, C7256g c7256g) {
            this(str);
            if ((i & 1) != 0) {
                str = UUID.randomUUID().toString();
                C7261l.m1864d(str, "UUID.randomUUID().toString()");
            }
        }

        /* renamed from: a */
        public final C7563a m699a(C7550v c7550v, AbstractC7313d0 abstractC7313d0) {
            C7261l.m1863e(abstractC7313d0, "body");
            m698b(C7565c.f30224a.m692a(c7550v, abstractC7313d0));
            return this;
        }

        /* renamed from: b */
        public final C7563a m698b(C7565c c7565c) {
            C7261l.m1863e(c7565c, "part");
            this.f30223c.add(c7565c);
            return this;
        }

        /* renamed from: c */
        public final C7562z m697c() {
            if (!this.f30223c.isEmpty()) {
                return new C7562z(this.f30221a, this.f30222b, C7340b.m1523O(this.f30223c));
            }
            throw new IllegalStateException("Multipart body must have at least one part.".toString());
        }

        /* renamed from: d */
        public final C7563a m696d(C7560y c7560y) {
            C7261l.m1863e(c7560y, "type");
            if (C7261l.m1867a(c7560y.m704h(), "multipart")) {
                this.f30222b = c7560y;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + c7560y).toString());
        }
    }

    /* renamed from: h.z$b */
    /* loaded from: classes2.dex */
    public static final class C7564b {
        private C7564b() {
        }

        public /* synthetic */ C7564b(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final void m695a(StringBuilder sb, String str) {
            String str2;
            C7261l.m1863e(sb, "$this$appendQuotedString");
            C7261l.m1863e(str, "key");
            sb.append('\"');
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt == '\n') {
                    str2 = "%0A";
                } else if (charAt == '\r') {
                    str2 = "%0D";
                } else if (charAt != '\"') {
                    sb.append(charAt);
                } else {
                    str2 = "%22";
                }
                sb.append(str2);
            }
            sb.append('\"');
        }
    }

    /* renamed from: h.z$c */
    /* loaded from: classes2.dex */
    public static final class C7565c {

        /* renamed from: a */
        public static final C7566a f30224a = new C7566a(null);

        /* renamed from: b */
        private final C7550v f30225b;

        /* renamed from: c */
        private final AbstractC7313d0 f30226c;

        /* renamed from: h.z$c$a */
        /* loaded from: classes2.dex */
        public static final class C7566a {
            private C7566a() {
            }

            public /* synthetic */ C7566a(C7256g c7256g) {
                this();
            }

            /* renamed from: a */
            public final C7565c m692a(C7550v c7550v, AbstractC7313d0 abstractC7313d0) {
                C7261l.m1863e(abstractC7313d0, "body");
                boolean z = true;
                if ((c7550v != null ? c7550v.m801b("Content-Type") : null) == null) {
                    if ((c7550v != null ? c7550v.m801b("Content-Length") : null) != null) {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
                    }
                    return new C7565c(c7550v, abstractC7313d0, null);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
            }

            /* renamed from: b */
            public final C7565c m691b(String str, String str2, AbstractC7313d0 abstractC7313d0) {
                C7261l.m1863e(str, "name");
                C7261l.m1863e(abstractC7313d0, "body");
                StringBuilder sb = new StringBuilder();
                sb.append("form-data; name=");
                C7564b c7564b = C7562z.f30215j;
                c7564b.m695a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    c7564b.m695a(sb, str2);
                }
                String sb2 = sb.toString();
                C7261l.m1864d(sb2, "StringBuilder().apply(builderAction).toString()");
                return m692a(new C7550v.C7551a().m791e("Content-Disposition", sb2).m790f(), abstractC7313d0);
            }
        }

        private C7565c(C7550v c7550v, AbstractC7313d0 abstractC7313d0) {
            this.f30225b = c7550v;
            this.f30226c = abstractC7313d0;
        }

        public /* synthetic */ C7565c(C7550v c7550v, AbstractC7313d0 abstractC7313d0, C7256g c7256g) {
            this(c7550v, abstractC7313d0);
        }

        /* renamed from: a */
        public final AbstractC7313d0 m694a() {
            return this.f30226c;
        }

        /* renamed from: b */
        public final C7550v m693b() {
            return this.f30225b;
        }
    }

    static {
        C7560y.C7561a c7561a = C7560y.f30202c;
        f30207b = c7561a.m703a("multipart/mixed");
        f30208c = c7561a.m703a("multipart/alternative");
        f30209d = c7561a.m703a("multipart/digest");
        f30210e = c7561a.m703a("multipart/parallel");
        f30211f = c7561a.m703a("multipart/form-data");
        byte b = (byte) 45;
        f30214i = new byte[]{b, b};
    }

    public C7562z(C7589i c7589i, C7560y c7560y, List<C7565c> list) {
        C7261l.m1863e(c7589i, "boundaryByteString");
        C7261l.m1863e(c7560y, "type");
        C7261l.m1863e(list, "parts");
        this.f30218m = c7589i;
        this.f30219n = c7560y;
        this.f30220o = list;
        C7560y.C7561a c7561a = C7560y.f30202c;
        this.f30216k = c7561a.m703a(c7560y + "; boundary=" + m701i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    private final long m700j(AbstractC7587g abstractC7587g, boolean z) {
        C7584f c7584f;
        if (z) {
            abstractC7587g = new C7584f();
            c7584f = abstractC7587g;
        } else {
            c7584f = 0;
        }
        int size = this.f30220o.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            C7565c c7565c = this.f30220o.get(i);
            C7550v m693b = c7565c.m693b();
            AbstractC7313d0 m694a = c7565c.m694a();
            C7261l.m1865c(abstractC7587g);
            abstractC7587g.write(f30214i);
            abstractC7587g.mo531u(this.f30218m);
            abstractC7587g.write(f30213h);
            if (m693b != null) {
                int size2 = m693b.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    abstractC7587g.mo534m(m693b.m800c(i2)).write(f30212g).mo534m(m693b.m797f(i2)).write(f30213h);
                }
            }
            C7560y mo284b = m694a.mo284b();
            if (mo284b != null) {
                abstractC7587g.mo534m("Content-Type: ").mo534m(mo284b.toString()).write(f30213h);
            }
            long mo285a = m694a.mo285a();
            if (mo285a != -1) {
                abstractC7587g.mo534m("Content-Length: ").mo530x(mo285a).write(f30213h);
            } else if (z) {
                C7261l.m1865c(c7584f);
                c7584f.m622b();
                return -1L;
            }
            byte[] bArr = f30213h;
            abstractC7587g.write(bArr);
            if (z) {
                j += mo285a;
            } else {
                m694a.mo283h(abstractC7587g);
            }
            abstractC7587g.write(bArr);
        }
        C7261l.m1865c(abstractC7587g);
        byte[] bArr2 = f30214i;
        abstractC7587g.write(bArr2);
        abstractC7587g.mo531u(this.f30218m);
        abstractC7587g.write(bArr2);
        abstractC7587g.write(f30213h);
        if (z) {
            C7261l.m1865c(c7584f);
            long m626X = j + c7584f.m626X();
            c7584f.m622b();
            return m626X;
        }
        return j;
    }

    @Override // p446h.AbstractC7313d0
    /* renamed from: a */
    public long mo285a() {
        long j = this.f30217l;
        if (j == -1) {
            long m700j = m700j(null, true);
            this.f30217l = m700j;
            return m700j;
        }
        return j;
    }

    @Override // p446h.AbstractC7313d0
    /* renamed from: b */
    public C7560y mo284b() {
        return this.f30216k;
    }

    @Override // p446h.AbstractC7313d0
    /* renamed from: h */
    public void mo283h(AbstractC7587g abstractC7587g) {
        C7261l.m1863e(abstractC7587g, "sink");
        m700j(abstractC7587g, false);
    }

    /* renamed from: i */
    public final String m701i() {
        return this.f30218m.m595v();
    }
}
