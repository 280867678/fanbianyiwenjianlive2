package com.amazonaws.http.impl.client;

import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AWSRequestMetrics$Field;
import java.io.IOException;
import org.apache.http.impl.client.DefaultHttpRequestRetryHandler;
import org.apache.http.protocol.HttpContext;

public final class SdkHttpRequestRetryHandler extends DefaultHttpRequestRetryHandler {
    public static final SdkHttpRequestRetryHandler Singleton = new SdkHttpRequestRetryHandler();

    private SdkHttpRequestRetryHandler() {
    }

    public boolean retryRequest(IOException iOException, int i, HttpContext httpContext) {
        iOException = super.retryRequest(iOException, i, httpContext);
        if (iOException != null) {
            AWSRequestMetrics aWSRequestMetrics = (AWSRequestMetrics) httpContext.getAttribute(AWSRequestMetrics.class.getSimpleName());
            if (aWSRequestMetrics != null) {
                aWSRequestMetrics.incrementCounter(AWSRequestMetrics$Field.HttpClientRetryCount);
            }
        }
        return iOException;
    }
}
