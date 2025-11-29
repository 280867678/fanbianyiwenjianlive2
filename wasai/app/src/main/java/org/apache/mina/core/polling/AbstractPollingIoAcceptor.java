package org.apache.mina.core.polling;

import java.net.SocketAddress;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.spi.SelectorProvider;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.mina.core.RuntimeIoException;
import org.apache.mina.core.service.AbstractIoAcceptor;
import org.apache.mina.core.service.AbstractIoService;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.service.SimpleIoProcessorPool;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.session.IoSessionConfig;
import org.apache.mina.transport.socket.SocketSessionConfig;
import org.apache.mina.util.ExceptionMonitor;

/* loaded from: classes2.dex */
public abstract class AbstractPollingIoAcceptor<S extends AbstractIoSession, H> extends AbstractIoAcceptor {
    private AtomicReference<AbstractPollingIoAcceptor<S, H>.Acceptor> acceptorRef;
    protected int backlog;
    private final Map<SocketAddress, H> boundHandles;
    private final Queue<AbstractIoAcceptor.AcceptorOperationFuture> cancelQueue;
    private final boolean createdProcessor;
    private final AbstractIoService.ServiceOperationFuture disposalFuture;
    private final Semaphore lock;
    private final IoProcessor<S> processor;
    private final Queue<AbstractIoAcceptor.AcceptorOperationFuture> registerQueue;
    protected boolean reuseAddress;
    private volatile boolean selectable;

    protected abstract S accept(IoProcessor<S> ioProcessor, H h) throws Exception;

    protected abstract void close(H h) throws Exception;

    protected abstract void destroy() throws Exception;

    protected abstract void init() throws Exception;

    protected abstract void init(SelectorProvider selectorProvider) throws Exception;

    protected abstract SocketAddress localAddress(H h) throws Exception;

    protected abstract H open(SocketAddress socketAddress) throws Exception;

    protected abstract int select() throws Exception;

    protected abstract Iterator<H> selectedHandles();

