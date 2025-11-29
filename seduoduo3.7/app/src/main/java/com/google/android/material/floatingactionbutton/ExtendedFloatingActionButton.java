package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AnimatorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.util.List;

/* loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.AttachedBehavior {

    /* renamed from: s */
    public static final int f22827s = C3162R.C3169style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon;

    /* renamed from: t */
    public static final Property<View, Float> f22828t = new Property<View, Float>(Float.class, "width") { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.4
        /* renamed from: a */
        public void set(@NonNull View view, @NonNull Float f) {
            view.getLayoutParams().width = f.intValue();
            view.requestLayout();
        }

        @NonNull
        /* renamed from: a */
        public Float get(@NonNull View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }
    };

    /* renamed from: u */
    public static final Property<View, Float> f22829u = new Property<View, Float>(Float.class, "height") { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.5
        /* renamed from: a */
        public void set(@NonNull View view, @NonNull Float f) {
            view.getLayoutParams().height = f.intValue();
            view.requestLayout();
        }

        @NonNull
        /* renamed from: a */
        public Float get(@NonNull View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }
    };

    /* renamed from: v */
    public static final Property<View, Float> f22830v = new Property<View, Float>(Float.class, "paddingStart") { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.6
        /* renamed from: a */
        public void set(@NonNull View view, @NonNull Float f) {
            ViewCompat.m39623b(view, f.intValue(), view.getPaddingTop(), ViewCompat.m39586w(view), view.getPaddingBottom());
        }

        @NonNull
        /* renamed from: a */
        public Float get(@NonNull View view) {
            return Float.valueOf(ViewCompat.m39585x(view));
        }
    };

    /* renamed from: w */
    public static final Property<View, Float> f22831w = new Property<View, Float>(Float.class, "paddingEnd") { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.7
        /* renamed from: a */
        public void set(@NonNull View view, @NonNull Float f) {
            ViewCompat.m39623b(view, ViewCompat.m39585x(view), view.getPaddingTop(), f.intValue(), view.getPaddingBottom());
        }

        @NonNull
        /* renamed from: a */
        public Float get(@NonNull View view) {
            return Float.valueOf(ViewCompat.m39586w(view));
        }
    };
    @NonNull

    /* renamed from: A */
    public final MotionStrategy f22832A;

    /* renamed from: B */
    public final MotionStrategy f22833B;

    /* renamed from: C */
    public final MotionStrategy f22834C;

    /* renamed from: D */
    public final int f22835D;

    /* renamed from: E */
    public int f22836E;

    /* renamed from: F */
    public int f22837F;
    @NonNull

    /* renamed from: G */
    public final CoordinatorLayout.Behavior<ExtendedFloatingActionButton> f22838G;

    /* renamed from: H */
    public boolean f22839H;

    /* renamed from: I */
    public boolean f22840I;

    /* renamed from: J */
    public boolean f22841J;
    @NonNull

    /* renamed from: K */
    public ColorStateList f22842K;

    /* renamed from: x */
    public int f22843x;

    /* renamed from: y */
    public final AnimatorTracker f22844y;
    @NonNull

    /* renamed from: z */
    public final MotionStrategy f22845z;

    /* loaded from: classes.dex */
    protected static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.Behavior<T> {

        /* renamed from: a */
        public Rect f22851a;
        @Nullable

        /* renamed from: b */
        public OnChangedCallback f22852b;
        @Nullable

        /* renamed from: c */
        public OnChangedCallback f22853c;

        /* renamed from: d */
        public boolean f22854d;

        /* renamed from: e */
        public boolean f22855e;

        public ExtendedFloatingActionButtonBehavior() {
            this.f22854d = false;
            this.f22855e = true;
        }

        /* renamed from: b */
        public final boolean m20805b(@NonNull View view, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m20811a(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                m20804b(extendedFloatingActionButton);
                return true;
            }
            m20806a(extendedFloatingActionButton);
            return true;
        }

        /* renamed from: a */
        public boolean mo20772a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, @NonNull Rect rect) {
            return super.mo20772a(coordinatorLayout, (CoordinatorLayout) extendedFloatingActionButton, rect);
        }

        public ExtendedFloatingActionButtonBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3162R.styleable.ExtendedFloatingActionButton_Behavior_Layout);
            this.f22854d = obtainStyledAttributes.getBoolean(C3162R.styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide, false);
            this.f22855e = obtainStyledAttributes.getBoolean(C3162R.styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink, true);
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
        public boolean mo19395b(CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m20810a(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            } else if (!m20812a(view)) {
                return false;
            } else {
                m20805b(view, extendedFloatingActionButton);
                return false;
            }
        }

        /* renamed from: b */
        public void m20804b(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.m20834a(this.f22855e ? extendedFloatingActionButton.f22845z : extendedFloatingActionButton.f22834C, this.f22855e ? this.f22853c : this.f22852b);
        }

        /* renamed from: a */
        public static boolean m20812a(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                return ((CoordinatorLayout.LayoutParams) layoutParams).m40371d() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* renamed from: a */
        public final boolean m20811a(@NonNull View view, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f22854d || this.f22855e) && ((CoordinatorLayout.LayoutParams) extendedFloatingActionButton.getLayoutParams()).m40372c() == view.getId();
        }

        /* renamed from: a */
        public final boolean m20810a(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m20811a(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f22851a == null) {
                this.f22851a = new Rect();
            }
            Rect rect = this.f22851a;
            DescendantOffsetUtils.m20590a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                m20804b(extendedFloatingActionButton);
                return true;
            }
            m20806a(extendedFloatingActionButton);
            return true;
        }

        /* renamed from: a */
        public void m20806a(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.m20834a(this.f22855e ? extendedFloatingActionButton.f22832A : extendedFloatingActionButton.f22833B, this.f22855e ? this.f22853c : this.f22852b);
        }

        /* renamed from: a */
        public boolean mo19398a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, int i) {
            List<View> b = coordinatorLayout.m40420b(extendedFloatingActionButton);
            int size = b.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = b.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m20812a(view) && m20805b(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else if (m20810a(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m40408d(extendedFloatingActionButton, i);
            return true;
        }
    }

    /* loaded from: classes.dex */
    class HideStrategy extends BaseMotionStrategy {

        /* renamed from: g */
        public boolean f22856g;

        public HideStrategy(AnimatorTracker animatorTracker) {
            super(ExtendedFloatingActionButton.this, animatorTracker);
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: a */
        public void mo20694a() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: c */
        public boolean mo20690c() {
            return ExtendedFloatingActionButton.this.m20826h();
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: d */
        public void mo20689d() {
            super.mo20689d();
            this.f22856g = true;
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: e */
        public int mo20688e() {
            return C3162R.animator.mtrl_extended_fab_hide_motion_spec;
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: f */
        public void mo20687f() {
            super.mo20687f();
            ExtendedFloatingActionButton.this.f22843x = 0;
            if (!this.f22856g) {
                ExtendedFloatingActionButton.this.setVisibility(8);
            }
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f22856g = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f22843x = 1;
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: a */
        public void mo20692a(@Nullable OnChangedCallback onChangedCallback) {
            if (onChangedCallback != null) {
                onChangedCallback.m20802b(ExtendedFloatingActionButton.this);
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class OnChangedCallback {
        /* renamed from: a */
        public void m20803a(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        /* renamed from: b */
        public void m20802b(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        /* renamed from: c */
        public void m20801c(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        /* renamed from: d */
        public void m20800d(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }
    }

    /* loaded from: classes.dex */
    interface Size {
        /* renamed from: a */
        int mo20799a();

        /* renamed from: b */
        int mo20798b();

        /* renamed from: c */
        int mo20797c();

        /* renamed from: d */
        int mo20796d();

        /* renamed from: e */
        ViewGroup.LayoutParams mo20795e();
    }

    public ExtendedFloatingActionButton(@NonNull Context context) {
        this(context, null);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public CoordinatorLayout.Behavior<ExtendedFloatingActionButton> getBehavior() {
        return this.f22838G;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    @VisibleForTesting
    public int getCollapsedSize() {
        int i = this.f22835D;
        return i < 0 ? (Math.min(ViewCompat.m39585x(this), ViewCompat.m39586w(this)) * 2) + getIconSize() : i;
    }

    @Nullable
    public MotionSpec getExtendMotionSpec() {
        return this.f22832A.mo20691b();
    }

    @Nullable
    public MotionSpec getHideMotionSpec() {
        return this.f22834C.mo20691b();
    }

    @Nullable
    public MotionSpec getShowMotionSpec() {
        return this.f22833B.mo20691b();
    }

    @Nullable
    public MotionSpec getShrinkMotionSpec() {
        return this.f22845z.mo20691b();
    }

    /* renamed from: j */
    public final void m20822j() {
        this.f22842K = getTextColors();
    }

    /* renamed from: k */
    public final boolean m20821k() {
        return (ViewCompat.m39666K(this) || (!m20824i() && this.f22841J)) && !isInEditMode();
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f22839H && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f22839H = false;
            this.f22845z.mo20694a();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z) {
        this.f22841J = z;
    }

    public void setExtendMotionSpec(@Nullable MotionSpec motionSpec) {
        this.f22832A.mo20693a(motionSpec);
    }

    public void setExtendMotionSpecResource(@AnimatorRes int i) {
        setExtendMotionSpec(MotionSpec.m21817a(getContext(), i));
    }

    public void setExtended(boolean z) {
        if (this.f22839H != z) {
            MotionStrategy motionStrategy = z ? this.f22832A : this.f22845z;
            if (!motionStrategy.mo20690c()) {
                motionStrategy.mo20694a();
            }
        }
    }

    public void setHideMotionSpec(@Nullable MotionSpec motionSpec) {
        this.f22834C.mo20693a(motionSpec);
    }

    public void setHideMotionSpecResource(@AnimatorRes int i) {
        setHideMotionSpec(MotionSpec.m21817a(getContext(), i));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        if (this.f22839H && !this.f22840I) {
            this.f22836E = ViewCompat.m39585x(this);
            this.f22837F = ViewCompat.m39586w(this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        if (this.f22839H && !this.f22840I) {
            this.f22836E = i;
            this.f22837F = i3;
        }
    }

    public void setShowMotionSpec(@Nullable MotionSpec motionSpec) {
        this.f22833B.mo20693a(motionSpec);
    }

    public void setShowMotionSpecResource(@AnimatorRes int i) {
        setShowMotionSpec(MotionSpec.m21817a(getContext(), i));
    }

    public void setShrinkMotionSpec(@Nullable MotionSpec motionSpec) {
        this.f22845z.mo20693a(motionSpec);
    }

    public void setShrinkMotionSpecResource(@AnimatorRes int i) {
        setShrinkMotionSpec(MotionSpec.m21817a(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        m20822j();
    }

    public ExtendedFloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.extendedFloatingActionButtonStyle);
    }

    /* renamed from: h */
    public final boolean m20826h() {
        return getVisibility() == 0 ? this.f22843x == 1 : this.f22843x != 2;
    }

    /* renamed from: i */
    public final boolean m20824i() {
        return getVisibility() != 0 ? this.f22843x == 2 : this.f22843x != 1;
    }

    public ExtendedFloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f22827s), attributeSet, i);
        this.f22843x = 0;
        this.f22844y = new AnimatorTracker();
        this.f22833B = new ShowStrategy(this.f22844y);
        this.f22834C = new HideStrategy(this.f22844y);
        this.f22839H = true;
        this.f22840I = false;
        this.f22841J = false;
        Context context2 = getContext();
        this.f22838G = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.ExtendedFloatingActionButton, i, f22827s, new int[0]);
        MotionSpec a = MotionSpec.m21816a(context2, c, C3162R.styleable.ExtendedFloatingActionButton_showMotionSpec);
        MotionSpec a2 = MotionSpec.m21816a(context2, c, C3162R.styleable.ExtendedFloatingActionButton_hideMotionSpec);
        MotionSpec a3 = MotionSpec.m21816a(context2, c, C3162R.styleable.ExtendedFloatingActionButton_extendMotionSpec);
        MotionSpec a4 = MotionSpec.m21816a(context2, c, C3162R.styleable.ExtendedFloatingActionButton_shrinkMotionSpec);
        this.f22835D = c.getDimensionPixelSize(C3162R.styleable.ExtendedFloatingActionButton_collapsedSize, -1);
        this.f22836E = ViewCompat.m39585x(this);
        this.f22837F = ViewCompat.m39586w(this);
        AnimatorTracker animatorTracker = new AnimatorTracker();
        this.f22832A = new ChangeSizeStrategy(animatorTracker, new Size() { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.1
            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            /* renamed from: a */
            public int mo20799a() {
                return ExtendedFloatingActionButton.this.f22837F;
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            /* renamed from: b */
            public int mo20798b() {
                return ExtendedFloatingActionButton.this.f22836E;
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            /* renamed from: c */
            public int mo20797c() {
                return ExtendedFloatingActionButton.this.getMeasuredHeight();
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            /* renamed from: d */
            public int mo20796d() {
                return (ExtendedFloatingActionButton.this.getMeasuredWidth() - (ExtendedFloatingActionButton.this.getCollapsedPadding() * 2)) + ExtendedFloatingActionButton.this.f22836E + ExtendedFloatingActionButton.this.f22837F;
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            /* renamed from: e */
            public ViewGroup.LayoutParams mo20795e() {
                return new ViewGroup.LayoutParams(-2, -2);
            }
        }, true);
        this.f22845z = new ChangeSizeStrategy(animatorTracker, new Size() { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.2
            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            /* renamed from: a */
            public int mo20799a() {
                return ExtendedFloatingActionButton.this.getCollapsedPadding();
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            /* renamed from: b */
            public int mo20798b() {
                return ExtendedFloatingActionButton.this.getCollapsedPadding();
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            /* renamed from: c */
            public int mo20797c() {
                return ExtendedFloatingActionButton.this.getCollapsedSize();
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            /* renamed from: d */
            public int mo20796d() {
                return ExtendedFloatingActionButton.this.getCollapsedSize();
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            /* renamed from: e */
            public ViewGroup.LayoutParams mo20795e() {
                return new ViewGroup.LayoutParams(mo20796d(), mo20797c());
            }
        }, false);
        this.f22833B.mo20693a(a);
        this.f22834C.mo20693a(a2);
        this.f22832A.mo20693a(a3);
        this.f22845z.mo20693a(a4);
        c.recycle();
        setShapeAppearanceModel(ShapeAppearanceModel.m20129a(context2, attributeSet, i, f22827s, ShapeAppearanceModel.f23420a).m20111a());
        m20822j();
    }

    @Override // android.widget.TextView
    public void setTextColor(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        m20822j();
    }

    /* loaded from: classes.dex */
    class ShowStrategy extends BaseMotionStrategy {
        public ShowStrategy(AnimatorTracker animatorTracker) {
            super(ExtendedFloatingActionButton.this, animatorTracker);
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: a */
        public void mo20694a() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: c */
        public boolean mo20690c() {
            return ExtendedFloatingActionButton.this.m20824i();
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: e */
        public int mo20688e() {
            return C3162R.animator.mtrl_extended_fab_show_motion_spec;
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: f */
        public void mo20687f() {
            super.mo20687f();
            ExtendedFloatingActionButton.this.f22843x = 0;
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f22843x = 2;
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: a */
        public void mo20692a(@Nullable OnChangedCallback onChangedCallback) {
            if (onChangedCallback != null) {
                onChangedCallback.m20801c(ExtendedFloatingActionButton.this);
            }
        }
    }

    /* renamed from: a */
    public void m20839a(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    /* renamed from: a */
    public final void m20834a(@NonNull final MotionStrategy motionStrategy, @Nullable final OnChangedCallback onChangedCallback) {
        if (!motionStrategy.mo20690c()) {
            if (!m20821k()) {
                motionStrategy.mo20694a();
                motionStrategy.mo20692a(onChangedCallback);
                return;
            }
            measure(0, 0);
            AnimatorSet g = motionStrategy.mo20686g();
            g.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.3

                /* renamed from: a */
                public boolean f22846a;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    this.f22846a = true;
                    motionStrategy.mo20689d();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    motionStrategy.mo20687f();
                    if (!this.f22846a) {
                        motionStrategy.mo20692a(onChangedCallback);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    motionStrategy.onAnimationStart(animator);
                    this.f22846a = false;
                }
            });
            for (Animator.AnimatorListener animatorListener : motionStrategy.mo20685h()) {
                g.addListener(animatorListener);
            }
            g.start();
        }
    }

    /* loaded from: classes.dex */
    class ChangeSizeStrategy extends BaseMotionStrategy {

        /* renamed from: g */
        public final Size f22849g;

        /* renamed from: h */
        public final boolean f22850h;

        public ChangeSizeStrategy(AnimatorTracker animatorTracker, Size size, boolean z) {
            super(ExtendedFloatingActionButton.this, animatorTracker);
            this.f22849g = size;
            this.f22850h = z;
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: a */
        public void mo20694a() {
            ExtendedFloatingActionButton.this.f22839H = this.f22850h;
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = this.f22849g.mo20795e().width;
                layoutParams.height = this.f22849g.mo20795e().height;
                ViewCompat.m39623b(ExtendedFloatingActionButton.this, this.f22849g.mo20798b(), ExtendedFloatingActionButton.this.getPaddingTop(), this.f22849g.mo20799a(), ExtendedFloatingActionButton.this.getPaddingBottom());
                ExtendedFloatingActionButton.this.requestLayout();
            }
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: c */
        public boolean mo20690c() {
            return this.f22850h == ExtendedFloatingActionButton.this.f22839H || ExtendedFloatingActionButton.this.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: e */
        public int mo20688e() {
            return this.f22850h ? C3162R.animator.mtrl_extended_fab_change_size_expand_motion_spec : C3162R.animator.mtrl_extended_fab_change_size_collapse_motion_spec;
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: f */
        public void mo20687f() {
            super.mo20687f();
            ExtendedFloatingActionButton.this.f22840I = false;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = this.f22849g.mo20795e().width;
                layoutParams.height = this.f22849g.mo20795e().height;
            }
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        @NonNull
        /* renamed from: g */
        public AnimatorSet mo20686g() {
            MotionSpec i = m20848i();
            if (i.m21807c("width")) {
                PropertyValuesHolder[] a = i.m21814a("width");
                a[0].setFloatValues(ExtendedFloatingActionButton.this.getWidth(), this.f22849g.mo20796d());
                i.m21811a("width", a);
            }
            if (i.m21807c("height")) {
                PropertyValuesHolder[] a2 = i.m21814a("height");
                a2[0].setFloatValues(ExtendedFloatingActionButton.this.getHeight(), this.f22849g.mo20797c());
                i.m21811a("height", a2);
            }
            if (i.m21807c("paddingStart")) {
                PropertyValuesHolder[] a3 = i.m21814a("paddingStart");
                a3[0].setFloatValues(ViewCompat.m39585x(ExtendedFloatingActionButton.this), this.f22849g.mo20798b());
                i.m21811a("paddingStart", a3);
            }
            if (i.m21807c("paddingEnd")) {
                PropertyValuesHolder[] a4 = i.m21814a("paddingEnd");
                a4[0].setFloatValues(ViewCompat.m39586w(ExtendedFloatingActionButton.this), this.f22849g.mo20799a());
                i.m21811a("paddingEnd", a4);
            }
            if (i.m21807c("labelOpacity")) {
                PropertyValuesHolder[] a5 = i.m21814a("labelOpacity");
                float f = 0.0f;
                float f2 = this.f22850h ? 0.0f : 1.0f;
                if (this.f22850h) {
                    f = 1.0f;
                }
                a5[0].setFloatValues(f2, f);
                i.m21811a("labelOpacity", a5);
            }
            return super.m20849b(i);
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.f22839H = this.f22850h;
            ExtendedFloatingActionButton.this.f22840I = true;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(true);
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* renamed from: a */
        public void mo20692a(@Nullable OnChangedCallback onChangedCallback) {
            if (onChangedCallback != null) {
                if (this.f22850h) {
                    onChangedCallback.m20803a(ExtendedFloatingActionButton.this);
                } else {
                    onChangedCallback.m20800d(ExtendedFloatingActionButton.this);
                }
            }
        }
    }
}
