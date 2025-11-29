package kotlin.sequences;

import android.support.p014f.C0460a;
import kotlin.AbstractC19741t;
import kotlin.collections.C19217am;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "it", "Lkotlin/collections/IndexedValue;", "invoke"})
/* loaded from: classes.dex */
final class SequencesKt___SequencesKt$filterIndexed$1 extends Lambda implements AbstractC19518b<C19217am<? extends T>, Boolean> {
    final /* synthetic */ AbstractC19529m $predicate;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$filterIndexed$1(AbstractC19529m mVar) {
        super(1);
        this.$predicate = mVar;
    }

    @Override // kotlin.jvm.p509a.AbstractC19518b
    public /* synthetic */ Boolean invoke(Object obj) {
        return Boolean.valueOf(invoke((C19217am) obj));
    }

    public final boolean invoke(@AbstractC21186d C19217am<? extends T> it2) {
        C19563ae.m10736f(it2, "it");
        return ((Boolean) this.$predicate.invoke(Integer.valueOf(it2.m13794a()), it2.m13791b())).booleanValue();
    }
}
