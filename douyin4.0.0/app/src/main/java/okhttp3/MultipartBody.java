package okhttp3;

import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import kotlin.text.Typography;
import okhttp3.internal.C7516c;
import okio.BufferedSink;
import okio.ByteString;
import okio.C7593c;

/* renamed from: okhttp3.y */
/* loaded from: classes2.dex */
public final class MultipartBody extends RequestBody {

    /* renamed from: a */
    public static final MediaType f37347a = MediaType.m940a("multipart/mixed");

    /* renamed from: b */
    public static final MediaType f37348b = MediaType.m940a("multipart/alternative");

    /* renamed from: c */
    public static final MediaType f37349c = MediaType.m940a("multipart/digest");

    /* renamed from: d */
    public static final MediaType f37350d = MediaType.m940a("multipart/parallel");

    /* renamed from: e */
    public static final MediaType f37351e = MediaType.m940a("multipart/form-data");

    /* renamed from: f */
    private static final byte[] f37352f = {58, 32};

    /* renamed from: g */
    private static final byte[] f37353g = {13, 10};

    /* renamed from: h */
    private static final byte[] f37354h = {45, 45};

    /* renamed from: i */
    private final ByteString f37355i;

    /* renamed from: j */
    private final MediaType f37356j;

    /* renamed from: k */
    private final MediaType f37357k;

    /* renamed from: l */
    private final List<C7585b> f37358l;

    /* renamed from: m */
    private long f37359m = -1;

    MultipartBody(ByteString byteString, MediaType xVar, List<C7585b> list) {
        this.f37355i = byteString;
        this.f37356j = xVar;
        this.f37357k = MediaType.m940a(xVar + "; boundary=" + byteString.utf8());
        this.f37358l = C7516c.m1624a(list);
    }

    /* renamed from: c */
    public MediaType m929c() {
        return this.f37356j;
    }

    /* renamed from: d */
    public String m928d() {
        return this.f37355i.utf8();
    }

    /* renamed from: e */
    public int m927e() {
        return this.f37358l.size();
    }

    /* renamed from: f */
    public List<C7585b> m926f() {
        return this.f37358l;
    }

