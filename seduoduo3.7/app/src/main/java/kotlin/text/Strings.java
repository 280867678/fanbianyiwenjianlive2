package kotlin.text;

import java.util.Iterator;
import kotlin.Tuples;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.text.DelimitedRangesSequence */
/* loaded from: classes.dex */
public final class Strings implements Sequence<IntRange> {

    /* renamed from: a */
    public final CharSequence f40913a;

    /* renamed from: b */
    public final int f40914b;

    /* renamed from: c */
    public final int f40915c;

    /* renamed from: d */
    public final Function2<CharSequence, Integer, Tuples<Integer, Integer>> f40916d;

    /* JADX WARN: Multi-variable type inference failed */
    public Strings(@NotNull CharSequence input, int i, int i2, @NotNull Function2<? super CharSequence, ? super Integer, Tuples<Integer, Integer>> getNextMatch) {
        Intrinsics.m3923c(input, "input");
        Intrinsics.m3923c(getNextMatch, "getNextMatch");
        this.f40913a = input;
        this.f40914b = i;
        this.f40915c = i2;
        this.f40916d = getNextMatch;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<IntRange> iterator() {
        return new DelimitedRangesSequence$iterator$1(this);
    }
}
