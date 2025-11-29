package com.google.android.material.internal;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.ColorUtils;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.internal.a */
/* loaded from: classes.dex */
public class CircularBorderDrawable extends Drawable {

    /* renamed from: f */
    private static final float f22394f = 1.3333f;
    @Dimension

    /* renamed from: e */
    float f22399e;
    @ColorInt

    /* renamed from: g */
    private int f22400g;
    @ColorInt

    /* renamed from: h */
    private int f22401h;
    @ColorInt

    /* renamed from: i */
    private int f22402i;
    @ColorInt

    /* renamed from: j */
    private int f22403j;

    /* renamed from: k */
    private ColorStateList f22404k;
    @ColorInt

    /* renamed from: l */
    private int f22405l;
    @FloatRange(from = 0.0d, m38906to = 360.0d)

    /* renamed from: n */
    private float f22407n;

    /* renamed from: b */
    final Rect f22396b = new Rect();

    /* renamed from: c */
    final RectF f22397c = new RectF();

    /* renamed from: d */
    final C3931a f22398d = new C3931a();

    /* renamed from: m */
    private boolean f22406m = true;

    /* renamed from: a */
    final Paint f22395a = new Paint(1);

    public CircularBorderDrawable() {
        this.f22395a.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        return this.f22398d;
    }

    /* renamed from: a */
    public void m14754a(@ColorInt int i, @ColorInt int i2, @ColorInt int i3, @ColorInt int i4) {
        this.f22400g = i;
        this.f22401h = i2;
        this.f22402i = i3;
        this.f22403j = i4;
    }

    /* renamed from: a */
    public void m14755a(@Dimension float f) {
        if (this.f22399e != f) {
            this.f22399e = f;
            this.f22395a.setStrokeWidth(f * f22394f);
            this.f22406m = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f22406m) {
            this.f22395a.setShader(m14756a());
            this.f22406m = false;
        }
        float strokeWidth = this.f22395a.getStrokeWidth() / 2.0f;
        RectF rectF = this.f22397c;
        copyBounds(this.f22396b);
        rectF.set(this.f22396b);
        rectF.left += strokeWidth;
        rectF.top += strokeWidth;
        rectF.right -= strokeWidth;
        rectF.bottom -= strokeWidth;
        canvas.save();
        canvas.rotate(this.f22407n, rectF.centerX(), rectF.centerY());
        canvas.drawOval(rectF, this.f22395a);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int round = Math.round(this.f22399e);
        rect.set(round, round, round, round);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, m38905to = 255) int i) {
        this.f22395a.setAlpha(i);
        invalidateSelf();
    }

    /* renamed from: a */
    public void m14753a(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f22405l = colorStateList.getColorForState(getState(), this.f22405l);
        }
        this.f22404k = colorStateList;
        this.f22406m = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f22395a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f22399e > 0.0f ? -3 : -2;
    }

    /* renamed from: b */
    public final void m14752b(float f) {
        if (f != this.f22407n) {
            this.f22407n = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f22406m = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f22404k;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f22404k;
        if (!(colorStateList == null || (colorForState = colorStateList.getColorForState(iArr, this.f22405l)) == this.f22405l)) {
            this.f22406m = true;
            this.f22405l = colorForState;
        }
        if (this.f22406m) {
            invalidateSelf();
        }
        return this.f22406m;
    }

    /* renamed from: a */
    private Shader m14756a() {
        Rect rect = this.f22396b;
        copyBounds(rect);
        float height = this.f22399e / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{ColorUtils.m35763a(this.f22400g, this.f22405l), ColorUtils.m35763a(this.f22401h, this.f22405l), ColorUtils.m35763a(ColorUtils.m35743c(this.f22401h, 0), this.f22405l), ColorUtils.m35763a(ColorUtils.m35743c(this.f22403j, 0), this.f22405l), ColorUtils.m35763a(this.f22403j, this.f22405l), ColorUtils.m35763a(this.f22402i, this.f22405l)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP);
    }

    /* compiled from: CircularBorderDrawable.java */
    /* renamed from: com.google.android.material.internal.a$a */
    /* loaded from: classes.dex */
    private class C3931a extends Drawable.ConstantState {
        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        private C3931a() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return CircularBorderDrawable.this;
        }
    }
}
