package com.github.ybq.android.spinkit.sprite;

import android.graphics.Canvas;
import android.graphics.Rect;

/* loaded from: classes.dex */
public abstract class CircleLayoutContainer extends SpriteContainer {
    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer
    /* renamed from: b */
    public void mo31187b(Canvas canvas) {
        for (int i = 0; i < m31189r(); i++) {
            Sprite h = m31190h(i);
            int save = canvas.save();
            canvas.rotate((i * 360) / m31189r(), getBounds().centerX(), getBounds().centerY());
            h.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.SpriteContainer, com.github.ybq.android.spinkit.sprite.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a = m31245a(rect);
        int width = (int) (((a.width() * 3.141592653589793d) / 3.5999999046325684d) / m31189r());
        int centerX = a.centerX() - width;
        int centerX2 = a.centerX() + width;
        for (int i = 0; i < m31189r(); i++) {
            Sprite h = m31190h(i);
            int i2 = a.top;
            h.m31246a(centerX, i2, centerX2, (width * 2) + i2);
        }
    }
}
