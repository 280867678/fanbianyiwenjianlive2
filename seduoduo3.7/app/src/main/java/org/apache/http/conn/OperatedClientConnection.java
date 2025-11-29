package org.apache.http.conn;

import java.io.IOException;
import java.net.Socket;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpHost;
import org.apache.http.HttpInetConnection;
import org.apache.http.params.HttpParams;

@Deprecated
/* loaded from: classes3.dex */
public interface OperatedClientConnection extends HttpClientConnection, HttpInetConnection {
    /* renamed from: A */
    boolean mo1071A();

    /* renamed from: C */
    Socket mo1041C();

    /* renamed from: a */
    void mo1069a(Socket socket, HttpHost httpHost) throws IOException;

    /* renamed from: a */
    void mo1068a(Socket socket, HttpHost httpHost, boolean z, HttpParams httpParams) throws IOException;

    /* renamed from: b */
    void mo1065b(boolean z, HttpParams httpParams) throws IOException;
}
