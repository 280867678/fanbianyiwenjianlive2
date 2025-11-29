package kotlin.internal;

import com.google.android.exoplayer2.text.p214f.C6639b;
import com.one.cucumber.constants.C8899c;
import kotlin.AbstractC19145ae;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.C19167au;
import kotlin.C19173ay;
import kotlin.C19195bk;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a*\u0010\u0000\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0006\u001a*\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m10020e = {"differenceModulo", "Lkotlin/UInt;", "a", "b", C8899c.C8901b.f28958c, "differenceModulo-WZ9TVnA", "(III)I", "Lkotlin/ULong;", "differenceModulo-sambcqE", "(JJJ)J", "getProgressionLastElement", C6639b.f21503L, C6639b.f21504M, "step", "", "getProgressionLastElement-Nkh28Cs", "", "getProgressionLastElement-7ftBX0g", "kotlin-stdlib"})
/* renamed from: kotlin.internal.p */
/* loaded from: classes.dex */
public final class C19488p {
    /* renamed from: b */
    private static final int m10971b(int i, int i2, int i3) {
        int c = C19195bk.m14076c(i, i3);
        int c2 = C19195bk.m14076c(i2, i3);
        return C19167au.m14364b(C19195bk.m14084a(c, c2) >= 0 ? c - c2 : C19167au.m14364b(c - c2) + i3);
    }

    /* renamed from: b */
    private static final long m10970b(long j, long j2, long j3) {
        long c = C19195bk.m14075c(j, j3);
        long c2 = C19195bk.m14075c(j2, j3);
        return C19173ay.m14284b(C19195bk.m14081a(c, c2) >= 0 ? c - c2 : C19173ay.m14284b(c - c2) + j3);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19145ae
    /* renamed from: a */
    public static final int m10973a(int i, int i2, int i3) {
        if (i3 > 0) {
            return C19195bk.m14084a(i, i2) >= 0 ? i2 : C19167au.m14364b(i2 - m10971b(i2, i, C19167au.m14364b(i3)));
        }
        if (i3 < 0) {
            return C19195bk.m14084a(i, i2) <= 0 ? i2 : C19167au.m14364b(i2 + m10971b(i, i2, C19167au.m14364b(-i3)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19145ae
    /* renamed from: a */
    public static final long m10972a(long j, long j2, long j3) {
        if (j3 > 0) {
            return C19195bk.m14081a(j, j2) >= 0 ? j2 : C19173ay.m14284b(j2 - m10970b(j2, j, C19173ay.m14284b(j3)));
        }
        if (j3 < 0) {
            return C19195bk.m14081a(j, j2) <= 0 ? j2 : C19173ay.m14284b(j2 + m10970b(j, j2, C19173ay.m14284b(-j3)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }
}
