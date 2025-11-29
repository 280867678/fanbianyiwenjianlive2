package org.apache.mina.filter.codec.statemachine;

import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.filter.codec.ProtocolDecoderException;
import org.apache.mina.filter.codec.ProtocolDecoderOutput;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* loaded from: classes2.dex */
public abstract class CrLfDecodingState implements DecodingState {

    /* renamed from: CR */
    private static final byte f26404CR = 13;

    /* renamed from: LF */
    private static final byte f26405LF = 10;
    private boolean hasCR;

    protected abstract DecodingState finishDecode(boolean z, ProtocolDecoderOutput protocolDecoderOutput) throws Exception;

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState decode(IoBuffer ioBuffer, ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        boolean z;
        boolean z2;
        while (true) {
            z = true;
            if (!ioBuffer.hasRemaining()) {
                z2 = false;
                z = false;
                break;
            }
            byte b = ioBuffer.get();
            if (!this.hasCR) {
                if (b == 13) {
                    this.hasCR = true;
                } else if (b == 10) {
                    z2 = true;
                } else {
                    ioBuffer.position(ioBuffer.position() - 1);
                    z2 = false;
                }
            } else if (b == 10) {
                z2 = true;
            } else {
                throw new ProtocolDecoderException("Expected LF after CR but was: " + (b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD));
            }
        }
        if (!z) {
            return this;
        }
        this.hasCR = false;
        return finishDecode(z2, protocolDecoderOutput);
    }

    @Override // org.apache.mina.filter.codec.statemachine.DecodingState
    public DecodingState finishDecode(ProtocolDecoderOutput protocolDecoderOutput) throws Exception {
        return finishDecode(false, protocolDecoderOutput);
    }
}
