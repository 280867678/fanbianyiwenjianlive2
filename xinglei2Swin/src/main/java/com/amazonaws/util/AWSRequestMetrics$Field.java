package com.amazonaws.util;

import com.amazonaws.metrics.RequestMetricType;

public enum AWSRequestMetrics$Field implements RequestMetricType {
    AWSErrorCode,
    AWSRequestID,
    BytesProcessed,
    ClientExecuteTime,
    CredentialsRequestTime,
    Exception,
    HttpRequestTime,
    RedirectLocation,
    RequestMarshallTime,
    RequestSigningTime,
    ResponseProcessingTime,
    RequestCount,
    RetryCount,
    HttpClientRetryCount,
    HttpClientSendRequestTime,
    HttpClientReceiveResponseTime,
    HttpClientPoolAvailableCount,
    HttpClientPoolLeasedCount,
    HttpClientPoolPendingCount,
    RetryPauseTime,
    ServiceEndpoint,
    ServiceName,
    StatusCode
}
