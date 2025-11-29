package kotlin.text;

import kotlin.ranges.Ranges;

/* compiled from: MatchResult.kt */
public interface MatchResult {
    Ranges getRange();

    MatchResult next();
}
