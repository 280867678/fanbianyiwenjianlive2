package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;

/* loaded from: classes.dex */
public class CutoutDrawable extends MaterialShapeDrawable {

    /* renamed from: A */
    public int f23733A;
    @NonNull

    /* renamed from: y */
    public final Paint f23734y;
    @NonNull

    /* renamed from: z */
    public final RectF f23735z;

    public CutoutDrawable() {
        this(null);
    }

    /* renamed from: E */
    public boolean m19715E() {
        return !this.f23735z.isEmpty();
    }

    /* renamed from: F */
    public void m19714F() {
        m19712a(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* renamed from: G */
    public final void m19713G() {
        this.f23734y.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f23734y.setColor(-1);
        this.f23734y.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    /* renamed from: a */
    public void m19712a(float f, float f2, float f3, float f4) {
        RectF rectF = this.f23735z;
        if (f != rectF.left || f2 != rectF.top || f3 != rectF.right || f4 != rectF.bottom) {
            this.f23735z.set(f, f2, f3, f4);
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        m19708g(canvas);
        super.draw(canvas);
        canvas.drawRect(this.f23735z, this.f23734y);
        m19709f(canvas);
    }

    /* renamed from: f */
    public final void m19709f(@NonNull Canvas canvas) {
        if (!m19710a(getCallback())) {
            canvas.restoreToCount(this.f23733A);
        }
    }

    /* renamed from: g */
    public final void m19708g(@NonNull Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (m19710a(callback)) {
            View view = (View) callback;
            if (view.getLayerType() != 2) {
                view.setLayerType(2, null);
                return;
            }
            return;
        }
        m19707h(canvas);
    }

    /* renamed from: h */
    public final void m19707h(@NonNull Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f23733A = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        } else {
            this.f23733A = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null, 31);
        }
    }

    public CutoutDrawable(@Nullable ShapeAppearanceModel shapeAppearanceModel) {
        super(shapeAppearanceModel == null ? new ShapeAppearanceModel() : shapeAppearanceModel);
        this.f23734y = new Paint(1);
        m19713G();
        this.f23735z = new RectF();
    }

    /* renamed from: a */
    public void m19711a(@NonNull RectF rectF) {
        m19712a(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* renamed from: a */
    public final boolean m19710a(Drawable.Callback callback) {
        return callback instanceof View;
    }
}
