package android.support.p036v7.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.p036v7.widget.RoundRectDrawableWithShadow;

/* renamed from: android.support.v7.widget.ab */
/* loaded from: classes.dex */
class CardViewApi17Impl extends CardViewBaseImpl {
    @Override // android.support.p036v7.widget.CardViewBaseImpl, android.support.p036v7.widget.CardViewImpl
    /* renamed from: a */
    public void mo22380a() {
        RoundRectDrawableWithShadow.f4039a = new RoundRectDrawableWithShadow.AbstractC0760a() { // from class: android.support.v7.widget.ab.1
            @Override // android.support.p036v7.widget.RoundRectDrawableWithShadow.AbstractC0760a
            /* renamed from: a */
            public void mo22098a(Canvas canvas, RectF rectF, float f, Paint paint) {
                canvas.drawRoundRect(rectF, f, f, paint);
            }
        };
    }
}
