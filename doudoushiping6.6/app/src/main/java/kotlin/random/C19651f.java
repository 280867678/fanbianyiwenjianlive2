package kotlin.random;

import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.p505i.C19448k;
import kotlin.p505i.C19453n;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0004H\u0007\u001a\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000\u001a\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\fH\u0000\u001a\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0000\u001a\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0000\u001a\u0014\u0010\u000f\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0011H\u0007\u001a\u0014\u0010\u0012\u001a\u00020\u0004*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0013H\u0007\u001a\u0014\u0010\u0014\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0000¨\u0006\u0016"}, m10020e = {"Random", "Lkotlin/random/Random;", "seed", "", "", "boundsErrorMessage", "", "from", "", "until", "checkRangeBounds", "", "", "fastLog2", "value", "nextInt", "range", "Lkotlin/ranges/IntRange;", "nextLong", "Lkotlin/ranges/LongRange;", "takeUpperBits", "bitCount", "kotlin-stdlib"})
/* renamed from: kotlin.random.f */
/* loaded from: classes.dex */
public final class C19651f {
    /* renamed from: a */
    public static final int m10378a(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final AbstractC19648e m10379a(int i) {
        return new C19653h(i, i >> 31);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final AbstractC19648e m10377a(long j) {
        return new C19653h((int) j, (int) (j >> 32));
    }

    @AbstractC19148ah(m14484a = "1.3")
    /* renamed from: a */
    public static final int m10374a(@AbstractC21186d AbstractC19648e nextInt, @AbstractC21186d C19448k range) {
        C19563ae.m10736f(nextInt, "$this$nextInt");
        C19563ae.m10736f(range, "range");
        if (!range.mo11035e()) {
            return range.m11198b() < Integer.MAX_VALUE ? nextInt.mo10391a(range.m11199a(), range.m11198b() + 1) : range.m11199a() > Integer.MIN_VALUE ? nextInt.mo10391a(range.m11199a() - 1, range.m11198b()) + 1 : nextInt.mo10355b();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + range);
    }

    @AbstractC19148ah(m14484a = "1.3")
    /* renamed from: a */
    public static final long m10373a(@AbstractC21186d AbstractC19648e nextLong, @AbstractC21186d C19453n range) {
        C19563ae.m10736f(nextLong, "$this$nextLong");
        C19563ae.m10736f(range, "range");
        if (!range.mo11035e()) {
            return range.m11187b() < Long.MAX_VALUE ? nextLong.mo10389a(range.mo11033g().longValue(), range.mo11031i().longValue() + 1) : range.mo11033g().longValue() > Long.MIN_VALUE ? nextLong.mo10389a(range.mo11033g().longValue() - 1, range.mo11031i().longValue()) + 1 : nextLong.mo10385c();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + range);
    }

    /* renamed from: b */
    public static final int m10372b(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: b */
    public static final void m10371b(int i, int i2) {
        if (!(i2 > i)) {
            throw new IllegalArgumentException(m10375a(Integer.valueOf(i), Integer.valueOf(i2)).toString());
        }
    }

    /* renamed from: a */
    public static final void m10376a(long j, long j2) {
        if (!(j2 > j)) {
            throw new IllegalArgumentException(m10375a(Long.valueOf(j), Long.valueOf(j2)).toString());
        }
    }

    /* renamed from: a */
    public static final void m10380a(double d, double d2) {
        if (!(d2 > d)) {
            throw new IllegalArgumentException(m10375a(Double.valueOf(d), Double.valueOf(d2)).toString());
        }
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m10375a(@AbstractC21186d Object from, @AbstractC21186d Object until) {
        C19563ae.m10736f(from, "from");
        C19563ae.m10736f(until, "until");
        return "Random range is empty: [" + from + ", " + until + ").";
    }
}
