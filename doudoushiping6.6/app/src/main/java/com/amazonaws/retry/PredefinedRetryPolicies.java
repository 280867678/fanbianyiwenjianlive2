package com.amazonaws.retry;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.retry.RetryPolicy;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Random;

/* loaded from: classes2.dex */
public class PredefinedRetryPolicies {

    /* renamed from: b */
    public static final int f7783b = 3;

    /* renamed from: d */
    public static final int f7785d = 10;

    /* renamed from: h */
    private static final int f7789h = 100;

    /* renamed from: a */
    public static final RetryPolicy f7782a = new RetryPolicy(RetryPolicy.RetryCondition.f7799a, RetryPolicy.BackoffStrategy.f7798a, 0, false);

    /* renamed from: f */
    public static final RetryPolicy.RetryCondition f7787f = new SDKDefaultRetryCondition();

    /* renamed from: i */
    private static final int f7790i = 20000;

    /* renamed from: g */
    public static final RetryPolicy.BackoffStrategy f7788g = new SDKDefaultBackoffStrategy(100, f7790i);

    /* renamed from: c */
    public static final RetryPolicy f7784c = m64564a();

    /* renamed from: e */
    public static final RetryPolicy f7786e = m64562b();

    /* renamed from: a */
    public static RetryPolicy m64564a() {
        return new RetryPolicy(f7787f, f7788g, 3, true);
    }

    /* renamed from: b */
    public static RetryPolicy m64562b() {
        return new RetryPolicy(f7787f, f7788g, 10, true);
    }

    /* renamed from: a */
    public static RetryPolicy m64563a(int i) {
        return new RetryPolicy(f7787f, f7788g, i, false);
    }

    /* renamed from: b */
    public static RetryPolicy m64561b(int i) {
        return new RetryPolicy(f7787f, f7788g, i, false);
    }

    /* loaded from: classes2.dex */
    public static class SDKDefaultRetryCondition implements RetryPolicy.RetryCondition {
        @Override // com.amazonaws.retry.RetryPolicy.RetryCondition
        /* renamed from: a */
        public boolean mo63331a(AmazonWebServiceRequest amazonWebServiceRequest, AmazonClientException amazonClientException, int i) {
            if ((amazonClientException.getCause() instanceof IOException) && !(amazonClientException.getCause() instanceof InterruptedIOException)) {
                return true;
            }
            if (!(amazonClientException instanceof AmazonServiceException)) {
                return false;
            }
            AmazonServiceException amazonServiceException = (AmazonServiceException) amazonClientException;
            int statusCode = amazonServiceException.getStatusCode();
            return statusCode == 500 || statusCode == 503 || statusCode == 502 || statusCode == 504 || RetryUtils.m64555a(amazonServiceException) || RetryUtils.m64552c(amazonServiceException);
        }
    }

    /* loaded from: classes2.dex */
    private static final class SDKDefaultBackoffStrategy implements RetryPolicy.BackoffStrategy {

        /* renamed from: b */
        private final Random f7791b;

        /* renamed from: c */
        private final int f7792c;

        /* renamed from: d */
        private final int f7793d;

        private SDKDefaultBackoffStrategy(int i, int i2) {
            this.f7791b = new Random();
            this.f7792c = i;
            this.f7793d = i2;
        }

        @Override // com.amazonaws.retry.RetryPolicy.BackoffStrategy
        /* renamed from: a */
        public final long mo64556a(AmazonWebServiceRequest amazonWebServiceRequest, AmazonClientException amazonClientException, int i) {
            if (i <= 0) {
                return 0L;
            }
            return this.f7791b.nextInt(Math.min(this.f7793d, (1 << i) * this.f7792c));
        }
    }
}
