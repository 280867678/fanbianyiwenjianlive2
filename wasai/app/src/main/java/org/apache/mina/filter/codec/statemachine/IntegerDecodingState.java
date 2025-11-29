package org.apache.mina.filter.codec.statemachine;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.filter.codec.ProtocolDecoderException;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;

/* loaded from: classes2.dex */
public abstract class IntegerDecodingState implements DecodingState {
    private int counter;

    protected abstract DecodingState finishDecode(int i, ProtocolDecoderOutput protocolDecoderOutput) throws Exception;

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState decode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        short s = 0;
        short s2 = 0;
        short s3 = 0;
        while (ioBuffer.hasRemaining()) {
            switch (this.counter) {
                case 0:
                    s = ioBuffer.getUnsigned();
                    break;
                case 1:
                    s2 = ioBuffer.getUnsigned();
                    break;
                case 2:
                    s3 = ioBuffer.getUnsigned();
                    break;
                case 3:
                    this.counter = 0;
                    return finishDecode(ioBuffer.getUnsigned() | (s << 24) | (s2 << 16) | (s3 << 8), protocolDecoderOutput);
                default:
                    throw new InternalError();
            }
            this.counter++;
        }
        return this;
    }

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState finishDecode(ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        throw new ProtocolDecoderException("Unexpected end of session while waiting for an integer.");
    }
}
