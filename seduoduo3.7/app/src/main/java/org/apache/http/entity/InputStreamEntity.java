package org.apache.http.entity;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class InputStreamEntity extends AbstractHttpEntity {

    /* renamed from: d */
    public final InputStream f42970d;

    /* renamed from: e */
    public final long f42971e;

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        return this.f42970d;
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.f42971e;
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
        InputStream inputStream = this.f42970d;
        try {
            byte[] bArr = new byte[4096];
            if (this.f42971e < 0) {
                while (true) {
                    int read2 = inputStream.read(bArr);
                    if (read2 == -1) {
                        break;
                    }
                    outputStream.write(bArr, 0, read2);
                }
            } else {
                long j = this.f42971e;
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
