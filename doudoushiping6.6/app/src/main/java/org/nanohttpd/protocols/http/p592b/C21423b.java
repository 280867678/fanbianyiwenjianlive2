package org.nanohttpd.protocols.http.p592b;

import java.io.IOException;
import java.net.ServerSocket;
import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import org.nanohttpd.p590a.AbstractC21413b;

/* renamed from: org.nanohttpd.protocols.http.b.b */
/* loaded from: classes.dex */
public class C21423b implements AbstractC21413b<ServerSocket, IOException> {

    /* renamed from: a */
    private SSLServerSocketFactory f66217a;

    /* renamed from: b */
    private String[] f66218b;

    public C21423b(SSLServerSocketFactory sSLServerSocketFactory, String[] strArr) {
        this.f66217a = sSLServerSocketFactory;
        this.f66218b = strArr;
    }

    /* renamed from: a */
    public ServerSocket mo1588b() throws IOException {
        SSLServerSocket sSLServerSocket = (SSLServerSocket) this.f66217a.createServerSocket();
        String[] strArr = this.f66218b;
        if (strArr != null) {
            sSLServerSocket.setEnabledProtocols(strArr);
        } else {
            sSLServerSocket.setEnabledProtocols(sSLServerSocket.getSupportedProtocols());
        }
        sSLServerSocket.setUseClientMode(false);
        sSLServerSocket.setWantClientAuth(false);
        sSLServerSocket.setNeedClientAuth(false);
        return sSLServerSocket;
    }
}
