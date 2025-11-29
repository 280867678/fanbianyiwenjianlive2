package tencent.p175es;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import tencent.p485or.C4209e;
import tencent.p795yr.SimplePlainQueue;

/* renamed from: tencent.es.a */
/* loaded from: classes.dex */
public final class SpscArrayQueue<E> extends AtomicReferenceArray<E> implements SimplePlainQueue<E> {

    /* renamed from: a */
    public static final Integer f8581a = Integer.getInteger("jctools.spsc.max.lookahead.step", (int) RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT);
    private static final long serialVersionUID = -1296597691183856449L;
    public final int lookAheadStep;
    public long producerLookAhead;
    public final int mask = length() - 1;
    public final AtomicLong producerIndex = new AtomicLong();
    public final AtomicLong consumerIndex = new AtomicLong();

    public SpscArrayQueue(int i) {
        super(C4209e.m5272g(i));
        this.lookAheadStep = Math.min(i / 4, f8581a.intValue());
    }

    @Override // tencent.p795yr.SimpleQueue
    public void clear() {
        while (true) {
            if (mo487g() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // tencent.p795yr.SimplePlainQueue, tencent.p795yr.SimpleQueue
    /* renamed from: g */
    public E mo487g() {
        long j = this.consumerIndex.get();
        int i = ((int) j) & this.mask;
        E e = get(i);
        if (e == null) {
            return null;
        }
        this.consumerIndex.lazySet(j + 1);
        lazySet(i, null);
        return e;
    }

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: h */
    public boolean mo32h(E e) {
        Objects.requireNonNull(e, "Null is not a valid element");
        int i = this.mask;
        long j = this.producerIndex.get();
        int i2 = ((int) j) & i;
        if (j >= this.producerLookAhead) {
            long j2 = this.lookAheadStep + j;
            if (get(i & ((int) j2)) == null) {
                this.producerLookAhead = j2;
            } else if (get(i2) != null) {
                return false;
            }
        }
        lazySet(i2, e);
        this.producerIndex.lazySet(j + 1);
        return true;
    }

    @Override // tencent.p795yr.SimpleQueue
    public boolean isEmpty() {
        return this.producerIndex.get() == this.consumerIndex.get();
    }
}
