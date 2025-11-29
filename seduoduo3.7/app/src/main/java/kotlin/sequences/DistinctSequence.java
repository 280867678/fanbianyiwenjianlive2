package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class DistinctSequence<T, K> implements Sequence<T> {

    /* renamed from: a */
    public final Sequence<T> f40712a;

    /* renamed from: b */
    public final Function1<T, K> f40713b;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        return new DistinctIterator(this.f40712a.iterator(), this.f40713b);
    }
}
