package androidx.cardview.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.RoundRectDrawableWithShadow;

@RequiresApi(17)
/* renamed from: androidx.cardview.widget.a */
/* loaded from: classes.dex */
class CardViewApi17Impl extends CardViewBaseImpl {
    @Override // androidx.cardview.widget.CardViewBaseImpl, androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo37209a() {
        RoundRectDrawableWithShadow.f1892a = new RoundRectDrawableWithShadow.AbstractC0300a() { // from class: androidx.cardview.widget.a.1
            @Override // androidx.cardview.widget.RoundRectDrawableWithShadow.AbstractC0300a
            /* renamed from: a */
            public void mo37165a(Canvas canvas, RectF rectF, float f, Paint paint) {
                canvas.drawRoundRect(rectF, f, f, paint);
            }
        };
    }
}
