package org.apache.mina.transport.socket.nio;

import java.io.IOException;
import java.nio.channels.ByteChannel;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.nio.channels.spi.SelectorProvider;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import org.apache.mina.core.RuntimeIoException;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.file.FileRegion;
import org.apache.mina.core.polling.AbstractPollingIoProcessor;
import org.apache.mina.core.session.SessionState;

/* loaded from: classes2.dex */
public final class NioProcessor extends AbstractPollingIoProcessor<NioSession> {
    private Selector selector;
    private SelectorProvider selectorProvider = null;

    public NioProcessor(Executor executor) {
        super(executor);
        try {
            this.selector = Selector.open();
        } catch (IOException e) {
            throw new RuntimeIoException("Failed to open a selector.", e);
        }
    }

    public NioProcessor(Executor executor, SelectorProvider selectorProvider) {
        super(executor);
        try {
            if (selectorProvider == null) {
                this.selector = Selector.open();
            } else {
                this.selector = selectorProvider.openSelector();
            }
        } catch (IOException e) {
            throw new RuntimeIoException("Failed to open a selector.", e);
        }
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected void doDispose() throws Exception {
        this.selector.close();
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected int select(long j) throws Exception {
        return this.selector.select(j);
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected int select() throws Exception {
        return this.selector.select();
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected boolean isSelectorEmpty() {
        return this.selector.keys().isEmpty();
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected void wakeup() {
        this.wakeupCalled.getAndSet(true);
        this.selector.wakeup();
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected Iterator<NioSession> allSessions() {
        return new IoSessionIterator(this.selector.keys());
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected Iterator<NioSession> selectedSessions() {
        return new IoSessionIterator(this.selector.selectedKeys());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void init(NioSession nioSession) throws Exception {
        SelectableChannel selectableChannel = (SelectableChannel) nioSession.getChannel();
        selectableChannel.configureBlocking(false);
        nioSession.setSelectionKey(selectableChannel.register(this.selector, 1, nioSession));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void destroy(NioSession nioSession) throws Exception {
        ByteChannel channel = nioSession.getChannel();
        SelectionKey selectionKey = nioSession.getSelectionKey();
        if (selectionKey != null) {
            selectionKey.cancel();
        }
        if (channel.isOpen()) {
            channel.close();
        }
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected void registerNewSelector() throws IOException {
        Selector selector;
        synchronized (this.selector) {
            Set<SelectionKey> keys = this.selector.keys();
            if (this.selectorProvider == null) {
                selector = Selector.open();
            } else {
                selector = this.selectorProvider.openSelector();
            }
            for (SelectionKey selectionKey : keys) {
                SelectableChannel channel = selectionKey.channel();
                NioSession nioSession = (NioSession) selectionKey.attachment();
                nioSession.setSelectionKey(channel.register(selector, selectionKey.interestOps(), nioSession));
            }
            this.selector.close();
            this.selector = selector;
        }
    }

    @Override // org.apache.mina.core.polling.AbstractPollingIoProcessor
    protected boolean isBrokenConnection() throws IOException {
        boolean z;
        synchronized (this.selector) {
            z = false;
            for (SelectionKey selectionKey : this.selector.keys()) {
                SelectableChannel channel = selectionKey.channel();
                if (((channel instanceof DatagramChannel) && !((DatagramChannel) channel).isConnected()) || ((channel instanceof SocketChannel) && !((SocketChannel) channel).isConnected())) {
                    selectionKey.cancel();
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SessionState getState(NioSession nioSession) {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        if (selectionKey == null) {
            return SessionState.OPENING;
        }
        if (selectionKey.isValid()) {
            return SessionState.OPENED;
        }
        return SessionState.CLOSING;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isReadable(NioSession nioSession) {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        return selectionKey != null && selectionKey.isValid() && selectionKey.isReadable();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isWritable(NioSession nioSession) {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        return selectionKey != null && selectionKey.isValid() && selectionKey.isWritable();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isInterestedInRead(NioSession nioSession) {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        return (selectionKey == null || !selectionKey.isValid() || (selectionKey.interestOps() & 1) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isInterestedInWrite(NioSession nioSession) {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        return (selectionKey == null || !selectionKey.isValid() || (selectionKey.interestOps() & 4) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setInterestedInRead(NioSession nioSession, boolean z) throws Exception {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        if (selectionKey != null && selectionKey.isValid()) {
            int interestOps = selectionKey.interestOps();
            int i = z ? interestOps | 1 : interestOps & (-2);
            if (interestOps != i) {
                selectionKey.interestOps(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setInterestedInWrite(NioSession nioSession, boolean z) throws Exception {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        if (selectionKey != null && selectionKey.isValid()) {
            int interestOps = selectionKey.interestOps();
            selectionKey.interestOps(z ? interestOps | 4 : interestOps & (-5));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int read(NioSession nioSession, IoBuffer ioBuffer) throws Exception {
        return nioSession.getChannel().read(ioBuffer.buf());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int write(NioSession nioSession, IoBuffer ioBuffer, int i) throws IOException {
        if (ioBuffer.remaining() <= i) {
            return nioSession.getChannel().write(ioBuffer.buf());
        }
        int limit = ioBuffer.limit();
        ioBuffer.limit(ioBuffer.position() + i);
        try {
            return nioSession.getChannel().write(ioBuffer.buf());
        } finally {
            ioBuffer.limit(limit);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int transferFile(NioSession nioSession, FileRegion fileRegion, int i) throws Exception {
        try {
            return (int) fileRegion.getFileChannel().transferTo(fileRegion.getPosition(), i, nioSession.getChannel());
        } catch (IOException e) {
            String message = e.getMessage();
            if (message != null && message.contains("temporarily unavailable")) {
                return 0;
            }
            throw e;
        }
    }

    /* loaded from: classes2.dex */
    protected static class IoSessionIterator<NioSession> implements Iterator<NioSession> {
        private final Iterator<SelectionKey> iterator;

        private IoSessionIterator(Set<SelectionKey> set) {
            this.iterator = set.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.iterator.hasNext();
        }

        @Override // java.util.Iterator
        public NioSession next() {
            return (NioSession) this.iterator.next().attachment();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.iterator.remove();
        }
    }
}
