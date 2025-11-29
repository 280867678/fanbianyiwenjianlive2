package org.apache.http;

import java.io.IOException;

/* loaded from: classes3.dex */
public interface HttpServerConnection extends HttpConnection {
    /* renamed from: H */
    HttpRequest mo1679H() throws HttpException, IOException;

    /* renamed from: a */
    void mo1678a(HttpEntityEnclosingRequest httpEntityEnclosingRequest) throws HttpException, IOException;

    /* renamed from: b */
    void mo1676b(HttpResponse httpResponse) throws HttpException, IOException;

    /* renamed from: c */
    void mo1675c(HttpResponse httpResponse) throws HttpException, IOException;

    void flush() throws IOException;
}
