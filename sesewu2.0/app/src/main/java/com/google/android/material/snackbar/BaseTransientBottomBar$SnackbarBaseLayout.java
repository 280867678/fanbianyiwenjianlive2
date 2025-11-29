package com.google.android.material.snackbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p621t8.AbstractC5434b;
import tencent.p621t8.AbstractC5435c;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class BaseTransientBottomBar$SnackbarBaseLayout extends FrameLayout {

    /* renamed from: h */
    public static final View.OnTouchListener f2366h = new View$OnTouchListenerC0422a();

    /* renamed from: a */
    public AbstractC5435c f2367a;

    /* renamed from: b */
    public AbstractC5434b f2368b;

    /* renamed from: c */
    public int f2369c;

    /* renamed from: d */
    public final float f2370d;

    /* renamed from: e */
    public final float f2371e;

    /* renamed from: f */
    public ColorStateList f2372f;

    /* renamed from: g */
    public PorterDuff.Mode f2373g;

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout$a */
    /* loaded from: classes.dex */
    public static class View$OnTouchListenerC0422a implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public BaseTransientBottomBar$SnackbarBaseLayout(Context context, AttributeSet attributeSet) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C5582a.f21230T);
        if (obtainStyledAttributes.hasValue(6)) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            setElevation(obtainStyledAttributes.getDimensionPixelSize(6, 0));
        }
        this.f2369c = obtainStyledAttributes.getInt(2, 0);
        this.f2370d = obtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(AnimatorSetCompat.m2368M(context2, obtainStyledAttributes, 4));
        setBackgroundTintMode(AnimatorSetCompat.m2335j0(obtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f2371e = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        setOnTouchListener(f2366h);
        setFocusable(true);
        if (getBackground() == null) {
            float dimension = getResources().getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setColor(AnimatorSetCompat.m2343f0(AnimatorSetCompat.m2369L(this, R.attr.colorSurface), AnimatorSetCompat.m2369L(this, R.attr.colorOnSurface), getBackgroundOverlayColorAlpha()));
            ColorStateList colorStateList = this.f2372f;
            if (colorStateList != null) {
                gradientDrawable.setTintList(colorStateList);
            }
            AtomicInteger atomicInteger2 = ViewCompat.f15283a;
            setBackground(gradientDrawable);
        }
    }

    public float getActionTextColorAlpha() {
        return this.f2371e;
    }

    public int getAnimationMode() {
        return this.f2369c;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f2370d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC5434b bVar = this.f2368b;
        if (bVar != null) {
            bVar.onViewAttachedToWindow(this);
        }
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC5434b bVar = this.f2368b;
        if (bVar != null) {
            bVar.onViewDetachedFromWindow(this);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        AbstractC5435c cVar = this.f2367a;
        if (cVar != null) {
            cVar.m3361a(this, i, i2, i3, i4);
        }
    }

    public void setAnimationMode(int i) {
        this.f2369c = i;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!(drawable == null || this.f2372f == null)) {
            drawable = drawable.mutate();
            drawable.setTintList(this.f2372f);
            drawable.setTintMode(this.f2373g);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f2372f = colorStateList;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            mutate.setTintList(colorStateList);
            mutate.setTintMode(this.f2373g);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f2373g = mode;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            mutate.setTintMode(mode);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    public void setOnAttachStateChangeListener(AbstractC5434b bVar) {
        this.f2368b = bVar;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f2366h);
        super.setOnClickListener(onClickListener);
    }

    public void setOnLayoutChangeListener(AbstractC5435c cVar) {
        this.f2367a = cVar;
    }
}
