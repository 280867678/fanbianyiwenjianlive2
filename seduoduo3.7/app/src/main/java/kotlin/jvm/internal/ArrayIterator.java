package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayIterator.kt */
/* loaded from: classes.dex */
public final class ArrayIterator<T> implements Iterator<T>, KMarkers {

    /* renamed from: a */
    public int f40539a;
    @NotNull

    /* renamed from: b */
    public final T[] f40540b;

    public ArrayIterator(@NotNull T[] array) {
        Intrinsics.m3923c(array, "array");
        this.f40540b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40539a < this.f40540b.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f40540b;
            int i = this.f40539a;
            this.f40539a = i + 1;
            return tArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f40539a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
