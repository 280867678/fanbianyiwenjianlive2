package kotlin.ranges;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Ranges.kt */
/* loaded from: classes.dex */
public final class ClosedDoubleRange implements ClosedFloatingPointRange<Double> {

    /* renamed from: a */
    public final double f40631a;

    /* renamed from: b */
    public final double f40632b;

    /* renamed from: b */
    public boolean m3853b() {
        return this.f40631a > this.f40632b;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof ClosedDoubleRange) {
            if (!m3853b() || !((ClosedDoubleRange) obj).m3853b()) {
                ClosedDoubleRange closedDoubleRange = (ClosedDoubleRange) obj;
                if (!(this.f40631a == closedDoubleRange.f40631a && this.f40632b == closedDoubleRange.f40632b)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (m3853b()) {
            return -1;
        }
        return (Double.valueOf(this.f40631a).hashCode() * 31) + Double.valueOf(this.f40632b).hashCode();
    }

    @NotNull
    public String toString() {
        return this.f40631a + ".." + this.f40632b;
    }

    @Override // kotlin.ranges.Range
    @NotNull
    /* renamed from: a */
    public Double mo3832a() {
        return Double.valueOf(this.f40631a);
    }

    @Override // kotlin.ranges.Range
    @NotNull
    /* renamed from: e */
    public Double mo3831e() {
        return Double.valueOf(this.f40632b);
    }
}
