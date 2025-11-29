package kotlin.collections;

import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19587i;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19517a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m10020e = {"<anonymous>", "Lkotlin/collections/BooleanIterator;", "invoke"})
/* loaded from: classes.dex */
final class ArraysKt___ArraysKt$withIndex$8 extends Lambda implements AbstractC19517a<AbstractC19306r> {
    final /* synthetic */ boolean[] $this_withIndex;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArraysKt___ArraysKt$withIndex$8(boolean[] zArr) {
        super(0);
        this.$this_withIndex = zArr;
    }

    @Override // kotlin.jvm.p509a.AbstractC19517a
    @AbstractC21186d
    public final AbstractC19306r invoke() {
        return C19587i.m10600a(this.$this_withIndex);
    }
}
