package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges._Ranges;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlidingWindow.kt */
/* loaded from: classes.dex */
public final class RingBuffer<T> extends AbstractList<T> implements RandomAccess {

    /* renamed from: b */
    public final int f40325b;

    /* renamed from: c */
    public int f40326c;

    /* renamed from: d */
    public int f40327d;

    /* renamed from: e */
    public final Object[] f40328e;

    public RingBuffer(@NotNull Object[] buffer, int i) {
        Intrinsics.m3923c(buffer, "buffer");
        this.f40328e = buffer;
        boolean z = true;
        if (i >= 0) {
            if (i > this.f40328e.length ? false : z) {
                this.f40325b = this.f40328e.length;
                this.f40327d = i;
                return;
            }
            throw new IllegalArgumentException(("ring buffer filled size: " + i + " cannot be larger than the buffer size: " + this.f40328e.length).toString());
        }
        throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i).toString());
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final void add(T t) {
        if (!m4139e()) {
            this.f40328e[(this.f40326c + size()) % this.f40325b] = t;
            this.f40327d = size() + 1;
            return;
        }
        throw new IllegalStateException("ring buffer is full");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: d */
    public final RingBuffer<T> m4140d(int i) {
        Object[] objArr;
        int i2 = this.f40325b;
        int b = _Ranges.m3843b(i2 + (i2 >> 1) + 1, i);
        if (this.f40326c == 0) {
            objArr = Arrays.copyOf(this.f40328e, b);
            Intrinsics.m3926b(objArr, "java.util.Arrays.copyOf(this, newSize)");
        } else {
            objArr = toArray(new Object[b]);
        }
        return new RingBuffer<>(objArr, size());
    }

    /* renamed from: e */
    public final boolean m4139e() {
        return size() == this.f40325b;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public T get(int i) {
        AbstractList.f40252a.m4314a(i, size());
        return (T) this.f40328e[(this.f40326c + i) % this.f40325b];
    }

    @Override // kotlin.collections.AbstractList, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<T> iterator() {
        return new AbstractIterator<T>() { // from class: kotlin.collections.RingBuffer$iterator$1

            /* renamed from: c */
            public int f40329c;

            /* renamed from: d */
            public int f40330d;

            {
                int i;
                this.f40329c = RingBuffer.this.size();
                i = RingBuffer.this.f40326c;
                this.f40330d = i;
            }

            @Override // kotlin.collections.AbstractIterator
            /* renamed from: a */
            public void mo3806a() {
                Object[] objArr;
                if (this.f40329c == 0) {
                    m4316c();
                    return;
                }
                objArr = RingBuffer.this.f40328e;
                m4317a(objArr[this.f40330d]);
                this.f40330d = (this.f40330d + 1) % RingBuffer.this.f40325b;
                this.f40329c--;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    @NotNull
    public <T> T[] toArray(@NotNull T[] array) {
        Intrinsics.m3923c(array, "array");
        if (array.length < size()) {
            array = (T[]) Arrays.copyOf(array, size());
            Intrinsics.m3926b(array, "java.util.Arrays.copyOf(this, newSize)");
        }
        int size = size();
        int i = 0;
        int i2 = 0;
        for (int i3 = this.f40326c; i2 < size && i3 < this.f40325b; i3++) {
            array[i2] = this.f40328e[i3];
            i2++;
        }
        while (i2 < size) {
            array[i2] = this.f40328e[i];
            i2++;
            i++;
        }
        if (array.length > size()) {
            array[size()] = null;
        }
        if (array != null) {
            return array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // kotlin.collections.AbstractCollection
    /* renamed from: a */
    public int mo3727a() {
        return this.f40327d;
    }

    /* renamed from: e */
    public final void m4138e(int i) {
        boolean z = true;
        if (i >= 0) {
            if (i > size()) {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i + ", size = " + size()).toString());
            } else if (i > 0) {
                int i2 = this.f40326c;
                int i3 = (i2 + i) % this.f40325b;
                if (i2 > i3) {
                    _ArraysJvm.m4271a(this.f40328e, (Object) null, i2, this.f40325b);
                    _ArraysJvm.m4271a(this.f40328e, (Object) null, 0, i3);
                } else {
                    _ArraysJvm.m4271a(this.f40328e, (Object) null, i2, i3);
                }
                this.f40326c = i3;
                this.f40327d = size() - i;
            }
        } else {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + i).toString());
        }
    }

    public RingBuffer(int i) {
        this(new Object[i], 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    @NotNull
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
