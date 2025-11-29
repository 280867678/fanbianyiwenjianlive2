package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.lang.Comparable;
import java.math.BigInteger;
import java.util.NoSuchElementException;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class DiscreteDomain<C extends Comparable> {

    /* renamed from: a */
    public final boolean f24923a;

    /* loaded from: classes2.dex */
    private static final class BigIntegerDomain extends DiscreteDomain<BigInteger> implements Serializable {

        /* renamed from: b */
        public static final BigIntegerDomain f24924b = new BigIntegerDomain();

        /* renamed from: c */
        public static final BigInteger f24925c = BigInteger.valueOf(Long.MIN_VALUE);

        /* renamed from: d */
        public static final BigInteger f24926d = BigInteger.valueOf(Long.MAX_VALUE);

        public BigIntegerDomain() {
            super(true);
        }

        public String toString() {
            return "DiscreteDomain.bigIntegers()";
        }

        /* renamed from: b  reason: avoid collision after fix types in other method */
        public BigInteger mo18534b(BigInteger bigInteger) {
            return bigInteger.subtract(BigInteger.ONE);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BigInteger mo18541a(BigInteger bigInteger) {
            return bigInteger.add(BigInteger.ONE);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BigInteger mo18540a(BigInteger bigInteger, long j) {
            CollectPreconditions.m18683a(j, "distance");
            return bigInteger.add(BigInteger.valueOf(j));
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public long mo18539a(BigInteger bigInteger, BigInteger bigInteger2) {
            return bigInteger2.subtract(bigInteger).max(f24925c).min(f24926d).longValue();
        }
    }

    /* loaded from: classes2.dex */
    private static final class IntegerDomain extends DiscreteDomain<Integer> implements Serializable {

        /* renamed from: b */
        public static final IntegerDomain f24927b = new IntegerDomain();

        public IntegerDomain() {
            super(true);
        }

        public String toString() {
            return "DiscreteDomain.integers()";
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* renamed from: c  reason: avoid collision after fix types in other method */
        public Integer mo18532c() {
            return Integer.MIN_VALUE;
        }

        /* renamed from: b  reason: avoid collision after fix types in other method */
        public Integer mo18534b(Integer num) {
            int intValue = num.intValue();
            if (intValue == Integer.MIN_VALUE) {
                return null;
            }
            return Integer.valueOf(intValue - 1);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Integer mo18541a(Integer num) {
            int intValue = num.intValue();
            if (intValue == Integer.MAX_VALUE) {
                return null;
            }
            return Integer.valueOf(intValue + 1);
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public Integer mo18535b() {
            return Integer.MAX_VALUE;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Integer mo18540a(Integer num, long j) {
            CollectPreconditions.m18683a(j, "distance");
            return Integer.valueOf(Ints.m17129a(num.longValue() + j));
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public long mo18539a(Integer num, Integer num2) {
            return num2.intValue() - num.intValue();
        }
    }

    /* loaded from: classes2.dex */
    private static final class LongDomain extends DiscreteDomain<Long> implements Serializable {

        /* renamed from: b */
        public static final LongDomain f24928b = new LongDomain();

        public LongDomain() {
            super(true);
        }

        public String toString() {
            return "DiscreteDomain.longs()";
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* renamed from: c  reason: avoid collision after fix types in other method */
        public Long mo18532c() {
            return Long.MIN_VALUE;
        }

        /* renamed from: b  reason: avoid collision after fix types in other method */
        public Long mo18534b(Long l) {
            long longValue = l.longValue();
            if (longValue == Long.MIN_VALUE) {
                return null;
            }
            return Long.valueOf(longValue - 1);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Long mo18541a(Long l) {
            long longValue = l.longValue();
            if (longValue == Long.MAX_VALUE) {
                return null;
            }
            return Long.valueOf(longValue + 1);
        }

        @Override // com.google.common.collect.DiscreteDomain
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public Long mo18535b() {
            return Long.MAX_VALUE;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Long mo18540a(Long l, long j) {
            CollectPreconditions.m18683a(j, "distance");
            long longValue = l.longValue() + j;
            if (longValue < 0) {
                Preconditions.m19031a(l.longValue() < 0, "overflow");
            }
            return Long.valueOf(longValue);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public long mo18539a(Long l, Long l2) {
            long longValue = l2.longValue() - l.longValue();
            if (l2.longValue() > l.longValue() && longValue < 0) {
                return Long.MAX_VALUE;
            }
            if (l2.longValue() >= l.longValue() || longValue <= 0) {
                return longValue;
            }
            return Long.MIN_VALUE;
        }
    }

    /* renamed from: a */
    public abstract long mo18539a(C c, C c2);

    /* renamed from: a */
    public abstract C mo18541a(C c);

    /* renamed from: a */
    public C mo18540a(C c, long j) {
        CollectPreconditions.m18683a(j, "distance");
        for (long j2 = 0; j2 < j; j2++) {
            c = mo18541a(c);
        }
        return c;
    }

    /* renamed from: b */
    public C mo18535b() {
        throw new NoSuchElementException();
    }

    /* renamed from: b */
    public abstract C mo18534b(C c);

    /* renamed from: c */
    public C mo18532c() {
        throw new NoSuchElementException();
    }

    public DiscreteDomain() {
        this(false);
    }

    public DiscreteDomain(boolean z) {
        this.f24923a = z;
    }
}
