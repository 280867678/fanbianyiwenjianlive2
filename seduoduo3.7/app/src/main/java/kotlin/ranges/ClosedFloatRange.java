package kotlin.ranges;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Ranges.kt */
/* loaded from: classes.dex */
public final class ClosedFloatRange implements ClosedFloatingPointRange<Float> {

    /* renamed from: a */
    public final float f40633a;

    /* renamed from: b */
    public final float f40634b;

    /* renamed from: b */
    public boolean m3852b() {
        return this.f40633a > this.f40634b;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof ClosedFloatRange) {
            if (!m3852b() || !((ClosedFloatRange) obj).m3852b()) {
                ClosedFloatRange closedFloatRange = (ClosedFloatRange) obj;
                if (!(this.f40633a == closedFloatRange.f40633a && this.f40634b == closedFloatRange.f40634b)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (m3852b()) {
            return -1;
        }
        return (Float.valueOf(this.f40633a).hashCode() * 31) + Float.valueOf(this.f40634b).hashCode();
    }

    @NotNull
    public String toString() {
        return this.f40633a + ".." + this.f40634b;
    }

    @Override // kotlin.ranges.Range
    @NotNull
    /* renamed from: a */
    public Float mo3832a() {
        return Float.valueOf(this.f40633a);
    }

    @Override // kotlin.ranges.Range
    @NotNull
    /* renamed from: e */
    public Float mo3831e() {
        return Float.valueOf(this.f40634b);
    }
}
