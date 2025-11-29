package tencent.p559r8;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: tencent.r8.b */
/* loaded from: classes.dex */
public final class AdjustedCornerSize implements CornerSize {

    /* renamed from: a */
    public final CornerSize f19610a;

    /* renamed from: b */
    public final float f19611b;

    public AdjustedCornerSize(float f, CornerSize cVar) {
        while (cVar instanceof AdjustedCornerSize) {
            cVar = ((AdjustedCornerSize) cVar).f19610a;
            f += ((AdjustedCornerSize) cVar).f19611b;
        }
        this.f19610a = cVar;
        this.f19611b = f;
    }

    @Override // tencent.p559r8.CornerSize
    /* renamed from: a */
    public float mo3851a(RectF rectF) {
        return Math.max(0.0f, this.f19610a.mo3851a(rectF) + this.f19611b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdjustedCornerSize)) {
            return false;
        }
        AdjustedCornerSize bVar = (AdjustedCornerSize) obj;
        return this.f19610a.equals(bVar.f19610a) && this.f19611b == bVar.f19611b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19610a, Float.valueOf(this.f19611b)});
    }
}
