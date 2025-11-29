package com.amazonaws.retry;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;

/* loaded from: classes2.dex */
public final class RetryPolicy {

    /* renamed from: a */
    private final RetryCondition f7794a;

    /* renamed from: b */
    private final BackoffStrategy f7795b;

    /* renamed from: c */
    private final int f7796c;

    /* renamed from: d */
    private final boolean f7797d;

    /* loaded from: classes2.dex */
    public interface BackoffStrategy {

        /* renamed from: a */
        public static final BackoffStrategy f7798a = new BackoffStrategy() { // from class: com.amazonaws.retry.RetryPolicy.BackoffStrategy.1
            @Override // com.amazonaws.retry.RetryPolicy.BackoffStrategy
            /* renamed from: a */
            public long mo64556a(AmazonWebServiceRequest amazonWebServiceRequest, AmazonClientException amazonClientException, int i) {
                return 0L;
            }
        };

        /* renamed from: a */
        long mo64556a(AmazonWebServiceRequest amazonWebServiceRequest, AmazonClientException amazonClientException, int i);
    }

    /* loaded from: classes2.dex */
    public interface RetryCondition {

        /* renamed from: a */
        public static final RetryCondition f7799a = new RetryCondition() { // from class: com.amazonaws.retry.RetryPolicy.RetryCondition.1
            @Override // com.amazonaws.retry.RetryPolicy.RetryCondition
            /* renamed from: a */
            public boolean mo63331a(AmazonWebServiceRequest amazonWebServiceRequest, AmazonClientException amazonClientException, int i) {
                return false;
            }
        };

        /* renamed from: a */
        boolean mo63331a(AmazonWebServiceRequest amazonWebServiceRequest, AmazonClientException amazonClientException, int i);
    }

    public RetryPolicy(RetryCondition retryCondition, BackoffStrategy backoffStrategy, int i, boolean z) {
        retryCondition = retryCondition == null ? PredefinedRetryPolicies.f7787f : retryCondition;
        backoffStrategy = backoffStrategy == null ? PredefinedRetryPolicies.f7788g : backoffStrategy;
        if (i >= 0) {
            this.f7794a = retryCondition;
            this.f7795b = backoffStrategy;
            this.f7796c = i;
            this.f7797d = z;
            return;
        }
        throw new IllegalArgumentException("Please provide a non-negative value for maxErrorRetry.");
    }

    /* renamed from: a */
    public RetryCondition m64560a() {
        return this.f7794a;
    }

    /* renamed from: b */
    public BackoffStrategy m64559b() {
        return this.f7795b;
    }

    /* renamed from: c */
    public int m64558c() {
        return this.f7796c;
    }

    /* renamed from: d */
    public boolean m64557d() {
        return this.f7797d;
    }
}
