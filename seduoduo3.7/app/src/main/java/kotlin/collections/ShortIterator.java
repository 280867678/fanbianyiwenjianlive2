package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Iterators.kt */
/* loaded from: classes.dex */
public abstract class ShortIterator implements Iterator<Short>, KMarkers {
    /* renamed from: a */
    public abstract short mo3949a();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @NotNull
    public final Short next() {
        return Short.valueOf(mo3949a());
    }
}
