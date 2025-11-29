package androidx.core.graphics;

import android.graphics.PointF;

/* loaded from: classes.dex */
public final class PathSegment {

    /* renamed from: a */
    public final PointF f3272a;

    /* renamed from: b */
    public final float f3273b;

    /* renamed from: c */
    public final PointF f3274c;

    /* renamed from: d */
    public final float f3275d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathSegment)) {
            return false;
        }
        PathSegment pathSegment = (PathSegment) obj;
        return Float.compare(this.f3273b, pathSegment.f3273b) == 0 && Float.compare(this.f3275d, pathSegment.f3275d) == 0 && this.f3272a.equals(pathSegment.f3272a) && this.f3274c.equals(pathSegment.f3274c);
    }

    public int hashCode() {
        int hashCode = this.f3272a.hashCode() * 31;
        float f = this.f3273b;
        int i = 0;
        int floatToIntBits = (((hashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.f3274c.hashCode()) * 31;
        float f2 = this.f3275d;
        if (f2 != 0.0f) {
            i = Float.floatToIntBits(f2);
        }
        return floatToIntBits + i;
    }

    public String toString() {
        return "PathSegment{start=" + this.f3272a + ", startFraction=" + this.f3273b + ", end=" + this.f3274c + ", endFraction=" + this.f3275d + '}';
    }
}
