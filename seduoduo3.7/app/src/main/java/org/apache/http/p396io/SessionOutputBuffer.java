package org.apache.http.p396io;

import java.io.IOException;
import org.apache.http.util.CharArrayBuffer;

/* renamed from: org.apache.http.io.SessionOutputBuffer */
/* loaded from: classes3.dex */
public interface SessionOutputBuffer {
    /* renamed from: a */
    HttpTransportMetrics mo743a();

    /* renamed from: a */
    void mo742a(String str) throws IOException;

    /* renamed from: a */
    void mo741a(CharArrayBuffer charArrayBuffer) throws IOException;

    void flush() throws IOException;

    void write(int i) throws IOException;

    void write(byte[] bArr, int i, int i2) throws IOException;
}
