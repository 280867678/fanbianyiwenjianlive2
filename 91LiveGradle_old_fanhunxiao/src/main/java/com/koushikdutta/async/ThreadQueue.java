package com.koushikdutta.async;

import java.util.LinkedList;
import java.util.WeakHashMap;
import java.util.concurrent.Semaphore;
import p007b.p012b.p013a.C0692e;

public class ThreadQueue extends LinkedList<Runnable> {

    /* renamed from: a */
    public static final WeakHashMap<Thread, ThreadQueue> f1570a = new WeakHashMap<>();

    /* renamed from: b */
    public C0692e f1571b;

    /* renamed from: c */
    public Semaphore f1572c = new Semaphore(0);

    /* renamed from: a */
    public static ThreadQueue m1966a(Thread thread) {
        ThreadQueue threadQueue;
        synchronized (f1570a) {
            threadQueue = f1570a.get(thread);
            if (threadQueue == null) {
                threadQueue = new ThreadQueue();
                f1570a.put(thread, threadQueue);
            }
        }
        return threadQueue;
    }

    /* renamed from: a */
    public static void m1967a(C0692e eVar) {
        synchronized (f1570a) {
            for (ThreadQueue threadQueue : f1570a.values()) {
                if (threadQueue.f1571b == eVar) {
                    threadQueue.f1572c.release();
                }
            }
        }
    }

    /* renamed from: a */
    public boolean add(Runnable runnable) {
        boolean add;
        synchronized (this) {
            add = super.add(runnable);
        }
        return add;
    }

    @Override // java.util.Queue, java.util.LinkedList, java.util.Deque
    public Runnable remove() {
        synchronized (this) {
            if (isEmpty()) {
                return null;
            }
            return (Runnable) super.remove();
        }
    }

    @Override // java.util.List, java.util.LinkedList
    public boolean remove(Object obj) {
        boolean remove;
        synchronized (this) {
            remove = super.remove(obj);
        }
        return remove;
    }
}
