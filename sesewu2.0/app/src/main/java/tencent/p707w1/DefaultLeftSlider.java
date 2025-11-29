package tencent.p707w1;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* renamed from: tencent.w1.b */
/* loaded from: classes.dex */
public class DefaultLeftSlider extends Slider {
    @Override // tencent.p707w1.Slider
    /* renamed from: a */
    public Path mo1934a(TxtChar iVar, Path path) {
        if (iVar == null) {
            return null;
        }
        path.reset();
        path.moveTo(iVar.f23192e, iVar.f23194g);
        path.lineTo(iVar.f23192e, iVar.f23194g + this.f23187e);
        int i = iVar.f23192e;
        int i2 = this.f23187e;
        int i3 = iVar.f23194g;
        path.addArc(new RectF(new Rect(i - (i2 * 2), i3, i, (i2 * 2) + i3)), 0.0f, 270.0f);
        path.lineTo(iVar.f23192e, iVar.f23194g);
        return path;
    }

    @Override // tencent.p707w1.Slider
    /* renamed from: b */
    public float mo1933b(float f) {
        return this.f23184b + f + 5.0f;
    }

    @Override // tencent.p707w1.Slider
    /* renamed from: c */
    public float mo1932c(float f) {
        return (this.f23185c + f) - 5.0f;
    }
}
