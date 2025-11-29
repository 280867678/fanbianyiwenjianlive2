package org.apache.http.impl.client.cache;

import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class ExponentialBackOffSchedulingStrategy implements SchedulingStrategy {

    /* renamed from: a */
    public static final long f43550a = TimeUnit.SECONDS.toMillis(6);

    /* renamed from: b */
    public static final long f43551b = TimeUnit.SECONDS.toMillis(TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC);

    /* renamed from: c */
    public final long f43552c;

    /* renamed from: d */
    public final long f43553d;

    /* renamed from: e */
    public final long f43554e;

    /* renamed from: f */
    public final ScheduledExecutorService f43555f;

    @Override // org.apache.http.impl.client.cache.SchedulingStrategy
    /* renamed from: a */
    public void mo1149a(AsynchronousValidationRequest asynchronousValidationRequest) {
        Args.m475a(asynchronousValidationRequest, "RevalidationRequest");
        this.f43555f.schedule(asynchronousValidationRequest, m1221a(asynchronousValidationRequest.m1416a()), TimeUnit.MILLISECONDS);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f43555f.shutdown();
    }

    /* renamed from: a */
    public long m1221a(int i) {
        if (i > 0) {
            return Math.min((long) (this.f43553d * Math.pow(this.f43552c, i - 1)), this.f43554e);
        }
        return 0L;
    }
}
