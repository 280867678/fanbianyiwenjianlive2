package com.seven.movie.commonres.image;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.model.GlideUrl;
import com.jess.arms.http.OkHttpUrlLoader.Factory;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient.Builder;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

public class HGlideProgressSupport {

    public interface ProgressListener {
        void onDownloadFinish();

        void onDownloadStart(boolean z);

        void onProgress(int i);
    }

    private interface ResponseProgressListener {
        void update(HttpUrl httpUrl, long j, long j2);
    }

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

        public void update(HttpUrl httpUrl, long j, long j2) {
            httpUrl = getRawKey(httpUrl.toString());
            ProgressListener progressListener = (ProgressListener) LISTENERS.get(httpUrl);
            if (progressListener != null) {
                Integer num = (Integer) PROGRESSES.get(httpUrl);
                if (num == null) {
                    if (j2 != -1) {
                        if (j2 != 0) {
                            progressListener.onDownloadStart(true);
                        }
                    }
                    progressListener.onDownloadStart(0);
                    forget(httpUrl);
                    return;
                }
                if (j2 <= j) {
                    progressListener.onDownloadFinish();
                    forget(httpUrl);
                    return;
                }
                j = (int) ((((float) j) / ((float) j2)) * 100.0f);
                if (num == null || j != num.intValue()) {
                    PROGRESSES.put(httpUrl, Integer.valueOf(j));
                    progressListener.onProgress(j);
                }
            }
        }
    }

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

        public MediaType contentType() {
            return this.mResponseBody.contentType();
        }

        public long contentLength() {
            return this.mResponseBody.contentLength();
        }

        public BufferedSource source() {
            if (this.mBufferedSource == null) {
                this.mBufferedSource = Okio.buffer(source(this.mResponseBody.source()));
            }
            return this.mBufferedSource;
        }

        private Source source(Source source) {
            return new ForwardingSource(source) {
                public long read(Buffer buffer, long j) throws IOException {
                    buffer = super.read(buffer, j);
                    long contentLength = OkHttpProgressResponseBody.this.mResponseBody.contentLength();
                    if (buffer == -1) {
                        OkHttpProgressResponseBody.this.mTotalBytesRead = contentLength;
                    } else {
                        OkHttpProgressResponseBody okHttpProgressResponseBody = OkHttpProgressResponseBody.this;
                        okHttpProgressResponseBody.mTotalBytesRead = okHttpProgressResponseBody.mTotalBytesRead + buffer;
                    }
                    OkHttpProgressResponseBody.this.mProgressListener.update(OkHttpProgressResponseBody.this.mUrl, OkHttpProgressResponseBody.this.mTotalBytesRead, contentLength);
                    return buffer;
                }
            };
        }
    }

    private static Interceptor createInterceptor(final ResponseProgressListener responseProgressListener) {
        return new Interceptor() {
            public Response intercept(Chain chain) throws IOException {
                Request request = chain.request();
                chain = chain.proceed(request);
                return request.url().toString().contains("#progress") ? chain.newBuilder().body(new OkHttpProgressResponseBody(request.url(), chain.body(), responseProgressListener)).build() : chain;
            }
        };
    }

    public static void init(Glide glide, OkHttpClient okHttpClient) {
        if (okHttpClient != null) {
            okHttpClient = okHttpClient.newBuilder();
        } else {
            okHttpClient = new Builder();
        }
        okHttpClient.addNetworkInterceptor(createInterceptor(new DispatchingProgressListener()));
        glide.getRegistry().replace(GlideUrl.class, InputStream.class, new Factory(okHttpClient.build()));
    }

    public static void forget(String str) {
        DispatchingProgressListener.forget(str);
    }

    public static void expect(String str, ProgressListener progressListener) {
        DispatchingProgressListener.expect(str, progressListener);
    }
}
