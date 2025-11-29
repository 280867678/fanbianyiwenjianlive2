package com.amazonaws.http;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.http.HttpResponse;
import java.io.IOException;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.InputStreamEntity;
import org.apache.http.impl.client.DefaultHttpRequestRetryHandler;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;

/* loaded from: classes2.dex */
public class ApacheHttpClient implements HttpClient {

    /* renamed from: a */
    private final HttpClient f6253a;

    /* renamed from: b */
    private HttpParams f6254b = null;

    public ApacheHttpClient(ClientConfiguration clientConfiguration) {
        this.f6253a = new HttpClientFactory().m65977a(clientConfiguration);
        this.f6253a.setHttpRequestRetryHandler(new DefaultHttpRequestRetryHandler(0, false));
        ((SSLSocketFactory) this.f6253a.getConnectionManager().getSchemeRegistry().getScheme("https").getSocketFactory()).setHostnameVerifier(SSLSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    @Override // com.amazonaws.http.HttpClient
    /* renamed from: a */
    public HttpResponse mo65935a(HttpRequest httpRequest) throws IOException {
        Header[] allHeaders;
        HttpResponse execute = this.f6253a.execute(m65987b(httpRequest));
        HttpResponse.Builder a = HttpResponse.m65958f().m65956a(execute.getStatusLine().getStatusCode()).m65954a(execute.getStatusLine().getReasonPhrase()).m65955a(execute.getEntity() != null ? execute.getEntity().getContent() : null);
        for (Header header : execute.getAllHeaders()) {
            a.m65953a(header.getName(), header.getValue());
        }
        return a.m65957a();
    }

    @Override // com.amazonaws.http.HttpClient
    /* renamed from: a */
    public void mo65936a() {
        this.f6253a.getConnectionManager().shutdown();
    }

    /* renamed from: b */
    private HttpUriRequest m65987b(HttpRequest httpRequest) {
        HttpPost httpPost;
        String a = httpRequest.m65974a();
        if ("POST".equals(a)) {
            httpPost = new HttpPost(httpRequest.m65971b());
            if (httpRequest.m65969d() != null) {
                httpPost.setEntity(new InputStreamEntity(httpRequest.m65969d(), httpRequest.m65968e()));
            }
        } else if ("GET".equals(a)) {
            httpPost = new HttpGet(httpRequest.m65971b());
        } else if ("PUT".equals(a)) {
            httpPost = new HttpPut(httpRequest.m65971b());
            if (httpRequest.m65969d() != null) {
                httpPost.setEntity(new InputStreamEntity(httpRequest.m65969d(), httpRequest.m65968e()));
            }
        } else if ("DELETE".equals(a)) {
            httpPost = new HttpDelete(httpRequest.m65971b());
        } else if ("HEAD".equals(a)) {
            httpPost = new HttpHead(httpRequest.m65971b());
        } else {
            throw new UnsupportedOperationException("Unsupported method: " + a);
        }
        if (httpRequest.m65970c() != null && !httpRequest.m65970c().isEmpty()) {
            for (Map.Entry<String, String> entry : httpRequest.m65970c().entrySet()) {
                String key = entry.getKey();
                if (!key.equals("Content-Length") && !key.equals("Host")) {
                    httpPost.addHeader(entry.getKey(), entry.getValue());
                }
            }
        }
        if (this.f6254b == null) {
            this.f6254b = new BasicHttpParams();
            this.f6254b.setParameter("http.protocol.handle-redirects", false);
        }
        httpPost.setParams(this.f6254b);
        return httpPost;
    }
}
