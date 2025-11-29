package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class ComparisonsKt__ComparisonsKt$thenComparator$1<T> implements Comparator<T> {
    public final /* synthetic */ Comparator $this_thenComparator;

    /* renamed from: a */
    public final /* synthetic */ Function2 f40405a;

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int compare = this.$this_thenComparator.compare(t, t2);
        return compare != 0 ? compare : ((Number) this.f40405a.mo3665b(t, t2)).intValue();
    }
}
