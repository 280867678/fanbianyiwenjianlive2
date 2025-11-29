package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.Dimension;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C3162R;
import com.google.android.material.animation.TransformationCallback;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.AttachedBehavior {

    /* renamed from: P */
    public static final int f22312P = C3162R.C3169style.Widget_MaterialComponents_BottomAppBar;

    /* renamed from: Q */
    public final int f22313Q;

    /* renamed from: R */
    public final MaterialShapeDrawable f22314R;
    @Nullable

    /* renamed from: S */
    public Animator f22315S;
    @Nullable

    /* renamed from: T */
    public Animator f22316T;

    /* renamed from: U */
    public int f22317U;

    /* renamed from: V */
    public int f22318V;

    /* renamed from: W */
    public boolean f22319W;

    /* renamed from: aa */
    public final boolean f22320aa;

    /* renamed from: ba */
    public final boolean f22321ba;

    /* renamed from: ca */
    public final boolean f22322ca;

    /* renamed from: da */
    public int f22323da;

    /* renamed from: ea */
    public ArrayList<AnimationListener> f22324ea;
    @MenuRes

    /* renamed from: fa */
    public int f22325fa;

    /* renamed from: ga */
    public boolean f22326ga;

    /* renamed from: ha */
    public boolean f22327ha;

    /* renamed from: ia */
    public Behavior f22328ia;

    /* renamed from: ja */
    public int f22329ja;

    /* renamed from: ka */
    public int f22330ka;

    /* renamed from: la */
    public int f22331la;
    @NonNull

    /* renamed from: ma */
    public AnimatorListenerAdapter f22332ma;
    @NonNull

    /* renamed from: na */
    public TransformationCallback<FloatingActionButton> f22333na;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface AnimationListener {
        /* renamed from: a */
        void m21538a(BottomAppBar bottomAppBar);

        /* renamed from: b */
        void m21537b(BottomAppBar bottomAppBar);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FabAlignmentMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FabAnimationMode {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.bottomappbar.BottomAppBar.SavedState.1
            @Override // android.os.Parcelable.Creator
            @NonNull
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @Nullable
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, null);
            }
        };

        /* renamed from: c */
        public int f22346c;

        /* renamed from: d */
        public boolean f22347d;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f22346c);
            parcel.writeInt(this.f22347d ? 1 : 0);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f22346c = parcel.readInt();
            this.f22347d = parcel.readInt() != 0;
        }
    }

    public BottomAppBar(@NonNull Context context) {
        this(context, null, 0);
    }

    @Nullable
    private ActionMenuView getActionMenuView() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f22329ja;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return m21575d(this.f22317U);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().m21529c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f22331la;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f22330ka;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public BottomAppBarTopEdgeTreatment getTopEdgeTreatment() {
        return (BottomAppBarTopEdgeTreatment) this.f22314R.getShapeAppearanceModel().m20117i();
    }

    @Nullable
    public ColorStateList getBackgroundTint() {
        return this.f22314R.m20155q();
    }

    @Dimension
    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().m21529c();
    }

    public int getFabAlignmentMode() {
        return this.f22317U;
    }

    public int getFabAnimationMode() {
        return this.f22318V;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().m21525e();
    }

    @Dimension
    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().m21523f();
    }

    public boolean getHideOnScroll() {
        return this.f22319W;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m20141a(this, this.f22314R);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m21555s();
            m21543z();
        }
        m21544y();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m39150a());
        this.f22317U = savedState.f22346c;
        this.f22327ha = savedState.f22347d;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f22346c = this.f22317U;
        savedState.f22347d = this.f22327ha;
        return savedState;
    }

    public void setBackgroundTint(@Nullable ColorStateList colorStateList) {
        DrawableCompat.m39966a(this.f22314R, colorStateList);
    }

    public void setCradleVerticalOffset(@Dimension float f) {
        if (f != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m21531a(f);
            this.f22314R.invalidateSelf();
            m21543z();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        this.f22314R.m20185b(f);
        getBehavior().m21612a((Behavior) this, this.f22314R.m20159m() - this.f22314R.m20160l());
    }

    public void setFabAlignmentMode(int i) {
        m21583b(i, 0);
    }

    public void setFabAnimationMode(int i) {
        this.f22318V = i;
    }

    public void setFabCornerSize(@Dimension float f) {
        if (f != getTopEdgeTreatment().m21527d()) {
            getTopEdgeTreatment().m21530b(f);
            this.f22314R.invalidateSelf();
        }
    }

    public void setFabCradleMargin(@Dimension float f) {
        if (f != getFabCradleMargin()) {
            getTopEdgeTreatment().m21528c(f);
            this.f22314R.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(@Dimension float f) {
        if (f != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().m21526d(f);
            this.f22314R.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.f22319W = z;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    /* renamed from: x */
    public final boolean m21545x() {
        FloatingActionButton v = m21549v();
        return v != null && v.m20776d();
    }

    /* renamed from: y */
    public final void m21544y() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null && this.f22316T == null) {
            actionMenuView.setAlpha(1.0f);
            if (!m21545x()) {
                m21581b(actionMenuView, 0, false);
            } else {
                m21581b(actionMenuView, this.f22317U, this.f22327ha);
            }
        }
    }

    /* renamed from: z */
    public final void m21543z() {
        getTopEdgeTreatment().m21522f(getFabTranslationX());
        View w = m21547w();
        this.f22314R.m20178c((!this.f22327ha || !m21545x()) ? 0.0f : 1.0f);
        if (w != null) {
            w.setTranslationY(getFabTranslationY());
            w.setTranslationX(getFabTranslationX());
        }
    }

    /* loaded from: classes.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: f */
        public WeakReference<BottomAppBar> f22343f;

        /* renamed from: g */
        public int f22344g;

        /* renamed from: h */
        public final View.OnLayoutChangeListener f22345h = new View.OnLayoutChangeListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.Behavior.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f22343f.get();
                if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                floatingActionButton.m20782b(Behavior.this.f22342e);
                int height = Behavior.this.f22342e.height();
                bottomAppBar.m21568g(height);
                bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().m20115k().mo20138a(new RectF(Behavior.this.f22342e)));
                CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
                if (Behavior.this.f22344g == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(C3162R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((floatingActionButton.getMeasuredHeight() - height) / 2));
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = bottomAppBar.getRightInset();
                    if (ViewUtils.m20474e(floatingActionButton)) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin += bottomAppBar.f22313Q;
                    } else {
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin += bottomAppBar.f22313Q;
                    }
                }
            }
        };
        @NonNull

        /* renamed from: e */
        public final Rect f22342e = new Rect();

        public Behavior() {
        }

        /* renamed from: a */
        public boolean mo19398a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull BottomAppBar bottomAppBar, int i) {
            this.f22343f = new WeakReference<>(bottomAppBar);
            View w = bottomAppBar.m21547w();
            if (w != null && !ViewCompat.m39666K(w)) {
                CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) w.getLayoutParams();
                layoutParams.f2941d = 49;
                this.f22344g = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                if (w instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) w;
                    floatingActionButton.addOnLayoutChangeListener(this.f22345h);
                    bottomAppBar.m21584a(floatingActionButton);
                }
                bottomAppBar.m21543z();
            }
            coordinatorLayout.m40408d(bottomAppBar, i);
            return super.mo19398a(coordinatorLayout, (CoordinatorLayout) bottomAppBar, i);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: a */
        public boolean mo21490b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull BottomAppBar bottomAppBar, @NonNull View view, @NonNull View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.mo21490b(coordinatorLayout, bottomAppBar, view, view2, i, i2);
        }
    }

    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.bottomAppBarStyle);
    }

    /* renamed from: e */
    public final void m21572e(int i) {
        if (this.f22317U != i && ViewCompat.m39666K(this)) {
            Animator animator = this.f22315S;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (this.f22318V == 1) {
                m21582b(i, arrayList);
            } else {
                m21596a(i, arrayList);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.f22315S = animatorSet;
            this.f22315S.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    BottomAppBar.this.m21553t();
                    BottomAppBar.this.f22315S = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator2) {
                    BottomAppBar.this.m21551u();
                }
            });
            this.f22315S.start();
        }
    }

    /* renamed from: f */
    public void m21570f(@MenuRes int i) {
        if (i != 0) {
            this.f22325fa = 0;
            getMenu().clear();
            m41644c(i);
        }
    }

    /* renamed from: g */
    public boolean m21568g(@AbstractC0070Px int i) {
        float f = i;
        if (f == getTopEdgeTreatment().m21521g()) {
            return false;
        }
        getTopEdgeTreatment().m21524e(f);
        this.f22314R.invalidateSelf();
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public Behavior getBehavior() {
        if (this.f22328ia == null) {
            this.f22328ia = new Behavior();
        }
        return this.f22328ia;
    }

    /* renamed from: s */
    public final void m21555s() {
        Animator animator = this.f22316T;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f22315S;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    /* renamed from: t */
    public final void m21553t() {
        ArrayList<AnimationListener> arrayList;
        int i = this.f22323da - 1;
        this.f22323da = i;
        if (i == 0 && (arrayList = this.f22324ea) != null) {
            Iterator<AnimationListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().m21538a(this);
            }
        }
    }

    /* renamed from: u */
    public final void m21551u() {
        ArrayList<AnimationListener> arrayList;
        int i = this.f22323da;
        this.f22323da = i + 1;
        if (i == 0 && (arrayList = this.f22324ea) != null) {
            Iterator<AnimationListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().m21537b(this);
            }
        }
    }

    @Nullable
    /* renamed from: v */
    public final FloatingActionButton m21549v() {
        View w = m21547w();
        if (w instanceof FloatingActionButton) {
            return (FloatingActionButton) w;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    @androidx.annotation.Nullable
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View m21547w() {
        /*
            r4 = this;
            android.view.ViewParent r0 = r4.getParent()
            boolean r0 = r0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            android.view.ViewParent r0 = r4.getParent()
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r0
            java.util.List r0 = r0.m40414c(r4)
            java.util.Iterator r0 = r0.iterator()
        L18:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r0.next()
            android.view.View r2 = (android.view.View) r2
            boolean r3 = r2 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            if (r3 != 0) goto L2c
            boolean r3 = r2 instanceof com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
            if (r3 == 0) goto L18
        L2c:
            return r2
        L2d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomappbar.BottomAppBar.m21547w():android.view.View");
    }

    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f22312P), attributeSet, i);
        this.f22314R = new MaterialShapeDrawable();
        this.f22323da = 0;
        this.f22325fa = 0;
        this.f22326ga = false;
        this.f22327ha = true;
        this.f22332ma = new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (!BottomAppBar.this.f22326ga) {
                    BottomAppBar bottomAppBar = BottomAppBar.this;
                    bottomAppBar.m21595a(bottomAppBar.f22317U, BottomAppBar.this.f22327ha);
                }
            }
        };
        this.f22333na = new TransformationCallback<FloatingActionButton>() { // from class: com.google.android.material.bottomappbar.BottomAppBar.2
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo21542a(@NonNull FloatingActionButton floatingActionButton) {
                BottomAppBar.this.f22314R.m20178c(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
            }

            /* renamed from: b  reason: avoid collision after fix types in other method */
            public void mo21540b(@NonNull FloatingActionButton floatingActionButton) {
                float translationX = floatingActionButton.getTranslationX();
                if (BottomAppBar.this.getTopEdgeTreatment().m21520h() != translationX) {
                    BottomAppBar.this.getTopEdgeTreatment().m21522f(translationX);
                    BottomAppBar.this.f22314R.invalidateSelf();
                }
                float f = 0.0f;
                float max = Math.max(0.0f, -floatingActionButton.getTranslationY());
                if (BottomAppBar.this.getTopEdgeTreatment().m21529c() != max) {
                    BottomAppBar.this.getTopEdgeTreatment().m21531a(max);
                    BottomAppBar.this.f22314R.invalidateSelf();
                }
                MaterialShapeDrawable materialShapeDrawable = BottomAppBar.this.f22314R;
                if (floatingActionButton.getVisibility() == 0) {
                    f = floatingActionButton.getScaleY();
                }
                materialShapeDrawable.m20178c(f);
            }
        };
        Context context2 = getContext();
        TypedArray c = ThemeEnforcement.m20497c(context2, attributeSet, C3162R.styleable.BottomAppBar, i, f22312P, new int[0]);
        ColorStateList a = MaterialResources.m20256a(context2, c, C3162R.styleable.BottomAppBar_backgroundTint);
        int dimensionPixelSize = c.getDimensionPixelSize(C3162R.styleable.BottomAppBar_elevation, 0);
        this.f22317U = c.getInt(C3162R.styleable.BottomAppBar_fabAlignmentMode, 0);
        this.f22318V = c.getInt(C3162R.styleable.BottomAppBar_fabAnimationMode, 0);
        this.f22319W = c.getBoolean(C3162R.styleable.BottomAppBar_hideOnScroll, false);
        this.f22320aa = c.getBoolean(C3162R.styleable.BottomAppBar_paddingBottomSystemWindowInsets, false);
        this.f22321ba = c.getBoolean(C3162R.styleable.BottomAppBar_paddingLeftSystemWindowInsets, false);
        this.f22322ca = c.getBoolean(C3162R.styleable.BottomAppBar_paddingRightSystemWindowInsets, false);
        c.recycle();
        this.f22313Q = getResources().getDimensionPixelOffset(C3162R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        this.f22314R.setShapeAppearanceModel(ShapeAppearanceModel.m20136a().m20099b(new BottomAppBarTopEdgeTreatment(c.getDimensionPixelOffset(C3162R.styleable.BottomAppBar_fabCradleMargin, 0), c.getDimensionPixelOffset(C3162R.styleable.BottomAppBar_fabCradleRoundedCornerRadius, 0), c.getDimensionPixelOffset(C3162R.styleable.BottomAppBar_fabCradleVerticalOffset, 0))).m20111a());
        this.f22314R.m20172d(2);
        this.f22314R.m20194a(Paint.Style.FILL);
        this.f22314R.m20202a(context2);
        setElevation(dimensionPixelSize);
        DrawableCompat.m39966a(this.f22314R, a);
        ViewCompat.m39644a(this, this.f22314R);
        ViewUtils.m20479a(this, attributeSet, i, f22312P, new ViewUtils.OnApplyWindowInsetsListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.3
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            @NonNull
            /* renamed from: a */
            public WindowInsetsCompat mo20422a(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull ViewUtils.RelativePadding relativePadding) {
                boolean z;
                if (BottomAppBar.this.f22320aa) {
                    BottomAppBar.this.f22329ja = windowInsetsCompat.m39484g();
                }
                boolean z2 = false;
                if (BottomAppBar.this.f22321ba) {
                    z = BottomAppBar.this.f22331la != windowInsetsCompat.m39483h();
                    BottomAppBar.this.f22331la = windowInsetsCompat.m39483h();
                } else {
                    z = false;
                }
                if (BottomAppBar.this.f22322ca) {
                    if (BottomAppBar.this.f22330ka != windowInsetsCompat.m39482i()) {
                        z2 = true;
                    }
                    BottomAppBar.this.f22330ka = windowInsetsCompat.m39482i();
                }
                if (z || z2) {
                    BottomAppBar.this.m21555s();
                    BottomAppBar.this.m21543z();
                    BottomAppBar.this.m21544y();
                }
                return windowInsetsCompat;
            }
        });
    }

    /* renamed from: d */
    public final float m21575d(int i) {
        boolean e = ViewUtils.m20474e(this);
        int i2 = 1;
        if (i != 1) {
            return 0.0f;
        }
        int measuredWidth = (getMeasuredWidth() / 2) - (this.f22313Q + (e ? this.f22331la : this.f22330ka));
        if (e) {
            i2 = -1;
        }
        return measuredWidth * i2;
    }

    /* renamed from: b */
    public void m21583b(int i, @MenuRes int i2) {
        this.f22325fa = i2;
        this.f22326ga = true;
        m21595a(i, this.f22327ha);
        m21572e(i);
        this.f22317U = i;
    }

    /* renamed from: a */
    public void m21596a(final int i, List<Animator> list) {
        FloatingActionButton v = m21549v();
        if (v != null && !v.m20779c()) {
            m21551u();
            v.m20788a(new FloatingActionButton.OnVisibilityChangedListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.5
                @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.OnVisibilityChangedListener
                /* renamed from: a */
                public void mo20765a(@NonNull FloatingActionButton floatingActionButton) {
                    floatingActionButton.setTranslationX(BottomAppBar.this.m21575d(i));
                    floatingActionButton.m20781b(new FloatingActionButton.OnVisibilityChangedListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.5.1
                        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.OnVisibilityChangedListener
                        /* renamed from: b */
                        public void mo20764b(FloatingActionButton floatingActionButton2) {
                            BottomAppBar.this.m21553t();
                        }
                    });
                }
            });
        }
    }

    /* renamed from: b */
    public final void m21582b(int i, @NonNull List<Animator> list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m21549v(), "translationX", m21575d(i));
        ofFloat.setDuration(300L);
        list.add(ofFloat);
    }

    /* renamed from: a */
    public final void m21595a(int i, boolean z) {
        if (!ViewCompat.m39666K(this)) {
            this.f22326ga = false;
            m21570f(this.f22325fa);
            return;
        }
        Animator animator = this.f22316T;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m21545x()) {
            i = 0;
            z = false;
        }
        m21594a(i, z, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f22316T = animatorSet;
        this.f22316T.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                BottomAppBar.this.m21553t();
                BottomAppBar.this.f22326ga = false;
                BottomAppBar.this.f22316T = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                BottomAppBar.this.m21551u();
            }
        });
        this.f22316T.start();
    }

    /* renamed from: b */
    public final void m21581b(@NonNull ActionMenuView actionMenuView, int i, boolean z) {
        m21592a(actionMenuView, i, z, false);
    }

    /* renamed from: a */
    public final void m21594a(final int i, final boolean z, @NonNull List<Animator> list) {
        final ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            Animator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            if (Math.abs(actionMenuView.getTranslationX() - m21593a(actionMenuView, i, z)) > 1.0f) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.7

                    /* renamed from: a */
                    public boolean f22335a;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        this.f22335a = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (!this.f22335a) {
                            boolean z2 = BottomAppBar.this.f22325fa != 0;
                            BottomAppBar bottomAppBar = BottomAppBar.this;
                            bottomAppBar.m21570f(bottomAppBar.f22325fa);
                            BottomAppBar.this.m21592a(actionMenuView, i, z, z2);
                        }
                    }
                });
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(150L);
                animatorSet.playSequentially(ofFloat2, ofFloat);
                list.add(animatorSet);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                list.add(ofFloat);
            }
        }
    }

    /* renamed from: a */
    public final void m21592a(@NonNull final ActionMenuView actionMenuView, final int i, final boolean z, boolean z2) {
        Runnable runnable = new Runnable() { // from class: com.google.android.material.bottomappbar.BottomAppBar.8
            @Override // java.lang.Runnable
            public void run() {
                ActionMenuView actionMenuView2 = actionMenuView;
                actionMenuView2.setTranslationX(BottomAppBar.this.m21593a(actionMenuView2, i, z));
            }
        };
        if (z2) {
            actionMenuView.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* renamed from: a */
    public int m21593a(@NonNull ActionMenuView actionMenuView, int i, boolean z) {
        if (i != 1 || !z) {
            return 0;
        }
        boolean e = ViewUtils.m20474e(this);
        int measuredWidth = e ? getMeasuredWidth() : 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).f110a & 8388615) == 8388611) {
                if (e) {
                    measuredWidth = Math.min(measuredWidth, childAt.getLeft());
                } else {
                    measuredWidth = Math.max(measuredWidth, childAt.getRight());
                }
            }
        }
        return measuredWidth - ((e ? actionMenuView.getRight() : actionMenuView.getLeft()) + (e ? this.f22330ka : -this.f22331la));
    }

    /* renamed from: a */
    public final void m21584a(@NonNull FloatingActionButton floatingActionButton) {
        floatingActionButton.m20791a(this.f22332ma);
        floatingActionButton.m20783b(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.9
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BottomAppBar.this.f22332ma.onAnimationStart(animator);
                FloatingActionButton v = BottomAppBar.this.m21549v();
                if (v != null) {
                    v.setTranslationX(BottomAppBar.this.getFabTranslationX());
                }
            }
        });
        floatingActionButton.m20789a(this.f22333na);
    }
}
