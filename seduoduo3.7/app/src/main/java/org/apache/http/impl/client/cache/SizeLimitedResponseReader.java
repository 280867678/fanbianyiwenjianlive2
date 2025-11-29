package org.apache.http.impl.client.cache;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Proxy;
import org.apache.http.HttpEntity;
import org.apache.http.HttpRequest;
import org.apache.http.client.cache.InputLimit;
import org.apache.http.client.cache.Resource;
import org.apache.http.client.cache.ResourceFactory;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.message.BasicHttpResponse;

/* loaded from: classes3.dex */
public class SizeLimitedResponseReader {

    /* renamed from: a */
    public final ResourceFactory f43590a;

    /* renamed from: b */
    public final long f43591b;

    /* renamed from: c */
    public final HttpRequest f43592c;

    /* renamed from: d */
    public final CloseableHttpResponse f43593d;

    /* renamed from: e */
    public InputStream f43594e;

    /* renamed from: f */
    public InputLimit f43595f;

    /* renamed from: g */
    public Resource f43596g;

    /* renamed from: h */
    public boolean f43597h;

    public SizeLimitedResponseReader(ResourceFactory resourceFactory, long j, HttpRequest httpRequest, CloseableHttpResponse closeableHttpResponse) {
        this.f43590a = resourceFactory;
        this.f43591b = j;
        this.f43592c = httpRequest;
        this.f43593d = closeableHttpResponse;
    }

    /* renamed from: b */
    public final void m1146b() {
        if (!this.f43597h) {
            throw new IllegalStateException("Response has not been consumed");
        }
    }

    /* renamed from: c */
    public final void m1145c() {
        if (this.f43597h) {
            throw new IllegalStateException("Response has already been consumed");
        }
    }

    /* renamed from: d */
    public CloseableHttpResponse m1144d() throws IOException {
        m1146b();
        BasicHttpResponse basicHttpResponse = new BasicHttpResponse(this.f43593d.mo696f());
        basicHttpResponse.mo736a(this.f43593d.mo728e());
        CombinedEntity combinedEntity = new CombinedEntity(this.f43596g, this.f43594e);
        HttpEntity a = this.f43593d.mo701a();
        if (a != null) {
            combinedEntity.m1744b(a.getContentType());
            combinedEntity.m1747a(a.mo815c());
            combinedEntity.m1746a(a.mo814d());
        }
        basicHttpResponse.mo699a(combinedEntity);
        return (CloseableHttpResponse) Proxy.newProxyInstance(ResponseProxyHandler.class.getClassLoader(), new Class[]{CloseableHttpResponse.class}, new ResponseProxyHandler(basicHttpResponse) { // from class: org.apache.http.impl.client.cache.SizeLimitedResponseReader.1
            @Override // org.apache.http.impl.client.cache.ResponseProxyHandler
            /* renamed from: a */
            public void mo1140a() throws IOException {
                SizeLimitedResponseReader.this.f43593d.close();
            }
        });
    }

    /* renamed from: e */
    public Resource m1143e() {
        m1146b();
        return this.f43596g;
    }

    /* renamed from: f */
    public boolean m1142f() {
        m1146b();
        return this.f43595f.m2061b();
    }

    /* renamed from: g */
    public void m1141g() throws IOException {
        if (!this.f43597h) {
            m1148a();
        }
    }

    /* renamed from: a */
    public final void m1148a() throws IOException {
        m1145c();
        this.f43597h = true;
        this.f43595f = new InputLimit(this.f43591b);
        HttpEntity a = this.f43593d.mo701a();
        if (a != null) {
            String uri = this.f43592c.mo702h().getUri();
            this.f43594e = a.getContent();
            try {
                this.f43596g = this.f43590a.mo1209a(uri, this.f43594e, this.f43595f);
            } finally {
                if (!this.f43595f.m2061b()) {
                    this.f43594e.close();
                }
            }
        }
    }
}
