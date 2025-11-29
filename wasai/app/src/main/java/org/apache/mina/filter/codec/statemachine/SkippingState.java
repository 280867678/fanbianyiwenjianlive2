package org.apache.mina.filter.codec.statemachine;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* loaded from: classes2.dex */
public abstract class SkippingState implements DecodingState {
    private int skippedBytes;

    protected abstract boolean canSkip(byte b);

    protected abstract DecodingState finishDecode(int i) throws Exception;

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState decode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        int limit = ioBuffer.limit();
        for (int position = ioBuffer.position(); position < limit; position++) {
            if (!canSkip(ioBuffer.get(position))) {
                ioBuffer.position(position);
                int i = this.skippedBytes;
                this.skippedBytes = 0;
                return finishDecode(i);
            }
            this.skippedBytes++;
        }
        ioBuffer.position(limit);
        return this;
    }

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState finishDecode(ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        return finishDecode(this.skippedBytes);
    }
}
