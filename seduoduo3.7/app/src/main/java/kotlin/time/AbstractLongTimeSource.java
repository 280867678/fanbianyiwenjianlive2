package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TimeSources.kt */
@ExperimentalTime
/* loaded from: classes.dex */
public abstract class AbstractLongTimeSource implements TimeSource {
    @NotNull

    /* renamed from: a */
    public final TimeUnit f40963a;

    /* compiled from: TimeSources.kt */
    /* loaded from: classes.dex */
    private static final class LongTimeMark extends TimeMark {
    }

    public AbstractLongTimeSource(@NotNull TimeUnit unit) {
        Intrinsics.m3923c(unit, "unit");
        this.f40963a = unit;
    }
}
