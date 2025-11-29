package kotlin.sequences;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Sequences.kt */
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$minus$3 implements Sequence<T> {
    public final /* synthetic */ Sequence $this_minus;

    /* renamed from: a */
    public final /* synthetic */ Iterable f40788a;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        Collection b = CollectionsKt__IterablesKt.m4203b(this.f40788a);
        if (b.isEmpty()) {
            return this.$this_minus.iterator();
        }
        return _Sequences.m3768b(this.$this_minus, new SequencesKt___SequencesKt$minus$3$iterator$1(b)).iterator();
    }
}
