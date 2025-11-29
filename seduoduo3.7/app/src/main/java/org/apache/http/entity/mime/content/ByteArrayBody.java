package org.apache.http.entity.mime.content;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public class ByteArrayBody extends AbstractContentBody {

    /* renamed from: a */
    public final byte[] f43012a;

    /* renamed from: b */
    public final String f43013b;

    @Override // org.apache.http.entity.mime.content.ContentBody
    /* renamed from: a */
    public String mo1705a() {
        return this.f43013b;
    }

    @Override // org.apache.http.entity.mime.content.ContentDescriptor
    public long getContentLength() {
        return this.f43012a.length;
    }

    @Override // org.apache.http.entity.mime.content.ContentBody
    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(this.f43012a);
    }
}
