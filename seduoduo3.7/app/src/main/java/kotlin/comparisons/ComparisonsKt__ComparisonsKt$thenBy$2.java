package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class ComparisonsKt__ComparisonsKt$thenBy$2<T> implements Comparator<T> {
    public final /* synthetic */ Comparator $this_thenBy;

    /* renamed from: a */
    public final /* synthetic */ Comparator f40400a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f40401b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int compare = this.$this_thenBy.compare(t, t2);
        return compare != 0 ? compare : this.f40400a.compare(this.f40401b.mo238a(t), this.f40401b.mo238a(t2));
    }
}
