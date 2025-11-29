package tencent.p707w1;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* renamed from: tencent.w1.c */
/* loaded from: classes.dex */
public class DefaultRightSlider extends Slider {
    @Override // tencent.p707w1.Slider
    /* renamed from: a */
    public Path mo1934a(TxtChar iVar, Path path) {
        if (iVar == null) {
            return null;
        }
        path.reset();
        path.moveTo(iVar.f23193f, iVar.f23194g + this.f23187e);
        path.lineTo(iVar.f23193f, iVar.f23194g);
        path.lineTo(iVar.f23193f + this.f23187e, iVar.f23194g);
        int i = iVar.f23193f;
        int i2 = iVar.f23194g;
        int i3 = this.f23187e;
        path.addArc(new RectF(new Rect(i, i2, (i3 * 2) + i, (i3 * 2) + i2)), -90.0f, 270.0f);
        return path;
    }

    @Override // tencent.p707w1.Slider
    /* renamed from: b */
    public float mo1933b(float f) {
        return (this.f23183a + f) - 5.0f;
    }

    @Override // tencent.p707w1.Slider
    /* renamed from: c */
    public float mo1932c(float f) {
        return (this.f23185c + f) - 5.0f;
    }
}
