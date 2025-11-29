package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.AnimatorRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatImageHelper;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.TintableBackgroundView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TintableImageSourceView;
import com.google.android.material.C3162R;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.animation.TransformationCallback;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.expandable.ExpandableTransformationWidget;
import com.google.android.material.expandable.ExpandableWidgetHelper;
import com.google.android.material.floatingactionbutton.FloatingActionButtonImpl;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shadow.ShadowViewDelegate;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.stateful.ExtendableSavedState;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* loaded from: classes.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements TintableBackgroundView, TintableImageSourceView, ExpandableTransformationWidget, Shapeable, CoordinatorLayout.AttachedBehavior {

    /* renamed from: b */
    public static final int f22857b = C3162R.C3169style.Widget_Design_FloatingActionButton;
    @Nullable

    /* renamed from: c */
    public ColorStateList f22858c;
    @Nullable

    /* renamed from: d */
    public PorterDuff.Mode f22859d;
    @Nullable

    /* renamed from: e */
    public ColorStateList f22860e;
    @Nullable

    /* renamed from: f */
    public PorterDuff.Mode f22861f;
    @Nullable

    /* renamed from: g */
    public ColorStateList f22862g;

    /* renamed from: h */
    public int f22863h;

    /* renamed from: i */
    public int f22864i;

    /* renamed from: j */
    public int f22865j;

    /* renamed from: k */
    public int f22866k;

    /* renamed from: l */
    public int f22867l;

    /* renamed from: m */
    public boolean f22868m;

    /* renamed from: n */
    public final Rect f22869n;

    /* renamed from: o */
    public final Rect f22870o;
    @NonNull

    /* renamed from: p */
    public final AppCompatImageHelper f22871p;
    @NonNull

    /* renamed from: q */
    public final ExpandableWidgetHelper f22872q;

    /* renamed from: r */
    public FloatingActionButtonImpl f22873r;

    /* loaded from: classes.dex */
    protected static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.Behavior<T> {

        /* renamed from: a */
        public Rect f22875a;

        /* renamed from: b */
        public OnVisibilityChangedListener f22876b;

        /* renamed from: c */
        public boolean f22877c;

        public BaseBehavior() {
            this.f22877c = true;
        }

        /* renamed from: b */
        public final boolean m20766b(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            if (!m20773a(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.m20787a(this.f22876b, false);
                return true;
            }
            floatingActionButton.m20780b(this.f22876b, false);
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3162R.styleable.FloatingActionButton_Behavior_Layout);
            this.f22877c = obtainStyledAttributes.getBoolean(C3162R.styleable.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            obtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public void mo19381a(@NonNull CoordinatorLayout.LayoutParams layoutParams) {
            if (layoutParams.f2945h == 0) {
                layoutParams.f2945h = 80;
            }
        }

        /* renamed from: a */
        public boolean mo19395b(CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m20771a(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            } else if (!m20774a(view)) {
                return false;
            } else {
                m20766b(view, floatingActionButton);
                return false;
            }
        }

        /* renamed from: a */
        public static boolean m20774a(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                return ((CoordinatorLayout.LayoutParams) layoutParams).m40371d() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* renamed from: a */
        public final boolean m20773a(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            return this.f22877c && ((CoordinatorLayout.LayoutParams) floatingActionButton.getLayoutParams()).m40372c() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* renamed from: a */
        public final boolean m20771a(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull FloatingActionButton floatingActionButton) {
            if (!m20773a(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f22875a == null) {
                this.f22875a = new Rect();
            }
            Rect rect = this.f22875a;
            DescendantOffsetUtils.m20590a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m20787a(this.f22876b, false);
                return true;
            }
            floatingActionButton.m20780b(this.f22876b, false);
            return true;
        }

        /* renamed from: a */
        public boolean mo19398a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, int i) {
            List<View> b = coordinatorLayout.m40420b(floatingActionButton);
            int size = b.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = b.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m20774a(view) && m20766b(view, floatingActionButton)) {
                        break;
                    }
                } else if (m20771a(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m40408d(floatingActionButton, i);
            m20770a(coordinatorLayout, floatingActionButton);
            return true;
        }

        /* renamed from: a */
        public boolean mo20772a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton, @NonNull Rect rect) {
            Rect rect2 = floatingActionButton.f22869n;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        /* renamed from: a */
        public final void m20770a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull FloatingActionButton floatingActionButton) {
            int i;
            Rect rect = floatingActionButton.f22869n;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) floatingActionButton.getLayoutParams();
                int i2 = 0;
                if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) {
                    i = rect.right;
                } else {
                    i = floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin ? -rect.left : 0;
                }
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) {
                    i2 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) {
                    i2 = -rect.top;
                }
                if (i2 != 0) {
                    ViewCompat.m39609e(floatingActionButton, i2);
                }
                if (i != 0) {
                    ViewCompat.m39612d(floatingActionButton, i);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class OnVisibilityChangedListener {
        /* renamed from: a */
        public void mo20765a(FloatingActionButton floatingActionButton) {
        }

        /* renamed from: b */
        public void mo20764b(FloatingActionButton floatingActionButton) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Size {
    }

    /* loaded from: classes.dex */
    class TransformationCallbackWrapper<T extends FloatingActionButton> implements FloatingActionButtonImpl.InternalTransformationCallback {
        @NonNull

        /* renamed from: a */
        public final TransformationCallback<T> f22878a;

        public TransformationCallbackWrapper(@NonNull TransformationCallback<T> transformationCallback) {
            this.f22878a = transformationCallback;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.InternalTransformationCallback
        /* renamed from: a */
        public void mo20713a() {
            this.f22878a.mo21540b(FloatingActionButton.this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.InternalTransformationCallback
        /* renamed from: b */
        public void mo20712b() {
            this.f22878a.mo21542a(FloatingActionButton.this);
        }

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof TransformationCallbackWrapper) && ((TransformationCallbackWrapper) obj).f22878a.equals(this.f22878a);
        }

        public int hashCode() {
            return this.f22878a.hashCode();
        }
    }

    public FloatingActionButton(@NonNull Context context) {
        this(context, null);
    }

    private FloatingActionButtonImpl getImpl() {
        if (this.f22873r == null) {
            this.f22873r = m20784b();
        }
        return this.f22873r;
    }

    /* renamed from: b */
    public void m20781b(@Nullable OnVisibilityChangedListener onVisibilityChangedListener) {
        m20780b(onVisibilityChangedListener, true);
    }

    @Nullable
    /* renamed from: c */
    public final FloatingActionButtonImpl.InternalVisibilityChangedListener m20777c(@Nullable final OnVisibilityChangedListener onVisibilityChangedListener) {
        if (onVisibilityChangedListener == null) {
            return null;
        }
        return new FloatingActionButtonImpl.InternalVisibilityChangedListener() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButton.1
            @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.InternalVisibilityChangedListener
            /* renamed from: a */
            public void mo20711a() {
                onVisibilityChangedListener.mo20764b(FloatingActionButton.this);
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.InternalVisibilityChangedListener
            /* renamed from: b */
            public void mo20710b() {
                onVisibilityChangedListener.mo20765a(FloatingActionButton.this);
            }
        };
    }

    /* renamed from: d */
    public boolean m20776d() {
        return getImpl().m20723n();
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo20702a(getDrawableState());
    }

    /* renamed from: e */
    public final void m20775e() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            ColorStateList colorStateList = this.f22860e;
            if (colorStateList == null) {
                DrawableCompat.m39961b(drawable);
                return;
            }
            int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
            PorterDuff.Mode mode = this.f22861f;
            if (mode == null) {
                mode = PorterDuff.Mode.SRC_IN;
            }
            drawable.mutate().setColorFilter(AppCompatDrawableManager.m42060a(colorForState, mode));
        }
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return this.f22858c;
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f22859d;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public CoordinatorLayout.Behavior<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo20700e();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().m20729h();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m20727j();
    }

    @Nullable
    public Drawable getContentBackground() {
        return getImpl().m20744b();
    }

    @AbstractC0070Px
    public int getCustomSize() {
        return this.f22865j;
    }

    public int getExpandedComponentIdHint() {
        return this.f22872q.m20856b();
    }

    @Nullable
    public MotionSpec getHideMotionSpec() {
        return getImpl().m20730g();
    }

    @ColorInt
    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f22862g;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @Nullable
    public ColorStateList getRippleColorStateList() {
        return this.f22862g;
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        ShapeAppearanceModel k = getImpl().m20726k();
        Preconditions.m39784a(k);
        return k;
    }

    @Nullable
    public MotionSpec getShowMotionSpec() {
        return getImpl().m20725l();
    }

    public int getSize() {
        return this.f22864i;
    }

    public int getSizeDimension() {
        return m20793a(this.f22864i);
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Override // androidx.core.widget.TintableImageSourceView
    @Nullable
    public ColorStateList getSupportImageTintList() {
        return this.f22860e;
    }

    @Override // androidx.core.widget.TintableImageSourceView
    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f22861f;
    }

    public boolean getUseCompatPadding() {
        return this.f22868m;
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo20699o();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m20722p();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m20721r();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.f22866k = (sizeDimension - this.f22867l) / 2;
        getImpl().m20762B();
        int min = Math.min(m20792a(sizeDimension, i), m20792a(sizeDimension, i2));
        Rect rect = this.f22869n;
        setMeasuredDimension(rect.left + min + rect.right, min + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.m39150a());
        ExpandableWidgetHelper expandableWidgetHelper = this.f22872q;
        Bundle bundle = extendableSavedState.f23624c.get("expandableWidgetHelper");
        Preconditions.m39784a(bundle);
        expandableWidgetHelper.m20857a(bundle);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(onSaveInstanceState);
        extendableSavedState.f23624c.put("expandableWidgetHelper", this.f22872q.m20854d());
        return extendableSavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !m20790a(this.f22870o) || this.f22870o.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (this.f22858c != colorStateList) {
            this.f22858c = colorStateList;
            getImpl().m20756a(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f22859d != mode) {
            this.f22859d = mode;
            getImpl().m20755a(mode);
        }
    }

    public void setCompatElevation(float f) {
        getImpl().m20761a(f);
    }

    public void setCompatElevationResource(@DimenRes int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        getImpl().m20743b(f);
    }

    public void setCompatHoveredFocusedTranslationZResource(@DimenRes int i) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i));
    }

    public void setCompatPressedTranslationZ(float f) {
        getImpl().m20733d(f);
    }

    public void setCompatPressedTranslationZResource(@DimenRes int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public void setCustomSize(@AbstractC0070Px int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        } else if (i != this.f22865j) {
            this.f22865j = i;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        getImpl().m20732e(f);
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if (z != getImpl().m20731f()) {
            getImpl().m20745a(z);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(@IdRes int i) {
        this.f22872q.m20858a(i);
    }

    public void setHideMotionSpec(@Nullable MotionSpec motionSpec) {
        getImpl().m20754a(motionSpec);
    }

    public void setHideMotionSpecResource(@AnimatorRes int i) {
        setHideMotionSpec(MotionSpec.m21817a(getContext(), i));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().m20763A();
            if (this.f22860e != null) {
                m20775e();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i) {
        this.f22871p.m42042a(i);
        m20775e();
    }

    public void setRippleColor(@ColorInt int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        getImpl().m20719t();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        getImpl().m20719t();
    }

    @VisibleForTesting
    public void setShadowPaddingEnabled(boolean z) {
        getImpl().m20737b(z);
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        getImpl().m20746a(shapeAppearanceModel);
    }

    public void setShowMotionSpec(@Nullable MotionSpec motionSpec) {
        getImpl().m20739b(motionSpec);
    }

    public void setShowMotionSpecResource(@AnimatorRes int i) {
        setShowMotionSpec(MotionSpec.m21817a(getContext(), i));
    }

    public void setSize(int i) {
        this.f22865j = 0;
        if (i != this.f22864i) {
            this.f22864i = i;
            requestLayout();
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    @Override // androidx.core.widget.TintableImageSourceView
    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        if (this.f22860e != colorStateList) {
            this.f22860e = colorStateList;
            m20775e();
        }
    }

    @Override // androidx.core.widget.TintableImageSourceView
    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f22861f != mode) {
            this.f22861f = mode;
            m20775e();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().m20718u();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().m20718u();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().m20718u();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f22868m != z) {
            this.f22868m = z;
            getImpl().mo20698q();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public FloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.floatingActionButtonStyle);
    }

    /* renamed from: b */
    public void m20780b(@Nullable OnVisibilityChangedListener onVisibilityChangedListener, boolean z) {
        getImpl().m20738b(m20777c(onVisibilityChangedListener), z);
    }

    /* renamed from: c */
    public boolean m20779c() {
        return getImpl().m20724m();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f22862g != colorStateList) {
            this.f22862g = colorStateList;
            getImpl().mo20701b(this.f22862g);
        }
    }

    public FloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f22857b), attributeSet, i);
        this.f22869n = new Rect();
        this.f22870o = new Rect();
        Context context2 = getContext();
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.FloatingActionButton, i, f22857b, new int[0]);
        this.f22858c = MaterialResources.m20256a(context2, c, C3162R.styleable.FloatingActionButton_backgroundTint);
        this.f22859d = ViewUtils.m20482a(c.getInt(C3162R.styleable.FloatingActionButton_backgroundTintMode, -1), (PorterDuff.Mode) null);
        this.f22862g = MaterialResources.m20256a(context2, c, C3162R.styleable.FloatingActionButton_rippleColor);
        this.f22864i = c.getInt(C3162R.styleable.FloatingActionButton_fabSize, -1);
        this.f22865j = c.getDimensionPixelSize(C3162R.styleable.FloatingActionButton_fabCustomSize, 0);
        this.f22863h = c.getDimensionPixelSize(C3162R.styleable.FloatingActionButton_borderWidth, 0);
        float dimension = c.getDimension(C3162R.styleable.FloatingActionButton_elevation, 0.0f);
        float dimension2 = c.getDimension(C3162R.styleable.FloatingActionButton_hoveredFocusedTranslationZ, 0.0f);
        float dimension3 = c.getDimension(C3162R.styleable.FloatingActionButton_pressedTranslationZ, 0.0f);
        this.f22868m = c.getBoolean(C3162R.styleable.FloatingActionButton_useCompatPadding, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C3162R.dimen.mtrl_fab_min_touch_target);
        this.f22867l = c.getDimensionPixelSize(C3162R.styleable.FloatingActionButton_maxImageSize, 0);
        MotionSpec a = MotionSpec.m21816a(context2, c, C3162R.styleable.FloatingActionButton_showMotionSpec);
        MotionSpec a2 = MotionSpec.m21816a(context2, c, C3162R.styleable.FloatingActionButton_hideMotionSpec);
        ShapeAppearanceModel a3 = ShapeAppearanceModel.m20129a(context2, attributeSet, i, f22857b, ShapeAppearanceModel.f23420a).m20111a();
        boolean z = c.getBoolean(C3162R.styleable.FloatingActionButton_ensureMinTouchTargetSize, false);
        setEnabled(c.getBoolean(C3162R.styleable.FloatingActionButton_android_enabled, true));
        c.recycle();
        this.f22871p = new AppCompatImageHelper(this);
        this.f22871p.m42038a(attributeSet, i);
        this.f22872q = new ExpandableWidgetHelper(this);
        getImpl().m20746a(a3);
        getImpl().mo20704a(this.f22858c, this.f22859d, this.f22862g, this.f22863h);
        getImpl().m20742b(dimensionPixelSize);
        getImpl().m20761a(dimension);
        getImpl().m20743b(dimension2);
        getImpl().m20733d(dimension3);
        getImpl().m20759a(this.f22867l);
        getImpl().m20739b(a);
        getImpl().m20754a(a2);
        getImpl().m20745a(z);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* renamed from: a */
    public void m20788a(@Nullable OnVisibilityChangedListener onVisibilityChangedListener) {
        m20787a(onVisibilityChangedListener, true);
    }

    /* renamed from: b */
    public void m20783b(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m20741b(animatorListener);
    }

    /* renamed from: c */
    public final void m20778c(@NonNull Rect rect) {
        int i = rect.left;
        Rect rect2 = this.f22869n;
        rect.left = i + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ShadowDelegateImpl implements ShadowViewDelegate {
        public ShadowDelegateImpl() {
        }

        @Override // com.google.android.material.shadow.ShadowViewDelegate
        /* renamed from: a */
        public void mo20217a(int i, int i2, int i3, int i4) {
            FloatingActionButton.this.f22869n.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i + floatingActionButton.f22866k, i2 + FloatingActionButton.this.f22866k, i3 + FloatingActionButton.this.f22866k, i4 + FloatingActionButton.this.f22866k);
        }

        @Override // com.google.android.material.shadow.ShadowViewDelegate
        /* renamed from: a */
        public void mo20216a(@Nullable Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // com.google.android.material.shadow.ShadowViewDelegate
        /* renamed from: a */
        public boolean mo20218a() {
            return FloatingActionButton.this.f22868m;
        }
    }

    /* renamed from: a */
    public void m20787a(@Nullable OnVisibilityChangedListener onVisibilityChangedListener, boolean z) {
        getImpl().m20751a(m20777c(onVisibilityChangedListener), z);
    }

    /* renamed from: b */
    public void m20782b(@NonNull Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m20778c(rect);
    }

    /* renamed from: a */
    public void m20791a(@NonNull Animator.AnimatorListener animatorListener) {
        getImpl().m20758a(animatorListener);
    }

    @Override // com.google.android.material.expandable.ExpandableWidget
    /* renamed from: a */
    public boolean mo20794a() {
        return this.f22872q.m20855c();
    }

    @NonNull
    /* renamed from: b */
    public final FloatingActionButtonImpl m20784b() {
        if (Build.VERSION.SDK_INT >= 21) {
            return new FloatingActionButtonImplLollipop(this, new ShadowDelegateImpl());
        }
        return new FloatingActionButtonImpl(this, new ShadowDelegateImpl());
    }

    /* renamed from: a */
    public final int m20793a(int i) {
        int i2 = this.f22865j;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        if (i != -1) {
            if (i != 1) {
                return resources.getDimensionPixelSize(C3162R.dimen.design_fab_size_normal);
            }
            return resources.getDimensionPixelSize(C3162R.dimen.design_fab_size_mini);
        } else if (Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470) {
            return m20793a(1);
        } else {
            return m20793a(0);
        }
    }

    @Deprecated
    /* renamed from: a */
    public boolean m20790a(@NonNull Rect rect) {
        if (!ViewCompat.m39666K(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        m20778c(rect);
        return true;
    }

    /* renamed from: a */
    public static int m20792a(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE) {
            return Math.min(i, size);
        }
        if (mode == 0) {
            return i;
        }
        if (mode == 1073741824) {
            return size;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public void m20789a(@NonNull TransformationCallback<? extends FloatingActionButton> transformationCallback) {
        getImpl().m20752a(new TransformationCallbackWrapper(transformationCallback));
    }
}
