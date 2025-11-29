package org.apache.http.impl;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.http.ConnectionClosedException;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpException;
import org.apache.http.HttpInetConnection;
import org.apache.http.HttpMessage;
import org.apache.http.config.MessageConstraints;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.impl.entity.LaxContentLengthStrategy;
import org.apache.http.impl.entity.StrictContentLengthStrategy;
import org.apache.http.impl.p395io.ChunkedInputStream;
import org.apache.http.impl.p395io.ChunkedOutputStream;
import org.apache.http.impl.p395io.ContentLengthInputStream;
import org.apache.http.impl.p395io.ContentLengthOutputStream;
import org.apache.http.impl.p395io.EmptyInputStream;
import org.apache.http.impl.p395io.HttpTransportMetricsImpl;
import org.apache.http.impl.p395io.IdentityInputStream;
import org.apache.http.impl.p395io.IdentityOutputStream;
import org.apache.http.impl.p395io.SessionInputBufferImpl;
import org.apache.http.impl.p395io.SessionOutputBufferImpl;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.p396io.SessionOutputBuffer;
import org.apache.http.util.Args;
import org.apache.http.util.NetUtils;

/* loaded from: classes3.dex */
public class BHttpConnectionBase implements HttpInetConnection {

    /* renamed from: a */
    public final SessionInputBufferImpl f43035a;

    /* renamed from: b */
    public final SessionOutputBufferImpl f43036b;

    /* renamed from: c */
    public final MessageConstraints f43037c;

    /* renamed from: d */
    public final HttpConnectionMetricsImpl f43038d;

    /* renamed from: e */
    public final ContentLengthStrategy f43039e;

    /* renamed from: f */
    public final ContentLengthStrategy f43040f;

    /* renamed from: g */
    public final AtomicReference<Socket> f43041g;

    public BHttpConnectionBase(int i, int i2, CharsetDecoder charsetDecoder, CharsetEncoder charsetEncoder, MessageConstraints messageConstraints, ContentLengthStrategy contentLengthStrategy, ContentLengthStrategy contentLengthStrategy2) {
        Args.m471b(i, "Buffer size");
        HttpTransportMetricsImpl httpTransportMetricsImpl = new HttpTransportMetricsImpl();
        HttpTransportMetricsImpl httpTransportMetricsImpl2 = new HttpTransportMetricsImpl();
        this.f43035a = new SessionInputBufferImpl(httpTransportMetricsImpl, i, -1, messageConstraints != null ? messageConstraints : MessageConstraints.f42800a, charsetDecoder);
        this.f43036b = new SessionOutputBufferImpl(httpTransportMetricsImpl2, i, i2, charsetEncoder);
        this.f43037c = messageConstraints;
        this.f43038d = new HttpConnectionMetricsImpl(httpTransportMetricsImpl, httpTransportMetricsImpl2);
        this.f43039e = contentLengthStrategy != null ? contentLengthStrategy : LaxContentLengthStrategy.f43904a;
        this.f43040f = contentLengthStrategy2 != null ? contentLengthStrategy2 : StrictContentLengthStrategy.f43906a;
        this.f43041g = new AtomicReference<>();
    }

    /* renamed from: C */
    public Socket mo1041C() {
        return this.f43041g.get();
    }

    /* renamed from: a */
    public void mo1054a(Socket socket) throws IOException {
        Args.m475a(socket, "Socket");
        this.f43041g.set(socket);
        this.f43035a.m774a((InputStream) null);
        this.f43036b.m764a((OutputStream) null);
    }

    /* renamed from: b */
    public void m1688b() throws IOException {
        Socket socket = this.f43041g.get();
        if (socket != null) {
            if (!this.f43035a.m765e()) {
                this.f43035a.m774a(mo1045b(socket));
            }
            if (!this.f43036b.m757d()) {
                this.f43036b.m764a(mo1044c(socket));
                return;
            }
            return;
        }
        throw new ConnectionClosedException();
    }

    /* renamed from: c */
    public OutputStream mo1044c(Socket socket) throws IOException {
        return socket.getOutputStream();
    }

