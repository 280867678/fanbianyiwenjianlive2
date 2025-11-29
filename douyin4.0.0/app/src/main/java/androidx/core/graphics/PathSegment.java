package androidx.core.graphics;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.core.p032h.Preconditions;

/* renamed from: androidx.core.graphics.h */
/* loaded from: classes.dex */
public final class PathSegment {

    /* renamed from: a */
    private final PointF f4819a;

    /* renamed from: b */
    private final float f4820b;

    /* renamed from: c */
    private final PointF f4821c;

    /* renamed from: d */
    private final float f4822d;

    public PathSegment(@NonNull PointF pointF, float f, @NonNull PointF pointF2, float f2) {
        this.f4819a = (PointF) Preconditions.m39338a(pointF, "start == null");
        this.f4820b = f;
        this.f4821c = (PointF) Preconditions.m39338a(pointF2, "end == null");
        this.f4822d = f2;
    }

    @NonNull
    /* renamed from: a */
    public PointF m39417a() {
        return this.f4819a;
    }

    /* renamed from: b */
    public float m39416b() {
        return this.f4820b;
    }

    @NonNull
    /* renamed from: c */
    public PointF m39415c() {
        return this.f4821c;
    }

    /* renamed from: d */
    public float m39414d() {
        return this.f4822d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathSegment)) {
            return false;
        }
        PathSegment hVar = (PathSegment) obj;
        return Float.compare(this.f4820b, hVar.f4820b) == 0 && Float.compare(this.f4822d, hVar.f4822d) == 0 && this.f4819a.equals(hVar.f4819a) && this.f4821c.equals(hVar.f4821c);
    }

    public int hashCode() {
        int hashCode = this.f4819a.hashCode() * 31;
        float f = this.f4820b;
        int i = 0;
        int floatToIntBits = (((hashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.f4821c.hashCode()) * 31;
        float f2 = this.f4822d;
        if (f2 != 0.0f) {
            i = Float.floatToIntBits(f2);
        }
        return floatToIntBits + i;
    }

    public String toString() {
        return "PathSegment{start=" + this.f4819a + ", startFraction=" + this.f4820b + ", end=" + this.f4821c + ", endFraction=" + this.f4822d + '}';
    }
}
