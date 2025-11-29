package kotlin.text;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Regex.kt */
/* loaded from: classes.dex */
public final class MatchGroup {
    @NotNull

    /* renamed from: a */
    public final String f40922a;
    @NotNull

    /* renamed from: b */
    public final IntRange f40923b;

    public MatchGroup(@NotNull String value, @NotNull IntRange range) {
        Intrinsics.m3923c(value, "value");
        Intrinsics.m3923c(range, "range");
        this.f40922a = value;
        this.f40923b = range;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchGroup)) {
            return false;
        }
        MatchGroup matchGroup = (MatchGroup) obj;
        return Intrinsics.m3933a((Object) this.f40922a, (Object) matchGroup.f40922a) && Intrinsics.m3933a(this.f40923b, matchGroup.f40923b);
    }

    public int hashCode() {
        String str = this.f40922a;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        IntRange intRange = this.f40923b;
        if (intRange != null) {
            i = intRange.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        return "MatchGroup(value=" + this.f40922a + ", range=" + this.f40923b + ")";
    }
}
