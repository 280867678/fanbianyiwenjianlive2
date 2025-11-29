package org.apache.http.entity;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class HttpEntityWrapper implements HttpEntity {

    /* renamed from: a */
    public HttpEntity f42969a;

    public HttpEntityWrapper(HttpEntity httpEntity) {
        Args.m475a(httpEntity, "Wrapped entity");
        this.f42969a = httpEntity;
    }

    @Override // org.apache.http.HttpEntity
    /* renamed from: c */
    public Header mo815c() {
        return this.f42969a.mo815c();
    }

    @Override // org.apache.http.HttpEntity
    /* renamed from: d */
    public boolean mo814d() {
        return this.f42969a.mo814d();
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        return this.f42969a.getContent();
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.f42969a.getContentLength();
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentType() {
        return this.f42969a.getContentType();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return this.f42969a.isRepeatable();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return this.f42969a.isStreaming();
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        this.f42969a.writeTo(outputStream);
    }
}
