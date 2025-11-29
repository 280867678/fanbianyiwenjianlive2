package p451h;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.AbstractC7656d0;
import p451h.C7914v;
import p451h.C7924y;
import p451h.p452k0.C7687b;
import p466i.AbstractC7953g;
import p466i.C7949f;
import p466i.C7955i;

/* renamed from: h.z */
/* loaded from: classes2.dex */
public final class C7926z extends AbstractC7656d0 {

    /* renamed from: b */
    public static final C7924y f31069b;

    /* renamed from: c */
    public static final C7924y f31070c;

    /* renamed from: d */
    public static final C7924y f31071d;

    /* renamed from: e */
    public static final C7924y f31072e;

    /* renamed from: f */
    public static final C7924y f31073f;

    /* renamed from: i */
    private static final byte[] f31076i;

    /* renamed from: k */
    private final C7924y f31078k;

    /* renamed from: l */
    private long f31079l = -1;

    /* renamed from: m */
    private final C7955i f31080m;

    /* renamed from: n */
    private final C7924y f31081n;

    /* renamed from: o */
    private final List<C7929c> f31082o;

    /* renamed from: j */
    public static final C7928b f31077j = new C7928b(null);

    /* renamed from: g */
    private static final byte[] f31074g = {(byte) 58, (byte) 32};

    /* renamed from: h */
    private static final byte[] f31075h = {(byte) 13, (byte) 10};

    /* renamed from: h.z$a */
    /* loaded from: classes2.dex */
    public static final class C7927a {

        /* renamed from: a */
        private final C7955i f31083a;

        /* renamed from: b */
        private C7924y f31084b;

        /* renamed from: c */
        private final List<C7929c> f31085c;

        public C7927a() {
            this(null, 1, null);
        }

        public C7927a(String str) {
            C7603l.m1980e(str, "boundary");
            this.f31083a = C7955i.f31122b.m629d(str);
            this.f31084b = C7926z.f31069b;
            this.f31085c = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ C7927a(String str, int i, C7598g c7598g) {
            this(str);
            if ((i & 1) != 0) {
                str = UUID.randomUUID().toString();
                C7603l.m1981d(str, "UUID.randomUUID().toString()");
            }
        }

        /* renamed from: a */
        public final C7927a m747a(C7914v c7914v, AbstractC7656d0 abstractC7656d0) {
            C7603l.m1980e(abstractC7656d0, "body");
            m746b(C7929c.f31086a.m738a(c7914v, abstractC7656d0));
            return this;
        }

        /* renamed from: b */
        public final C7927a m746b(C7929c c7929c) {
            C7603l.m1980e(c7929c, "part");
            this.f31085c.add(c7929c);
            return this;
        }

        /* renamed from: c */
        public final C7926z m745c() {
            if (!this.f31085c.isEmpty()) {
                return new C7926z(this.f31083a, this.f31084b, C7687b.m1625Q(this.f31085c));
            }
            throw new IllegalStateException("Multipart body must have at least one part.".toString());
        }

        /* renamed from: d */
        public final C7927a m744d(C7924y c7924y) {
            C7603l.m1980e(c7924y, "type");
            if (C7603l.m1984a(c7924y.m752h(), "multipart")) {
                this.f31084b = c7924y;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + c7924y).toString());
        }
    }

    /* renamed from: h.z$b */
    /* loaded from: classes2.dex */
    public static final class C7928b {
        private C7928b() {
        }

