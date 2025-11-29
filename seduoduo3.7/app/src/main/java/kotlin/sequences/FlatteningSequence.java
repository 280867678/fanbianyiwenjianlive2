package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class FlatteningSequence<T, R, E> implements Sequence<E> {

    /* renamed from: a */
    public final Sequence<T> f40730a;

    /* renamed from: b */
    public final Function1<T, R> f40731b;

    /* renamed from: c */
    public final Function1<R, Iterator<E>> f40732c;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<E> iterator() {
        return new FlatteningSequence$iterator$1(this);
    }
}
