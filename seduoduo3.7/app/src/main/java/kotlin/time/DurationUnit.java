package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationUnitKt;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.time.DurationUnitKt__DurationUnitKt */
/* loaded from: classes.dex */
public class DurationUnit extends DurationUnitJvm {
    @ExperimentalTime
    @NotNull
    /* renamed from: a */
    public static final String m3637a(@NotNull TimeUnit shortName) {
        Intrinsics.m3923c(shortName, "$this$shortName");
        switch (DurationUnitKt.WhenMappings.f40969a[shortName.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "us";
            case 3:
                return "ms";
            case 4:
                return "s";
            case 5:
                return "m";
            case 6:
                return "h";
            case 7:
                return "d";
            default:
                throw new IllegalStateException(("Unknown unit: " + shortName).toString());
        }
    }
}
