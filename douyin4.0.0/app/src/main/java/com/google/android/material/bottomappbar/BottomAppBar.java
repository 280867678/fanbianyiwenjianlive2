package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.Dimension;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C4209R;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p222a.C4213a;
import com.google.android.material.p227f.MaterialResources;
import com.google.android.material.p230i.MaterialShapeDrawable;
import com.google.android.material.p230i.ShapePathModel;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.AbstractC0435a {

    /* renamed from: e */
    public static final int f23863e = 0;

    /* renamed from: f */
    public static final int f23864f = 1;

    /* renamed from: h */
    private static final long f23865h = 300;

    /* renamed from: g */
    AnimatorListenerAdapter f23866g;

    /* renamed from: i */
    private final int f23867i;

    /* renamed from: j */
    private final MaterialShapeDrawable f23868j;

    /* renamed from: k */
    private final BottomAppBarTopEdgeTreatment f23869k;
    @Nullable

    /* renamed from: l */
    private Animator f23870l;
    @Nullable

    /* renamed from: m */
    private Animator f23871m;
    @Nullable

    /* renamed from: n */
    private Animator f23872n;

    /* renamed from: o */
    private int f23873o;

    /* renamed from: p */
    private boolean f23874p;

    /* renamed from: q */
    private boolean f23875q;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FabAlignmentMode {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public BottomAppBar(Context context) {
        this(context, null, 0);
    }

    public BottomAppBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C4209R.attr.bottomAppBarStyle);
    }

    public BottomAppBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23875q = true;
        this.f23866g = new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BottomAppBar bottomAppBar = BottomAppBar.this;
                bottomAppBar.m17939a(bottomAppBar.f23875q);
                BottomAppBar bottomAppBar2 = BottomAppBar.this;
                bottomAppBar2.m17949a(bottomAppBar2.f23873o, BottomAppBar.this.f23875q);
            }
        };
        TypedArray a = ThemeEnforcement.m17220a(context, attributeSet, C4209R.styleable.BottomAppBar, i, C4209R.style.Widget_MaterialComponents_BottomAppBar, new int[0]);
        ColorStateList a2 = MaterialResources.m17558a(context, a, C4209R.styleable.BottomAppBar_backgroundTint);
        this.f23873o = a.getInt(C4209R.styleable.BottomAppBar_fabAlignmentMode, 0);
        this.f23874p = a.getBoolean(C4209R.styleable.BottomAppBar_hideOnScroll, false);
        a.recycle();
        this.f23867i = getResources().getDimensionPixelOffset(C4209R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        this.f23869k = new BottomAppBarTopEdgeTreatment(a.getDimensionPixelOffset(C4209R.styleable.BottomAppBar_fabCradleMargin, 0), a.getDimensionPixelOffset(C4209R.styleable.BottomAppBar_fabCradleRoundedCornerRadius, 0), a.getDimensionPixelOffset(C4209R.styleable.BottomAppBar_fabCradleVerticalOffset, 0));
        ShapePathModel hVar = new ShapePathModel();
        hVar.m17371b(this.f23869k);
        this.f23868j = new MaterialShapeDrawable(hVar);
        this.f23868j.m17410a(true);
        this.f23868j.m17412a(Paint.Style.FILL);
        DrawableCompat.m39487a(this.f23868j, a2);
        ViewCompat.m39067a(this, this.f23868j);
    }

    public int getFabAlignmentMode() {
        return this.f23873o;
    }

    public void setFabAlignmentMode(int i) {
        m17930c(i);
        m17949a(i, this.f23875q);
        this.f23873o = i;
    }

    public void setBackgroundTint(@Nullable ColorStateList colorStateList) {
        DrawableCompat.m39487a(this.f23868j, colorStateList);
    }

    @Nullable
    public ColorStateList getBackgroundTint() {
        return this.f23868j.m17409b();
    }

    public float getFabCradleMargin() {
        return this.f23869k.m17900d();
    }

    public void setFabCradleMargin(@Dimension float f) {
        if (f != getFabCradleMargin()) {
            this.f23869k.m17899d(f);
            this.f23868j.invalidateSelf();
        }
    }

    @Dimension
    public float getFabCradleRoundedCornerRadius() {
        return this.f23869k.m17898e();
    }

    public void setFabCradleRoundedCornerRadius(@Dimension float f) {
        if (f != getFabCradleRoundedCornerRadius()) {
            this.f23869k.m17897e(f);
            this.f23868j.invalidateSelf();
        }
    }

    @Dimension
    public float getCradleVerticalOffset() {
        return this.f23869k.m17904b();
    }

    public void setCradleVerticalOffset(@Dimension float f) {
        if (f != getCradleVerticalOffset()) {
            this.f23869k.m17903b(f);
            this.f23868j.invalidateSelf();
        }
    }

    public boolean getHideOnScroll() {
        return this.f23874p;
    }

    public void setHideOnScroll(boolean z) {
        this.f23874p = z;
    }

    /* renamed from: b */
    public void m17937b(@MenuRes int i) {
        getMenu().clear();
        m42801a(i);
    }

    void setFabDiameter(@AbstractC0059Px int i) {
        float f = i;
        if (f != this.f23869k.m17902c()) {
            this.f23869k.m17901c(f);
            this.f23868j.invalidateSelf();
        }
    }

    /* renamed from: c */
    private void m17930c(int i) {
        if (this.f23873o != i && ViewCompat.m39035ag(this)) {
            Animator animator = this.f23871m;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            m17950a(i, arrayList);
            m17936b(i, arrayList);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.f23871m = animatorSet;
            this.f23871m.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    BottomAppBar.this.f23871m = null;
                }
            });
            this.f23871m.start();
        }
    }

    /* renamed from: a */
    private void m17950a(int i, List<Animator> list) {
        if (this.f23875q) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f23869k.m17906a(), m17927d(i));
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    BottomAppBar.this.f23869k.m17905a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    BottomAppBar.this.f23868j.invalidateSelf();
                }
            });
            ofFloat.setDuration(f23865h);
            list.add(ofFloat);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    /* renamed from: n */
    public FloatingActionButton m17921n() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).m40405d(this)) {
            if (view instanceof FloatingActionButton) {
                return (FloatingActionButton) view;
            }
        }
        return null;
    }

    /* renamed from: o */
    private boolean m17920o() {
        FloatingActionButton n = m17921n();
        return n != null && n.m17520e();
    }

    /* renamed from: b */
    private void m17936b(int i, List<Animator> list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m17921n(), "translationX", m17927d(i));
        ofFloat.setDuration(f23865h);
        list.add(ofFloat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17949a(int i, boolean z) {
        if (ViewCompat.m39035ag(this)) {
            Animator animator = this.f23872n;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (!m17920o()) {
                i = 0;
                z = false;
            }
            m17948a(i, z, arrayList);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.f23872n = animatorSet;
            this.f23872n.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    BottomAppBar.this.f23872n = null;
                }
            });
            this.f23872n.start();
        }
    }

    /* renamed from: a */
    private void m17948a(final int i, final boolean z, List<Animator> list) {
        final ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            Animator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            if ((this.f23875q || (z && m17920o())) && (this.f23873o == 1 || i == 1)) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.4

                    /* renamed from: a */
                    public boolean f23879a;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        this.f23879a = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (!this.f23879a) {
                            BottomAppBar.this.m17947a(actionMenuView, i, z);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17939a(boolean z) {
        if (ViewCompat.m39035ag(this)) {
            Animator animator = this.f23870l;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            m17938a(z && m17920o(), arrayList);
            m17931b(z, arrayList);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.f23870l = animatorSet;
            this.f23870l.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    BottomAppBar.this.f23870l = null;
                }
            });
            this.f23870l.start();
        }
    }

    /* renamed from: a */
    private void m17938a(boolean z, List<Animator> list) {
        if (z) {
            this.f23869k.m17905a(getFabTranslationX());
        }
        float[] fArr = new float[2];
        fArr[0] = this.f23868j.m17397d();
        fArr[1] = z ? 1.0f : 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BottomAppBar.this.f23868j.m17419a(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.setDuration(f23865h);
        list.add(ofFloat);
    }

    /* renamed from: b */
    private void m17931b(boolean z, List<Animator> list) {
        FloatingActionButton n = m17921n();
        if (n != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(n, "translationY", m17932b(z));
            ofFloat.setDuration(f23865h);
            list.add(ofFloat);
        }
    }

    /* renamed from: b */
    private float m17932b(boolean z) {
        FloatingActionButton n = m17921n();
        if (n == null) {
            return 0.0f;
        }
        Rect rect = new Rect();
        n.m17537a(rect);
        float height = rect.height();
        if (height == 0.0f) {
            height = n.getMeasuredHeight();
        }
        float height2 = n.getHeight() - rect.height();
        r0 = (-getCradleVerticalOffset()) + (height / 2.0f) + (n.getHeight() - rect.bottom);
        float paddingBottom = height2 - n.getPaddingBottom();
        float f = -getMeasuredHeight();
        if (z) {
        }
        return f + paddingBottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationY() {
        return m17932b(this.f23875q);
    }

    /* renamed from: d */
    private int m17927d(int i) {
        int i2 = 1;
        boolean z = ViewCompat.m38953p(this) == 1;
        if (i != 1) {
            return 0;
        }
        int measuredWidth = (getMeasuredWidth() / 2) - this.f23867i;
        if (z) {
            i2 = -1;
        }
        return measuredWidth * i2;
    }

    private float getFabTranslationX() {
        return m17927d(this.f23873o);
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
    /* renamed from: a */
    public void m17947a(ActionMenuView actionMenuView, int i, boolean z) {
        boolean z2 = ViewCompat.m38953p(this) == 1;
        int i2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).f78a & GravityCompat.f5499d) == 8388611) {
                i2 = Math.max(i2, z2 ? childAt.getLeft() : childAt.getRight());
            }
        }
        actionMenuView.setTranslationX((i != 1 || !z) ? 0.0f : i2 - (z2 ? actionMenuView.getRight() : actionMenuView.getLeft()));
    }

    /* renamed from: p */
    private void m17919p() {
        Animator animator = this.f23870l;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f23872n;
        if (animator2 != null) {
            animator2.cancel();
        }
        Animator animator3 = this.f23871m;
        if (animator3 != null) {
            animator3.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public boolean m17918q() {
        Animator animator;
        Animator animator2;
        Animator animator3 = this.f23870l;
        return (animator3 != null && animator3.isRunning()) || ((animator = this.f23872n) != null && animator.isRunning()) || ((animator2 = this.f23871m) != null && animator2.isRunning());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m17919p();
        m17917r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m17917r() {
        this.f23869k.m17905a(getFabTranslationX());
        FloatingActionButton n = m17921n();
        this.f23868j.m17419a((!this.f23875q || !m17920o()) ? 0.0f : 1.0f);
        if (n != null) {
            n.setTranslationY(getFabTranslationY());
            n.setTranslationX(getFabTranslationX());
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            actionMenuView.setAlpha(1.0f);
            if (!m17920o()) {
                m17947a(actionMenuView, 0, false);
            } else {
                m17947a(actionMenuView, this.f23873o, this.f23875q);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17940a(@NonNull FloatingActionButton floatingActionButton) {
        m17933b(floatingActionButton);
        floatingActionButton.m17525c(this.f23866g);
        floatingActionButton.m17538a(this.f23866g);
    }

    /* renamed from: b */
    private void m17933b(@NonNull FloatingActionButton floatingActionButton) {
        floatingActionButton.m17521d(this.f23866g);
        floatingActionButton.m17530b(this.f23866g);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0435a
    @NonNull
    public CoordinatorLayout.Behavior<BottomAppBar> getBehavior() {
        return new Behavior();
    }

    /* loaded from: classes.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: c */
        private final Rect f23887c = new Rect();

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: a */
        private boolean m17913a(FloatingActionButton floatingActionButton, BottomAppBar bottomAppBar) {
            ((CoordinatorLayout.C0437c) floatingActionButton.getLayoutParams()).f4034d = 17;
            bottomAppBar.m17940a(floatingActionButton);
            return true;
        }

        /* renamed from: a */
        public boolean mo6088a(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i) {
            FloatingActionButton n = bottomAppBar.m17921n();
            if (n != null) {
                m17913a(n, bottomAppBar);
                n.m17529b(this.f23887c);
                bottomAppBar.setFabDiameter(this.f23887c.height());
            }
            if (!bottomAppBar.m17918q()) {
                bottomAppBar.m17917r();
            }
            coordinatorLayout.m40415b(bottomAppBar, i);
            return super.mo6088a(coordinatorLayout, (CoordinatorLayout) bottomAppBar, i);
        }

        /* renamed from: a */
        public boolean mo6114a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull BottomAppBar bottomAppBar, @NonNull View view, @NonNull View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.mo6114a(coordinatorLayout, (CoordinatorLayout) bottomAppBar, view, view2, i, i2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void mo17912b(BottomAppBar bottomAppBar) {
            super.mo17912b((Behavior) bottomAppBar);
            FloatingActionButton n = bottomAppBar.m17921n();
            if (n != null) {
                n.clearAnimation();
                n.animate().translationY(bottomAppBar.getFabTranslationY()).setInterpolator(C4213a.f23706d).setDuration(225L);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public void mo17910c(BottomAppBar bottomAppBar) {
            super.mo17910c(bottomAppBar);
            FloatingActionButton n = bottomAppBar.m17921n();
            if (n != null) {
                n.m17537a(this.f23887c);
                n.clearAnimation();
                n.animate().translationY((-n.getPaddingBottom()) + (n.getMeasuredHeight() - this.f23887c.height())).setInterpolator(C4213a.f23705c).setDuration(175L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f23888a = this.f23873o;
        savedState.f23889b = this.f23875q;
        return savedState;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f23873o = savedState.f23888a;
        this.f23875q = savedState.f23889b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.bottomappbar.BottomAppBar.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        int f23888a;

        /* renamed from: b */
        boolean f23889b;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f23888a = parcel.readInt();
            this.f23889b = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f23888a);
            parcel.writeInt(this.f23889b ? 1 : 0);
        }
    }
}
