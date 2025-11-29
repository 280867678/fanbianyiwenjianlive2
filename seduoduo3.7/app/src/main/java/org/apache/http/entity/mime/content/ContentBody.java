package org.apache.http.entity.mime.content;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public interface ContentBody extends ContentDescriptor {
    /* renamed from: a */
    String mo1705a();

    void writeTo(OutputStream outputStream) throws IOException;
}
