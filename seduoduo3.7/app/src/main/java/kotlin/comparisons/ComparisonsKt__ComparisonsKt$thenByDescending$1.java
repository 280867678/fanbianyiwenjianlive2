package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class ComparisonsKt__ComparisonsKt$thenByDescending$1<T> implements Comparator<T> {
    public final /* synthetic */ Comparator $this_thenByDescending;

    /* renamed from: a */
    public final /* synthetic */ Function1 f40402a;

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int compare = this.$this_thenByDescending.compare(t, t2);
        return compare != 0 ? compare : Comparisons.m4035a((Comparable) this.f40402a.mo238a(t2), (Comparable) this.f40402a.mo238a(t));
    }
}
