package kotlin.sequences;

import java.util.HashSet;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Sequences.kt */
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$minus$4 implements Sequence<T> {
    public final /* synthetic */ Sequence $this_minus;

    /* renamed from: a */
    public final /* synthetic */ Sequence f40790a;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        HashSet d = _Sequences.m3765d(this.f40790a);
        if (d.isEmpty()) {
            return this.$this_minus.iterator();
        }
        return _Sequences.m3768b(this.$this_minus, new SequencesKt___SequencesKt$minus$4$iterator$1(d)).iterator();
    }
}
