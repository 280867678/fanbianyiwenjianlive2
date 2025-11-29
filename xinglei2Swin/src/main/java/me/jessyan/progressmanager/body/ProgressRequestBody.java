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

public class ProgressRequestBody extends RequestBody {
    private BufferedSink mBufferedSink;
    protected final RequestBody mDelegate;
    protected Handler mHandler;
    protected final ProgressListener[] mListeners;
    protected final ProgressInfo mProgressInfo = new ProgressInfo(System.currentTimeMillis());
    protected int mRefreshTime;

    protected final class CountingSink extends ForwardingSink {
        private long lastRefreshTime = 0;
        private long tempSize = 0;
        private long totalBytesRead = 0;

        public CountingSink(Sink sink) {
            super(sink);
        }

        public void write(Buffer buffer, long j) throws IOException {
            CountingSink countingSink = this;
            int i = 0;
            ProgressRequestBody progressRequestBody;
            try {
                super.write(buffer, j);
                if (ProgressRequestBody.this.mProgressInfo.getContentLength() == 0) {
                    progressRequestBody = ProgressRequestBody.this;
                    progressRequestBody.mProgressInfo.setContentLength(progressRequestBody.contentLength());
                }
                countingSink.totalBytesRead += j;
                countingSink.tempSize += j;
                if (ProgressRequestBody.this.mListeners != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j2 = elapsedRealtime - countingSink.lastRefreshTime;
                    progressRequestBody = ProgressRequestBody.this;
                    if (j2 >= ((long) progressRequestBody.mRefreshTime) || countingSink.totalBytesRead == progressRequestBody.mProgressInfo.getContentLength()) {
                        long j3 = countingSink.tempSize;
                        final long j4 = countingSink.totalBytesRead;
                        long j5 = elapsedRealtime - countingSink.lastRefreshTime;
                        int i2 = 0;
                        while (true) {
                            ProgressRequestBody progressRequestBody2 = ProgressRequestBody.this;
                            ProgressListener[] progressListenerArr = progressRequestBody2.mListeners;
                            if (i2 < progressListenerArr.length) {
                                final ProgressListener progressListener = progressListenerArr[i2];
                                Handler handler = progressRequestBody2.mHandler;
                                AnonymousClass1 anonymousClass1 = r1;
                                final long j6 = j3;
                                long j7 = j4;
                                long j8 = j3;
                                j3 = j5;
                                AnonymousClass1 anonymousClass12 = new Runnable() {
                                    public void run() {
                                        ProgressRequestBody.this.mProgressInfo.setEachBytes(j6);
                                        ProgressRequestBody.this.mProgressInfo.setCurrentbytes(j4);
                                        ProgressRequestBody.this.mProgressInfo.setIntervalTime(j3);
                                        ProgressInfo progressInfo = ProgressRequestBody.this.mProgressInfo;
                                        progressInfo.setFinish(j4 == progressInfo.getContentLength());
                                        progressListener.onProgress(ProgressRequestBody.this.mProgressInfo);
                                    }
                                };
                                handler.post(anonymousClass1);
                                i2++;
                                j3 = j8;
                            } else {
                                countingSink.lastRefreshTime = elapsedRealtime;
                                countingSink.tempSize = 0;
                                return;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                Exception exception = e;
                exception.printStackTrace();
                while (true) {
                    progressRequestBody = ProgressRequestBody.this;
                    ProgressListener[] progressListenerArr2 = progressRequestBody.mListeners;
                    if (i < progressListenerArr2.length) {
                        progressListenerArr2[i].onError(progressRequestBody.mProgressInfo.getId(), exception);
                        i++;
                    } else {
                        throw exception;
                    }
                }
            }
        }
    }

    public ProgressRequestBody(Handler handler, RequestBody requestBody, List<ProgressListener> list, int i) {
        this.mDelegate = requestBody;
        this.mListeners = (ProgressListener[]) list.toArray(new ProgressListener[list.size()]);
        this.mHandler = handler;
        this.mRefreshTime = i;
    }

    public MediaType contentType() {
        return this.mDelegate.contentType();
    }

    public long contentLength() {
        try {
            return this.mDelegate.contentLength();
        } catch (IOException e) {
            e.printStackTrace();
            return -1;
        }
    }

    public void writeTo(BufferedSink bufferedSink) throws IOException {
        if (this.mBufferedSink == null) {
            this.mBufferedSink = Okio.buffer(new CountingSink(bufferedSink));
        }
        try {
            this.mDelegate.writeTo(this.mBufferedSink);
            this.mBufferedSink.flush();
        } catch (BufferedSink bufferedSink2) {
            bufferedSink2.printStackTrace();
            int i = 0;
            while (true) {
                ProgressListener[] progressListenerArr = this.mListeners;
                if (i < progressListenerArr.length) {
                    progressListenerArr[i].onError(this.mProgressInfo.getId(), bufferedSink2);
                    i++;
                } else {
                    throw bufferedSink2;
                }
            }
        }
    }
}
