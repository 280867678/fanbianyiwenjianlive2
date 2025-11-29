package com.amazonaws.http.protocol;

import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AWSRequestMetrics$Field;
import java.io.IOException;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.protocol.HttpContext;
import org.apache.http.protocol.HttpRequestExecutor;

public class SdkHttpRequestExecutor extends HttpRequestExecutor {
    protected HttpResponse doSendRequest(HttpRequest httpRequest, HttpClientConnection httpClientConnection, HttpContext httpContext) throws IOException, HttpException {
        AWSRequestMetrics aWSRequestMetrics = (AWSRequestMetrics) httpContext.getAttribute(AWSRequestMetrics.class.getSimpleName());
        if (aWSRequestMetrics == null) {
            return super.doSendRequest(httpRequest, httpClientConnection, httpContext);
        }
        aWSRequestMetrics.startEvent(AWSRequestMetrics$Field.HttpClientSendRequestTime);
        try {
            httpRequest = super.doSendRequest(httpRequest, httpClientConnection, httpContext);
            return httpRequest;
        } finally {
            aWSRequestMetrics.endEvent(AWSRequestMetrics$Field.HttpClientSendRequestTime);
        }
    }

    protected HttpResponse doReceiveResponse(HttpRequest httpRequest, HttpClientConnection httpClientConnection, HttpContext httpContext) throws HttpException, IOException {
        AWSRequestMetrics aWSRequestMetrics = (AWSRequestMetrics) httpContext.getAttribute(AWSRequestMetrics.class.getSimpleName());
        if (aWSRequestMetrics == null) {
            return super.doReceiveResponse(httpRequest, httpClientConnection, httpContext);
        }
        aWSRequestMetrics.startEvent(AWSRequestMetrics$Field.HttpClientReceiveResponseTime);
        try {
            httpRequest = super.doReceiveResponse(httpRequest, httpClientConnection, httpContext);
            return httpRequest;
        } finally {
            aWSRequestMetrics.endEvent(AWSRequestMetrics$Field.HttpClientReceiveResponseTime);
        }
    }
}
