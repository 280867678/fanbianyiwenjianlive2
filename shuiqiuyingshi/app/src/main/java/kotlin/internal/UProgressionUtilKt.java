package kotlin.internal;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.kuaishou.weapon.p0.C0171;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UnsignedKt;

/* compiled from: UProgressionUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a*\u0010\u0000\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0006\u001a*\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"differenceModulo", "Lkotlin/UInt;", "a", C0171.f414, "c", "differenceModulo-WZ9TVnA", "(III)I", "Lkotlin/ULong;", "differenceModulo-sambcqE", "(JJJ)J", "getProgressionLastElement", TtmlNode.START, TtmlNode.END, "step", "", "getProgressionLastElement-Nkh28Cs", "", "getProgressionLastElement-7ftBX0g", "kotlin-stdlib"}, k = 2, mv = {1, 4, 1})
/* loaded from: classes5.dex */
public final class UProgressionUtilKt {
    /* renamed from: differenceModulo-WZ9TVnA */
    private static final int m3615differenceModuloWZ9TVnA(int i, int i2, int i3) {
        int m2729uintRemainderJ1ME1BU = UnsignedKt.m2729uintRemainderJ1ME1BU(i, i3);
        int m2729uintRemainderJ1ME1BU2 = UnsignedKt.m2729uintRemainderJ1ME1BU(i2, i3);
        int uintCompare = UnsignedKt.uintCompare(m2729uintRemainderJ1ME1BU, m2729uintRemainderJ1ME1BU2);
        int m2496constructorimpl = UInt.m2496constructorimpl(m2729uintRemainderJ1ME1BU - m2729uintRemainderJ1ME1BU2);
        return uintCompare >= 0 ? m2496constructorimpl : UInt.m2496constructorimpl(m2496constructorimpl + i3);
    }

    /* renamed from: differenceModulo-sambcqE */
    private static final long m3616differenceModulosambcqE(long j, long j2, long j3) {
        long m2731ulongRemaindereb3DHEI = UnsignedKt.m2731ulongRemaindereb3DHEI(j, j3);
        long m2731ulongRemaindereb3DHEI2 = UnsignedKt.m2731ulongRemaindereb3DHEI(j2, j3);
        int ulongCompare = UnsignedKt.ulongCompare(m2731ulongRemaindereb3DHEI, m2731ulongRemaindereb3DHEI2);
        long m2567constructorimpl = ULong.m2567constructorimpl(m2731ulongRemaindereb3DHEI - m2731ulongRemaindereb3DHEI2);
        return ulongCompare >= 0 ? m2567constructorimpl : ULong.m2567constructorimpl(m2567constructorimpl + j3);
    }

    /* renamed from: getProgressionLastElement-Nkh28Cs */
    public static final int m3618x79db1cf5(int i, int i2, int i3) {
        if (i3 > 0) {
            return UnsignedKt.uintCompare(i, i2) >= 0 ? i2 : UInt.m2496constructorimpl(i2 - m3615differenceModuloWZ9TVnA(i2, i, UInt.m2496constructorimpl(i3)));
        } else if (i3 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        } else {
            return UnsignedKt.uintCompare(i, i2) <= 0 ? i2 : UInt.m2496constructorimpl(i2 + m3615differenceModuloWZ9TVnA(i, i2, UInt.m2496constructorimpl(-i3)));
        }
    }

    /* renamed from: getProgressionLastElement-7ftBX0g */
    public static final long m3617xb15464c6(long j, long j2, long j3) {
        int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if (i > 0) {
            return UnsignedKt.ulongCompare(j, j2) >= 0 ? j2 : ULong.m2567constructorimpl(j2 - m3616differenceModulosambcqE(j2, j, ULong.m2567constructorimpl(j3)));
        } else if (i >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        } else {
            return UnsignedKt.ulongCompare(j, j2) <= 0 ? j2 : ULong.m2567constructorimpl(j2 + m3616differenceModulosambcqE(j, j2, ULong.m2567constructorimpl(-j3)));
        }
    }
}
