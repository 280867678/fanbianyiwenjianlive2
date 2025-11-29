package kotlin.time;

import org.jetbrains.annotations.NotNull;

/* compiled from: TimeSource.kt */
@ExperimentalTime
/* loaded from: classes.dex */
public interface TimeSource {
    @NotNull

    /* renamed from: a */
    public static final Companion f40975a = Companion.f40976a;

    /* compiled from: TimeSource.kt */
    /* loaded from: classes.dex */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f40976a = new Companion();
    }

    /* compiled from: TimeSource.kt */
    /* loaded from: classes.dex */
    public static final class Monotonic implements TimeSource {
        @NotNull

        /* renamed from: a */
        public static final Monotonic f40977a = new Monotonic();

        /* renamed from: b */
        public final /* synthetic */ MonoTimeSource f40978b = MonoTimeSource.f40974b;

        @NotNull
        public String toString() {
            return MonoTimeSource.f40974b.toString();
        }
    }
}
