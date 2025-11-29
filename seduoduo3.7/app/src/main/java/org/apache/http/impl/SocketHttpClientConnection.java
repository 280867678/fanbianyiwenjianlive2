package org.apache.http.impl;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import org.apache.http.HttpInetConnection;
import org.apache.http.impl.p395io.SocketInputBuffer;
import org.apache.http.impl.p395io.SocketOutputBuffer;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.p396io.SessionOutputBuffer;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public class SocketHttpClientConnection extends AbstractHttpClientConnection implements HttpInetConnection {

    /* renamed from: i */
    public volatile boolean f43073i;

    /* renamed from: j */
    public volatile Socket f43074j = null;

    @Override // org.apache.http.impl.AbstractHttpClientConnection
    /* renamed from: a */
    public void mo1662a() {
        Asserts.m467a(this.f43073i, "Connection is not open");
    }

    /* renamed from: b */
    public SessionOutputBuffer mo1066b(Socket socket, int i, HttpParams httpParams) throws IOException {
        return new SocketOutputBuffer(socket, i, httpParams);
    }

    @Override // org.apache.http.HttpConnection, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f43073i) {
            this.f43073i = false;
            Socket socket = this.f43074j;
            try {
                m1698e();
                try {
                    try {
                        socket.shutdownOutput();
                    } catch (IOException unused) {
                    }
                    socket.shutdownInput();
                } catch (IOException | UnsupportedOperationException unused2) {
                }
            } finally {
                socket.close();
            }
        }
    }

    /* renamed from: g */
    public void m1659g() {
        Asserts.m467a(!this.f43073i, "Connection is already open");
    }

    @Override // org.apache.http.HttpInetConnection
    public InetAddress getRemoteAddress() {
        if (this.f43074j != null) {
            return this.f43074j.getInetAddress();
        }
        return null;
    }

    @Override // org.apache.http.HttpInetConnection
    public int getRemotePort() {
        if (this.f43074j != null) {
            return this.f43074j.getPort();
        }
        return -1;
    }

    @Override // org.apache.http.HttpConnection
    public boolean isOpen() {
        return this.f43073i;
    }

    @Override // org.apache.http.HttpConnection
    public void setSocketTimeout(int i) {
        mo1662a();
        if (this.f43074j != null) {
            try {
                this.f43074j.setSoTimeout(i);
            } catch (SocketException unused) {
            }
        }
    }

    @Override // org.apache.http.HttpConnection
    public void shutdown() throws IOException {
        this.f43073i = false;
        Socket socket = this.f43074j;
        if (socket != null) {
            socket.close();
        }
    }

    public String toString() {
        if (this.f43074j == null) {
            return super.toString();
        }
        StringBuilder sb = new StringBuilder();
        SocketAddress remoteSocketAddress = this.f43074j.getRemoteSocketAddress();
        SocketAddress localSocketAddress = this.f43074j.getLocalSocketAddress();
        if (!(remoteSocketAddress == null || localSocketAddress == null)) {
            m1661a(sb, localSocketAddress);
            sb.append("<->");
            m1661a(sb, remoteSocketAddress);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public SessionInputBuffer mo1070a(Socket socket, int i, HttpParams httpParams) throws IOException {
        return new SocketInputBuffer(socket, i, httpParams);
    }

    /* renamed from: a */
    public void m1660a(Socket socket, HttpParams httpParams) throws IOException {
        Args.m475a(socket, "Socket");
        Args.m475a(httpParams, "HTTP parameters");
        this.f43074j = socket;
        int b = httpParams.mo614b("http.socket.buffer-size", -1);
        m1703a(mo1070a(socket, b, httpParams), mo1066b(socket, b, httpParams), httpParams);
        this.f43073i = true;
    }

    /* renamed from: a */
    public static void m1661a(StringBuilder sb, SocketAddress socketAddress) {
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