    /* renamed from: a */
    public C7585b m934a(int i) {
        return this.f37358l.get(i);
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public MediaType mo935a() {
        return this.f37357k;
    }

    @Override // okhttp3.RequestBody
    /* renamed from: b */
    public long mo930b() throws IOException {
        long j = this.f37359m;
        if (j != -1) {
            return j;
        }
        long a = m931a((BufferedSink) null, true);
        this.f37359m = a;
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
        C7593c cVar;
        if (z) {
            dVar = new C7593c();
            cVar = dVar;
        } else {
            cVar = 0;
        }
        int size = this.f37358l.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            C7585b bVar = this.f37358l.get(i);
            C7580u uVar = bVar.f37363a;
            RequestBody acVar = bVar.f37364b;
            dVar.mo684d(f37354h);
            dVar.mo682g(this.f37355i);
            dVar.mo684d(f37353g);
            if (uVar != null) {
                int a = uVar.m1065a();
                for (int i2 = 0; i2 < a; i2++) {
                    dVar.mo690b(uVar.m1064a(i2)).mo684d(f37352f).mo690b(uVar.m1057b(i2)).mo684d(f37353g);
                }
            }
            MediaType a2 = acVar.mo935a();
            if (a2 != null) {
                dVar.mo690b("Content-Type: ").mo690b(a2.toString()).mo684d(f37353g);
            }
            long b = acVar.mo930b();
            if (b != -1) {
                dVar.mo690b("Content-Length: ").mo674o(b).mo684d(f37353g);
            } else if (z) {
                cVar.m753y();
                return -1L;
            }
            dVar.mo684d(f37353g);
            if (z) {
                j += b;
            } else {
                acVar.mo932a(dVar);
            }
            dVar.mo684d(f37353g);
        }
        dVar.mo684d(f37354h);
        dVar.mo682g(this.f37355i);
        dVar.mo684d(f37354h);
        dVar.mo684d(f37353g);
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
    public static final class C7585b {
        @Nullable

        /* renamed from: a */
        final C7580u f37363a;

        /* renamed from: b */
        final RequestBody f37364b;

        /* renamed from: a */
        public static C7585b m915a(RequestBody acVar) {
            return m914a((C7580u) null, acVar);
        }

        /* renamed from: a */
        public static C7585b m914a(@Nullable C7580u uVar, RequestBody acVar) {
            if (acVar == null) {
                throw new NullPointerException("body == null");
            } else if (uVar != null && uVar.m1063a(HttpHeaders.HEAD_KEY_CONTENT_TYPE) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            } else if (uVar == null || uVar.m1063a(HttpHeaders.HEAD_KEY_CONTENT_LENGTH) == null) {
                return new C7585b(uVar, acVar);
            } else {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
        }

        /* renamed from: a */
        public static C7585b m917a(String str, String str2) {
            return m916a(str, null, RequestBody.m1861a((MediaType) null, str2));
        }

        /* renamed from: a */
        public static C7585b m916a(String str, @Nullable String str2, RequestBody acVar) {
            if (str != null) {
                StringBuilder sb = new StringBuilder("form-data; name=");
                MultipartBody.m933a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    MultipartBody.m933a(sb, str2);
                }
                return m914a(C7580u.m1060a(HttpHeaders.HEAD_KEY_CONTENT_DISPOSITION, sb.toString()), acVar);
            }
            throw new NullPointerException("name == null");
        }

        private C7585b(@Nullable C7580u uVar, RequestBody acVar) {
            this.f37363a = uVar;
            this.f37364b = acVar;
        }

        @Nullable
        /* renamed from: a */
        public C7580u m918a() {
            return this.f37363a;
        }

        /* renamed from: b */
        public RequestBody m913b() {
            return this.f37364b;
        }
    }

    /* compiled from: MultipartBody.java */
    /* renamed from: okhttp3.y$a */
    /* loaded from: classes2.dex */
    public static final class C7584a {

        /* renamed from: a */
        private final ByteString f37360a;

        /* renamed from: b */
        private MediaType f37361b;

        /* renamed from: c */
        private final List<C7585b> f37362c;

        public C7584a() {
            this(UUID.randomUUID().toString());
        }

        public C7584a(String str) {
            this.f37361b = MultipartBody.f37347a;
            this.f37362c = new ArrayList();
            this.f37360a = ByteString.encodeUtf8(str);
        }

        /* renamed from: a */
        public C7584a m920a(MediaType xVar) {
            if (xVar == null) {
                throw new NullPointerException("type == null");
            } else if (xVar.m941a().equals("multipart")) {
                this.f37361b = xVar;
                return this;
            } else {
                throw new IllegalArgumentException("multipart != " + xVar);
            }
        }

        /* renamed from: a */
        public C7584a m922a(RequestBody acVar) {
            return m919a(C7585b.m915a(acVar));
        }

        /* renamed from: a */
        public C7584a m921a(@Nullable C7580u uVar, RequestBody acVar) {
            return m919a(C7585b.m914a(uVar, acVar));
        }

        /* renamed from: a */
        public C7584a m924a(String str, String str2) {
            return m919a(C7585b.m917a(str, str2));
        }

        /* renamed from: a */
        public C7584a m923a(String str, @Nullable String str2, RequestBody acVar) {
            return m919a(C7585b.m916a(str, str2, acVar));
        }

        /* renamed from: a */
        public C7584a m919a(C7585b bVar) {
            if (bVar != null) {
                this.f37362c.add(bVar);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        /* renamed from: a */
        public MultipartBody m925a() {
            if (!this.f37362c.isEmpty()) {
                return new MultipartBody(this.f37360a, this.f37361b, this.f37362c);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
    }
}
