package org.apache.http.client.fluent;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class InternalInputStreamEntity extends AbstractHttpEntity {

    /* renamed from: d */
    public final InputStream f42698d;

    /* renamed from: e */
    public final long f42699e;

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        return this.f42698d;
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.f42699e;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return false;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return true;
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        int read;
        Args.m475a(outputStream, "Output stream");
        InputStream inputStream = this.f42698d;
        try {
            byte[] bArr = new byte[4096];
            if (this.f42699e < 0) {
                while (true) {
                    int read2 = inputStream.read(bArr);
                    if (read2 == -1) {
                        break;
                    }
                    outputStream.write(bArr, 0, read2);
                }
            } else {
                long j = this.f42699e;
                while (j > 0 && (read = inputStream.read(bArr, 0, (int) Math.min(4096L, j))) != -1) {
                    outputStream.write(bArr, 0, read);
                    j -= read;
                }
            }
        } finally {
            inputStream.close();
        }
    }
}
