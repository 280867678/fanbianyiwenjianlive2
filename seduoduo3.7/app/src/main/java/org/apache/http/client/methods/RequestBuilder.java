package org.apache.http.client.methods;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.List;
import org.apache.http.Consts;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpRequest;
import org.apache.http.NameValuePair;
import org.apache.http.ProtocolVersion;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.entity.ContentType;
import org.apache.http.message.HeaderGroup;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class RequestBuilder {

    /* renamed from: a */
    public String f42723a;

    /* renamed from: b */
    public Charset f42724b;

    /* renamed from: c */
    public ProtocolVersion f42725c;

    /* renamed from: d */
    public URI f42726d;

    /* renamed from: e */
    public HeaderGroup f42727e;

    /* renamed from: f */
    public HttpEntity f42728f;

    /* renamed from: g */
    public List<NameValuePair> f42729g;

    /* renamed from: h */
    public RequestConfig f42730h;

    /* loaded from: classes3.dex */
    static class InternalEntityEclosingRequest extends HttpEntityEnclosingRequestBase {

        /* renamed from: h */
        public final String f42731h;

        public InternalEntityEclosingRequest(String str) {
            this.f42731h = str;
        }

        @Override // org.apache.http.client.methods.HttpRequestBase, org.apache.http.client.methods.HttpUriRequest
        public String getMethod() {
            return this.f42731h;
        }
    }

    /* loaded from: classes3.dex */
    static class InternalRequest extends HttpRequestBase {

        /* renamed from: g */
        public final String f42732g;

        public InternalRequest(String str) {
            this.f42732g = str;
        }

        @Override // org.apache.http.client.methods.HttpRequestBase, org.apache.http.client.methods.HttpUriRequest
        public String getMethod() {
            return this.f42732g;
        }
    }

    public RequestBuilder(String str) {
        this.f42724b = Consts.f42554a;
        this.f42723a = str;
    }

    /* renamed from: a */
    public static RequestBuilder m1993a(HttpRequest httpRequest) {
        Args.m475a(httpRequest, "HTTP request");
        RequestBuilder requestBuilder = new RequestBuilder();
        requestBuilder.m1992b(httpRequest);
        return requestBuilder;
    }

    /* renamed from: b */
    public final RequestBuilder m1992b(HttpRequest httpRequest) {
        if (httpRequest == null) {
            return this;
        }
        this.f42723a = httpRequest.mo702h().getMethod();
        this.f42725c = httpRequest.mo702h().mo681c();
        if (this.f42727e == null) {
            this.f42727e = new HeaderGroup();
        }
        this.f42727e.m660c();
        this.f42727e.m663a(httpRequest.mo728e());
        this.f42729g = null;
        this.f42728f = null;
        if (httpRequest instanceof HttpEntityEnclosingRequest) {
            HttpEntity a = ((HttpEntityEnclosingRequest) httpRequest).mo705a();
            ContentType a2 = ContentType.m1736a(a);
            if (a2 == null || !a2.m1731c().equals(ContentType.f42942b.m1731c())) {
                this.f42728f = a;
            } else {
                try {
                    List<NameValuePair> a3 = URLEncodedUtils.m1902a(a);
                    if (!a3.isEmpty()) {
                        this.f42729g = a3;
                    }
                } catch (IOException unused) {
                }
            }
        }
        if (httpRequest instanceof HttpUriRequest) {
            this.f42726d = ((HttpUriRequest) httpRequest).mo1433j();
        } else {
            this.f42726d = URI.create(httpRequest.mo702h().getUri());
        }
        if (httpRequest instanceof Configurable) {
            this.f42730h = ((Configurable) httpRequest).mo1445S();
        } else {
            this.f42730h = null;
        }
        return this;
    }

    public String toString() {
        return "RequestBuilder [method=" + this.f42723a + ", charset=" + this.f42724b + ", version=" + this.f42725c + ", uri=" + this.f42726d + ", headerGroup=" + this.f42727e + ", entity=" + this.f42728f + ", parameters=" + this.f42729g + ", config=" + this.f42730h + "]";
    }

    /* renamed from: a */
    public RequestBuilder m1994a(URI uri) {
        this.f42726d = uri;
        return this;
    }

    public RequestBuilder() {
        this(null);
    }

    /* renamed from: a */
    public HttpUriRequest m1995a() {
        HttpRequestBase httpRequestBase;
        URI uri = this.f42726d;
        if (uri == null) {
            uri = URI.create("/");
        }
        HttpEntity httpEntity = this.f42728f;
        List<NameValuePair> list = this.f42729g;
        if (list != null && !list.isEmpty()) {
            if (httpEntity != null || (!"POST".equalsIgnoreCase(this.f42723a) && !"PUT".equalsIgnoreCase(this.f42723a))) {
                try {
                    uri = new URIBuilder(uri).m1943a(this.f42724b).m1942a(this.f42729g).m1949a();
                } catch (URISyntaxException unused) {
                }
            } else {
                List<NameValuePair> list2 = this.f42729g;
                Charset charset = this.f42724b;
                if (charset == null) {
                    charset = HTTP.f44174a;
                }
                httpEntity = new UrlEncodedFormEntity(list2, charset);
            }
        }
        if (httpEntity == null) {
            httpRequestBase = new InternalRequest(this.f42723a);
        } else {
            InternalEntityEclosingRequest internalEntityEclosingRequest = new InternalEntityEclosingRequest(this.f42723a);
            internalEntityEclosingRequest.mo704a(httpEntity);
            httpRequestBase = internalEntityEclosingRequest;
        }
        httpRequestBase.m2003a(this.f42725c);
        httpRequestBase.m2004a(uri);
        HeaderGroup headerGroup = this.f42727e;
        if (headerGroup != null) {
            httpRequestBase.mo736a(headerGroup.m657d());
        }
        httpRequestBase.m2002a(this.f42730h);
        return httpRequestBase;
    }
}
