package kotlin.collections;

import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19587i;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19517a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m10020e = {"<anonymous>", "Lkotlin/collections/LongIterator;", "invoke"})
/* loaded from: classes.dex */
final class ArraysKt___ArraysKt$withIndex$5 extends Lambda implements AbstractC19517a<AbstractC19221aq> {
    final /* synthetic */ long[] $this_withIndex;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArraysKt___ArraysKt$withIndex$5(long[] jArr) {
        super(0);
        this.$this_withIndex = jArr;
    }

    @Override // kotlin.jvm.p509a.AbstractC19517a
    @AbstractC21186d
    public final AbstractC19221aq invoke() {
        return C19587i.m10602a(this.$this_withIndex);
    }
}
