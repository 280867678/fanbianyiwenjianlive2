package org.apache.http.impl.execchain;

import java.io.IOException;
import java.lang.reflect.UndeclaredThrowableException;
import org.apache.http.HttpException;
import org.apache.http.client.BackoffManager;
import org.apache.http.client.ConnectionBackoffStrategy;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpExecutionAware;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class BackoffStrategyExec implements ClientExecChain {

    /* renamed from: a */
    public final ClientExecChain f43908a;

    /* renamed from: b */
    public final ConnectionBackoffStrategy f43909b;

    /* renamed from: c */
    public final BackoffManager f43910c;

    public BackoffStrategyExec(ClientExecChain clientExecChain, ConnectionBackoffStrategy connectionBackoffStrategy, BackoffManager backoffManager) {
        Args.m475a(clientExecChain, "HTTP client request executor");
        Args.m475a(connectionBackoffStrategy, "Connection backoff strategy");
        Args.m475a(backoffManager, "Backoff manager");
        this.f43908a = clientExecChain;
        this.f43909b = connectionBackoffStrategy;
        this.f43910c = backoffManager;
    }

    @Override // org.apache.http.impl.execchain.ClientExecChain
    /* renamed from: a */
    public CloseableHttpResponse mo806a(HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware) throws IOException, HttpException {
        Args.m475a(httpRoute, "HTTP route");
        Args.m475a(httpRequestWrapper, "HTTP request");
        Args.m475a(httpClientContext, "HTTP context");
        try {
            CloseableHttpResponse a = this.f43908a.mo806a(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware);
            if (this.f43909b.mo1438a(a)) {
                this.f43910c.mo1522b(httpRoute);
            } else {
                this.f43910c.mo1523a(httpRoute);
            }
            return a;
        } catch (Exception e) {
            if (this.f43909b.mo1439a(e)) {
                this.f43910c.mo1522b(httpRoute);
            }
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            } else if (e instanceof HttpException) {
                throw ((HttpException) e);
            } else if (e instanceof IOException) {
                throw ((IOException) e);
            } else {
                throw new UndeclaredThrowableException(e);
            }
        }
    }
}
