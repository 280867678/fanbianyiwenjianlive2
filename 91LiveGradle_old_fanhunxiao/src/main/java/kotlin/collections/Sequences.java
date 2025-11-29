package kotlin.collections;

import java.util.Iterator;
import kotlin.sequences.Sequence;

/* renamed from: kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 */
public final class Sequences implements Sequence<T> {
    final /* synthetic */ Iterable $this_asSequence$inlined;

    public Sequences(Iterable iterable) {
        this.$this_asSequence$inlined = iterable;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<T> iterator() {
        return this.$this_asSequence$inlined.iterator();
    }
}
