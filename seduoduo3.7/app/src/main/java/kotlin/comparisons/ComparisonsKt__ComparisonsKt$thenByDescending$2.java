package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class ComparisonsKt__ComparisonsKt$thenByDescending$2<T> implements Comparator<T> {
    public final /* synthetic */ Comparator $this_thenByDescending;

    /* renamed from: a */
    public final /* synthetic */ Comparator f40403a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f40404b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int compare = this.$this_thenByDescending.compare(t, t2);
        return compare != 0 ? compare : this.f40403a.compare(this.f40404b.mo238a(t2), this.f40404b.mo238a(t));
    }
}
