package com.github.ybq.android.spinkit.sprite;

import android.graphics.Canvas;
import android.graphics.Rect;

public abstract class CircleLayoutContainer extends SpriteContainer {
    public void drawChild(Canvas canvas) {
        for (int i = 0; i < getChildCount(); i++) {
            Sprite childAt = getChildAt(i);
            int save = canvas.save();
            canvas.rotate((float) ((i * 360) / getChildCount()), (float) getBounds().centerX(), (float) getBounds().centerY());
            childAt.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        rect = clipSquare(rect);
        double width = (double) rect.width();
        Double.isNaN(width);
        width = (width * 3.141592653589793d) / 3.5999999046325684d;
        double childCount = (double) getChildCount();
        Double.isNaN(childCount);
        int i = (int) (width / childCount);
        int centerX = rect.centerX() - i;
        int centerX2 = rect.centerX() + i;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            Sprite childAt = getChildAt(i2);
            int i3 = rect.top;
            childAt.setDrawBounds(centerX, i3, centerX2, (i * 2) + i3);
        }
    }
}
