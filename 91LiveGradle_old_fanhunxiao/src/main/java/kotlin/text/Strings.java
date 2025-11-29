package kotlin.text;

import java.util.Iterator;
import kotlin.Tuples;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.Ranges;
import kotlin.sequences.Sequence;

/* access modifiers changed from: package-private */
/* renamed from: kotlin.text.DelimitedRangesSequence */
public final class Strings implements Sequence<Ranges> {
    private final Function2<CharSequence, Integer, Tuples<Integer, Integer>> getNextMatch;
    private final CharSequence input;
    private final int limit;
    private final int startIndex;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.CharSequence, ? super java.lang.Integer, kotlin.Pair<java.lang.Integer, java.lang.Integer>> */
    /* JADX WARN: Multi-variable type inference failed */
    public Strings(CharSequence charSequence, int i, int i2, Function2<? super CharSequence, ? super Integer, Tuples<Integer, Integer>> function2) {
        Intrinsics.checkParameterIsNotNull(charSequence, "input");
        Intrinsics.checkParameterIsNotNull(function2, "getNextMatch");
        this.input = charSequence;
        this.startIndex = i;
        this.limit = i2;
        this.getNextMatch = function2;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<Ranges> iterator() {
        return new DelimitedRangesSequence$iterator$1(this);
    }
}
