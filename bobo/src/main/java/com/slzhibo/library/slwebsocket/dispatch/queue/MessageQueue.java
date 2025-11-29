package com.slzhibo.library.slwebsocket.dispatch.queue;

import com.slzhibo.library.slwebsocket.dispatch.message.Message;
import com.slzhibo.library.utils.LogManager;
import java.util.concurrent.DelayQueue;

public class MessageQueue<E extends Message> implements Queue<E> {
    private DelayQueue<E> queue = new DelayQueue<>();

    public void offer(E e) {
        offer((Message) e, 0L);
    }

    public void offer(E e, long j) {
        e.setDelay(j);
        this.queue.put(e);
    }

    @Override // com.slzhibo.library.slwebsocket.dispatch.queue.Queue
    public E poll() {
        try {
            return this.queue.take();
        } catch (InterruptedException unused) {
            LogManager.t("message queue loop stop");
            return null;
        }
    }
}
