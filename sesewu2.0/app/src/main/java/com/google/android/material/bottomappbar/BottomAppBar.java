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
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.qq.ssw6.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p249h8.ElevationOverlayProvider;
import tencent.p342k8.AbstractC2872r;
import tencent.p342k8.C2873s;
import tencent.p342k8.ThemeEnforcement;
import tencent.p342k8.ViewUtils;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p613t0.AbsSavedState;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p682v7.TransformationCallback;
import tencent.p745x8.MaterialThemeOverlay;
import tencent.p806z7.BottomAppBarTopEdgeTreatment;
import tencent.p806z7.C7193b;
import tencent.p806z7.C7195c;
import tencent.p806z7.C7197e;

/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.AbstractC0107b {

    /* renamed from: w0 */
    public static final /* synthetic */ int f2014w0 = 0;

    /* renamed from: c0 */
    public final int f2015c0;

    /* renamed from: d0 */
    public final MaterialShapeDrawable f2016d0;

    /* renamed from: e0 */
    public Animator f2017e0;

    /* renamed from: f0 */
    public Animator f2018f0;

    /* renamed from: g0 */
    public int f2019g0;

    /* renamed from: h0 */
    public int f2020h0;

    /* renamed from: i0 */
    public boolean f2021i0;

    /* renamed from: j0 */
    public final boolean f2022j0;

    /* renamed from: k0 */
    public final boolean f2023k0;

    /* renamed from: l0 */
    public final boolean f2024l0;

    /* renamed from: m0 */
    public int f2025m0;

    /* renamed from: n0 */
    public int f2026n0;

    /* renamed from: o0 */
    public boolean f2027o0;

    /* renamed from: p0 */
    public boolean f2028p0;

    /* renamed from: q0 */
    public Behavior f2029q0;

    /* renamed from: r0 */
    public int f2030r0;

    /* renamed from: s0 */
    public int f2031s0;

    /* renamed from: t0 */
    public int f2032t0;

    /* renamed from: u0 */
    public AnimatorListenerAdapter f2033u0;

    /* renamed from: v0 */
    public TransformationCallback<FloatingActionButton> f2034v0;

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$a */
    /* loaded from: classes.dex */
    public class C0351a extends AnimatorListenerAdapter {
        public C0351a() {
            BottomAppBar.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (!bottomAppBar.f2027o0) {
                bottomAppBar.m11858I(bottomAppBar.f2019g0, bottomAppBar.f2028p0);
            }
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$b */
    /* loaded from: classes.dex */
    public class C0352b implements TransformationCallback<FloatingActionButton> {
        public C0352b() {
            BottomAppBar.this = r1;
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$c */
    /* loaded from: classes.dex */
    public class C0353c implements AbstractC2872r {
        public C0353c() {
            BottomAppBar.this = r1;
        }

        @Override // tencent.p342k8.AbstractC2872r
        /* renamed from: a */
        public WindowInsetsCompat mo7194a(View view, WindowInsetsCompat b0Var, C2873s sVar) {
            boolean z;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            if (bottomAppBar.f2022j0) {
                bottomAppBar.f2030r0 = b0Var.m6591b();
            }
            BottomAppBar bottomAppBar2 = BottomAppBar.this;
            boolean z2 = true;
            boolean z3 = false;
            if (bottomAppBar2.f2023k0) {
                z = bottomAppBar2.f2032t0 != b0Var.m6590c();
                BottomAppBar.this.f2032t0 = b0Var.m6590c();
            } else {
                z = false;
            }
            BottomAppBar bottomAppBar3 = BottomAppBar.this;
            if (bottomAppBar3.f2024l0) {
                if (bottomAppBar3.f2031s0 == b0Var.m6589d()) {
                    z2 = false;
                }
                BottomAppBar.this.f2031s0 = b0Var.m6589d();
                z3 = z2;
            }
            if (z || z3) {
                BottomAppBar bottomAppBar4 = BottomAppBar.this;
                Animator animator = bottomAppBar4.f2018f0;
                if (animator != null) {
                    animator.cancel();
                }
                Animator animator2 = bottomAppBar4.f2017e0;
                if (animator2 != null) {
                    animator2.cancel();
                }
                BottomAppBar.this.m11856K();
                BottomAppBar.this.m11857J();
            }
            return b0Var;
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$d */
    /* loaded from: classes.dex */
    public class C0354d extends AnimatorListenerAdapter {
        public C0354d() {
            BottomAppBar.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.m11854w(BottomAppBar.this);
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.f2027o0 = false;
            bottomAppBar.f2018f0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f2025m0++;
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$e */
    /* loaded from: classes.dex */
    public static class C0355e extends AbsSavedState {
        public static final Parcelable.Creator<C0355e> CREATOR = new C0356a();

        /* renamed from: c */
        public int f2039c;

        /* renamed from: d */
        public boolean f2040d;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$e$a */
        /* loaded from: classes.dex */
        public static class C0356a implements Parcelable.ClassLoaderCreator<C0355e> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public C0355e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0355e(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C0355e[i];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C0355e(parcel, null);
            }
        }

        public C0355e(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f20428a, i);
            parcel.writeInt(this.f2039c);
            parcel.writeInt(this.f2040d ? 1 : 0);
        }

        public C0355e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2039c = parcel.readInt();
            this.f2040d = parcel.readInt() != 0;
        }
    }

    public BottomAppBar(Context context) {
        this(context, null, 0);
    }

    /* renamed from: B */
    public static /* synthetic */ BottomAppBarTopEdgeTreatment m11865B(BottomAppBar bottomAppBar) {
        return bottomAppBar.getTopEdgeTreatment();
    }

    private ActionMenuView getActionMenuView() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    public int getBottomInset() {
        return this.f2030r0;
    }

    public float getFabTranslationX() {
        return m11860G(this.f2019g0);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().f27394d;
    }

    public int getLeftInset() {
        return this.f2032t0;
    }

    public int getRightInset() {
        return this.f2031s0;
    }

    public BottomAppBarTopEdgeTreatment getTopEdgeTreatment() {
        return (BottomAppBarTopEdgeTreatment) this.f2016d0.f19615a.f19637a.f19671i;
    }

    /* renamed from: w */
    public static void m11854w(BottomAppBar bottomAppBar) {
        bottomAppBar.f2025m0--;
    }

    /* renamed from: C */
    public void m11864C(int i) {
        FloatingActionButton D = m11863D();
        if (D != null && !D.m11768j()) {
            this.f2025m0++;
            D.m11769i(new C7193b(this, i), true);
        }
    }

    /* renamed from: D */
    public final FloatingActionButton m11863D() {
        View E = m11862E();
        if (E instanceof FloatingActionButton) {
            return (FloatingActionButton) E;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View m11862E() {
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
            java.util.List r0 = r0.m12350p(r4)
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomappbar.BottomAppBar.m11862E():android.view.View");
    }

    /* renamed from: F */
    public int m11861F(ActionMenuView actionMenuView, int i, boolean z) {
        if (i != 1 || !z) {
            return 0;
        }
        boolean c0 = AnimatorSetCompat.m2349c0(this);
        int measuredWidth = c0 ? getMeasuredWidth() : 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if ((childAt.getLayoutParams() instanceof Toolbar.C0082e) && (((Toolbar.C0082e) childAt.getLayoutParams()).f11002a & 8388615) == 8388611) {
                if (c0) {
                    measuredWidth = Math.min(measuredWidth, childAt.getLeft());
                } else {
                    measuredWidth = Math.max(measuredWidth, childAt.getRight());
                }
            }
        }
        return measuredWidth - ((c0 ? actionMenuView.getRight() : actionMenuView.getLeft()) + (c0 ? this.f2031s0 : -this.f2032t0));
    }

    /* renamed from: G */
    public final float m11860G(int i) {
        boolean c0 = AnimatorSetCompat.m2349c0(this);
        int i2 = 1;
        if (i != 1) {
            return 0.0f;
        }
        int measuredWidth = (getMeasuredWidth() / 2) - (this.f2015c0 + (c0 ? this.f2032t0 : this.f2031s0));
        if (c0) {
            i2 = -1;
        }
        return measuredWidth * i2;
    }

    /* renamed from: H */
    public final boolean m11859H() {
        FloatingActionButton D = m11863D();
        return D != null && D.m11767k();
    }

    /* renamed from: I */
    public final void m11858I(int i, boolean z) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (!isLaidOut()) {
            this.f2027o0 = false;
            int i2 = this.f2026n0;
            if (i2 != 0) {
                this.f2026n0 = 0;
                getMenu().clear();
                m12445n(i2);
                return;
            }
            return;
        }
        Animator animator = this.f2018f0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m11859H()) {
            i = 0;
            z = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            if (Math.abs(actionMenuView.getTranslationX() - m11861F(actionMenuView, i, z)) > 1.0f) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                ofFloat2.addListener(new C7195c(this, actionMenuView, i, z));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(150L);
                animatorSet.playSequentially(ofFloat2, ofFloat);
                arrayList.add(animatorSet);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                arrayList.add(ofFloat);
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(arrayList);
        this.f2018f0 = animatorSet2;
        animatorSet2.addListener(new C0354d());
        this.f2018f0.start();
    }

    /* renamed from: J */
    public final void m11857J() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null && this.f2018f0 == null) {
            actionMenuView.setAlpha(1.0f);
            if (!m11859H()) {
                actionMenuView.setTranslationX(m11861F(actionMenuView, 0, false));
            } else {
                actionMenuView.setTranslationX(m11861F(actionMenuView, this.f2019g0, this.f2028p0));
            }
        }
    }

    /* renamed from: K */
    public final void m11856K() {
        getTopEdgeTreatment().f27395e = getFabTranslationX();
        View E = m11862E();
        this.f2016d0.m3861r((!this.f2028p0 || !m11859H()) ? 0.0f : 1.0f);
        if (E != null) {
            E.setTranslationY(getFabTranslationY());
            E.setTranslationX(getFabTranslationX());
        }
    }

    /* renamed from: L */
    public boolean m11855L(int i) {
        float f = i;
        if (f == getTopEdgeTreatment().f27393c) {
            return false;
        }
        getTopEdgeTreatment().f27393c = f;
        this.f2016d0.invalidateSelf();
        return true;
    }

    public ColorStateList getBackgroundTint() {
        return this.f2016d0.f19615a.f19643g;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f27394d;
    }

    public int getFabAlignmentMode() {
        return this.f2019g0;
    }

    public int getFabAnimationMode() {
        return this.f2020h0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f27392b;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f27391a;
    }

    public boolean getHideOnScroll() {
        return this.f2021i0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AnimatorSetCompat.m2321q0(this, this.f2016d0);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            Animator animator = this.f2018f0;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = this.f2017e0;
            if (animator2 != null) {
                animator2.cancel();
            }
            m11856K();
        }
        m11857J();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0355e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0355e eVar = (C0355e) parcelable;
        super.onRestoreInstanceState(eVar.f20428a);
        this.f2019g0 = eVar.f2039c;
        this.f2028p0 = eVar.f2040d;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        C0355e eVar = new C0355e(super.onSaveInstanceState());
        eVar.f2039c = this.f2019g0;
        eVar.f2040d = this.f2028p0;
        return eVar;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        this.f2016d0.setTintList(colorStateList);
    }

    public void setCradleVerticalOffset(float f) {
        if (f != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m115c(f);
            this.f2016d0.invalidateSelf();
            m11856K();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        MaterialShapeDrawable hVar = this.f2016d0;
        MaterialShapeDrawable.C5077b bVar = hVar.f19615a;
        if (bVar.f19651o != f) {
            bVar.f19651o = f;
            hVar.m3878B();
        }
        MaterialShapeDrawable hVar2 = this.f2016d0;
        int j = hVar2.f19615a.f19654r - hVar2.m3869j();
        Behavior behavior = getBehavior();
        behavior.f2001c = j;
        if (behavior.f2000b == 1) {
            setTranslationY(behavior.f1999a + j);
        }
    }

    public void setFabAlignmentMode(int i) {
        this.f2026n0 = 0;
        this.f2027o0 = true;
        m11858I(i, this.f2028p0);
        if (this.f2019g0 != i) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (isLaidOut()) {
                Animator animator = this.f2017e0;
                if (animator != null) {
                    animator.cancel();
                }
                ArrayList arrayList = new ArrayList();
                if (this.f2020h0 == 1) {
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m11863D(), "translationX", m11860G(i));
                    ofFloat.setDuration(300L);
                    arrayList.add(ofFloat);
                } else {
                    m11864C(i);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                this.f2017e0 = animatorSet;
                animatorSet.addListener(new tencent.p806z7.BottomAppBar(this));
                this.f2017e0.start();
            }
        }
        this.f2019g0 = i;
    }

    public void setFabAnimationMode(int i) {
        this.f2020h0 = i;
    }

    public void setFabCornerSize(float f) {
        if (f != getTopEdgeTreatment().f27396f) {
            getTopEdgeTreatment().f27396f = f;
            this.f2016d0.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f) {
        if (f != getFabCradleMargin()) {
            getTopEdgeTreatment().f27392b = f;
            this.f2016d0.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f) {
        if (f != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().f27391a = f;
            this.f2016d0.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.f2021i0 = z;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomAppBarStyle);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0107b
    public Behavior getBehavior() {
        if (this.f2029q0 == null) {
            this.f2029q0 = new Behavior();
        }
        return this.f2029q0;
    }

    /* loaded from: classes.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: f */
        public WeakReference<BottomAppBar> f2036f;

        /* renamed from: g */
        public int f2037g;

        /* renamed from: h */
        public final View.OnLayoutChangeListener f2038h = new View$OnLayoutChangeListenerC0350a();

        /* renamed from: e */
        public final Rect f2035e = new Rect();

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$a */
        /* loaded from: classes.dex */
        public class View$OnLayoutChangeListenerC0350a implements View.OnLayoutChangeListener {
            public View$OnLayoutChangeListenerC0350a() {
                Behavior.this = r1;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BottomAppBar bottomAppBar = Behavior.this.f2036f.get();
                if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                Rect rect = Behavior.this.f2035e;
                rect.set(0, 0, floatingActionButton.getMeasuredWidth(), floatingActionButton.getMeasuredHeight());
                floatingActionButton.m11766l(rect);
                int height = Behavior.this.f2035e.height();
                bottomAppBar.m11855L(height);
                bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().f19667e.mo3851a(new RectF(Behavior.this.f2035e)));
                CoordinatorLayout.C0111f fVar = (CoordinatorLayout.C0111f) view.getLayoutParams();
                if (Behavior.this.f2037g == 0) {
                    ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((floatingActionButton.getMeasuredHeight() - height) / 2));
                    ((ViewGroup.MarginLayoutParams) fVar).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) fVar).rightMargin = bottomAppBar.getRightInset();
                    if (AnimatorSetCompat.m2349c0(floatingActionButton)) {
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin += bottomAppBar.f2015c0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin += bottomAppBar.f2015c0;
                    }
                }
            }
        }

        public Behavior() {
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: k */
        public boolean mo1832k(CoordinatorLayout coordinatorLayout, View view, int i) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f2036f = new WeakReference<>(bottomAppBar);
            int i2 = BottomAppBar.f2014w0;
            View E = bottomAppBar.m11862E();
            if (E != null) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                if (!E.isLaidOut()) {
                    CoordinatorLayout.C0111f fVar = (CoordinatorLayout.C0111f) E.getLayoutParams();
                    fVar.f822d = 49;
                    this.f2037g = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
                    if (E instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) E;
                        floatingActionButton.addOnLayoutChangeListener(this.f2038h);
                        floatingActionButton.m11774d(bottomAppBar.f2033u0);
                        floatingActionButton.m11773e(new C7197e(bottomAppBar));
                        floatingActionButton.m11772f(bottomAppBar.f2034v0);
                    }
                    bottomAppBar.m11856K();
                }
            }
            coordinatorLayout.m12343w(bottomAppBar, i);
            this.f1999a = bottomAppBar.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) bottomAppBar.getLayoutParams()).bottomMargin;
            return false;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: x */
        public boolean mo11823x(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            if (((BottomAppBar) view).getHideOnScroll()) {
                if (i == 2) {
                    return true;
                }
            }
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public BottomAppBar(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755737), attributeSet, i);
        MaterialShapeDrawable hVar = new MaterialShapeDrawable();
        this.f2016d0 = hVar;
        this.f2025m0 = 0;
        this.f2026n0 = 0;
        this.f2027o0 = false;
        this.f2028p0 = true;
        this.f2033u0 = new C0351a();
        this.f2034v0 = new C0352b();
        Context context2 = getContext();
        TypedArray d = ThemeEnforcement.m7401d(context2, attributeSet, C5582a.f21243e, i, 2131755737, new int[0]);
        ColorStateList M = AnimatorSetCompat.m2368M(context2, d, 0);
        int dimensionPixelSize = d.getDimensionPixelSize(1, 0);
        this.f2019g0 = d.getInt(2, 0);
        this.f2020h0 = d.getInt(3, 0);
        this.f2021i0 = d.getBoolean(7, false);
        this.f2022j0 = d.getBoolean(8, false);
        this.f2023k0 = d.getBoolean(9, false);
        this.f2024l0 = d.getBoolean(10, false);
        d.recycle();
        this.f2015c0 = getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        BottomAppBarTopEdgeTreatment fVar = new BottomAppBarTopEdgeTreatment(d.getDimensionPixelOffset(4, 0), d.getDimensionPixelOffset(5, 0), d.getDimensionPixelOffset(6, 0));
        ShapeAppearanceModel.C5079b bVar = new ShapeAppearanceModel.C5079b();
        bVar.f19683i = fVar;
        hVar.f19615a.f19637a = bVar.m3844a();
        hVar.invalidateSelf();
        hVar.m3858u(2);
        hVar.m3860s(Paint.Style.FILL);
        hVar.f19615a.f19638b = new ElevationOverlayProvider(context2);
        hVar.m3878B();
        setElevation(dimensionPixelSize);
        hVar.setTintList(M);
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        setBackground(hVar);
        C0353c cVar = new C0353c();
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C5582a.f21260v, i, 2131755737);
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        boolean z2 = obtainStyledAttributes.getBoolean(1, false);
        boolean z3 = obtainStyledAttributes.getBoolean(2, false);
        obtainStyledAttributes.recycle();
        AnimatorSetCompat.m2304z(this, new ViewUtils(z, z2, z3, cVar));
    }
}
