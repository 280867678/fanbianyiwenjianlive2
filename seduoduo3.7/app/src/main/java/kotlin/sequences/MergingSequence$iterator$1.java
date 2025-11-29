package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class MergingSequence$iterator$1 implements Iterator<V>, KMarkers {
    @NotNull

    /* renamed from: a */
    public final Iterator<T1> f40745a;
    @NotNull

    /* renamed from: b */
    public final Iterator<T2> f40746b;
    public final /* synthetic */ MergingSequence this$0;

    public MergingSequence$iterator$1(MergingSequence mergingSequence) {
        Sequence sequence;
        Sequence sequence2;
        this.this$0 = mergingSequence;
        sequence = mergingSequence.f40742a;
        this.f40745a = sequence.iterator();
        sequence2 = mergingSequence.f40743b;
        this.f40746b = sequence2.iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40745a.hasNext() && this.f40746b.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [V, java.lang.Object] */
    @Override // java.util.Iterator
    public V next() {
        Function2 function2;
        function2 = this.this$0.f40744c;
        return function2.mo3665b(this.f40745a.next(), this.f40746b.next());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
