package kotlin.sequences;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.MutableCollectionsJVM;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Sequences.kt */
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$sorted$1 implements Sequence<T> {
    public final /* synthetic */ Sequence $this_sorted;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        List e = _Sequences.m3764e(this.$this_sorted);
        MutableCollectionsJVM.m4200c(e);
        return e.iterator();
    }
}
