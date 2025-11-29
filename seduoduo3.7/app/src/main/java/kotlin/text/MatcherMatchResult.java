package kotlin.text;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Regex.kt */
/* loaded from: classes.dex */
public final class MatcherMatchResult implements MatchResult {
    @NotNull

    /* renamed from: a */
    public final MatchGroupCollection f40924a = new MatcherMatchResult$groups$1(this);

    /* renamed from: b */
    public final Matcher f40925b;

    /* renamed from: c */
    public final CharSequence f40926c;

    public MatcherMatchResult(@NotNull Matcher matcher, @NotNull CharSequence input) {
        Intrinsics.m3923c(matcher, "matcher");
        Intrinsics.m3923c(input, "input");
        this.f40925b = matcher;
        this.f40926c = input;
    }

    @Override // kotlin.text.MatchResult
    @Nullable
    public MatchResult next() {
        MatchResult b;
        int end = m3732a().end() + (m3732a().end() == m3732a().start() ? 1 : 0);
        if (end > this.f40926c.length()) {
            return null;
        }
        Matcher matcher = this.f40925b.pattern().matcher(this.f40926c);
        Intrinsics.m3926b(matcher, "matcher.pattern().matcher(input)");
        b = RegexKt.m3718b(matcher, end, this.f40926c);
        return b;
    }

    /* renamed from: a */
    public final MatchResult m3732a() {
        return this.f40925b;
    }
}
