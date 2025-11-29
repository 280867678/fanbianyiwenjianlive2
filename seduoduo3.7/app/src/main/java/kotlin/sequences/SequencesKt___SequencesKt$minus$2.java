package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections._Arrays;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Sequences.kt */
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$minus$2 implements Sequence<T> {
    public final /* synthetic */ Sequence $this_minus;

    /* renamed from: a */
    public final /* synthetic */ Object[] f40786a;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        return _Sequences.m3768b(this.$this_minus, new SequencesKt___SequencesKt$minus$2$iterator$1(_Arrays.m4218d(this.f40786a))).iterator();
    }
}
