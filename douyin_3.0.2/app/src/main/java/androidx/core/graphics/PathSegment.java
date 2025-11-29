package androidx.core.graphics;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.core.p029h.Preconditions;

/* renamed from: androidx.core.graphics.e */
/* loaded from: classes.dex */
public final class PathSegment {

    /* renamed from: a */
    private final PointF f3445a;

    /* renamed from: b */
    private final float f3446b;

    /* renamed from: c */
    private final PointF f3447c;

    /* renamed from: d */
    private final float f3448d;

    public PathSegment(@NonNull PointF pointF, float f, @NonNull PointF pointF2, float f2) {
        this.f3445a = (PointF) Preconditions.m35563a(pointF, "start == null");
        this.f3446b = f;
        this.f3447c = (PointF) Preconditions.m35563a(pointF2, "end == null");
        this.f3448d = f2;
    }

    @NonNull
    /* renamed from: a */
    public PointF m35642a() {
        return this.f3445a;
    }

    /* renamed from: b */
    public float m35641b() {
        return this.f3446b;
    }

    @NonNull
    /* renamed from: c */
    public PointF m35640c() {
        return this.f3447c;
    }

    /* renamed from: d */
    public float m35639d() {
        return this.f3448d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathSegment)) {
            return false;
        }
        PathSegment eVar = (PathSegment) obj;
        return Float.compare(this.f3446b, eVar.f3446b) == 0 && Float.compare(this.f3448d, eVar.f3448d) == 0 && this.f3445a.equals(eVar.f3445a) && this.f3447c.equals(eVar.f3447c);
    }

    public int hashCode() {
        int hashCode = this.f3445a.hashCode() * 31;
        float f = this.f3446b;
        int i = 0;
        int floatToIntBits = (((hashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.f3447c.hashCode()) * 31;
        float f2 = this.f3448d;
        if (f2 != 0.0f) {
            i = Float.floatToIntBits(f2);
        }
        return floatToIntBits + i;
    }

    public String toString() {
        return "PathSegment{start=" + this.f3445a + ", startFraction=" + this.f3446b + ", end=" + this.f3447c + ", endFraction=" + this.f3448d + '}';
    }
}
