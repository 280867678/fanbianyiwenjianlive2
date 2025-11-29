package org.apache.mina.filter.codec.statemachine;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* loaded from: classes2.dex */
public abstract class ConsumeToDynamicTerminatorDecodingState implements DecodingState {
    private IoBuffer buffer;

    protected abstract DecodingState finishDecode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception;

    protected abstract boolean isTerminator(byte b);

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState decode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        IoBuffer ioBuffer2;
        int position = ioBuffer.position();
        int limit = ioBuffer.limit();
        int i = position;
        while (true) {
            if (i >= limit) {
                i = -1;
                break;
            } else if (isTerminator(ioBuffer.get(i))) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            if (position < i) {
                ioBuffer.limit(i);
                IoBuffer ioBuffer3 = this.buffer;
                if (ioBuffer3 == null) {
                    ioBuffer2 = ioBuffer.slice();
                } else {
                    ioBuffer3.put(ioBuffer);
                    ioBuffer2 = this.buffer.flip();
                    this.buffer = null;
                }
                ioBuffer.limit(limit);
            } else {
                IoBuffer ioBuffer4 = this.buffer;
                if (ioBuffer4 == null) {
                    ioBuffer2 = IoBuffer.allocate(0);
                } else {
                    ioBuffer2 = ioBuffer4.flip();
                    this.buffer = null;
                }
            }
            ioBuffer.position(i + 1);
            return finishDecode(ioBuffer2, protocolDecoderOutput);
        }
        if (this.buffer == null) {
            this.buffer = IoBuffer.allocate(ioBuffer.remaining());
            this.buffer.setAutoExpand(true);
        }
        this.buffer.put(ioBuffer);
        return this;
    }

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState finishDecode(ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        IoBuffer ioBuffer;
        IoBuffer ioBuffer2 = this.buffer;
        if (ioBuffer2 == null) {
            ioBuffer = IoBuffer.allocate(0);
        } else {
            ioBuffer = ioBuffer2.flip();
            this.buffer = null;
        }
        return finishDecode(ioBuffer, protocolDecoderOutput);
    }
}
