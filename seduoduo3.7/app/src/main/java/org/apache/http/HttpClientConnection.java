package org.apache.http;

import java.io.IOException;

/* loaded from: classes3.dex */
public interface HttpClientConnection extends HttpConnection {
    /* renamed from: E */
    HttpResponse mo1039E() throws HttpException, IOException;

    /* renamed from: a */
    void mo1034a(HttpResponse httpResponse) throws HttpException, IOException;

    /* renamed from: c */
    boolean mo1029c(int i) throws IOException;

    void flush() throws IOException;

    void sendRequestEntity(HttpEntityEnclosingRequest httpEntityEnclosingRequest) throws HttpException, IOException;

    void sendRequestHeader(HttpRequest httpRequest) throws HttpException, IOException;
}
