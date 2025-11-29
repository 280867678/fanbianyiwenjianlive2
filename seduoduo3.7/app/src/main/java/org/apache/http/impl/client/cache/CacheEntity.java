package org.apache.http.impl.client.cache;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class CacheEntity implements HttpEntity, Serializable {

    /* renamed from: a */
    public final HttpCacheEntry f43472a;

    public CacheEntity(HttpCacheEntry httpCacheEntry) {
        this.f43472a = httpCacheEntry;
    }

    @Override // org.apache.http.HttpEntity
    /* renamed from: c */
    public Header mo815c() {
        return this.f43472a.m2076a("Content-Encoding");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.HttpEntity
    /* renamed from: d */
    public boolean mo814d() {
        return false;
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        return this.f43472a.m2069g().mo1210k();
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.f43472a.m2069g().length();
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentType() {
        return this.f43472a.m2076a("Content-Type");
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return true;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return false;
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        Args.m475a(outputStream, "Output stream");
        InputStream k = this.f43472a.m2069g().mo1210k();
        try {
            IOUtils.m1194a(k, outputStream);
        } finally {
            k.close();
        }
    }
}
