package androidx.core.graphics;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.core.i.i;

/* compiled from: PathSegment.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final PointF f914a;

    /* renamed from: b  reason: collision with root package name */
    private final float f915b;

    /* renamed from: c  reason: collision with root package name */
    private final PointF f916c;

    /* renamed from: d  reason: collision with root package name */
    private final float f917d;

    public h(@NonNull PointF pointF, float f, @NonNull PointF pointF2, float f2) {
        this.f914a = (PointF) i.a(pointF, "start == null");
        this.f915b = f;
        this.f916c = (PointF) i.a(pointF2, "end == null");
        this.f917d = f2;
    }

    @NonNull
    public PointF a() {
        return this.f916c;
    }

    public float b() {
        return this.f917d;
    }

    @NonNull
    public PointF c() {
        return this.f914a;
    }

    public float d() {
        return this.f915b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Float.compare(this.f915b, hVar.f915b) == 0 && Float.compare(this.f917d, hVar.f917d) == 0 && this.f914a.equals(hVar.f914a) && this.f916c.equals(hVar.f916c);
    }

    public int hashCode() {
        int hashCode = this.f914a.hashCode() * 31;
        float f = this.f915b;
        int i = 0;
        int floatToIntBits = (((hashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.f916c.hashCode()) * 31;
        float f2 = this.f917d;
        if (f2 != 0.0f) {
            i = Float.floatToIntBits(f2);
        }
        return floatToIntBits + i;
    }

    public String toString() {
        return "PathSegment{start=" + this.f914a + ", startFraction=" + this.f915b + ", end=" + this.f916c + ", endFraction=" + this.f917d + '}';
    }
}
