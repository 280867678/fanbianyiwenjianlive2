package tencent.p559r8;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: tencent.r8.a */
/* loaded from: classes.dex */
public final class AbsoluteCornerSize implements CornerSize {

    /* renamed from: a */
    public final float f19609a;

    public AbsoluteCornerSize(float f) {
        this.f19609a = f;
    }

    @Override // tencent.p559r8.CornerSize
    /* renamed from: a */
    public float mo3851a(RectF rectF) {
        return this.f19609a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbsoluteCornerSize) && this.f19609a == ((AbsoluteCornerSize) obj).f19609a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f19609a)});
    }
}
