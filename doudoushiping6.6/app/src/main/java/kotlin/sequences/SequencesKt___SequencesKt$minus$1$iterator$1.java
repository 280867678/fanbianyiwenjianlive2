package kotlin.sequences;

import android.support.p014f.C0460a;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.sequences.C19722u;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "it", "invoke", "(Ljava/lang/Object;)Z"})
/* loaded from: classes.dex */
final class SequencesKt___SequencesKt$minus$1$iterator$1 extends Lambda implements AbstractC19518b<T, Boolean> {
    final /* synthetic */ Ref.BooleanRef $removed;
    final /* synthetic */ C19722u.C19725c this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesKt$minus$1$iterator$1(C19722u.C19725c cVar, Ref.BooleanRef booleanRef) {
        super(1);
        this.this$0 = cVar;
        this.$removed = booleanRef;
    }

    @Override // kotlin.jvm.p509a.AbstractC19518b
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final Boolean invoke2(T t) {
        if (this.$removed.element || !C19563ae.m10758a(t, this.this$0.f60292b)) {
            return 1;
        }
        this.$removed.element = true;
        return null;
    }
}
