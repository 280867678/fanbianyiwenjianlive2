package org.eclipse.jetty.server.bio;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.eclipse.jetty.io.Buffer;
import org.eclipse.jetty.io.ConnectedEndPoint;
import org.eclipse.jetty.io.Connection;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.io.bio.SocketEndPoint;
import org.eclipse.jetty.server.AbstractConnector;
import org.eclipse.jetty.server.AbstractHttpConnection;
import org.eclipse.jetty.server.BlockingHttpConnection;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.util.component.AggregateLifeCycle;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class SocketConnector extends AbstractConnector {
    private static final Logger LOG = Log.getLogger(SocketConnector.class);
    protected final Set<EndPoint> _connections = new HashSet();
    protected volatile int _localPort = -1;
    protected ServerSocket _serverSocket;

    protected class ConnectorEndPoint extends SocketEndPoint implements Runnable, ConnectedEndPoint {
        volatile Connection _connection;
        protected final Socket _socket;

        public ConnectorEndPoint(Socket socket) throws IOException {
            super(socket, SocketConnector.this._maxIdleTime);
            this._connection = SocketConnector.this.newConnection(this);
            this._socket = socket;
        }

        public Connection getConnection() {
            return this._connection;
        }

        public void setConnection(Connection connection) {
            if (!(this._connection == connection || this._connection == null)) {
                SocketConnector.this.connectionUpgraded(this._connection, connection);
            }
            this._connection = connection;
        }

        public void dispatch() throws IOException {
            if (SocketConnector.this.getThreadPool() == null || !SocketConnector.this.getThreadPool().dispatch(this)) {
                SocketConnector.LOG.warn("dispatch failed for {}", new Object[]{this._connection});
                close();
            }
        }

        public int fill(Buffer buffer) throws IOException {
            buffer = super.fill(buffer);
            if (buffer < null) {
                if (!isInputShutdown()) {
                    shutdownInput();
                }
                if (isOutputShutdown()) {
                    close();
                }
            }
            return buffer;
        }

        public void close() throws IOException {
            if (this._connection instanceof AbstractHttpConnection) {
                ((AbstractHttpConnection) this._connection).getRequest().getAsyncContinuation().cancel();
            }
            super.close();
        }

        public void run() {
            long currentTimeMillis;
            int maxIdleTime;
            try {
                SocketConnector.this.connectionOpened(this._connection);
                synchronized (SocketConnector.this._connections) {
                    SocketConnector.this._connections.add(this);
                }
                while (SocketConnector.this.isStarted() && !isClosed()) {
                    if (this._connection.isIdle() && SocketConnector.this.isLowResources()) {
                        setMaxIdleTime(SocketConnector.this.getLowResourcesMaxIdleTime());
                    }
                    this._connection = this._connection.handle();
                }
                SocketConnector.this.connectionClosed(this._connection);
                synchronized (SocketConnector.this._connections) {
                    SocketConnector.this._connections.remove(this);
                }
                try {
                    if (!this._socket.isClosed()) {
                        currentTimeMillis = System.currentTimeMillis();
                        maxIdleTime = getMaxIdleTime();
                        this._socket.setSoTimeout(getMaxIdleTime());
                        while (this._socket.getInputStream().read() >= 0) {
                            if (System.currentTimeMillis() - currentTimeMillis >= ((long) maxIdleTime)) {
                                break;
                            }
                        }
                        if (!this._socket.isClosed()) {
                            this._socket.close();
                        }
                    }
                } catch (Throwable e) {
                    SocketConnector.LOG.ignore(e);
                }
            } catch (Throwable e2) {
                SocketConnector.LOG.debug("EOF", e2);
                try {
                    close();
                } catch (Throwable e22) {
                    SocketConnector.LOG.ignore(e22);
                }
                SocketConnector.this.connectionClosed(this._connection);
                synchronized (SocketConnector.this._connections) {
                    SocketConnector.this._connections.remove(this);
                    if (!this._socket.isClosed()) {
                        currentTimeMillis = System.currentTimeMillis();
                        maxIdleTime = getMaxIdleTime();
                        this._socket.setSoTimeout(getMaxIdleTime());
                        while (this._socket.getInputStream().read() >= 0) {
                            if (System.currentTimeMillis() - currentTimeMillis >= ((long) maxIdleTime)) {
                                break;
                            }
                        }
                        if (!this._socket.isClosed()) {
                            this._socket.close();
                        }
                    }
                }
            } catch (Throwable e222) {
                SocketConnector.LOG.debug("EOF", e222);
                try {
                    close();
                } catch (Throwable e2222) {
                    SocketConnector.LOG.ignore(e2222);
                }
                SocketConnector.this.connectionClosed(this._connection);
                synchronized (SocketConnector.this._connections) {
                    SocketConnector.this._connections.remove(this);
                    if (!this._socket.isClosed()) {
                        currentTimeMillis = System.currentTimeMillis();
                        maxIdleTime = getMaxIdleTime();
                        this._socket.setSoTimeout(getMaxIdleTime());
                        while (this._socket.getInputStream().read() >= 0) {
                            if (System.currentTimeMillis() - currentTimeMillis >= ((long) maxIdleTime)) {
                                break;
                            }
                        }
                        if (!this._socket.isClosed()) {
                            this._socket.close();
                        }
                    }
                }
            } catch (Throwable e22222) {
                SocketConnector.LOG.debug("BAD", e22222);
                try {
                    close();
                } catch (Throwable e222222) {
                    SocketConnector.LOG.ignore(e222222);
                }
                SocketConnector.this.connectionClosed(this._connection);
                synchronized (SocketConnector.this._connections) {
                    SocketConnector.this._connections.remove(this);
                    if (!this._socket.isClosed()) {
                        currentTimeMillis = System.currentTimeMillis();
                        maxIdleTime = getMaxIdleTime();
                        this._socket.setSoTimeout(getMaxIdleTime());
                        while (this._socket.getInputStream().read() >= 0) {
                            if (System.currentTimeMillis() - currentTimeMillis >= ((long) maxIdleTime)) {
                                break;
                            }
                        }
                        if (!this._socket.isClosed()) {
                            this._socket.close();
                        }
                    }
                }
            } catch (Throwable e2222222) {
                try {
                    SocketConnector.LOG.warn("handle failed?", e2222222);
                    try {
                        close();
                    } catch (Throwable e22222222) {
                        SocketConnector.LOG.ignore(e22222222);
                    }
                    SocketConnector.this.connectionClosed(this._connection);
                    synchronized (SocketConnector.this._connections) {
                        SocketConnector.this._connections.remove(this);
                        if (!this._socket.isClosed()) {
                            currentTimeMillis = System.currentTimeMillis();
                            maxIdleTime = getMaxIdleTime();
                            this._socket.setSoTimeout(getMaxIdleTime());
                            while (this._socket.getInputStream().read() >= 0) {
                                if (System.currentTimeMillis() - currentTimeMillis >= ((long) maxIdleTime)) {
                                    break;
                                }
                            }
                            if (!this._socket.isClosed()) {
                                this._socket.close();
                            }
                        }
                    }
                } catch (Throwable th) {
                    SocketConnector.this.connectionClosed(this._connection);
                    synchronized (SocketConnector.this._connections) {
                        SocketConnector.this._connections.remove(this);
                        try {
                            if (!this._socket.isClosed()) {
                                long currentTimeMillis2 = System.currentTimeMillis();
                                int maxIdleTime2 = getMaxIdleTime();
                                this._socket.setSoTimeout(getMaxIdleTime());
                                while (this._socket.getInputStream().read() >= 0) {
                                    if (System.currentTimeMillis() - currentTimeMillis2 >= ((long) maxIdleTime2)) {
                                        break;
                                    }
                                }
                                if (!this._socket.isClosed()) {
                                    this._socket.close();
                                }
                            }
                        } catch (Throwable e3) {
                            SocketConnector.LOG.ignore(e3);
                        }
                    }
                }
            }
        }
    }

    public Object getConnection() {
        return this._serverSocket;
    }

    public void open() throws IOException {
        ServerSocket serverSocket = this._serverSocket;
        if (serverSocket == null || serverSocket.isClosed()) {
            this._serverSocket = newServerSocket(getHost(), getPort(), getAcceptQueueSize());
        }
        this._serverSocket.setReuseAddress(getReuseAddress());
        this._localPort = this._serverSocket.getLocalPort();
        if (this._localPort <= 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("port not allocated for ");
            stringBuilder.append(this);
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    protected ServerSocket newServerSocket(String str, int i, int i2) throws IOException {
        return str == null ? new ServerSocket(i, i2) : new ServerSocket(i, i2, InetAddress.getByName(str));
    }

    public void close() throws IOException {
        ServerSocket serverSocket = this._serverSocket;
        if (serverSocket != null) {
            serverSocket.close();
        }
        this._serverSocket = null;
        this._localPort = -2;
    }

    public void accept(int i) throws IOException, InterruptedException {
        i = this._serverSocket.accept();
        configure(i);
        new ConnectorEndPoint(i).dispatch();
    }

    protected Connection newConnection(EndPoint endPoint) {
        return new BlockingHttpConnection(this, endPoint, getServer());
    }

    public void customize(EndPoint endPoint, Request request) throws IOException {
        ((ConnectorEndPoint) endPoint).setMaxIdleTime(isLowResources() ? this._lowResourceMaxIdleTime : this._maxIdleTime);
        super.customize(endPoint, request);
    }

    public int getLocalPort() {
        return this._localPort;
    }

    protected void doStart() throws Exception {
        this._connections.clear();
        super.doStart();
    }

    protected void doStop() throws Exception {
        super.doStop();
        Set<ConnectorEndPoint> hashSet = new HashSet();
        synchronized (this._connections) {
            hashSet.addAll(this._connections);
        }
        for (ConnectorEndPoint close : hashSet) {
            close.close();
        }
    }

    public void dump(Appendable appendable, String str) throws IOException {
        super.dump(appendable, str);
        Set hashSet = new HashSet();
        synchronized (this._connections) {
            hashSet.addAll(this._connections);
        }
        AggregateLifeCycle.dump(appendable, str, new Collection[]{hashSet});
    }
}
