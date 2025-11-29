package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.concurrent.TimeUnit;

@GwtCompatible
/* loaded from: classes.dex */
public final class Stopwatch {

    /* renamed from: a */
    public final Ticker f24518a = Ticker.m18940b();

    /* renamed from: b */
    public boolean f24519b;

    /* renamed from: c */
    public long f24520c;

    /* renamed from: d */
    public long f24521d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.common.base.Stopwatch$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C34861 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f24522a = new int[TimeUnit.values().length];

        static {
            try {
                f24522a[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24522a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24522a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24522a[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24522a[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24522a[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f24522a[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: a */
    public static Stopwatch m18969a() {
        return new Stopwatch().m18962e();
    }

    /* renamed from: b */
    public static Stopwatch m18966b() {
        return new Stopwatch();
    }

    /* renamed from: c */
    public final long m18964c() {
        return this.f24519b ? (this.f24518a.mo18910a() - this.f24521d) + this.f24520c : this.f24520c;
    }

    /* renamed from: d */
    public boolean m18963d() {
        return this.f24519b;
    }

    /* renamed from: e */
    public Stopwatch m18962e() {
        Preconditions.m19018b(!this.f24519b, "This stopwatch is already running.");
        this.f24519b = true;
        this.f24521d = this.f24518a.mo18910a();
        return this;
    }

    /* renamed from: f */
    public Stopwatch m18961f() {
        long a = this.f24518a.mo18910a();
        Preconditions.m19018b(this.f24519b, "This stopwatch is already stopped.");
        this.f24519b = false;
        this.f24520c += a - this.f24521d;
        return this;
    }

    public String toString() {
        long c = m18964c();
        TimeUnit a = m18968a(c);
        double convert = c / TimeUnit.NANOSECONDS.convert(1L, a);
        return Platform.m19042a(convert) + " " + m18967a(a);
    }

    /* renamed from: a */
    public static TimeUnit m18968a(long j) {
        if (TimeUnit.DAYS.convert(j, TimeUnit.NANOSECONDS) > 0) {
            return TimeUnit.DAYS;
        }
        if (TimeUnit.HOURS.convert(j, TimeUnit.NANOSECONDS) > 0) {
            return TimeUnit.HOURS;
        }
        if (TimeUnit.MINUTES.convert(j, TimeUnit.NANOSECONDS) > 0) {
            return TimeUnit.MINUTES;
        }
        if (TimeUnit.SECONDS.convert(j, TimeUnit.NANOSECONDS) > 0) {
            return TimeUnit.SECONDS;
        }
        if (TimeUnit.MILLISECONDS.convert(j, TimeUnit.NANOSECONDS) > 0) {
            return TimeUnit.MILLISECONDS;
        }
        if (TimeUnit.MICROSECONDS.convert(j, TimeUnit.NANOSECONDS) > 0) {
            return TimeUnit.MICROSECONDS;
        }
        return TimeUnit.NANOSECONDS;
    }

    /* renamed from: b */
    public long m18965b(TimeUnit timeUnit) {
        return timeUnit.convert(m18964c(), TimeUnit.NANOSECONDS);
    }

    /* renamed from: a */
    public static String m18967a(TimeUnit timeUnit) {
        switch (C34861.f24522a[timeUnit.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "μs";
            case 3:
                return "ms";
            case 4:
                return "s";
            case 5:
                return "min";
            case 6:
                return "h";
            case 7:
                return "d";
            default:
                throw new AssertionError();
        }
    }
}
