package org.eclipse.jetty.server;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicLong;
import org.eclipse.jetty.http.HttpBuffers;
import org.eclipse.jetty.http.HttpBuffersImpl;
import org.eclipse.jetty.http.HttpFields;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.io.Buffers;
import org.eclipse.jetty.io.Buffers.Type;
import org.eclipse.jetty.io.Connection;
import org.eclipse.jetty.io.EndPoint;
import org.eclipse.jetty.util.StringUtil;
import org.eclipse.jetty.util.component.AggregateLifeCycle;
import org.eclipse.jetty.util.component.Dumpable;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.statistic.CounterStatistic;
import org.eclipse.jetty.util.statistic.SampleStatistic;
import org.eclipse.jetty.util.thread.ThreadPool;

public abstract class AbstractConnector extends AggregateLifeCycle implements HttpBuffers, Connector, Dumpable {
    private static final Logger LOG = Log.getLogger(AbstractConnector.class);
    private int _acceptQueueSize;
    private int _acceptorPriorityOffset;
    private transient Thread[] _acceptorThreads;
    private int _acceptors;
    protected final HttpBuffersImpl _buffers;
    private int _confidentialPort;
    private String _confidentialScheme;
    private final SampleStatistic _connectionDurationStats;
    private final CounterStatistic _connectionStats;
    private boolean _forwarded;
    private String _forwardedCipherSuiteHeader;
    private String _forwardedForHeader;
    private String _forwardedHostHeader;
    private String _forwardedProtoHeader;
    private String _forwardedServerHeader;
    private String _forwardedSslSessionIdHeader;
    private String _host;
    private String _hostHeader;
    private int _integralPort;
    private String _integralScheme;
    protected int _lowResourceMaxIdleTime;
    protected int _maxIdleTime;
    private String _name;
    private int _port = 0;
    private final SampleStatistic _requestStats;
    private boolean _reuseAddress;
    private Server _server;
    protected int _soLingerTime;
    private final AtomicLong _statsStartedAt;
    private ThreadPool _threadPool;
    private boolean _useDNS;

    private class Acceptor implements Runnable {
        int _acceptor = null;

