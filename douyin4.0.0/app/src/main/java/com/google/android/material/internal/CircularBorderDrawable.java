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
    private static final float f24420f = 1.3333f;
    @Dimension

    /* renamed from: e */
    float f24425e;
    @ColorInt

    /* renamed from: g */
    private int f24426g;
    @ColorInt

    /* renamed from: h */
    private int f24427h;
    @ColorInt

    /* renamed from: i */
    private int f24428i;
    @ColorInt

    /* renamed from: j */
    private int f24429j;

    /* renamed from: k */
    private ColorStateList f24430k;
    @ColorInt

    /* renamed from: l */
    private int f24431l;
    @FloatRange(from = 0.0d, m43839to = 360.0d)

    /* renamed from: n */
    private float f24433n;

    /* renamed from: b */
    final Rect f24422b = new Rect();

    /* renamed from: c */
    final RectF f24423c = new RectF();

    /* renamed from: d */
    final C4294a f24424d = new C4294a();

    /* renamed from: m */
    private boolean f24432m = true;

    /* renamed from: a */
    final Paint f24421a = new Paint(1);

    public CircularBorderDrawable() {
        this.f24421a.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        return this.f24424d;
    }

    /* renamed from: a */
    public void m17339a(@ColorInt int i, @ColorInt int i2, @ColorInt int i3, @ColorInt int i4) {
        this.f24426g = i;
        this.f24427h = i2;
        this.f24428i = i3;
        this.f24429j = i4;
    }

    /* renamed from: a */
    public void m17340a(@Dimension float f) {
        if (this.f24425e != f) {
            this.f24425e = f;
            this.f24421a.setStrokeWidth(f * f24420f);
            this.f24432m = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f24432m) {
            this.f24421a.setShader(m17341a());
            this.f24432m = false;
        }
        float strokeWidth = this.f24421a.getStrokeWidth() / 2.0f;
        RectF rectF = this.f24423c;
        copyBounds(this.f24422b);
        rectF.set(this.f24422b);
        rectF.left += strokeWidth;
        rectF.top += strokeWidth;
        rectF.right -= strokeWidth;
        rectF.bottom -= strokeWidth;
        canvas.save();
        canvas.rotate(this.f24433n, rectF.centerX(), rectF.centerY());
        canvas.drawOval(rectF, this.f24421a);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int round = Math.round(this.f24425e);
        rect.set(round, round, round, round);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, m43838to = 255) int i) {
        this.f24421a.setAlpha(i);
        invalidateSelf();
    }

    /* renamed from: a */
    public void m17338a(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f24431l = colorStateList.getColorForState(getState(), this.f24431l);
        }
        this.f24430k = colorStateList;
        this.f24432m = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f24421a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f24425e > 0.0f ? -3 : -2;
    }

    /* renamed from: b */
    public final void m17337b(float f) {
        if (f != this.f24433n) {
            this.f24433n = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f24432m = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f24430k;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f24430k;
        if (!(colorStateList == null || (colorForState = colorStateList.getColorForState(iArr, this.f24431l)) == this.f24431l)) {
            this.f24432m = true;
            this.f24431l = colorForState;
        }
        if (this.f24432m) {
            invalidateSelf();
        }
        return this.f24432m;
    }

    /* renamed from: a */
    private Shader m17341a() {
        Rect rect = this.f24422b;
        copyBounds(rect);
        float height = this.f24425e / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{ColorUtils.m39549a(this.f24426g, this.f24431l), ColorUtils.m39549a(this.f24427h, this.f24431l), ColorUtils.m39549a(ColorUtils.m39529c(this.f24427h, 0), this.f24431l), ColorUtils.m39549a(ColorUtils.m39529c(this.f24429j, 0), this.f24431l), ColorUtils.m39549a(this.f24429j, this.f24431l), ColorUtils.m39549a(this.f24428i, this.f24431l)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP);
    }

    /* compiled from: CircularBorderDrawable.java */
    /* renamed from: com.google.android.material.internal.a$a */
    /* loaded from: classes.dex */
    private class C4294a extends Drawable.ConstantState {
        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        private C4294a() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return CircularBorderDrawable.this;
        }
    }
}
