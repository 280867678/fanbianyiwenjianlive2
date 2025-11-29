package kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharJVM;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.UnsignedKt */
/* loaded from: classes.dex */
public final class UnsignedUtils {
    @PublishedApi
    /* renamed from: a */
    public static final int m4323a(int i, int i2) {
        return Intrinsics.m3936a(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE);
    }

    @PublishedApi
    /* renamed from: a */
    public static final int m4320a(long j, long j2) {
        return ((j ^ Long.MIN_VALUE) > (j2 ^ Long.MIN_VALUE) ? 1 : ((j ^ Long.MIN_VALUE) == (j2 ^ Long.MIN_VALUE) ? 0 : -1));
    }

    @PublishedApi
    /* renamed from: b */
    public static final int m4319b(int i, int i2) {
        int i3 = (int) ((i & 4294967295L) % (i2 & 4294967295L));
        UInt.m4379c(i3);
        return i3;
    }

    @NotNull
    /* renamed from: a */
    public static final String m4322a(long j) {
        return m4321a(j, 10);
    }

    @PublishedApi
    /* renamed from: b */
    public static final long m4318b(long j, long j2) {
        if (j2 < 0) {
            if (m4320a(j, j2) < 0) {
                return j;
            }
            long j3 = j - j2;
            ULong.m4359c(j3);
            return j3;
        } else if (j >= 0) {
            long j4 = j % j2;
            ULong.m4359c(j4);
            return j4;
        } else {
            long j5 = j - ((((j >>> 1) / j2) << 1) * j2);
            ULong.m4359c(j5);
            ULong.m4359c(j2);
            if (m4320a(j5, j2) < 0) {
                j2 = 0;
            }
            long j6 = j5 - j2;
            ULong.m4359c(j6);
            return j6;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final String m4321a(long j, int i) {
        if (j >= 0) {
            CharJVM.m3739a(i);
            String l = Long.toString(j, i);
            Intrinsics.m3926b(l, "java.lang.Long.toString(this, checkRadix(radix))");
            return l;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = new StringBuilder();
        CharJVM.m3739a(i);
        String l2 = Long.toString(j3, i);
        Intrinsics.m3926b(l2, "java.lang.Long.toString(this, checkRadix(radix))");
        sb.append(l2);
        CharJVM.m3739a(i);
        String l3 = Long.toString(j4, i);
        Intrinsics.m3926b(l3, "java.lang.Long.toString(this, checkRadix(radix))");
        sb.append(l3);
        return sb.toString();
    }
}
