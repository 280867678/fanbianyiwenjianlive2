package p054c;

import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import p054c.p055a.Util;
import p462d.Buffer;
import p462d.BufferedSink;
import p462d.ByteString;

/* renamed from: c.w */
/* loaded from: classes.dex */
public final class MultipartBody extends RequestBody {

    /* renamed from: a */
    public static final MediaType f5097a = MediaType.m20969a("multipart/mixed");

    /* renamed from: b */
    public static final MediaType f5098b = MediaType.m20969a("multipart/alternative");

    /* renamed from: c */
    public static final MediaType f5099c = MediaType.m20969a("multipart/digest");

    /* renamed from: d */
    public static final MediaType f5100d = MediaType.m20969a("multipart/parallel");

    /* renamed from: e */
    public static final MediaType f5101e = MediaType.m20969a(HttpConstants.ContentType.MULTIPART_FORM_DATA);

    /* renamed from: f */
    private static final byte[] f5102f = {58, 32};

    /* renamed from: g */
    private static final byte[] f5103g = {13, 10};

    /* renamed from: h */
    private static final byte[] f5104h = {45, 45};

    /* renamed from: i */
    private final ByteString f5105i;

    /* renamed from: j */
    private final MediaType f5106j;

    /* renamed from: k */
    private final MediaType f5107k;

    /* renamed from: l */
    private final List<C0897b> f5108l;

    /* renamed from: m */
    private long f5109m = -1;

    MultipartBody(ByteString fVar, MediaType vVar, List<C0897b> list) {
        this.f5105i = fVar;
        this.f5106j = vVar;
        this.f5107k = MediaType.m20969a(vVar + "; boundary=" + fVar.mo199a());
        this.f5108l = Util.m21467a(list);
    }

    @Override // p054c.RequestBody
    public MediaType contentType() {
        return this.f5107k;
    }

    @Override // p054c.RequestBody
    public long contentLength() throws IOException {
        long j = this.f5109m;
        if (j != -1) {
            return j;
        }
        long a = m20966a((BufferedSink) null, true);
        this.f5109m = a;
        return a;
    }

    @Override // p054c.RequestBody
    public void writeTo(BufferedSink dVar) throws IOException {
        m20966a(dVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private long m20966a(@Nullable BufferedSink dVar, boolean z) throws IOException {
        Buffer cVar;
        if (z) {
            dVar = new Buffer();
            cVar = dVar;
        } else {
            cVar = 0;
        }
        int size = this.f5108l.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            C0897b bVar = this.f5108l.get(i);
            Headers sVar = bVar.f5113a;
            RequestBody abVar = bVar.f5114b;
            dVar.mo242c(f5104h);
            dVar.mo244b(this.f5105i);
            dVar.mo242c(f5103g);
            if (sVar != null) {
                int a = sVar.m21048a();
                for (int i2 = 0; i2 < a; i2++) {
                    dVar.mo243b(sVar.m21047a(i2)).mo242c(f5102f).mo243b(sVar.m21042b(i2)).mo242c(f5103g);
                }
            }
            MediaType contentType = abVar.contentType();
            if (contentType != null) {
                dVar.mo243b("Content-Type: ").mo243b(contentType.toString()).mo242c(f5103g);
            }
            long contentLength = abVar.contentLength();
            if (contentLength != -1) {
                dVar.mo243b("Content-Length: ").mo235o(contentLength).mo242c(f5103g);
            } else if (z) {
                cVar.m280t();
                return -1L;
            }
            dVar.mo242c(f5103g);
            if (z) {
                j += contentLength;
            } else {
                abVar.writeTo(dVar);
            }
            dVar.mo242c(f5103g);
        }
        dVar.mo242c(f5104h);
        dVar.mo244b(this.f5105i);
        dVar.mo242c(f5104h);
        dVar.mo242c(f5103g);
        if (!z) {
            return j;
        }
        long a2 = j + cVar.m312a();
        cVar.m280t();
        return a2;
    }

    /* renamed from: a */
    static StringBuilder m20965a(StringBuilder sb, String str) {
        sb.append('\"');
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
        sb.append('\"');
        return sb;
    }

    /* compiled from: MultipartBody.java */
    /* renamed from: c.w$b */
    /* loaded from: classes.dex */
    public static final class C0897b {
        @Nullable

        /* renamed from: a */
        final Headers f5113a;

        /* renamed from: b */
        final RequestBody f5114b;

        /* renamed from: a */
        public static C0897b m20958a(@Nullable Headers sVar, RequestBody abVar) {
            if (abVar == null) {
                throw new NullPointerException("body == null");
            } else if (sVar != null && sVar.m21046a(HttpConstants.Header.CONTENT_TYPE) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            } else if (sVar == null || sVar.m21046a(HttpConstants.Header.CONTENT_LENGTH) == null) {
                return new C0897b(sVar, abVar);
            } else {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
        }

        /* renamed from: a */
        public static C0897b m20957a(String str, String str2) {
            return m20956a(str, null, RequestBody.create((MediaType) null, str2));
        }

        /* renamed from: a */
        public static C0897b m20956a(String str, @Nullable String str2, RequestBody abVar) {
            if (str != null) {
                StringBuilder sb = new StringBuilder("form-data; name=");
                MultipartBody.m20965a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    MultipartBody.m20965a(sb, str2);
                }
                return m20958a(Headers.m21045a(COSRequestHeaderKey.CONTENT_DISPOSITION, sb.toString()), abVar);
            }
            throw new NullPointerException("name == null");
        }

        private C0897b(@Nullable Headers sVar, RequestBody abVar) {
            this.f5113a = sVar;
            this.f5114b = abVar;
        }
    }

    /* compiled from: MultipartBody.java */
    /* renamed from: c.w$a */
    /* loaded from: classes.dex */
    public static final class C0896a {

        /* renamed from: a */
        private final ByteString f5110a;

        /* renamed from: b */
        private MediaType f5111b;

        /* renamed from: c */
        private final List<C0897b> f5112c;

        public C0896a() {
            this(UUID.randomUUID().toString());
        }

        public C0896a(String str) {
            this.f5111b = MultipartBody.f5097a;
            this.f5112c = new ArrayList();
            this.f5110a = ByteString.m274a(str);
        }

        /* renamed from: a */
        public C0896a m20962a(MediaType vVar) {
            if (vVar == null) {
                throw new NullPointerException("type == null");
            } else if (vVar.m20970a().equals("multipart")) {
                this.f5111b = vVar;
                return this;
            } else {
                throw new IllegalArgumentException("multipart != " + vVar);
            }
        }

        /* renamed from: a */
        public C0896a m20963a(@Nullable Headers sVar, RequestBody abVar) {
            return m20961a(C0897b.m20958a(sVar, abVar));
        }

        /* renamed from: a */
        public C0896a m20960a(String str, String str2) {
            return m20961a(C0897b.m20957a(str, str2));
        }

        /* renamed from: a */
        public C0896a m20959a(String str, @Nullable String str2, RequestBody abVar) {
            return m20961a(C0897b.m20956a(str, str2, abVar));
        }

        /* renamed from: a */
        public C0896a m20961a(C0897b bVar) {
            if (bVar != null) {
                this.f5112c.add(bVar);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        /* renamed from: a */
        public MultipartBody m20964a() {
            if (!this.f5112c.isEmpty()) {
                return new MultipartBody(this.f5110a, this.f5111b, this.f5112c);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
    }
}
