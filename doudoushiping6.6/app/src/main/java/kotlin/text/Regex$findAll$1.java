package kotlin.text;

import kotlin.AbstractC19741t;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19517a;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m10020e = {"<anonymous>", "Lkotlin/text/MatchResult;", "invoke"})
/* loaded from: classes.dex */
public final class Regex$findAll$1 extends Lambda implements AbstractC19517a<AbstractC19761k> {
    final /* synthetic */ CharSequence $input;
    final /* synthetic */ int $startIndex;
    final /* synthetic */ Regex this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Regex$findAll$1(Regex regex, CharSequence charSequence, int i) {
        super(0);
        this.this$0 = regex;
        this.$input = charSequence;
        this.$startIndex = i;
    }

    @Override // kotlin.jvm.p509a.AbstractC19517a
    @AbstractC21187e
    public final AbstractC19761k invoke() {
        return this.this$0.find(this.$input, this.$startIndex);
    }
}
