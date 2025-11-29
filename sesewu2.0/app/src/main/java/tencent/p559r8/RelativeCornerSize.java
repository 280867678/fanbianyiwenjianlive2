package tencent.p559r8;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: tencent.r8.j */
/* loaded from: classes.dex */
public final class RelativeCornerSize implements CornerSize {

    /* renamed from: a */
    public final float f19661a;

    public RelativeCornerSize(float f) {
        this.f19661a = f;
    }

    @Override // tencent.p559r8.CornerSize
    /* renamed from: a */
    public float mo3851a(RectF rectF) {
        return rectF.height() * this.f19661a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RelativeCornerSize) && this.f19661a == ((RelativeCornerSize) obj).f19661a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f19661a)});
    }
}
