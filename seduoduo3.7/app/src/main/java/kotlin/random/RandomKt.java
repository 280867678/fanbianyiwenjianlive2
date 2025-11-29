package kotlin.random;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Random.kt */
/* loaded from: classes.dex */
public final class RandomKt {
    /* renamed from: a */
    public static final int m3859a(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: b */
    public static final int m3856b(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }

    /* renamed from: a */
    public static final void m3858a(int i, int i2) {
        if (!(i2 > i)) {
            throw new IllegalArgumentException(m3857a(Integer.valueOf(i), Integer.valueOf(i2)).toString());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final String m3857a(@NotNull Object from, @NotNull Object until) {
        Intrinsics.m3923c(from, "from");
        Intrinsics.m3923c(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }
}
