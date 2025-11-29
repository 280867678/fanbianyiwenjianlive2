package org.apache.mina.core.polling;

import java.net.ConnectException;
import java.net.SocketAddress;
import java.nio.channels.ClosedSelectorException;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.mina.core.RuntimeIoException;
import org.apache.mina.core.future.ConnectFuture;
import org.apache.mina.core.future.DefaultConnectFuture;
import org.apache.mina.core.service.AbstractIoConnector;
import org.apache.mina.core.service.AbstractIoService;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.service.SimpleIoProcessorPool;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.core.session.IoSessionConfig;
import org.apache.mina.core.session.IoSessionInitializer;
import org.apache.mina.util.ExceptionMonitor;

/* loaded from: classes2.dex */
public abstract class AbstractPollingIoConnector<T extends AbstractIoSession, H> extends AbstractIoConnector {
    private final Queue<AbstractPollingIoConnector<T, H>.ConnectionRequest> cancelQueue;
    private final Queue<AbstractPollingIoConnector<T, H>.ConnectionRequest> connectQueue;
    private final AtomicReference<AbstractPollingIoConnector<T, H>.Connector> connectorRef;
    private final boolean createdProcessor;
    private final AbstractIoService.ServiceOperationFuture disposalFuture;
    private final IoProcessor<T> processor;
    private volatile boolean selectable;

    protected abstract Iterator<H> allHandles();

    protected abstract void close(H h) throws Exception;

    protected abstract boolean connect(H h, SocketAddress socketAddress) throws Exception;

    protected abstract void destroy() throws Exception;

    protected abstract boolean finishConnect(H h) throws Exception;

    protected abstract AbstractPollingIoConnector<T, H>.ConnectionRequest getConnectionRequest(H h);

    protected abstract void init() throws Exception;

    protected abstract H newHandle(SocketAddress socketAddress) throws Exception;

    protected abstract T newSession(IoProcessor<T> ioProcessor, H h) throws Exception;

    protected abstract void register(H h, AbstractPollingIoConnector<T, H>.ConnectionRequest connectionRequest) throws Exception;

    protected abstract int select(int i) throws Exception;

    protected abstract Iterator<H> selectedHandles();

