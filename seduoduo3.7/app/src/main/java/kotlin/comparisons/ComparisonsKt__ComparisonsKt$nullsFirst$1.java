package kotlin.comparisons;

import java.util.Comparator;
import org.jetbrains.annotations.Nullable;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class ComparisonsKt__ComparisonsKt$nullsFirst$1<T> implements Comparator<T> {

    /* renamed from: a */
    public final /* synthetic */ Comparator f40396a;

    @Override // java.util.Comparator
    public final int compare(@Nullable T t, @Nullable T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t2 == null) {
            return 1;
        }
        return this.f40396a.compare(t, t2);
    }
}
