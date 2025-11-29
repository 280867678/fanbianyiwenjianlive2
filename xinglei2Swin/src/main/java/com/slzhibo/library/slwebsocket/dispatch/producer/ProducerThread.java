package com.slzhibo.library.slwebsocket.dispatch.producer;

import com.slzhibo.library.slwebsocket.dispatch.message.Message;
import com.slzhibo.library.slwebsocket.dispatch.queue.MessageQueue;

public class ProducerThread<E extends Message> extends Thread implements Producer<E> {
    private volatile boolean isAlive = true;
    private MessageQueue<E> queue;

    public ProducerThread(String str, MessageQueue<E> messageQueue) {
        super(str);
        this.queue = messageQueue;
    }

    public void run() {
        while (this.isAlive) {
        }
    }

    public void shutdown() {
        this.isAlive = false;
        interrupt();
    }

    public void sendMessage(E e) {
        this.queue.offer((Message) e);
    }

    public void sendMessageDelay(E e, long j) {
        this.queue.offer((Message) e, j);
    }
}
