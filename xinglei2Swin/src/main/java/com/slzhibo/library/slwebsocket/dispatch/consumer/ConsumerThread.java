package com.slzhibo.library.slwebsocket.dispatch.consumer;

import com.slzhibo.library.slwebsocket.dispatch.message.Message;
import com.slzhibo.library.slwebsocket.dispatch.queue.MessageQueue;
import com.slzhibo.library.slwebsocket.dispatch.resolver.Resolver;

public class ConsumerThread<E extends Message> extends Thread implements Consumer<E> {
    private volatile boolean isAlive = true;
    private MessageQueue<E> queue;
    private Resolver<E> resolver;

    public ConsumerThread(String str, MessageQueue<E> messageQueue, Resolver<E> resolver) {
        super(str);
        this.queue = messageQueue;
        this.resolver = resolver;
    }

    public void run() {
        while (this.isAlive) {
            Message poll = this.queue.poll();
            if (poll != null) {
                handleMessage(poll);
            }
        }
    }

    public void shutdown() {
        this.isAlive = false;
        interrupt();
    }

    public void handleMessage(E e) {
        this.resolver.resolve(e);
    }
}
