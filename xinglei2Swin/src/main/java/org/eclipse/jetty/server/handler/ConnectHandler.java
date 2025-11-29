package org.eclipse.jetty.server.handler;

import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.HttpMethods;
import org.eclipse.jetty.http.HttpParser;
import org.eclipse.jetty.io.AbstractConnection;
import org.eclipse.jetty.io.AsyncEndPoint;
import org.eclipse.jetty.io.Buffer;
import org.eclipse.jetty.io.ConnectedEndPoint;
import org.eclipse.jetty.io.Connection;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.io.nio.AsyncConnection;
import org.eclipse.jetty.io.nio.IndirectNIOBuffer;
import org.eclipse.jetty.io.nio.SelectChannelEndPoint;
import org.eclipse.jetty.io.nio.SelectorManager;
import org.eclipse.jetty.io.nio.SelectorManager.SelectSet;
import org.eclipse.jetty.server.AbstractHttpConnection;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.util.HostMap;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.component.AggregateLifeCycle;
import org.eclipse.jetty.util.component.LifeCycle;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.thread.ThreadPool;
import org.slf4j.Marker;

public class ConnectHandler extends HandlerWrapper {
    private static final Logger LOG = Log.getLogger(ConnectHandler.class);
    private HostMap<String> _black;
    private volatile int _connectTimeout;
    private volatile boolean _privateThreadPool;
    private final SelectorManager _selectorManager;
    private volatile ThreadPool _threadPool;
    private HostMap<String> _white;
    private volatile int _writeTimeout;

    public class ClientToProxyConnection implements AsyncConnection {
        private final Buffer _buffer = new IndirectNIOBuffer(4096);
        private final SocketChannel _channel;
        private final ConcurrentMap<String, Object> _context;
        private final EndPoint _endPoint;
        private boolean _firstTime = true;
        private final long _timestamp;
        private volatile ProxyToServerConnection _toServer;

        public boolean isIdle() {
            return false;
        }

        public boolean isSuspended() {
            return false;
        }

        public void onClose() {
        }

        public void onInputShutdown() throws IOException {
        }

        public ClientToProxyConnection(ConcurrentMap<String, Object> concurrentMap, SocketChannel socketChannel, EndPoint endPoint, long j) {
            this._context = concurrentMap;
            this._channel = socketChannel;
            this._endPoint = endPoint;
            this._timestamp = j;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder("ClientToProxy");
            stringBuilder.append("(:");
            stringBuilder.append(this._endPoint.getLocalPort());
            stringBuilder.append("<=>:");
            stringBuilder.append(this._endPoint.getRemotePort());
            stringBuilder.append(")");
            return stringBuilder.toString();
        }

        public Connection handle() throws IOException {
            Logger access$300;
            StringBuilder stringBuilder;
            String str = ": unexpected exception";
            String str2 = "{}: end reading from client";
            ConnectHandler.LOG.debug("{}: begin reading from client", new Object[]{this});
            try {
                if (this._firstTime) {
                    this._firstTime = false;
                    ConnectHandler.this.register(this._channel, this._toServer);
                    ConnectHandler.LOG.debug("{}: registered channel {} with connection {}", new Object[]{this, this._channel, this._toServer});
                }
                while (true) {
                    int read = ConnectHandler.this.read(this._endPoint, this._buffer, this._context);
                    if (read == -1) {
                        break;
                    } else if (read == 0) {
                        break;
                    } else {
                        ConnectHandler.LOG.debug("{}: read from client {} bytes {}", new Object[]{this, Integer.valueOf(read), this._endPoint});
                        read = ConnectHandler.this.write(this._toServer._endPoint, this._buffer, this._context);
                        ConnectHandler.LOG.debug("{}: written to {} {} bytes", new Object[]{this, this._toServer, Integer.valueOf(read)});
                    }
                }
                ConnectHandler.LOG.debug("{}: client closed connection {}", new Object[]{this, this._endPoint});
                if (!this._endPoint.isOutputShutdown()) {
                    if (this._endPoint.isOpen()) {
                        this._toServer.shutdownOutput();
                        ConnectHandler.LOG.debug(str2, new Object[]{this});
                        return this;
                    }
                }
                closeServer();
                ConnectHandler.LOG.debug(str2, new Object[]{this});
                return this;
            } catch (Throwable e) {
                ConnectHandler.LOG.debug(e);
                closeServer();
                throw e;
            } catch (Throwable e2) {
                access$300 = ConnectHandler.LOG;
                stringBuilder = new StringBuilder();
                stringBuilder.append(this);
                stringBuilder.append(str);
                access$300.warn(stringBuilder.toString(), e2);
                close();
                throw e2;
            } catch (Throwable e22) {
                access$300 = ConnectHandler.LOG;
                stringBuilder = new StringBuilder();
                stringBuilder.append(this);
                stringBuilder.append(str);
                access$300.warn(stringBuilder.toString(), e22);
                close();
                throw e22;
            } catch (Throwable th) {
                ConnectHandler.LOG.debug(str2, new Object[]{this});
            }
        }

