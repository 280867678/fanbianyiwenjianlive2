package e.t.a.g.l;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;
import okio.BufferedSink;
import okio.GzipSink;
import okio.Okio;

/* compiled from: GzipHeaderInterceptor.java */
/* loaded from: classes2.dex */
public class c implements Interceptor {

    /* compiled from: GzipHeaderInterceptor.java */
    /* loaded from: classes2.dex */
    public class a extends RequestBody {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ RequestBody f11866a;

        public a(c cVar, RequestBody requestBody) {
            this.f11866a = requestBody;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return -1L;
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return this.f11866a.contentType();
        }

        @Override // okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink) throws IOException {
            BufferedSink buffer = Okio.buffer(new GzipSink(bufferedSink));
            this.f11866a.writeTo(buffer);
            buffer.close();
        }
    }

    /* compiled from: GzipHeaderInterceptor.java */
    /* loaded from: classes2.dex */
    public class b extends RequestBody {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ RequestBody f11867a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Buffer f11868b;

        public b(c cVar, RequestBody requestBody, Buffer buffer) {
            this.f11867a = requestBody;
            this.f11868b = buffer;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return this.f11868b.size();
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return this.f11867a.contentType();
        }

        @Override // okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink) throws IOException {
            bufferedSink.write(this.f11868b.snapshot());
        }
    }

    public final RequestBody a(RequestBody requestBody) {
        return new a(this, requestBody);
    }

    public final RequestBody b(RequestBody requestBody) throws IOException {
        Buffer buffer = new Buffer();
        requestBody.writeTo(buffer);
        return new b(this, requestBody, buffer);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (request.body() == null || request.header("Content-Encoding") != null) {
            return chain.proceed(request);
        }
        return chain.proceed(request.newBuilder().header("Content-Encoding", "gzip").method(request.method(), b(a(request.body()))).build());
    }
}
