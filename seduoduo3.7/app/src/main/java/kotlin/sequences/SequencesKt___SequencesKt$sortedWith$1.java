package kotlin.sequences;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.MutableCollectionsJVM;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Sequences.kt */
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$sortedWith$1 implements Sequence<T> {
    public final /* synthetic */ Sequence $this_sortedWith;

    /* renamed from: a */
    public final /* synthetic */ Comparator f40818a;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        List e = _Sequences.m3764e(this.$this_sortedWith);
        MutableCollectionsJVM.m4201a(e, this.f40818a);
        return e.iterator();
    }
}