    protected abstract void wakeup();

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractPollingIoAcceptor(IoSessionConfig ioSessionConfig, Class<? extends IoProcessor<S>> cls) {
        this(ioSessionConfig, null, new SimpleIoProcessorPool(cls), true, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractPollingIoAcceptor(IoSessionConfig ioSessionConfig, Class<? extends IoProcessor<S>> cls, int i) {
        this(ioSessionConfig, null, new SimpleIoProcessorPool(cls, i), true, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractPollingIoAcceptor(IoSessionConfig ioSessionConfig, Class<? extends IoProcessor<S>> cls, int i, SelectorProvider selectorProvider) {
        this(ioSessionConfig, null, new SimpleIoProcessorPool(cls, i, selectorProvider), true, selectorProvider);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractPollingIoAcceptor(IoSessionConfig ioSessionConfig, IoProcessor<S> ioProcessor) {
        this(ioSessionConfig, null, ioProcessor, false, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractPollingIoAcceptor(IoSessionConfig ioSessionConfig, Executor executor, IoProcessor<S> ioProcessor) {
        this(ioSessionConfig, executor, ioProcessor, false, null);
    }

    private AbstractPollingIoAcceptor(IoSessionConfig ioSessionConfig, Executor executor, IoProcessor<S> ioProcessor, boolean z, SelectorProvider selectorProvider) {
        super(ioSessionConfig, executor);
        this.lock = new Semaphore(1);
        this.registerQueue = new ConcurrentLinkedQueue();
        this.cancelQueue = new ConcurrentLinkedQueue();
        this.boundHandles = Collections.synchronizedMap(new HashMap());
        this.disposalFuture = new AbstractIoService.ServiceOperationFuture();
        this.acceptorRef = new AtomicReference<>();
        this.reuseAddress = false;
        this.backlog = 50;
        if (ioProcessor != null) {
            this.processor = ioProcessor;
            this.createdProcessor = z;
            try {
                try {
                    try {
                        init(selectorProvider);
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
                } catch (Exception e3) {
                    throw new RuntimeIoException("Failed to initialize.", e3);
                }
            } catch (RuntimeException e4) {
                throw e4;
            }
        } else {
            throw new IllegalArgumentException("processor");
        }
    }

    @Override // org.apache.mina.core.service.AbstractIoService
    protected void dispose0() throws Exception {
        unbind();
        startupAcceptor();
        wakeup();
    }

    /* JADX WARN: Finally extract failed */
    @Override // org.apache.mina.core.service.AbstractIoAcceptor
    protected final Set<SocketAddress> bindInternal(List<? extends SocketAddress> list) throws Exception {
        AbstractIoAcceptor.AcceptorOperationFuture acceptorOperationFuture = new AbstractIoAcceptor.AcceptorOperationFuture(list);
        this.registerQueue.add(acceptorOperationFuture);
        startupAcceptor();
        try {
            this.lock.acquire();
            wakeup();
            this.lock.release();
            acceptorOperationFuture.awaitUninterruptibly();
            if (acceptorOperationFuture.getException() == null) {
                HashSet hashSet = new HashSet();
                for (H h : this.boundHandles.values()) {
                    hashSet.add(localAddress(h));
                }
                return hashSet;
            }
            throw acceptorOperationFuture.getException();
        } catch (Throwable th) {
            this.lock.release();
            throw th;
        }
    }

    private void startupAcceptor() throws InterruptedException {
        if (!this.selectable) {
            this.registerQueue.clear();
            this.cancelQueue.clear();
        }
        if (this.acceptorRef.get() == null) {
            this.lock.acquire();
            AbstractPollingIoAcceptor<S, H>.Acceptor acceptor = new Acceptor();
            if (this.acceptorRef.compareAndSet(null, acceptor)) {
                executeWorker(acceptor);
            } else {
                this.lock.release();
            }
        }
    }

    @Override // org.apache.mina.core.service.AbstractIoAcceptor
    protected final void unbind0(List<? extends SocketAddress> list) throws Exception {
        AbstractIoAcceptor.AcceptorOperationFuture acceptorOperationFuture = new AbstractIoAcceptor.AcceptorOperationFuture(list);
        this.cancelQueue.add(acceptorOperationFuture);
        startupAcceptor();
        wakeup();
        acceptorOperationFuture.awaitUninterruptibly();
        if (acceptorOperationFuture.getException() != null) {
            throw acceptorOperationFuture.getException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Acceptor implements Runnable {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        private Acceptor() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractPollingIoAcceptor.this.lock.release();
            int i = 0;
            while (AbstractPollingIoAcceptor.this.selectable) {
                try {
                    i += AbstractPollingIoAcceptor.this.registerHandles();
                    int select = AbstractPollingIoAcceptor.this.select();
                    if (i == 0) {
                        AbstractPollingIoAcceptor.this.acceptorRef.set(null);
                        if (AbstractPollingIoAcceptor.this.registerQueue.isEmpty()) {
                            if (AbstractPollingIoAcceptor.this.cancelQueue.isEmpty()) {
                                break;
                            }
                        }
                        if (!AbstractPollingIoAcceptor.this.acceptorRef.compareAndSet(null, this)) {
                            break;
                        }
                    }
                    if (select > 0) {
                        processHandles(AbstractPollingIoAcceptor.this.selectedHandles());
                    }
                    i -= AbstractPollingIoAcceptor.this.unregisterHandles();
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
            if (AbstractPollingIoAcceptor.this.selectable && AbstractPollingIoAcceptor.this.isDisposing()) {
                AbstractPollingIoAcceptor.this.selectable = false;
                try {
                    if (AbstractPollingIoAcceptor.this.createdProcessor) {
                        AbstractPollingIoAcceptor.this.processor.dispose();
                    }
                    try {
                        try {
                            synchronized (AbstractPollingIoAcceptor.this.disposalLock) {
                                if (AbstractPollingIoAcceptor.this.isDisposing()) {
                                    AbstractPollingIoAcceptor.this.destroy();
                                }
                            }
                        } finally {
                        }
                    } catch (Exception e4) {
                        ExceptionMonitor.getInstance().exceptionCaught(e4);
                    }
                } catch (Throwable th) {
                    try {
                        try {
                        } catch (Exception e5) {
                            ExceptionMonitor.getInstance().exceptionCaught(e5);
                            throw th;
                        }
                        synchronized (AbstractPollingIoAcceptor.this.disposalLock) {
                            if (AbstractPollingIoAcceptor.this.isDisposing()) {
                                AbstractPollingIoAcceptor.this.destroy();
                            }
                            throw th;
                        }
                    } finally {
                    }
                }
            }
        }

        private void processHandles(Iterator<H> it2) throws Exception {
            while (it2.hasNext()) {
                H next = it2.next();
                it2.remove();
                AbstractPollingIoAcceptor abstractPollingIoAcceptor = AbstractPollingIoAcceptor.this;
                AbstractIoSession accept = abstractPollingIoAcceptor.accept(abstractPollingIoAcceptor.processor, next);
                if (accept != null) {
                    AbstractPollingIoAcceptor.this.initSession(accept, null, null);
                    accept.getProcessor().add(accept);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public int registerHandles() {
        while (true) {
            AbstractIoAcceptor.AcceptorOperationFuture poll = this.registerQueue.poll();
            if (poll == null) {
                return 0;
            }
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            try {
                for (SocketAddress socketAddress : poll.getLocalAddresses()) {
                    Object open = open(socketAddress);
                    concurrentHashMap.put(localAddress(open), open);
                }
                this.boundHandles.putAll(concurrentHashMap);
                poll.setDone();
                return concurrentHashMap.size();
            } catch (Exception e) {
                try {
                    poll.setException(e);
                    if (poll.getException() != null) {
                        for (Object obj : concurrentHashMap.values()) {
                            try {
                                close(obj);
                            } catch (Exception e2) {
                                ExceptionMonitor.getInstance().exceptionCaught(e2);
                            }
                        }
                        wakeup();
                    }
                } finally {
                    if (poll.getException() != null) {
                        for (Object next : concurrentHashMap.values()) {
                            try {
                                close(next);
                            } catch (Exception e3) {
                                ExceptionMonitor.getInstance().exceptionCaught(e3);
                            }
                        }
                        wakeup();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int unregisterHandles() {
        int i = 0;
        while (true) {
            AbstractIoAcceptor.AcceptorOperationFuture poll = this.cancelQueue.poll();
            if (poll == null) {
                return i;
            }
            for (SocketAddress socketAddress : poll.getLocalAddresses()) {
                H remove = this.boundHandles.remove(socketAddress);
                if (remove != null) {
                    try {
                        close(remove);
                        wakeup();
                    } catch (Exception e) {
                        ExceptionMonitor.getInstance().exceptionCaught(e);
                    }
                    i++;
                }
            }
            poll.setDone();
        }
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final IoSession newSession(SocketAddress socketAddress, SocketAddress socketAddress2) {
        throw new UnsupportedOperationException();
    }

    public int getBacklog() {
        return this.backlog;
    }

    public void setBacklog(int i) {
        synchronized (this.bindLock) {
            if (!isActive()) {
                this.backlog = i;
            } else {
                throw new IllegalStateException("backlog can't be set while the acceptor is bound.");
            }
        }
    }

    public boolean isReuseAddress() {
        return this.reuseAddress;
    }

    public void setReuseAddress(boolean z) {
        synchronized (this.bindLock) {
            if (!isActive()) {
                this.reuseAddress = z;
            } else {
                throw new IllegalStateException("backlog can't be set while the acceptor is bound.");
            }
        }
    }

    @Override // org.apache.mina.core.service.IoService
    public SocketSessionConfig getSessionConfig() {
        return (SocketSessionConfig) this.sessionConfig;
    }
}
