package kotlin.sequences;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.sequences.SequencesKt___SequencesKt */
/* loaded from: classes.dex */
public class _Sequences extends _SequencesJvm {
    @NotNull
    /* renamed from: a */
    public static final <T> Sequence<T> m3770a(@NotNull Sequence<? extends T> filter, @NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.m3923c(filter, "$this$filter");
        Intrinsics.m3923c(predicate, "predicate");
        return new FilteringSequence(filter, true, predicate);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> Sequence<T> m3768b(@NotNull Sequence<? extends T> filterNot, @NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.m3923c(filterNot, "$this$filterNot");
        Intrinsics.m3923c(predicate, "predicate");
        return new FilteringSequence(filterNot, false, predicate);
    }

    /* renamed from: c */
    public static final <T> T m3767c(@NotNull Sequence<? extends T> last) {
        Intrinsics.m3923c(last, "$this$last");
        Iterator<? extends T> it = last.iterator();
        if (it.hasNext()) {
            T next = it.next();
            while (it.hasNext()) {
                next = it.next();
            }
            return next;
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    @NotNull
    /* renamed from: d */
    public static final <T> HashSet<T> m3765d(@NotNull Sequence<? extends T> toHashSet) {
        Intrinsics.m3923c(toHashSet, "$this$toHashSet");
        HashSet<T> hashSet = new HashSet<>();
        m3771a(toHashSet, hashSet);
        return hashSet;
    }

    @NotNull
    /* renamed from: e */
    public static final <T> List<T> m3764e(@NotNull Sequence<? extends T> toMutableList) {
        Intrinsics.m3923c(toMutableList, "$this$toMutableList");
        ArrayList arrayList = new ArrayList();
        m3771a(toMutableList, arrayList);
        return arrayList;
    }

    @NotNull
    /* renamed from: a */
    public static final <T, C extends Collection<? super T>> C m3771a(@NotNull Sequence<? extends T> toCollection, @NotNull C destination) {
        Intrinsics.m3923c(toCollection, "$this$toCollection");
        Intrinsics.m3923c(destination, "destination");
        for (T t : toCollection) {
            destination.add(t);
        }
        return destination;
    }

    /* renamed from: b */
    public static final <T> int m3769b(@NotNull Sequence<? extends T> count) {
        Intrinsics.m3923c(count, "$this$count");
        Iterator<? extends T> it = count.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                CollectionsKt__CollectionsKt.m4209b();
                throw null;
            }
        }
        return i;
    }

    @NotNull
    /* renamed from: a */
    public static final <T> Iterable<T> m3772a(@NotNull Sequence<? extends T> asIterable) {
        Intrinsics.m3923c(asIterable, "$this$asIterable");
        return new SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1(asIterable);
    }

    @NotNull
    /* renamed from: c */
    public static final <T, R> Sequence<R> m3766c(@NotNull Sequence<? extends T> map, @NotNull Function1<? super T, ? extends R> transform) {
        Intrinsics.m3923c(map, "$this$map");
        Intrinsics.m3923c(transform, "transform");
        return new TransformingSequence(map, transform);
    }
}
