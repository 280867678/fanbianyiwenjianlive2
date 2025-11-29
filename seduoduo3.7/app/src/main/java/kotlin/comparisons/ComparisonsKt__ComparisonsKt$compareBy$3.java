package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class ComparisonsKt__ComparisonsKt$compareBy$3<T> implements Comparator<T> {

    /* renamed from: a */
    public final /* synthetic */ Comparator f40391a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f40392b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return this.f40391a.compare(this.f40392b.mo238a(t), this.f40392b.mo238a(t2));
    }
}
