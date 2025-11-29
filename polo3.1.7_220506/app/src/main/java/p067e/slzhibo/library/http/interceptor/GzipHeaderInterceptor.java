package p067e.slzhibo.library.http.interceptor;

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

/* renamed from: e.t.a.g.l.c */
/* loaded from: classes2.dex */
public class GzipHeaderInterceptor implements Interceptor {

    /* compiled from: GzipHeaderInterceptor.java */
    /* renamed from: e.t.a.g.l.c$a */
    /* loaded from: classes2.dex */
    public class C4846a extends RequestBody {

        /* renamed from: a */
        public final /* synthetic */ RequestBody f17658a;

        public C4846a(GzipHeaderInterceptor cVar, RequestBody requestBody) {
            this.f17658a = requestBody;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return -1L;
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return this.f17658a.contentType();
        }

        @Override // okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink) throws IOException {
            BufferedSink buffer = Okio.buffer(new GzipSink(bufferedSink));
            this.f17658a.writeTo(buffer);
            buffer.close();
        }
    }

    /* compiled from: GzipHeaderInterceptor.java */
    /* renamed from: e.t.a.g.l.c$b */
    /* loaded from: classes2.dex */
    public class C4847b extends RequestBody {

        /* renamed from: a */
        public final /* synthetic */ RequestBody f17659a;

        /* renamed from: b */
        public final /* synthetic */ Buffer f17660b;

        public C4847b(GzipHeaderInterceptor cVar, RequestBody requestBody, Buffer buffer) {
            this.f17659a = requestBody;
            this.f17660b = buffer;
        }

        @Override // okhttp3.RequestBody
        public long contentLength() {
            return this.f17660b.size();
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return this.f17659a.contentType();
        }

        @Override // okhttp3.RequestBody
        public void writeTo(BufferedSink bufferedSink) throws IOException {
            bufferedSink.write(this.f17660b.snapshot());
        }
    }

    /* renamed from: a */
    public final RequestBody m4316a(RequestBody requestBody) {
        return new C4846a(this, requestBody);
    }

    /* renamed from: b */
    public final RequestBody m4315b(RequestBody requestBody) throws IOException {
        Buffer buffer = new Buffer();
        requestBody.writeTo(buffer);
        return new C4847b(this, requestBody, buffer);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (request.body() == null || request.header("Content-Encoding") != null) {
            return chain.proceed(request);
        }
        return chain.proceed(request.newBuilder().header("Content-Encoding", "gzip").method(request.method(), m4315b(m4316a(request.body()))).build());
    }
}