        Acceptor(int i) {
            this._acceptor = i;
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
            r6 = this;
            r0 = java.lang.Thread.currentThread();
            r1 = org.eclipse.jetty.server.AbstractConnector.this;
            monitor-enter(r1);
            r2 = org.eclipse.jetty.server.AbstractConnector.this;	 Catch:{ all -> 0x00da }
            r2 = r2._acceptorThreads;	 Catch:{ all -> 0x00da }
            if (r2 != 0) goto L_0x0011;
        L_0x000f:
            monitor-exit(r1);	 Catch:{ all -> 0x00da }
            return;
        L_0x0011:
            r2 = org.eclipse.jetty.server.AbstractConnector.this;	 Catch:{ all -> 0x00da }
            r2 = r2._acceptorThreads;	 Catch:{ all -> 0x00da }
            r3 = r6._acceptor;	 Catch:{ all -> 0x00da }
            r2[r3] = r0;	 Catch:{ all -> 0x00da }
            r2 = org.eclipse.jetty.server.AbstractConnector.this;	 Catch:{ all -> 0x00da }
            r2 = r2._acceptorThreads;	 Catch:{ all -> 0x00da }
            r3 = r6._acceptor;	 Catch:{ all -> 0x00da }
            r2 = r2[r3];	 Catch:{ all -> 0x00da }
            r2 = r2.getName();	 Catch:{ all -> 0x00da }
            r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00da }
            r3.<init>();	 Catch:{ all -> 0x00da }
            r3.append(r2);	 Catch:{ all -> 0x00da }
            r4 = " Acceptor";
            r3.append(r4);	 Catch:{ all -> 0x00da }
            r4 = r6._acceptor;	 Catch:{ all -> 0x00da }
            r3.append(r4);	 Catch:{ all -> 0x00da }
            r4 = " ";
            r3.append(r4);	 Catch:{ all -> 0x00da }
            r4 = org.eclipse.jetty.server.AbstractConnector.this;	 Catch:{ all -> 0x00da }
            r3.append(r4);	 Catch:{ all -> 0x00da }
            r3 = r3.toString();	 Catch:{ all -> 0x00da }
            r0.setName(r3);	 Catch:{ all -> 0x00da }
            monitor-exit(r1);	 Catch:{ all -> 0x00da }
            r1 = r0.getPriority();
            r3 = 0;
            r4 = org.eclipse.jetty.server.AbstractConnector.this;	 Catch:{ all -> 0x00b9 }
            r4 = r4._acceptorPriorityOffset;	 Catch:{ all -> 0x00b9 }
            r4 = r1 - r4;
            r0.setPriority(r4);	 Catch:{ all -> 0x00b9 }
        L_0x005d:
            r4 = org.eclipse.jetty.server.AbstractConnector.this;	 Catch:{ all -> 0x00b9 }
            r4 = r4.isRunning();	 Catch:{ all -> 0x00b9 }
            if (r4 == 0) goto L_0x0099;
        L_0x0065:
            r4 = org.eclipse.jetty.server.AbstractConnector.this;	 Catch:{ all -> 0x00b9 }
            r4 = r4.getConnection();	 Catch:{ all -> 0x00b9 }
            if (r4 == 0) goto L_0x0099;
        L_0x006d:
            r4 = org.eclipse.jetty.server.AbstractConnector.this;	 Catch:{ EofException -> 0x0090, IOException -> 0x0087, InterruptedException -> 0x007e, all -> 0x0075 }
            r5 = r6._acceptor;	 Catch:{ EofException -> 0x0090, IOException -> 0x0087, InterruptedException -> 0x007e, all -> 0x0075 }
            r4.accept(r5);	 Catch:{ EofException -> 0x0090, IOException -> 0x0087, InterruptedException -> 0x007e, all -> 0x0075 }
            goto L_0x005d;
        L_0x0075:
            r4 = move-exception;
            r5 = org.eclipse.jetty.server.AbstractConnector.LOG;	 Catch:{ all -> 0x00b9 }
            r5.warn(r4);	 Catch:{ all -> 0x00b9 }
            goto L_0x005d;
        L_0x007e:
            r4 = move-exception;
            r5 = org.eclipse.jetty.server.AbstractConnector.LOG;	 Catch:{ all -> 0x00b9 }
            r5.ignore(r4);	 Catch:{ all -> 0x00b9 }
            goto L_0x005d;
        L_0x0087:
            r4 = move-exception;
            r5 = org.eclipse.jetty.server.AbstractConnector.LOG;	 Catch:{ all -> 0x00b9 }
            r5.ignore(r4);	 Catch:{ all -> 0x00b9 }
            goto L_0x005d;
        L_0x0090:
            r4 = move-exception;
            r5 = org.eclipse.jetty.server.AbstractConnector.LOG;	 Catch:{ all -> 0x00b9 }
            r5.ignore(r4);	 Catch:{ all -> 0x00b9 }
            goto L_0x005d;
        L_0x0099:
            r0.setPriority(r1);
            r0.setName(r2);
            r4 = org.eclipse.jetty.server.AbstractConnector.this;
            monitor-enter(r4);
            r0 = org.eclipse.jetty.server.AbstractConnector.this;	 Catch:{ all -> 0x00b6 }
            r0 = r0._acceptorThreads;	 Catch:{ all -> 0x00b6 }
            if (r0 == 0) goto L_0x00b4;
        L_0x00aa:
            r0 = org.eclipse.jetty.server.AbstractConnector.this;	 Catch:{ all -> 0x00b6 }
            r0 = r0._acceptorThreads;	 Catch:{ all -> 0x00b6 }
            r1 = r6._acceptor;	 Catch:{ all -> 0x00b6 }
            r0[r1] = r3;	 Catch:{ all -> 0x00b6 }
        L_0x00b4:
            monitor-exit(r4);	 Catch:{ all -> 0x00b6 }
            return;
        L_0x00b6:
            r0 = move-exception;
            monitor-exit(r4);	 Catch:{ all -> 0x00b6 }
            throw r0;
        L_0x00b9:
            r4 = move-exception;
            r0.setPriority(r1);
            r0.setName(r2);
            r0 = org.eclipse.jetty.server.AbstractConnector.this;
            monitor-enter(r0);
            r1 = org.eclipse.jetty.server.AbstractConnector.this;	 Catch:{ all -> 0x00d7 }
            r1 = r1._acceptorThreads;	 Catch:{ all -> 0x00d7 }
            if (r1 == 0) goto L_0x00d5;
        L_0x00cb:
            r1 = org.eclipse.jetty.server.AbstractConnector.this;	 Catch:{ all -> 0x00d7 }
            r1 = r1._acceptorThreads;	 Catch:{ all -> 0x00d7 }
            r2 = r6._acceptor;	 Catch:{ all -> 0x00d7 }
            r1[r2] = r3;	 Catch:{ all -> 0x00d7 }
        L_0x00d5:
            monitor-exit(r0);	 Catch:{ all -> 0x00d7 }
            throw r4;
        L_0x00d7:
            r1 = move-exception;
            monitor-exit(r0);	 Catch:{ all -> 0x00d7 }
            throw r1;
        L_0x00da:
            r0 = move-exception;
            monitor-exit(r1);	 Catch:{ all -> 0x00da }
            goto L_0x00de;
        L_0x00dd:
            throw r0;
        L_0x00de:
            goto L_0x00dd;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.AbstractConnector.Acceptor.run():void");
        }
    }

    protected abstract void accept(int i) throws IOException, InterruptedException;

    public boolean isIntegral(Request request) {
        return false;
    }

    public void persist(EndPoint endPoint) throws IOException {
    }

    public void stopAccept(int i) throws Exception {
    }

    public AbstractConnector() {
        String str = "https";
        this._integralScheme = str;
        this._integralPort = 0;
        this._confidentialScheme = str;
        this._confidentialPort = 0;
        this._acceptQueueSize = 0;
        this._acceptors = 1;
        this._acceptorPriorityOffset = 0;
        this._forwardedHostHeader = HttpHeaders.X_FORWARDED_HOST;
        this._forwardedServerHeader = HttpHeaders.X_FORWARDED_SERVER;
        this._forwardedForHeader = HttpHeaders.X_FORWARDED_FOR;
        this._forwardedProtoHeader = HttpHeaders.X_FORWARDED_PROTO;
        this._reuseAddress = true;
        this._maxIdleTime = 200000;
        this._lowResourceMaxIdleTime = -1;
        this._soLingerTime = -1;
        this._statsStartedAt = new AtomicLong(-1);
        this._connectionStats = new CounterStatistic();
        this._requestStats = new SampleStatistic();
        this._connectionDurationStats = new SampleStatistic();
        this._buffers = new HttpBuffersImpl();
        addBean(this._buffers);
    }

    public Server getServer() {
        return this._server;
    }

    public void setServer(Server server) {
        this._server = server;
    }

    public ThreadPool getThreadPool() {
        return this._threadPool;
    }

    public void setThreadPool(ThreadPool threadPool) {
        removeBean(this._threadPool);
        this._threadPool = threadPool;
        addBean(this._threadPool);
    }

    public void setHost(String str) {
        this._host = str;
    }

    public String getHost() {
        return this._host;
    }

    public void setPort(int i) {
        this._port = i;
    }

    public int getPort() {
        return this._port;
    }

    public int getMaxIdleTime() {
        return this._maxIdleTime;
    }

    public void setMaxIdleTime(int i) {
        this._maxIdleTime = i;
    }

    public int getLowResourcesMaxIdleTime() {
        return this._lowResourceMaxIdleTime;
    }

    public void setLowResourcesMaxIdleTime(int i) {
        this._lowResourceMaxIdleTime = i;
    }

    @Deprecated
    public final int getLowResourceMaxIdleTime() {
        return getLowResourcesMaxIdleTime();
    }

    @Deprecated
    public final void setLowResourceMaxIdleTime(int i) {
        setLowResourcesMaxIdleTime(i);
    }

    public int getSoLingerTime() {
        return this._soLingerTime;
    }

    public int getAcceptQueueSize() {
        return this._acceptQueueSize;
    }

    public void setAcceptQueueSize(int i) {
        this._acceptQueueSize = i;
    }

    public int getAcceptors() {
        return this._acceptors;
    }

    public void setAcceptors(int i) {
        if (i > Runtime.getRuntime().availableProcessors() * 2) {
            Logger logger = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Acceptors should be <=2*availableProcessors: ");
            stringBuilder.append(this);
            logger.warn(stringBuilder.toString(), new Object[0]);
        }
        this._acceptors = i;
    }

    public void setSoLingerTime(int i) {
        this._soLingerTime = i;
    }

    protected void doStart() throws Exception {
        if (this._server != null) {
            open();
            if (this._threadPool == null) {
                this._threadPool = this._server.getThreadPool();
                addBean(this._threadPool, false);
            }
            super.doStart();
            synchronized (this) {
                this._acceptorThreads = new Thread[getAcceptors()];
                int i = 0;
                while (i < this._acceptorThreads.length) {
                    if (this._threadPool.dispatch(new Acceptor(i))) {
                        i++;
                    } else {
                        throw new IllegalStateException("!accepting");
                    }
                }
                if (this._threadPool.isLowOnThreads()) {
                    LOG.warn("insufficient threads configured for {}", new Object[]{this});
                }
            }
            LOG.info("Started {}", new Object[]{this});
            return;
        }
        throw new IllegalStateException("No server");
    }

    protected void doStop() throws Exception {
        try {
            close();
        } catch (Throwable e) {
            LOG.warn(e);
        }
        super.doStop();
        synchronized (this) {
            Thread[] threadArr = this._acceptorThreads;
            this._acceptorThreads = null;
        }
        if (threadArr != null) {
            for (Thread thread : threadArr) {
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
    }

    public void join() throws InterruptedException {
        synchronized (this) {
            Thread[] threadArr = this._acceptorThreads;
        }
        if (threadArr != null) {
            for (Thread thread : threadArr) {
                if (thread != null) {
                    thread.join();
                }
            }
        }
    }

    protected void configure(Socket socket) throws IOException {
        try {
            socket.setTcpNoDelay(true);
            if (this._soLingerTime >= 0) {
                socket.setSoLinger(true, this._soLingerTime / 1000);
            } else {
                socket.setSoLinger(false, 0);
            }
        } catch (Socket socket2) {
            LOG.ignore(socket2);
        }
    }

    public void customize(EndPoint endPoint, Request request) throws IOException {
        if (isForwarded()) {
            checkForwardedHeaders(endPoint, request);
        }
    }

    protected void checkForwardedHeaders(EndPoint endPoint, Request request) throws IOException {
        String stringField;
        endPoint = request.getConnection().getRequestFields();
        if (getForwardedCipherSuiteHeader() != null) {
            stringField = endPoint.getStringField(getForwardedCipherSuiteHeader());
            if (stringField != null) {
                request.setAttribute("javax.servlet.request.cipher_suite", stringField);
            }
        }
        if (getForwardedSslSessionIdHeader() != null) {
            stringField = endPoint.getStringField(getForwardedSslSessionIdHeader());
            if (stringField != null) {
                request.setAttribute("javax.servlet.request.ssl_session_id", stringField);
                request.setScheme("https");
            }
        }
        stringField = getLeftMostFieldValue(endPoint, getForwardedHostHeader());
        String leftMostFieldValue = getLeftMostFieldValue(endPoint, getForwardedServerHeader());
        String leftMostFieldValue2 = getLeftMostFieldValue(endPoint, getForwardedForHeader());
        String leftMostFieldValue3 = getLeftMostFieldValue(endPoint, getForwardedProtoHeader());
        String str = this._hostHeader;
        InetAddress inetAddress = null;
        if (str != null) {
            endPoint.put(HttpHeaders.HOST_BUFFER, str);
            request.setServerName(null);
            request.setServerPort(-1);
            request.getServerName();
        } else if (stringField != null) {
            endPoint.put(HttpHeaders.HOST_BUFFER, stringField);
            request.setServerName(null);
            request.setServerPort(-1);
            request.getServerName();
        } else if (leftMostFieldValue != null) {
            request.setServerName(leftMostFieldValue);
        }
        if (leftMostFieldValue2 != null) {
            request.setRemoteAddr(leftMostFieldValue2);
            if (this._useDNS != null) {
                try {
                    inetAddress = InetAddress.getByName(leftMostFieldValue2);
                } catch (EndPoint endPoint2) {
                    LOG.ignore(endPoint2);
                }
            }
            if (inetAddress != null) {
                leftMostFieldValue2 = inetAddress.getHostName();
            }
            request.setRemoteHost(leftMostFieldValue2);
        }
        if (leftMostFieldValue3 != null) {
            request.setScheme(leftMostFieldValue3);
        }
    }

    protected String getLeftMostFieldValue(HttpFields httpFields, String str) {
        if (str == null) {
            return null;
        }
        httpFields = httpFields.getStringField(str);
        if (httpFields == null) {
            return null;
        }
        str = httpFields.indexOf(44);
        if (str == -1) {
            return httpFields;
        }
        return httpFields.substring(0, str);
    }

    public int getConfidentialPort() {
        return this._confidentialPort;
    }

    public String getConfidentialScheme() {
        return this._confidentialScheme;
    }

    public int getIntegralPort() {
        return this._integralPort;
    }

    public String getIntegralScheme() {
        return this._integralScheme;
    }

    public boolean isConfidential(Request request) {
        return (!this._forwarded || request.getScheme().equalsIgnoreCase("https") == null) ? null : true;
    }

    public void setConfidentialPort(int i) {
        this._confidentialPort = i;
    }

    public void setConfidentialScheme(String str) {
        this._confidentialScheme = str;
    }

    public void setIntegralPort(int i) {
        this._integralPort = i;
    }

    public void setIntegralScheme(String str) {
        this._integralScheme = str;
    }

    public boolean getResolveNames() {
        return this._useDNS;
    }

    public void setResolveNames(boolean z) {
        this._useDNS = z;
    }

    public boolean isForwarded() {
        return this._forwarded;
    }

    public void setForwarded(boolean z) {
        if (z) {
            LOG.debug("{} is forwarded", new Object[]{this});
        }
        this._forwarded = z;
    }

    public String getHostHeader() {
        return this._hostHeader;
    }

    public void setHostHeader(String str) {
        this._hostHeader = str;
    }

    public String getForwardedHostHeader() {
        return this._forwardedHostHeader;
    }

    public void setForwardedHostHeader(String str) {
        this._forwardedHostHeader = str;
    }

    public String getForwardedServerHeader() {
        return this._forwardedServerHeader;
    }

    public void setForwardedServerHeader(String str) {
        this._forwardedServerHeader = str;
    }

    public String getForwardedForHeader() {
        return this._forwardedForHeader;
    }

    public void setForwardedForHeader(String str) {
        this._forwardedForHeader = str;
    }

    public String getForwardedProtoHeader() {
        return this._forwardedProtoHeader;
    }

    public void setForwardedProtoHeader(String str) {
        this._forwardedProtoHeader = str;
    }

    public String getForwardedCipherSuiteHeader() {
        return this._forwardedCipherSuiteHeader;
    }

    public void setForwardedCipherSuiteHeader(String str) {
        this._forwardedCipherSuiteHeader = str;
    }

    public String getForwardedSslSessionIdHeader() {
        return this._forwardedSslSessionIdHeader;
    }

    public void setForwardedSslSessionIdHeader(String str) {
        this._forwardedSslSessionIdHeader = str;
    }

    public int getRequestBufferSize() {
        return this._buffers.getRequestBufferSize();
    }

    public void setRequestBufferSize(int i) {
        this._buffers.setRequestBufferSize(i);
    }

    public int getRequestHeaderSize() {
        return this._buffers.getRequestHeaderSize();
    }

    public void setRequestHeaderSize(int i) {
        this._buffers.setRequestHeaderSize(i);
    }

    public int getResponseBufferSize() {
        return this._buffers.getResponseBufferSize();
    }

    public void setResponseBufferSize(int i) {
        this._buffers.setResponseBufferSize(i);
    }

    public int getResponseHeaderSize() {
        return this._buffers.getResponseHeaderSize();
    }

    public void setResponseHeaderSize(int i) {
        this._buffers.setResponseHeaderSize(i);
    }

    public Type getRequestBufferType() {
        return this._buffers.getRequestBufferType();
    }

    public Type getRequestHeaderType() {
        return this._buffers.getRequestHeaderType();
    }

    public Type getResponseBufferType() {
        return this._buffers.getResponseBufferType();
    }

    public Type getResponseHeaderType() {
        return this._buffers.getResponseHeaderType();
    }

    public void setRequestBuffers(Buffers buffers) {
        this._buffers.setRequestBuffers(buffers);
    }

    public void setResponseBuffers(Buffers buffers) {
        this._buffers.setResponseBuffers(buffers);
    }

    public Buffers getRequestBuffers() {
        return this._buffers.getRequestBuffers();
    }

    public Buffers getResponseBuffers() {
        return this._buffers.getResponseBuffers();
    }

    public void setMaxBuffers(int i) {
        this._buffers.setMaxBuffers(i);
    }

    public int getMaxBuffers() {
        return this._buffers.getMaxBuffers();
    }

    public String toString() {
        Object[] objArr = new Object[3];
        objArr[0] = getClass().getSimpleName();
        objArr[1] = getHost() == null ? StringUtil.ALL_INTERFACES : getHost();
        objArr[2] = Integer.valueOf(getLocalPort() <= 0 ? getPort() : getLocalPort());
        return String.format("%s@%s:%d", objArr);
    }

    public String getName() {
        if (this._name == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getHost() == null ? StringUtil.ALL_INTERFACES : getHost());
            stringBuilder.append(":");
            stringBuilder.append(getLocalPort() <= 0 ? getPort() : getLocalPort());
            this._name = stringBuilder.toString();
        }
        return this._name;
    }

    public void setName(String str) {
        this._name = str;
    }

    public int getRequests() {
        return (int) this._requestStats.getTotal();
    }

    public long getConnectionsDurationTotal() {
        return this._connectionDurationStats.getTotal();
    }

    public int getConnections() {
        return (int) this._connectionStats.getTotal();
    }

    public int getConnectionsOpen() {
        return (int) this._connectionStats.getCurrent();
    }

    public int getConnectionsOpenMax() {
        return (int) this._connectionStats.getMax();
    }

    public double getConnectionsDurationMean() {
        return this._connectionDurationStats.getMean();
    }

    public long getConnectionsDurationMax() {
        return this._connectionDurationStats.getMax();
    }

    public double getConnectionsDurationStdDev() {
        return this._connectionDurationStats.getStdDev();
    }

    public double getConnectionsRequestsMean() {
        return this._requestStats.getMean();
    }

    public int getConnectionsRequestsMax() {
        return (int) this._requestStats.getMax();
    }

    public double getConnectionsRequestsStdDev() {
        return this._requestStats.getStdDev();
    }

    public void statsReset() {
        updateNotEqual(this._statsStartedAt, -1, System.currentTimeMillis());
        this._requestStats.reset();
        this._connectionStats.reset();
        this._connectionDurationStats.reset();
    }

    public void setStatsOn(boolean z) {
        long j = -1;
        if (!z || this._statsStartedAt.get() == -1) {
            if (LOG.isDebugEnabled()) {
                Logger logger = LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Statistics on = ");
                stringBuilder.append(z);
                stringBuilder.append(" for ");
                stringBuilder.append(this);
                logger.debug(stringBuilder.toString(), new Object[0]);
            }
            statsReset();
            AtomicLong atomicLong = this._statsStartedAt;
            if (z) {
                j = System.currentTimeMillis();
            }
            atomicLong.set(j);
        }
    }

    public boolean getStatsOn() {
        return this._statsStartedAt.get() != -1;
    }

    public long getStatsOnMs() {
        long j = this._statsStartedAt.get();
        return j != -1 ? System.currentTimeMillis() - j : 0;
    }

    protected void connectionOpened(Connection connection) {
        if (this._statsStartedAt.get() != -1) {
            this._connectionStats.increment();
        }
    }

    protected void connectionUpgraded(Connection connection, Connection connection2) {
        this._requestStats.set(connection instanceof AbstractHttpConnection ? (long) ((AbstractHttpConnection) connection).getRequests() : 0);
    }

    protected void connectionClosed(Connection connection) {
        connection.onClose();
        if (this._statsStartedAt.get() != -1) {
            long currentTimeMillis = System.currentTimeMillis() - connection.getTimeStamp();
            this._requestStats.set((long) (connection instanceof AbstractHttpConnection ? ((AbstractHttpConnection) connection).getRequests() : null));
            this._connectionStats.decrement();
            this._connectionDurationStats.set(currentTimeMillis);
        }
    }

    public int getAcceptorPriorityOffset() {
        return this._acceptorPriorityOffset;
    }

    public void setAcceptorPriorityOffset(int i) {
        this._acceptorPriorityOffset = i;
    }

    public boolean getReuseAddress() {
        return this._reuseAddress;
    }

    public void setReuseAddress(boolean z) {
        this._reuseAddress = z;
    }

    public boolean isLowResources() {
        ThreadPool threadPool = this._threadPool;
        if (threadPool != null) {
            return threadPool.isLowOnThreads();
        }
        return this._server.getThreadPool().isLowOnThreads();
    }

    private void updateNotEqual(AtomicLong atomicLong, long j, long j2) {
        long j3 = atomicLong.get();
        while (j != j3) {
            if (!atomicLong.compareAndSet(j3, j2)) {
                j3 = atomicLong.get();
            } else {
                return;
            }
        }
    }
}
