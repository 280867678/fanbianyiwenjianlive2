package kotlin.comparisons;

import java.util.Comparator;
import org.jetbrains.annotations.NotNull;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class ReversedComparator<T> implements Comparator<T> {
    @NotNull

    /* renamed from: a */
    public final Comparator<T> f40409a;

    @Override // java.util.Comparator
    public int compare(T t, T t2) {
        return this.f40409a.compare(t2, t);
    }

    @Override // java.util.Comparator
    @NotNull
    public final Comparator<T> reversed() {
        return this.f40409a;
    }
}
