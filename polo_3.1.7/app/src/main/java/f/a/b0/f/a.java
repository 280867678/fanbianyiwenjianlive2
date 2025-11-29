package f.a.b0.f;

import f.a.b0.c.j;
import f.a.b0.i.f;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: SpscLinkedArrayQueue.java */
/* loaded from: classes2.dex */
public final class a<T> implements j<T> {
    public static final int j = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public static final Object k = new Object();

    /* renamed from: c  reason: collision with root package name */
    public int f14409c;

    /* renamed from: d  reason: collision with root package name */
    public long f14410d;

    /* renamed from: e  reason: collision with root package name */
    public final int f14411e;

    /* renamed from: f  reason: collision with root package name */
    public AtomicReferenceArray<Object> f14412f;

    /* renamed from: g  reason: collision with root package name */
    public final int f14413g;

    /* renamed from: h  reason: collision with root package name */
    public AtomicReferenceArray<Object> f14414h;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicLong f14408b = new AtomicLong();

    /* renamed from: i  reason: collision with root package name */
    public final AtomicLong f14415i = new AtomicLong();

    public a(int i2) {
        int a2 = f.a(Math.max(8, i2));
        int i3 = a2 - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(a2 + 1);
        this.f14412f = atomicReferenceArray;
        this.f14411e = i3;
        a(a2);
        this.f14414h = atomicReferenceArray;
        this.f14413g = i3;
        this.f14410d = i3 - 1;
        b(0L);
    }

    public static int b(int i2) {
        return i2;
    }

    public final boolean a(AtomicReferenceArray<Object> atomicReferenceArray, T t, long j2, int i2) {
        a(atomicReferenceArray, i2, t);
        b(j2 + 1);
        return true;
    }

    public final long b() {
        return this.f14408b.get();
    }

    public final long c() {
        return this.f14415i.get();
    }

    @Override // f.a.b0.c.k
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public final long d() {
        return this.f14408b.get();
    }

    @Override // f.a.b0.c.k
    public boolean isEmpty() {
        return d() == c();
    }

    @Override // f.a.b0.c.k
    public boolean offer(T t) {
        if (t != null) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.f14412f;
            long b2 = b();
            int i2 = this.f14411e;
            int a2 = a(b2, i2);
            if (b2 < this.f14410d) {
                return a(atomicReferenceArray, t, b2, a2);
            }
            long j2 = this.f14409c + b2;
            if (b(atomicReferenceArray, a(j2, i2)) == null) {
                this.f14410d = j2 - 1;
                return a(atomicReferenceArray, t, b2, a2);
            } else if (b(atomicReferenceArray, a(1 + b2, i2)) == null) {
                return a(atomicReferenceArray, t, b2, a2);
            } else {
                a(atomicReferenceArray, b2, a2, t, i2);
                return true;
            }
        } else {
            throw new NullPointerException("Null is not a valid element");
        }
    }

    @Override // f.a.b0.c.j, f.a.b0.c.k
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f14414h;
        long a2 = a();
        int i2 = this.f14413g;
        int a3 = a(a2, i2);
        T t = (T) b(atomicReferenceArray, a3);
        boolean z = t == k;
        if (t != null && !z) {
            a(atomicReferenceArray, a3, (Object) null);
            a(a2 + 1);
            return t;
        } else if (z) {
            return a(a(atomicReferenceArray, i2 + 1), a2, i2);
        } else {
            return null;
        }
    }

    public final void b(long j2) {
        this.f14408b.lazySet(j2);
    }

    public static <E> Object b(AtomicReferenceArray<Object> atomicReferenceArray, int i2) {
        return atomicReferenceArray.get(i2);
    }

    public final void a(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i2, T t, long j3) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f14412f = atomicReferenceArray2;
        this.f14410d = (j3 + j2) - 1;
        a(atomicReferenceArray2, i2, t);
        a(atomicReferenceArray, atomicReferenceArray2);
        a(atomicReferenceArray, i2, k);
        b(j2 + 1);
    }

    public final void a(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        int length = atomicReferenceArray.length() - 1;
        b(length);
        a(atomicReferenceArray, length, atomicReferenceArray2);
    }

    public final AtomicReferenceArray<Object> a(AtomicReferenceArray<Object> atomicReferenceArray, int i2) {
        b(i2);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) b(atomicReferenceArray, i2);
        a(atomicReferenceArray, i2, (Object) null);
        return atomicReferenceArray2;
    }

    public final T a(AtomicReferenceArray<Object> atomicReferenceArray, long j2, int i2) {
        this.f14414h = atomicReferenceArray;
        int a2 = a(j2, i2);
        T t = (T) b(atomicReferenceArray, a2);
        if (t != null) {
            a(atomicReferenceArray, a2, (Object) null);
            a(j2 + 1);
        }
        return t;
    }

    public final void a(int i2) {
        this.f14409c = Math.min(i2 / 4, j);
    }

    public final long a() {
        return this.f14415i.get();
    }

    public final void a(long j2) {
        this.f14415i.lazySet(j2);
    }

    public static int a(long j2, int i2) {
        int i3 = ((int) j2) & i2;
        b(i3);
        return i3;
    }

    public static void a(AtomicReferenceArray<Object> atomicReferenceArray, int i2, Object obj) {
        atomicReferenceArray.lazySet(i2, obj);
    }
}
