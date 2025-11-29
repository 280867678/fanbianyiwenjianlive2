package org.apache.http.impl.execchain;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.NoHttpResponseException;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.NonRepeatableRequestException;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpExecutionAware;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class RetryExec implements ClientExecChain {

    /* renamed from: a */
    public final Log f43948a = LogFactory.m2191c(RetryExec.class);

    /* renamed from: b */
    public final ClientExecChain f43949b;

    /* renamed from: c */
    public final HttpRequestRetryHandler f43950c;

    public RetryExec(ClientExecChain clientExecChain, HttpRequestRetryHandler httpRequestRetryHandler) {
        Args.m475a(clientExecChain, "HTTP request executor");
        Args.m475a(httpRequestRetryHandler, "HTTP request retry handler");
        this.f43949b = clientExecChain;
        this.f43950c = httpRequestRetryHandler;
    }

    @Override // org.apache.http.impl.execchain.ClientExecChain
    /* renamed from: a */
    public CloseableHttpResponse mo806a(HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware) throws IOException, HttpException {
        Args.m475a(httpRoute, "HTTP route");
        Args.m475a(httpRequestWrapper, "HTTP request");
        Args.m475a(httpClientContext, "HTTP context");
        Header[] e = httpRequestWrapper.mo728e();
        int i = 1;
        while (true) {
            try {
                return this.f43949b.mo806a(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware);
            } catch (IOException e2) {
                if (httpExecutionAware != null && httpExecutionAware.mo1434g()) {
                    this.f43948a.mo2143a("Request has been aborted");
                    throw e2;
                } else if (this.f43950c.retryRequest(e2, i, httpClientContext)) {
                    if (this.f43948a.mo2129d()) {
                        Log log = this.f43948a;
                        log.mo2136b("I/O exception (" + e2.getClass().getName() + ") caught when processing request to " + httpRoute + ": " + e2.getMessage());
                    }
                    if (this.f43948a.mo2133c()) {
                        this.f43948a.mo2135b(e2.getMessage(), e2);
                    }
                    if (RequestEntityProxy.m816a(httpRequestWrapper)) {
                        httpRequestWrapper.mo736a(e);
                        if (this.f43948a.mo2129d()) {
                            Log log2 = this.f43948a;
                            log2.mo2136b("Retrying request to " + httpRoute);
                        }
                        i++;
                    } else {
                        this.f43948a.mo2143a("Cannot retry non-repeatable request");
                        throw new NonRepeatableRequestException("Cannot retry request with a non-repeatable request entity", e2);
                    }
                } else if (e2 instanceof NoHttpResponseException) {
                    NoHttpResponseException noHttpResponseException = new NoHttpResponseException(httpRoute.mo1830e().m2110g() + " failed to respond");
                    noHttpResponseException.setStackTrace(e2.getStackTrace());
                    throw noHttpResponseException;
                } else {
                    throw e2;
                }
            }
        }
    }
}
