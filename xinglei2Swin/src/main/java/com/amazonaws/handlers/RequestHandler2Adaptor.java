package com.amazonaws.handlers;

import com.amazonaws.Request;
import com.amazonaws.Response;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.TimingInfo;

final class RequestHandler2Adaptor extends RequestHandler2 {
    private final RequestHandler old;

    RequestHandler2Adaptor(RequestHandler requestHandler) {
        if (requestHandler != null) {
            this.old = requestHandler;
            return;
        }
        throw new IllegalArgumentException();
    }

    public void beforeRequest(Request<?> request) {
        this.old.beforeRequest(request);
    }

    public void afterResponse(Request<?> request, Response<?> response) {
        TimingInfo timingInfo = null;
        AWSRequestMetrics aWSRequestMetrics = request == null ? null : request.getAWSRequestMetrics();
        if (response == null) {
            response = null;
        } else {
            response = response.getAwsResponse();
        }
        if (aWSRequestMetrics != null) {
            timingInfo = aWSRequestMetrics.getTimingInfo();
        }
        this.old.afterResponse(request, response, timingInfo);
    }

    public void afterError(Request<?> request, Response<?> response, Exception exception) {
        this.old.afterError(request, exception);
    }

    public int hashCode() {
        return this.old.hashCode();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RequestHandler2Adaptor)) {
            return null;
        }
        return this.old.equals(((RequestHandler2Adaptor) obj).old);
    }
}
