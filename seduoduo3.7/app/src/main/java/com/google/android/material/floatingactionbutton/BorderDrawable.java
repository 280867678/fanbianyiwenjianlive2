package com.google.android.material.floatingactionbutton;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;

/* loaded from: classes.dex */
public class BorderDrawable extends Drawable {
    @Dimension

    /* renamed from: h */
    public float f22818h;
    @ColorInt

    /* renamed from: i */
    public int f22819i;
    @ColorInt

    /* renamed from: j */
    public int f22820j;
    @ColorInt

    /* renamed from: k */
    public int f22821k;
    @ColorInt

    /* renamed from: l */
    public int f22822l;
    @ColorInt

    /* renamed from: m */
    public int f22823m;

    /* renamed from: o */
    public ShapeAppearanceModel f22825o;
    @Nullable

    /* renamed from: p */
    public ColorStateList f22826p;

    /* renamed from: a */
    public final ShapeAppearancePathProvider f22811a = ShapeAppearancePathProvider.m20075a();

    /* renamed from: c */
    public final Path f22813c = new Path();

    /* renamed from: d */
    public final Rect f22814d = new Rect();

    /* renamed from: e */
    public final RectF f22815e = new RectF();

    /* renamed from: f */
    public final RectF f22816f = new RectF();

    /* renamed from: g */
    public final BorderState f22817g = new BorderState();

    /* renamed from: n */
    public boolean f22824n = true;
    @NonNull

    /* renamed from: b */
    public final Paint f22812b = new Paint(1);

    /* loaded from: classes.dex */
    private class BorderState extends Drawable.ConstantState {
        public BorderState() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            return BorderDrawable.this;
        }
    }

    public BorderDrawable(ShapeAppearanceModel shapeAppearanceModel) {
        this.f22825o = shapeAppearanceModel;
        this.f22812b.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    public void m20844a(@Dimension float f) {
        if (this.f22818h != f) {
            this.f22818h = f;
            this.f22812b.setStrokeWidth(f * 1.3333f);
            this.f22824n = true;
            invalidateSelf();
        }
    }

    @NonNull
    /* renamed from: b */
    public RectF m20840b() {
        this.f22816f.set(getBounds());
        return this.f22816f;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.f22824n) {
            this.f22812b.setShader(m20845a());
            this.f22824n = false;
        }
        float strokeWidth = this.f22812b.getStrokeWidth() / 2.0f;
        copyBounds(this.f22814d);
        this.f22815e.set(this.f22814d);
        float min = Math.min(this.f22825o.m20115k().mo20138a(m20840b()), this.f22815e.width() / 2.0f);
        if (this.f22825o.m20127a(m20840b())) {
            this.f22815e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f22815e, min, min, this.f22812b);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        return this.f22817g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f22818h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        if (this.f22825o.m20127a(m20840b())) {
            outline.setRoundRect(getBounds(), this.f22825o.m20115k().mo20138a(m20840b()));
            return;
        }
        copyBounds(this.f22814d);
        this.f22815e.set(this.f22814d);
        this.f22811a.m20069a(this.f22825o, 1.0f, this.f22815e, this.f22813c);
        if (this.f22813c.isConvex()) {
            outline.setConvexPath(this.f22813c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        if (!this.f22825o.m20127a(m20840b())) {
            return true;
        }
        int round = Math.round(this.f22818h);
        rect.set(round, round, round, round);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f22826p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f22824n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f22826p;
        if (!(colorStateList == null || (colorForState = colorStateList.getColorForState(iArr, this.f22823m)) == this.f22823m)) {
            this.f22824n = true;
            this.f22823m = colorForState;
        }
        if (this.f22824n) {
            invalidateSelf();
        }
        return this.f22824n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int i) {
        this.f22812b.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f22812b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    /* renamed from: a */
    public void m20842a(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f22823m = colorStateList.getColorForState(getState(), this.f22823m);
        }
        this.f22826p = colorStateList;
        this.f22824n = true;
        invalidateSelf();
    }

    /* renamed from: a */
    public void m20843a(@ColorInt int i, @ColorInt int i2, @ColorInt int i3, @ColorInt int i4) {
        this.f22819i = i;
        this.f22820j = i2;
        this.f22821k = i3;
        this.f22822l = i4;
    }

    /* renamed from: a */
    public void m20841a(ShapeAppearanceModel shapeAppearanceModel) {
        this.f22825o = shapeAppearanceModel;
        invalidateSelf();
    }

    @NonNull
    /* renamed from: a */
    public final Shader m20845a() {
        Rect rect = this.f22814d;
        copyBounds(rect);
        float height = this.f22818h / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{ColorUtils.m40047b(this.f22819i, this.f22823m), ColorUtils.m40047b(this.f22820j, this.f22823m), ColorUtils.m40047b(ColorUtils.m40046c(this.f22820j, 0), this.f22823m), ColorUtils.m40047b(ColorUtils.m40046c(this.f22822l, 0), this.f22823m), ColorUtils.m40047b(this.f22822l, this.f22823m), ColorUtils.m40047b(this.f22821k, this.f22823m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP);
    }
}
