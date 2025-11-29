package org.apache.http.entity.mime.content;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class FileBody extends AbstractContentBody {

    /* renamed from: a */
    public final File f43014a;

    /* renamed from: b */
    public final String f43015b;

    @Override // org.apache.http.entity.mime.content.ContentBody
    /* renamed from: a */
    public String mo1705a() {
        return this.f43015b;
    }

    @Override // org.apache.http.entity.mime.content.ContentDescriptor
    public long getContentLength() {
        return this.f43014a.length();
    }

    @Override // org.apache.http.entity.mime.content.ContentBody
    public void writeTo(OutputStream outputStream) throws IOException {
        Args.m475a(outputStream, "Output stream");
        FileInputStream fileInputStream = new FileInputStream(this.f43014a);
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read != -1) {
                    outputStream.write(bArr, 0, read);
                } else {
                    outputStream.flush();
                    return;
                }
            }
        } finally {
            fileInputStream.close();
        }
    }
}
