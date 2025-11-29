package me.jessyan.progressmanager.body;

import android.os.Handler;
import android.os.SystemClock;
import java.io.IOException;
import java.util.List;
import me.jessyan.progressmanager.ProgressListener;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

/* loaded from: classes12.dex */
public class ProgressRequestBody extends RequestBody {
    private BufferedSink mBufferedSink;
    protected final RequestBody mDelegate;
    protected Handler mHandler;
    protected final ProgressListener[] mListeners;
    protected final ProgressInfo mProgressInfo = new ProgressInfo(System.currentTimeMillis());
    protected int mRefreshTime;

    public ProgressRequestBody(Handler handler, RequestBody requestBody, List<ProgressListener> list, int i) {
        this.mDelegate = requestBody;
        this.mListeners = (ProgressListener[]) list.toArray(new ProgressListener[list.size()]);
        this.mHandler = handler;
        this.mRefreshTime = i;
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.mDelegate.contentType();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        try {
            return this.mDelegate.contentLength();
        } catch (IOException e) {
            e.printStackTrace();
            return -1L;
        }
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink bufferedSink) throws IOException {
        if (this.mBufferedSink == null) {
            this.mBufferedSink = Okio.buffer(new CountingSink(bufferedSink));
        }
        try {
            this.mDelegate.writeTo(this.mBufferedSink);
            this.mBufferedSink.flush();
        } catch (IOException e) {
            e.printStackTrace();
            int i = 0;
            while (true) {
                ProgressListener[] progressListenerArr = this.mListeners;
                if (i >= progressListenerArr.length) {
                    break;
                }
                progressListenerArr[i].onError(this.mProgressInfo.getId(), e);
                i++;
            }
            throw e;
        }
    }

    /* loaded from: classes12.dex */
    protected final class CountingSink extends ForwardingSink {
        private long totalBytesRead = 0;
        private long lastRefreshTime = 0;
        private long tempSize = 0;

        public CountingSink(Sink sink) {
            super(sink);
        }

        @Override // okio.ForwardingSink, okio.Sink
        public void write(Buffer buffer, long j) throws IOException {
            int i = 0;
            try {
                super.write(buffer, j);
                if (ProgressRequestBody.this.mProgressInfo.getContentLength() == 0) {
                    ProgressRequestBody progressRequestBody = ProgressRequestBody.this;
                    progressRequestBody.mProgressInfo.setContentLength(progressRequestBody.contentLength());
                }
                this.totalBytesRead += j;
                this.tempSize += j;
                if (ProgressRequestBody.this.mListeners != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    ProgressRequestBody progressRequestBody2 = ProgressRequestBody.this;
                    if (elapsedRealtime - this.lastRefreshTime >= progressRequestBody2.mRefreshTime || this.totalBytesRead == progressRequestBody2.mProgressInfo.getContentLength()) {
                        final long j2 = this.tempSize;
                        final long j3 = this.totalBytesRead;
                        final long j4 = elapsedRealtime - this.lastRefreshTime;
                        int i2 = 0;
                        while (true) {
                            ProgressRequestBody progressRequestBody3 = ProgressRequestBody.this;
                            ProgressListener[] progressListenerArr = progressRequestBody3.mListeners;
                            if (i2 < progressListenerArr.length) {
                                final ProgressListener progressListener = progressListenerArr[i2];
                                progressRequestBody3.mHandler.post(new Runnable() { // from class: me.jessyan.progressmanager.body.ProgressRequestBody.CountingSink.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        ProgressRequestBody.this.mProgressInfo.setEachBytes(j2);
                                        ProgressRequestBody.this.mProgressInfo.setCurrentbytes(j3);
                                        ProgressRequestBody.this.mProgressInfo.setIntervalTime(j4);
                                        ProgressInfo progressInfo = ProgressRequestBody.this.mProgressInfo;
                                        progressInfo.setFinish(j3 == progressInfo.getContentLength());
                                        progressListener.onProgress(ProgressRequestBody.this.mProgressInfo);
                                    }
                                });
                                i2++;
                                j2 = j2;
                            } else {
                                this.lastRefreshTime = elapsedRealtime;
                                this.tempSize = 0L;
                                return;
                            }
                        }
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
                while (true) {
                    ProgressRequestBody progressRequestBody4 = ProgressRequestBody.this;
                    ProgressListener[] progressListenerArr2 = progressRequestBody4.mListeners;
                    if (i >= progressListenerArr2.length) {
                        break;
                    }
                    progressListenerArr2[i].onError(progressRequestBody4.mProgressInfo.getId(), e);
                    i++;
                }
                throw e;
            }
        }
    }
}
