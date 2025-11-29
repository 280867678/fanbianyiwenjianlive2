package com.jess.arms.http.imageloader.glide;

import androidx.annotation.Nullable;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* loaded from: classes7.dex */
public class ProgressResponseBody extends ResponseBody {
    private static final String TAG = "XGlide";
    private BufferedSource bufferedSource;
    private ProgressListener listener;
    private ResponseBody responseBody;

    public ProgressResponseBody(String str, ResponseBody responseBody) {
        this.responseBody = responseBody;
        this.listener = ProgressInterceptor.LISTENER_MAP.get(str);
    }

    @Override // okhttp3.ResponseBody
    @Nullable
    public MediaType contentType() {
        return this.responseBody.contentType();
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        return this.responseBody.contentLength();
    }

    @Override // okhttp3.ResponseBody
    public BufferedSource source() {
        if (this.bufferedSource == null) {
            this.bufferedSource = Okio.buffer(new ProgressSource(this.responseBody.source()));
        }
        return this.bufferedSource;
    }

    /* loaded from: classes7.dex */
    private class ProgressSource extends ForwardingSource {
        int currentProgress;
        long totalBytesRead = 0;
        private boolean isFirstRead = true;

        ProgressSource(Source source) {
            super(source);
        }

        @Override // okio.ForwardingSource, okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            long read = super.read(buffer, j);
            long contentLength = ProgressResponseBody.this.responseBody.contentLength();
            if (read == -1) {
                this.totalBytesRead = contentLength;
            } else {
                this.totalBytesRead += read;
            }
            boolean z = true;
            if (ProgressResponseBody.this.listener != null) {
                ProgressResponseBody.this.listener.isObtainTotalLength(contentLength > 0, this.isFirstRead);
                this.isFirstRead = false;
            }
            int i = (int) ((((float) this.totalBytesRead) * 100.0f) / ((float) contentLength));
            if (!(ProgressResponseBody.this.listener == null || i == this.currentProgress)) {
                if (i < 0) {
                    i = 0;
                }
                ProgressListener progressListener = ProgressResponseBody.this.listener;
                if (contentLength <= 0) {
                    z = false;
                }
                progressListener.onProgress(i, z);
            }
            if (ProgressResponseBody.this.listener != null && this.totalBytesRead == contentLength) {
                ProgressResponseBody.this.listener = null;
            }
            this.currentProgress = i;
            return read;
        }
    }
}
