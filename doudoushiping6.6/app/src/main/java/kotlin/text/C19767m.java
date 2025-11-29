package kotlin.text;

import android.support.p014f.C0460a;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.AbstractC19741t;
import kotlin.collections.C19309u;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.p505i.C19448k;
import kotlin.p505i.C19455o;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000>\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0000\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0014\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0082\b\u001a\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a\u0016\u0010\r\u001a\u0004\u0018\u00010\b*\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0010H\u0002\u001a\u0014\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0006H\u0002\u001a\u0012\u0010\u0012\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00030\u0013H\u0002¨\u0006\u0014"}, m10020e = {"fromInt", "", C0460a.f1912er, "Lkotlin/text/FlagEnum;", "", "value", "", "findNext", "Lkotlin/text/MatchResult;", "Ljava/util/regex/Matcher;", "from", "input", "", "matchEntire", "range", "Lkotlin/ranges/IntRange;", "Ljava/util/regex/MatchResult;", "groupIndex", "toInt", "", "kotlin-stdlib"})
/* renamed from: kotlin.text.m */
/* loaded from: classes.dex */
public final class C19767m {
    /* renamed from: b */
    public static final /* synthetic */ <T extends Enum<T> & AbstractC19757g> Set<T> m9898b(int i) {
        C19563ae.m10766a(4, C0460a.f1912er);
        EnumSet allOf = EnumSet.allOf(Enum.class);
        C19309u.m14039b((Iterable) allOf, (AbstractC19518b) new RegexKt$fromInt$$inlined$apply$lambda$1(i));
        Set<T> unmodifiableSet = Collections.unmodifiableSet(allOf);
        C19563ae.m10749b(unmodifiableSet, "Collections.unmodifiable…mask == it.value }\n    })");
        return unmodifiableSet;
    }

    /* renamed from: b */
    public static final AbstractC19761k m9894b(@AbstractC21186d Matcher matcher, int i, CharSequence charSequence) {
        if (!matcher.find(i)) {
            return null;
        }
        return new C19764l(matcher, charSequence);
    }

    /* renamed from: b */
    public static final AbstractC19761k m9893b(@AbstractC21186d Matcher matcher, CharSequence charSequence) {
        if (!matcher.matches()) {
            return null;
        }
        return new C19764l(matcher, charSequence);
    }

    /* renamed from: b */
    public static final C19448k m9896b(@AbstractC21186d MatchResult matchResult) {
        return C19455o.m11107b(matchResult.start(), matchResult.end());
    }

    /* renamed from: b */
    public static final C19448k m9895b(@AbstractC21186d MatchResult matchResult, int i) {
        return C19455o.m11107b(matchResult.start(i), matchResult.end(i));
    }

    /* renamed from: b */
    public static final int m9897b(@AbstractC21186d Iterable<? extends AbstractC19757g> iterable) {
        int i = 0;
        for (AbstractC19757g gVar : iterable) {
            i |= gVar.getValue();
        }
        return i;
    }
}
