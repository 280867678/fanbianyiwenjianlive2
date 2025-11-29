package com.amazonaws.http;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.http.HttpResponse.Builder;
import java.io.IOException;
import java.util.Map.Entry;
import org.apache.http.Header;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.InputStreamEntity;
import org.apache.http.impl.client.AbstractHttpClient;
import org.apache.http.impl.client.DefaultHttpRequestRetryHandler;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;
import org.eclipse.jetty.http.HttpMethods;

public class ApacheHttpClient implements HttpClient {
    private final HttpClient httpClient;
    private HttpParams params = null;

    public ApacheHttpClient(ClientConfiguration clientConfiguration) {
        this.httpClient = new HttpClientFactory().createHttpClient(clientConfiguration);
        ((AbstractHttpClient) this.httpClient).setHttpRequestRetryHandler(new DefaultHttpRequestRetryHandler(0, false));
        ((SSLSocketFactory) this.httpClient.getConnectionManager().getSchemeRegistry().getScheme("https").getSocketFactory()).setHostnameVerifier(SSLSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER);
    }

    public HttpResponse execute(HttpRequest httpRequest) throws IOException {
        httpRequest = this.httpClient.execute(createHttpRequest(httpRequest));
        Builder content = HttpResponse.builder().statusCode(httpRequest.getStatusLine().getStatusCode()).statusText(httpRequest.getStatusLine().getReasonPhrase()).content(httpRequest.getEntity() != null ? httpRequest.getEntity().getContent() : null);
        for (Header header : httpRequest.getAllHeaders()) {
            content.header(header.getName(), header.getValue());
        }
        return content.build();
    }

    public void shutdown() {
        this.httpClient.getConnectionManager().shutdown();
    }

    private HttpUriRequest createHttpRequest(HttpRequest httpRequest) {
        HttpUriRequest httpPost;
        String method = httpRequest.getMethod();
        if (HttpMethods.POST.equals(method)) {
            httpPost = new HttpPost(httpRequest.getUri());
            if (httpRequest.getContent() != null) {
                httpPost.setEntity(new InputStreamEntity(httpRequest.getContent(), httpRequest.getContentLength()));
            }
        } else if (HttpMethods.GET.equals(method)) {
            httpPost = new HttpGet(httpRequest.getUri());
        } else if (HttpMethods.PUT.equals(method)) {
            httpPost = new HttpPut(httpRequest.getUri());
            if (httpRequest.getContent() != null) {
                httpPost.setEntity(new InputStreamEntity(httpRequest.getContent(), httpRequest.getContentLength()));
            }
        } else if (HttpMethods.DELETE.equals(method)) {
            httpPost = new HttpDelete(httpRequest.getUri());
        } else if ("HEAD".equals(method)) {
            httpPost = new HttpHead(httpRequest.getUri());
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unsupported method: ");
            stringBuilder.append(method);
            throw new UnsupportedOperationException(stringBuilder.toString());
        }
        if (!(httpRequest.getHeaders() == null || httpRequest.getHeaders().isEmpty())) {
            for (Entry entry : httpRequest.getHeaders().entrySet()) {
                String str = (String) entry.getKey();
                if (!str.equals("Content-Length")) {
                    if (!str.equals("Host")) {
                        httpPost.addHeader((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
        }
        if (this.params == null) {
            this.params = new BasicHttpParams();
            this.params.setParameter("http.protocol.handle-redirects", Boolean.valueOf(false));
        }
        httpPost.setParams(this.params);
        return httpPost;
    }
}