        public /* synthetic */ C7928b(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final void m743a(StringBuilder sb, String str) {
            String str2;
            C7603l.m1980e(sb, "$this$appendQuotedString");
            C7603l.m1980e(str, "key");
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
    public static final class C7929c {

        /* renamed from: a */
        public static final C7930a f31086a = new C7930a(null);

        /* renamed from: b */
        private final C7914v f31087b;

        /* renamed from: c */
        private final AbstractC7656d0 f31088c;

        /* renamed from: h.z$c$a */
        /* loaded from: classes2.dex */
        public static final class C7930a {
            private C7930a() {
            }

            public /* synthetic */ C7930a(C7598g c7598g) {
                this();
            }

            /* renamed from: a */
            public final C7929c m738a(C7914v c7914v, AbstractC7656d0 abstractC7656d0) {
                C7603l.m1980e(abstractC7656d0, "body");
                boolean z = true;
                if ((c7914v != null ? c7914v.m849b("Content-Type") : null) == null) {
                    if ((c7914v != null ? c7914v.m849b("Content-Length") : null) != null) {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
                    }
                    return new C7929c(c7914v, abstractC7656d0, null);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
            }

            /* renamed from: b */
            public final C7929c m737b(String str, String str2) {
                C7603l.m1980e(str, "name");
                C7603l.m1980e(str2, "value");
                return m736c(str, null, AbstractC7656d0.C7657a.m1736i(AbstractC7656d0.f30130a, str2, null, 1, null));
            }

            /* renamed from: c */
            public final C7929c m736c(String str, String str2, AbstractC7656d0 abstractC7656d0) {
                C7603l.m1980e(str, "name");
                C7603l.m1980e(abstractC7656d0, "body");
                StringBuilder sb = new StringBuilder();
                sb.append("form-data; name=");
                C7928b c7928b = C7926z.f31077j;
                c7928b.m743a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    c7928b.m743a(sb, str2);
                }
                String sb2 = sb.toString();
                C7603l.m1981d(sb2, "StringBuilder().apply(builderAction).toString()");
                return m738a(new C7914v.C7915a().m839e("Content-Disposition", sb2).m838f(), abstractC7656d0);
            }
        }

        private C7929c(C7914v c7914v, AbstractC7656d0 abstractC7656d0) {
            this.f31087b = c7914v;
            this.f31088c = abstractC7656d0;
        }

        public /* synthetic */ C7929c(C7914v c7914v, AbstractC7656d0 abstractC7656d0, C7598g c7598g) {
            this(c7914v, abstractC7656d0);
        }

        /* renamed from: b */
        public static final C7929c m741b(String str, String str2) {
            return f31086a.m737b(str, str2);
        }

        /* renamed from: c */
        public static final C7929c m740c(String str, String str2, AbstractC7656d0 abstractC7656d0) {
            return f31086a.m736c(str, str2, abstractC7656d0);
        }

        /* renamed from: a */
        public final AbstractC7656d0 m742a() {
            return this.f31088c;
        }

        /* renamed from: d */
        public final C7914v m739d() {
            return this.f31087b;
        }
    }

    static {
        C7924y.C7925a c7925a = C7924y.f31064c;
        f31069b = c7925a.m751a("multipart/mixed");
        f31070c = c7925a.m751a("multipart/alternative");
        f31071d = c7925a.m751a("multipart/digest");
        f31072e = c7925a.m751a("multipart/parallel");
        f31073f = c7925a.m751a("multipart/form-data");
        byte b = (byte) 45;
        f31076i = new byte[]{b, b};
    }

    public C7926z(C7955i c7955i, C7924y c7924y, List<C7929c> list) {
        C7603l.m1980e(c7955i, "boundaryByteString");
        C7603l.m1980e(c7924y, "type");
        C7603l.m1980e(list, "parts");
        this.f31080m = c7955i;
        this.f31081n = c7924y;
        this.f31082o = list;
        C7924y.C7925a c7925a = C7924y.f31064c;
        this.f31078k = c7925a.m751a(c7924y + "; boundary=" + m749j());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    private final long m748k(AbstractC7953g abstractC7953g, boolean z) {
        C7949f c7949f;
        if (z) {
            abstractC7953g = new C7949f();
            c7949f = abstractC7953g;
        } else {
            c7949f = 0;
        }
        int size = this.f31082o.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            C7929c c7929c = this.f31082o.get(i);
            C7914v m739d = c7929c.m739d();
            AbstractC7656d0 m742a = c7929c.m742a();
            C7603l.m1982c(abstractC7953g);
            abstractC7953g.write(f31076i);
            abstractC7953g.mo563w(this.f31080m);
            abstractC7953g.write(f31075h);
            if (m739d != null) {
                int size2 = m739d.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    abstractC7953g.mo567o(m739d.m848c(i2)).write(f31074g).mo567o(m739d.m845f(i2)).write(f31075h);
                }
            }
            C7924y mo316b = m742a.mo316b();
            if (mo316b != null) {
                abstractC7953g.mo567o("Content-Type: ").mo567o(mo316b.toString()).write(f31075h);
            }
            long mo317a = m742a.mo317a();
            if (mo317a != -1) {
                abstractC7953g.mo567o("Content-Length: ").mo562z(mo317a).write(f31075h);
            } else if (z) {
                C7603l.m1982c(c7949f);
                c7949f.m670b();
                return -1L;
            }
            byte[] bArr = f31075h;
            abstractC7953g.write(bArr);
            if (z) {
                j += mo317a;
            } else {
                m742a.mo315i(abstractC7953g);
            }
            abstractC7953g.write(bArr);
        }
        C7603l.m1982c(abstractC7953g);
        byte[] bArr2 = f31076i;
        abstractC7953g.write(bArr2);
        abstractC7953g.mo563w(this.f31080m);
        abstractC7953g.write(bArr2);
        abstractC7953g.write(f31075h);
        if (z) {
            C7603l.m1982c(c7949f);
            long m666d0 = j + c7949f.m666d0();
            c7949f.m670b();
            return m666d0;
        }
        return j;
    }

    @Override // p451h.AbstractC7656d0
    /* renamed from: a */
    public long mo317a() {
        long j = this.f31079l;
        if (j == -1) {
            long m748k = m748k(null, true);
            this.f31079l = m748k;
            return m748k;
        }
        return j;
    }

    @Override // p451h.AbstractC7656d0
    /* renamed from: b */
    public C7924y mo316b() {
        return this.f31078k;
    }

    @Override // p451h.AbstractC7656d0
    /* renamed from: i */
    public void mo315i(AbstractC7953g abstractC7953g) {
        C7603l.m1980e(abstractC7953g, "sink");
        m748k(abstractC7953g, false);
    }

    /* renamed from: j */
    public final String m749j() {
        return this.f31080m.m633v();
    }
}
