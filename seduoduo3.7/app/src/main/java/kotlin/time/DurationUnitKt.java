package kotlin.time;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class DurationUnitKt extends DurationUnit {

    /* loaded from: classes.dex */
    public final /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40969a = new int[TimeUnit.values().length];

        static {
            f40969a[TimeUnit.NANOSECONDS.ordinal()] = 1;
            f40969a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            f40969a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            f40969a[TimeUnit.SECONDS.ordinal()] = 4;
            f40969a[TimeUnit.MINUTES.ordinal()] = 5;
            f40969a[TimeUnit.HOURS.ordinal()] = 6;
            f40969a[TimeUnit.DAYS.ordinal()] = 7;
        }
    }
}
