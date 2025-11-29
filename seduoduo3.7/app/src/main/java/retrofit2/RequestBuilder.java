package retrofit2;

import java.io.IOException;
import java.util.regex.Pattern;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;

/* loaded from: classes3.dex */
public final class RequestBuilder {

    /* renamed from: a */
    public static final char[] f44543a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b */
    public static final Pattern f44544b = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: c */
    public final String f44545c;

    /* renamed from: d */
    public final HttpUrl f44546d;

    /* renamed from: e */
    public String f44547e;

    /* renamed from: f */
    public HttpUrl.Builder f44548f;

    /* renamed from: g */
    public final Request.Builder f44549g = new Request.Builder();

    /* renamed from: h */
    public final Headers.Builder f44550h;

    /* renamed from: i */
    public MediaType f44551i;

    /* renamed from: j */
    public final boolean f44552j;

    /* renamed from: k */
    public MultipartBody.Builder f44553k;

    /* renamed from: l */
    public FormBody.Builder f44554l;

    /* renamed from: m */
    public RequestBody f44555m;

    /* loaded from: classes3.dex */
    private static class ContentTypeOverridingRequestBody extends RequestBody {

        /* renamed from: a */
        public final RequestBody f44556a;

        /* renamed from: b */
        public final MediaType f44557b;

        public ContentTypeOverridingRequestBody(RequestBody requestBody, MediaType mediaType) {
            this.f44556a = requestBody;
            this.f44557b = mediaType;
        }

        @Override // okhttp3.RequestBody
        /* renamed from: a */
        public long mo189a() throws IOException {
            return this.f44556a.mo189a();
        }

        @Override // okhttp3.RequestBody
        /* renamed from: b */
        public MediaType mo187b() {
            return this.f44557b;
        }

        @Override // okhttp3.RequestBody
        /* renamed from: a */
        public void mo188a(BufferedSink bufferedSink) throws IOException {
            this.f44556a.mo188a(bufferedSink);
        }
    }

    public RequestBuilder(String str, HttpUrl httpUrl, String str2, Headers headers, MediaType mediaType, boolean z, boolean z2, boolean z3) {
        this.f44545c = str;
        this.f44546d = httpUrl;
        this.f44547e = str2;
        this.f44551i = mediaType;
        this.f44552j = z;
        if (headers != null) {
            this.f44550h = headers.m3306a();
        } else {
            this.f44550h = new Headers.Builder();
        }
        if (z2) {
            this.f44554l = new FormBody.Builder();
        } else if (z3) {
            this.f44553k = new MultipartBody.Builder();
            this.f44553k.m3222a(MultipartBody.f41539e);
        }
    }

    /* renamed from: a */
    public void m200a(Object obj) {
        this.f44547e = obj.toString();
    }

    /* renamed from: b */
    public void m191b(String str, String str2, boolean z) {
        if (this.f44547e != null) {
            String a = m197a(str2, z);
            String str3 = this.f44547e;
            String replace = str3.replace("{" + str + "}", a);
            if (!f44544b.matcher(replace).matches()) {
                this.f44547e = replace;
                return;
            }
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
        throw new AssertionError();
    }

    /* renamed from: c */
    public void m190c(String str, String str2, boolean z) {
        String str3 = this.f44547e;
        if (str3 != null) {
            this.f44548f = this.f44546d.m3271c(str3);
            if (this.f44548f != null) {
                this.f44547e = null;
            } else {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f44546d + ", Relative: " + this.f44547e);
            }
        }
        if (z) {
            this.f44548f.m3250a(str, str2);
        } else {
            this.f44548f.m3245b(str, str2);
        }
    }

    /* renamed from: a */
    public void m199a(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                this.f44551i = MediaType.m3232a(str2);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Malformed content type: " + str2, e);
            }
        } else {
            this.f44550h.m3294a(str, str2);
        }
    }

    /* renamed from: a */
    public void m196a(Headers headers) {
        this.f44550h.m3293a(headers);
    }

    /* renamed from: a */
    public static String m197a(String str, boolean z) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt < 32 || codePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt) != -1 || (!z && (codePointAt == 47 || codePointAt == 37))) {
                Buffer buffer = new Buffer();
                buffer.m2548a(str, 0, i);
                m192a(buffer, str, i, length, z);
                return buffer.mo2458v();
            }
            i += Character.charCount(codePointAt);
        }
        return str;
    }

    /* renamed from: a */
    public static void m192a(Buffer buffer, String str, int i, int i2, boolean z) {
        Buffer buffer2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || !(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                if (codePointAt < 32 || codePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt) != -1 || (!z && (codePointAt == 47 || codePointAt == 37))) {
                    if (buffer2 == null) {
                        buffer2 = new Buffer();
                    }
                    buffer2.m2537d(codePointAt);
                    while (!buffer2.mo2461s()) {
                        int readByte = buffer2.readByte() & 255;
                        buffer.writeByte(37);
                        buffer.writeByte((int) f44543a[(readByte >> 4) & 15]);
                        buffer.writeByte((int) f44543a[readByte & 15]);
                    }
                } else {
                    buffer.m2537d(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* renamed from: a */
    public void m198a(String str, String str2, boolean z) {
        if (z) {
            this.f44554l.m3314b(str, str2);
        } else {
            this.f44554l.m3315a(str, str2);
        }
    }

    /* renamed from: a */
    public void m195a(Headers headers, RequestBody requestBody) {
        this.f44553k.m3223a(headers, requestBody);
    }

    /* renamed from: a */
    public void m194a(MultipartBody.Part part) {
        this.f44553k.m3221a(part);
    }

    /* renamed from: a */
    public void m193a(RequestBody requestBody) {
        this.f44555m = requestBody;
    }

    /* renamed from: a */
    public <T> void m201a(Class<T> cls, T t) {
        this.f44549g.m3154a((Class<? super Class<T>>) cls, (Class<T>) t);
    }

    /* renamed from: a */
    public Request.Builder m202a() {
        HttpUrl httpUrl;
        HttpUrl.Builder builder = this.f44548f;
        if (builder != null) {
            httpUrl = builder.m3255a();
        } else {
            httpUrl = this.f44546d.m3265f(this.f44547e);
            if (httpUrl == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f44546d + ", Relative: " + this.f44547e);
            }
        }
        ContentTypeOverridingRequestBody contentTypeOverridingRequestBody = this.f44555m;
        if (contentTypeOverridingRequestBody == null) {
            FormBody.Builder builder2 = this.f44554l;
            if (builder2 != null) {
                contentTypeOverridingRequestBody = builder2.m3316a();
            } else {
                MultipartBody.Builder builder3 = this.f44553k;
                if (builder3 != null) {
                    contentTypeOverridingRequestBody = builder3.m3226a();
                } else if (this.f44552j) {
                    contentTypeOverridingRequestBody = RequestBody.m3142a((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = this.f44551i;
        if (mediaType != null) {
            if (contentTypeOverridingRequestBody != null) {
                contentTypeOverridingRequestBody = new ContentTypeOverridingRequestBody(contentTypeOverridingRequestBody, mediaType);
            } else {
                this.f44550h.m3294a("Content-Type", mediaType.toString());
            }
        }
        return this.f44549g.m3148a(httpUrl).m3149a(this.f44550h.m3296a()).m3151a(this.f44545c, contentTypeOverridingRequestBody);
    }
}
