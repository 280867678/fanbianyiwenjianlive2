package com.google.android.material.card;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.cardview.widget.CardView;
import com.google.android.material.C3162R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, Shapeable {

    /* renamed from: j */
    public static final int[] f22495j = {16842911};

    /* renamed from: k */
    public static final int[] f22496k = {16842912};

    /* renamed from: l */
    public static final int[] f22497l = {C3162R.attr.state_dragged};

    /* renamed from: m */
    public static final int f22498m = C3162R.C3169style.Widget_MaterialComponents_CardView;
    @NonNull

    /* renamed from: n */
    public final MaterialCardViewHelper f22499n;

    /* renamed from: o */
    public boolean f22500o;

    /* renamed from: p */
    public boolean f22501p;

    /* renamed from: q */
    public boolean f22502q;

    /* renamed from: r */
    public OnCheckedChangeListener f22503r;

    /* loaded from: classes.dex */
    public interface OnCheckedChangeListener {
        /* renamed from: a */
        void m21333a(MaterialCardView materialCardView, boolean z);
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f22499n.m21293j().getBounds());
        return rectF;
    }

    /* renamed from: b */
    public void m21337b(int i, int i2, int i3, int i4) {
        super.m41545a(i, i2, i3, i4);
    }

    /* renamed from: d */
    public final void m21336d() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f22499n.m21294i();
        }
    }

    /* renamed from: e */
    public boolean m21335e() {
        MaterialCardViewHelper materialCardViewHelper = this.f22499n;
        return materialCardViewHelper != null && materialCardViewHelper.m21331B();
    }

    /* renamed from: f */
    public boolean m21334f() {
        return this.f22502q;
    }

    @Override // androidx.cardview.widget.CardView
    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.f22499n.m21292k();
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.f22499n.m21291l();
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    @Nullable
    public Drawable getCheckedIcon() {
        return this.f22499n.m21290m();
    }

    @Dimension
    public int getCheckedIconMargin() {
        return this.f22499n.m21289n();
    }

    @Dimension
    public int getCheckedIconSize() {
        return this.f22499n.m21288o();
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        return this.f22499n.m21287p();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f22499n.m21277z().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f22499n.m21277z().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f22499n.m21277z().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f22499n.m21277z().top;
    }

    public float getProgress() {
        return this.f22499n.m21283t();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f22499n.m21285r();
    }

    public ColorStateList getRippleColor() {
        return this.f22499n.m21282u();
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f22499n.m21281v();
    }

    @ColorInt
    @Deprecated
    public int getStrokeColor() {
        return this.f22499n.m21280w();
    }

    @Nullable
    public ColorStateList getStrokeColorStateList() {
        return this.f22499n.m21279x();
    }

    @Dimension
    public int getStrokeWidth() {
        return this.f22499n.m21278y();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f22501p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m20141a(this, this.f22499n.m21293j());
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 3);
        if (m21335e()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f22495j);
        }
        if (isChecked()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f22496k);
        }
        if (m21334f()) {
            FrameLayout.mergeDrawableStates(onCreateDrawableState, f22497l);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(m21335e());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f22499n.m21319a(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f22500o) {
            if (!this.f22499n.m21332A()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.f22499n.m21312a(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@ColorInt int i) {
        this.f22499n.m21317a(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        this.f22499n.m21326G();
    }

    public void setCardForegroundColor(@Nullable ColorStateList colorStateList) {
        this.f22499n.m21308b(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.f22499n.m21306b(z);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.f22501p != z) {
            toggle();
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        this.f22499n.m21307b(drawable);
    }

    public void setCheckedIconMargin(@Dimension int i) {
        this.f22499n.m21320a(i);
    }

    public void setCheckedIconMarginResource(@DimenRes int i) {
        if (i != -1) {
            this.f22499n.m21320a(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconResource(@DrawableRes int i) {
        this.f22499n.m21307b(AppCompatResources.m42475c(getContext(), i));
    }

    public void setCheckedIconSize(@Dimension int i) {
        this.f22499n.m21309b(i);
    }

    public void setCheckedIconSizeResource(@DimenRes int i) {
        if (i != 0) {
            this.f22499n.m21309b(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        this.f22499n.m21303c(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        MaterialCardViewHelper materialCardViewHelper = this.f22499n;
        if (materialCardViewHelper != null) {
            materialCardViewHelper.m21328E();
        }
    }

    public void setDragged(boolean z) {
        if (this.f22502q != z) {
            this.f22502q = z;
            refreshDrawableState();
            m21336d();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.f22499n.m21325H();
    }

    public void setOnCheckedChangeListener(@Nullable OnCheckedChangeListener onCheckedChangeListener) {
        this.f22503r = onCheckedChangeListener;
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.f22499n.m21325H();
        this.f22499n.m21327F();
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.f22499n.m21310b(f);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        this.f22499n.m21321a(f);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        this.f22499n.m21300d(colorStateList);
    }

    public void setRippleColorResource(@ColorRes int i) {
        this.f22499n.m21300d(AppCompatResources.m42476b(getContext(), i));
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(shapeAppearanceModel.m20127a(getBoundsAsRectF()));
        }
        this.f22499n.m21313a(shapeAppearanceModel);
    }

    public void setStrokeColor(@ColorInt int i) {
        this.f22499n.m21298e(ColorStateList.valueOf(i));
    }

    public void setStrokeWidth(@Dimension int i) {
        this.f22499n.m21304c(i);
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.f22499n.m21325H();
        this.f22499n.m21327F();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (m21335e() && isEnabled()) {
            this.f22501p = !this.f22501p;
            refreshDrawableState();
            m21336d();
            OnCheckedChangeListener onCheckedChangeListener = this.f22503r;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.m21333a(this, this.f22501p);
            }
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.materialCardViewStyle);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        this.f22499n.m21317a(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f22499n.m21298e(colorStateList);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f22498m), attributeSet, i);
        this.f22501p = false;
        this.f22502q = false;
        this.f22500o = true;
        TypedArray c = ThemeEnforcement.m20497c(getContext(), attributeSet, C3162R.styleable.MaterialCardView, i, f22498m, new int[0]);
        this.f22499n = new MaterialCardViewHelper(this, attributeSet, i, f22498m);
        this.f22499n.m21317a(super.getCardBackgroundColor());
        this.f22499n.m21318a(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        this.f22499n.m21316a(c);
        c.recycle();
    }
}
