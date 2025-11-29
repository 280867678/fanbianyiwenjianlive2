package tencent.p175es;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import tencent.p485or.C4209e;
import tencent.p795yr.SimplePlainQueue;

/* renamed from: tencent.es.b */
/* loaded from: classes.dex */
public final class SpscLinkedArrayQueue<T> implements SimplePlainQueue<T> {

    /* renamed from: i */
    public static final int f8582i = Integer.getInteger("jctools.spsc.max.lookahead.step", (int) RecyclerView.AbstractC0155d0.FLAG_APPEARED_IN_PRE_LAYOUT).intValue();

    /* renamed from: j */
    public static final Object f8583j = new Object();

    /* renamed from: a */
    public final AtomicLong f8584a;

    /* renamed from: b */
    public int f8585b;

    /* renamed from: c */
    public long f8586c;

    /* renamed from: d */
    public final int f8587d;

    /* renamed from: e */
    public AtomicReferenceArray<Object> f8588e;

    /* renamed from: f */
    public final int f8589f;

    /* renamed from: g */
    public AtomicReferenceArray<Object> f8590g;

    /* renamed from: h */
    public final AtomicLong f8591h = new AtomicLong();

    public SpscLinkedArrayQueue(int i) {
        AtomicLong atomicLong = new AtomicLong();
        this.f8584a = atomicLong;
        int g = C4209e.m5272g(Math.max(8, i));
        int i2 = g - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(g + 1);
        this.f8588e = atomicReferenceArray;
        this.f8587d = i2;
        this.f8585b = Math.min(g / 4, f8582i);
        this.f8590g = atomicReferenceArray;
        this.f8589f = i2;
        this.f8586c = i2 - 1;
        atomicLong.lazySet(0L);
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
    public T mo487g() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f8590g;
        long j = this.f8591h.get();
        int i = this.f8589f;
        int i2 = ((int) j) & i;
        T t = (T) atomicReferenceArray.get(i2);
        boolean z = t == f8583j;
        if (t != null && !z) {
            atomicReferenceArray.lazySet(i2, null);
            this.f8591h.lazySet(j + 1);
            return t;
        } else if (!z) {
            return null;
        } else {
            int i3 = i + 1;
            AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i3);
            atomicReferenceArray.lazySet(i3, null);
            this.f8590g = atomicReferenceArray2;
            T t2 = (T) atomicReferenceArray2.get(i2);
            if (t2 != null) {
                atomicReferenceArray2.lazySet(i2, null);
                this.f8591h.lazySet(j + 1);
            }
            return t2;
        }
    }

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: h */
    public boolean mo32h(T t) {
        Objects.requireNonNull(t, "Null is not a valid element");
        AtomicReferenceArray<Object> atomicReferenceArray = this.f8588e;
        long j = this.f8584a.get();
        int i = this.f8587d;
        int i2 = ((int) j) & i;
        if (j < this.f8586c) {
            atomicReferenceArray.lazySet(i2, t);
            this.f8584a.lazySet(j + 1);
            return true;
        }
        long j2 = this.f8585b + j;
        if (atomicReferenceArray.get(((int) j2) & i) == null) {
            this.f8586c = j2 - 1;
            atomicReferenceArray.lazySet(i2, t);
            this.f8584a.lazySet(j + 1);
            return true;
        }
        long j3 = j + 1;
        if (atomicReferenceArray.get(((int) j3) & i) == null) {
            atomicReferenceArray.lazySet(i2, t);
            this.f8584a.lazySet(j3);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f8588e = atomicReferenceArray2;
        this.f8586c = (i + j) - 1;
        atomicReferenceArray2.lazySet(i2, t);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i2, f8583j);
        this.f8584a.lazySet(j3);
        return true;
    }

    @Override // tencent.p795yr.SimpleQueue
    public boolean isEmpty() {
        return this.f8584a.get() == this.f8591h.get();
    }
}
