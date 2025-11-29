package kotlin.text;

import kotlin.AbstractC19741t;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.text.C19764l;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m10020e = {"<anonymous>", "Lkotlin/text/MatchGroup;", "it", "", "invoke"})
/* loaded from: classes.dex */
final class MatcherMatchResult$groups$1$iterator$1 extends Lambda implements AbstractC19518b<Integer, C19758h> {
    final /* synthetic */ C19764l.C19766b this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MatcherMatchResult$groups$1$iterator$1(C19764l.C19766b bVar) {
        super(1);
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.p509a.AbstractC19518b
    public /* synthetic */ C19758h invoke(Integer num) {
        return invoke(num.intValue());
    }

    @AbstractC21187e
    public final C19758h invoke(int i) {
        return this.this$0.mo9907a(i);
    }
}
