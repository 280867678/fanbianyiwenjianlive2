package org.eclipse.jetty.server.nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.channels.ByteChannel;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.Set;
import org.eclipse.jetty.io.Buffer;
import org.eclipse.jetty.io.ConnectedEndPoint;
import org.eclipse.jetty.io.Connection;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.io.nio.ChannelEndPoint;
import org.eclipse.jetty.server.BlockingHttpConnection;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.util.ConcurrentHashSet;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class BlockingChannelConnector extends AbstractNIOConnector {
    private static final Logger LOG = Log.getLogger(BlockingChannelConnector.class);
    private transient ServerSocketChannel _acceptChannel;
    private final Set<BlockingChannelEndPoint> _endpoints = new ConcurrentHashSet();

    private class BlockingChannelEndPoint extends ChannelEndPoint implements Runnable, ConnectedEndPoint {
        private Connection _connection;
        private volatile long _idleTimestamp;
        private int _timeout;

        BlockingChannelEndPoint(ByteChannel byteChannel) throws IOException {
            super(byteChannel, BlockingChannelConnector.this._maxIdleTime);
            this._connection = new BlockingHttpConnection(BlockingChannelConnector.this, this, BlockingChannelConnector.this.getServer());
        }

        public Connection getConnection() {
            return this._connection;
        }

        public void setConnection(Connection connection) {
            this._connection = connection;
        }

        public void checkIdleTimestamp(long j) {
            if (this._idleTimestamp != 0 && this._timeout > 0 && j > this._idleTimestamp + ((long) this._timeout)) {
                idleExpired();
            }
        }

        protected void idleExpired() {
            try {
                super.close();
            } catch (Throwable e) {
                BlockingChannelConnector.LOG.ignore(e);
            }
        }

        void dispatch() throws IOException {
            if (!BlockingChannelConnector.this.getThreadPool().dispatch(this)) {
                BlockingChannelConnector.LOG.warn("dispatch failed for  {}", new Object[]{this._connection});
                super.close();
            }
        }

        public int fill(Buffer buffer) throws IOException {
            this._idleTimestamp = System.currentTimeMillis();
            return super.fill(buffer);
        }

        public int flush(Buffer buffer) throws IOException {
            this._idleTimestamp = System.currentTimeMillis();
            return super.flush(buffer);
        }

        public int flush(Buffer buffer, Buffer buffer2, Buffer buffer3) throws IOException {
            this._idleTimestamp = System.currentTimeMillis();
            return super.flush(buffer, buffer2, buffer3);
        }

        public void run() {
            long currentTimeMillis;
            int maxIdleTime;
            try {
                this._timeout = getMaxIdleTime();
                BlockingChannelConnector.this.connectionOpened(this._connection);
                BlockingChannelConnector.this._endpoints.add(this);
                while (isOpen()) {
                    this._idleTimestamp = System.currentTimeMillis();
                    if (this._connection.isIdle()) {
                        if (BlockingChannelConnector.this.getServer().getThreadPool().isLowOnThreads()) {
                            int lowResourcesMaxIdleTime = BlockingChannelConnector.this.getLowResourcesMaxIdleTime();
                            if (lowResourcesMaxIdleTime >= 0 && this._timeout != lowResourcesMaxIdleTime) {
                                this._timeout = lowResourcesMaxIdleTime;
                            }
                        }
                    } else if (this._timeout != getMaxIdleTime()) {
                        this._timeout = getMaxIdleTime();
                    }
                    this._connection = this._connection.handle();
                }
                BlockingChannelConnector.this.connectionClosed(this._connection);
                BlockingChannelConnector.this._endpoints.remove(this);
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
                    BlockingChannelConnector.LOG.ignore(e);
                }
            } catch (Throwable e2) {
                BlockingChannelConnector.LOG.debug("EOF", e2);
                try {
                    close();
                } catch (Throwable e22) {
                    BlockingChannelConnector.LOG.ignore(e22);
                }
                BlockingChannelConnector.this.connectionClosed(this._connection);
                BlockingChannelConnector.this._endpoints.remove(this);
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
            } catch (Throwable e222) {
                BlockingChannelConnector.LOG.debug("BAD", e222);
                try {
                    super.close();
                } catch (Throwable e2222) {
                    BlockingChannelConnector.LOG.ignore(e2222);
                }
                BlockingChannelConnector.this.connectionClosed(this._connection);
                BlockingChannelConnector.this._endpoints.remove(this);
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
            } catch (Throwable th) {
                BlockingChannelConnector.this.connectionClosed(this._connection);
                BlockingChannelConnector.this._endpoints.remove(this);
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
                    BlockingChannelConnector.LOG.ignore(e3);
                }
            }
        }

        public String toString() {
            return String.format("BCEP@%x{l(%s)<->r(%s),open=%b,ishut=%b,oshut=%b}-{%s}", new Object[]{Integer.valueOf(hashCode()), this._socket.getRemoteSocketAddress(), this._socket.getLocalSocketAddress(), Boolean.valueOf(isOpen()), Boolean.valueOf(isInputShutdown()), Boolean.valueOf(isOutputShutdown()), this._connection});
        }
    }

    public Object getConnection() {
        return this._acceptChannel;
    }

    protected void doStart() throws Exception {
        super.doStart();
        getThreadPool().dispatch(new Runnable() {
            public void run() {
                while (BlockingChannelConnector.this.isRunning()) {
                    try {
                        Thread.sleep(400);
                        long currentTimeMillis = System.currentTimeMillis();
                        for (BlockingChannelEndPoint checkIdleTimestamp : BlockingChannelConnector.this._endpoints) {
                            checkIdleTimestamp.checkIdleTimestamp(currentTimeMillis);
                        }
                    } catch (Throwable e) {
                        BlockingChannelConnector.LOG.ignore(e);
                    } catch (Throwable e2) {
                        BlockingChannelConnector.LOG.warn(e2);
                    }
                }
            }
        });
    }

    public void open() throws IOException {
        this._acceptChannel = ServerSocketChannel.open();
        this._acceptChannel.configureBlocking(true);
        this._acceptChannel.socket().bind(getHost() == null ? new InetSocketAddress(getPort()) : new InetSocketAddress(getHost(), getPort()), getAcceptQueueSize());
    }

    public void close() throws IOException {
        ServerSocketChannel serverSocketChannel = this._acceptChannel;
        if (serverSocketChannel != null) {
            serverSocketChannel.close();
        }
        this._acceptChannel = null;
    }

    public void accept(int i) throws IOException, InterruptedException {
        i = this._acceptChannel.accept();
        i.configureBlocking(true);
        configure(i.socket());
        new BlockingChannelEndPoint(i).dispatch();
    }

    public void customize(EndPoint endPoint, Request request) throws IOException {
        super.customize(endPoint, request);
        endPoint.setMaxIdleTime(this._maxIdleTime);
        configure(((SocketChannel) endPoint.getTransport()).socket());
    }

    public int getLocalPort() {
        ServerSocketChannel serverSocketChannel = this._acceptChannel;
        if (serverSocketChannel != null) {
            if (serverSocketChannel.isOpen()) {
                return this._acceptChannel.socket().getLocalPort();
            }
        }
        return -1;
    }
}
