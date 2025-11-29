package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Duration.kt */
@JvmInline
@ExperimentalTime
/* loaded from: classes.dex */
public final class Duration implements Comparable<Duration> {

    /* renamed from: b */
    public static final long f40965b;

    /* renamed from: c */
    public static final long f40966c;

    /* renamed from: e */
    public final long f40968e;
    @NotNull

    /* renamed from: d */
    public static final Companion f40967d = new Companion(null);

    /* renamed from: a */
    public static final long f40964a = 0;

    /* compiled from: Duration.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        long b;
        long b2;
        m3651b(0L);
        b = DurationKt.m3640b(4611686018427387903L);
        f40965b = b;
        b2 = DurationKt.m3640b(-4611686018427387903L);
        f40966c = b2;
    }

    /* renamed from: a */
    public static final int m3655a(long j, double d) {
        if (d < 1) {
            return 3;
        }
        if (d < 10) {
            return 2;
        }
        return d < ((double) 100) ? 1 : 0;
    }

    /* renamed from: a */
    public static boolean m3653a(long j, Object obj) {
        return (obj instanceof Duration) && j == ((Duration) obj).m3657a();
    }

    /* renamed from: b */
    public static long m3651b(long j) {
        if (m3646g(j)) {
            long e = m3648e(j);
            if (-4611686018426999999L > e || 4611686018426999999L < e) {
                throw new AssertionError(m3648e(j) + " ns is out of nanoseconds range");
            }
        } else {
            long e2 = m3648e(j);
            if (-4611686018427387903L > e2 || 4611686018427387903L < e2) {
                throw new AssertionError(m3648e(j) + " ms is out of milliseconds range");
            }
            long e3 = m3648e(j);
            if (-4611686018426L <= e3 && 4611686018426L >= e3) {
                throw new AssertionError(m3648e(j) + " ms is denormalized");
            }
        }
        return j;
    }

    /* renamed from: c */
    public static final long m3650c(long j) {
        return m3645h(j) ? m3643j(j) : j;
    }

    /* renamed from: d */
    public static final TimeUnit m3649d(long j) {
        return m3646g(j) ? TimeUnit.NANOSECONDS : TimeUnit.MILLISECONDS;
    }

    /* renamed from: e */
    public static final long m3648e(long j) {
        return j >> 1;
    }

    /* renamed from: f */
    public static int m3647f(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* renamed from: g */
    public static final boolean m3646g(long j) {
        return (((int) j) & 1) == 0;
    }

    /* renamed from: h */
    public static final boolean m3645h(long j) {
        return j < 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m3644i(long r8) {
        /*
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 != 0) goto La
            java.lang.String r8 = "0s"
            goto Lca
        La:
            long r0 = kotlin.time.Duration.f40965b
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 != 0) goto L14
            java.lang.String r8 = "Infinity"
            goto Lca
        L14:
            long r0 = kotlin.time.Duration.f40966c
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 != 0) goto L1e
            java.lang.String r8 = "-Infinity"
            goto Lca
        L1e:
            long r0 = m3650c(r8)
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            double r0 = m3652a(r0, r2)
            r2 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
            r4 = 0
            r5 = 1
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L38
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
        L35:
            r1 = 0
            r4 = 1
            goto L99
        L38:
            double r2 = (double) r5
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L41
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS
            r1 = 7
            goto L99
        L41:
            r2 = 4652007308841189376(0x408f400000000000, double:1000.0)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L4e
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS
        L4c:
            r1 = 0
            goto L99
        L4e:
            r2 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L5a
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MICROSECONDS
            goto L4c
        L5a:
            r2 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L66
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            goto L4c
        L66:
            r2 = 4786511204640096256(0x426d1a94a2000000, double:1.0E12)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L72
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            goto L4c
        L72:
            r2 = 4813020802404319232(0x42cb48eb57e00000, double:6.0E13)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L7e
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MINUTES
            goto L4c
        L7e:
            r2 = 4839562400168542208(0x4329945ca2620000, double:3.6E15)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L8a
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.HOURS
            goto L4c
        L8a:
            r2 = 4920018990336211136(0x44476b344f2a78c0, double:8.64E20)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L96
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.DAYS
            goto L4c
        L96:
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.DAYS
            goto L35
        L99:
            double r2 = m3652a(r8, r0)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            if (r4 == 0) goto La9
            java.lang.String r8 = kotlin.time.formatToDecimals.m3636a(r2)
            goto Lbc
        La9:
            if (r1 <= 0) goto Lb0
            java.lang.String r8 = kotlin.time.formatToDecimals.m3633b(r2, r1)
            goto Lbc
        Lb0:
            double r6 = java.lang.Math.abs(r2)
            int r8 = m3655a(r8, r6)
            java.lang.String r8 = kotlin.time.formatToDecimals.m3635a(r2, r8)
        Lbc:
            r5.append(r8)
            java.lang.String r8 = kotlin.time.DurationUnit.m3637a(r0)
            r5.append(r8)
            java.lang.String r8 = r5.toString()
        Lca:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.Duration.m3644i(long):java.lang.String");
    }

    /* renamed from: j */
    public static final long m3643j(long j) {
        long b;
        b = DurationKt.m3639b(-m3648e(j), ((int) j) & 1);
        return b;
    }

    /* renamed from: a */
    public int m3656a(long j) {
        return m3654a(this.f40968e, j);
    }

    /* renamed from: a */
    public final /* synthetic */ long m3657a() {
        return this.f40968e;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Duration duration) {
        return m3656a(duration.m3657a());
    }

    public boolean equals(Object obj) {
        return m3653a(this.f40968e, obj);
    }

    public int hashCode() {
        return m3647f(this.f40968e);
    }

    @NotNull
    public String toString() {
        return m3644i(this.f40968e);
    }

    /* renamed from: a */
    public static int m3654a(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return (j > j2 ? 1 : (j == j2 ? 0 : -1));
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return m3645h(j) ? -i : i;
    }

    /* renamed from: a */
    public static final double m3652a(long j, @NotNull TimeUnit unit) {
        Intrinsics.m3923c(unit, "unit");
        if (j == f40965b) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == f40966c) {
            return Double.NEGATIVE_INFINITY;
        }
        return DurationUnitJvm.m3638a(m3648e(j), m3649d(j), unit);
    }
}
