package kotlin.collections;

import kotlin.comparisons.Comparisons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: Collections.kt */
/* loaded from: classes.dex */
public final class CollectionsKt__CollectionsKt$binarySearchBy$1 extends Lambda implements Function1<T, Integer> {

    /* renamed from: b */
    public final /* synthetic */ Function1 f40305b;

    /* renamed from: c */
    public final /* synthetic */ Comparable f40306c;

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Type inference failed for: r2v3, types: [int, java.lang.Integer] */
    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public final Integer mo238a(T t) {
        return Comparisons.m4035a((Comparable) this.f40305b.mo238a(t), this.f40306c);
    }
}
