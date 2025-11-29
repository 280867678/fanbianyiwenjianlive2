package com.github.piasy.biv.loader.glide;

import com.github.piasy.biv.loader.glide.GlideProgressSupport.ResponseProgressListener;
import java.io.IOException;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

class GlideProgressSupport$OkHttpProgressResponseBody extends ResponseBody {
    private BufferedSource mBufferedSource;
    private final ResponseProgressListener mProgressListener;
    private final ResponseBody mResponseBody;
    private final HttpUrl mUrl;

    GlideProgressSupport$OkHttpProgressResponseBody(HttpUrl httpUrl, ResponseBody responseBody, ResponseProgressListener responseProgressListener) {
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
            private long mTotalBytesRead = null;

            public long read(Buffer buffer, long j) throws IOException {
                buffer = super.read(buffer, j);
                long contentLength = GlideProgressSupport$OkHttpProgressResponseBody.this.mResponseBody.contentLength();
                if (buffer == -1) {
                    this.mTotalBytesRead = contentLength;
                } else {
                    this.mTotalBytesRead += buffer;
                }
                GlideProgressSupport$OkHttpProgressResponseBody.this.mProgressListener.update(GlideProgressSupport$OkHttpProgressResponseBody.this.mUrl, this.mTotalBytesRead, contentLength);
                return buffer;
            }
        };
    }
}
