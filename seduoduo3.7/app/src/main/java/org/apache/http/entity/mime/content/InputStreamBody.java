package org.apache.http.entity.mime.content;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class InputStreamBody extends AbstractContentBody {

    /* renamed from: a */
    public final InputStream f43016a;

    /* renamed from: b */
    public final String f43017b;

    @Override // org.apache.http.entity.mime.content.ContentBody
    /* renamed from: a */
    public String mo1705a() {
        return this.f43017b;
    }

    @Override // org.apache.http.entity.mime.content.ContentDescriptor
    public long getContentLength() {
        return -1L;
    }

    @Override // org.apache.http.entity.mime.content.ContentBody
    public void writeTo(OutputStream outputStream) throws IOException {
        Args.m475a(outputStream, "Output stream");
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int read = this.f43016a.read(bArr);
                if (read != -1) {
                    outputStream.write(bArr, 0, read);
                } else {
                    outputStream.flush();
                    return;
                }
            }
        } finally {
            this.f43016a.close();
        }
    }
}
