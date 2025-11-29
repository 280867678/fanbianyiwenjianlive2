package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class TransformingIndexedSequence$iterator$1 implements Iterator<R>, KMarkers {
    @NotNull

    /* renamed from: a */
    public final Iterator<T> f40842a;

    /* renamed from: b */
    public int f40843b;
    public final /* synthetic */ TransformingIndexedSequence this$0;

    public TransformingIndexedSequence$iterator$1(TransformingIndexedSequence transformingIndexedSequence) {
        Sequence sequence;
        this.this$0 = transformingIndexedSequence;
        sequence = transformingIndexedSequence.f40840a;
        this.f40842a = sequence.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40842a.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [R, java.lang.Object] */
    @Override // java.util.Iterator
    public R next() {
        Function2 function2;
        function2 = this.this$0.f40841b;
        int i = this.f40843b;
        this.f40843b = i + 1;
        if (i >= 0) {
            return function2.mo3665b(Integer.valueOf(i), this.f40842a.next());
        }
        CollectionsKt__CollectionsKt.m4206c();
        throw null;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
