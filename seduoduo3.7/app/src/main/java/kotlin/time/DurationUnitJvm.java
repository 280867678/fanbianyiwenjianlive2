package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.time.DurationUnitKt__DurationUnitJvmKt */
/* loaded from: classes.dex */
public class DurationUnitJvm {
    @ExperimentalTime
    /* renamed from: a */
    public static final double m3638a(double d, @NotNull TimeUnit sourceUnit, @NotNull TimeUnit targetUnit) {
        Intrinsics.m3923c(sourceUnit, "sourceUnit");
        Intrinsics.m3923c(targetUnit, "targetUnit");
        long convert = targetUnit.convert(1L, sourceUnit);
        return convert > 0 ? d * convert : d / sourceUnit.convert(1L, targetUnit);
    }
}
