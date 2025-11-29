package com.github.ybq.android.spinkit.p186b;

import android.graphics.Canvas;
import android.graphics.Rect;

/* renamed from: com.github.ybq.android.spinkit.b.a */
/* loaded from: classes4.dex */
public abstract class AbstractC5859a extends AbstractC5876g {
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g
    /* renamed from: a */
    public void mo51314a(Canvas canvas) {
        for (int i = 0; i < m51317c(); i++) {
            AbstractC5864f h = m51316h(i);
            int save = canvas.save();
            canvas.rotate((i * 360) / m51317c(), getBounds().centerX(), getBounds().centerY());
            h.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.github.ybq.android.spinkit.p186b.AbstractC5876g, com.github.ybq.android.spinkit.p186b.AbstractC5864f, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect b = m51371b(rect);
        double width = b.width();
        Double.isNaN(width);
        double c = m51317c();
        Double.isNaN(c);
        int i = (int) (((width * 3.141592653589793d) / 3.5999999046325684d) / c);
        int centerX = b.centerX() - i;
        int centerX2 = b.centerX() + i;
        for (int i2 = 0; i2 < m51317c(); i2++) {
            m51316h(i2).m51375a(centerX, b.top, centerX2, b.top + (i * 2));
        }
    }
}
