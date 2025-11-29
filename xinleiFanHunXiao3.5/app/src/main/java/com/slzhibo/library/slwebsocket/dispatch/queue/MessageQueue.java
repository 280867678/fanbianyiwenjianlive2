package com.slzhibo.library.slwebsocket.dispatch.queue;

import com.slzhibo.library.slwebsocket.dispatch.message.Message;
import com.slzhibo.library.utils.LogManager;
import java.util.concurrent.DelayQueue;

/* loaded from: classes6.dex */
public class MessageQueue<E extends Message> implements Queue<E> {
    private DelayQueue<E> queue = new DelayQueue<>();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.slwebsocket.dispatch.queue.Queue
    public /* bridge */ /* synthetic */ void offer(Object obj) {
        offer((MessageQueue<E>) ((Message) obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.slwebsocket.dispatch.queue.Queue
    public /* bridge */ /* synthetic */ void offer(Object obj, long j) {
        offer((MessageQueue<E>) ((Message) obj), j);
    }

    public void offer(E e) {
        offer((MessageQueue<E>) e, 0L);
    }

    public void offer(E e, long j) {
        e.setDelay(j);
        this.queue.put((DelayQueue<E>) e);
    }

    @Override // com.slzhibo.library.slwebsocket.dispatch.queue.Queue
    public E poll() {
        try {
            return this.queue.take();
        } catch (InterruptedException unused) {
            LogManager.m1188t("message queue loop stop");
            return null;
        }
    }
}
