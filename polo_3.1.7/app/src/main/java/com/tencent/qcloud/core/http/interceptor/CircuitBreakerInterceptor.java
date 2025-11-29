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
    public b footprintWriter = new b();

    /* loaded from: classes2.dex */
    public enum State {
        OPEN,
        CLOSED,
        HALF_OPENED
    }

    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public Set<String> f6368a;

        public b() {
            this.f6368a = new HashSet();
        }

        public String a(HttpTask httpTask) {
            HttpRequest request = httpTask.request();
            return request.method() + request.url().getHost() + "/" + request.url().getPath();
        }

        public boolean b(HttpTask httpTask) {
            return !this.f6368a.contains(a(httpTask));
        }

        public void c(HttpTask httpTask) {
            this.f6368a.add(a(httpTask));
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        boolean b2;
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
            b2 = this.footprintWriter.b(httpTask);
            if (b2) {
                this.footprintWriter.c(httpTask);
            }
        }
        if (this.state != State.OPEN || ((!httpTask.isDownloadTask() && !httpTask.isUploadTask()) || b2)) {
            try {
                Response proceed = chain.proceed(request);
                synchronized (CircuitBreakerInterceptor.class) {
                    if (this.state == State.HALF_OPENED && this.successCount.incrementAndGet() >= 2) {
                        QCloudLogger.i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker is CLOSED.", new Object[0]);
                        this.state = State.CLOSED;
                        this.failedCount.set(0);
                    } else if (this.state == State.OPEN) {
                        QCloudLogger.i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker is HALF_OPENED.", new Object[0]);
                        this.state = State.HALF_OPENED;
                        this.successCount.set(1);
                    } else if (this.state == State.CLOSED) {
                        int i2 = this.failedCount.get();
                        if (i2 > 0) {
                            this.failedCount.set(Math.max(i2 - 2, 0));
                        }
                        QCloudLogger.i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker get success", new Object[0]);
                    }
                }
                return proceed;
            } catch (IOException e2) {
                synchronized (CircuitBreakerInterceptor.class) {
                    this.recentErrorTimestamp = System.nanoTime();
                    if (this.state == State.CLOSED && this.failedCount.incrementAndGet() >= 5) {
                        QCloudLogger.i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker is OPEN.", new Object[0]);
                        this.state = State.OPEN;
                        this.entryOpenStateTimestamp = System.nanoTime();
                        throw e2;
                    }
                    if (this.state == State.HALF_OPENED) {
                        QCloudLogger.i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker is OPEN.", new Object[0]);
                        this.state = State.OPEN;
                        this.entryOpenStateTimestamp = System.nanoTime();
                    } else {
                        QCloudLogger.i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker get fail: %d", Integer.valueOf(this.failedCount.get()));
                    }
                    throw e2;
                }
            }
        } else {
            QCloudLogger.i(QCloudHttpClient.HTTP_LOG_TAG, "CircuitBreaker deny %s", request);
            throw new CircuitBreakerDeniedException("too many continuous errors.");
        }
    }
}
