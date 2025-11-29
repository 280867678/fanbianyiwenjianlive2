package org.apache.http.client.fluent;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class InternalByteArrayEntity extends AbstractHttpEntity implements Cloneable {

    /* renamed from: d */
    public final byte[] f42687d;

    /* renamed from: e */
    public final int f42688e;

    /* renamed from: f */
    public final int f42689f;

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() {
        return new ByteArrayInputStream(this.f42687d, this.f42688e, this.f42689f);
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.f42689f;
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
        outputStream.write(this.f42687d, this.f42688e, this.f42689f);
        outputStream.flush();
    }
}
