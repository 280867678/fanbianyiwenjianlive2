package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class ReverseOrderComparator implements Comparator<Comparable<? super Object>> {
    @NotNull

    /* renamed from: a */
    public static final ReverseOrderComparator f40408a = new ReverseOrderComparator();

    /* renamed from: a */
    public int compare(@NotNull Comparable<Object> a, @NotNull Comparable<Object> b) {
        Intrinsics.m3923c(a, "a");
        Intrinsics.m3923c(b, "b");
        return b.compareTo(a);
    }

    @Override // java.util.Comparator
    @NotNull
    public final Comparator<Comparable<? super Object>> reversed() {
        return NaturalOrderComparator.f40407a;
    }
}
