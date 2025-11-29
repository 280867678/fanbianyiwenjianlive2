package org.apache.http.entity;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.impl.p395io.EmptyInputStream;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

/* loaded from: classes3.dex */
public class BasicHttpEntity extends AbstractHttpEntity {

    /* renamed from: d */
    public InputStream f42934d;

    /* renamed from: e */
    public long f42935e = -1;

    /* renamed from: a */
    public void m1743a(long j) {
        this.f42935e = j;
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IllegalStateException {
        Asserts.m467a(this.f42934d != null, "Content has not been provided");
        return this.f42934d;
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.f42935e;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return false;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        InputStream inputStream = this.f42934d;
        return (inputStream == null || inputStream == EmptyInputStream.f44025a) ? false : true;
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        Args.m475a(outputStream, "Output stream");
        InputStream content = getContent();
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int read = content.read(bArr);
                if (read != -1) {
                    outputStream.write(bArr, 0, read);
                } else {
                    return;
                }
            }
        } finally {
            content.close();
        }
    }

    /* renamed from: a */
    public void m1742a(InputStream inputStream) {
        this.f42934d = inputStream;
    }
}
