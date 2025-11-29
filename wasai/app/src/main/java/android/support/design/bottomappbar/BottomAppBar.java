package android.support.design.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.design.behavior.HideBottomViewOnScrollBehavior;
import android.support.design.p015a.AnimationUtils;
import android.support.design.p022g.MaterialShapeDrawable;
import android.support.design.widget.CoordinatorLayout;
import android.support.design.widget.FloatingActionButton;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.view.AbsSavedState;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.widget.ActionMenuView;
import android.support.p036v7.widget.Toolbar;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.AbstractC0175a {

    /* renamed from: a */
    AnimatorListenerAdapter f879a;

    /* renamed from: f */
    private final int f880f;

    /* renamed from: g */
    private final MaterialShapeDrawable f881g;

    /* renamed from: h */
    private final BottomAppBarTopEdgeTreatment f882h;

    /* renamed from: i */
    private Animator f883i;

    /* renamed from: j */
    private Animator f884j;

    /* renamed from: k */
    private Animator f885k;

    /* renamed from: l */
    private int f886l;

    /* renamed from: m */
    private boolean f887m;

    /* renamed from: n */
    private boolean f888n;

    @Override // android.support.p036v7.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // android.support.p036v7.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public int getFabAlignmentMode() {
        return this.f886l;
    }

    public void setFabAlignmentMode(int i) {
        m25595a(i);
        m25593a(i, this.f888n);
        this.f886l = i;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        DrawableCompat.m24199a(this.f881g, colorStateList);
    }

    public ColorStateList getBackgroundTint() {
        return this.f881g.m25507a();
    }

    public float getFabCradleMargin() {
        return this.f882h.m25554d();
    }

    public void setFabCradleMargin(float f) {
        if (f != getFabCradleMargin()) {
            this.f882h.m25553d(f);
            this.f881g.invalidateSelf();
        }
    }

    public float getFabCradleRoundedCornerRadius() {
        return this.f882h.m25552e();
    }

    public void setFabCradleRoundedCornerRadius(float f) {
        if (f != getFabCradleRoundedCornerRadius()) {
            this.f882h.m25551e(f);
            this.f881g.invalidateSelf();
        }
    }

    public float getCradleVerticalOffset() {
        return this.f882h.m25558b();
    }

    public void setCradleVerticalOffset(float f) {
        if (f != getCradleVerticalOffset()) {
            this.f882h.m25557b(f);
            this.f881g.invalidateSelf();
        }
    }

    public boolean getHideOnScroll() {
        return this.f887m;
    }

    public void setHideOnScroll(boolean z) {
        this.f887m = z;
    }

    void setFabDiameter(int i) {
        float f = i;
        if (f != this.f882h.m25556c()) {
            this.f882h.m25555c(f);
            this.f881g.invalidateSelf();
        }
    }

    /* renamed from: a */
    private void m25595a(int i) {
        if (this.f886l != i && ViewCompat.m23651w(this)) {
            Animator animator = this.f884j;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            m25594a(i, arrayList);
            m25583b(i, arrayList);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.f884j = animatorSet;
            this.f884j.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.bottomappbar.BottomAppBar.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    BottomAppBar.this.f884j = null;
                }
            });
            this.f884j.start();
        }
    }

    /* renamed from: a */
    private void m25594a(int i, List<Animator> list) {
        if (this.f888n) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f882h.m25560a(), m25584b(i));
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.bottomappbar.BottomAppBar.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    BottomAppBar.this.f882h.m25559a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    BottomAppBar.this.f881g.invalidateSelf();
                }
            });
            ofFloat.setDuration(300L);
            list.add(ofFloat);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public FloatingActionButton m25575m() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).m25282d(this)) {
            if (view instanceof FloatingActionButton) {
                return (FloatingActionButton) view;
            }
        }
        return null;
    }

    /* renamed from: n */
    private boolean m25574n() {
        FloatingActionButton m = m25575m();
        return m != null && m.m25218b();
    }

    /* renamed from: b */
    private void m25583b(int i, List<Animator> list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m25575m(), "translationX", m25584b(i));
        ofFloat.setDuration(300L);
        list.add(ofFloat);
    }

    /* renamed from: a */
    private void m25593a(int i, boolean z) {
        if (ViewCompat.m23651w(this)) {
            Animator animator = this.f885k;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (!m25574n()) {
                i = 0;
                z = false;
            }
            m25592a(i, z, arrayList);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.f885k = animatorSet;
            this.f885k.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.bottomappbar.BottomAppBar.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    BottomAppBar.this.f885k = null;
                }
            });
            this.f885k.start();
        }
    }

    /* renamed from: a */
    private void m25592a(final int i, final boolean z, List<Animator> list) {
        final ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            Animator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            if ((this.f888n || (z && m25574n())) && (this.f886l == 1 || i == 1)) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.bottomappbar.BottomAppBar.4

                    /* renamed from: a */
                    public boolean f892a;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        this.f892a = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (!this.f892a) {
                            BottomAppBar.this.m25586a(actionMenuView, i, z);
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
    private float m25585a(boolean z) {
        FloatingActionButton m = m25575m();
        if (m == null) {
            return 0.0f;
        }
        Rect rect = new Rect();
        m.m25223a(rect);
        float height = rect.height();
        if (height == 0.0f) {
            height = m.getMeasuredHeight();
        }
        float height2 = m.getHeight() - rect.height();
        r0 = (-getCradleVerticalOffset()) + (height / 2.0f) + (m.getHeight() - rect.bottom);
        float paddingBottom = height2 - m.getPaddingBottom();
        float f = -getMeasuredHeight();
        if (z) {
        }
        return f + paddingBottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationY() {
        return m25585a(this.f888n);
    }

    /* renamed from: b */
    private int m25584b(int i) {
        int i2 = 1;
        boolean z = ViewCompat.m23671f(this) == 1;
        if (i != 1) {
            return 0;
        }
        int measuredWidth = (getMeasuredWidth() / 2) - this.f880f;
        if (z) {
            i2 = -1;
        }
        return measuredWidth * i2;
    }

    private float getFabTranslationX() {
        return m25584b(this.f886l);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25586a(ActionMenuView actionMenuView, int i, boolean z) {
        boolean z2 = ViewCompat.m23671f(this) == 1;
        int i2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if ((childAt.getLayoutParams() instanceof Toolbar.C0713b) && (((Toolbar.C0713b) childAt.getLayoutParams()).f2769a & 8388615) == 8388611) {
                i2 = Math.max(i2, z2 ? childAt.getLeft() : childAt.getRight());
            }
        }
        actionMenuView.setTranslationX((i != 1 || !z) ? 0.0f : i2 - (z2 ? actionMenuView.getRight() : actionMenuView.getLeft()));
    }

    /* renamed from: o */
    private void m25573o() {
        Animator animator = this.f883i;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f885k;
        if (animator2 != null) {
            animator2.cancel();
        }
        Animator animator3 = this.f884j;
        if (animator3 != null) {
            animator3.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public boolean m25572p() {
        Animator animator;
        Animator animator2;
        Animator animator3 = this.f883i;
        return (animator3 != null && animator3.isRunning()) || ((animator = this.f885k) != null && animator.isRunning()) || ((animator2 = this.f884j) != null && animator2.isRunning());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m25573o();
        m25571q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m25571q() {
        this.f882h.m25559a(getFabTranslationX());
        FloatingActionButton m = m25575m();
        this.f881g.m25506a((!this.f888n || !m25574n()) ? 0.0f : 1.0f);
        if (m != null) {
            m.setTranslationY(getFabTranslationY());
            m.setTranslationX(getFabTranslationX());
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            actionMenuView.setAlpha(1.0f);
            if (!m25574n()) {
                m25586a(actionMenuView, 0, false);
            } else {
                m25586a(actionMenuView, this.f886l, this.f888n);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25587a(FloatingActionButton floatingActionButton) {
        m25580b(floatingActionButton);
        floatingActionButton.m25213c(this.f879a);
        floatingActionButton.m25224a(this.f879a);
    }

    /* renamed from: b */
    private void m25580b(FloatingActionButton floatingActionButton) {
        floatingActionButton.m25210d(this.f879a);
        floatingActionButton.m25217b(this.f879a);
    }

    @Override // android.support.design.widget.CoordinatorLayout.AbstractC0175a
    public CoordinatorLayout.AbstractC0176b<BottomAppBar> getBehavior() {
        return new Behavior();
    }

    /* loaded from: classes.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: a */
        private final Rect f897a = new Rect();

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: a */
        private boolean m25567a(FloatingActionButton floatingActionButton, BottomAppBar bottomAppBar) {
            ((CoordinatorLayout.C0179e) floatingActionButton.getLayoutParams()).f1193d = 17;
            bottomAppBar.m25587a(floatingActionButton);
            return true;
        }

        /* renamed from: a */
        public boolean mo24943a(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i) {
            FloatingActionButton m = bottomAppBar.m25575m();
            if (m != null) {
                m25567a(m, bottomAppBar);
                m.m25216b(this.f897a);
                bottomAppBar.setFabDiameter(this.f897a.height());
            }
            if (!bottomAppBar.m25572p()) {
                bottomAppBar.m25571q();
            }
            coordinatorLayout.m25307a(bottomAppBar, i);
            return super.mo24943a(coordinatorLayout, (CoordinatorLayout) bottomAppBar, i);
        }

        /* renamed from: a */
        public boolean mo25262a(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.mo25262a(coordinatorLayout, (CoordinatorLayout) bottomAppBar, view, view2, i, i2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo25566a(BottomAppBar bottomAppBar) {
            super.mo25566a((Behavior) bottomAppBar);
            FloatingActionButton m = bottomAppBar.m25575m();
            if (m != null) {
                m.clearAnimation();
                m.animate().translationY(bottomAppBar.getFabTranslationY()).setInterpolator(AnimationUtils.f825d).setDuration(225L);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public void mo25564b(BottomAppBar bottomAppBar) {
            super.mo25564b((Behavior) bottomAppBar);
            FloatingActionButton m = bottomAppBar.m25575m();
            if (m != null) {
                m.m25223a(this.f897a);
                m.clearAnimation();
                m.animate().translationY((-m.getPaddingBottom()) + (m.getMeasuredHeight() - this.f897a.height())).setInterpolator(AnimationUtils.f824c).setDuration(175L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        C0116a aVar = new C0116a(super.onSaveInstanceState());
        aVar.f898a = this.f886l;
        aVar.f899b = this.f888n;
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p036v7.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0116a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0116a aVar = (C0116a) parcelable;
        super.onRestoreInstanceState(aVar.m23825a());
        this.f886l = aVar.f898a;
        this.f888n = aVar.f899b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.design.bottomappbar.BottomAppBar$a */
    /* loaded from: classes.dex */
    public static class C0116a extends AbsSavedState {
        public static final Parcelable.Creator<C0116a> CREATOR = new Parcelable.ClassLoaderCreator<C0116a>() { // from class: android.support.design.bottomappbar.BottomAppBar.a.1
            /* renamed from: a */
            public C0116a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0116a(parcel, classLoader);
            }

            /* renamed from: a */
            public C0116a createFromParcel(Parcel parcel) {
                return new C0116a(parcel, null);
            }

            /* renamed from: a */
            public C0116a[] newArray(int i) {
                return new C0116a[i];
            }
        };

        /* renamed from: a */
        int f898a;

        /* renamed from: b */
        boolean f899b;

        public C0116a(Parcelable parcelable) {
            super(parcelable);
        }

        public C0116a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f898a = parcel.readInt();
            this.f899b = parcel.readInt() != 0;
        }

        @Override // android.support.p025v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f898a);
            parcel.writeInt(this.f899b ? 1 : 0);
        }
    }
}
