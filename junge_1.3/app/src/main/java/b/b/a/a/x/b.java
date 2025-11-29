package b.b.a.a.x;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: a  reason: collision with root package name */
    public final c f2340a;

    /* renamed from: b  reason: collision with root package name */
    public final float f2341b;

    public b(float f2, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f2340a;
            f2 += ((b) cVar).f2341b;
        }
        this.f2340a = cVar;
        this.f2341b = f2;
    }

    @Override // b.b.a.a.x.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f2340a.a(rectF) + this.f2341b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f2340a.equals(bVar.f2340a) && this.f2341b == bVar.f2341b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2340a, Float.valueOf(this.f2341b)});
    }
}
