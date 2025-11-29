package com.tencent.qcloud.core.http.interceptor;

import com.tencent.qcloud.core.common.QCloudClientException;
import com.tencent.qcloud.core.common.QCloudServiceException;
import com.tencent.qcloud.core.http.HttpTask;
import com.tencent.qcloud.core.http.HttpUtil;
import com.tencent.qcloud.core.http.QCloudHttpClient;
import com.tencent.qcloud.core.logger.QCloudLogger;
import com.tencent.qcloud.core.task.TaskManager;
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
    */
    public Response intercept(Interceptor.Chain chain) throws IOException {
        IOException e;
        Request request = chain.request();
        HttpTask httpTask = (HttpTask) TaskManager.getInstance().get((String) request.tag());
        AbstractC3456c suitableStrategy = getSuitableStrategy(httpTask);
        if (suitableStrategy != null) {
            suitableStrategy.m12424a();
        }
        QCloudLogger.m12408i(QCloudHttpClient.HTTP_LOG_TAG, " %s begin to execute", request);
        try {
            long nanoTime = System.nanoTime();
            Response processRequest = processRequest(chain, request);
            if (httpTask.isDownloadTask()) {
                httpTask.convertResponse(processRequest);
            }
            if (suitableStrategy != null) {
                if (processRequest.isSuccessful()) {
                    suitableStrategy.m12421a(request, getAverageStreamingSpeed(httpTask, TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime)));
                } else {
                    suitableStrategy.m12420a(request, (IOException) null);
                }
            }
            return processRequest;
        } catch (QCloudClientException e2) {
            if (e2.getCause() instanceof IOException) {
                e = (IOException) e2.getCause();
                if (suitableStrategy != null) {
                    if (HttpUtil.isNetworkTimeoutError(e)) {
                        suitableStrategy.m12422a(request);
                    } else {
                        suitableStrategy.m12420a(request, e);
                    }
                }
                throw e;
            }
            e = new IOException(e2);
            if (suitableStrategy != null) {
            }
            throw e;
        } catch (QCloudServiceException e3) {
            if (e3.getCause() instanceof IOException) {
                e = (IOException) e3.getCause();
                if (suitableStrategy != null) {
                }
                throw e;
            }
            e = new IOException(e3);
            if (suitableStrategy != null) {
            }
            throw e;
        } catch (IOException e4) {
            e = e4;
            if (suitableStrategy != null) {
            }
            throw e;
        }
    }
}
