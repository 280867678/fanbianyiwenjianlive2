package kotlin.internal;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UnsignedUtils;

@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a*\u0010\u0000\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0006\u001a*\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m3936d2 = {"differenceModulo", "Lkotlin/UInt;", "a", "b", "c", "differenceModulo-WZ9TVnA", "(III)I", "Lkotlin/ULong;", "differenceModulo-sambcqE", "(JJJ)J", "getProgressionLastElement", TtmlNode.f17432L, TtmlNode.f17433M, "step", "", "getProgressionLastElement-Nkh28Cs", "", "getProgressionLastElement-7ftBX0g", "kotlin-stdlib"}, m3935k = 2, m3934mv = {1, 1, 15})
/* renamed from: kotlin.internal.UProgressionUtilKt */
/* loaded from: classes2.dex */
public final class UProgressionUtil {
    /* renamed from: differenceModulo-WZ9TVnA  reason: not valid java name */
    private static final int m39867differenceModuloWZ9TVnA(int i, int i2, int i3) {
        int i4 = UnsignedUtils.m39320uintRemainderJ1ME1BU(i, i3);
        int i5 = UnsignedUtils.m39320uintRemainderJ1ME1BU(i2, i3);
        return UInt.m39093constructorimpl(UnsignedUtils.uintCompare(i4, i5) >= 0 ? i4 - i5 : UInt.m39093constructorimpl(i4 - i5) + i3);
    }

    /* renamed from: differenceModulo-sambcqE  reason: not valid java name */
    private static final long m39868differenceModulosambcqE(long j, long j2, long j3) {
        long j4 = UnsignedUtils.m39322ulongRemaindereb3DHEI(j, j3);
        long j5 = UnsignedUtils.m39322ulongRemaindereb3DHEI(j2, j3);
        return ULong.m39162constructorimpl(UnsignedUtils.ulongCompare(j4, j5) >= 0 ? j4 - j5 : ULong.m39162constructorimpl(j4 - j5) + j3);
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    /* renamed from: getProgressionLastElement-Nkh28Cs  reason: not valid java name */
    public static final int m39870getProgressionLastElementNkh28Cs(int i, int i2, int i3) {
        if (i3 > 0) {
            return UnsignedUtils.uintCompare(i, i2) >= 0 ? i2 : UInt.m39093constructorimpl(i2 - m39867differenceModuloWZ9TVnA(i2, i, UInt.m39093constructorimpl(i3)));
        }
        if (i3 < 0) {
            return UnsignedUtils.uintCompare(i, i2) <= 0 ? i2 : UInt.m39093constructorimpl(i2 + m39867differenceModuloWZ9TVnA(i, i2, UInt.m39093constructorimpl(-i3)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    /* renamed from: getProgressionLastElement-7ftBX0g  reason: not valid java name */
    public static final long m39869getProgressionLastElement7ftBX0g(long j, long j2, long j3) {
        int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if (i > 0) {
            return UnsignedUtils.ulongCompare(j, j2) >= 0 ? j2 : ULong.m39162constructorimpl(j2 - m39868differenceModulosambcqE(j2, j, ULong.m39162constructorimpl(j3)));
        }
        if (i < 0) {
            return UnsignedUtils.ulongCompare(j, j2) <= 0 ? j2 : ULong.m39162constructorimpl(j2 + m39868differenceModulosambcqE(j, j2, ULong.m39162constructorimpl(-j3)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }
}
