package com.seven.movie.commonres.image;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.model.GlideUrl;
import com.jess.arms.http.OkHttpUrlLoader;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* loaded from: classes10.dex */
public class HGlideProgressSupport {

    /* loaded from: classes10.dex */
    public interface ProgressListener {
        void onDownloadFinish();

        void onDownloadStart(boolean z);

        void onProgress(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes10.dex */
    public interface ResponseProgressListener {
        void update(HttpUrl httpUrl, long j, long j2);
    }

    private static Interceptor createInterceptor(final ResponseProgressListener responseProgressListener) {
        return new Interceptor() { // from class: com.seven.movie.commonres.image.HGlideProgressSupport.1
            @Override // okhttp3.Interceptor
            public Response intercept(Interceptor.Chain chain) throws IOException {
                Request request = chain.request();
                Response proceed = chain.proceed(request);
                return request.url().toString().contains("#progress") ? proceed.newBuilder().body(new OkHttpProgressResponseBody(request.url(), proceed.body(), ResponseProgressListener.this)).build() : proceed;
            }
        };
    }

    public static void init(Glide glide, OkHttpClient okHttpClient) {
        OkHttpClient.Builder builder;
        if (okHttpClient != null) {
            builder = okHttpClient.newBuilder();
        } else {
            builder = new OkHttpClient.Builder();
        }
        builder.addNetworkInterceptor(createInterceptor(new DispatchingProgressListener()));
        glide.getRegistry().replace(GlideUrl.class, InputStream.class, new OkHttpUrlLoader.Factory(builder.build()));
    }

    public static void forget(String str) {
        DispatchingProgressListener.forget(str);
    }

    public static void expect(String str, ProgressListener progressListener) {
        DispatchingProgressListener.expect(str, progressListener);
    }

    /* loaded from: classes10.dex */
    private static class DispatchingProgressListener implements ResponseProgressListener {
        private static final Map<String, ProgressListener> LISTENERS = new HashMap();
        private static final Map<String, Integer> PROGRESSES = new HashMap();
        private static final String URL_QUERY_PARAM_START = "\\?";

        private static String getRawKey(String str) {
            return str;
        }

        private DispatchingProgressListener() {
        }

        static void forget(String str) {
            LISTENERS.remove(getRawKey(str));
            PROGRESSES.remove(getRawKey(str));
        }

        static void expect(String str, ProgressListener progressListener) {
            LISTENERS.put(getRawKey(str), progressListener);
        }

        @Override // com.seven.movie.commonres.image.HGlideProgressSupport.ResponseProgressListener
        public void update(HttpUrl httpUrl, long j, long j2) {
            String rawKey = getRawKey(httpUrl.toString());
            ProgressListener progressListener = LISTENERS.get(rawKey);
            if (progressListener != null) {
                Integer num = PROGRESSES.get(rawKey);
                if (num == null) {
                    if (j2 == -1 || j2 == 0) {
                        progressListener.onDownloadStart(false);
                        forget(rawKey);
                        return;
                    }
                    progressListener.onDownloadStart(true);
                }
                if (j2 <= j) {
                    progressListener.onDownloadFinish();
                    forget(rawKey);
                    return;
                }
                int i = (int) ((((float) j) / ((float) j2)) * 100.0f);
                if (num == null || i != num.intValue()) {
                    PROGRESSES.put(rawKey, Integer.valueOf(i));
                    progressListener.onProgress(i);
                }
            }
        }
    }

    /* loaded from: classes10.dex */
    private static class OkHttpProgressResponseBody extends ResponseBody {
        private BufferedSource mBufferedSource;
        private final ResponseProgressListener mProgressListener;
        private final ResponseBody mResponseBody;
        private long mTotalBytesRead = 0;
        private final HttpUrl mUrl;

        OkHttpProgressResponseBody(HttpUrl httpUrl, ResponseBody responseBody, ResponseProgressListener responseProgressListener) {
            this.mUrl = httpUrl;
            this.mResponseBody = responseBody;
            this.mProgressListener = responseProgressListener;
        }

        @Override // okhttp3.ResponseBody
        public MediaType contentType() {
            return this.mResponseBody.contentType();
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.mResponseBody.contentLength();
        }

        @Override // okhttp3.ResponseBody
        public BufferedSource source() {
            if (this.mBufferedSource == null) {
                this.mBufferedSource = Okio.buffer(source(this.mResponseBody.source()));
            }
            return this.mBufferedSource;
        }

        private Source source(Source source) {
            return new ForwardingSource(source) { // from class: com.seven.movie.commonres.image.HGlideProgressSupport.OkHttpProgressResponseBody.1
                @Override // okio.ForwardingSource, okio.Source
                public long read(Buffer buffer, long j) throws IOException {
                    long read = super.read(buffer, j);
                    long contentLength = OkHttpProgressResponseBody.this.mResponseBody.contentLength();
                    if (read == -1) {
                        OkHttpProgressResponseBody.this.mTotalBytesRead = contentLength;
                    } else {
                        OkHttpProgressResponseBody.this.mTotalBytesRead += read;
                    }
                    OkHttpProgressResponseBody.this.mProgressListener.update(OkHttpProgressResponseBody.this.mUrl, OkHttpProgressResponseBody.this.mTotalBytesRead, contentLength);
                    return read;
                }
            };
        }
    }
}
