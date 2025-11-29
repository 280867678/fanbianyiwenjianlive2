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
    public c uploadTrafficStrategy = new b("UploadStrategy-", 2);
    public c downloadTrafficStrategy = new a("DownloadStrategy-", 3);

    /* loaded from: classes2.dex */
    public static class ResizableSemaphore extends Semaphore {
        public ResizableSemaphore(int i2, boolean z) {
            super(i2, z);
        }

        @Override // java.util.concurrent.Semaphore
        public void reducePermits(int i2) {
            super.reducePermits(i2);
        }
    }

    /* loaded from: classes2.dex */
    public static class a extends c {
        public a(String str, int i2) {
            super(str, i2, i2);
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends c {
        public b(String str, int i2) {
            super(str, 1, i2);
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class c {

        /* renamed from: f  reason: collision with root package name */
        public static final long f6370f = TimeUnit.SECONDS.toNanos(3);

        /* renamed from: a  reason: collision with root package name */
        public final int f6371a;

        /* renamed from: b  reason: collision with root package name */
        public final String f6372b;

        /* renamed from: c  reason: collision with root package name */
        public ResizableSemaphore f6373c;

        /* renamed from: d  reason: collision with root package name */
        public AtomicInteger f6374d;

        /* renamed from: e  reason: collision with root package name */
        public long f6375e;

        public c(String str, int i2, int i3) {
            this.f6372b = str;
            this.f6371a = i3;
            this.f6373c = new ResizableSemaphore(i2, true);
            this.f6374d = new AtomicInteger(i2);
            QCloudLogger.d(QCloudHttpClient.HTTP_LOG_TAG, str + " init concurrent is " + i2, new Object[0]);
        }

        public void a(Request request, IOException iOException) {
            this.f6373c.release();
        }

        public void a(Request request) {
            a(1, true);
        }

        public void a(Request request, double d2) {
            if (d2 > 0.0d) {
                QCloudLogger.d(QCloudHttpClient.HTTP_LOG_TAG, this.f6372b + " %s streaming speed is %1.3f KBps", request, Double.valueOf(d2));
                int i2 = this.f6374d.get();
                if (d2 > 240.0d && i2 < this.f6371a) {
                    this.f6375e = System.nanoTime() + f6370f;
                    a(i2 + 1, true);
                } else if (d2 > 120.0d && this.f6375e > 0) {
                    this.f6375e = System.nanoTime() + f6370f;
                    this.f6373c.release();
                } else if (d2 <= 0.0d || i2 <= 1 || d2 >= 70.0d) {
                    this.f6373c.release();
                } else {
                    a(i2 - 1, true);
                }
            } else {
                this.f6373c.release();
            }
        }

        public void a() {
            try {
                if (this.f6374d.get() > 1 && System.nanoTime() > this.f6375e) {
                    a(1, false);
                }
                this.f6373c.acquire();
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }

        public final synchronized void a(int i2, boolean z) {
            int i3 = i2 - this.f6374d.get();
            if (i3 != 0) {
                this.f6374d.set(i2);
                if (i3 <= 0) {
                    this.f6373c.reducePermits(i3 * (-1));
                    if (z) {
                        this.f6373c.release();
                    }
                } else if (z) {
                    this.f6373c.release(i3 + 1);
                }
                QCloudLogger.i(QCloudHttpClient.HTTP_LOG_TAG, this.f6372b + "set concurrent to " + i2, new Object[0]);
            } else if (z) {
                this.f6373c.release();
            }
        }
    }

    private double getAverageStreamingSpeed(HttpTask httpTask, long j) {
        if (j == 0) {
            return 0.0d;
        }
        double transferBodySize = httpTask.getTransferBodySize();
        Double.isNaN(transferBodySize);
        double d2 = j;
        Double.isNaN(d2);
        return (transferBodySize / 1024.0d) / (d2 / 1000.0d);
    }

    private c getSuitableStrategy(HttpTask httpTask) {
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
            r2.a()
        L_0x001d:
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r4 = 0
            r3[r4] = r0
            java.lang.String r4 = "QCloudHttp"
            java.lang.String r5 = " %s begin to execute"
            com.tencent.qcloud.core.logger.QCloudLogger.i(r4, r5, r3)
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
            r2.a(r0, r3)     // Catch: IOException -> 0x005b, QCloudServiceException -> 0x005d, QCloudClientException -> 0x0074
            goto L_0x005a
        L_0x0056:
            r1 = 0
            r2.a(r0, r1)     // Catch: IOException -> 0x005b, QCloudServiceException -> 0x005d, QCloudClientException -> 0x0074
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
            r2.a(r0)
            goto L_0x0099
        L_0x0096:
            r2.a(r0, r9)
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
