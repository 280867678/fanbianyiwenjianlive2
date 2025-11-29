package org.apache.mina.transport.vmpipe;

import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.filterchain.DefaultIoFilterChain;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.core.session.IdleStatus;
import org.apache.mina.core.session.IoEvent;
import org.apache.mina.core.session.IoEventType;
import org.apache.mina.core.write.WriteRequest;
import org.apache.mina.core.write.WriteRequestQueue;
import org.apache.mina.core.write.WriteToClosedSessionException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class VmPipeFilterChain extends DefaultIoFilterChain {
    private volatile boolean flushEnabled;
    private volatile boolean sessionOpened;
    private final Queue<IoEvent> eventQueue = new ConcurrentLinkedQueue();
    private final IoProcessor<VmPipeSession> processor = new VmPipeIoProcessor();

    /* JADX INFO: Access modifiers changed from: package-private */
    public VmPipeFilterChain(AbstractIoSession abstractIoSession) {
        super(abstractIoSession);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IoProcessor<VmPipeSession> getProcessor() {
        return this.processor;
    }

    public void start() {
        this.flushEnabled = true;
        flushEvents();
        flushPendingDataQueues((VmPipeSession) getSession());
    }

    private void pushEvent(IoEvent ioEvent) {
        pushEvent(ioEvent, this.flushEnabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushEvent(IoEvent ioEvent, boolean z) {
        this.eventQueue.add(ioEvent);
        if (z) {
            flushEvents();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flushEvents() {
        while (true) {
            IoEvent poll = this.eventQueue.poll();
            if (poll != null) {
                fireEvent(poll);
            } else {
                return;
            }
        }
    }

    private void fireEvent(IoEvent ioEvent) {
        VmPipeSession vmPipeSession = (VmPipeSession) getSession();
        IoEventType type = ioEvent.getType();
        Object parameter = ioEvent.getParameter();
        if (type == IoEventType.MESSAGE_RECEIVED) {
            if (!this.sessionOpened || vmPipeSession.isReadSuspended() || !vmPipeSession.getLock().tryLock()) {
                vmPipeSession.receivedMessageQueue.add(parameter);
                return;
            }
            try {
                if (vmPipeSession.isReadSuspended()) {
                    vmPipeSession.receivedMessageQueue.add(parameter);
                } else {
                    super.fireMessageReceived(parameter);
                }
            } finally {
            }
        } else if (type == IoEventType.WRITE) {
            super.fireFilterWrite((WriteRequest) parameter);
        } else if (type == IoEventType.MESSAGE_SENT) {
            super.fireMessageSent((WriteRequest) parameter);
        } else if (type == IoEventType.EXCEPTION_CAUGHT) {
            super.fireExceptionCaught((Throwable) parameter);
        } else if (type == IoEventType.SESSION_IDLE) {
            super.fireSessionIdle((IdleStatus) parameter);
        } else if (type == IoEventType.SESSION_OPENED) {
            super.fireSessionOpened();
            this.sessionOpened = true;
        } else if (type == IoEventType.SESSION_CREATED) {
            vmPipeSession.getLock().lock();
            try {
                super.fireSessionCreated();
            } finally {
            }
        } else if (type == IoEventType.SESSION_CLOSED) {
            flushPendingDataQueues(vmPipeSession);
            super.fireSessionClosed();
        } else if (type == IoEventType.CLOSE) {
            super.fireFilterClose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void flushPendingDataQueues(VmPipeSession vmPipeSession) {
        vmPipeSession.getProcessor().updateTrafficControl(vmPipeSession);
        vmPipeSession.getRemoteSession().getProcessor().updateTrafficControl(vmPipeSession);
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireFilterClose() {
        pushEvent(new IoEvent(IoEventType.CLOSE, getSession(), null));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireFilterWrite(WriteRequest writeRequest) {
        pushEvent(new IoEvent(IoEventType.WRITE, getSession(), writeRequest));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireExceptionCaught(Throwable th) {
        pushEvent(new IoEvent(IoEventType.EXCEPTION_CAUGHT, getSession(), th));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireMessageSent(WriteRequest writeRequest) {
        pushEvent(new IoEvent(IoEventType.MESSAGE_SENT, getSession(), writeRequest));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireSessionClosed() {
        pushEvent(new IoEvent(IoEventType.SESSION_CLOSED, getSession(), null));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireSessionCreated() {
        pushEvent(new IoEvent(IoEventType.SESSION_CREATED, getSession(), null));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireSessionIdle(IdleStatus idleStatus) {
        pushEvent(new IoEvent(IoEventType.SESSION_IDLE, getSession(), idleStatus));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireSessionOpened() {
        pushEvent(new IoEvent(IoEventType.SESSION_OPENED, getSession(), null));
    }

    @Override // org.apache.mina.core.filterchain.DefaultIoFilterChain, org.apache.mina.core.filterchain.IoFilterChain
    public void fireMessageReceived(Object obj) {
        pushEvent(new IoEvent(IoEventType.MESSAGE_RECEIVED, getSession(), obj));
    }

    /* loaded from: classes2.dex */
    private class VmPipeIoProcessor implements IoProcessor<VmPipeSession> {
        public void add(VmPipeSession vmPipeSession) {
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public void dispose() {
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public boolean isDisposed() {
            return false;
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public boolean isDisposing() {
            return false;
        }

        private VmPipeIoProcessor() {
        }

        public void flush(VmPipeSession vmPipeSession) {
            WriteRequestQueue writeRequestQueue0 = vmPipeSession.getWriteRequestQueue0();
            if (!vmPipeSession.isClosing()) {
                vmPipeSession.getLock().lock();
                try {
                    if (!writeRequestQueue0.isEmpty(vmPipeSession)) {
                        long currentTimeMillis = System.currentTimeMillis();
                        while (true) {
                            WriteRequest poll = writeRequestQueue0.poll(vmPipeSession);
                            if (poll == null) {
                                break;
                            }
                            Object message = poll.getMessage();
                            VmPipeFilterChain.this.pushEvent(new IoEvent(IoEventType.MESSAGE_SENT, vmPipeSession, poll), false);
                            vmPipeSession.getRemoteSession().getFilterChain().fireMessageReceived(getMessageCopy(message));
                            if (message instanceof IoBuffer) {
                                vmPipeSession.increaseWrittenBytes0(((IoBuffer) message).remaining(), currentTimeMillis);
                            }
                        }
                        if (VmPipeFilterChain.this.flushEnabled) {
                            VmPipeFilterChain.this.flushEvents();
                        }
                        vmPipeSession.getLock().unlock();
                        VmPipeFilterChain.flushPendingDataQueues(vmPipeSession);
                    }
                } finally {
                    if (VmPipeFilterChain.this.flushEnabled) {
                        VmPipeFilterChain.this.flushEvents();
                    }
                    vmPipeSession.getLock().unlock();
                }
            } else {
                ArrayList<WriteRequest> arrayList = new ArrayList();
                while (true) {
                    WriteRequest poll2 = writeRequestQueue0.poll(vmPipeSession);
                    if (poll2 == null) {
                        break;
                    }
                    arrayList.add(poll2);
                }
                if (!arrayList.isEmpty()) {
                    WriteToClosedSessionException writeToClosedSessionException = new WriteToClosedSessionException(arrayList);
                    for (WriteRequest writeRequest : arrayList) {
                        writeRequest.getFuture().setException(writeToClosedSessionException);
                    }
                    vmPipeSession.getFilterChain().fireExceptionCaught(writeToClosedSessionException);
                }
            }
        }

        public void write(VmPipeSession vmPipeSession, WriteRequest writeRequest) {
            vmPipeSession.getWriteRequestQueue().offer(vmPipeSession, writeRequest);
            if (!vmPipeSession.isWriteSuspended()) {
                flush(vmPipeSession);
            }
        }

        private Object getMessageCopy(Object obj) {
            if (!(obj instanceof IoBuffer)) {
                return obj;
            }
            IoBuffer ioBuffer = (IoBuffer) obj;
            ioBuffer.mark();
            IoBuffer allocate = IoBuffer.allocate(ioBuffer.remaining());
            allocate.put(ioBuffer);
            allocate.flip();
            ioBuffer.reset();
            return allocate;
        }

        public void remove(VmPipeSession vmPipeSession) {
            try {
                vmPipeSession.getLock().lock();
                if (!vmPipeSession.getCloseFuture().isClosed()) {
                    vmPipeSession.getServiceListeners().fireSessionDestroyed(vmPipeSession);
                    vmPipeSession.getRemoteSession().closeNow();
                }
            } finally {
                vmPipeSession.getLock().unlock();
            }
        }

        public void updateTrafficControl(VmPipeSession vmPipeSession) {
            if (!vmPipeSession.isReadSuspended()) {
                ArrayList<Object> arrayList = new ArrayList();
                vmPipeSession.receivedMessageQueue.drainTo(arrayList);
                for (Object obj : arrayList) {
                    VmPipeFilterChain.this.fireMessageReceived(obj);
                }
            }
            if (!vmPipeSession.isWriteSuspended()) {
                flush(vmPipeSession);
            }
        }
    }
}
