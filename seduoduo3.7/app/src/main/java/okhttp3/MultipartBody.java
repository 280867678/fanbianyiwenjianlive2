package okhttp3;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;

/* loaded from: classes3.dex */
public final class MultipartBody extends RequestBody {

    /* renamed from: a */
    public static final MediaType f41535a = MediaType.m3232a("multipart/mixed");

    /* renamed from: b */
    public static final MediaType f41536b = MediaType.m3232a("multipart/alternative");

    /* renamed from: c */
    public static final MediaType f41537c = MediaType.m3232a("multipart/digest");

    /* renamed from: d */
    public static final MediaType f41538d = MediaType.m3232a("multipart/parallel");

    /* renamed from: e */
    public static final MediaType f41539e = MediaType.m3232a("multipart/form-data");

    /* renamed from: f */
    public static final byte[] f41540f = {58, 32};

    /* renamed from: g */
    public static final byte[] f41541g = {13, 10};

    /* renamed from: h */
    public static final byte[] f41542h = {45, 45};

    /* renamed from: i */
    public final ByteString f41543i;

    /* renamed from: j */
    public final MediaType f41544j;

    /* renamed from: k */
    public final MediaType f41545k;

    /* renamed from: l */
    public final List<Part> f41546l;

    /* renamed from: m */
    public long f41547m = -1;

    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a */
        public final ByteString f41548a;

        /* renamed from: b */
        public MediaType f41549b;

        /* renamed from: c */
        public final List<Part> f41550c;

        public Builder() {
            this(UUID.randomUUID().toString());
        }

        /* renamed from: a */
        public Builder m3222a(MediaType mediaType) {
            if (mediaType == null) {
                throw new NullPointerException("type == null");
            } else if (mediaType.m3230b().equals("multipart")) {
                this.f41549b = mediaType;
                return this;
            } else {
                throw new IllegalArgumentException("multipart != " + mediaType);
            }
        }

        public Builder(String str) {
            this.f41549b = MultipartBody.f41535a;
            this.f41550c = new ArrayList();
            this.f41548a = ByteString.m2521d(str);
        }

        /* renamed from: a */
        public Builder m3223a(Headers headers, RequestBody requestBody) {
            return m3221a(Part.m3218a(headers, requestBody));
        }

        /* renamed from: a */
        public Builder m3225a(String str, String str2) {
            return m3221a(Part.m3220a(str, str2));
        }

        /* renamed from: a */
        public Builder m3224a(String str, String str2, RequestBody requestBody) {
            return m3221a(Part.m3219a(str, str2, requestBody));
        }

        /* renamed from: a */
        public Builder m3221a(Part part) {
            if (part != null) {
                this.f41550c.add(part);
                return this;
            }
            throw new NullPointerException("part == null");
        }

        /* renamed from: a */
        public MultipartBody m3226a() {
            if (!this.f41550c.isEmpty()) {
                return new MultipartBody(this.f41548a, this.f41549b, this.f41550c);
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
    }

    public MultipartBody(ByteString byteString, MediaType mediaType, List<Part> list) {
        this.f41543i = byteString;
        this.f41544j = mediaType;
        this.f41545k = MediaType.m3232a(mediaType + "; boundary=" + byteString.mo2432p());
        this.f41546l = Util.m3055a(list);
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public long mo189a() throws IOException {
        long j = this.f41547m;
        if (j != -1) {
            return j;
        }
        long a = m3227a((BufferedSink) null, true);
        this.f41547m = a;
        return a;
    }

    @Override // okhttp3.RequestBody
    /* renamed from: b */
    public MediaType mo187b() {
        return this.f41545k;
    }

    @Override // okhttp3.RequestBody
    /* renamed from: a */
    public void mo188a(BufferedSink bufferedSink) throws IOException {
        m3227a(bufferedSink, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final long m3227a(BufferedSink bufferedSink, boolean z) throws IOException {
        Buffer buffer;
        if (z) {
            bufferedSink = new Buffer();
            buffer = bufferedSink;
        } else {
            buffer = 0;
        }
        int size = this.f41546l.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            Part part = this.f41546l.get(i);
            Headers headers = part.f41551a;
            RequestBody requestBody = part.f41552b;
            bufferedSink.write(f41542h);
            bufferedSink.mo2485a(this.f41543i);
            bufferedSink.write(f41541g);
            if (headers != null) {
                int b = headers.m3300b();
                for (int i2 = 0; i2 < b; i2++) {
                    bufferedSink.mo2482b(headers.m3305a(i2)).write(f41540f).mo2482b(headers.m3299b(i2)).write(f41541g);
                }
            }
            MediaType b2 = requestBody.mo187b();
            if (b2 != null) {
                bufferedSink.mo2482b("Content-Type: ").mo2482b(b2.toString()).write(f41541g);
            }
            long a = requestBody.mo189a();
            if (a != -1) {
                bufferedSink.mo2482b("Content-Length: ").mo2481d(a).write(f41541g);
            } else if (z) {
                buffer.m2553a();
                return -1L;
            }
            bufferedSink.write(f41541g);
            if (z) {
                j += a;
            } else {
                requestBody.mo188a(bufferedSink);
            }
            bufferedSink.write(f41541g);
        }
        bufferedSink.write(f41542h);
        bufferedSink.mo2485a(this.f41543i);
        bufferedSink.write(f41542h);
        bufferedSink.write(f41541g);
        if (!z) {
            return j;
        }
        long size2 = j + buffer.size();
        buffer.m2553a();
        return size2;
    }

    /* loaded from: classes3.dex */
    public static final class Part {

        /* renamed from: a */
        public final Headers f41551a;

        /* renamed from: b */
        public final RequestBody f41552b;

        public Part(Headers headers, RequestBody requestBody) {
            this.f41551a = headers;
            this.f41552b = requestBody;
        }

        /* renamed from: a */
        public static Part m3218a(Headers headers, RequestBody requestBody) {
            if (requestBody == null) {
                throw new NullPointerException("body == null");
            } else if (headers != null && headers.m3298b("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            } else if (headers == null || headers.m3298b("Content-Length") == null) {
                return new Part(headers, requestBody);
            } else {
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }
        }

        /* renamed from: a */
        public static Part m3220a(String str, String str2) {
            return m3219a(str, null, RequestBody.m3144a((MediaType) null, str2));
        }

        /* renamed from: a */
        public static Part m3219a(String str, String str2, RequestBody requestBody) {
            if (str != null) {
                StringBuilder sb = new StringBuilder("form-data; name=");
                MultipartBody.m3228a(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    MultipartBody.m3228a(sb, str2);
                }
                return m3218a(new Headers.Builder().m3289c("Content-Disposition", sb.toString()).m3296a(), requestBody);
            }
            throw new NullPointerException("name == null");
        }
    }

    /* renamed from: a */
    public static void m3228a(StringBuilder sb, String str) {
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
    }
}
