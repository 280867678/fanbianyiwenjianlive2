package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;

/* compiled from: CircleLayoutContainer.java */
/* renamed from: y9  reason: default package */
/* loaded from: classes.dex */
public abstract class y9 extends ea {
    @Override // defpackage.ea
    public void b(Canvas canvas) {
        for (int i = 0; i < r(); i++) {
            da h = h(i);
            int save = canvas.save();
            canvas.rotate((i * 360) / r(), getBounds().centerX(), getBounds().centerY());
            h.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ea, defpackage.da, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect a = a(rect);
        int width = (int) (((a.width() * 3.141592653589793d) / 3.5999999046325684d) / r());
        int centerX = a.centerX() - width;
        int centerX2 = a.centerX() + width;
        for (int i = 0; i < r(); i++) {
            da h = h(i);
            int i2 = a.top;
            h.a(centerX, i2, centerX2, (width * 2) + i2);
        }
    }
}
