package p448h;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.C7523v;
import p448h.C7533y;
import p448h.p449i0.C7313b;
import p462i.AbstractC7560g;
import p462i.C7557f;
import p462i.C7562i;

/* renamed from: h.z */
/* loaded from: classes2.dex */
public final class C7535z extends AbstractC7286d0 {

    /* renamed from: b */
    public static final C7533y f27358b;

    /* renamed from: c */
    public static final C7533y f27359c;

    /* renamed from: d */
    public static final C7533y f27360d;

    /* renamed from: e */
    public static final C7533y f27361e;

    /* renamed from: f */
    public static final C7533y f27362f;

    /* renamed from: i */
    private static final byte[] f27365i;

    /* renamed from: k */
    private final C7533y f27367k;

    /* renamed from: l */
    private long f27368l = -1;

    /* renamed from: m */
    private final C7562i f27369m;

    /* renamed from: n */
    private final C7533y f27370n;

    /* renamed from: o */
    private final List<C7538c> f27371o;

    /* renamed from: j */
    public static final C7537b f27366j = new C7537b(null);

    /* renamed from: g */
    private static final byte[] f27363g = {(byte) 58, (byte) 32};

    /* renamed from: h */
    private static final byte[] f27364h = {(byte) 13, (byte) 10};

    /* renamed from: h.z$a */
    /* loaded from: classes2.dex */
    public static final class C7536a {

        /* renamed from: a */
        private final C7562i f27372a;

        /* renamed from: b */
        private C7533y f27373b;

        /* renamed from: c */
        private final List<C7538c> f27374c;

        public C7536a() {
            this(null, 1, null);
        }

        public C7536a(String str) {
            C7234l.m30617e(str, "boundary");
            this.f27372a = C7562i.f27404b.mo26082d(str);
            this.f27373b = C7535z.f27358b;
            this.f27374c = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ C7536a(String str, int i, C7229g c7229g) {
            this(str);
            if ((i & 1) != 0) {
                str = UUID.randomUUID().toString();
                C7234l.m30616d(str, "UUID.randomUUID().toString()");
            }
        }

        /* renamed from: a */
        public final C7536a mo25941a(C7523v c7523v, AbstractC7286d0 abstractC7286d0) {
            C7234l.m30617e(abstractC7286d0, "body");
            mo25942b(C7538c.f27375a.mo25948a(c7523v, abstractC7286d0));
            return this;
        }

        /* renamed from: b */
        public final C7536a mo25942b(C7538c c7538c) {
            C7234l.m30617e(c7538c, "part");
            this.f27374c.add(c7538c);
            return this;
        }

        /* renamed from: c */
        public final C7535z mo25943c() {
            if (!this.f27374c.isEmpty()) {
                return new C7535z(this.f27372a, this.f27373b, C7313b.m30991O(this.f27374c));
            }
            throw new IllegalStateException("Multipart body must have at least one part.".toString());
        }

        /* renamed from: d */
        public final C7536a mo25944d(C7533y c7533y) {
            C7234l.m30617e(c7533y, "type");
            if (C7234l.m30613a(c7533y.mo25935h(), "multipart")) {
                this.f27373b = c7533y;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + c7533y).toString());
        }
    }

    /* renamed from: h.z$b */
    /* loaded from: classes2.dex */
    public static final class C7537b {
        private C7537b() {
        }

