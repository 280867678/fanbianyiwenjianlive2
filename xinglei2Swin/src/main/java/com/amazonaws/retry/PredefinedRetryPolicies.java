package com.amazonaws.retry;

import com.amazonaws.AmazonClientException;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.retry.RetryPolicy.BackoffStrategy;
import com.amazonaws.retry.RetryPolicy.RetryCondition;
import java.util.Random;

public class PredefinedRetryPolicies {
    private static final int BASE_DELAY_IN_MILLISECONDS = 100;
    public static final RetryPolicy DEFAULT = getDefaultRetryPolicy();
    public static final BackoffStrategy DEFAULT_BACKOFF_STRATEGY = new SDKDefaultBackoffStrategy(100, 20000);
    public static final int DEFAULT_MAX_ERROR_RETRY = 3;
    public static final RetryCondition DEFAULT_RETRY_CONDITION = new SDKDefaultRetryCondition();
    public static final RetryPolicy DYNAMODB_DEFAULT = getDynamoDBDefaultRetryPolicy();
    public static final int DYNAMODB_DEFAULT_MAX_ERROR_RETRY = 10;
    private static final int MAX_BACKOFF_IN_MILLISECONDS = 20000;
    public static final RetryPolicy NO_RETRY_POLICY = new RetryPolicy(RetryCondition.NO_RETRY_CONDITION, BackoffStrategy.NO_DELAY, 0, false);

    private static final class SDKDefaultBackoffStrategy implements BackoffStrategy {
        private final int baseDelayMs;
        private final int maxDelayMs;
        private final Random random;

        private SDKDefaultBackoffStrategy(int i, int i2) {
            this.random = new Random();
            this.baseDelayMs = i;
            this.maxDelayMs = i2;
        }

        public final long delayBeforeNextRetry(AmazonWebServiceRequest amazonWebServiceRequest, AmazonClientException amazonClientException, int i) {
            return i <= 0 ? null : (long) this.random.nextInt(Math.min(this.maxDelayMs, (1 << i) * this.baseDelayMs));
        }
    }

    public static class SDKDefaultRetryCondition implements RetryCondition {
        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean shouldRetry(com.amazonaws.AmazonWebServiceRequest r2, com.amazonaws.AmazonClientException r3, int r4) {
            /*
            r1 = this;
            r2 = r3.getCause();
            r2 = r2 instanceof java.io.IOException;
            r4 = 1;
            if (r2 == 0) goto L_0x0012;
        L_0x0009:
            r2 = r3.getCause();
            r2 = r2 instanceof java.io.InterruptedIOException;
            if (r2 != 0) goto L_0x0012;
        L_0x0011:
            return r4;
        L_0x0012:
            r2 = r3 instanceof com.amazonaws.AmazonServiceException;
            if (r2 == 0) goto L_0x003b;
        L_0x0016:
            r3 = (com.amazonaws.AmazonServiceException) r3;
            r2 = r3.getStatusCode();
            r0 = 500; // 0x1f4 float:7.0E-43 double:2.47E-321;
            if (r2 == r0) goto L_0x003a;
        L_0x0020:
            r0 = 503; // 0x1f7 float:7.05E-43 double:2.485E-321;
            if (r2 == r0) goto L_0x003a;
        L_0x0024:
            r0 = 502; // 0x1f6 float:7.03E-43 double:2.48E-321;
            if (r2 == r0) goto L_0x003a;
        L_0x0028:
            r0 = 504; // 0x1f8 float:7.06E-43 double:2.49E-321;
            if (r2 != r0) goto L_0x002d;
        L_0x002c:
            goto L_0x003a;
        L_0x002d:
            r2 = com.amazonaws.retry.RetryUtils.isThrottlingException(r3);
            if (r2 == 0) goto L_0x0034;
        L_0x0033:
            return r4;
        L_0x0034:
            r2 = com.amazonaws.retry.RetryUtils.isClockSkewError(r3);
            if (r2 == 0) goto L_0x003b;
        L_0x003a:
            return r4;
        L_0x003b:
            r2 = 0;
            return r2;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazonaws.retry.PredefinedRetryPolicies.SDKDefaultRetryCondition.shouldRetry(com.amazonaws.AmazonWebServiceRequest, com.amazonaws.AmazonClientException, int):boolean");
        }
    }

    public static RetryPolicy getDefaultRetryPolicy() {
        return new RetryPolicy(DEFAULT_RETRY_CONDITION, DEFAULT_BACKOFF_STRATEGY, 3, true);
    }

    public static RetryPolicy getDynamoDBDefaultRetryPolicy() {
        return new RetryPolicy(DEFAULT_RETRY_CONDITION, DEFAULT_BACKOFF_STRATEGY, 10, true);
    }

    public static RetryPolicy getDefaultRetryPolicyWithCustomMaxRetries(int i) {
        return new RetryPolicy(DEFAULT_RETRY_CONDITION, DEFAULT_BACKOFF_STRATEGY, i, false);
    }

    public static RetryPolicy getDynamoDBDefaultRetryPolicyWithCustomMaxRetries(int i) {
        return new RetryPolicy(DEFAULT_RETRY_CONDITION, DEFAULT_BACKOFF_STRATEGY, i, false);
    }
}
