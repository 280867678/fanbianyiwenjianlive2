package org.eclipse.jetty.server;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.Collection;
import java.util.Enumeration;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.HttpGenerator;
import org.eclipse.jetty.http.HttpURI;
import org.eclipse.jetty.server.AsyncContinuation.AsyncEventState;
import org.eclipse.jetty.server.handler.HandlerWrapper;
import org.eclipse.jetty.server.nio.SelectChannelConnector;
import org.eclipse.jetty.util.Attributes;
import org.eclipse.jetty.util.AttributesMap;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.MultiException;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.component.AggregateLifeCycle;
import org.eclipse.jetty.util.component.Container;
import org.eclipse.jetty.util.component.LifeCycle;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.thread.QueuedThreadPool;
import org.eclipse.jetty.util.thread.ShutdownThread;
import org.eclipse.jetty.util.thread.ThreadPool;

public class Server extends HandlerWrapper implements Attributes {
    private static final Logger LOG;
    private static final String __version;
    private final AttributesMap _attributes = new AttributesMap();
    private Connector[] _connectors;
    private final Container _container = new Container();
    private boolean _dumpAfterStart = false;
    private boolean _dumpBeforeStop = false;
    private int _graceful = 0;
    private boolean _sendDateHeader = false;
    private boolean _sendServerVersion = true;
    private SessionIdManager _sessionIdManager;
    private boolean _stopAtShutdown;
    private ThreadPool _threadPool;
    private boolean _uncheckedPrintWriter = false;

    public interface Graceful extends Handler {
        void setShutdown(boolean z);
    }

    @Deprecated
    public int getMaxCookieVersion() {
        return 1;
    }

    @Deprecated
    public void setMaxCookieVersion(int i) {
    }

    static {
        Class cls = Server.class;
        LOG = Log.getLogger(cls);
        if (cls.getPackage() != null) {
            if ("Eclipse.org - Jetty".equals(cls.getPackage().getImplementationVendor()) && cls.getPackage().getImplementationVersion() != null) {
                __version = cls.getPackage().getImplementationVersion();
                return;
            }
        }
        __version = System.getProperty("jetty.version", "8.y.z-SNAPSHOT");
    }

    public Server() {
        setServer(this);
    }

    public Server(int i) {
        setServer(this);
        new SelectChannelConnector().setPort(i);
        setConnectors(new Connector[]{r2});
    }

    public Server(InetSocketAddress inetSocketAddress) {
        setServer(this);
        Connector selectChannelConnector = new SelectChannelConnector();
        selectChannelConnector.setHost(inetSocketAddress.getHostName());
        selectChannelConnector.setPort(inetSocketAddress.getPort());
        setConnectors(new Connector[]{selectChannelConnector});
    }

    public static String getVersion() {
        return __version;
    }

    public Container getContainer() {
        return this._container;
    }

    public boolean getStopAtShutdown() {
        return this._stopAtShutdown;
    }

    public void setStopAtShutdown(boolean z) {
        if (!z) {
            ShutdownThread.deregister(this);
        } else if (!this._stopAtShutdown && isStarted()) {
            ShutdownThread.register(new LifeCycle[]{this});
        }
        this._stopAtShutdown = z;
    }

    public Connector[] getConnectors() {
        return this._connectors;
    }

    public void addConnector(Connector connector) {
        setConnectors((Connector[]) LazyList.addToArray(getConnectors(), connector, Connector.class));
    }

    public void removeConnector(Connector connector) {
        setConnectors((Connector[]) LazyList.removeFromArray(getConnectors(), connector));
    }

    public void setConnectors(Connector[] connectorArr) {
        if (connectorArr != null) {
            for (Connector server : connectorArr) {
                server.setServer(this);
            }
        }
        this._container.update(this, this._connectors, connectorArr, "connector");
        this._connectors = connectorArr;
    }

    public ThreadPool getThreadPool() {
        return this._threadPool;
    }

    public void setThreadPool(ThreadPool threadPool) {
        ThreadPool threadPool2 = this._threadPool;
        if (threadPool2 != null) {
            removeBean(threadPool2);
        }
        this._container.update(this, this._threadPool, threadPool, "threadpool", false);
        this._threadPool = threadPool;
        threadPool = this._threadPool;
        if (threadPool != null) {
            addBean(threadPool);
        }
    }

    public boolean isDumpAfterStart() {
        return this._dumpAfterStart;
    }

    public void setDumpAfterStart(boolean z) {
        this._dumpAfterStart = z;
    }

