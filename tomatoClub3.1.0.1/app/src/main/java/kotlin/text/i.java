package kotlin.text;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* compiled from: Regex.kt */
/* loaded from: classes2.dex */
public final class i {
    /* JADX INFO: Access modifiers changed from: private */
    public static final h b(Matcher matcher, int i, CharSequence charSequence) {
        if (!matcher.find(i)) {
            return null;
        }
        return new MatcherMatchResult(matcher, charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h b(Matcher matcher, CharSequence charSequence) {
        if (!matcher.matches()) {
            return null;
        }
        return new MatcherMatchResult(matcher, charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gu b(MatchResult matchResult) {
        gu d;
        d = ku.d(matchResult.start(), matchResult.end());
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gu b(MatchResult matchResult, int i) {
        gu d;
        d = ku.d(matchResult.start(i), matchResult.end(i));
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(Iterable<? extends d> iterable) {
        int i = 0;
        for (d dVar : iterable) {
            i |= dVar.getValue();
        }
        return i;
    }
}
