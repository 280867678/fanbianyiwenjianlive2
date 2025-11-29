package kotlin;

import com.youdao.sdk.p449a.C17318i;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import kotlin.text.C19746a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001ø\u0001\u0000¢\u0006\u0002\u0010\u0004\u001a\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0003H\u0001ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0001\u001a\"\u0010\f\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\"\u0010\u000f\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\tH\u0001\u001a\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0013H\u0001\u001a\"\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\"\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0013H\u0001\u001a\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0013H\u0000\u001a\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\tH\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, m10020e = {"doubleToUInt", "Lkotlin/UInt;", "v", "", "(D)I", "doubleToULong", "Lkotlin/ULong;", "(D)J", "uintCompare", "", "v1", C17318i.f55063l, "uintDivide", "uintDivide-J1ME1BU", "(II)I", "uintRemainder", "uintRemainder-J1ME1BU", "uintToDouble", "ulongCompare", "", "ulongDivide", "ulongDivide-eb3DHEI", "(JJ)J", "ulongRemainder", "ulongRemainder-eb3DHEI", "ulongToDouble", "ulongToString", "", "base", "kotlin-stdlib"})
@AbstractC19544e(m10785a = "UnsignedKt")
/* renamed from: kotlin.bk */
/* loaded from: classes.dex */
public final class C19195bk {
    @AbstractC19145ae
    /* renamed from: a */
    public static final int m14081a(long j, long j2) {
        return ((j ^ Long.MIN_VALUE) > (j2 ^ Long.MIN_VALUE) ? 1 : ((j ^ Long.MIN_VALUE) == (j2 ^ Long.MIN_VALUE) ? 0 : -1));
    }

    @AbstractC19145ae
    /* renamed from: a */
    public static final int m14084a(int i, int i2) {
        return C19563ae.m10767a(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE);
    }

    @AbstractC19145ae
    /* renamed from: b */
    public static final int m14079b(int i, int i2) {
        return C19167au.m14364b((int) ((i & 4294967295L) / (i2 & 4294967295L)));
    }

    @AbstractC19145ae
    /* renamed from: c */
    public static final int m14076c(int i, int i2) {
        return C19167au.m14364b((int) ((i & 4294967295L) % (i2 & 4294967295L)));
    }

    @AbstractC19145ae
    /* renamed from: b */
    public static final long m14077b(long j, long j2) {
        if (j2 < 0) {
            return m14081a(j, j2) < 0 ? C19173ay.m14284b(0L) : C19173ay.m14284b(1L);
        }
        if (j >= 0) {
            return C19173ay.m14284b(j / j2);
        }
        int i = 1;
        long j3 = ((j >>> 1) / j2) << 1;
        if (m14081a(C19173ay.m14284b(j - (j3 * j2)), C19173ay.m14284b(j2)) < 0) {
            i = 0;
        }
        return C19173ay.m14284b(j3 + i);
    }

    @AbstractC19145ae
    /* renamed from: c */
    public static final long m14075c(long j, long j2) {
        if (j2 < 0) {
            return m14081a(j, j2) < 0 ? j : C19173ay.m14284b(j - j2);
        }
        if (j >= 0) {
            return C19173ay.m14284b(j % j2);
        }
        long j3 = j - ((((j >>> 1) / j2) << 1) * j2);
        if (m14081a(C19173ay.m14284b(j3), C19173ay.m14284b(j2)) < 0) {
            j2 = 0;
        }
        return C19173ay.m14284b(j3 - j2);
    }

    @AbstractC19145ae
    /* renamed from: a */
    public static final int m14086a(double d) {
        if (Double.isNaN(d) || d <= m14085a(0)) {
            return 0;
        }
        if (d >= m14085a(-1)) {
            return -1;
        }
        double d2 = Integer.MAX_VALUE;
        if (d <= d2) {
            return C19167au.m14364b((int) d);
        }
        Double.isNaN(d2);
        return C19167au.m14364b(C19167au.m14364b((int) (d - d2)) + C19167au.m14364b(Integer.MAX_VALUE));
    }

    @AbstractC19145ae
    /* renamed from: b */
    public static final long m14080b(double d) {
        if (Double.isNaN(d) || d <= m14083a(0L)) {
            return 0L;
        }
        if (d >= m14083a(-1L)) {
            return -1L;
        }
        if (d < Long.MAX_VALUE) {
            return C19173ay.m14284b((long) d);
        }
        return C19173ay.m14284b(C19173ay.m14284b((long) (d - 9.223372036854776E18d)) - Long.MIN_VALUE);
    }

    @AbstractC19145ae
    /* renamed from: a */
    public static final double m14085a(int i) {
        double d = Integer.MAX_VALUE & i;
        double d2 = (i >>> 31) << 30;
        double d3 = 2;
        Double.isNaN(d2);
        Double.isNaN(d3);
        Double.isNaN(d);
        return d + (d2 * d3);
    }

    @AbstractC19145ae
    /* renamed from: a */
    public static final double m14083a(long j) {
        double d = j >>> 11;
        double d2 = 2048;
        Double.isNaN(d);
        Double.isNaN(d2);
        double d3 = j & 2047;
        Double.isNaN(d3);
        return (d * d2) + d3;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m14078b(long j) {
        return m14082a(j, 10);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m14082a(long j, int i) {
        if (j >= 0) {
            String l = Long.toString(j, C19746a.m9982a(i));
            C19563ae.m10749b(l, "java.lang.Long.toString(this, checkRadix(radix))");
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
        String l2 = Long.toString(j3, C19746a.m9982a(i));
        C19563ae.m10749b(l2, "java.lang.Long.toString(this, checkRadix(radix))");
        sb.append(l2);
        String l3 = Long.toString(j4, C19746a.m9982a(i));
        C19563ae.m10749b(l3, "java.lang.Long.toString(this, checkRadix(radix))");
        sb.append(l3);
        return sb.toString();
    }
}
