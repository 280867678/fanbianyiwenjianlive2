package tencent.p151e4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* renamed from: tencent.e4.c */
/* loaded from: classes.dex */
public class RectSprite extends ShapeSprite {
    @Override // tencent.p151e4.ShapeSprite
    /* renamed from: h */
    public void mo8949h(Canvas canvas, Paint paint) {
        Rect rect = this.f8233p;
        if (rect != null) {
            canvas.drawRect(rect, paint);
        }
    }
}
