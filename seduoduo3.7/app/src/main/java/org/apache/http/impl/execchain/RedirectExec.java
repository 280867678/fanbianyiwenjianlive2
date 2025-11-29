package org.apache.http.impl.execchain;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.client.RedirectStrategy;
import org.apache.http.conn.routing.HttpRoutePlanner;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class RedirectExec implements ClientExecChain {

    /* renamed from: a */
    public final Log f43941a = LogFactory.m2191c(RedirectExec.class);

    /* renamed from: b */
    public final ClientExecChain f43942b;

    /* renamed from: c */
    public final RedirectStrategy f43943c;

    /* renamed from: d */
    public final HttpRoutePlanner f43944d;

    public RedirectExec(ClientExecChain clientExecChain, HttpRoutePlanner httpRoutePlanner, RedirectStrategy redirectStrategy) {
        Args.m475a(clientExecChain, "HTTP client request executor");
        Args.m475a(httpRoutePlanner, "HTTP route planner");
        Args.m475a(redirectStrategy, "HTTP redirect strategy");
        this.f43942b = clientExecChain;
        this.f43944d = httpRoutePlanner;
        this.f43943c = redirectStrategy;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x011a, code lost:
        return r4;
     */
    /* JADX WARN: Finally extract failed */
    @Override // org.apache.http.impl.execchain.ClientExecChain
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.apache.http.client.methods.CloseableHttpResponse mo806a(org.apache.http.conn.routing.HttpRoute r10, org.apache.http.client.methods.HttpRequestWrapper r11, org.apache.http.client.protocol.HttpClientContext r12, org.apache.http.client.methods.HttpExecutionAware r13) throws java.io.IOException, org.apache.http.HttpException {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.execchain.RedirectExec.mo806a(org.apache.http.conn.routing.HttpRoute, org.apache.http.client.methods.HttpRequestWrapper, org.apache.http.client.protocol.HttpClientContext, org.apache.http.client.methods.HttpExecutionAware):org.apache.http.client.methods.CloseableHttpResponse");
    }
}
