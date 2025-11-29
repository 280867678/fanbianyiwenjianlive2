package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class NaturalOrderComparator implements Comparator<Comparable<? super Object>> {
    @NotNull

    /* renamed from: a */
    public static final NaturalOrderComparator f40407a = new NaturalOrderComparator();

    /* renamed from: a */
    public int compare(@NotNull Comparable<Object> a, @NotNull Comparable<Object> b) {
        Intrinsics.m3923c(a, "a");
        Intrinsics.m3923c(b, "b");
        return a.compareTo(b);
    }

    @Override // java.util.Comparator
    @NotNull
    public final Comparator<Comparable<? super Object>> reversed() {
        return ReverseOrderComparator.f40408a;
    }
}
