package kotlin;

import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001ø\u0001\u0000¢\u0006\u0002\u0010\u0004\u001a\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003H\u0001ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0001\u001a\"\u0010\f\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\"\u0010\u000f\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\tH\u0001\u001a\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0013H\u0001\u001a\"\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\"\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0013H\u0001\u001a\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0013H\u0000\u001a\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\tH\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"doubleToUInt", "Lkotlin/UInt;", "v", "", "(D)I", "doubleToULong", "Lkotlin/ULong;", "(D)J", "uintCompare", "", "v1", "v2", "uintDivide", "uintDivide-J1ME1BU", "(II)I", "uintRemainder", "uintRemainder-J1ME1BU", "uintToDouble", "ulongCompare", "", "ulongDivide", "ulongDivide-eb3DHEI", "(JJ)J", "ulongRemainder", "ulongRemainder-eb3DHEI", "ulongToDouble", "ulongToString", "", "base", "kotlin-stdlib"}, k = 2, mv = {1, 4, 0})
@JvmName(name = "UnsignedKt")
public final class UnsignedKt {
    @PublishedApi
    public static final int ulongCompare(long j, long j2) {
        return ((j ^ Long.MIN_VALUE) > (j2 ^ Long.MIN_VALUE) ? 1 : ((j ^ Long.MIN_VALUE) == (j2 ^ Long.MIN_VALUE) ? 0 : -1));
    }

    @PublishedApi
    public static final int uintCompare(int i, int i2) {
        return Intrinsics.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE);
    }

    @PublishedApi
    public static final int uintDivide-J1ME1BU(int i, int i2) {
        return UInt.constructor-impl((int) ((((long) i) & BodyPartID.bodyIdMax) / (((long) i2) & -1)));
    }

    @PublishedApi
    public static final int uintRemainder-J1ME1BU(int i, int i2) {
        return UInt.constructor-impl((int) ((((long) i) & BodyPartID.bodyIdMax) % (((long) i2) & -1)));
    }

    @PublishedApi
    public static final long ulongDivide-eb3DHEI(long j, long j2) {
        if (j2 < 0) {
            return ulongCompare(j, j2) < null ? ULong.constructor-impl(0) : ULong.constructor-impl(1);
        } else if (j >= 0) {
            return ULong.constructor-impl(j / j2);
        } else {
            int i = 1;
            long j3 = ((j >>> 1) / j2) << 1;
            if (ulongCompare(ULong.constructor-impl(j - (j3 * j2)), ULong.constructor-impl(j2)) < null) {
                i = 0;
            }
            return ULong.constructor-impl(j3 + ((long) i));
        }
    }

    @PublishedApi
    public static final long ulongRemainder-eb3DHEI(long j, long j2) {
        if (j2 < 0) {
            if (ulongCompare(j, j2) >= 0) {
                j = ULong.constructor-impl(j - j2);
            }
            return j;
        } else if (j >= 0) {
            return ULong.constructor-impl(j % j2);
        } else {
            j -= (((j >>> 1) / j2) << 1) * j2;
            if (ulongCompare(ULong.constructor-impl(j), ULong.constructor-impl(j2)) < 0) {
                j2 = 0;
            }
            return ULong.constructor-impl(j - j2);
        }
    }

    @PublishedApi
    public static final int doubleToUInt(double d) {
        if (!Double.isNaN(d)) {
            if (d > uintToDouble(0)) {
                if (d >= uintToDouble(-1)) {
                    return -1;
                }
                double d2 = (double) 2147483647;
                if (d <= d2) {
                    return UInt.constructor-impl((int) d);
                }
                Double.isNaN(d2);
                return UInt.constructor-impl(UInt.constructor-impl((int) (d - d2)) + UInt.constructor-impl(Integer.MAX_VALUE));
            }
        }
        return 0;
    }

    @PublishedApi
    public static final long doubleToULong(double d) {
        if (!Double.isNaN(d)) {
            if (d > ulongToDouble(0)) {
                if (d >= ulongToDouble(-1)) {
                    return -1;
                }
                if (d < ((double) Long.MAX_VALUE)) {
                    return ULong.constructor-impl((long) d);
                }
                return ULong.constructor-impl(ULong.constructor-impl((long) (d - 9.223372036854776E18d)) - Long.MIN_VALUE);
            }
        }
        return 0;
    }

    @PublishedApi
    public static final double uintToDouble(int i) {
        double d = (double) (Integer.MAX_VALUE & i);
        double d2 = (double) ((i >>> 31) << 30);
        double d3 = (double) 2;
        Double.isNaN(d2);
        Double.isNaN(d3);
        d2 *= d3;
        Double.isNaN(d);
        return d + d2;
    }

    @PublishedApi
    public static final double ulongToDouble(long j) {
        double d = (double) (j >>> 11);
        double d2 = (double) 2048;
        Double.isNaN(d);
        Double.isNaN(d2);
        d *= d2;
        j = (double) (j & 2047);
        Double.isNaN(j);
        return d + j;
    }

    @NotNull
    public static final String ulongToString(long j) {
        return ulongToString(j, 10);
    }

    @NotNull
    public static final String ulongToString(long j, int i) {
        String str = "java.lang.Long.toString(this, checkRadix(radix))";
        if (j >= 0) {
            j = Long.toString(j, CharsKt__CharJVMKt.checkRadix(i));
            Intrinsics.checkNotNullExpressionValue(j, str);
            return j;
        }
        long j2 = (long) i;
        long j3 = ((j >>> 1) / j2) << 1;
        j -= j3 * j2;
        if (j >= j2) {
            j -= j2;
            j3++;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String l = Long.toString(j3, CharsKt__CharJVMKt.checkRadix(i));
        Intrinsics.checkNotNullExpressionValue(l, str);
        stringBuilder.append(l);
        j = Long.toString(j, CharsKt__CharJVMKt.checkRadix(i));
        Intrinsics.checkNotNullExpressionValue(j, str);
        stringBuilder.append(j);
        return stringBuilder.toString();
    }
}
