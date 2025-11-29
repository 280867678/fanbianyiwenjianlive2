package org.apache.mina.filter.codec;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.session.AttributeKey;
import org.apache.mina.core.session.IoSession;

/* loaded from: classes2.dex */
public abstract class CumulativeProtocolDecoder extends ProtocolDecoderAdapter {
    private final AttributeKey BUFFER = new AttributeKey(getClass(), "buffer");
    private boolean transportMetadataFragmentation = true;

    protected abstract boolean doDecode(IoSession ioSession, IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception;

    @Override // org.apache.mina.filter.codec.ProtocolDecoder
    public void decode(IoSession ioSession, IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        if (!this.transportMetadataFragmentation || ioSession.getTransportMetadata().hasFragmentation()) {
            IoBuffer ioBuffer2 = (IoBuffer) ioSession.getAttribute(this.BUFFER);
            boolean z = false;
            if (ioBuffer2 != null) {
                if (ioBuffer2.isAutoExpand()) {
                    try {
                        ioBuffer2.put(ioBuffer);
                        z = true;
                    } catch (IllegalStateException | IndexOutOfBoundsException unused) {
                    }
                }
                if (z) {
                    ioBuffer2.flip();
                    ioBuffer = ioBuffer2;
                } else {
                    ioBuffer2.flip();
                    IoBuffer autoExpand = IoBuffer.allocate(ioBuffer2.remaining() + ioBuffer.remaining()).setAutoExpand(true);
                    autoExpand.order(ioBuffer2.order());
                    autoExpand.put(ioBuffer2);
                    autoExpand.put(ioBuffer);
                    autoExpand.flip();
                    ioSession.setAttribute(this.BUFFER, autoExpand);
                    ioBuffer = autoExpand;
                }
                z = true;
            }
            do {
                int position = ioBuffer.position();
                if (!doDecode(ioSession, ioBuffer, protocolDecoderOutput)) {
                    break;
                } else if (ioBuffer.position() == position) {
                    throw new IllegalStateException("doDecode() can't return true when buffer is not consumed.");
                }
            } while (ioBuffer.hasRemaining());
            if (ioBuffer.hasRemaining()) {
                if (!z || !ioBuffer.isAutoExpand()) {
                    storeRemainingInSession(ioBuffer, ioSession);
                } else {
                    ioBuffer.compact();
                }
            } else if (z) {
                removeSessionBuffer(ioSession);
            }
        } else {
            while (ioBuffer.hasRemaining() && doDecode(ioSession, ioBuffer, protocolDecoderOutput)) {
            }
        }
    }

    @Override // org.apache.mina.filter.codec.ProtocolDecoderAdapter, org.apache.mina.filter.codec.ProtocolDecoder
    public void dispose(IoSession ioSession) throws Exception {
        removeSessionBuffer(ioSession);
    }

    private void removeSessionBuffer(IoSession ioSession) {
        ioSession.removeAttribute(this.BUFFER);
    }

    private void storeRemainingInSession(IoBuffer ioBuffer, IoSession ioSession) {
        IoBuffer autoExpand = IoBuffer.allocate(ioBuffer.capacity()).setAutoExpand(true);
        autoExpand.order(ioBuffer.order());
        autoExpand.put(ioBuffer);
        ioSession.setAttribute(this.BUFFER, autoExpand);
    }

    public void setTransportMetadataFragmentation(boolean z) {
        this.transportMetadataFragmentation = z;
    }
}
