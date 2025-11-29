package com.github.ybq.android.spinkit.sprite;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes.dex */
public class RingSprite extends ShapeSprite {
    @Override // com.github.ybq.android.spinkit.sprite.ShapeSprite
    /* renamed from: a */
    public void mo31250a(Canvas canvas, Paint paint) {
        if (m31244b() != null) {
            paint.setStyle(Paint.Style.STROKE);
            int min = Math.min(m31244b().width(), m31244b().height()) / 2;
            paint.setStrokeWidth(min / 12);
            canvas.drawCircle(m31244b().centerX(), m31244b().centerY(), min, paint);
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite
    /* renamed from: p */
    public ValueAnimator mo31184p() {
        return null;
    }
}
