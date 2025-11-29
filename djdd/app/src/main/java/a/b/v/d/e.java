package a.b.v.d;

import a.b.a.g0;
import a.b.v.l.q;
import android.graphics.PointF;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: PathSegment.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final PointF f348a;

    /* renamed from: b  reason: collision with root package name */
    private final float f349b;

    /* renamed from: c  reason: collision with root package name */
    private final PointF f350c;

    /* renamed from: d  reason: collision with root package name */
    private final float f351d;

    public e(@g0 PointF pointF, float f2, @g0 PointF pointF2, float f3) {
        this.f348a = (PointF) q.a(pointF, "start == null");
        this.f349b = f2;
        this.f350c = (PointF) q.a(pointF2, "end == null");
        this.f351d = f3;
    }

    @g0
    public PointF a() {
        return this.f350c;
    }

    public float b() {
        return this.f351d;
    }

    @g0
    public PointF c() {
        return this.f348a;
    }

    public float d() {
        return this.f349b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f349b, eVar.f349b) == 0 && Float.compare(this.f351d, eVar.f351d) == 0 && this.f348a.equals(eVar.f348a) && this.f350c.equals(eVar.f350c);
    }

    public int hashCode() {
        int hashCode = this.f348a.hashCode() * 31;
        float f2 = this.f349b;
        int i2 = 0;
        int floatToIntBits = (((hashCode + (f2 != CropImageView.DEFAULT_ASPECT_RATIO ? Float.floatToIntBits(f2) : 0)) * 31) + this.f350c.hashCode()) * 31;
        float f3 = this.f351d;
        if (f3 != CropImageView.DEFAULT_ASPECT_RATIO) {
            i2 = Float.floatToIntBits(f3);
        }
        return floatToIntBits + i2;
    }

    public String toString() {
        return "PathSegment{start=" + this.f348a + ", startFraction=" + this.f349b + ", end=" + this.f350c + ", endFraction=" + this.f351d + '}';
    }
}
