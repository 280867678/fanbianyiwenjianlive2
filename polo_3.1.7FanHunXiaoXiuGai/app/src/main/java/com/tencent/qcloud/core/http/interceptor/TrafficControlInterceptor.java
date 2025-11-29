package com.tencent.qcloud.core.http.interceptor;

import com.tencent.qcloud.core.http.HttpTask;
import com.tencent.qcloud.core.http.QCloudHttpClient;
import com.tencent.qcloud.core.logger.QCloudLogger;
import java.io.IOException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes2.dex */
public class TrafficControlInterceptor implements Interceptor {
    public AbstractC3456c uploadTrafficStrategy = new C3455b("UploadStrategy-", 2);
    public AbstractC3456c downloadTrafficStrategy = new C3454a("DownloadStrategy-", 3);

    /* loaded from: classes2.dex */
    public static class ResizableSemaphore extends Semaphore {
        public ResizableSemaphore(int i, boolean z) {
            super(i, z);
        }

        @Override // java.util.concurrent.Semaphore
        public void reducePermits(int i) {
            super.reducePermits(i);
        }
    }

    /* renamed from: com.tencent.qcloud.core.http.interceptor.TrafficControlInterceptor$a */
    /* loaded from: classes2.dex */
    public static class C3454a extends AbstractC3456c {
        public C3454a(String str, int i) {
            super(str, i, i);
        }
    }

    /* renamed from: com.tencent.qcloud.core.http.interceptor.TrafficControlInterceptor$b */
    /* loaded from: classes2.dex */
    public static class C3455b extends AbstractC3456c {
        public C3455b(String str, int i) {
            super(str, 1, i);
        }
    }

    /* renamed from: com.tencent.qcloud.core.http.interceptor.TrafficControlInterceptor$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC3456c {

        /* renamed from: f */
        public static final long f10345f = TimeUnit.SECONDS.toNanos(3);

        /* renamed from: a */
        public final int f10346a;

        /* renamed from: b */
        public final String f10347b;

        /* renamed from: c */
        public ResizableSemaphore f10348c;

        /* renamed from: d */
        public AtomicInteger f10349d;

        /* renamed from: e */
        public long f10350e;

        public AbstractC3456c(String str, int i, int i2) {
            this.f10347b = str;
            this.f10346a = i2;
            this.f10348c = new ResizableSemaphore(i, true);
            this.f10349d = new AtomicInteger(i);
            QCloudLogger.m12412d(QCloudHttpClient.HTTP_LOG_TAG, str + " init concurrent is " + i, new Object[0]);
        }

        /* renamed from: a */
        public void m12420a(Request request, IOException iOException) {
            this.f10348c.release();
        }

        /* renamed from: a */
        public void m12422a(Request request) {
            m12423a(1, true);
        }

        /* renamed from: a */
        public void m12421a(Request request, double d) {
            if (d > 0.0d) {
                QCloudLogger.m12412d(QCloudHttpClient.HTTP_LOG_TAG, this.f10347b + " %s streaming speed is %1.3f KBps", request, Double.valueOf(d));
                int i = this.f10349d.get();
                if (d > 240.0d && i < this.f10346a) {
                    this.f10350e = System.nanoTime() + f10345f;
                    m12423a(i + 1, true);
                } else if (d > 120.0d && this.f10350e > 0) {
                    this.f10350e = System.nanoTime() + f10345f;
                    this.f10348c.release();
                } else if (d <= 0.0d || i <= 1 || d >= 70.0d) {
                    this.f10348c.release();
                } else {
                    m12423a(i - 1, true);
                }
            } else {
                this.f10348c.release();
            }
        }

