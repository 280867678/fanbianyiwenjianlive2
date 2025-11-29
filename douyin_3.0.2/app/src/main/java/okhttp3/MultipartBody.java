package okhttp3;

import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import kotlin.text.Typography;
import okhttp3.internal.C6448c;
import okio.BufferedSink;
import okio.ByteString;
import okio.C6525c;

/* renamed from: okhttp3.y */
/* loaded from: classes2.dex */
public final class MultipartBody extends RequestBody {

    /* renamed from: a */
    public static final MediaType f33829a = MediaType.m940a("multipart/mixed");

    /* renamed from: b */
    public static final MediaType f33830b = MediaType.m940a("multipart/alternative");

    /* renamed from: c */
    public static final MediaType f33831c = MediaType.m940a("multipart/digest");

    /* renamed from: d */
    public static final MediaType f33832d = MediaType.m940a("multipart/parallel");

    /* renamed from: e */
    public static final MediaType f33833e = MediaType.m940a("multipart/form-data");

    /* renamed from: f */
    private static final byte[] f33834f = {58, 32};

    /* renamed from: g */
    private static final byte[] f33835g = {13, 10};

    /* renamed from: h */
    private static final byte[] f33836h = {45, 45};

    /* renamed from: i */
    private final ByteString f33837i;

    /* renamed from: j */
    private final MediaType f33838j;

    /* renamed from: k */
    private final MediaType f33839k;

    /* renamed from: l */
    private final List<C6517b> f33840l;

    /* renamed from: m */
    private long f33841m = -1;

    MultipartBody(ByteString byteString, MediaType xVar, List<C6517b> list) {
        this.f33837i = byteString;
        this.f33838j = xVar;
        this.f33839k = MediaType.m940a(xVar + "; boundary=" + byteString.utf8());
        this.f33840l = C6448c.m1624a(list);
    }

    /* renamed from: c */
    public MediaType m929c() {
        return this.f33838j;
    }

    /* renamed from: d */
    public String m928d() {
        return this.f33837i.utf8();
    }

    /* renamed from: e */
    public int m927e() {
        return this.f33840l.size();
    }

    /* renamed from: f */
    public List<C6517b> m926f() {
        return this.f33840l;
    }

