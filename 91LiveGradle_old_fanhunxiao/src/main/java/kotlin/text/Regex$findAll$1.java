package kotlin.text;

import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;

/* access modifiers changed from: package-private */
/* compiled from: Regex.kt */
public final class Regex$findAll$1 extends Lambda implements Functions<MatchResult> {
    final /* synthetic */ CharSequence $input;
    final /* synthetic */ int $startIndex;
    final /* synthetic */ Regex this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    Regex$findAll$1(Regex regex, CharSequence charSequence, int i) {
        super(0);
        this.this$0 = regex;
        this.$input = charSequence;
        this.$startIndex = i;
    }

    @Override // kotlin.jvm.functions.Functions
    public final MatchResult invoke() {
        return this.this$0.find(this.$input, this.$startIndex);
    }
}
