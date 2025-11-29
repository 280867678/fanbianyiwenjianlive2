package kotlin.ranges;

import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.ranges.RangesKt___RangesKt */
/* loaded from: classes.dex */
public class _Ranges extends RangesKt__RangesKt {
    /* renamed from: a */
    public static final int m3845a(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    /* renamed from: a */
    public static final int m3844a(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    /* renamed from: b */
    public static final int m3843b(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    @NotNull
    /* renamed from: c */
    public static final IntProgression m3842c(int i, int i2) {
        return IntProgression.f40637a.m3848a(i, i2, -1);
    }

    @NotNull
    /* renamed from: d */
    public static final IntRange m3841d(int i, int i2) {
        if (i2 <= Integer.MIN_VALUE) {
            return IntRange.f40646f.m3846a();
        }
        return new IntRange(i, i2 - 1);
    }
}
