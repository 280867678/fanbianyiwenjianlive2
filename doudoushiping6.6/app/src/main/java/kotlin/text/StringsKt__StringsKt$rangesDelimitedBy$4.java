package kotlin.text;

import java.util.Collection;
import java.util.List;
import kotlin.AbstractC19741t;
import kotlin.C19159ao;
import kotlin.Pair;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0002\b\u0005"}, m10020e = {"<anonymous>", "Lkotlin/Pair;", "", "", "currentIndex", "invoke"})
/* loaded from: classes.dex */
public final class StringsKt__StringsKt$rangesDelimitedBy$4 extends Lambda implements AbstractC19529m<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>> {
    final /* synthetic */ List $delimitersList;
    final /* synthetic */ boolean $ignoreCase;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StringsKt__StringsKt$rangesDelimitedBy$4(List list, boolean z) {
        super(2);
        this.$delimitersList = list;
        this.$ignoreCase = z;
    }

    @Override // kotlin.jvm.p509a.AbstractC19529m
    public /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke(CharSequence charSequence, Integer num) {
        return invoke(charSequence, num.intValue());
    }

    @AbstractC21187e
    public final Pair<Integer, Integer> invoke(@AbstractC21186d CharSequence receiver, int i) {
        Pair b;
        C19563ae.m10736f(receiver, "$receiver");
        b = C19778x.m9661b(receiver, (Collection<String>) this.$delimitersList, i, this.$ignoreCase, false);
        if (b != null) {
            return C19159ao.m14466a(b.getFirst(), Integer.valueOf(((String) b.getSecond()).length()));
        }
        return null;
    }
}
