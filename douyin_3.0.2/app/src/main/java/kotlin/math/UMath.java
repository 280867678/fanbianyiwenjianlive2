package kotlin.math;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.Unsigned;
import kotlin.comparisons._UComparisons;
import kotlin.internal.InlineOnly;

@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0000\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0087\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0005\u001a#\u0010\t\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m3936d2 = {"max", "Lkotlin/UInt;", "a", "b", "max-J1ME1BU", "(II)I", "Lkotlin/ULong;", "max-eb3DHEI", "(JJ)J", "min", "min-J1ME1BU", "min-eb3DHEI", "kotlin-stdlib"}, m3935k = 2, m3934mv = {1, 1, 15})
/* renamed from: kotlin.math.UMathKt */
/* loaded from: classes2.dex */
public final class UMath {
    @SinceKotlin(version = "1.3")
    @Unsigned
    @InlineOnly
    /* renamed from: min-J1ME1BU  reason: not valid java name */
    private static final int m39873minJ1ME1BU(int i, int i2) {
        return _UComparisons.m39860minOfJ1ME1BU(i, i2);
    }

    @SinceKotlin(version = "1.3")
    @Unsigned
    @InlineOnly
    /* renamed from: min-eb3DHEI  reason: not valid java name */
    private static final long m39874mineb3DHEI(long j, long j2) {
        return _UComparisons.m39865minOfeb3DHEI(j, j2);
    }

    @SinceKotlin(version = "1.3")
    @Unsigned
    @InlineOnly
    /* renamed from: max-J1ME1BU  reason: not valid java name */
    private static final int m39871maxJ1ME1BU(int i, int i2) {
        return _UComparisons.m39852maxOfJ1ME1BU(i, i2);
    }

    @SinceKotlin(version = "1.3")
    @Unsigned
    @InlineOnly
    /* renamed from: max-eb3DHEI  reason: not valid java name */
    private static final long m39872maxeb3DHEI(long j, long j2) {
        return _UComparisons.m39857maxOfeb3DHEI(j, j2);
    }
}
