package g;

import f.d.h.a;
import g.k0.c;
import g.u;
import h.d;
import h.f;
import i.a.a.a.a.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;

/* compiled from: MultipartBody.java */
/* loaded from: classes.dex */
public final class y extends d0 {

    /* renamed from: a  reason: collision with root package name */
    private final f f12420a;

    /* renamed from: b  reason: collision with root package name */
    private final x f12421b;

    /* renamed from: c  reason: collision with root package name */
    private final x f12422c;

    /* renamed from: d  reason: collision with root package name */
    private final List<b> f12423d;

    /* renamed from: e  reason: collision with root package name */
    private long f12424e = -1;
    public static final x MIXED = x.a("multipart/mixed");
    public static final x ALTERNATIVE = x.a("multipart/alternative");
    public static final x DIGEST = x.a("multipart/digest");
    public static final x PARALLEL = x.a("multipart/parallel");
    public static final x FORM = x.a("multipart/form-data");

    /* renamed from: f  reason: collision with root package name */
    private static final byte[] f12417f = {58, 32};

    /* renamed from: g  reason: collision with root package name */
    private static final byte[] f12418g = {13, 10};

    /* renamed from: h  reason: collision with root package name */
    private static final byte[] f12419h = {45, 45};

    /* compiled from: MultipartBody.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final f f12425a;

        /* renamed from: b  reason: collision with root package name */
        private x f12426b;

        /* renamed from: c  reason: collision with root package name */
        private final List<b> f12427c;

        public a() {
            this(UUID.randomUUID().toString());
        }

        public a a(x xVar) {
            if (xVar == null) {
                throw new NullPointerException("type == null");
            } else if (xVar.c().equals("multipart")) {
                this.f12426b = xVar;
                return this;
            } else {
                throw new IllegalArgumentException("multipart != " + xVar);
            }
        }

        public a(String str) {
            this.f12426b = y.MIXED;
            this.f12427c = new ArrayList();
            this.f12425a = f.d(str);
        }

        public a a(d0 d0Var) {
            return a(b.a(d0Var));
        }

        public a a(@Nullable u uVar, d0 d0Var) {
            return a(b.a(uVar, d0Var));
        }

        public a a(String str, String str2) {
            return a(b.a(str, str2));
        }

        public a a(String str, @Nullable String str2, d0 d0Var) {
            return a(b.a(str, str2, d0Var));
        }

        public a a(b bVar) {
            if (bVar != null) {
                this.f12427c.add(bVar);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        public y a() {
            if (!this.f12427c.isEmpty()) {
                return new y(this.f12425a, this.f12426b, this.f12427c);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
    }

    /* compiled from: MultipartBody.java */
    /* loaded from: classes.dex */
    public static final class b {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        final u f12428a;

        /* renamed from: b  reason: collision with root package name */
        final d0 f12429b;

        private b(@Nullable u uVar, d0 d0Var) {
            this.f12428a = uVar;
            this.f12429b = d0Var;
        }

        public static b a(d0 d0Var) {
            return a((u) null, d0Var);
        }

        @Nullable
        public u b() {
            return this.f12428a;
        }

        public static b a(@Nullable u uVar, d0 d0Var) {
            if (d0Var == null) {
                throw new NullPointerException("body == null");
            } else if (uVar != null && uVar.a("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            } else if (uVar == null || uVar.a(a.b.CONTENT_LENGTH) == null) {
                return new b(uVar, d0Var);
            } else {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
        }

        public static b a(String str, String str2) {
            return a(str, null, d0.a((x) null, str2));
        }

        public static b a(String str, @Nullable String str2, d0 d0Var) {
            if (str != null) {
                StringBuilder sb = new StringBuilder("form-data; name=");
                y.a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    y.a(sb, str2);
                }
                return a(new u.a().c(e.CONTENT_DISPOSITION, sb.toString()).a(), d0Var);
            }
            throw new NullPointerException("name == null");
        }

        public d0 a() {
            return this.f12429b;
        }
    }

    y(f fVar, x xVar, List<b> list) {
        this.f12420a = fVar;
        this.f12421b = xVar;
        this.f12422c = x.a(xVar + "; boundary=" + fVar.n());
        this.f12423d = c.a(list);
    }

    public b a(int i2) {
        return this.f12423d.get(i2);
    }

    @Override // g.d0
    public x b() {
        return this.f12422c;
    }

    public String c() {
        return this.f12420a.n();
    }

    public List<b> d() {
        return this.f12423d;
    }

    public int e() {
        return this.f12423d.size();
    }

    public x f() {
        return this.f12421b;
    }

    @Override // g.d0
    public long a() throws IOException {
        long j2 = this.f12424e;
        if (j2 != -1) {
            return j2;
        }
        long a2 = a((d) null, true);
        this.f12424e = a2;
        return a2;
    }

    @Override // g.d0
    public void a(d dVar) throws IOException {
        a(dVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private long a(@Nullable d dVar, boolean z) throws IOException {
        h.c cVar;
        if (z) {
            dVar = new h.c();
            cVar = dVar;
        } else {
            cVar = 0;
        }
        int size = this.f12423d.size();
        long j2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f12423d.get(i2);
            u uVar = bVar.f12428a;
            d0 d0Var = bVar.f12429b;
            dVar.write(f12419h);
            dVar.a(this.f12420a);
            dVar.write(f12418g);
            if (uVar != null) {
                int d2 = uVar.d();
                for (int i3 = 0; i3 < d2; i3++) {
                    dVar.a(uVar.a(i3)).write(f12417f).a(uVar.b(i3)).write(f12418g);
                }
            }
            x b2 = d0Var.b();
            if (b2 != null) {
                dVar.a("Content-Type: ").a(b2.toString()).write(f12418g);
            }
            long a2 = d0Var.a();
            if (a2 != -1) {
                dVar.a("Content-Length: ").c(a2).write(f12418g);
            } else if (z) {
                cVar.r();
                return -1L;
            }
            dVar.write(f12418g);
            if (z) {
                j2 += a2;
            } else {
                d0Var.a(dVar);
            }
            dVar.write(f12418g);
        }
        dVar.write(f12419h);
        dVar.a(this.f12420a);
        dVar.write(f12419h);
        dVar.write(f12418g);
        if (!z) {
            return j2;
        }
        long A = j2 + cVar.A();
        cVar.r();
        return A;
    }

    static StringBuilder a(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt == '\n') {
                sb.append("%0A");
            } else if (charAt == '\r') {
                sb.append("%0D");
            } else if (charAt != '\"') {
                sb.append(charAt);
            } else {
                sb.append("%22");
            }
        }
        sb.append('\"');
        return sb;
    }
}
