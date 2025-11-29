package me.jessyan.progressmanager.body;

import android.os.Handler;
import android.os.SystemClock;
import java.io.IOException;
import java.util.List;
import me.jessyan.progressmanager.ProgressListener;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

public class ProgressResponseBody extends ResponseBody {
    private BufferedSource mBufferedSource;
    protected final ResponseBody mDelegate;
    protected Handler mHandler;
    protected final ProgressListener[] mListeners;
    protected final ProgressInfo mProgressInfo = new ProgressInfo(System.currentTimeMillis());
    protected int mRefreshTime;

    public ProgressResponseBody(Handler handler, ResponseBody responseBody, List<ProgressListener> list, int i) {
        this.mDelegate = responseBody;
        this.mListeners = (ProgressListener[]) list.toArray(new ProgressListener[list.size()]);
        this.mHandler = handler;
        this.mRefreshTime = i;
    }

    public MediaType contentType() {
        return this.mDelegate.contentType();
    }

    public long contentLength() {
        return this.mDelegate.contentLength();
    }

    public BufferedSource source() {
        if (this.mBufferedSource == null) {
            this.mBufferedSource = Okio.buffer(source(this.mDelegate.source()));
        }
        return this.mBufferedSource;
    }

    private Source source(Source source) {
        return new ForwardingSource(source) {
            private long lastRefreshTime = 0;
            private long tempSize = 0;
            private long totalBytesRead = 0;

            public long read(Buffer buffer, long j) throws IOException {
                AnonymousClass1 anonymousClass1 = this;
                int i = 0;
                ProgressResponseBody progressResponseBody;
                AnonymousClass1 anonymousClass12;
                try {
                    long read = super.read(buffer, j);
                    if (ProgressResponseBody.this.mProgressInfo.getContentLength() == 0) {
                        progressResponseBody = ProgressResponseBody.this;
                        progressResponseBody.mProgressInfo.setContentLength(progressResponseBody.contentLength());
                    }
                    anonymousClass1.totalBytesRead += read != -1 ? read : 0;
                    anonymousClass1.tempSize += read != -1 ? read : 0;
                    if (ProgressResponseBody.this.mListeners != null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        long j2 = elapsedRealtime - anonymousClass1.lastRefreshTime;
                        progressResponseBody = ProgressResponseBody.this;
                        if (j2 >= ((long) progressResponseBody.mRefreshTime) || read == -1 || anonymousClass1.totalBytesRead == progressResponseBody.mProgressInfo.getContentLength()) {
                            long j3 = anonymousClass1.tempSize;
                            long j4 = anonymousClass1.totalBytesRead;
                            long j5 = elapsedRealtime - anonymousClass1.lastRefreshTime;
                            int i2 = 0;
                            while (true) {
                                ProgressResponseBody progressResponseBody2 = ProgressResponseBody.this;
                                ProgressListener[] progressListenerArr = progressResponseBody2.mListeners;
                                long j6;
                                if (i2 < progressListenerArr.length) {
                                    final ProgressListener progressListener = progressListenerArr[i2];
                                    int i3 = i2;
                                    Handler handler = progressResponseBody2.mHandler;
                                    AnonymousClass1 anonymousClass13 = r1;
                                    final long j7 = read;
                                    long j8 = j4;
                                    j4 = j3;
                                    j6 = read;
                                    read = elapsedRealtime;
                                    elapsedRealtime = j8;
                                    long j9 = j3;
                                    j3 = j5;
                                    AnonymousClass1 anonymousClass14 = new Runnable() {
                                        public void run() {
                                            ProgressResponseBody.this.mProgressInfo.setEachBytes(j7 != -1 ? j4 : -1);
                                            ProgressResponseBody.this.mProgressInfo.setCurrentbytes(elapsedRealtime);
                                            ProgressResponseBody.this.mProgressInfo.setIntervalTime(j3);
                                            ProgressInfo progressInfo = ProgressResponseBody.this.mProgressInfo;
                                            boolean z = j7 == -1 && elapsedRealtime == progressInfo.getContentLength();
                                            progressInfo.setFinish(z);
                                            progressListener.onProgress(ProgressResponseBody.this.mProgressInfo);
                                        }
                                    };
                                    handler.post(anonymousClass13);
                                    i2 = i3 + 1;
                                    anonymousClass1 = this;
                                    elapsedRealtime = read;
                                    j4 = j8;
                                    read = j6;
                                    j3 = j9;
                                } else {
                                    anonymousClass12 = anonymousClass1;
                                    j6 = read;
                                    anonymousClass12.lastRefreshTime = elapsedRealtime;
                                    anonymousClass12.tempSize = 0;
                                    return j6;
                                }
                            }
                        }
                    }
                    anonymousClass12 = anonymousClass1;
                    return read;
                } catch (Exception e) {
                    anonymousClass12 = anonymousClass1;
                    Exception exception = e;
                    exception.printStackTrace();
                    while (true) {
                        progressResponseBody = ProgressResponseBody.this;
                        ProgressListener[] progressListenerArr2 = progressResponseBody.mListeners;
                        if (i < progressListenerArr2.length) {
                            progressListenerArr2[i].onError(progressResponseBody.mProgressInfo.getId(), exception);
                            i++;
                        } else {
                            throw exception;
                        }
                    }
                }
            }
        };
    }
}
