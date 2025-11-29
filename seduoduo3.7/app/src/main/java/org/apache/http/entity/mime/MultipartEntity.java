package org.apache.http.entity.mime;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import org.apache.http.Header;
import org.apache.http.HttpEntity;

@Deprecated
/* loaded from: classes3.dex */
public class MultipartEntity implements HttpEntity {

    /* renamed from: a */
    public static final char[] f42999a = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    /* renamed from: b */
    public final MultipartEntityBuilder f43000b;

    /* renamed from: c */
    public volatile MultipartFormEntity f43001c;

    public MultipartEntity(HttpMultipartMode httpMultipartMode, String str, Charset charset) {
        this.f43000b = new MultipartEntityBuilder().m1707a(httpMultipartMode).m1708a(charset == null ? MIME.f42995a : charset).m1709a(str);
        this.f43001c = null;
    }

    /* renamed from: a */
    public final MultipartFormEntity m1711a() {
        if (this.f43001c == null) {
            this.f43001c = this.f43000b.m1710a();
        }
        return this.f43001c;
    }

    @Override // org.apache.http.HttpEntity
    /* renamed from: c */
    public Header mo815c() {
        return m1711a().mo815c();
    }

    @Override // org.apache.http.HttpEntity
    /* renamed from: d */
    public boolean mo814d() {
        return m1711a().mo814d();
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IOException, UnsupportedOperationException {
        throw new UnsupportedOperationException("Multipart form entity does not implement #getContent()");
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return m1711a().getContentLength();
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentType() {
        return m1711a().getContentType();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return m1711a().isRepeatable();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return m1711a().isStreaming();
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        m1711a().writeTo(outputStream);
    }

    public MultipartEntity() {
        this(HttpMultipartMode.STRICT, null, null);
    }
}
