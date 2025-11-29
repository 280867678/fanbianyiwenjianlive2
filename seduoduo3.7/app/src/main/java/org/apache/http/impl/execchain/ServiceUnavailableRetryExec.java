package org.apache.http.impl.execchain;

import java.io.IOException;
import java.io.InterruptedIOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.client.ServiceUnavailableRetryStrategy;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpExecutionAware;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class ServiceUnavailableRetryExec implements ClientExecChain {

    /* renamed from: a */
    public final Log f43951a = LogFactory.m2191c(ServiceUnavailableRetryExec.class);

    /* renamed from: b */
    public final ClientExecChain f43952b;

    /* renamed from: c */
    public final ServiceUnavailableRetryStrategy f43953c;

    public ServiceUnavailableRetryExec(ClientExecChain clientExecChain, ServiceUnavailableRetryStrategy serviceUnavailableRetryStrategy) {
        Args.m475a(clientExecChain, "HTTP request executor");
        Args.m475a(serviceUnavailableRetryStrategy, "Retry strategy");
        this.f43952b = clientExecChain;
        this.f43953c = serviceUnavailableRetryStrategy;
    }

    @Override // org.apache.http.impl.execchain.ClientExecChain
    /* renamed from: a */
    public CloseableHttpResponse mo806a(HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware) throws IOException, HttpException {
        CloseableHttpResponse a;
        Header[] e = httpRequestWrapper.mo728e();
        int i = 1;
        while (true) {
            a = this.f43952b.mo806a(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware);
            try {
                if (!this.f43953c.mo1475a(a, i, httpClientContext) || !RequestEntityProxy.m816a(httpRequestWrapper)) {
                    break;
                }
                a.close();
                long a2 = this.f43953c.mo1476a();
                if (a2 > 0) {
                    try {
                        Log log = this.f43951a;
                        log.mo2126e("Wait for " + a2);
                        Thread.sleep(a2);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                httpRequestWrapper.mo736a(e);
                i++;
            } catch (RuntimeException e2) {
                a.close();
                throw e2;
            }
        }
        return a;
    }
}
