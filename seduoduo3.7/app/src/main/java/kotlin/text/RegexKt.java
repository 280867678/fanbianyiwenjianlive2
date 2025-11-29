package kotlin.text;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.ranges.IntRange;
import kotlin.ranges._Ranges;

/* compiled from: Regex.kt */
/* loaded from: classes.dex */
public final class RegexKt {
    /* renamed from: b */
    public static final MatchResult m3718b(Matcher matcher, int i, CharSequence charSequence) {
        if (!matcher.find(i)) {
            return null;
        }
        return new MatcherMatchResult(matcher, charSequence);
    }

    /* renamed from: b */
    public static final IntRange m3719b(MatchResult matchResult, int i) {
        return _Ranges.m3841d(matchResult.start(i), matchResult.end(i));
    }
}
