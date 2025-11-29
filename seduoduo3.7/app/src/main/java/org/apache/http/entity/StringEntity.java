package org.apache.http.entity;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class StringEntity extends AbstractHttpEntity implements Cloneable {

    /* renamed from: d */
    public final byte[] f42974d;

    public StringEntity(String str, ContentType contentType) throws UnsupportedCharsetException {
        Args.m475a(str, "Source string");
        Charset b = contentType != null ? contentType.m1734b() : null;
        this.f42974d = str.getBytes(b == null ? HTTP.f44174a : b);
        if (contentType != null) {
            m1745b(contentType.toString());
        }
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        return new ByteArrayInputStream(this.f42974d);
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.f42974d.length;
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
        outputStream.write(this.f42974d);
        outputStream.flush();
    }
}