        public /* synthetic */ C7537b(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final void mo25945a(StringBuilder sb, String str) {
            String str2;
            C7234l.m30617e(sb, "$this$appendQuotedString");
            C7234l.m30617e(str, "key");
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
    public static final class C7538c {

        /* renamed from: a */
        public static final C7539a f27375a = new C7539a(null);

        /* renamed from: b */
        private final C7523v f27376b;

        /* renamed from: c */
        private final AbstractC7286d0 f27377c;

        /* renamed from: h.z$c$a */
        /* loaded from: classes2.dex */
        public static final class C7539a {
            private C7539a() {
            }

            public /* synthetic */ C7539a(C7229g c7229g) {
                this();
            }

            /* renamed from: a */
            public final C7538c mo25948a(C7523v c7523v, AbstractC7286d0 abstractC7286d0) {
                C7234l.m30617e(abstractC7286d0, "body");
                boolean z = true;
                if ((c7523v != null ? c7523v.mo25864b("Content-Type") : null) == null) {
                    if ((c7523v != null ? c7523v.mo25864b("Content-Length") : null) != null) {
                        z = false;
                    }
                    if (!z) {
                        throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
                    }
                    return new C7538c(c7523v, abstractC7286d0, null);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
            }

            /* renamed from: b */
            public final C7538c mo25949b(String str, String str2, AbstractC7286d0 abstractC7286d0) {
                C7234l.m30617e(str, "name");
                C7234l.m30617e(abstractC7286d0, "body");
                StringBuilder sb = new StringBuilder();
                sb.append("form-data; name=");
                C7537b c7537b = C7535z.f27366j;
                c7537b.mo25945a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    c7537b.mo25945a(sb, str2);
                }
                String sb2 = sb.toString();
                C7234l.m30616d(sb2, "StringBuilder().apply(builderAction).toString()");
                return mo25948a(new C7523v.C7524a().mo25878e("Content-Disposition", sb2).mo25879f(), abstractC7286d0);
            }
        }

        private C7538c(C7523v c7523v, AbstractC7286d0 abstractC7286d0) {
            this.f27376b = c7523v;
            this.f27377c = abstractC7286d0;
        }

        public /* synthetic */ C7538c(C7523v c7523v, AbstractC7286d0 abstractC7286d0, C7229g c7229g) {
            this(c7523v, abstractC7286d0);
        }

        /* renamed from: a */
        public final AbstractC7286d0 mo25946a() {
            return this.f27377c;
        }

        /* renamed from: b */
        public final C7523v mo25947b() {
            return this.f27376b;
        }
    }

    static {
        C7533y.C7534a c7534a = C7533y.f27353c;
        f27358b = c7534a.mo25938a("multipart/mixed");
        f27359c = c7534a.mo25938a("multipart/alternative");
        f27360d = c7534a.mo25938a("multipart/digest");
        f27361e = c7534a.mo25938a("multipart/parallel");
        f27362f = c7534a.mo25938a("multipart/form-data");
        byte b = (byte) 45;
        f27365i = new byte[]{b, b};
    }

    public C7535z(C7562i c7562i, C7533y c7533y, List<C7538c> list) {
        C7234l.m30617e(c7562i, "boundaryByteString");
        C7234l.m30617e(c7533y, "type");
        C7234l.m30617e(list, "parts");
        this.f27369m = c7562i;
        this.f27370n = c7533y;
        this.f27371o = list;
        C7533y.C7534a c7534a = C7533y.f27353c;
        this.f27367k = c7534a.mo25938a(c7533y + "; boundary=" + mo25940i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    private final long m31972j(AbstractC7560g abstractC7560g, boolean z) {
        C7557f c7557f;
        if (z) {
            abstractC7560g = new C7557f();
            c7557f = abstractC7560g;
        } else {
            c7557f = 0;
        }
        int size = this.f27371o.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            C7538c c7538c = this.f27371o.get(i);
            C7523v mo25947b = c7538c.mo25947b();
            AbstractC7286d0 mo25946a = c7538c.mo25946a();
            C7234l.m30615c(abstractC7560g);
            abstractC7560g.write(f27365i);
            abstractC7560g.mo26030u(this.f27369m);
            abstractC7560g.write(f27364h);
            if (mo25947b != null) {
                int size2 = mo25947b.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    abstractC7560g.mo26015m(mo25947b.mo25865c(i2)).write(f27363g).mo26015m(mo25947b.mo25868f(i2)).write(f27364h);
                }
            }
            C7533y mo25221b = mo25946a.mo25221b();
            if (mo25221b != null) {
                abstractC7560g.mo26015m("Content-Type: ").mo26015m(mo25221b.toString()).write(f27364h);
            }
            long mo25220a = mo25946a.mo25220a();
            if (mo25220a != -1) {
                abstractC7560g.mo26015m("Content-Length: ").mo26039x(mo25220a).write(f27364h);
            } else if (z) {
                C7234l.m30615c(c7557f);
                c7557f.mo25992b();
                return -1L;
            }
            byte[] bArr = f27364h;
            abstractC7560g.write(bArr);
            if (z) {
                j += mo25220a;
            } else {
                mo25946a.mo25224h(abstractC7560g);
            }
            abstractC7560g.write(bArr);
        }
        C7234l.m30615c(abstractC7560g);
        byte[] bArr2 = f27365i;
        abstractC7560g.write(bArr2);
        abstractC7560g.mo26030u(this.f27369m);
        abstractC7560g.write(bArr2);
        abstractC7560g.write(f27364h);
        if (z) {
            C7234l.m30615c(c7557f);
            long mo25987X = j + c7557f.mo25987X();
            c7557f.mo25992b();
            return mo25987X;
        }
        return j;
    }

    @Override // p448h.AbstractC7286d0
    /* renamed from: a */
    public long mo25220a() {
        long j = this.f27368l;
        if (j == -1) {
            long m31972j = m31972j(null, true);
            this.f27368l = m31972j;
            return m31972j;
        }
        return j;
    }

    @Override // p448h.AbstractC7286d0
    /* renamed from: b */
    public C7533y mo25221b() {
        return this.f27367k;
    }

    @Override // p448h.AbstractC7286d0
    /* renamed from: h */
    public void mo25224h(AbstractC7560g abstractC7560g) {
        C7234l.m30617e(abstractC7560g, "sink");
        m31972j(abstractC7560g, false);
    }

    /* renamed from: i */
    public final String mo25940i() {
        return this.f27369m.mo26077v();
    }
}
