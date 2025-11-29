package kotlin.sequences;

import android.support.p014f.C0460a;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u0001H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "", "it", "invoke", "(Ljava/lang/Object;)Z"})
/* loaded from: classes.dex */
final class SequencesKt___SequencesKt$filterNotNull$1 extends Lambda implements AbstractC19518b<T, Boolean> {
    public static final SequencesKt___SequencesKt$filterNotNull$1 INSTANCE = new SequencesKt___SequencesKt$filterNotNull$1();

    SequencesKt___SequencesKt$filterNotNull$1() {
        super(1);
    }

    @Override // kotlin.jvm.p509a.AbstractC19518b
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final Boolean invoke2(@AbstractC21187e T t) {
        return t == 0 ? 1 : null;
    }
}
