package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class TransformingIndexedSequence<T, R> implements Sequence<R> {

    /* renamed from: a */
    public final Sequence<T> f40840a;

    /* renamed from: b */
    public final Function2<Integer, T, R> f40841b;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<R> iterator() {
        return new TransformingIndexedSequence$iterator$1(this);
    }
}
