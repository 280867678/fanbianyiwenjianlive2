package kotlin.text;

import com.one.cucumber.constants.C8903d;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0018\n\u0000\n\u0002\u0010\f\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u0010\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006*\u00020\u0002¨\u0006\u0007"}, m10020e = {"elementAt", "", "", C8903d.f28972f, "", "toSortedSet", "Ljava/util/SortedSet;", "kotlin-stdlib"}, m10019f = "kotlin/text/StringsKt", m10017h = 1)
/* renamed from: kotlin.text.y */
/* loaded from: classes.dex */
class C19780y extends C19778x {
    @AbstractC19477f
    /* renamed from: c */
    private static final char m9578c(@AbstractC21186d CharSequence charSequence, int i) {
        return charSequence.charAt(i);
    }

    @AbstractC21186d
    /* renamed from: j */
    public static final SortedSet<Character> m9577j(@AbstractC21186d CharSequence toSortedSet) {
        C19563ae.m10736f(toSortedSet, "$this$toSortedSet");
        return (SortedSet) C19769o.m9548a(toSortedSet, new TreeSet());
    }
}
