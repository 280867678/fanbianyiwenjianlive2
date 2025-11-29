package kotlin.time;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

@ExperimentalTime
/* renamed from: kotlin.time.MonotonicTimeSource */
/* loaded from: classes.dex */
public final class MonoTimeSource extends AbstractLongTimeSource implements TimeSource {
    @NotNull

    /* renamed from: b */
    public static final MonoTimeSource f40974b = new MonoTimeSource();

    public MonoTimeSource() {
        super(TimeUnit.NANOSECONDS);
    }

    @NotNull
    public String toString() {
        return "TimeSource(System.nanoTime())";
    }
}
