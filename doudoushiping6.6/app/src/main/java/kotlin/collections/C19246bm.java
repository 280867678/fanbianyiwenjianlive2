package kotlin.collections;

import com.google.android.exoplayer2.text.p214f.C6639b;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19163ar;
import kotlin.C19169av;
import kotlin.C19175az;
import kotlin.C19189bf;
import kotlin.C19195bk;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\bH\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000bH\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000eH\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, m10020e = {"partition", "", "array", "Lkotlin/UByteArray;", C6639b.f21500I, C6639b.f21502K, "partition-4UcCI2c", "([BII)I", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "quickSort-oBK06Vg", "([III)V", "quickSort--nroSd4", "([JII)V", "quickSort-Aa5vz7o", "([SII)V", "sortArray", "sortArray-GBYM_sE", "([B)V", "sortArray--ajY-9A", "([I)V", "sortArray-QwZRm1k", "([J)V", "sortArray-rL5Bavg", "([S)V", "kotlin-stdlib"})
/* renamed from: kotlin.collections.bm */
/* loaded from: classes.dex */
public final class C19246bm {
    @AbstractC19432i
    /* renamed from: a */
    private static final int m13618a(byte[] bArr, int i, int i2) {
        int i3;
        byte a = C19163ar.m14393a(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = a & 255;
                if (C19563ae.m10767a(C19163ar.m14393a(bArr, i) & 255, i3) < 0) {
                    i++;
                }
            }
            while (C19563ae.m10767a(C19163ar.m14393a(bArr, i2) & 255, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte a2 = C19163ar.m14393a(bArr, i);
                C19163ar.m14392a(bArr, i, C19163ar.m14393a(bArr, i2));
                C19163ar.m14392a(bArr, i2, a2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @AbstractC19432i
    /* renamed from: b */
    private static final void m13611b(byte[] bArr, int i, int i2) {
        int a = m13618a(bArr, i, i2);
        int i3 = a - 1;
        if (i < i3) {
            m13611b(bArr, i, i3);
        }
        if (a < i2) {
            m13611b(bArr, a, i2);
        }
    }

    @AbstractC19432i
    /* renamed from: a */
    private static final int m13612a(short[] sArr, int i, int i2) {
        int i3;
        short a = C19189bf.m14108a(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = a & 65535;
                if (C19563ae.m10767a(C19189bf.m14108a(sArr, i) & 65535, i3) < 0) {
                    i++;
                }
            }
            while (C19563ae.m10767a(C19189bf.m14108a(sArr, i2) & 65535, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short a2 = C19189bf.m14108a(sArr, i);
                C19189bf.m14107a(sArr, i, C19189bf.m14108a(sArr, i2));
                C19189bf.m14107a(sArr, i2, a2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @AbstractC19432i
    /* renamed from: b */
    private static final void m13608b(short[] sArr, int i, int i2) {
        int a = m13612a(sArr, i, i2);
        int i3 = a - 1;
        if (i < i3) {
            m13608b(sArr, i, i3);
        }
        if (a < i2) {
            m13608b(sArr, a, i2);
        }
    }

    @AbstractC19432i
    /* renamed from: a */
    private static final int m13616a(int[] iArr, int i, int i2) {
        int a = C19169av.m14317a(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (C19195bk.m14084a(C19169av.m14317a(iArr, i), a) < 0) {
                i++;
            }
            while (C19195bk.m14084a(C19169av.m14317a(iArr, i2), a) > 0) {
                i2--;
            }
            if (i <= i2) {
                int a2 = C19169av.m14317a(iArr, i);
                C19169av.m14316a(iArr, i, C19169av.m14317a(iArr, i2));
                C19169av.m14316a(iArr, i2, a2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @AbstractC19432i
    /* renamed from: b */
    private static final void m13610b(int[] iArr, int i, int i2) {
        int a = m13616a(iArr, i, i2);
        int i3 = a - 1;
        if (i < i3) {
            m13610b(iArr, i, i3);
        }
        if (a < i2) {
            m13610b(iArr, a, i2);
        }
    }

    @AbstractC19432i
    /* renamed from: a */
    private static final int m13614a(long[] jArr, int i, int i2) {
        long a = C19175az.m14236a(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (C19195bk.m14081a(C19175az.m14236a(jArr, i), a) < 0) {
                i++;
            }
            while (C19195bk.m14081a(C19175az.m14236a(jArr, i2), a) > 0) {
                i2--;
            }
            if (i <= i2) {
                long a2 = C19175az.m14236a(jArr, i);
                C19175az.m14235a(jArr, i, C19175az.m14236a(jArr, i2));
                C19175az.m14235a(jArr, i2, a2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @AbstractC19432i
    /* renamed from: b */
    private static final void m13609b(long[] jArr, int i, int i2) {
        int a = m13614a(jArr, i, i2);
        int i3 = a - 1;
        if (i < i3) {
            m13609b(jArr, i, i3);
        }
        if (a < i2) {
            m13609b(jArr, a, i2);
        }
    }

    @AbstractC19432i
    /* renamed from: a */
    public static final void m13619a(@AbstractC21186d byte[] array) {
        C19563ae.m10736f(array, "array");
        m13611b(array, 0, C19163ar.m14395a(array) - 1);
    }

    @AbstractC19432i
    /* renamed from: a */
    public static final void m13613a(@AbstractC21186d short[] array) {
        C19563ae.m10736f(array, "array");
        m13608b(array, 0, C19189bf.m14109a(array) - 1);
    }

    @AbstractC19432i
    /* renamed from: a */
    public static final void m13617a(@AbstractC21186d int[] array) {
        C19563ae.m10736f(array, "array");
        m13610b(array, 0, C19169av.m14318a(array) - 1);
    }

    @AbstractC19432i
    /* renamed from: a */
    public static final void m13615a(@AbstractC21186d long[] array) {
        C19563ae.m10736f(array, "array");
        m13609b(array, 0, C19175az.m14237a(array) - 1);
    }
}
