package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class HttpRequestExecutor {

    /* renamed from: a */
    public final int f44183a;

    public HttpRequestExecutor(int i) {
        Args.m471b(i, "Wait for continue time");
        this.f44183a = i;
    }

    /* renamed from: a */
    public boolean m500a(HttpRequest httpRequest, HttpResponse httpResponse) {
        int d;
        return ("HEAD".equalsIgnoreCase(httpRequest.mo702h().getMethod()) || (d = httpResponse.mo696f().mo679d()) < 200 || d == 204 || d == 304 || d == 205) ? false : true;
    }

    /* renamed from: b */
    public HttpResponse m497b(HttpRequest httpRequest, HttpClientConnection httpClientConnection, HttpContext httpContext) throws IOException, HttpException {
        Args.m475a(httpRequest, "HTTP request");
        Args.m475a(httpClientConnection, "Client connection");
        Args.m475a(httpContext, "HTTP context");
        httpContext.mo488a("http.connection", httpClientConnection);
        httpContext.mo488a("http.request_sent", Boolean.FALSE);
        httpClientConnection.sendRequestHeader(httpRequest);
        HttpResponse httpResponse = null;
        if (httpRequest instanceof HttpEntityEnclosingRequest) {
            boolean z = true;
            ProtocolVersion c = httpRequest.mo702h().mo681c();
            HttpEntityEnclosingRequest httpEntityEnclosingRequest = (HttpEntityEnclosingRequest) httpRequest;
            if (httpEntityEnclosingRequest.mo703i() && !c.m2104c(HttpVersion.f42565e)) {
                httpClientConnection.flush();
                if (httpClientConnection.mo1029c(this.f44183a)) {
                    HttpResponse E = httpClientConnection.mo1039E();
                    if (m500a(httpRequest, E)) {
                        httpClientConnection.mo1034a(E);
                    }
                    int d = E.mo696f().mo679d();
                    if (d >= 200) {
                        z = false;
                        httpResponse = E;
                    } else if (d != 100) {
                        throw new ProtocolException("Unexpected response: " + E.mo696f());
                    }
                }
            }
            if (z) {
                httpClientConnection.sendRequestEntity(httpEntityEnclosingRequest);
            }
        }
        httpClientConnection.flush();
        httpContext.mo488a("http.request_sent", Boolean.TRUE);
        return httpResponse;
    }

    /* renamed from: c */
    public HttpResponse m496c(HttpRequest httpRequest, HttpClientConnection httpClientConnection, HttpContext httpContext) throws IOException, HttpException {
        Args.m475a(httpRequest, "HTTP request");
        Args.m475a(httpClientConnection, "Client connection");
        Args.m475a(httpContext, "HTTP context");
        try {
            HttpResponse b = m497b(httpRequest, httpClientConnection, httpContext);
            return b == null ? m501a(httpRequest, httpClientConnection, httpContext) : b;
        } catch (IOException e) {
            m502a(httpClientConnection);
            throw e;
        } catch (RuntimeException e2) {
            m502a(httpClientConnection);
            throw e2;
        } catch (HttpException e3) {
            m502a(httpClientConnection);
            throw e3;
        }
    }

    public HttpRequestExecutor() {
        this(3000);
    }

    /* renamed from: a */
    public static void m502a(HttpClientConnection httpClientConnection) {
        try {
            httpClientConnection.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: a */
    public void m499a(HttpRequest httpRequest, HttpProcessor httpProcessor, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpRequest, "HTTP request");
        Args.m475a(httpProcessor, "HTTP processor");
        Args.m475a(httpContext, "HTTP context");
        httpContext.mo488a("http.request", httpRequest);
        httpProcessor.process(httpRequest, httpContext);
    }

    /* renamed from: a */
    public HttpResponse m501a(HttpRequest httpRequest, HttpClientConnection httpClientConnection, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpRequest, "HTTP request");
        Args.m475a(httpClientConnection, "Client connection");
        Args.m475a(httpContext, "HTTP context");
        HttpResponse httpResponse = null;
        int i = 0;
        while (true) {
            if (httpResponse != null && i >= 200) {
                return httpResponse;
            }
            httpResponse = httpClientConnection.mo1039E();
            i = httpResponse.mo696f().mo679d();
            if (i < 100) {
                throw new ProtocolException("Invalid response: " + httpResponse.mo696f());
            } else if (m500a(httpRequest, httpResponse)) {
                httpClientConnection.mo1034a(httpResponse);
            }
        }
    }

    /* renamed from: a */
    public void m498a(HttpResponse httpResponse, HttpProcessor httpProcessor, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpResponse, "HTTP response");
        Args.m475a(httpProcessor, "HTTP processor");
        Args.m475a(httpContext, "HTTP context");
        httpContext.mo488a("http.response", httpResponse);
        httpProcessor.mo490a(httpResponse, httpContext);
    }
}
