package kotlin.sequences;

import kotlin.AbstractC19741t;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m10020e = {"<anonymous>", "", "R", "it", "", "invoke"})
/* loaded from: classes.dex */
final class SequencesKt___SequencesJvmKt$filterIsInstance$1 extends Lambda implements AbstractC19518b<Object, Boolean> {
    final /* synthetic */ Class $klass;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SequencesKt___SequencesJvmKt$filterIsInstance$1(Class cls) {
        super(1);
        this.$klass = cls;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, java.lang.Boolean] */
    @Override // kotlin.jvm.p509a.AbstractC19518b
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final Boolean invoke2(@AbstractC21187e Object obj) {
        return this.$klass.isInstance(obj);
    }
}
