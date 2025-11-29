package kotlin.text;

import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import p509g.Tuples;
import p509g.p514i.p515a.AbstractC6238c;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: Strings.kt */
/* loaded from: classes2.dex */
public final class StringsKt__StringsKt$rangesDelimitedBy$4 extends Lambda implements AbstractC6238c<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>> {
    public final /* synthetic */ List $delimitersList;
    public final /* synthetic */ boolean $ignoreCase;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringsKt__StringsKt$rangesDelimitedBy$4(List list, boolean z) {
        super(2);
        this.$delimitersList = list;
        this.$ignoreCase = z;
    }

    @Override // p509g.p514i.p515a.AbstractC6238c
    public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke(CharSequence charSequence, Integer num) {
        return invoke(charSequence, num.intValue());
    }

    public final Pair<Integer, Integer> invoke(CharSequence charSequence, int i) {
        Pair b;
        Intrinsics.m373b(charSequence, "$receiver");
        b = StringsKt__StringsKt.m62b(charSequence, (Collection<String>) this.$delimitersList, i, this.$ignoreCase, false);
        if (b != null) {
            return Tuples.m438a(b.getFirst(), Integer.valueOf(((String) b.getSecond()).length()));
        }
        return null;
    }
}
