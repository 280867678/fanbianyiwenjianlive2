package org.apache.http.entity;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class ByteArrayEntity extends AbstractHttpEntity implements Cloneable {
    @Deprecated

    /* renamed from: d */
    public final byte[] f42937d;

    /* renamed from: e */
    public final byte[] f42938e;

    /* renamed from: f */
    public final int f42939f;

    /* renamed from: g */
    public final int f42940g;

    public ByteArrayEntity(byte[] bArr, ContentType contentType) {
        Args.m475a(bArr, "Source byte array");
        this.f42937d = bArr;
        this.f42938e = bArr;
        this.f42939f = 0;
        this.f42940g = this.f42938e.length;
        if (contentType != null) {
            m1745b(contentType.toString());
        }
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() {
        return new ByteArrayInputStream(this.f42938e, this.f42939f, this.f42940g);
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.f42940g;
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
        outputStream.write(this.f42938e, this.f42939f, this.f42940g);
        outputStream.flush();
    }

    public ByteArrayEntity(byte[] bArr) {
        this(bArr, null);
    }
}
