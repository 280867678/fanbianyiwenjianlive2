package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Iterators.kt */
/* loaded from: classes.dex */
public final class IndexingIterator<T> implements Iterator<IndexedValue<? extends T>>, KMarkers {

    /* renamed from: a */
    public int f40316a;

    /* renamed from: b */
    public final Iterator<T> f40317b;

    /* JADX WARN: Multi-variable type inference failed */
    public IndexingIterator(@NotNull Iterator<? extends T> iterator) {
        Intrinsics.m3923c(iterator, "iterator");
        this.f40317b = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f40317b.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @NotNull
    public final IndexedValue<T> next() {
        int i = this.f40316a;
        this.f40316a = i + 1;
        if (i >= 0) {
            return new IndexedValue<>(i, this.f40317b.next());
        }
        CollectionsKt__CollectionsKt.m4206c();
        throw null;
    }
}