    public boolean isDumpBeforeStop() {
        return this._dumpBeforeStop;
    }

    public void setDumpBeforeStop(boolean z) {
        this._dumpBeforeStop = z;
    }

    protected void doStart() throws Exception {
        int i = 0;
        if (getStopAtShutdown()) {
            ShutdownThread.register(new LifeCycle[]{this});
        }
        ShutdownMonitor.getInstance().start();
        Logger logger = LOG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("jetty-");
        stringBuilder.append(__version);
        logger.info(stringBuilder.toString(), new Object[0]);
        HttpGenerator.setServerVersion(__version);
        MultiException multiException = new MultiException();
        if (this._threadPool == null) {
            setThreadPool(new QueuedThreadPool());
        }
        try {
            super.doStart();
        } catch (Throwable th) {
            multiException.add(th);
        }
        if (this._connectors != null && multiException.size() == 0) {
            while (true) {
                Connector[] connectorArr = this._connectors;
                if (i >= connectorArr.length) {
                    break;
                }
                try {
                    connectorArr[i].start();
                } catch (Throwable th2) {
                    multiException.add(th2);
                }
                i++;
            }
        }
        if (isDumpAfterStart()) {
            dumpStdErr();
        }
        multiException.ifExceptionThrow();
    }

    protected void doStop() throws Exception {
        Connector[] connectorArr;
        int length;
        if (isDumpBeforeStop()) {
            dumpStdErr();
        }
        MultiException multiException = new MultiException();
        if (this._graceful > 0) {
            int i;
            connectorArr = this._connectors;
            String str = "Graceful shutdown {}";
            if (connectorArr != null) {
                length = connectorArr.length;
                while (true) {
                    i = length - 1;
                    if (length <= 0) {
                        break;
                    }
                    LOG.info(str, new Object[]{this._connectors[i]});
                    try {
                        this._connectors[i].close();
                    } catch (Throwable th) {
                        multiException.add(th);
                    }
                    length = i;
                }
            }
            Handler[] childHandlersByClass = getChildHandlersByClass(Graceful.class);
            for (Handler handler : childHandlersByClass) {
                LOG.info(str, new Object[]{(Graceful) handler});
                r6.setShutdown(true);
            }
            Thread.sleep((long) this._graceful);
        }
        connectorArr = this._connectors;
        if (connectorArr != null) {
            length = connectorArr.length;
            while (true) {
                int i2 = length - 1;
                if (length > 0) {
                    try {
                        this._connectors[i2].stop();
                    } catch (Throwable th2) {
                        multiException.add(th2);
                    }
                    length = i2;
                }
            }
            super.doStop();
            multiException.ifExceptionThrow();
            if (getStopAtShutdown()) {
                ShutdownThread.deregister(this);
            }
        }
        try {
            super.doStop();
        } catch (Throwable th22) {
            multiException.add(th22);
        }
        multiException.ifExceptionThrow();
        if (getStopAtShutdown()) {
            ShutdownThread.deregister(this);
        }
    }

    public void handle(AbstractHttpConnection abstractHttpConnection) throws IOException, ServletException {
        String pathInfo = abstractHttpConnection.getRequest().getPathInfo();
        HttpServletRequest request = abstractHttpConnection.getRequest();
        HttpServletResponse response = abstractHttpConnection.getResponse();
        if (LOG.isDebugEnabled()) {
            Logger logger = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("REQUEST ");
            stringBuilder.append(pathInfo);
            stringBuilder.append(" on ");
            stringBuilder.append(abstractHttpConnection);
            logger.debug(stringBuilder.toString(), new Object[0]);
            handle(pathInfo, request, request, response);
            Logger logger2 = LOG;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("RESPONSE ");
            stringBuilder2.append(pathInfo);
            stringBuilder2.append(ConstantUtils.PLACEHOLDER_STR_TWO);
            stringBuilder2.append(abstractHttpConnection.getResponse().getStatus());
            stringBuilder2.append(" handled=");
            stringBuilder2.append(request.isHandled());
            logger2.debug(stringBuilder2.toString(), new Object[0]);
            return;
        }
        handle(pathInfo, request, request, response);
    }

