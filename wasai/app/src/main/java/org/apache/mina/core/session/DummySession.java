package org.apache.mina.core.session;

import java.io.IOException;
import java.net.SocketAddress;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.apache.mina.core.file.FileRegion;
import org.apache.mina.core.filterchain.DefaultIoFilterChain;
import org.apache.mina.core.filterchain.IoFilterChain;
import org.apache.mina.core.service.AbstractIoAcceptor;
import org.apache.mina.core.service.DefaultTransportMetadata;
import org.apache.mina.core.service.IoHandler;
import org.apache.mina.core.service.IoHandlerAdapter;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.service.IoService;
import org.apache.mina.core.service.TransportMetadata;
import org.apache.mina.core.write.WriteRequest;

/* loaded from: classes2.dex */
public class DummySession extends AbstractIoSession {
    private volatile SocketAddress localAddress;
    private volatile SocketAddress remoteAddress;
    private static final TransportMetadata TRANSPORT_METADATA = new DefaultTransportMetadata("mina", "dummy", false, false, SocketAddress.class, IoSessionConfig.class, Object.class);
    private static final SocketAddress ANONYMOUS_ADDRESS = new SocketAddress() { // from class: org.apache.mina.core.session.DummySession.1
        private static final long serialVersionUID = -496112902353454179L;

        public String toString() {
            return "?";
        }
    };
    private volatile IoSessionConfig config = new AbstractIoSessionConfig() { // from class: org.apache.mina.core.session.DummySession.2
    };
    private final IoFilterChain filterChain = new DefaultIoFilterChain(this);
    private volatile IoHandler handler = new IoHandlerAdapter();
    private volatile TransportMetadata transportMetadata = TRANSPORT_METADATA;
    private final IoProcessor<IoSession> processor = new IoProcessor<IoSession>() { // from class: org.apache.mina.core.session.DummySession.6
        @Override // org.apache.mina.core.service.IoProcessor
        public void add(IoSession ioSession) {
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

        @Override // org.apache.mina.core.service.IoProcessor
        public void updateTrafficControl(IoSession ioSession) {
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public void flush(IoSession ioSession) {
            DummySession dummySession = (DummySession) ioSession;
            WriteRequest poll = dummySession.getWriteRequestQueue().poll(ioSession);
            if (poll != null) {
                Object message = poll.getMessage();
                if (message instanceof FileRegion) {
                    FileRegion fileRegion = (FileRegion) message;
                    try {
                        fileRegion.getFileChannel().position(fileRegion.getPosition() + fileRegion.getRemainingBytes());
                        fileRegion.update(fileRegion.getRemainingBytes());
                    } catch (IOException e) {
                        dummySession.getFilterChain().fireExceptionCaught(e);
                    }
                }
                DummySession.this.getFilterChain().fireMessageSent(poll);
            }
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public void write(IoSession ioSession, WriteRequest writeRequest) {
            ioSession.getWriteRequestQueue().offer(ioSession, writeRequest);
            if (!ioSession.isWriteSuspended()) {
                flush(ioSession);
            }
        }

        @Override // org.apache.mina.core.service.IoProcessor
        public void remove(IoSession ioSession) {
            if (!ioSession.getCloseFuture().isClosed()) {
                ioSession.getFilterChain().fireSessionClosed();
            }
        }
    };
    private volatile IoService service = super.getService();

    public DummySession() {
        super(new AbstractIoAcceptor(new AbstractIoSessionConfig() { // from class: org.apache.mina.core.session.DummySession.3
        }, new Executor() { // from class: org.apache.mina.core.session.DummySession.4
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
            }
        }) { // from class: org.apache.mina.core.session.DummySession.5
            @Override // org.apache.mina.core.service.AbstractIoService
            protected void dispose0() throws Exception {
            }

            @Override // org.apache.mina.core.service.AbstractIoAcceptor
            protected Set<SocketAddress> bindInternal(List<? extends SocketAddress> list) throws Exception {
                throw new UnsupportedOperationException();
            }

            @Override // org.apache.mina.core.service.AbstractIoAcceptor
            protected void unbind0(List<? extends SocketAddress> list) throws Exception {
                throw new UnsupportedOperationException();
            }

            @Override // org.apache.mina.core.service.IoAcceptor
            public IoSession newSession(SocketAddress socketAddress, SocketAddress socketAddress2) {
                throw new UnsupportedOperationException();
            }

            @Override // org.apache.mina.core.service.IoService
            public TransportMetadata getTransportMetadata() {
                return DummySession.TRANSPORT_METADATA;
            }

            @Override // org.apache.mina.core.service.IoService
            public IoSessionConfig getSessionConfig() {
                return this.sessionConfig;
            }
        });
        SocketAddress socketAddress = ANONYMOUS_ADDRESS;
        this.localAddress = socketAddress;
        this.remoteAddress = socketAddress;
        try {
            DefaultIoSessionDataStructureFactory defaultIoSessionDataStructureFactory = new DefaultIoSessionDataStructureFactory();
            setAttributeMap(defaultIoSessionDataStructureFactory.getAttributeMap(this));
            setWriteRequestQueue(defaultIoSessionDataStructureFactory.getWriteRequestQueue(this));
        } catch (Exception unused) {
            throw new InternalError();
        }
    }

    @Override // org.apache.mina.core.session.AbstractIoSession, org.apache.mina.core.session.IoSession
    public IoSessionConfig getConfig() {
        return this.config;
    }

    public void setConfig(IoSessionConfig ioSessionConfig) {
        if (ioSessionConfig != null) {
            this.config = ioSessionConfig;
            return;
        }
        throw new IllegalArgumentException("config");
    }

    @Override // org.apache.mina.core.session.IoSession
    public IoFilterChain getFilterChain() {
        return this.filterChain;
    }

    @Override // org.apache.mina.core.session.AbstractIoSession, org.apache.mina.core.session.IoSession
    public IoHandler getHandler() {
        return this.handler;
    }

    public void setHandler(IoHandler ioHandler) {
        if (ioHandler != null) {
            this.handler = ioHandler;
            return;
        }
        throw new IllegalArgumentException("handler");
    }

    @Override // org.apache.mina.core.session.IoSession
    public SocketAddress getLocalAddress() {
        return this.localAddress;
    }

    @Override // org.apache.mina.core.session.IoSession
    public SocketAddress getRemoteAddress() {
        return this.remoteAddress;
    }

    public void setLocalAddress(SocketAddress socketAddress) {
        if (socketAddress != null) {
            this.localAddress = socketAddress;
            return;
        }
        throw new IllegalArgumentException("localAddress");
    }

    public void setRemoteAddress(SocketAddress socketAddress) {
        if (socketAddress != null) {
            this.remoteAddress = socketAddress;
            return;
        }
        throw new IllegalArgumentException("remoteAddress");
    }

    @Override // org.apache.mina.core.session.AbstractIoSession, org.apache.mina.core.session.IoSession
    public IoService getService() {
        return this.service;
    }

    public void setService(IoService ioService) {
        if (ioService != null) {
            this.service = ioService;
            return;
        }
        throw new IllegalArgumentException("service");
    }

    @Override // org.apache.mina.core.session.AbstractIoSession
    public final IoProcessor<IoSession> getProcessor() {
        return this.processor;
    }

    @Override // org.apache.mina.core.session.IoSession
    public TransportMetadata getTransportMetadata() {
        return this.transportMetadata;
    }

    public void setTransportMetadata(TransportMetadata transportMetadata) {
        if (transportMetadata != null) {
            this.transportMetadata = transportMetadata;
            return;
        }
        throw new IllegalArgumentException("transportMetadata");
    }

    @Override // org.apache.mina.core.session.AbstractIoSession
    public void setScheduledWriteBytes(int i) {
        super.setScheduledWriteBytes(i);
    }

    @Override // org.apache.mina.core.session.AbstractIoSession
    public void setScheduledWriteMessages(int i) {
        super.setScheduledWriteMessages(i);
    }

    public void updateThroughput(boolean z) {
        super.updateThroughput(System.currentTimeMillis(), z);
    }
}
