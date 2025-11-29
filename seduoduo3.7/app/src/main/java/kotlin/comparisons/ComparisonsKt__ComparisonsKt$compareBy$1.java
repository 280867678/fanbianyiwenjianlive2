package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class ComparisonsKt__ComparisonsKt$compareBy$1<T> implements Comparator<T> {

    /* renamed from: a */
    public final /* synthetic */ Function1[] f40389a;

    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        int b;
        b = Comparisons.m4033b(t, t2, this.f40389a);
        return b;
    }
}
