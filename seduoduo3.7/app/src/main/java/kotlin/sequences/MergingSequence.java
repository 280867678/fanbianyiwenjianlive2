package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class MergingSequence<T1, T2, V> implements Sequence<V> {

    /* renamed from: a */
    public final Sequence<T1> f40742a;

    /* renamed from: b */
    public final Sequence<T2> f40743b;

    /* renamed from: c */
    public final Function2<T1, T2, V> f40744c;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<V> iterator() {
        return new MergingSequence$iterator$1(this);
    }
}
