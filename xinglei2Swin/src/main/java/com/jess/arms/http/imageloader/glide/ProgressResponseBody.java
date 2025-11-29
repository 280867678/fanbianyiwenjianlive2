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

public class ProgressResponseBody extends ResponseBody {
    private static final String TAG = "XGlide";
    private BufferedSource bufferedSource;
    private ProgressListener listener;
    private ResponseBody responseBody;

    private class ProgressSource extends ForwardingSource {
        int currentProgress;
        private boolean isFirstRead = true;
        long totalBytesRead = null;

        ProgressSource(Source source) {
            super(source);
        }

        public long read(Buffer buffer, long j) throws IOException {
            buffer = super.read(buffer, j);
            long contentLength = ProgressResponseBody.this.responseBody.contentLength();
            if (buffer == -1) {
                this.totalBytesRead = contentLength;
            } else {
                this.totalBytesRead += buffer;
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
                ProgressListener access$100 = ProgressResponseBody.this.listener;
                if (contentLength <= 0) {
                    z = false;
                }
                access$100.onProgress(i, z);
            }
            if (ProgressResponseBody.this.listener != null && this.totalBytesRead == contentLength) {
                ProgressResponseBody.this.listener = null;
            }
            this.currentProgress = i;
            return buffer;
        }
    }

    public ProgressResponseBody(String str, ResponseBody responseBody) {
        this.responseBody = responseBody;
        this.listener = (ProgressListener) ProgressInterceptor.LISTENER_MAP.get(str);
    }

    @Nullable
    public MediaType contentType() {
        return this.responseBody.contentType();
    }

    public long contentLength() {
        return this.responseBody.contentLength();
    }

    public BufferedSource source() {
        if (this.bufferedSource == null) {
            this.bufferedSource = Okio.buffer(new ProgressSource(this.responseBody.source()));
        }
        return this.bufferedSource;
    }
}
