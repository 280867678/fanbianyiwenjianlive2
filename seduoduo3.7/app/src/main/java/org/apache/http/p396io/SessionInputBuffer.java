package org.apache.http.p396io;

import java.io.IOException;
import org.apache.http.util.CharArrayBuffer;

/* renamed from: org.apache.http.io.SessionInputBuffer */
/* loaded from: classes3.dex */
public interface SessionInputBuffer {
    /* renamed from: a */
    int mo744a(CharArrayBuffer charArrayBuffer) throws IOException;

    /* renamed from: a */
    HttpTransportMetrics mo746a();

    @Deprecated
    /* renamed from: a */
    boolean mo745a(int i) throws IOException;

    int read() throws IOException;

    int read(byte[] bArr, int i, int i2) throws IOException;
}
