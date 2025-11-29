package kotlin.sequences;

import android.support.p014f.C0460a;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19518b;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m10020e = {"<anonymous>", C0460a.f1912er, "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"})
/* loaded from: classes.dex */
final class SequencesKt___SequencesKt$onEach$1 extends Lambda implements AbstractC19518b<T, T> {
    final /* synthetic */ AbstractC19518b $action;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$onEach$1(AbstractC19518b bVar) {
        super(1);
        this.$action = bVar;
    }

    @Override // kotlin.jvm.p509a.AbstractC19518b
    public final T invoke(T t) {
        this.$action.invoke(t);
        return t;
    }
}
