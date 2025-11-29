package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: measureTime.kt */
@ExperimentalTime
/* loaded from: classes.dex */
public final class TimedValue<T> {

    /* renamed from: a */
    public final T f40979a;

    /* renamed from: b */
    public final long f40980b;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimedValue)) {
            return false;
        }
        TimedValue timedValue = (TimedValue) obj;
        return Intrinsics.m3933a(this.f40979a, timedValue.f40979a) && this.f40980b == timedValue.f40980b;
    }

    public int hashCode() {
        T t = this.f40979a;
        int hashCode = t != null ? t.hashCode() : 0;
        long j = this.f40980b;
        return (hashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    @NotNull
    public String toString() {
        return "TimedValue(value=" + this.f40979a + ", duration=" + Duration.m3644i(this.f40980b) + ")";
    }
}
