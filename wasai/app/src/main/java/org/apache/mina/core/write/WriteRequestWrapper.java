package org.apache.mina.core.write;

import java.net.SocketAddress;
import org.apache.mina.core.future.WriteFuture;

/* loaded from: classes2.dex */
public class WriteRequestWrapper implements WriteRequest {
    private final WriteRequest parentRequest;

    @Override // org.apache.mina.core.write.WriteRequest
    public boolean isEncoded() {
        return false;
    }

    public WriteRequestWrapper(WriteRequest writeRequest) {
        if (writeRequest != null) {
            this.parentRequest = writeRequest;
            return;
        }
        throw new IllegalArgumentException("parentRequest");
    }

    @Override // org.apache.mina.core.write.WriteRequest
    public SocketAddress getDestination() {
        return this.parentRequest.getDestination();
    }

    @Override // org.apache.mina.core.write.WriteRequest
    public WriteFuture getFuture() {
        return this.parentRequest.getFuture();
    }

    @Override // org.apache.mina.core.write.WriteRequest
    public Object getMessage() {
        return this.parentRequest.getMessage();
    }

    @Override // org.apache.mina.core.write.WriteRequest
    public WriteRequest getOriginalRequest() {
        return this.parentRequest.getOriginalRequest();
    }

    public WriteRequest getParentRequest() {
        return this.parentRequest;
    }

    public String toString() {
        return "WR Wrapper" + this.parentRequest.toString();
    }
}
