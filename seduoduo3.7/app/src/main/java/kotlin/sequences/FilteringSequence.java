package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class FilteringSequence<T> implements Sequence<T> {

    /* renamed from: a */
    public final Sequence<T> f40724a;

    /* renamed from: b */
    public final boolean f40725b;

    /* renamed from: c */
    public final Function1<T, Boolean> f40726c;

    /* JADX WARN: Multi-variable type inference failed */
    public FilteringSequence(@NotNull Sequence<? extends T> sequence, boolean z, @NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.m3923c(sequence, "sequence");
        Intrinsics.m3923c(predicate, "predicate");
        this.f40724a = sequence;
        this.f40725b = z;
        this.f40726c = predicate;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        return new FilteringSequence$iterator$1(this);
    }
}
