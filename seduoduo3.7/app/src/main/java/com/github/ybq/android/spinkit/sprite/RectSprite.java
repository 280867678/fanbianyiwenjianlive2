package com.github.ybq.android.spinkit.sprite;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes.dex */
public class RectSprite extends ShapeSprite {
    @Override // com.github.ybq.android.spinkit.sprite.ShapeSprite
    /* renamed from: a */
    public void mo31250a(Canvas canvas, Paint paint) {
        if (m31244b() != null) {
            canvas.drawRect(m31244b(), paint);
        }
    }

    @Override // com.github.ybq.android.spinkit.sprite.Sprite
    /* renamed from: p */
    public ValueAnimator mo31184p() {
        return null;
    }
}
