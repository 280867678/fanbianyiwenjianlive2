package org.apache.http.impl.execchain;

import java.net.URI;
import java.net.URISyntaxException;
import org.apache.commons.logging.Log;
import org.apache.http.ConnectionReuseStrategy;
import org.apache.http.HttpHost;
import org.apache.http.ProtocolException;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.client.utils.URIUtils;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.conn.HttpClientConnectionManager;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.protocol.HttpProcessor;
import org.apache.http.protocol.HttpRequestExecutor;

/* loaded from: classes3.dex */
public class MinimalClientExec implements ClientExecChain {

    /* renamed from: a */
    public final Log f43932a;

    /* renamed from: b */
    public final HttpRequestExecutor f43933b;

    /* renamed from: c */
    public final HttpClientConnectionManager f43934c;

    /* renamed from: d */
    public final ConnectionReuseStrategy f43935d;

    /* renamed from: e */
    public final ConnectionKeepAliveStrategy f43936e;

    /* renamed from: f */
    public final HttpProcessor f43937f;

    /* renamed from: a */
    public static void m821a(HttpRequestWrapper httpRequestWrapper, HttpRoute httpRoute, boolean z) throws ProtocolException {
        URI uri;
        try {
            URI j = httpRequestWrapper.mo1433j();
            if (j != null) {
                if (j.isAbsolute()) {
                    uri = URIUtils.m1918a(j, (HttpHost) null, z ? URIUtils.f42769d : URIUtils.f42767b);
                } else {
                    uri = URIUtils.m1915c(j);
                }
                httpRequestWrapper.m2001a(uri);
            }
        } catch (URISyntaxException e) {
            throw new ProtocolException("Invalid URI: " + httpRequestWrapper.mo702h().getUri(), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4 A[Catch: Error -> 0x0112, RuntimeException -> 0x0119, IOException -> 0x011e, HttpException -> 0x0123, ConnectionShutdownException -> 0x0128, TryCatch #3 {IOException -> 0x011e, Error -> 0x0112, ConnectionShutdownException -> 0x0128, RuntimeException -> 0x0119, HttpException -> 0x0123, blocks: (B:17:0x0057, B:19:0x005d, B:20:0x0061, B:21:0x0069, B:22:0x006a, B:24:0x0070, B:28:0x007a, B:29:0x0082, B:31:0x0088, B:32:0x008b, B:34:0x0093, B:36:0x009f, B:39:0x00b4, B:40:0x00b8, B:42:0x00e4, B:43:0x00f3, B:44:0x00f6, B:46:0x00fc, B:49:0x0103, B:51:0x0109), top: B:79:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e4 A[Catch: Error -> 0x0112, RuntimeException -> 0x0119, IOException -> 0x011e, HttpException -> 0x0123, ConnectionShutdownException -> 0x0128, TryCatch #3 {IOException -> 0x011e, Error -> 0x0112, ConnectionShutdownException -> 0x0128, RuntimeException -> 0x0119, HttpException -> 0x0123, blocks: (B:17:0x0057, B:19:0x005d, B:20:0x0061, B:21:0x0069, B:22:0x006a, B:24:0x0070, B:28:0x007a, B:29:0x0082, B:31:0x0088, B:32:0x008b, B:34:0x0093, B:36:0x009f, B:39:0x00b4, B:40:0x00b8, B:42:0x00e4, B:43:0x00f3, B:44:0x00f6, B:46:0x00fc, B:49:0x0103, B:51:0x0109), top: B:79:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f3 A[Catch: Error -> 0x0112, RuntimeException -> 0x0119, IOException -> 0x011e, HttpException -> 0x0123, ConnectionShutdownException -> 0x0128, TryCatch #3 {IOException -> 0x011e, Error -> 0x0112, ConnectionShutdownException -> 0x0128, RuntimeException -> 0x0119, HttpException -> 0x0123, blocks: (B:17:0x0057, B:19:0x005d, B:20:0x0061, B:21:0x0069, B:22:0x006a, B:24:0x0070, B:28:0x007a, B:29:0x0082, B:31:0x0088, B:32:0x008b, B:34:0x0093, B:36:0x009f, B:39:0x00b4, B:40:0x00b8, B:42:0x00e4, B:43:0x00f3, B:44:0x00f6, B:46:0x00fc, B:49:0x0103, B:51:0x0109), top: B:79:0x0057 }] */
    @Override // org.apache.http.impl.execchain.ClientExecChain
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.apache.http.client.methods.CloseableHttpResponse mo806a(org.apache.http.conn.routing.HttpRoute r8, org.apache.http.client.methods.HttpRequestWrapper r9, org.apache.http.client.protocol.HttpClientContext r10, org.apache.http.client.methods.HttpExecutionAware r11) throws java.io.IOException, org.apache.http.HttpException {
        /*
            Method dump skipped, instructions count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.execchain.MinimalClientExec.mo806a(org.apache.http.conn.routing.HttpRoute, org.apache.http.client.methods.HttpRequestWrapper, org.apache.http.client.protocol.HttpClientContext, org.apache.http.client.methods.HttpExecutionAware):org.apache.http.client.methods.CloseableHttpResponse");
    }
}
