package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.collections.BooleanIterator */
/* loaded from: classes.dex */
public abstract class Iterators implements Iterator<Boolean>, KMarkers {
    /* renamed from: a */
    public abstract boolean mo3961a();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    @NotNull
    public final Boolean next() {
        return Boolean.valueOf(mo3961a());
    }
}
