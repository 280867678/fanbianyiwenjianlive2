package com.squareup.okhttp;

import com.squareup.okhttp.internal.Platform;
import com.squareup.okhttp.internal.http.HttpConnection;
import com.squareup.okhttp.internal.http.HttpEngine;
import com.squareup.okhttp.internal.http.HttpTransport;
import com.squareup.okhttp.internal.http.OkHeaders;
import com.squareup.okhttp.internal.http.SpdyTransport;
import com.squareup.okhttp.internal.http.Transport;
import com.squareup.okhttp.internal.spdy.SpdyConnection;
import com.squareup.okhttp.internal.spdy.SpdyConnection.Builder;
import java.io.IOException;
import java.net.Proxy.Type;
import java.net.Socket;
import javax.net.ssl.SSLSocket;

public final class Connection {
    private boolean connected = false;
    private Handshake handshake;
    private HttpConnection httpConnection;
    private long idleStartTimeNs;
    private Object owner;
    private final ConnectionPool pool;
    private Protocol protocol = Protocol.HTTP_1_1;
    private int recycleCount;
    private final Route route;
    private Socket socket;
    private SpdyConnection spdyConnection;

    public Connection(ConnectionPool connectionPool, Route route) {
        this.pool = connectionPool;
        this.route = route;
    }

    Object getOwner() {
        Object obj;
        synchronized (this.pool) {
            obj = this.owner;
        }
        return obj;
    }

    void setOwner(Object obj) {
        if (!isSpdy()) {
            synchronized (this.pool) {
                if (this.owner == null) {
                    this.owner = obj;
                } else {
                    throw new IllegalStateException("Connection already has an owner!");
                }
            }
        }
    }

    boolean clearOwner() {
        synchronized (this.pool) {
            if (this.owner == null) {
                return false;
            }
            this.owner = null;
            return true;
        }
    }

    void closeIfOwnedBy(Object obj) throws IOException {
        if (isSpdy()) {
            throw new IllegalStateException();
        }
        synchronized (this.pool) {
            if (this.owner != obj) {
                return;
            }
            this.owner = null;
            this.socket.close();
        }
    }

    void connect(int i, int i2, int i3, Request request) throws IOException {
        if (this.connected) {
            throw new IllegalStateException("already connected");
        }
        if (this.route.proxy.type() != Type.HTTP) {
            this.socket = new Socket(this.route.proxy);
        } else {
            this.socket = this.route.address.socketFactory.createSocket();
        }
        this.socket.setSoTimeout(i2);
        Platform.get().connectSocket(this.socket, this.route.inetSocketAddress, i);
        if (this.route.address.sslSocketFactory != 0) {
            upgradeToTls(request, i2, i3);
        } else {
            this.httpConnection = new HttpConnection(this.pool, this, this.socket);
        }
        this.connected = true;
    }

    private void upgradeToTls(Request request, int i, int i2) throws IOException {
        Platform platform = Platform.get();
        if (request != null) {
            makeTunnel(request, i, i2);
        }
        request = this.route.address;
        this.socket = request.sslSocketFactory.createSocket(this.socket, request.uriHost, request.uriPort, true);
        SSLSocket sSLSocket = (SSLSocket) this.socket;
        i = this.route;
        platform.configureTls(sSLSocket, i.address.uriHost, i.tlsVersion);
        i = this.route.supportsNpn();
        if (i != 0) {
            platform.setProtocols(sSLSocket, this.route.address.protocols);
        }
        sSLSocket.startHandshake();
        i2 = this.route.address;
        if (i2.hostnameVerifier.verify(i2.uriHost, sSLSocket.getSession()) != 0) {
            this.handshake = Handshake.get(sSLSocket.getSession());
            if (i != 0) {
                i = platform.getSelectedProtocol(sSLSocket);
                if (i != 0) {
                    this.protocol = Protocol.get(i);
                }
            }
            i = this.protocol;
            if (i != Protocol.SPDY_3) {
                if (i != Protocol.HTTP_2) {
                    this.httpConnection = new HttpConnection(this.pool, this, this.socket);
                    return;
                }
            }
            sSLSocket.setSoTimeout(0);
            this.spdyConnection = new Builder(this.route.address.getUriHost(), true, this.socket).protocol(this.protocol).build();
            this.spdyConnection.sendConnectionPreface();
            return;
        }
        i = new StringBuilder();
        i.append("Hostname '");
        i.append(this.route.address.uriHost);
        i.append("' was not verified");
        throw new IOException(i.toString());
    }

