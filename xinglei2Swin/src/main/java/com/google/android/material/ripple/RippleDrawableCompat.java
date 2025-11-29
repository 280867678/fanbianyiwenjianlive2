package com.google.android.material.ripple;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.ConstantState;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.core.graphics.drawable.TintAwareDrawable;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;

@RestrictTo({Scope.LIBRARY_GROUP})
public class RippleDrawableCompat extends Drawable implements Shapeable, TintAwareDrawable {
    private RippleDrawableCompat$RippleDrawableCompatState drawableState;

    public boolean isStateful() {
        return true;
    }

    public RippleDrawableCompat(ShapeAppearanceModel shapeAppearanceModel) {
        this(new RippleDrawableCompat$RippleDrawableCompatState(new MaterialShapeDrawable(shapeAppearanceModel)));
    }

    private RippleDrawableCompat(RippleDrawableCompat$RippleDrawableCompatState rippleDrawableCompat$RippleDrawableCompatState) {
        this.drawableState = rippleDrawableCompat$RippleDrawableCompatState;
    }

    public void setTint(@ColorInt int i) {
        this.drawableState.delegate.setTint(i);
    }

    public void setTintMode(@Nullable Mode mode) {
        this.drawableState.delegate.setTintMode(mode);
    }

    public void setTintList(@Nullable ColorStateList colorStateList) {
        this.drawableState.delegate.setTintList(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this.drawableState.delegate.setShapeAppearanceModel(shapeAppearanceModel);
    }

    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.drawableState.delegate.getShapeAppearanceModel();
    }

    protected boolean onStateChange(@NonNull int[] iArr) {
        boolean onStateChange = super.onStateChange(iArr);
        if (this.drawableState.delegate.setState(iArr)) {
            onStateChange = true;
        }
        iArr = RippleUtils.shouldDrawRippleCompat(iArr);
        RippleDrawableCompat$RippleDrawableCompatState rippleDrawableCompat$RippleDrawableCompatState = this.drawableState;
        if (rippleDrawableCompat$RippleDrawableCompatState.shouldDrawDelegate == iArr) {
            return onStateChange;
        }
        rippleDrawableCompat$RippleDrawableCompatState.shouldDrawDelegate = iArr;
        return true;
    }

    public void draw(Canvas canvas) {
        RippleDrawableCompat$RippleDrawableCompatState rippleDrawableCompat$RippleDrawableCompatState = this.drawableState;
        if (rippleDrawableCompat$RippleDrawableCompatState.shouldDrawDelegate) {
            rippleDrawableCompat$RippleDrawableCompatState.delegate.draw(canvas);
        }
    }

    protected void onBoundsChange(@NonNull Rect rect) {
        super.onBoundsChange(rect);
        this.drawableState.delegate.setBounds(rect);
    }

    @Nullable
    public ConstantState getConstantState() {
        return this.drawableState;
    }

    @NonNull
    public RippleDrawableCompat mutate() {
        this.drawableState = new RippleDrawableCompat$RippleDrawableCompatState(this.drawableState);
        return this;
    }

    public void setAlpha(int i) {
        this.drawableState.delegate.setAlpha(i);
    }

    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.drawableState.delegate.setColorFilter(colorFilter);
    }

    public int getOpacity() {
        return this.drawableState.delegate.getOpacity();
    }
}
