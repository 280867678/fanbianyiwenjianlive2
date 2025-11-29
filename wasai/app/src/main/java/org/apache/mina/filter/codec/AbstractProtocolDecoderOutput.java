package org.apache.mina.filter.codec;

import com.wasai.apk.socket.ConnectManager;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes2.dex */
public abstract class AbstractProtocolDecoderOutput implements ProtocolDecoderOutput {
    private final Queue<Object> messageQueue = new LinkedList();

    public Queue<Object> getMessageQueue() {
        return this.messageQueue;
    }

    @Override // org.apache.mina.filter.codec.ProtocolDecoderOutput
    public void write(Object obj) {
        if (obj != null) {
            this.messageQueue.add(obj);
            return;
        }
        throw new IllegalArgumentException(ConnectManager.MESSAGE);
    }
}
