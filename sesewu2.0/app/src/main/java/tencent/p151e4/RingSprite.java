package tencent.p151e4;

import android.graphics.Canvas;
import android.graphics.Paint;

/* renamed from: tencent.e4.d */
/* loaded from: classes.dex */
public class RingSprite extends ShapeSprite {
    @Override // tencent.p151e4.ShapeSprite
    /* renamed from: h */
    public void mo8949h(Canvas canvas, Paint paint) {
        if (this.f8233p != null) {
            paint.setStyle(Paint.Style.STROKE);
            int min = Math.min(this.f8233p.width(), this.f8233p.height()) / 2;
            paint.setStrokeWidth(min / 12);
            canvas.drawCircle(this.f8233p.centerX(), this.f8233p.centerY(), min, paint);
        }
    }
}
