package kotlin.collections;

import android.support.p014f.C0460a;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.p494a.C19118a;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "K", "", "it", "invoke", "(Ljava/lang/Object;)I"})
/* loaded from: classes.dex */
public final class CollectionsKt__CollectionsKt$binarySearchBy$1 extends Lambda implements AbstractC19518b<T, Integer> {
    final /* synthetic */ Comparable $key;
    final /* synthetic */ AbstractC19518b $selector;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionsKt__CollectionsKt$binarySearchBy$1(AbstractC19518b bVar, Comparable comparable) {
        super(1);
        this.$selector = bVar;
        this.$key = comparable;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Integer, int] */
    @Override // kotlin.jvm.p509a.AbstractC19518b
    public final Integer invoke(T t) {
        return C19118a.m14587a((Comparable) this.$selector.invoke(t), this.$key);
    }
}
