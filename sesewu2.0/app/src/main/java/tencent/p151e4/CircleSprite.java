package tencent.p151e4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* renamed from: tencent.e4.b */
/* loaded from: classes.dex */
public class CircleSprite extends ShapeSprite {
    @Override // tencent.p151e4.ShapeSprite
    /* renamed from: h */
    public void mo8949h(Canvas canvas, Paint paint) {
        Rect rect = this.f8233p;
        if (rect != null) {
            canvas.drawCircle(this.f8233p.centerX(), this.f8233p.centerY(), Math.min(rect.width(), this.f8233p.height()) / 2, paint);
        }
    }
}
