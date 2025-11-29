package org.eclipse.jetty.server.nio;

import org.eclipse.jetty.io.Buffers.Type;
import org.eclipse.jetty.server.AbstractConnector;

public abstract class AbstractNIOConnector extends AbstractConnector implements NIOConnector {
    public AbstractNIOConnector() {
        this._buffers.setRequestBufferType(Type.DIRECT);
        this._buffers.setRequestHeaderType(Type.INDIRECT);
        this._buffers.setResponseBufferType(Type.DIRECT);
        this._buffers.setResponseHeaderType(Type.INDIRECT);
    }

    public boolean getUseDirectBuffers() {
        return getRequestBufferType() == Type.DIRECT;
    }

    public void setUseDirectBuffers(boolean z) {
        this._buffers.setRequestBufferType(z ? Type.DIRECT : Type.INDIRECT);
        this._buffers.setResponseBufferType(z ? Type.DIRECT : Type.INDIRECT);
    }
}