    @Override // org.apache.http.HttpConnection, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Socket andSet = this.f43041g.getAndSet(null);
        if (andSet != null) {
            try {
                this.f43035a.m769b();
                this.f43036b.flush();
                try {
                    try {
                        andSet.shutdownOutput();
                    } catch (IOException unused) {
                    }
                    andSet.shutdownInput();
                } catch (IOException | UnsupportedOperationException unused2) {
                }
            } finally {
                andSet.close();
            }
        }
    }

    /* renamed from: d */
    public SessionOutputBuffer m1684d() {
        return this.f43036b;
    }

    /* renamed from: e */
    public void m1683e() {
        this.f43038d.m1664a();
    }

    /* renamed from: f */
    public void m1682f() {
        this.f43038d.m1663b();
    }

    @Override // org.apache.http.HttpInetConnection
    public InetAddress getRemoteAddress() {
        Socket socket = this.f43041g.get();
        if (socket != null) {
            return socket.getInetAddress();
        }
        return null;
    }

    @Override // org.apache.http.HttpInetConnection
    public int getRemotePort() {
        Socket socket = this.f43041g.get();
        if (socket != null) {
            return socket.getPort();
        }
        return -1;
    }

    @Override // org.apache.http.HttpConnection
    public boolean isOpen() {
        return this.f43041g.get() != null;
    }

    @Override // org.apache.http.HttpConnection
    public boolean isStale() {
        if (!isOpen()) {
            return true;
        }
        try {
            return m1687b(1) < 0;
        } catch (SocketTimeoutException unused) {
            return false;
        } catch (IOException unused2) {
            return true;
        }
    }

    @Override // org.apache.http.HttpConnection
    public void setSocketTimeout(int i) {
        Socket socket = this.f43041g.get();
        if (socket != null) {
            try {
                socket.setSoTimeout(i);
            } catch (SocketException unused) {
            }
        }
    }

    @Override // org.apache.http.HttpConnection
    public void shutdown() throws IOException {
        Socket andSet = this.f43041g.getAndSet(null);
        if (andSet != null) {
            try {
                andSet.setSoLinger(true, 0);
            } catch (IOException unused) {
            } catch (Throwable th) {
                andSet.close();
                throw th;
            }
            andSet.close();
        }
    }

    public String toString() {
        Socket socket = this.f43041g.get();
        if (socket == null) {
            return "[Not bound]";
        }
        StringBuilder sb = new StringBuilder();
        SocketAddress remoteSocketAddress = socket.getRemoteSocketAddress();
        SocketAddress localSocketAddress = socket.getLocalSocketAddress();
        if (!(remoteSocketAddress == null || localSocketAddress == null)) {
            NetUtils.m428a(sb, localSocketAddress);
            sb.append("<->");
            NetUtils.m428a(sb, remoteSocketAddress);
        }
        return sb.toString();
    }

    /* renamed from: c */
    public SessionInputBuffer m1685c() {
        return this.f43035a;
    }

    /* renamed from: a */
    public void m1693a() throws IOException {
        this.f43036b.flush();
    }

    /* renamed from: a */
    public OutputStream m1690a(long j, SessionOutputBuffer sessionOutputBuffer) {
        if (j == -2) {
            return new ChunkedOutputStream(2048, sessionOutputBuffer);
        }
        if (j == -1) {
            return new IdentityOutputStream(sessionOutputBuffer);
        }
        return new ContentLengthOutputStream(sessionOutputBuffer, j);
    }

    /* renamed from: b */
    public InputStream mo1045b(Socket socket) throws IOException {
        return socket.getInputStream();
    }

    /* renamed from: b */
    public OutputStream m1686b(HttpMessage httpMessage) throws HttpException {
        return m1690a(this.f43040f.mo835a(httpMessage), this.f43036b);
    }

    /* renamed from: a */
    public InputStream m1691a(long j, SessionInputBuffer sessionInputBuffer) {
        if (j == -2) {
            return new ChunkedInputStream(sessionInputBuffer, this.f43037c);
        }
        if (j == -1) {
            return new IdentityInputStream(sessionInputBuffer);
        }
        if (j == 0) {
            return EmptyInputStream.f44025a;
        }
        return new ContentLengthInputStream(sessionInputBuffer, j);
    }

    /* renamed from: b */
    public final int m1687b(int i) throws IOException {
        Socket socket = this.f43041g.get();
        int soTimeout = socket.getSoTimeout();
        try {
            socket.setSoTimeout(i);
            return this.f43035a.m767c();
        } finally {
            socket.setSoTimeout(soTimeout);
        }
    }

    /* renamed from: a */
    public HttpEntity m1689a(HttpMessage httpMessage) throws HttpException {
        BasicHttpEntity basicHttpEntity = new BasicHttpEntity();
        long a = this.f43039e.mo835a(httpMessage);
        InputStream a2 = m1691a(a, this.f43035a);
        if (a == -2) {
            basicHttpEntity.m1746a(true);
            basicHttpEntity.m1743a(-1L);
            basicHttpEntity.m1742a(a2);
        } else if (a == -1) {
            basicHttpEntity.m1746a(false);
            basicHttpEntity.m1743a(-1L);
            basicHttpEntity.m1742a(a2);
        } else {
            basicHttpEntity.m1746a(false);
            basicHttpEntity.m1743a(a);
            basicHttpEntity.m1742a(a2);
        }
        Header e = httpMessage.mo727e("Content-Type");
        if (e != null) {
            basicHttpEntity.m1744b(e);
        }
        Header e2 = httpMessage.mo727e("Content-Encoding");
        if (e2 != null) {
            basicHttpEntity.m1747a(e2);
        }
        return basicHttpEntity;
    }

    /* renamed from: a */
    public boolean m1692a(int i) throws IOException {
        if (this.f43035a.m766d()) {
            return true;
        }
        m1687b(i);
        return this.f43035a.m766d();
    }
}
