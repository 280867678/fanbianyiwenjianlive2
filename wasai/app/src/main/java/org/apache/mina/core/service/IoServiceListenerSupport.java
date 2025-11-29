package org.apache.mina.core.service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.mina.core.filterchain.IoFilterChain;
import org.apache.mina.core.future.IoFuture;
import org.apache.mina.core.future.IoFutureListener;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.util.ExceptionMonitor;

/* loaded from: classes2.dex */
public class IoServiceListenerSupport {
    private volatile long activationTime;
    private final IoService service;
    private final List<IoServiceListener> listeners = new CopyOnWriteArrayList();
    private final ConcurrentMap<Long, IoSession> managedSessions = new ConcurrentHashMap();
    private final Map<Long, IoSession> readOnlyManagedSessions = Collections.unmodifiableMap(this.managedSessions);
    private final AtomicBoolean activated = new AtomicBoolean();
    private volatile int largestManagedSessionCount = 0;
    private AtomicLong cumulativeManagedSessionCount = new AtomicLong(0);

    public IoServiceListenerSupport(IoService ioService) {
        if (ioService != null) {
            this.service = ioService;
            return;
        }
        throw new IllegalArgumentException("service");
    }

    public void add(IoServiceListener ioServiceListener) {
        if (ioServiceListener != null) {
            this.listeners.add(ioServiceListener);
        }
    }

    public void remove(IoServiceListener ioServiceListener) {
        if (ioServiceListener != null) {
            this.listeners.remove(ioServiceListener);
        }
    }

    public long getActivationTime() {
        return this.activationTime;
    }

    public Map<Long, IoSession> getManagedSessions() {
        return this.readOnlyManagedSessions;
    }

    public int getManagedSessionCount() {
        return this.managedSessions.size();
    }

    public int getLargestManagedSessionCount() {
        return this.largestManagedSessionCount;
    }

    public long getCumulativeManagedSessionCount() {
        return this.cumulativeManagedSessionCount.get();
    }

    public boolean isActive() {
        return this.activated.get();
    }

    public void fireServiceActivated() {
        if (this.activated.compareAndSet(false, true)) {
            this.activationTime = System.currentTimeMillis();
            for (IoServiceListener ioServiceListener : this.listeners) {
                try {
                    ioServiceListener.serviceActivated(this.service);
                } catch (Exception e) {
                    ExceptionMonitor.getInstance().exceptionCaught(e);
                }
            }
        }
    }

    public void fireServiceDeactivated() {
        if (this.activated.compareAndSet(true, false)) {
            try {
                for (IoServiceListener ioServiceListener : this.listeners) {
                    try {
                        ioServiceListener.serviceDeactivated(this.service);
                    } catch (Exception e) {
                        ExceptionMonitor.getInstance().exceptionCaught(e);
                    }
                }
            } finally {
                disconnectSessions();
            }
        }
    }

    public void fireSessionCreated(IoSession ioSession) {
        boolean z;
        if (ioSession.getService() instanceof IoConnector) {
            synchronized (this.managedSessions) {
                z = this.managedSessions.isEmpty();
            }
        } else {
            z = false;
        }
        if (this.managedSessions.putIfAbsent(Long.valueOf(ioSession.getId()), ioSession) == null) {
            if (z) {
                fireServiceActivated();
            }
            IoFilterChain filterChain = ioSession.getFilterChain();
            filterChain.fireSessionCreated();
            filterChain.fireSessionOpened();
            int size = this.managedSessions.size();
            if (size > this.largestManagedSessionCount) {
                this.largestManagedSessionCount = size;
            }
            this.cumulativeManagedSessionCount.incrementAndGet();
            for (IoServiceListener ioServiceListener : this.listeners) {
                try {
                    ioServiceListener.sessionCreated(ioSession);
                } catch (Exception e) {
                    ExceptionMonitor.getInstance().exceptionCaught(e);
                }
            }
        }
    }

    public void fireSessionDestroyed(IoSession ioSession) {
        boolean isEmpty;
        if (this.managedSessions.remove(Long.valueOf(ioSession.getId())) != null) {
            ioSession.getFilterChain().fireSessionClosed();
            try {
                for (IoServiceListener ioServiceListener : this.listeners) {
                    try {
                        ioServiceListener.sessionDestroyed(ioSession);
                    } catch (Exception e) {
                        ExceptionMonitor.getInstance().exceptionCaught(e);
                    }
                }
                if (ioSession.getService() instanceof IoConnector) {
                    synchronized (this.managedSessions) {
                        isEmpty = this.managedSessions.isEmpty();
                    }
                    if (isEmpty) {
                        fireServiceDeactivated();
                    }
                }
            } catch (Throwable th) {
                if (ioSession.getService() instanceof IoConnector) {
                    synchronized (this.managedSessions) {
                        if (this.managedSessions.isEmpty()) {
                            fireServiceDeactivated();
                        }
                    }
                }
                throw th;
            }
        }
    }

    private void disconnectSessions() {
        IoService ioService = this.service;
        if ((ioService instanceof IoAcceptor) && ((IoAcceptor) ioService).isCloseOnDeactivation()) {
            Object obj = new Object();
            LockNotifyingListener lockNotifyingListener = new LockNotifyingListener(obj);
            for (IoSession ioSession : this.managedSessions.values()) {
                ioSession.closeNow().addListener((IoFutureListener<?>) lockNotifyingListener);
            }
            try {
                synchronized (obj) {
                    while (!this.managedSessions.isEmpty()) {
                        obj.wait(500L);
                    }
                }
            } catch (InterruptedException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class LockNotifyingListener implements IoFutureListener<IoFuture> {
        private final Object lock;

        public LockNotifyingListener(Object obj) {
            this.lock = obj;
        }

        @Override // org.apache.mina.core.future.IoFutureListener
        public void operationComplete(IoFuture ioFuture) {
            synchronized (this.lock) {
                this.lock.notifyAll();
            }
        }
    }
}
