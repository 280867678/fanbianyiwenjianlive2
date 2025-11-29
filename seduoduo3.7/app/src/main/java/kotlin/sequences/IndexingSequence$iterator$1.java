package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class IndexingSequence$iterator$1 implements Iterator<IndexedValue<? extends T>>, KMarkers {
    @NotNull

    /* renamed from: a */
    public final Iterator<T> f40740a;

    /* renamed from: b */
    public int f40741b;
    public final /* synthetic */ IndexingSequence this$0;

    public IndexingSequence$iterator$1(IndexingSequence indexingSequence) {
        Sequence sequence;
        this.this$0 = indexingSequence;
        sequence = indexingSequence.f40739a;
        this.f40740a = sequence.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40740a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @NotNull
    public IndexedValue<T> next() {
        int i = this.f40741b;
        this.f40741b = i + 1;
        if (i >= 0) {
            return new IndexedValue<>(i, this.f40740a.next());
        }
        CollectionsKt__CollectionsKt.m4206c();
        throw null;
    }
}
