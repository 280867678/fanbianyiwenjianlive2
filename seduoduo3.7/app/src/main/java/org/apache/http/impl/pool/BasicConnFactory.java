package org.apache.http.impl.pool;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpConnectionFactory;
import org.apache.http.HttpHost;
import org.apache.http.config.ConnectionConfig;
import org.apache.http.config.SocketConfig;
import org.apache.http.impl.DefaultBHttpClientConnectionFactory;
import org.apache.http.pool.ConnFactory;
import org.apache.http.util.Asserts;

/* loaded from: classes3.dex */
public class BasicConnFactory implements ConnFactory<HttpHost, HttpClientConnection> {

    /* renamed from: a */
    public final SocketFactory f44054a;

    /* renamed from: b */
    public final SSLSocketFactory f44055b;

    /* renamed from: c */
    public final int f44056c;

    /* renamed from: d */
    public final SocketConfig f44057d;

    /* renamed from: e */
    public final HttpConnectionFactory<? extends HttpClientConnection> f44058e;

    public BasicConnFactory(SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, int i, SocketConfig socketConfig, ConnectionConfig connectionConfig) {
        this.f44054a = socketFactory;
        this.f44055b = sSLSocketFactory;
        this.f44056c = i;
        this.f44057d = socketConfig == null ? SocketConfig.f42807a : socketConfig;
        this.f44058e = new DefaultBHttpClientConnectionFactory(connectionConfig == null ? ConnectionConfig.f42787a : connectionConfig);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public HttpClientConnection mo577a(HttpHost httpHost) throws IOException {
        final Socket socket;
        String f = httpHost.m2111f();
        if ("http".equalsIgnoreCase(f)) {
            SocketFactory socketFactory = this.f44054a;
            socket = socketFactory != null ? socketFactory.createSocket() : new Socket();
        } else if ("https".equalsIgnoreCase(f)) {
            SocketFactory socketFactory2 = this.f44055b;
            if (socketFactory2 == null) {
                socketFactory2 = SSLSocketFactory.getDefault();
            }
            socket = socketFactory2.createSocket();
        } else {
            throw new IOException(f + " scheme is not supported");
        }
        String d = httpHost.m2113d();
        int e = httpHost.m2112e();
        if (e == -1) {
            if (httpHost.m2111f().equalsIgnoreCase("http")) {
                e = 80;
            } else if (httpHost.m2111f().equalsIgnoreCase("https")) {
                e = 443;
            }
        }
        socket.setSoTimeout(this.f44057d.m1869e());
        if (this.f44057d.m1871c() > 0) {
            socket.setSendBufferSize(this.f44057d.m1871c());
        }
        if (this.f44057d.m1872a() > 0) {
            socket.setReceiveBufferSize(this.f44057d.m1872a());
        }
        socket.setTcpNoDelay(this.f44057d.m1866h());
        int d2 = this.f44057d.m1870d();
        if (d2 >= 0) {
            socket.setSoLinger(true, d2);
        }
        socket.setKeepAlive(this.f44057d.m1868f());
        final InetSocketAddress inetSocketAddress = new InetSocketAddress(d, e);
        try {
            AccessController.doPrivileged(new PrivilegedExceptionAction<Object>() { // from class: org.apache.http.impl.pool.BasicConnFactory.1
                @Override // java.security.PrivilegedExceptionAction
                public Object run() throws IOException {
                    socket.connect(inetSocketAddress, BasicConnFactory.this.f44056c);
                    return null;
                }
            });
            return this.f44058e.mo1673a(socket);
        } catch (PrivilegedActionException e2) {
            Asserts.m467a(e2.getCause() instanceof IOException, "method contract violation only checked exceptions are wrapped: " + e2.getCause());
            throw ((IOException) e2.getCause());
        }
    }

    public BasicConnFactory(SocketConfig socketConfig, ConnectionConfig connectionConfig) {
        this(null, null, 0, socketConfig, connectionConfig);
    }

    public BasicConnFactory() {
        this(null, null, 0, SocketConfig.f42807a, ConnectionConfig.f42787a);
    }
}
