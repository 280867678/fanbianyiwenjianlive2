package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMarkers;

/* compiled from: Iterators.kt */
public abstract class IntIterator implements Iterator<Integer>, KMarkers {
    public abstract int nextInt();

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final Integer next() {
        return Integer.valueOf(nextInt());
    }
}
