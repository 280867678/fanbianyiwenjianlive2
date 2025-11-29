package com.tencent.qcloud.core.http;

import cn.jiguang.internal.JConstants;
import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.logger.QCloudLogger;
import com.tencent.qcloud.core.task.TaskManager;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.cert.CertificateException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import p054c.Interceptor;
import p054c.Protocol;
import p054c.Request;
import p054c.Response;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class RetryAndTrafficControlInterceptor implements Interceptor {
    private static final int BACKOFF_MULTIPLIER = 2;
    private static final int MAX_NORMAL_RETRY_WAIT_TIME = 2000;
    private static final int MAX_STREAMING_RETRY_WAIT_TIME = 10000;
    private static final int MIN_NORMAL_ATTEMPTS = 3;
    private static final int MIN_STREAMING_ATTEMPTS = 4;
    private static final int MIN_STREAMING_TASK_FAIL_MILLIS_TOOK = 60000;
    private static final int RETRY_DELAY_BASE = 1000;
    private TrafficStrategy uploadTrafficStrategy = new ModerateTrafficStrategy("UploadStrategy-", 2);
    private TrafficStrategy downloadTrafficStrategy = new AggressiveTrafficStrategy("DownloadStrategy-", 3);

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ResizableSemaphore extends Semaphore {
        ResizableSemaphore(int i, boolean z) {
            super(i, z);
        }

        @Override // java.util.concurrent.Semaphore
        protected void reducePermits(int i) {
            super.reducePermits(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class TrafficStrategy {
        static final int MIN_FAST_SPEED = 300;
        static final int MIN_TIMEOUT_COUNT = 2;
        private AtomicInteger concurrent;
        private ResizableSemaphore controller;
        private final int maxConcurrent;
        private final String name;
        private final int[] historySpeed = new int[5];
        private int current = 0;
        private AtomicInteger historyConsecutiveTimeoutError = new AtomicInteger(0);

        TrafficStrategy(String str, int i, int i2) {
            this.name = str;
            this.maxConcurrent = i2;
            this.controller = new ResizableSemaphore(i, true);
            this.concurrent = new AtomicInteger(i);
            QCloudLogger.m5424d("QCloudHttp", str + " init concurrent is " + i, new Object[0]);
        }

        void reportException(Request aaVar, IOException iOException) {
            this.controller.release();
        }

        void reportTimeOut(Request aaVar) {
            if (this.historyConsecutiveTimeoutError.get() < 0) {
                this.historyConsecutiveTimeoutError.set(1);
            } else {
                this.historyConsecutiveTimeoutError.incrementAndGet();
            }
            if (this.historyConsecutiveTimeoutError.get() >= 2) {
                adjustConcurrentAndRelease(1);
            } else {
                this.controller.release();
            }
        }

        synchronized void reportSpeed(Request aaVar, double d) {
            this.historyConsecutiveTimeoutError.decrementAndGet();
            if (d > 0.0d) {
                QCloudLogger.m5424d("QCloudHttp", this.name + " %s streaming speed is %1.3f KBps", aaVar, Double.valueOf(d));
                int updateAverageSpeed = updateAverageSpeed(d);
                int i = this.concurrent.get();
                int i2 = i + 1;
                if (updateAverageSpeed <= i2 * 300 || i >= this.maxConcurrent) {
                    if (updateAverageSpeed > 0) {
                        int i3 = i - 1;
                        if (updateAverageSpeed < i3 * 300 && i > 1) {
                            adjustConcurrentAndRelease(i3);
                        }
                    }
                    this.controller.release();
                } else {
                    adjustConcurrentAndRelease(i2);
                }
            } else {
                this.controller.release();
            }
        }

        void waitForPermit() {
            try {
                this.controller.acquire();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        private int updateAverageSpeed(double d) {
            int i;
            synchronized (this.historySpeed) {
                this.historySpeed[this.current] = (int) Math.floor(d);
                boolean z = true;
                this.current = (this.current + 1) % this.historySpeed.length;
                int[] iArr = this.historySpeed;
                int length = iArr.length;
                i = 0;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    }
                    int i4 = iArr[i2];
                    if (i4 == 0) {
                        break;
                    }
                    i3 += i4;
                    i2++;
                }
                if (!z) {
                    i = i3 / this.historySpeed.length;
                }
            }
            return i;
        }

        private void clearAverageSpeed() {
            synchronized (this.historySpeed) {
                for (int i = 0; i < this.historySpeed.length; i++) {
                    this.historySpeed[i] = 0;
                }
            }
        }

        private synchronized void adjustConcurrentAndRelease(int i) {
            int i2 = i - this.concurrent.get();
            if (i2 == 0) {
                this.controller.release();
            } else {
                this.concurrent.set(i);
                if (i2 > 0) {
                    this.controller.release(i2 + 1);
                    clearAverageSpeed();
                } else {
                    this.controller.reducePermits(i2 * (-1));
                    this.controller.release();
                    clearAverageSpeed();
                }
                QCloudLogger.m5420i("QCloudHttp", this.name + " adjust concurrent to " + i, new Object[0]);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class AggressiveTrafficStrategy extends TrafficStrategy {
        AggressiveTrafficStrategy(String str, int i) {
            super(str, i, i);
        }
    }

    /* loaded from: classes.dex */
    private static class ModerateTrafficStrategy extends TrafficStrategy {
        ModerateTrafficStrategy(String str, int i) {
            super(str, 1, i);
        }
    }

    @Override // p054c.Interceptor
    public Response intercept(Interceptor.AbstractC0895a aVar) throws IOException {
        Request a = aVar.mo20973a();
        return processRequest(aVar, a, (HttpTask) TaskManager.getInstance().get((String) a.m21191e()));
    }

    Response processRequest(Interceptor.AbstractC0895a aVar, Request aaVar, HttpTask httpTask) throws IOException {
        IOException e;
        if (httpTask == null || httpTask.isCanceled()) {
            throw new IOException("CANCELED");
        }
        long currentTimeMillis = System.currentTimeMillis();
        TrafficStrategy suitableStrategy = getSuitableStrategy(httpTask);
        IOException iOException = null;
        Response acVar = null;
        int i = 0;
        while (true) {
            if (!shouldRetry(httpTask, i, System.currentTimeMillis() - currentTimeMillis)) {
                e = iOException;
                break;
            }
            long j = 0;
            if (suitableStrategy != null) {
                long currentTimeMillis2 = System.currentTimeMillis();
                suitableStrategy.waitForPermit();
                j = System.currentTimeMillis() - currentTimeMillis2;
            }
            if (i > 0) {
                long retryDelay = getRetryDelay(httpTask, iOException, i);
                if (retryDelay > j + 500) {
                    try {
                        TimeUnit.MILLISECONDS.sleep(retryDelay - j);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            QCloudLogger.m5420i("QCloudHttp", "%s start to execute, attempts is %d", aaVar, Integer.valueOf(i));
            i++;
            long nanoTime = System.nanoTime();
            try {
                acVar = executeTaskOnce(aVar, aaVar, httpTask);
                if (httpTask.isDownloadTask()) {
                    httpTask.convertResponse(acVar);
                }
                e = null;
            } catch (QCloudClientException e2) {
                e = e2.getCause() instanceof IOException ? (IOException) e2.getCause() : new IOException(e2);
            } catch (QCloudServiceException e3) {
                e = e3.getCause() instanceof IOException ? (IOException) e3.getCause() : new IOException(e3);
            } catch (IOException e4) {
                e = e4;
            }
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
            if (e == null) {
                if (suitableStrategy != null) {
                    suitableStrategy.reportSpeed(aaVar, httpTask.getAverageStreamingSpeed(millis));
                }
            } else if (isUserCancelled(e) || !isRecoverable(e)) {
                break;
            } else {
                QCloudLogger.m5420i("QCloudHttp", "%s failed for %s", aaVar, e);
                if (suitableStrategy != null) {
                    if (e instanceof SocketTimeoutException) {
                        suitableStrategy.reportTimeOut(aaVar);
                    } else {
                        suitableStrategy.reportException(aaVar, e);
                    }
                }
                iOException = e;
            }
        }
        QCloudLogger.m5420i("QCloudHttp", "%s failed for %s, and is not recoverable", aaVar, e);
        if (suitableStrategy != null) {
            suitableStrategy.reportException(aaVar, e);
        }
        if (e == null) {
            return acVar;
        }
        QCloudLogger.m5420i("QCloudHttp", "%s ends with error, %s", aaVar, e);
        throw e;
    }

    private TrafficStrategy getSuitableStrategy(HttpTask httpTask) {
        if (httpTask.isDownloadTask()) {
            return this.downloadTrafficStrategy;
        }
        if (httpTask.isUploadTask()) {
            return this.uploadTrafficStrategy;
        }
        return null;
    }

    private Response executeTaskOnce(Interceptor.AbstractC0895a aVar, Request aaVar, HttpTask httpTask) throws IOException {
        try {
            if (!httpTask.isCanceled()) {
                return processSingleRequest(aVar, aaVar);
            }
            throw new IOException("CANCELED");
        } catch (ProtocolException e) {
            if (e.getMessage() != null && e.getMessage().contains("HTTP 204 had non-zero Content-Length: ")) {
                return new Response.C0876a().m21159a(aaVar).m21153a(e.toString()).m21161a(204).m21154a(Protocol.HTTP_1_1).m21162a();
            }
            e.printStackTrace();
            throw e;
        } catch (IOException e2) {
            e2.printStackTrace();
            throw e2;
        }
    }

    private boolean isUserCancelled(IOException iOException) {
        return iOException.getMessage() != null && iOException.getMessage().toLowerCase().equals("canceled");
    }

    Response processSingleRequest(Interceptor.AbstractC0895a aVar, Request aaVar) throws IOException {
        return aVar.mo20972a(aaVar);
    }

    private boolean shouldRetry(HttpTask httpTask, int i, long j) {
        return httpTask.isStreamingTask() ? i < 4 || j < JConstants.MIN : i < 3;
    }

    private long getRetryDelay(HttpTask httpTask, IOException iOException, int i) {
        if (!httpTask.isStreamingTask()) {
            return Math.min(((int) Math.pow(2.0d, i - 1)) * 1000, (int) MAX_NORMAL_RETRY_WAIT_TIME);
        }
        if ((iOException instanceof ConnectException) || (iOException instanceof UnknownHostException)) {
            return 10000L;
        }
        long min = Math.min(((int) Math.pow(2.0d, i)) * 1000, 10000);
        return iOException instanceof SocketTimeoutException ? Math.max(min, 5000L) : min;
    }

    private boolean isRecoverable(IOException iOException) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return iOException instanceof SocketTimeoutException;
        }
        return (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException);
    }
}
