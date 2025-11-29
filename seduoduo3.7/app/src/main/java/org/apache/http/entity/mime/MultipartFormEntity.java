package org.apache.http.entity.mime;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.ContentTooLongException;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.entity.ContentType;
import org.apache.http.message.BasicHeader;

/* loaded from: classes3.dex */
public class MultipartFormEntity implements HttpEntity {

    /* renamed from: a */
    public final AbstractMultipartForm f43009a;

    /* renamed from: b */
    public final Header f43010b;

    /* renamed from: c */
    public final long f43011c;

    public MultipartFormEntity(AbstractMultipartForm abstractMultipartForm, ContentType contentType, long j) {
        this.f43009a = abstractMultipartForm;
        this.f43010b = new BasicHeader("Content-Type", contentType.toString());
        this.f43011c = j;
    }

    @Override // org.apache.http.HttpEntity
    /* renamed from: c */
    public Header mo815c() {
        return null;
    }

    @Override // org.apache.http.HttpEntity
    /* renamed from: d */
    public boolean mo814d() {
        return !isRepeatable();
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        long j = this.f43011c;
        if (j < 0) {
            throw new ContentTooLongException("Content length is unknown");
        } else if (j <= 25600) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            writeTo(byteArrayOutputStream);
            byteArrayOutputStream.flush();
            return new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        } else {
            throw new ContentTooLongException("Content length is too long: " + this.f43011c);
        }
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.f43011c;
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentType() {
        return this.f43010b;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return this.f43011c != -1;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return !isRepeatable();
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        this.f43009a.m1727a(outputStream);
    }
}
