package org.apache.http.impl.client;

import org.apache.http.HttpVersion;
import org.apache.http.client.protocol.RequestAddCookies;
import org.apache.http.client.protocol.RequestAuthCache;
import org.apache.http.client.protocol.RequestClientConnControl;
import org.apache.http.client.protocol.RequestDefaultHeaders;
import org.apache.http.client.protocol.RequestProxyAuthentication;
import org.apache.http.client.protocol.RequestTargetAuthentication;
import org.apache.http.client.protocol.ResponseProcessCookies;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.params.SyncBasicHttpParams;
import org.apache.http.protocol.BasicHttpProcessor;
import org.apache.http.protocol.HTTP;
import org.apache.http.protocol.RequestContent;
import org.apache.http.protocol.RequestExpectContinue;
import org.apache.http.protocol.RequestTargetHost;
import org.apache.http.protocol.RequestUserAgent;
import org.apache.http.util.VersionInfo;

@Deprecated
/* loaded from: classes3.dex */
public class DefaultHttpClient extends AbstractHttpClient {
    public DefaultHttpClient(ClientConnectionManager clientConnectionManager, HttpParams httpParams) {
        super(clientConnectionManager, httpParams);
    }

    public static void setDefaultHttpParams(HttpParams httpParams) {
        HttpProtocolParams.m608a(httpParams, HttpVersion.f42566f);
        HttpProtocolParams.m609a(httpParams, HTTP.f44174a.name());
        HttpConnectionParams.m626b(httpParams, true);
        HttpConnectionParams.m624c(httpParams, 8192);
        HttpProtocolParams.m605b(httpParams, VersionInfo.m422a("Apache-HttpClient", "org.apache.http.client", DefaultHttpClient.class));
    }

    @Override // org.apache.http.impl.client.AbstractHttpClient
    public HttpParams createHttpParams() {
        SyncBasicHttpParams syncBasicHttpParams = new SyncBasicHttpParams();
        setDefaultHttpParams(syncBasicHttpParams);
        return syncBasicHttpParams;
    }

    @Override // org.apache.http.impl.client.AbstractHttpClient
    public BasicHttpProcessor createHttpProcessor() {
        BasicHttpProcessor basicHttpProcessor = new BasicHttpProcessor();
        basicHttpProcessor.m542a(new RequestDefaultHeaders());
        basicHttpProcessor.m542a(new RequestContent());
        basicHttpProcessor.m542a(new RequestTargetHost());
        basicHttpProcessor.m542a(new RequestClientConnControl());
        basicHttpProcessor.m542a(new RequestUserAgent());
        basicHttpProcessor.m542a(new RequestExpectContinue());
        basicHttpProcessor.m542a(new RequestAddCookies());
        basicHttpProcessor.m540a(new ResponseProcessCookies());
        basicHttpProcessor.m542a(new RequestAuthCache());
        basicHttpProcessor.m542a(new RequestTargetAuthentication());
        basicHttpProcessor.m542a(new RequestProxyAuthentication());
        return basicHttpProcessor;
    }

    public DefaultHttpClient(ClientConnectionManager clientConnectionManager) {
        super(clientConnectionManager, null);
    }

    public DefaultHttpClient(HttpParams httpParams) {
        super(null, httpParams);
    }

    public DefaultHttpClient() {
        super(null, null);
    }
}
