package okhttp3;

import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import kotlin.text.Typography;
import okhttp3.i0.c;
import okio.ByteString;
import okio.d;

/* compiled from: MultipartBody.java */
/* loaded from: classes2.dex */
public final class y extends c0 {
    public static final x f = x.a("multipart/mixed");
    public static final x g = x.a("multipart/alternative");
    public static final x h = x.a("multipart/digest");
    public static final x i = x.a("multipart/parallel");
    public static final x j = x.a("multipart/form-data");
    private static final byte[] k = {58, 32};
    private static final byte[] l = {13, 10};
    private static final byte[] m = {45, 45};

    /* renamed from: a  reason: collision with root package name */
    private final ByteString f10562a;

    /* renamed from: b  reason: collision with root package name */
    private final x f10563b;

    /* renamed from: c  reason: collision with root package name */
    private final x f10564c;

    /* renamed from: d  reason: collision with root package name */
    private final List<b> f10565d;
    private long e = -1;

    /* compiled from: MultipartBody.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final ByteString f10566a;

        /* renamed from: b  reason: collision with root package name */
        private x f10567b;

        /* renamed from: c  reason: collision with root package name */
        private final List<b> f10568c;

        public a() {
            this(UUID.randomUUID().toString());
        }

        public a a(x xVar) {
            if (xVar == null) {
                throw new NullPointerException("type == null");
            } else if (xVar.c().equals("multipart")) {
                this.f10567b = xVar;
                return this;
            } else {
                throw new IllegalArgumentException("multipart != " + xVar);
            }
        }

        public a(String str) {
            this.f10567b = y.f;
            this.f10568c = new ArrayList();
            this.f10566a = ByteString.encodeUtf8(str);
        }

        public a a(c0 c0Var) {
            return a(b.a(c0Var));
        }

        public a a(@Nullable u uVar, c0 c0Var) {
            return a(b.a(uVar, c0Var));
        }

        public a a(String str, String str2) {
            return a(b.a(str, str2));
        }

        public a a(String str, @Nullable String str2, c0 c0Var) {
            return a(b.a(str, str2, c0Var));
        }

        public a a(b bVar) {
            if (bVar != null) {
                this.f10568c.add(bVar);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        public y a() {
            if (!this.f10568c.isEmpty()) {
                return new y(this.f10566a, this.f10567b, this.f10568c);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
    }

    /* compiled from: MultipartBody.java */
    /* loaded from: classes2.dex */
    public static final class b {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        final u f10569a;

        /* renamed from: b  reason: collision with root package name */
        final c0 f10570b;

        private b(@Nullable u uVar, c0 c0Var) {
            this.f10569a = uVar;
            this.f10570b = c0Var;
        }

        public static b a(c0 c0Var) {
            return a((u) null, c0Var);
        }

        @Nullable
        public u b() {
            return this.f10569a;
        }

        public static b a(@Nullable u uVar, c0 c0Var) {
            if (c0Var == null) {
                throw new NullPointerException("body == null");
            } else if (uVar != null && uVar.a(HttpHeaders.HEAD_KEY_CONTENT_TYPE) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            } else if (uVar == null || uVar.a(HttpHeaders.HEAD_KEY_CONTENT_LENGTH) == null) {
                return new b(uVar, c0Var);
            } else {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
        }

        public static b a(String str, String str2) {
            return a(str, null, c0.a((x) null, str2));
        }

        public static b a(String str, @Nullable String str2, c0 c0Var) {
            if (str != null) {
                StringBuilder sb = new StringBuilder("form-data; name=");
                y.a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    y.a(sb, str2);
                }
                return a(u.a(HttpHeaders.HEAD_KEY_CONTENT_DISPOSITION, sb.toString()), c0Var);
            }
            throw new NullPointerException("name == null");
        }

        public c0 a() {
            return this.f10570b;
        }
    }

    y(ByteString byteString, x xVar, List<b> list) {
        this.f10562a = byteString;
        this.f10563b = xVar;
        this.f10564c = x.a(xVar + "; boundary=" + byteString.utf8());
        this.f10565d = c.a(list);
    }

    public b a(int i2) {
        return this.f10565d.get(i2);
    }

    @Override // okhttp3.c0
    public x b() {
        return this.f10564c;
    }

    public String c() {
        return this.f10562a.utf8();
    }

    public List<b> d() {
        return this.f10565d;
    }

    public int e() {
        return this.f10565d.size();
    }

    public x f() {
        return this.f10563b;
    }

    @Override // okhttp3.c0
    public long a() throws IOException {
        long j2 = this.e;
        if (j2 != -1) {
            return j2;
        }
        long a2 = a((d) null, true);
        this.e = a2;
        return a2;
    }

    @Override // okhttp3.c0
    public void a(d dVar) throws IOException {
        a(dVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private long a(@Nullable d dVar, boolean z) throws IOException {
        okio.c cVar;
        if (z) {
            dVar = new okio.c();
            cVar = dVar;
        } else {
            cVar = 0;
        }
        int size = this.f10565d.size();
        long j2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f10565d.get(i2);
            u uVar = bVar.f10569a;
            c0 c0Var = bVar.f10570b;
            dVar.write(m);
            dVar.a(this.f10562a);
            dVar.write(l);
            if (uVar != null) {
                int d2 = uVar.d();
                for (int i3 = 0; i3 < d2; i3++) {
                    dVar.a(uVar.a(i3)).write(k).a(uVar.b(i3)).write(l);
                }
            }
            x b2 = c0Var.b();
            if (b2 != null) {
                dVar.a("Content-Type: ").a(b2.toString()).write(l);
            }
            long a2 = c0Var.a();
            if (a2 != -1) {
                dVar.a("Content-Length: ").c(a2).write(l);
            } else if (z) {
                cVar.y();
                return -1L;
            }
            dVar.write(l);
            if (z) {
                j2 += a2;
            } else {
                c0Var.a(dVar);
            }
            dVar.write(l);
        }
        dVar.write(m);
        dVar.a(this.f10562a);
        dVar.write(m);
        dVar.write(l);
        if (!z) {
            return j2;
        }
        long H = j2 + cVar.H();
        cVar.y();
        return H;
    }

    static StringBuilder a(StringBuilder sb, String str) {
        sb.append(Typography.quote);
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
        sb.append(Typography.quote);
        return sb;
    }
}
