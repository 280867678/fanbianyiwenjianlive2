package org.apache.mina.core.polling;

import java.io.IOException;
import java.net.PortUnreachableException;
import java.nio.channels.ClosedSelectorException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.file.FileRegion;
import org.apache.mina.core.future.DefaultIoFuture;
import org.apache.mina.core.service.AbstractIoService;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.session.IoSessionConfig;
import org.apache.mina.core.session.SessionState;
import org.apache.mina.core.write.WriteRequest;
import org.apache.mina.core.write.WriteRequestQueue;
import org.apache.mina.core.write.WriteToClosedSessionException;
import org.apache.mina.transport.socket.AbstractDatagramSessionConfig;
import org.apache.mina.util.ExceptionMonitor;
import org.apache.mina.util.NamePreservingRunnable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: classes2.dex */
public abstract class AbstractPollingIoProcessor<S extends AbstractIoSession> implements IoProcessor<S> {
    private static final long SELECT_TIMEOUT = 1000;
    private volatile boolean disposed;
    private volatile boolean disposing;
    private final Executor executor;
    private long lastIdleCheckTime;
    private final String threadName;
    private static final Logger LOG = LoggerFactory.getLogger(IoProcessor.class);
    private static final ConcurrentHashMap<Class<?>, AtomicInteger> threadIds = new ConcurrentHashMap<>();
    private final Queue<S> newSessions = new ConcurrentLinkedQueue();
    private final Queue<S> removingSessions = new ConcurrentLinkedQueue();
    private final Queue<S> flushingSessions = new ConcurrentLinkedQueue();
    private final Queue<S> trafficControllingSessions = new ConcurrentLinkedQueue();
    private final AtomicReference<AbstractPollingIoProcessor<S>.Processor> processorRef = new AtomicReference<>();
    private final Object disposalLock = new Object();
    private final DefaultIoFuture disposalFuture = new DefaultIoFuture(null);
    protected AtomicBoolean wakeupCalled = new AtomicBoolean(false);

    protected abstract Iterator<S> allSessions();

    protected abstract void destroy(S s) throws Exception;

    protected abstract void doDispose() throws Exception;

    protected abstract SessionState getState(S s);

    protected abstract void init(S s) throws Exception;

    protected abstract boolean isBrokenConnection() throws IOException;

    protected abstract boolean isInterestedInRead(S s);

    protected abstract boolean isInterestedInWrite(S s);

    protected abstract boolean isReadable(S s);

    protected abstract boolean isSelectorEmpty();

    protected abstract boolean isWritable(S s);

    protected abstract int read(S s, IoBuffer ioBuffer) throws Exception;

    protected abstract void registerNewSelector() throws IOException;

    protected abstract int select() throws Exception;

    protected abstract int select(long j) throws Exception;

    protected abstract Iterator<S> selectedSessions();

    protected abstract void setInterestedInRead(S s, boolean z) throws Exception;

    protected abstract void setInterestedInWrite(S s, boolean z) throws Exception;

    protected abstract int transferFile(S s, FileRegion fileRegion, int i) throws Exception;

    protected abstract void wakeup();