    protected abstract void wakeup();

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractPollingIoConnector(IoSessionConfig ioSessionConfig, Class<? extends IoProcessor<T>> cls) {
        this(ioSessionConfig, null, new SimpleIoProcessorPool(cls), true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractPollingIoConnector(IoSessionConfig ioSessionConfig, Class<? extends IoProcessor<T>> cls, int i) {
        this(ioSessionConfig, null, new SimpleIoProcessorPool(cls, i), true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractPollingIoConnector(IoSessionConfig ioSessionConfig, IoProcessor<T> ioProcessor) {
        this(ioSessionConfig, null, ioProcessor, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractPollingIoConnector(IoSessionConfig ioSessionConfig, Executor executor, IoProcessor<T> ioProcessor) {
        this(ioSessionConfig, executor, ioProcessor, false);
    }

    private AbstractPollingIoConnector(IoSessionConfig ioSessionConfig, Executor executor, IoProcessor<T> ioProcessor, boolean z) {
        super(ioSessionConfig, executor);
        this.connectQueue = new ConcurrentLinkedQueue();
        this.cancelQueue = new ConcurrentLinkedQueue();
        this.disposalFuture = new AbstractIoService.ServiceOperationFuture();
        this.connectorRef = new AtomicReference<>();
        if (ioProcessor != null) {
            this.processor = ioProcessor;
            this.createdProcessor = z;
            try {
                try {
                    init();
                    this.selectable = true;
                    if (!this.selectable) {
                        try {
                            destroy();
                        } catch (Exception e) {
                            ExceptionMonitor.getInstance().exceptionCaught(e);
                        }
                    }
                } catch (Throwable th) {
                    if (!this.selectable) {
                        try {
                            destroy();
                        } catch (Exception e2) {
                            ExceptionMonitor.getInstance().exceptionCaught(e2);
                        }
                    }
                    throw th;
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                throw new RuntimeIoException("Failed to initialize.", e4);
            }
        } else {
            throw new IllegalArgumentException("processor");
        }
    }

    @Override // org.apache.mina.core.service.AbstractIoService
    protected final void dispose0() throws Exception {
        startupWorker();
        wakeup();
    }

    @Override // org.apache.mina.core.service.AbstractIoConnector
    protected final ConnectFuture connect0(SocketAddress socketAddress, SocketAddress socketAddress2, IoSessionInitializer<? extends ConnectFuture> ioSessionInitializer) {
        H h = null;
        try {
            try {
                h = newHandle(socketAddress2);
                if (connect((AbstractPollingIoConnector<T, H>) h, socketAddress)) {
                    DefaultConnectFuture defaultConnectFuture = new DefaultConnectFuture();
                    T newSession = newSession(this.processor, h);
                    initSession(newSession, defaultConnectFuture, ioSessionInitializer);
                    newSession.getProcessor().add(newSession);
                    return defaultConnectFuture;
                }
                AbstractPollingIoConnector<T, H>.ConnectionRequest connectionRequest = new ConnectionRequest(h, ioSessionInitializer);
                this.connectQueue.add(connectionRequest);
                startupWorker();
                wakeup();
                return connectionRequest;
            } catch (Exception e) {
                ConnectFuture newFailedFuture = DefaultConnectFuture.newFailedFuture(e);
                if (h != null) {
                    try {
                        close(h);
                    } catch (Exception e2) {
                        ExceptionMonitor.getInstance().exceptionCaught(e2);
                    }
                }
                return newFailedFuture;
            }
        } catch (Throwable th) {
            if (h != null) {
                try {
                    close(h);
                } catch (Exception e3) {
                    ExceptionMonitor.getInstance().exceptionCaught(e3);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startupWorker() {
        if (!this.selectable) {
            this.connectQueue.clear();
            this.cancelQueue.clear();
        }
        if (this.connectorRef.get() == null) {
            AbstractPollingIoConnector<T, H>.Connector connector = new Connector();
            if (this.connectorRef.compareAndSet(null, connector)) {
                executeWorker(connector);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public int registerNew() {
        int i = 0;
        while (true) {
            AbstractPollingIoConnector<T, H>.ConnectionRequest poll = this.connectQueue.poll();
            if (poll == null) {
                return i;
            }
            Object obj = ((ConnectionRequest) poll).handle;
            try {
                register(obj, poll);
                i++;
            } catch (Exception e) {
                poll.setException(e);
                try {
                    close(obj);
                } catch (Exception e2) {
                    ExceptionMonitor.getInstance().exceptionCaught(e2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public int cancelKeys() {
        int i = 0;
        while (true) {
            AbstractPollingIoConnector<T, H>.ConnectionRequest poll = this.cancelQueue.poll();
            if (poll == null) {
                break;
            }
            try {
                close(((ConnectionRequest) poll).handle);
            } catch (Exception e) {
                ExceptionMonitor.getInstance().exceptionCaught(e);
            }
            i++;
        }
        if (i > 0) {
            wakeup();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int processConnections(Iterator<H> it2) {
        int i = 0;
        while (it2.hasNext()) {
            H next = it2.next();
            it2.remove();
            AbstractPollingIoConnector<T, H>.ConnectionRequest connectionRequest = getConnectionRequest(next);
            if (connectionRequest != null) {
                try {
                    try {
                        if (finishConnect(next)) {
                            T newSession = newSession(this.processor, next);
                            initSession(newSession, connectionRequest, connectionRequest.getSessionInitializer());
                            newSession.getProcessor().add(newSession);
                            i++;
                        }
                    } catch (Exception e) {
                        connectionRequest.setException(e);
                        this.cancelQueue.offer(connectionRequest);
                    }
                } catch (Throwable th) {
                    this.cancelQueue.offer(connectionRequest);
                    throw th;
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processTimedOutSessions(Iterator<H> it2) {
        long currentTimeMillis = System.currentTimeMillis();
        while (it2.hasNext()) {
            AbstractPollingIoConnector<T, H>.ConnectionRequest connectionRequest = getConnectionRequest(it2.next());
            if (connectionRequest != null && currentTimeMillis >= ((ConnectionRequest) connectionRequest).deadline) {
                connectionRequest.setException(new ConnectException("Connection timed out."));
                this.cancelQueue.offer(connectionRequest);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Connector implements Runnable {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        private Connector() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = 0;
            while (AbstractPollingIoConnector.this.selectable) {
                try {
                    int select = AbstractPollingIoConnector.this.select((int) Math.min(AbstractPollingIoConnector.this.getConnectTimeoutMillis(), 1000L));
                    i += AbstractPollingIoConnector.this.registerNew();
                    if (i == 0) {
                        AbstractPollingIoConnector.this.connectorRef.set(null);
                        if (!AbstractPollingIoConnector.this.connectQueue.isEmpty()) {
                            if (!AbstractPollingIoConnector.this.connectorRef.compareAndSet(null, this)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (select > 0) {
                        i -= AbstractPollingIoConnector.this.processConnections(AbstractPollingIoConnector.this.selectedHandles());
                    }
                    AbstractPollingIoConnector.this.processTimedOutSessions(AbstractPollingIoConnector.this.allHandles());
                    i -= AbstractPollingIoConnector.this.cancelKeys();
                } catch (ClosedSelectorException e) {
                    ExceptionMonitor.getInstance().exceptionCaught(e);
                } catch (Exception e2) {
                    ExceptionMonitor.getInstance().exceptionCaught(e2);
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e3) {
                        ExceptionMonitor.getInstance().exceptionCaught(e3);
                    }
                }
            }
            if (AbstractPollingIoConnector.this.selectable && AbstractPollingIoConnector.this.isDisposing()) {
                AbstractPollingIoConnector.this.selectable = false;
                try {
                    if (AbstractPollingIoConnector.this.createdProcessor) {
                        AbstractPollingIoConnector.this.processor.dispose();
                    }
                    try {
                        try {
                            synchronized (AbstractPollingIoConnector.this.disposalLock) {
                                if (AbstractPollingIoConnector.this.isDisposing()) {
                                    AbstractPollingIoConnector.this.destroy();
                                }
                            }
                        } catch (Exception e4) {
                            ExceptionMonitor.getInstance().exceptionCaught(e4);
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        try {
                        } finally {
                        }
                    } catch (Exception e5) {
                        ExceptionMonitor.getInstance().exceptionCaught(e5);
                    }
                    synchronized (AbstractPollingIoConnector.this.disposalLock) {
                        if (AbstractPollingIoConnector.this.isDisposing()) {
                            AbstractPollingIoConnector.this.destroy();
                        }
                        throw th;
                    }
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public final class ConnectionRequest extends DefaultConnectFuture {
        private final long deadline;
        private final H handle;
        private final IoSessionInitializer<? extends ConnectFuture> sessionInitializer;

        public ConnectionRequest(H h, IoSessionInitializer<? extends ConnectFuture> ioSessionInitializer) {
            this.handle = h;
            long connectTimeoutMillis = AbstractPollingIoConnector.this.getConnectTimeoutMillis();
            if (connectTimeoutMillis <= 0) {
                this.deadline = Long.MAX_VALUE;
            } else {
                this.deadline = System.currentTimeMillis() + connectTimeoutMillis;
            }
            this.sessionInitializer = ioSessionInitializer;
        }

        public H getHandle() {
            return this.handle;
        }

        public long getDeadline() {
            return this.deadline;
        }

        public IoSessionInitializer<? extends ConnectFuture> getSessionInitializer() {
            return this.sessionInitializer;
        }

        @Override // org.apache.mina.core.future.DefaultConnectFuture, org.apache.mina.core.future.ConnectFuture
        public boolean cancel() {
            if (isDone() || !super.cancel()) {
                return true;
            }
            AbstractPollingIoConnector.this.cancelQueue.add(this);
            AbstractPollingIoConnector.this.startupWorker();
            AbstractPollingIoConnector.this.wakeup();
            return true;
        }
    }
}
