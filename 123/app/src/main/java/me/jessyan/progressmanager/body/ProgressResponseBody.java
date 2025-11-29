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

/* loaded from: classes2.dex */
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

    @Override // okhttp3.ResponseBody
    public MediaType contentType() {
        return this.mDelegate.contentType();
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        return this.mDelegate.contentLength();
    }

    @Override // okhttp3.ResponseBody
    public BufferedSource source() {
        if (this.mBufferedSource == null) {
            this.mBufferedSource = Okio.buffer(source(this.mDelegate.source()));
        }
        return this.mBufferedSource;
    }

    private Source source(Source source) {
        return new ForwardingSource(source) { // from class: me.jessyan.progressmanager.body.ProgressResponseBody.1
            private long totalBytesRead = 0;
            private long lastRefreshTime = 0;
            private long tempSize = 0;

            @Override // okio.ForwardingSource, okio.Source
            public long read(Buffer buffer, long j) throws IOException {
                AnonymousClass1 r12 = this;
                int i = 0;
                try {
                    final long read = super.read(buffer, j);
                    if (ProgressResponseBody.this.mProgressInfo.getContentLength() == 0) {
                        ProgressResponseBody progressResponseBody = ProgressResponseBody.this;
                        progressResponseBody.mProgressInfo.setContentLength(progressResponseBody.contentLength());
                    }
                    r12.totalBytesRead += read != -1 ? read : 0L;
                    r12.tempSize += read != -1 ? read : 0L;
                    if (ProgressResponseBody.this.mListeners != null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        ProgressResponseBody progressResponseBody2 = ProgressResponseBody.this;
                        if (elapsedRealtime - r12.lastRefreshTime >= progressResponseBody2.mRefreshTime || read == -1 || r12.totalBytesRead == progressResponseBody2.mProgressInfo.getContentLength()) {
                            final long j2 = r12.tempSize;
                            final long j3 = r12.totalBytesRead;
                            final long j4 = elapsedRealtime - r12.lastRefreshTime;
                            int i2 = 0;
                            while (true) {
                                ProgressResponseBody progressResponseBody3 = ProgressResponseBody.this;
                                ProgressListener[] progressListenerArr = progressResponseBody3.mListeners;
                                if (i2 < progressListenerArr.length) {
                                    final ProgressListener progressListener = progressListenerArr[i2];
                                    progressResponseBody3.mHandler.post(new Runnable() { // from class: me.jessyan.progressmanager.body.ProgressResponseBody.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            ProgressResponseBody.this.mProgressInfo.setEachBytes(read != -1 ? j2 : -1L);
                                            ProgressResponseBody.this.mProgressInfo.setCurrentbytes(j3);
                                            ProgressResponseBody.this.mProgressInfo.setIntervalTime(j4);
                                            ProgressInfo progressInfo = ProgressResponseBody.this.mProgressInfo;
                                            progressInfo.setFinish(read == -1 && j3 == progressInfo.getContentLength());
                                            progressListener.onProgress(ProgressResponseBody.this.mProgressInfo);
                                        }
                                    });
                                    i2++;
                                    r12 = this;
                                    elapsedRealtime = elapsedRealtime;
                                    j3 = j3;
                                    read = read;
                                    j2 = j2;
                                } else {
                                    r12.lastRefreshTime = elapsedRealtime;
                                    r12.tempSize = 0L;
                                    return read;
                                }
                            }
                        }
                    }
                    return read;
                } catch (IOException e) {
                    e.printStackTrace();
                    while (true) {
                        ProgressResponseBody progressResponseBody4 = ProgressResponseBody.this;
                        ProgressListener[] progressListenerArr2 = progressResponseBody4.mListeners;
                        if (i >= progressListenerArr2.length) {
                            break;
                        }
                        progressListenerArr2[i].onError(progressResponseBody4.mProgressInfo.getId(), e);
                        i++;
                    }
                    throw e;
                }
            }
        };
    }
}
