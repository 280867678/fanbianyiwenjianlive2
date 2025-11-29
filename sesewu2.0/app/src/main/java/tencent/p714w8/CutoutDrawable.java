package tencent.p714w8;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;

/* renamed from: tencent.w8.g */
/* loaded from: classes.dex */
public class CutoutDrawable extends MaterialShapeDrawable {

    /* renamed from: A */
    public int f23612A;

    /* renamed from: y */
    public final Paint f23613y;

    /* renamed from: z */
    public final RectF f23614z;

    public CutoutDrawable() {
        this(null);
    }

    /* renamed from: C */
    public void m1827C(float f, float f2, float f3, float f4) {
        RectF rectF = this.f23614z;
        if (f != rectF.left || f2 != rectF.top || f3 != rectF.right || f4 != rectF.bottom) {
            rectF.set(f, f2, f3, f4);
            invalidateSelf();
        }
    }

    @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            View view = (View) callback;
            if (view.getLayerType() != 2) {
                view.setLayerType(2, null);
            }
        } else {
            this.f23612A = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        }
        super.draw(canvas);
        canvas.drawRect(this.f23614z, this.f23613y);
        if (!(getCallback() instanceof View)) {
            canvas.restoreToCount(this.f23612A);
        }
    }

    public CutoutDrawable(ShapeAppearanceModel lVar) {
        super(lVar == null ? new ShapeAppearanceModel() : lVar);
        Paint paint = new Paint(1);
        this.f23613y = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f23614z = new RectF();
    }
}