        /* renamed from: a */
        public void m12424a() {
            try {
                if (this.f10349d.get() > 1 && System.nanoTime() > this.f10350e) {
                    m12423a(1, false);
                }
                this.f10348c.acquire();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        /* renamed from: a */
        public final synchronized void m12423a(int i, boolean z) {
            int i2 = i - this.f10349d.get();
            if (i2 != 0) {
                this.f10349d.set(i);
                if (i2 <= 0) {
                    this.f10348c.reducePermits(i2 * (-1));
                    if (z) {
                        this.f10348c.release();
                    }
                } else if (z) {
                    this.f10348c.release(i2 + 1);
                }
                QCloudLogger.m12408i(QCloudHttpClient.HTTP_LOG_TAG, this.f10347b + "set concurrent to " + i, new Object[0]);
            } else if (z) {
                this.f10348c.release();
            }
        }
    }

    private double getAverageStreamingSpeed(HttpTask httpTask, long j) {
        if (j == 0) {
            return 0.0d;
        }
        double transferBodySize = httpTask.getTransferBodySize();
        Double.isNaN(transferBodySize);
        double d = j;
        Double.isNaN(d);
        return (transferBodySize / 1024.0d) / (d / 1000.0d);
    }

    private AbstractC3456c getSuitableStrategy(HttpTask httpTask) {
        if (httpTask.isDownloadTask()) {
            return this.downloadTrafficStrategy;
        }
        if (httpTask.isUploadTask()) {
            return this.uploadTrafficStrategy;
        }
        return null;
    }

    private Response processRequest(Interceptor.Chain chain, Request request) throws IOException {
        return chain.proceed(request);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.Response intercept(okhttp3.Interceptor.Chain r9) throws java.io.IOException {
        /*
            r8 = this;
            okhttp3.Request r0 = r9.request()
            com.tencent.qcloud.core.task.TaskManager r1 = com.tencent.qcloud.core.task.TaskManager.getInstance()
            java.lang.Object r2 = r0.tag()
            java.lang.String r2 = (java.lang.String) r2
            com.tencent.qcloud.core.task.QCloudTask r1 = r1.get(r2)
            com.tencent.qcloud.core.http.HttpTask r1 = (com.tencent.qcloud.core.http.HttpTask) r1
            com.tencent.qcloud.core.http.interceptor.TrafficControlInterceptor$c r2 = r8.getSuitableStrategy(r1)
            if (r2 == 0) goto L_0x001d
            r2.m12424a()
        L_0x001d:
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r4 = 0
            r3[r4] = r0
            java.lang.String r4 = "QCloudHttp"
            java.lang.String r5 = " %s begin to execute"
            com.tencent.qcloud.core.logger.QCloudLogger.m12408i(r4, r5, r3)
            long r3 = java.lang.System.nanoTime()     // Catch: IOException -> 0x005b, QCloudServiceException -> 0x005d, QCloudClientException -> 0x0074
            okhttp3.Response r9 = r8.processRequest(r9, r0)     // Catch: IOException -> 0x005b, QCloudServiceException -> 0x005d, QCloudClientException -> 0x0074
            boolean r5 = r1.isDownloadTask()     // Catch: IOException -> 0x005b, QCloudServiceException -> 0x005d, QCloudClientException -> 0x0074
            if (r5 == 0) goto L_0x003b
            r1.convertResponse(r9)     // Catch: IOException -> 0x005b, QCloudServiceException -> 0x005d, QCloudClientException -> 0x0074
        L_0x003b:
            if (r2 == 0) goto L_0x005a
            boolean r5 = r9.isSuccessful()     // Catch: IOException -> 0x005b, QCloudServiceException -> 0x005d, QCloudClientException -> 0x0074
            if (r5 == 0) goto L_0x0056
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch: IOException -> 0x005b, QCloudServiceException -> 0x005d, QCloudClientException -> 0x0074
            long r6 = java.lang.System.nanoTime()     // Catch: IOException -> 0x005b, QCloudServiceException -> 0x005d, QCloudClientException -> 0x0074
            long r6 = r6 - r3
            long r3 = r5.toMillis(r6)     // Catch: IOException -> 0x005b, QCloudServiceException -> 0x005d, QCloudClientException -> 0x0074
            double r3 = r8.getAverageStreamingSpeed(r1, r3)     // Catch: IOException -> 0x005b, QCloudServiceException -> 0x005d, QCloudClientException -> 0x0074
            r2.m12421a(r0, r3)     // Catch: IOException -> 0x005b, QCloudServiceException -> 0x005d, QCloudClientException -> 0x0074
            goto L_0x005a
        L_0x0056:
            r1 = 0
            r2.m12420a(r0, r1)     // Catch: IOException -> 0x005b, QCloudServiceException -> 0x005d, QCloudClientException -> 0x0074
        L_0x005a:
            return r9
        L_0x005b:
            r9 = move-exception
            goto L_0x008a
        L_0x005d:
            r9 = move-exception
            java.lang.Throwable r1 = r9.getCause()
            boolean r1 = r1 instanceof java.io.IOException
            if (r1 == 0) goto L_0x006d
            java.lang.Throwable r9 = r9.getCause()
            java.io.IOException r9 = (java.io.IOException) r9
            goto L_0x008a
        L_0x006d:
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r9)
        L_0x0072:
            r9 = r1
            goto L_0x008a
        L_0x0074:
            r9 = move-exception
            java.lang.Throwable r1 = r9.getCause()
            boolean r1 = r1 instanceof java.io.IOException
            if (r1 == 0) goto L_0x0084
            java.lang.Throwable r9 = r9.getCause()
            java.io.IOException r9 = (java.io.IOException) r9
            goto L_0x008a
        L_0x0084:
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r9)
            goto L_0x0072
        L_0x008a:
            if (r2 == 0) goto L_0x0099
            boolean r1 = com.tencent.qcloud.core.http.HttpUtil.isNetworkTimeoutError(r9)
            if (r1 == 0) goto L_0x0096
            r2.m12422a(r0)
            goto L_0x0099
        L_0x0096:
            r2.m12420a(r0, r9)
        L_0x0099:
            goto L_0x009b
        L_0x009a:
            throw r9
        L_0x009b:
            goto L_0x009a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qcloud.core.http.interceptor.TrafficControlInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
