package kotlin.collections;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.Unsigned;
import kotlin.UnsignedUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\bH\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000bH\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000eH\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, m3940d2 = {"partition", "", "array", "Lkotlin/UByteArray;", TtmlNode.f19455I, TtmlNode.f19457K, "partition-4UcCI2c", "([BII)I", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "quickSort-oBK06Vg", "([III)V", "quickSort--nroSd4", "([JII)V", "quickSort-Aa5vz7o", "([SII)V", "sortArray", "sortArray-GBYM_sE", "([B)V", "sortArray--ajY-9A", "([I)V", "sortArray-QwZRm1k", "([J)V", "sortArray-rL5Bavg", "([S)V", "kotlin-stdlib"}, m3939k = 2, m3938mv = {1, 1, 16})
/* renamed from: kotlin.collections.UArraySortingKt */
/* loaded from: classes2.dex */
public final class UArraySorting {
    @Unsigned
    /* renamed from: partition-4UcCI2c  reason: not valid java name */
    private static final int m44264partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte b = UByteArray.m44011getimpl(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = b & 255;
                if (Intrinsics.compare(UByteArray.m44011getimpl(bArr, i) & 255, i3) < 0) {
                    i++;
                }
            }
            while (Intrinsics.compare(UByteArray.m44011getimpl(bArr, i2) & 255, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte b2 = UByteArray.m44011getimpl(bArr, i);
                UByteArray.m44016setVurrAj0(bArr, i, UByteArray.m44011getimpl(bArr, i2));
                UByteArray.m44016setVurrAj0(bArr, i2, b2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @Unsigned
    /* renamed from: quickSort-4UcCI2c  reason: not valid java name */
    private static final void m44268quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int i3 = m44264partition4UcCI2c(bArr, i, i2);
        int i4 = i3 - 1;
        if (i < i4) {
            m44268quickSort4UcCI2c(bArr, i, i4);
        }
        if (i3 < i2) {
            m44268quickSort4UcCI2c(bArr, i3, i2);
        }
    }

    @Unsigned
    /* renamed from: partition-Aa5vz7o  reason: not valid java name */
    private static final int m44265partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short s = UShortArray.m44244getimpl(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int i4 = UShortArray.m44244getimpl(sArr, i) & UShort.MAX_VALUE;
                i3 = s & UShort.MAX_VALUE;
                if (Intrinsics.compare(i4, i3) < 0) {
                    i++;
                }
            }
            while (Intrinsics.compare(UShortArray.m44244getimpl(sArr, i2) & UShort.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short s2 = UShortArray.m44244getimpl(sArr, i);
                UShortArray.m44249set01HTLdE(sArr, i, UShortArray.m44244getimpl(sArr, i2));
                UShortArray.m44249set01HTLdE(sArr, i2, s2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @Unsigned
    /* renamed from: quickSort-Aa5vz7o  reason: not valid java name */
    private static final void m44269quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int i3 = m44265partitionAa5vz7o(sArr, i, i2);
        int i4 = i3 - 1;
        if (i < i4) {
            m44269quickSortAa5vz7o(sArr, i, i4);
        }
        if (i3 < i2) {
            m44269quickSortAa5vz7o(sArr, i3, i2);
        }
    }

    @Unsigned
    /* renamed from: partition-oBK06Vg  reason: not valid java name */
    private static final int m44266partitionoBK06Vg(int[] iArr, int i, int i2) {
        int i3 = UIntArray.m44080getimpl(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (UnsignedUtils.uintCompare(UIntArray.m44080getimpl(iArr, i), i3) < 0) {
                i++;
            }
            while (UnsignedUtils.uintCompare(UIntArray.m44080getimpl(iArr, i2), i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                int i4 = UIntArray.m44080getimpl(iArr, i);
                UIntArray.m44085setVXSXFK8(iArr, i, UIntArray.m44080getimpl(iArr, i2));
                UIntArray.m44085setVXSXFK8(iArr, i2, i4);
                i++;
                i2--;
            }
        }
        return i;
    }

    @Unsigned
    /* renamed from: quickSort-oBK06Vg  reason: not valid java name */
    private static final void m44270quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int i3 = m44266partitionoBK06Vg(iArr, i, i2);
        int i4 = i3 - 1;
        if (i < i4) {
            m44270quickSortoBK06Vg(iArr, i, i4);
        }
        if (i3 < i2) {
            m44270quickSortoBK06Vg(iArr, i3, i2);
        }
    }

    @Unsigned
    /* renamed from: partition--nroSd4  reason: not valid java name */
    private static final int m44263partitionnroSd4(long[] jArr, int i, int i2) {
        long j = ULongArray.m44149getimpl(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (UnsignedUtils.ulongCompare(ULongArray.m44149getimpl(jArr, i), j) < 0) {
                i++;
            }
            while (UnsignedUtils.ulongCompare(ULongArray.m44149getimpl(jArr, i2), j) > 0) {
                i2--;
            }
            if (i <= i2) {
                long j2 = ULongArray.m44149getimpl(jArr, i);
                ULongArray.m44154setk8EXiF4(jArr, i, ULongArray.m44149getimpl(jArr, i2));
                ULongArray.m44154setk8EXiF4(jArr, i2, j2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @Unsigned
    /* renamed from: quickSort--nroSd4  reason: not valid java name */
    private static final void m44267quickSortnroSd4(long[] jArr, int i, int i2) {
        int i3 = m44263partitionnroSd4(jArr, i, i2);
        int i4 = i3 - 1;
        if (i < i4) {
            m44267quickSortnroSd4(jArr, i, i4);
        }
        if (i3 < i2) {
            m44267quickSortnroSd4(jArr, i3, i2);
        }
    }

    @Unsigned
    /* renamed from: sortArray-GBYM_sE  reason: not valid java name */
    public static final void m44272sortArrayGBYM_sE(@NotNull byte[] array) {
        Intrinsics.checkParameterIsNotNull(array, "array");
        m44268quickSort4UcCI2c(array, 0, UByteArray.m44012getSizeimpl(array) - 1);
    }

    @Unsigned
    /* renamed from: sortArray-rL5Bavg  reason: not valid java name */
    public static final void m44274sortArrayrL5Bavg(@NotNull short[] array) {
        Intrinsics.checkParameterIsNotNull(array, "array");
        m44269quickSortAa5vz7o(array, 0, UShortArray.m44245getSizeimpl(array) - 1);
    }

    @Unsigned
    /* renamed from: sortArray--ajY-9A  reason: not valid java name */
    public static final void m44271sortArrayajY9A(@NotNull int[] array) {
        Intrinsics.checkParameterIsNotNull(array, "array");
        m44270quickSortoBK06Vg(array, 0, UIntArray.m44081getSizeimpl(array) - 1);
    }

    @Unsigned
    /* renamed from: sortArray-QwZRm1k  reason: not valid java name */
    public static final void m44273sortArrayQwZRm1k(@NotNull long[] array) {
        Intrinsics.checkParameterIsNotNull(array, "array");
        m44267quickSortnroSd4(array, 0, ULongArray.m44150getSizeimpl(array) - 1);
    }
}