    public void handleAsync(AbstractHttpConnection abstractHttpConnection) throws IOException, ServletException {
        AsyncContinuation asyncContinuation = abstractHttpConnection.getRequest().getAsyncContinuation();
        AsyncEventState asyncEventState = asyncContinuation.getAsyncEventState();
        Request request = abstractHttpConnection.getRequest();
        String path = asyncEventState.getPath();
        if (path != null) {
            HttpURI httpURI = new HttpURI(URIUtil.addPaths(asyncEventState.getServletContext().getContextPath(), path));
            request.setUri(httpURI);
            request.setRequestURI(null);
            request.setPathInfo(request.getRequestURI());
            if (httpURI.getQuery() != null) {
                request.mergeQueryString(httpURI.getQuery());
            }
        }
        String pathInfo = request.getPathInfo();
        HttpServletRequest httpServletRequest = (HttpServletRequest) asyncContinuation.getRequest();
        HttpServletResponse httpServletResponse = (HttpServletResponse) asyncContinuation.getResponse();
        if (LOG.isDebugEnabled()) {
            Logger logger = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("REQUEST ");
            stringBuilder.append(pathInfo);
            stringBuilder.append(" on ");
            stringBuilder.append(abstractHttpConnection);
            logger.debug(stringBuilder.toString(), new Object[0]);
            handle(pathInfo, request, httpServletRequest, httpServletResponse);
            Logger logger2 = LOG;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("RESPONSE ");
            stringBuilder2.append(pathInfo);
            stringBuilder2.append(ConstantUtils.PLACEHOLDER_STR_TWO);
            stringBuilder2.append(abstractHttpConnection.getResponse().getStatus());
            logger2.debug(stringBuilder2.toString(), new Object[0]);
            return;
        }
        handle(pathInfo, request, httpServletRequest, httpServletResponse);
    }

    public void join() throws InterruptedException {
        getThreadPool().join();
    }

    public SessionIdManager getSessionIdManager() {
        return this._sessionIdManager;
    }

    public void setSessionIdManager(SessionIdManager sessionIdManager) {
        SessionIdManager sessionIdManager2 = this._sessionIdManager;
        if (sessionIdManager2 != null) {
            removeBean(sessionIdManager2);
        }
        this._container.update(this, this._sessionIdManager, sessionIdManager, "sessionIdManager", false);
        this._sessionIdManager = sessionIdManager;
        sessionIdManager = this._sessionIdManager;
        if (sessionIdManager != null) {
            addBean(sessionIdManager);
        }
    }

    public void setSendServerVersion(boolean z) {
        this._sendServerVersion = z;
    }

    public boolean getSendServerVersion() {
        return this._sendServerVersion;
    }

    public void setSendDateHeader(boolean z) {
        this._sendDateHeader = z;
    }

    public boolean getSendDateHeader() {
        return this._sendDateHeader;
    }

    @Deprecated
    public void addLifeCycle(LifeCycle lifeCycle) {
        addBean(lifeCycle);
    }

    public boolean addBean(Object obj) {
        if (!super.addBean(obj)) {
            return null;
        }
        this._container.addBean(obj);
        return true;
    }

    @Deprecated
    public void removeLifeCycle(LifeCycle lifeCycle) {
        removeBean(lifeCycle);
    }

    public boolean removeBean(Object obj) {
        if (!super.removeBean(obj)) {
            return null;
        }
        this._container.removeBean(obj);
        return true;
    }

    public void clearAttributes() {
        this._attributes.clearAttributes();
    }

    public Object getAttribute(String str) {
        return this._attributes.getAttribute(str);
    }

    public Enumeration getAttributeNames() {
        return AttributesMap.getAttributeNamesCopy(this._attributes);
    }

    public void removeAttribute(String str) {
        this._attributes.removeAttribute(str);
    }

    public void setAttribute(String str, Object obj) {
        this._attributes.setAttribute(str, obj);
    }

    public int getGracefulShutdown() {
        return this._graceful;
    }

    public void setGracefulShutdown(int i) {
        this._graceful = i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Server.class.getName());
        stringBuilder.append("@");
        stringBuilder.append(Integer.toHexString(hashCode()));
        return stringBuilder.toString();
    }

    public void dump(Appendable appendable, String str) throws IOException {
        dumpThis(appendable);
        AggregateLifeCycle.dump(appendable, str, new Collection[]{TypeUtil.asList(getHandlers()), getBeans(), TypeUtil.asList(this._connectors)});
    }

    public boolean isUncheckedPrintWriter() {
        return this._uncheckedPrintWriter;
    }

    public void setUncheckedPrintWriter(boolean z) {
        this._uncheckedPrintWriter = z;
    }

    public static void main(String... strArr) throws Exception {
        System.err.println(getVersion());
    }
}
