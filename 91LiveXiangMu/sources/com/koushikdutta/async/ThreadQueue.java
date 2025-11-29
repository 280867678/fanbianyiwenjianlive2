package com.koushikdutta.async;

import b.b.a.C0085e;
import java.util.LinkedList;
import java.util.WeakHashMap;
import java.util.concurrent.Semaphore;

/* loaded from: classes3.dex */
public class ThreadQueue extends LinkedList<Runnable> {

    /* renamed from: a  reason: collision with root package name */
    public static final WeakHashMap<Thread, ThreadQueue> f546a = new WeakHashMap<>();

    /* renamed from: b  reason: collision with root package name */
    public C0085e f547b;
    public Semaphore c = new Semaphore(0);

    public static ThreadQueue a(Thread thread) {
        ThreadQueue threadQueue;
        synchronized (f546a) {
            threadQueue = f546a.get(thread);
            if (threadQueue == null) {
                threadQueue = new ThreadQueue();
                f546a.put(thread, threadQueue);
            }
        }
        return threadQueue;
    }

    public static void a(C0085e eVar) {
        synchronized (f546a) {
            for (ThreadQueue threadQueue : f546a.values()) {
                if (threadQueue.f547b == eVar) {
                    threadQueue.c.release();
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

    @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
    public Runnable remove() {
        synchronized (this) {
            if (isEmpty()) {
                return null;
            }
            return (Runnable) super.remove();
        }
    }

    @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
    public boolean remove(Object obj) {
        boolean remove;
        synchronized (this) {
            remove = super.remove(obj);
        }
        return remove;
    }
}
