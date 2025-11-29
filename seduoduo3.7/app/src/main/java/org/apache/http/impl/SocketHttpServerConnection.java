package org.apache.http.impl;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import org.apache.http.HttpInetConnection;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public class SocketHttpServerConnection extends AbstractHttpServerConnection implements HttpInetConnection {

    /* renamed from: i */
    public volatile boolean f43075i;

    /* renamed from: j */
    public volatile Socket f43076j = null;

    @Override // org.apache.http.impl.AbstractHttpServerConnection
    /* renamed from: a */
    public void mo1658a() {
        Asserts.m467a(this.f43075i, "Connection is not open");
    }

    @Override // org.apache.http.HttpConnection, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f43075i) {
            this.f43075i = false;
            this.f43075i = false;
            Socket socket = this.f43076j;
            try {
                m1694d();
                try {
                    try {
                        socket.shutdownOutput();
                    } catch (IOException | UnsupportedOperationException unused) {
                    }
                } catch (IOException unused2) {
                }
                socket.shutdownInput();
            } finally {
                socket.close();
            }
        }
    }

    @Override // org.apache.http.HttpInetConnection
    public InetAddress getRemoteAddress() {
        if (this.f43076j != null) {
            return this.f43076j.getInetAddress();
        }
        return null;
    }

    @Override // org.apache.http.HttpInetConnection
    public int getRemotePort() {
        if (this.f43076j != null) {
            return this.f43076j.getPort();
        }
        return -1;
    }

    @Override // org.apache.http.HttpConnection
    public boolean isOpen() {
        return this.f43075i;
    }

    @Override // org.apache.http.HttpConnection
    public void shutdown() throws IOException {
        this.f43075i = false;
        Socket socket = this.f43076j;
        if (socket != null) {
            socket.close();
        }
    }

    public String toString() {
        if (this.f43076j == null) {
            return super.toString();
        }
        StringBuilder sb = new StringBuilder();
        SocketAddress remoteSocketAddress = this.f43076j.getRemoteSocketAddress();
        SocketAddress localSocketAddress = this.f43076j.getLocalSocketAddress();
        if (!(remoteSocketAddress == null || localSocketAddress == null)) {
            m1657a(sb, localSocketAddress);
            sb.append("<->");
            m1657a(sb, remoteSocketAddress);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static void m1657a(StringBuilder sb, SocketAddress socketAddress) {
        if (socketAddress instanceof InetSocketAddress) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
            sb.append(inetSocketAddress.getAddress() != null ? inetSocketAddress.getAddress().getHostAddress() : inetSocketAddress.getAddress());
            sb.append(':');
            sb.append(inetSocketAddress.getPort());
            return;
        }
        sb.append(socketAddress);
    }
}
