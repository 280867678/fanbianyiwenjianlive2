package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Iterables.kt */
/* loaded from: classes.dex */
public final class IndexingIterable<T> implements Iterable<IndexedValue<? extends T>>, KMarkers {

    /* renamed from: a */
    public final Functions<Iterator<T>> f40315a;

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<IndexedValue<T>> iterator() {
        return new IndexingIterator(this.f40315a.mo3658c());
    }
}
