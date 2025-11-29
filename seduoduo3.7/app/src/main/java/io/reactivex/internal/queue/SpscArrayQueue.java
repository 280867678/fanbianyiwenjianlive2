package io.reactivex.internal.queue;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.Pow2;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes2.dex */
public final class SpscArrayQueue<E> extends AtomicReferenceArray<E> implements SimplePlainQueue<E> {

    /* renamed from: a */
    public static final Integer f39590a = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* renamed from: d */
    public long f39593d;

    /* renamed from: f */
    public final int f39595f;

    /* renamed from: b */
    public final int f39591b = length() - 1;

    /* renamed from: c */
    public final AtomicLong f39592c = new AtomicLong();

    /* renamed from: e */
    public final AtomicLong f39594e = new AtomicLong();

    public SpscArrayQueue(int i) {
        super(Pow2.m4640a(i));
        this.f39595f = Math.min(i / 4, f39590a.intValue());
    }

    /* renamed from: a */
    public int m4809a(long j) {
        return this.f39591b & ((int) j);
    }

    /* renamed from: a */
    public int m4808a(long j, int i) {
        return ((int) j) & i;
    }

    /* renamed from: b */
    public void m4807b(long j) {
        this.f39594e.lazySet(j);
    }

    /* renamed from: c */
    public void m4806c(long j) {
        this.f39592c.lazySet(j);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.f39592c.get() == this.f39594e.get();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(E e) {
        if (e != null) {
            int i = this.f39591b;
            long j = this.f39592c.get();
            int a = m4808a(j, i);
            if (j >= this.f39593d) {
                long j2 = this.f39595f + j;
                if (m4811a(m4808a(j2, i)) == null) {
                    this.f39593d = j2;
                } else if (m4811a(a) != null) {
                    return false;
                }
            }
            m4810a(a, (int) e);
            m4806c(j + 1);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override // io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.internal.fuseable.SimpleQueue
    @Nullable
    public E poll() {
        long j = this.f39594e.get();
        int a = m4809a(j);
        E a2 = m4811a(a);
        if (a2 == null) {
            return null;
        }
        m4807b(j + 1);
        m4810a(a, (int) null);
        return a2;
    }

    /* renamed from: a */
    public void m4810a(int i, E e) {
        lazySet(i, e);
    }

    /* renamed from: a */
    public E m4811a(int i) {
        return get(i);
    }
}
