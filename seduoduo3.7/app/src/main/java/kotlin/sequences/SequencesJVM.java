package kotlin.sequences;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.sequences.ConstrainedOnceSequence */
/* loaded from: classes.dex */
public final class SequencesJVM<T> implements Sequence<T> {

    /* renamed from: a */
    public final AtomicReference<Sequence<T>> f40708a;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        Sequence<T> andSet = this.f40708a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