    protected abstract int write(S s, IoBuffer ioBuffer, int i) throws IOException;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.mina.core.service.IoProcessor
    public /* bridge */ /* synthetic */ void add(IoSession ioSession) {
        add((AbstractPollingIoProcessor<S>) ((AbstractIoSession) ioSession));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.mina.core.service.IoProcessor
    public /* bridge */ /* synthetic */ void flush(IoSession ioSession) {
        flush((AbstractPollingIoProcessor<S>) ((AbstractIoSession) ioSession));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.mina.core.service.IoProcessor
    public /* bridge */ /* synthetic */ void remove(IoSession ioSession) {
        remove((AbstractPollingIoProcessor<S>) ((AbstractIoSession) ioSession));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.mina.core.service.IoProcessor
    public /* bridge */ /* synthetic */ void updateTrafficControl(IoSession ioSession) {
        updateTrafficControl((AbstractPollingIoProcessor<S>) ((AbstractIoSession) ioSession));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.mina.core.service.IoProcessor
    public /* bridge */ /* synthetic */ void write(IoSession ioSession, WriteRequest writeRequest) {
        write((AbstractPollingIoProcessor<S>) ((AbstractIoSession) ioSession), writeRequest);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractPollingIoProcessor(Executor executor) {
        if (executor != null) {
            this.threadName = nextThreadName();
            this.executor = executor;
            return;
        }
        throw new IllegalArgumentException("executor");
    }

    private String nextThreadName() {
        Class<?> cls = getClass();
        int i = 1;
        AtomicInteger putIfAbsent = threadIds.putIfAbsent(cls, new AtomicInteger(1));
        if (putIfAbsent != null) {
            i = putIfAbsent.incrementAndGet();
        }
        return cls.getSimpleName() + '-' + i;
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public final boolean isDisposing() {
        return this.disposing;
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public final boolean isDisposed() {
        return this.disposed;
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public final void dispose() {
        if (!this.disposed && !this.disposing) {
            synchronized (this.disposalLock) {
                this.disposing = true;
                startupProcessor();
            }
            this.disposalFuture.awaitUninterruptibly();
            this.disposed = true;
        }
    }

    public final void add(S s) {
        if (this.disposed || this.disposing) {
            throw new IllegalStateException("Already disposed.");
        }
        this.newSessions.add(s);
        startupProcessor();
    }

    public final void remove(S s) {
        scheduleRemove(s);
        startupProcessor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleRemove(S s) {
        if (!this.removingSessions.contains(s)) {
            this.removingSessions.add(s);
        }
    }

    public void write(S s, WriteRequest writeRequest) {
        s.getWriteRequestQueue().offer(s, writeRequest);
        if (!s.isWriteSuspended()) {
            flush((AbstractPollingIoProcessor<S>) s);
        }
    }

    public final void flush(S s) {
        if (s.setScheduledForFlush(true)) {
            this.flushingSessions.add(s);
            wakeup();
        }
    }

    private void scheduleFlush(S s) {
        if (s.setScheduledForFlush(true)) {
            this.flushingSessions.add(s);
        }
    }

    public final void updateTrafficMask(S s) {
        this.trafficControllingSessions.add(s);
        wakeup();
    }

    private void startupProcessor() {
        if (this.processorRef.get() == null) {
            AbstractPollingIoProcessor<S>.Processor processor = new Processor();
            if (this.processorRef.compareAndSet(null, processor)) {
                this.executor.execute(new NamePreservingRunnable(processor, this.threadName));
            }
        }
        wakeup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int handleNewSessions() {
        S poll = this.newSessions.poll();
        int i = 0;
        while (poll != null) {
            if (addNow(poll)) {
                i++;
            }
            poll = this.newSessions.poll();
        }
        return i;
    }

    private boolean addNow(S s) {
        try {
            init(s);
            s.getService().getFilterChainBuilder().buildFilterChain(s.getFilterChain());
            ((AbstractIoService) s.getService()).getListeners().fireSessionCreated(s);
            return true;
        } catch (Exception e) {
            ExceptionMonitor.getInstance().exceptionCaught(e);
            try {
                destroy(s);
                return false;
            } catch (Exception e2) {
                ExceptionMonitor.getInstance().exceptionCaught(e2);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int removeSessions() {
        S poll = this.removingSessions.poll();
        int i = 0;
        while (poll != null) {
            SessionState state = getState(poll);
            switch (state) {
                case OPENED:
                    if (!removeNow(poll)) {
                        break;
                    } else {
                        i++;
                        break;
                    }
                case CLOSING:
                    i++;
                    break;
                case OPENING:
                    this.newSessions.remove(poll);
                    if (!removeNow(poll)) {
                        break;
                    } else {
                        i++;
                        break;
                    }
                default:
                    throw new IllegalStateException(String.valueOf(state));
            }
            poll = this.removingSessions.poll();
        }
        return i;
    }

    private boolean removeNow(S s) {
        clearWriteRequestQueue(s);
        try {
            try {
                destroy(s);
                try {
                    clearWriteRequestQueue(s);
                    ((AbstractIoService) s.getService()).getListeners().fireSessionDestroyed(s);
                } catch (Exception e) {
                    s.getFilterChain().fireExceptionCaught(e);
                }
                return true;
            } catch (Throwable th) {
                try {
                    clearWriteRequestQueue(s);
                    ((AbstractIoService) s.getService()).getListeners().fireSessionDestroyed(s);
                } catch (Exception e2) {
                    s.getFilterChain().fireExceptionCaught(e2);
                }
                throw th;
            }
        } catch (Exception e3) {
            s.getFilterChain().fireExceptionCaught(e3);
            try {
                clearWriteRequestQueue(s);
                ((AbstractIoService) s.getService()).getListeners().fireSessionDestroyed(s);
                return false;
            } catch (Exception e4) {
                s.getFilterChain().fireExceptionCaught(e4);
                return false;
            }
        }
    }

    private void clearWriteRequestQueue(S s) {
        WriteRequestQueue writeRequestQueue = s.getWriteRequestQueue();
        ArrayList<WriteRequest> arrayList = new ArrayList();
        WriteRequest poll = writeRequestQueue.poll(s);
        if (poll != null) {
            Object message = poll.getMessage();
            if (message instanceof IoBuffer) {
                IoBuffer ioBuffer = (IoBuffer) message;
                if (ioBuffer.hasRemaining()) {
                    ioBuffer.reset();
                    arrayList.add(poll);
                } else {
                    s.getFilterChain().fireMessageSent(poll);
                }
            } else {
                arrayList.add(poll);
            }
            while (true) {
                WriteRequest poll2 = writeRequestQueue.poll(s);
                if (poll2 == null) {
                    break;
                }
                arrayList.add(poll2);
            }
        }
        if (!arrayList.isEmpty()) {
            WriteToClosedSessionException writeToClosedSessionException = new WriteToClosedSessionException(arrayList);
            for (WriteRequest writeRequest : arrayList) {
                s.decreaseScheduledBytesAndMessages(writeRequest);
                writeRequest.getFuture().setException(writeToClosedSessionException);
            }
            s.getFilterChain().fireExceptionCaught(writeToClosedSessionException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void process() throws Exception {
        Iterator<S> selectedSessions = selectedSessions();
        while (selectedSessions.hasNext()) {
            process(selectedSessions.next());
            selectedSessions.remove();
        }
    }

    private void process(S s) {
        if (isReadable(s) && !s.isReadSuspended()) {
            read(s);
        }
        if (isWritable(s) && !s.isWriteSuspended() && s.setScheduledForFlush(true)) {
            this.flushingSessions.add(s);
        }
    }

    private void read(S s) {
        int i;
        IoSessionConfig config = s.getConfig();
        IoBuffer allocate = IoBuffer.allocate(config.getReadBufferSize());
        boolean hasFragmentation = s.getTransportMetadata().hasFragmentation();
        int i2 = 0;
        try {
            if (hasFragmentation) {
                do {
                    i = read(s, allocate);
                    if (i <= 0) {
                        break;
                    }
                    i2 += i;
                } while (allocate.hasRemaining());
            } else {
                i = read(s, allocate);
                if (i > 0) {
                    i2 = i;
                }
            }
            allocate.flip();
            if (i2 > 0) {
                s.getFilterChain().fireMessageReceived(allocate);
                if (hasFragmentation) {
                    if ((i2 << 1) < config.getReadBufferSize()) {
                        s.decreaseReadBufferSize();
                    } else if (i2 == config.getReadBufferSize()) {
                        s.increaseReadBufferSize();
                    }
                }
            }
            if (i < 0) {
                s.getFilterChain().fireInputClosed();
            }
        } catch (Exception e) {
            if ((e instanceof IOException) && (!(e instanceof PortUnreachableException) || !AbstractDatagramSessionConfig.class.isAssignableFrom(config.getClass()) || ((AbstractDatagramSessionConfig) config).isCloseOnPortUnreachable())) {
                scheduleRemove(s);
            }
            s.getFilterChain().fireExceptionCaught(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyIdleSessions(long j) throws Exception {
        if (j - this.lastIdleCheckTime >= 1000) {
            this.lastIdleCheckTime = j;
            AbstractIoSession.notifyIdleness(allSessions(), j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void flush(long j) {
        if (!this.flushingSessions.isEmpty()) {
            do {
                S poll = this.flushingSessions.poll();
                if (poll != null) {
                    poll.unscheduledForFlush();
                    SessionState state = getState(poll);
                    switch (state) {
                        case OPENED:
                            try {
                                if (flushNow(poll, j) && !poll.getWriteRequestQueue().isEmpty(poll) && !poll.isScheduledForFlush()) {
                                    scheduleFlush(poll);
                                    break;
                                }
                            } catch (Exception e) {
                                scheduleRemove(poll);
                                poll.closeNow();
                                poll.getFilterChain().fireExceptionCaught(e);
                                break;
                            }
                            break;
                        case CLOSING:
                            break;
                        case OPENING:
                            scheduleFlush(poll);
                            return;
                        default:
                            throw new IllegalStateException(String.valueOf(state));
                    }
                } else {
                    return;
                }
            } while (!this.flushingSessions.isEmpty());
        }
    }

    private boolean flushNow(S s, long j) {
        Exception e;
        Object obj;
        int i;
        if (!s.isConnected()) {
            scheduleRemove(s);
            return false;
        }
        boolean hasFragmentation = s.getTransportMetadata().hasFragmentation();
        WriteRequestQueue writeRequestQueue = s.getWriteRequestQueue();
        int maxReadBufferSize = s.getConfig().getMaxReadBufferSize() + (s.getConfig().getMaxReadBufferSize() >>> 1);
        WriteRequest writeRequest = null;
        try {
            setInterestedInWrite(s, false);
            int i2 = 0;
            while (true) {
                writeRequest = s.getCurrentWriteRequest();
                if (writeRequest == null) {
                    WriteRequest poll = writeRequestQueue.poll(s);
                    if (poll == null) {
                        break;
                    }
                    s.setCurrentWriteRequest(poll);
                    writeRequest = poll;
                } else {
                    writeRequest = writeRequest;
                }
                try {
                    Object message = writeRequest.getMessage();
                    if (message instanceof IoBuffer) {
                        obj = message;
                        i = writeBuffer(s, writeRequest, hasFragmentation, maxReadBufferSize - i2, j);
                        if (i > 0 && ((IoBuffer) obj).hasRemaining()) {
                            setInterestedInWrite(s, true);
                            return false;
                        }
                    } else {
                        obj = message;
                        if (obj instanceof FileRegion) {
                            i = writeFile(s, writeRequest, hasFragmentation, maxReadBufferSize - i2, j);
                            if (i > 0 && ((FileRegion) obj).getRemainingBytes() > 0) {
                                setInterestedInWrite(s, true);
                                return false;
                            }
                        } else {
                            throw new IllegalStateException("Don't know how to handle message of type '" + obj.getClass().getName() + "'.  Are you missing a protocol encoder?");
                        }
                    }
                    if (i != 0) {
                        i2 += i;
                        if (i2 >= maxReadBufferSize) {
                            scheduleFlush(s);
                            return false;
                        }
                    } else if (!writeRequest.equals(AbstractIoSession.MESSAGE_SENT_REQUEST)) {
                        setInterestedInWrite(s, true);
                        return false;
                    }
                    if (obj instanceof IoBuffer) {
                        ((IoBuffer) obj).free();
                    }
                    if (i2 >= maxReadBufferSize) {
                        break;
                    }
                } catch (Exception e2) {
                    e = e2;
                    if (writeRequest != null) {
                        writeRequest.getFuture().setException(e);
                    }
                    s.getFilterChain().fireExceptionCaught(e);
                    return false;
                }
            }
            return true;
        } catch (Exception e3) {
            e = e3;
        }
    }

    private int writeBuffer(S s, WriteRequest writeRequest, boolean z, int i, long j) throws Exception {
        int i2;
        IoBuffer ioBuffer = (IoBuffer) writeRequest.getMessage();
        int i3 = 0;
        if (ioBuffer.hasRemaining()) {
            if (z) {
                i2 = Math.min(ioBuffer.remaining(), i);
            } else {
                i2 = ioBuffer.remaining();
            }
            try {
                i3 = write(s, ioBuffer, i2);
            } catch (IOException unused) {
                ioBuffer.free();
                s.closeNow();
                removeNow(s);
                return 0;
            }
        }
        s.increaseWrittenBytes(i3, j);
        if (!ioBuffer.hasRemaining() || (!z && i3 != 0)) {
            if (writeRequest.getOriginalRequest().getMessage() instanceof IoBuffer) {
                IoBuffer ioBuffer2 = (IoBuffer) writeRequest.getOriginalRequest().getMessage();
                int position = ioBuffer2.position();
                ioBuffer2.reset();
                fireMessageSent(s, writeRequest);
                ioBuffer2.position(position);
            } else {
                fireMessageSent(s, writeRequest);
            }
        }
        return i3;
    }

    private int writeFile(S s, WriteRequest writeRequest, boolean z, int i, long j) throws Exception {
        int i2;
        int i3;
        FileRegion fileRegion = (FileRegion) writeRequest.getMessage();
        if (fileRegion.getRemainingBytes() > 0) {
            if (z) {
                i3 = (int) Math.min(fileRegion.getRemainingBytes(), i);
            } else {
                i3 = (int) Math.min(2147483647L, fileRegion.getRemainingBytes());
            }
            i2 = transferFile(s, fileRegion, i3);
            fileRegion.update(i2);
        } else {
            i2 = 0;
        }
        s.increaseWrittenBytes(i2, j);
        if (fileRegion.getRemainingBytes() <= 0 || (!z && i2 != 0)) {
            fireMessageSent(s, writeRequest);
        }
        return i2;
    }

    private void fireMessageSent(S s, WriteRequest writeRequest) {
        s.setCurrentWriteRequest(null);
        s.getFilterChain().fireMessageSent(writeRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTrafficMask() {
        for (int size = this.trafficControllingSessions.size(); size > 0; size--) {
            S poll = this.trafficControllingSessions.poll();
            if (poll != null) {
                SessionState state = getState(poll);
                switch (state) {
                    case OPENED:
                        updateTrafficControl((AbstractPollingIoProcessor<S>) poll);
                        break;
                    case CLOSING:
                        break;
                    case OPENING:
                        this.trafficControllingSessions.add(poll);
                        break;
                    default:
                        throw new IllegalStateException(String.valueOf(state));
                }
            } else {
                return;
            }
        }
    }

    public void updateTrafficControl(S s) {
        boolean z = true;
        try {
            setInterestedInRead(s, !s.isReadSuspended());
        } catch (Exception e) {
            s.getFilterChain().fireExceptionCaught(e);
        }
        try {
            if (s.getWriteRequestQueue().isEmpty(s) || s.isWriteSuspended()) {
                z = false;
            }
            setInterestedInWrite(s, z);
        } catch (Exception e2) {
            s.getFilterChain().fireExceptionCaught(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Processor implements Runnable {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        private Processor() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractPollingIoProcessor.this.lastIdleCheckTime = System.currentTimeMillis();
            int i = 10;
            int i2 = 0;
            while (true) {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    int select = AbstractPollingIoProcessor.this.select(1000L);
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    if (AbstractPollingIoProcessor.this.wakeupCalled.getAndSet(false) || select != 0 || currentTimeMillis2 >= 100) {
                        i = 10;
                    } else if (AbstractPollingIoProcessor.this.isBrokenConnection()) {
                        AbstractPollingIoProcessor.LOG.warn("Broken connection");
                    } else if (i == 0) {
                        AbstractPollingIoProcessor.LOG.warn("Create a new selector. Selected is 0, delta = " + currentTimeMillis2);
                        AbstractPollingIoProcessor.this.registerNewSelector();
                        i = 10;
                    } else {
                        i--;
                    }
                    int handleNewSessions = i2 + AbstractPollingIoProcessor.this.handleNewSessions();
                    AbstractPollingIoProcessor.this.updateTrafficMask();
                    if (select > 0) {
                        AbstractPollingIoProcessor.this.process();
                    }
                    long currentTimeMillis3 = System.currentTimeMillis();
                    AbstractPollingIoProcessor.this.flush(currentTimeMillis3);
                    i2 = handleNewSessions - AbstractPollingIoProcessor.this.removeSessions();
                    AbstractPollingIoProcessor.this.notifyIdleSessions(currentTimeMillis3);
                    if (i2 == 0) {
                        AbstractPollingIoProcessor.this.processorRef.set(null);
                        if (AbstractPollingIoProcessor.this.newSessions.isEmpty()) {
                            if (AbstractPollingIoProcessor.this.isSelectorEmpty()) {
                                break;
                            }
                        }
                        if (!AbstractPollingIoProcessor.this.processorRef.compareAndSet(null, this)) {
                            break;
                        }
                    }
                    if (AbstractPollingIoProcessor.this.isDisposing()) {
                        Iterator<S> allSessions = AbstractPollingIoProcessor.this.allSessions();
                        boolean z = false;
                        while (allSessions.hasNext()) {
                            S next = allSessions.next();
                            if (next.isActive()) {
                                AbstractPollingIoProcessor.this.scheduleRemove(next);
                                z = true;
                            }
                        }
                        if (z) {
                            AbstractPollingIoProcessor.this.wakeup();
                        }
                    }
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
            try {
                try {
                    synchronized (AbstractPollingIoProcessor.this.disposalLock) {
                        if (AbstractPollingIoProcessor.this.disposing) {
                            AbstractPollingIoProcessor.this.doDispose();
                        }
                    }
                } catch (Exception e4) {
                    ExceptionMonitor.getInstance().exceptionCaught(e4);
                }
            } finally {
                AbstractPollingIoProcessor.this.disposalFuture.setValue(true);
            }
        }
    }
}
