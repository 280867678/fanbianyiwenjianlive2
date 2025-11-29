package kotlin.comparisons;

import java.util.Comparator;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class ComparisonsKt__ComparisonsKt$thenDescending$1<T> implements Comparator<T> {
    public final /* synthetic */ Comparator $this_thenDescending;

    /* renamed from: a */
    public final /* synthetic */ Comparator f40406a;

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int compare = this.$this_thenDescending.compare(t, t2);
        return compare != 0 ? compare : this.f40406a.compare(t2, t);
    }
}
