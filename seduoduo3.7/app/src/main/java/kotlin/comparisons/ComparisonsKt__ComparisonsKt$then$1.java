package kotlin.comparisons;

import java.util.Comparator;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class ComparisonsKt__ComparisonsKt$then$1<T> implements Comparator<T> {
    public final /* synthetic */ Comparator $this_then;

    /* renamed from: a */
    public final /* synthetic */ Comparator f40398a;

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int compare = this.$this_then.compare(t, t2);
        return compare != 0 ? compare : this.f40398a.compare(t, t2);
    }
}
