package com.amazonaws.http.impl.client;

import java.io.IOException;
import org.apache.http.impl.client.DefaultHttpRequestRetryHandler;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes2.dex */
public final class HttpRequestNoRetryHandler extends DefaultHttpRequestRetryHandler {

    /* renamed from: a */
    public static final HttpRequestNoRetryHandler f6342a = new HttpRequestNoRetryHandler();

    public boolean retryRequest(IOException iOException, int i, HttpContext httpContext) {
        return false;
    }

    private HttpRequestNoRetryHandler() {
    }
}