    boolean isConnected() {
        return this.connected;
    }

    public Route getRoute() {
        return this.route;
    }

    public Socket getSocket() {
        return this.socket;
    }

    boolean isAlive() {
        return (this.socket.isClosed() || this.socket.isInputShutdown() || this.socket.isOutputShutdown()) ? false : true;
    }

    boolean isReadable() {
        HttpConnection httpConnection = this.httpConnection;
        return httpConnection != null ? httpConnection.isReadable() : true;
    }

    void resetIdleStartTime() {
        if (this.spdyConnection == null) {
            this.idleStartTimeNs = System.nanoTime();
            return;
        }
        throw new IllegalStateException("spdyConnection != null");
    }

    boolean isIdle() {
        SpdyConnection spdyConnection = this.spdyConnection;
        if (spdyConnection != null) {
            if (!spdyConnection.isIdle()) {
                return false;
            }
        }
        return true;
    }

    boolean isExpired(long j) {
        return getIdleStartTimeNs() < System.nanoTime() - j ? 1 : 0;
    }

    long getIdleStartTimeNs() {
        SpdyConnection spdyConnection = this.spdyConnection;
        return spdyConnection == null ? this.idleStartTimeNs : spdyConnection.getIdleStartTimeNs();
    }

    public Handshake getHandshake() {
        return this.handshake;
    }

    Transport newTransport(HttpEngine httpEngine) throws IOException {
        SpdyConnection spdyConnection = this.spdyConnection;
        return spdyConnection != null ? new SpdyTransport(httpEngine, spdyConnection) : new HttpTransport(httpEngine, this.httpConnection);
    }

    boolean isSpdy() {
        return this.spdyConnection != null;
    }

    public Protocol getProtocol() {
        return this.protocol;
    }

    void setProtocol(Protocol protocol) {
        if (protocol != null) {
            this.protocol = protocol;
            return;
        }
        throw new IllegalArgumentException("protocol == null");
    }

    void setTimeouts(int i, int i2) throws IOException {
        if (!this.connected) {
            throw new IllegalStateException("setTimeouts - not connected");
        } else if (this.httpConnection != null) {
            this.socket.setSoTimeout(i);
            this.httpConnection.setTimeouts(i, i2);
        }
    }

    void incrementRecycleCount() {
        this.recycleCount++;
    }

    int recycleCount() {
        return this.recycleCount;
    }

    private void makeTunnel(Request request, int i, int i2) throws IOException {
        HttpConnection httpConnection = new HttpConnection(this.pool, this, this.socket);
        httpConnection.setTimeouts(i, i2);
        i = request.url();
        i2 = new StringBuilder();
        i2.append("CONNECT ");
        i2.append(i.getHost());
        i2.append(":");
        i2.append(i.getPort());
        i2.append(" HTTP/1.1");
        i = i2.toString();
        while (true) {
            httpConnection.writeRequest(request.headers(), i);
            httpConnection.flush();
            request = httpConnection.readResponse().request(request).build();
            httpConnection.emptyResponseBody();
            i2 = request.code();
            if (i2 == 200) {
                break;
            } else if (i2 == 407) {
                i2 = this.route;
                request = OkHeaders.processAuthHeader(i2.address.authenticator, request, i2.proxy);
                if (request == null) {
                    throw new IOException("Failed to authenticate with proxy");
                }
            } else {
                i2 = new StringBuilder();
                i2.append("Unexpected response code for CONNECT: ");
                i2.append(request.code());
                throw new IOException(i2.toString());
            }
        }
        if (httpConnection.bufferSize() > 0) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }
}