        public long getTimeStamp() {
            return this._timestamp;
        }

        public void setConnection(ProxyToServerConnection proxyToServerConnection) {
            this._toServer = proxyToServerConnection;
        }

        public void closeClient() throws IOException {
            this._endPoint.close();
        }

        public void closeServer() throws IOException {
            this._toServer.closeServer();
        }

        public void close() {
            try {
                closeClient();
            } catch (Throwable e) {
                Logger access$300 = ConnectHandler.LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this);
                stringBuilder.append(": unexpected exception closing the client");
                access$300.debug(stringBuilder.toString(), e);
            }
            try {
                closeServer();
            } catch (Throwable e2) {
                access$300 = ConnectHandler.LOG;
                stringBuilder = new StringBuilder();
                stringBuilder.append(this);
                stringBuilder.append(": unexpected exception closing the server");
                access$300.debug(stringBuilder.toString(), e2);
            }
        }

        public void shutdownOutput() throws IOException {
            this._endPoint.shutdownOutput();
        }

        public void onIdleExpired(long j) {
            try {
                shutdownOutput();
            } catch (long j2) {
                ConnectHandler.LOG.debug(j2);
                close();
            }
        }
    }

    private class Manager extends SelectorManager {
        protected void endPointClosed(SelectChannelEndPoint selectChannelEndPoint) {
        }

        protected void endPointUpgraded(ConnectedEndPoint connectedEndPoint, Connection connection) {
        }

        private Manager() {
        }

        protected SelectChannelEndPoint newEndPoint(SocketChannel socketChannel, SelectSet selectSet, SelectionKey selectionKey) throws IOException {
            SelectChannelEndPoint selectChannelEndPoint = new SelectChannelEndPoint(socketChannel, selectSet, selectionKey, socketChannel.socket().getSoTimeout());
            selectChannelEndPoint.setConnection(selectSet.getManager().newConnection(socketChannel, selectChannelEndPoint, selectionKey.attachment()));
            selectChannelEndPoint.setMaxIdleTime(ConnectHandler.this._writeTimeout);
            return selectChannelEndPoint;
        }

        public AsyncConnection newConnection(SocketChannel socketChannel, AsyncEndPoint asyncEndPoint, Object obj) {
            ProxyToServerConnection proxyToServerConnection = (ProxyToServerConnection) obj;
            proxyToServerConnection.setTimeStamp(System.currentTimeMillis());
            proxyToServerConnection.setEndPoint(asyncEndPoint);
            return proxyToServerConnection;
        }

        protected void endPointOpened(SelectChannelEndPoint selectChannelEndPoint) {
            ((ProxyToServerConnection) selectChannelEndPoint.getSelectionKey().attachment()).ready();
        }

        public boolean dispatch(Runnable runnable) {
            return ConnectHandler.this._threadPool.dispatch(runnable);
        }
    }

    public class ProxyToServerConnection implements AsyncConnection {
        private final Buffer _buffer = new IndirectNIOBuffer(4096);
        private final ConcurrentMap<String, Object> _context;
        private volatile Buffer _data;
        private volatile AsyncEndPoint _endPoint;
        private final CountDownLatch _ready = new CountDownLatch(1);
        private volatile long _timestamp;
        private volatile ClientToProxyConnection _toClient;

        public boolean isIdle() {
            return false;
        }

        public boolean isSuspended() {
            return false;
        }

        public void onClose() {
        }

        public void onInputShutdown() throws IOException {
        }

        public ProxyToServerConnection(ConcurrentMap<String, Object> concurrentMap, Buffer buffer) {
            this._context = concurrentMap;
            this._data = buffer;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder("ProxyToServer");
            stringBuilder.append("(:");
            stringBuilder.append(this._endPoint.getLocalPort());
            stringBuilder.append("<=>:");
            stringBuilder.append(this._endPoint.getRemotePort());
            stringBuilder.append(")");
            return stringBuilder.toString();
        }

        public Connection handle() throws IOException {
            Logger access$300;
            StringBuilder stringBuilder;
            String str = ": unexpected exception";
            String str2 = "{}: end reading from server";
            ConnectHandler.LOG.debug("{}: begin reading from server", new Object[]{this});
            try {
                writeData();
                while (true) {
                    int read = ConnectHandler.this.read(this._endPoint, this._buffer, this._context);
                    if (read == -1) {
                        break;
                    } else if (read == 0) {
                        break;
                    } else {
                        ConnectHandler.LOG.debug("{}: read from server {} bytes {}", new Object[]{this, Integer.valueOf(read), this._endPoint});
                        read = ConnectHandler.this.write(this._toClient._endPoint, this._buffer, this._context);
                        ConnectHandler.LOG.debug("{}: written to {} {} bytes", new Object[]{this, this._toClient, Integer.valueOf(read)});
                    }
                }
                ConnectHandler.LOG.debug("{}: server closed connection {}", new Object[]{this, this._endPoint});
                if (!this._endPoint.isOutputShutdown()) {
                    if (this._endPoint.isOpen()) {
                        this._toClient.shutdownOutput();
                        ConnectHandler.LOG.debug(str2, new Object[]{this});
                        return this;
                    }
                }
                closeClient();
                ConnectHandler.LOG.debug(str2, new Object[]{this});
                return this;
            } catch (Throwable e) {
                ConnectHandler.LOG.debug(e);
                throw e;
            } catch (Throwable e2) {
                access$300 = ConnectHandler.LOG;
                stringBuilder = new StringBuilder();
                stringBuilder.append(this);
                stringBuilder.append(str);
                access$300.warn(stringBuilder.toString(), e2);
                close();
                throw e2;
            } catch (Throwable e22) {
                access$300 = ConnectHandler.LOG;
                stringBuilder = new StringBuilder();
                stringBuilder.append(this);
                stringBuilder.append(str);
                access$300.warn(stringBuilder.toString(), e22);
                close();
                throw e22;
            } catch (Throwable th) {
                ConnectHandler.LOG.debug(str2, new Object[]{this});
            }
        }

        private void writeData() throws IOException {
            synchronized (this) {
                if (this._data != null) {
                    try {
                        int write = ConnectHandler.this.write(this._endPoint, this._data, this._context);
                        ConnectHandler.LOG.debug("{}: written to server {} bytes", new Object[]{this, Integer.valueOf(write)});
                    } finally {
                        this._data = null;
                    }
                }
            }
        }

        public void setConnection(ClientToProxyConnection clientToProxyConnection) {
            this._toClient = clientToProxyConnection;
        }

        public long getTimeStamp() {
            return this._timestamp;
        }

        public void setTimeStamp(long j) {
            this._timestamp = j;
        }

        public void setEndPoint(AsyncEndPoint asyncEndPoint) {
            this._endPoint = asyncEndPoint;
        }

        public void ready() {
            this._ready.countDown();
        }

        public void waitReady(long j) throws IOException {
            try {
                this._ready.await(j, TimeUnit.MILLISECONDS);
            } catch (final long j2) {
                throw new IOException() {
                };
            }
        }

        public void closeClient() throws IOException {
            this._toClient.closeClient();
        }

        public void closeServer() throws IOException {
            this._endPoint.close();
        }

        public void close() {
            try {
                closeClient();
            } catch (Throwable e) {
                Logger access$300 = ConnectHandler.LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this);
                stringBuilder.append(": unexpected exception closing the client");
                access$300.debug(stringBuilder.toString(), e);
            }
            try {
                closeServer();
            } catch (Throwable e2) {
                access$300 = ConnectHandler.LOG;
                stringBuilder = new StringBuilder();
                stringBuilder.append(this);
                stringBuilder.append(": unexpected exception closing the server");
                access$300.debug(stringBuilder.toString(), e2);
            }
        }

        public void shutdownOutput() throws IOException {
            writeData();
            this._endPoint.shutdownOutput();
        }

        public void onIdleExpired(long j) {
            try {
                shutdownOutput();
            } catch (long j2) {
                ConnectHandler.LOG.debug(j2);
                close();
            }
        }
    }

    protected boolean handleAuthentication(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, String str) throws ServletException, IOException {
        return true;
    }

    protected void prepareContext(HttpServletRequest httpServletRequest, ConcurrentMap<String, Object> concurrentMap) {
    }

    public ConnectHandler() {
        this(null);
    }

    public ConnectHandler(String[] strArr, String[] strArr2) {
        this(null, strArr, strArr2);
    }

    public ConnectHandler(Handler handler) {
        this._selectorManager = new Manager();
        this._connectTimeout = 5000;
        this._writeTimeout = HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT;
        this._white = new HostMap();
        this._black = new HostMap();
        setHandler(handler);
    }

    public ConnectHandler(Handler handler, String[] strArr, String[] strArr2) {
        this._selectorManager = new Manager();
        this._connectTimeout = 5000;
        this._writeTimeout = HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT;
        this._white = new HostMap();
        this._black = new HostMap();
        setHandler(handler);
        set(strArr, this._white);
        set(strArr2, this._black);
    }

    public int getConnectTimeout() {
        return this._connectTimeout;
    }

    public void setConnectTimeout(int i) {
        this._connectTimeout = i;
    }

    public int getWriteTimeout() {
        return this._writeTimeout;
    }

    public void setWriteTimeout(int i) {
        this._writeTimeout = i;
    }

    public void setServer(Server server) {
        super.setServer(server);
        server.getContainer().update(this, null, this._selectorManager, "selectManager");
        if (this._privateThreadPool) {
            server.getContainer().update(this, null, Boolean.valueOf(this._privateThreadPool), "threadpool", true);
        } else {
            this._threadPool = server.getThreadPool();
        }
    }

    public ThreadPool getThreadPool() {
        return this._threadPool;
    }

    public void setThreadPool(ThreadPool threadPool) {
        if (getServer() != null) {
            getServer().getContainer().update(this, this._privateThreadPool ? this._threadPool : null, threadPool, "threadpool", true);
        }
        this._privateThreadPool = threadPool != null;
        this._threadPool = threadPool;
    }

    protected void doStart() throws Exception {
        super.doStart();
        if (this._threadPool == null) {
            this._threadPool = getServer().getThreadPool();
            this._privateThreadPool = false;
        }
        if ((this._threadPool instanceof LifeCycle) && !((LifeCycle) this._threadPool).isRunning()) {
            ((LifeCycle) this._threadPool).start();
        }
        this._selectorManager.start();
    }

    protected void doStop() throws Exception {
        this._selectorManager.stop();
        ThreadPool threadPool = this._threadPool;
        if (this._privateThreadPool && this._threadPool != null && (threadPool instanceof LifeCycle)) {
            ((LifeCycle) threadPool).stop();
        }
        super.doStop();
    }

    public void handle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        if (HttpMethods.CONNECT.equalsIgnoreCase(httpServletRequest.getMethod())) {
            LOG.debug("CONNECT request for {}", new Object[]{httpServletRequest.getRequestURI()});
            try {
                handleConnect(request, httpServletRequest, httpServletResponse, httpServletRequest.getRequestURI());
                return;
            } catch (String str2) {
                httpServletRequest = LOG;
                httpServletResponse = new StringBuilder();
                httpServletResponse.append("ConnectHandler ");
                httpServletResponse.append(request.getUri());
                httpServletResponse.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                httpServletResponse.append(str2);
                httpServletRequest.warn(httpServletResponse.toString(), new Object[0]);
                LOG.debug(str2);
                return;
            }
        }
        super.handle(str2, request, httpServletRequest, httpServletResponse);
    }

    protected void handleConnect(Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, String str) throws ServletException, IOException {
        StringBuilder stringBuilder;
        if (handleAuthentication(httpServletRequest, httpServletResponse, str)) {
            int i = 80;
            int indexOf = str.indexOf(58);
            int i2 = 0;
            if (indexOf > 0) {
                String substring = str.substring(0, indexOf);
                i = Integer.parseInt(str.substring(indexOf + 1));
                str = substring;
            }
            if (validateDestination(str)) {
                try {
                    int i3;
                    str = connectToServer(httpServletRequest, str, i);
                    AbstractHttpConnection currentConnection = AbstractHttpConnection.getCurrentConnection();
                    Buffer headerBuffer = ((HttpParser) currentConnection.getParser()).getHeaderBuffer();
                    Buffer bodyBuffer = ((HttpParser) currentConnection.getParser()).getBodyBuffer();
                    if (headerBuffer == null) {
                        i3 = 0;
                    } else {
                        i3 = headerBuffer.length();
                    }
                    if (bodyBuffer != null) {
                        i2 = bodyBuffer.length();
                    }
                    i3 += i2;
                    Buffer buffer = null;
                    if (i3 > 0) {
                        buffer = new IndirectNIOBuffer(i3);
                        if (headerBuffer != null) {
                            buffer.put(headerBuffer);
                            headerBuffer.clear();
                        }
                        if (bodyBuffer != null) {
                            buffer.put(bodyBuffer);
                            bodyBuffer.clear();
                        }
                    }
                    ConcurrentMap concurrentHashMap = new ConcurrentHashMap();
                    prepareContext(httpServletRequest, concurrentHashMap);
                    str = prepareConnections(concurrentHashMap, str, buffer);
                    httpServletResponse.setStatus(200);
                    request.getConnection().getGenerator().setPersistent(true);
                    httpServletResponse.getOutputStream().close();
                    upgradeConnection(httpServletRequest, httpServletResponse, str);
                    return;
                } catch (HttpServletRequest httpServletRequest2) {
                    str = LOG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("ConnectHandler: SocketException ");
                    stringBuilder.append(httpServletRequest2.getMessage());
                    str.info(stringBuilder.toString(), new Object[0]);
                    httpServletResponse.setStatus(500);
                    request.setHandled(true);
                    return;
                } catch (HttpServletRequest httpServletRequest22) {
                    str = LOG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("ConnectHandler: SocketTimeoutException");
                    stringBuilder.append(httpServletRequest22.getMessage());
                    str.info(stringBuilder.toString(), new Object[0]);
                    httpServletResponse.setStatus(504);
                    request.setHandled(true);
                    return;
                } catch (HttpServletRequest httpServletRequest222) {
                    str = LOG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("ConnectHandler: IOException");
                    stringBuilder.append(httpServletRequest222.getMessage());
                    str.info(stringBuilder.toString(), new Object[0]);
                    httpServletResponse.setStatus(500);
                    request.setHandled(true);
                    return;
                }
            }
            httpServletRequest222 = LOG;
            stringBuilder = new StringBuilder();
            stringBuilder.append("ProxyHandler: Forbidden destination ");
            stringBuilder.append(str);
            httpServletRequest222.info(stringBuilder.toString(), new Object[0]);
            httpServletResponse.setStatus(403);
            request.setHandled(true);
        }
    }

    private ClientToProxyConnection prepareConnections(ConcurrentMap<String, Object> concurrentMap, SocketChannel socketChannel, Buffer buffer) {
        AbstractConnection currentConnection = AbstractHttpConnection.getCurrentConnection();
        buffer = newProxyToServerConnection(concurrentMap, buffer);
        concurrentMap = newClientToProxyConnection(concurrentMap, socketChannel, currentConnection.getEndPoint(), currentConnection.getTimeStamp());
        concurrentMap.setConnection(buffer);
        buffer.setConnection(concurrentMap);
        return concurrentMap;
    }

    protected ClientToProxyConnection newClientToProxyConnection(ConcurrentMap<String, Object> concurrentMap, SocketChannel socketChannel, EndPoint endPoint, long j) {
        return new ClientToProxyConnection(concurrentMap, socketChannel, endPoint, j);
    }

    protected ProxyToServerConnection newProxyToServerConnection(ConcurrentMap<String, Object> concurrentMap, Buffer buffer) {
        return new ProxyToServerConnection(concurrentMap, buffer);
    }

    private SocketChannel connectToServer(HttpServletRequest httpServletRequest, String str, int i) throws IOException {
        httpServletRequest = connect(httpServletRequest, str, i);
        httpServletRequest.configureBlocking(null);
        return httpServletRequest;
    }

    protected SocketChannel connect(HttpServletRequest httpServletRequest, String str, int i) throws IOException {
        httpServletRequest = SocketChannel.open();
        String str2 = ":";
        if (httpServletRequest != null) {
            try {
                LOG.debug("Establishing connection to {}:{}", new Object[]{str, Integer.valueOf(i)});
                httpServletRequest.socket().setTcpNoDelay(true);
                httpServletRequest.socket().connect(new InetSocketAddress(str, i), getConnectTimeout());
                LOG.debug("Established connection to {}:{}", new Object[]{str, Integer.valueOf(i)});
                return httpServletRequest;
            } catch (Throwable e) {
                Logger logger = LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to establish connection to ");
                stringBuilder.append(str);
                stringBuilder.append(str2);
                stringBuilder.append(i);
                logger.debug(stringBuilder.toString(), e);
                try {
                    httpServletRequest.close();
                } catch (HttpServletRequest httpServletRequest2) {
                    LOG.ignore(httpServletRequest2);
                }
                throw e;
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("unable to connect to ");
        stringBuilder2.append(str);
        stringBuilder2.append(str2);
        stringBuilder2.append(i);
        throw new IOException(stringBuilder2.toString());
    }

    private void upgradeConnection(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Connection connection) throws IOException {
        httpServletRequest.setAttribute("org.eclipse.jetty.io.Connection", connection);
        httpServletResponse.setStatus(101);
        LOG.debug("Upgraded connection to {}", new Object[]{connection});
    }

    private void register(SocketChannel socketChannel, ProxyToServerConnection proxyToServerConnection) throws IOException {
        this._selectorManager.register(socketChannel, proxyToServerConnection);
        proxyToServerConnection.waitReady((long) this._connectTimeout);
    }

    protected int read(EndPoint endPoint, Buffer buffer, ConcurrentMap<String, Object> concurrentMap) throws IOException {
        return endPoint.fill(buffer);
    }

    protected int write(EndPoint endPoint, Buffer buffer, ConcurrentMap<String, Object> concurrentMap) throws IOException {
        if (buffer == null) {
            return 0;
        }
        int length = buffer.length();
        StringBuilder stringBuilder = LOG.isDebugEnabled() ? new StringBuilder() : null;
        int flush = endPoint.flush(buffer);
        if (stringBuilder != null) {
            stringBuilder.append(flush);
        }
        while (buffer.length() > 0 && !endPoint.isOutputShutdown()) {
            if (!endPoint.isBlocking()) {
                if (!endPoint.blockWritable((long) getWriteTimeout())) {
                    throw new IOException("Write timeout");
                }
            }
            flush = endPoint.flush(buffer);
            if (stringBuilder != null) {
                stringBuilder.append(Marker.ANY_NON_NULL_MARKER);
                stringBuilder.append(flush);
            }
        }
        LOG.debug("Written {}/{} bytes {}", new Object[]{stringBuilder, Integer.valueOf(length), endPoint});
        buffer.compact();
        return length;
    }

    public void addWhite(String str) {
        add(str, this._white);
    }

    public void addBlack(String str) {
        add(str, this._black);
    }

    public void setWhite(String[] strArr) {
        set(strArr, this._white);
    }

    public void setBlack(String[] strArr) {
        set(strArr, this._black);
    }

    protected void set(String[] strArr, HostMap<String> hostMap) {
        hostMap.clear();
        if (strArr != null && strArr.length > 0) {
            for (String add : strArr) {
                add(add, hostMap);
            }
        }
    }

    private void add(String str, HostMap<String> hostMap) {
        if (str != null && str.length() > 0) {
            str = str.trim();
            if (hostMap.get(str) == null) {
                hostMap.put(str, (Object) str);
            }
        }
    }

    public boolean validateDestination(String str) {
        if (this._white.size() > 0 && this._white.getLazyMatches(str) == null) {
            return false;
        }
        if (this._black.size() <= 0 || this._black.getLazyMatches(str) == null) {
            return true;
        }
        return false;
    }

    public void dump(Appendable appendable, String str) throws IOException {
        dumpThis(appendable);
        if (this._privateThreadPool) {
            r0 = new Collection[3];
            r0[0] = Arrays.asList(new Object[]{this._threadPool, this._selectorManager});
            r0[1] = TypeUtil.asList(getHandlers());
            r0[2] = getBeans();
            AggregateLifeCycle.dump(appendable, str, r0);
            return;
        }
        r0 = new Collection[3];
        r0[0] = Arrays.asList(new SelectorManager[]{this._selectorManager});
        r0[1] = TypeUtil.asList(getHandlers());
        r0[2] = getBeans();
        AggregateLifeCycle.dump(appendable, str, r0);
    }
}
