package com.slzhibo.library.slwebsocket.dispatch.queue;

public interface Queue<E> {
    void offer(E e);

    void offer(E e, long j);

    E poll() throws InterruptedException;
}
