package org.apache.http;

import java.io.IOException;
import java.net.Socket;
import org.apache.http.HttpConnection;

/* loaded from: classes3.dex */
public interface HttpConnectionFactory<T extends HttpConnection> {
    /* renamed from: a */
    T mo1673a(Socket socket) throws IOException;
}
