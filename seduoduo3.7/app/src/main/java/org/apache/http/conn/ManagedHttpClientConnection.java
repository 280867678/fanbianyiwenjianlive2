package org.apache.http.conn;

import java.io.IOException;
import java.net.Socket;
import javax.net.ssl.SSLSession;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpInetConnection;

/* loaded from: classes3.dex */
public interface ManagedHttpClientConnection extends HttpClientConnection, HttpInetConnection {
    /* renamed from: C */
    Socket mo1041C();

    /* renamed from: D */
    SSLSession mo1040D();

    /* renamed from: a */
    void mo1036a(Socket socket) throws IOException;
}
