package tencent.p151e4;

import android.graphics.Canvas;
import android.graphics.Rect;

/* renamed from: tencent.e4.a */
/* loaded from: classes.dex */
public abstract class CircleLayoutContainer extends SpriteContainer {
    @Override // tencent.p151e4.SpriteContainer
    /* renamed from: h */
    public void mo8730h(Canvas canvas) {
        for (int i = 0; i < m8938j(); i++) {
            Sprite i2 = m8939i(i);
            int save = canvas.save();
            canvas.rotate((i * 360) / m8938j(), getBounds().centerX(), getBounds().centerY());
            i2.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // tencent.p151e4.SpriteContainer, tencent.p151e4.Sprite, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a = m8947a(rect);
        int width = (int) (((a.width() * 3.141592653589793d) / 3.5999999046325684d) / m8938j());
        int centerX = a.centerX() - width;
        int centerX2 = a.centerX() + width;
        for (int i = 0; i < m8938j(); i++) {
            Sprite i2 = m8939i(i);
            int i3 = a.top;
            i2.m8946f(centerX, i3, centerX2, (width * 2) + i3);
        }
    }
}