    /* renamed from: a */
    public C6517b m934a(int i) {
        return this.f33840l.get(i);
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public MediaType mo935a() {
        return this.f33839k;
    }

    @Override // okhttp3.RequestBody
    /* renamed from: b */
    public long mo930b() throws IOException {
        long j = this.f33841m;
        if (j != -1) {
            return j;
        }
        long a = m931a((BufferedSink) null, true);
        this.f33841m = a;
        return a;
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public void mo932a(BufferedSink dVar) throws IOException {
        m931a(dVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private long m931a(@Nullable BufferedSink dVar, boolean z) throws IOException {
        C6525c cVar;
        if (z) {
            dVar = new C6525c();
            cVar = dVar;
        } else {
            cVar = 0;
        }
        int size = this.f33840l.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            C6517b bVar = this.f33840l.get(i);
            C6512u uVar = bVar.f33845a;
            RequestBody acVar = bVar.f33846b;
            dVar.mo684d(f33836h);
            dVar.mo682g(this.f33837i);
            dVar.mo684d(f33835g);
            if (uVar != null) {
                int a = uVar.m1065a();
                for (int i2 = 0; i2 < a; i2++) {
                    dVar.mo690b(uVar.m1064a(i2)).mo684d(f33834f).mo690b(uVar.m1057b(i2)).mo684d(f33835g);
                }
            }
            MediaType a2 = acVar.mo935a();
            if (a2 != null) {
                dVar.mo690b("Content-Type: ").mo690b(a2.toString()).mo684d(f33835g);
            }
            long b = acVar.mo930b();
            if (b != -1) {
                dVar.mo690b("Content-Length: ").mo674o(b).mo684d(f33835g);
            } else if (z) {
                cVar.m753y();
                return -1L;
            }
            dVar.mo684d(f33835g);
            if (z) {
                j += b;
            } else {
                acVar.mo932a(dVar);
            }
            dVar.mo684d(f33835g);
        }
        dVar.mo684d(f33836h);
        dVar.mo682g(this.f33837i);
        dVar.mo684d(f33836h);
        dVar.mo684d(f33835g);
        if (!z) {
            return j;
        }
        long b2 = j + cVar.m777b();
        cVar.m753y();
        return b2;
    }

    /* renamed from: a */
    static StringBuilder m933a(StringBuilder sb, String str) {
        sb.append(Typography.quote);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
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

    /* compiled from: MultipartBody.java */
    /* renamed from: okhttp3.y$b */
    /* loaded from: classes2.dex */
    public static final class C6517b {
        @Nullable

        /* renamed from: a */
        final C6512u f33845a;

        /* renamed from: b */
        final RequestBody f33846b;

        /* renamed from: a */
        public static C6517b m915a(RequestBody acVar) {
            return m914a((C6512u) null, acVar);
        }

        /* renamed from: a */
        public static C6517b m914a(@Nullable C6512u uVar, RequestBody acVar) {
            if (acVar == null) {
                throw new NullPointerException("body == null");
            } else if (uVar != null && uVar.m1063a(HttpHeaders.HEAD_KEY_CONTENT_TYPE) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            } else if (uVar == null || uVar.m1063a(HttpHeaders.HEAD_KEY_CONTENT_LENGTH) == null) {
                return new C6517b(uVar, acVar);
            } else {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
        }

        /* renamed from: a */
        public static C6517b m917a(String str, String str2) {
            return m916a(str, null, RequestBody.m1861a((MediaType) null, str2));
        }

        /* renamed from: a */
        public static C6517b m916a(String str, @Nullable String str2, RequestBody acVar) {
            if (str != null) {
                StringBuilder sb = new StringBuilder("form-data; name=");
                MultipartBody.m933a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    MultipartBody.m933a(sb, str2);
                }
                return m914a(C6512u.m1060a(HttpHeaders.HEAD_KEY_CONTENT_DISPOSITION, sb.toString()), acVar);
            }
            throw new NullPointerException("name == null");
        }

        private C6517b(@Nullable C6512u uVar, RequestBody acVar) {
            this.f33845a = uVar;
            this.f33846b = acVar;
        }

        @Nullable
        /* renamed from: a */
        public C6512u m918a() {
            return this.f33845a;
        }

        /* renamed from: b */
        public RequestBody m913b() {
            return this.f33846b;
        }
    }

    /* compiled from: MultipartBody.java */
    /* renamed from: okhttp3.y$a */
    /* loaded from: classes2.dex */
    public static final class C6516a {

        /* renamed from: a */
        private final ByteString f33842a;

        /* renamed from: b */
        private MediaType f33843b;

        /* renamed from: c */
        private final List<C6517b> f33844c;

        public C6516a() {
            this(UUID.randomUUID().toString());
        }

        public C6516a(String str) {
            this.f33843b = MultipartBody.f33829a;
            this.f33844c = new ArrayList();
            this.f33842a = ByteString.encodeUtf8(str);
        }

        /* renamed from: a */
        public C6516a m920a(MediaType xVar) {
            if (xVar == null) {
                throw new NullPointerException("type == null");
            } else if (xVar.m941a().equals("multipart")) {
                this.f33843b = xVar;
                return this;
            } else {
                throw new IllegalArgumentException("multipart != " + xVar);
            }
        }

        /* renamed from: a */
        public C6516a m922a(RequestBody acVar) {
            return m919a(C6517b.m915a(acVar));
        }

        /* renamed from: a */
        public C6516a m921a(@Nullable C6512u uVar, RequestBody acVar) {
            return m919a(C6517b.m914a(uVar, acVar));
        }

        /* renamed from: a */
        public C6516a m924a(String str, String str2) {
            return m919a(C6517b.m917a(str, str2));
        }

        /* renamed from: a */
        public C6516a m923a(String str, @Nullable String str2, RequestBody acVar) {
            return m919a(C6517b.m916a(str, str2, acVar));
        }

        /* renamed from: a */
        public C6516a m919a(C6517b bVar) {
            if (bVar != null) {
                this.f33844c.add(bVar);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        /* renamed from: a */
        public MultipartBody m925a() {
            if (!this.f33844c.isEmpty()) {
                return new MultipartBody(this.f33842a, this.f33843b, this.f33844c);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
    }
}
