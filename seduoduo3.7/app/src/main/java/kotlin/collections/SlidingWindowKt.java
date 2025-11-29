package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SlidingWindow.kt */
/* loaded from: classes.dex */
public final class SlidingWindowKt {
    @NotNull
    /* renamed from: a */
    public static final <T> Iterator<List<T>> m4137a(@NotNull Iterator<? extends T> iterator, int i, int i2, boolean z, boolean z2) {
        Intrinsics.m3923c(iterator, "iterator");
        return !iterator.hasNext() ? EmptyIterator.f40309a : SequencesKt__SequenceBuilderKt.m3776a(new SlidingWindowKt$windowedIterator$1(i, i2, iterator, z2, z, null));
    }
}
