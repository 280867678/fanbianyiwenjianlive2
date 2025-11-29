package com.tencent.qcloud.core.http.interceptor;

import com.tencent.qcloud.core.http.HttpRequest;
import com.tencent.qcloud.core.http.HttpTask;
import com.tencent.qcloud.core.http.QCloudHttpClient;
import com.tencent.qcloud.core.logger.QCloudLogger;
import com.tencent.qcloud.core.task.TaskManager;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes2.dex */
public class CircuitBreakerInterceptor implements Interceptor {
    public static final int THRESHOLD_STATE_SWITCH_FOR_CONTINUOUS_FAIL = 5;
    public static final int THRESHOLD_STATE_SWITCH_FOR_CONTINUOUS_SUCCESS = 2;
    public static final long TIMEOUT_FOR_OPEN_STATE = 10000;
    public static final long TIMEOUT_FOR_RESET_ALL = 60000;
    public long entryOpenStateTimestamp;
    public long recentErrorTimestamp;
    public AtomicInteger failedCount = new AtomicInteger(0);
    public AtomicInteger successCount = new AtomicInteger(0);
    public State state = State.CLOSED;
    public C3450b footprintWriter = new C3450b();

    /* loaded from: classes2.dex */
    public enum State {
        OPEN,
        CLOSED,
        HALF_OPENED
    }

    /* renamed from: com.tencent.qcloud.core.http.interceptor.CircuitBreakerInterceptor$b */
    /* loaded from: classes2.dex */
    public static class C3450b {

        /* renamed from: a */
        public Set<String> f10343a;

        public C3450b() {
            this.f10343a = new HashSet();
        }

        /* renamed from: a */
        public String m12433a(HttpTask httpTask) {
            HttpRequest request = httpTask.request();
            return request.method() + request.url().getHost() + "/" + request.url().getPath();
        }

        /* renamed from: b */
        public boolean m12432b(HttpTask httpTask) {
            return !this.f10343a.contains(m12433a(httpTask));
        }

        /* renamed from: c */
        public void m12431c(HttpTask httpTask) {
            this.f10343a.add(m12433a(httpTask));
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        boolean b;
        Request request = chain.request();
        HttpTask httpTask = (HttpTask) TaskManager.getInstance().get((String) request.tag());
        synchronized (CircuitBreakerInterceptor.class) {
            if (this.state == State.OPEN && TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.entryOpenStateTimestamp) > 10000) {
                this.state = State.HALF_OPENED;
            }
            if (this.recentErrorTimestamp > 0 && TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.recentErrorTimestamp) > 60000) {
                this.state = State.CLOSED;
                this.successCount.set(0);
                this.failedCount.set(0);
                this.recentErrorTimestamp = 0L;
            }
            b = this.footprintWriter.m12432b(httpTask);
            if (b) {
                this.footprintWriter.m12431c(httpTask);
            }
        }
        if (this.state != State.OPEN || ((!httpTask.isDownloadTask() && !httpTask.isUploadTask()) || b)) {
            try {
                Response proceed = chain.proceed(request);
                synchronized (CircuitBreakerInterceptor.class) {
                    if (this.state == State.HALF_OPENED && this.successCount.incrementAndGet() >= 2) {
                        QCloudLogger.m12408i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker is CLOSED.", new Object[0]);
                        this.state = State.CLOSED;
                        this.failedCount.set(0);
                    } else if (this.state == State.OPEN) {
                        QCloudLogger.m12408i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker is HALF_OPENED.", new Object[0]);
                        this.state = State.HALF_OPENED;
                        this.successCount.set(1);
                    } else if (this.state == State.CLOSED) {
                        int i = this.failedCount.get();
                        if (i > 0) {
                            this.failedCount.set(Math.max(i - 2, 0));
                        }
                        QCloudLogger.m12408i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker get success", new Object[0]);
                    }
                }
                return proceed;
            } catch (IOException e) {
                synchronized (CircuitBreakerInterceptor.class) {
                    this.recentErrorTimestamp = System.nanoTime();
                    if (this.state == State.CLOSED && this.failedCount.incrementAndGet() >= 5) {
                        QCloudLogger.m12408i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker is OPEN.", new Object[0]);
                        this.state = State.OPEN;
                        this.entryOpenStateTimestamp = System.nanoTime();
                        throw e;
                    }
                    if (this.state == State.HALF_OPENED) {
                        QCloudLogger.m12408i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker is OPEN.", new Object[0]);
                        this.state = State.OPEN;
                        this.entryOpenStateTimestamp = System.nanoTime();
                    } else {
                        QCloudLogger.m12408i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker get fail: %d", Integer.valueOf(this.failedCount.get()));
                    }
                    throw e;
                }
            }
        } else {
            QCloudLogger.m12408i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker deny %s", request);
            throw new CircuitBreakerDeniedException("too many continuous errors.");
        }
    }
}
