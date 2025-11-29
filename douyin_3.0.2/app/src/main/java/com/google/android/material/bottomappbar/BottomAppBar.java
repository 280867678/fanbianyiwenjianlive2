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
import com.google.android.material.C3846R;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p202a.C3850a;
import com.google.android.material.p207f.MaterialResources;
import com.google.android.material.p210i.MaterialShapeDrawable;
import com.google.android.material.p210i.ShapePathModel;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.AbstractC0322a {

    /* renamed from: e */
    public static final int f21837e = 0;

    /* renamed from: f */
    public static final int f21838f = 1;

    /* renamed from: h */
    private static final long f21839h = 300;

    /* renamed from: g */
    AnimatorListenerAdapter f21840g;

    /* renamed from: i */
    private final int f21841i;

    /* renamed from: j */
    private final MaterialShapeDrawable f21842j;

    /* renamed from: k */
    private final BottomAppBarTopEdgeTreatment f21843k;
    @Nullable

    /* renamed from: l */
    private Animator f21844l;
    @Nullable

    /* renamed from: m */
    private Animator f21845m;
    @Nullable

    /* renamed from: n */
    private Animator f21846n;

    /* renamed from: o */
    private int f21847o;

    /* renamed from: p */
    private boolean f21848p;

    /* renamed from: q */
    private boolean f21849q;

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
        this(context, attributeSet, C3846R.attr.bottomAppBarStyle);
    }

    public BottomAppBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f21849q = true;
        this.f21840g = new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BottomAppBar bottomAppBar = BottomAppBar.this;
                bottomAppBar.m15354a(bottomAppBar.f21849q);
                BottomAppBar bottomAppBar2 = BottomAppBar.this;
                bottomAppBar2.m15364a(bottomAppBar2.f21847o, BottomAppBar.this.f21849q);
            }
        };
        TypedArray a = ThemeEnforcement.m14635a(context, attributeSet, C3846R.styleable.BottomAppBar, i, C3846R.style.Widget_MaterialComponents_BottomAppBar, new int[0]);
        ColorStateList a2 = MaterialResources.m14973a(context, a, C3846R.styleable.BottomAppBar_backgroundTint);
        this.f21847o = a.getInt(C3846R.styleable.BottomAppBar_fabAlignmentMode, 0);
        this.f21848p = a.getBoolean(C3846R.styleable.BottomAppBar_hideOnScroll, false);
        a.recycle();
        this.f21841i = getResources().getDimensionPixelOffset(C3846R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        this.f21843k = new BottomAppBarTopEdgeTreatment(a.getDimensionPixelOffset(C3846R.styleable.BottomAppBar_fabCradleMargin, 0), a.getDimensionPixelOffset(C3846R.styleable.BottomAppBar_fabCradleRoundedCornerRadius, 0), a.getDimensionPixelOffset(C3846R.styleable.BottomAppBar_fabCradleVerticalOffset, 0));
        ShapePathModel hVar = new ShapePathModel();
        hVar.m14786b(this.f21843k);
        this.f21842j = new MaterialShapeDrawable(hVar);
        this.f21842j.m14825a(true);
        this.f21842j.m14827a(Paint.Style.FILL);
        DrawableCompat.m35688a(this.f21842j, a2);
        ViewCompat.m35300a(this, this.f21842j);
    }

    public int getFabAlignmentMode() {
        return this.f21847o;
    }

    public void setFabAlignmentMode(int i) {
        m15345c(i);
        m15364a(i, this.f21849q);
        this.f21847o = i;
    }

    public void setBackgroundTint(@Nullable ColorStateList colorStateList) {
        DrawableCompat.m35688a(this.f21842j, colorStateList);
    }

    @Nullable
    public ColorStateList getBackgroundTint() {
        return this.f21842j.m14824b();
    }

    public float getFabCradleMargin() {
        return this.f21843k.m15315d();
    }

    public void setFabCradleMargin(@Dimension float f) {
        if (f != getFabCradleMargin()) {
            this.f21843k.m15314d(f);
            this.f21842j.invalidateSelf();
        }
    }

    @Dimension
    public float getFabCradleRoundedCornerRadius() {
        return this.f21843k.m15313e();
    }

    public void setFabCradleRoundedCornerRadius(@Dimension float f) {
        if (f != getFabCradleRoundedCornerRadius()) {
            this.f21843k.m15312e(f);
            this.f21842j.invalidateSelf();
        }
    }

    @Dimension
    public float getCradleVerticalOffset() {
        return this.f21843k.m15319b();
    }

    public void setCradleVerticalOffset(@Dimension float f) {
        if (f != getCradleVerticalOffset()) {
            this.f21843k.m15318b(f);
            this.f21842j.invalidateSelf();
        }
    }

    public boolean getHideOnScroll() {
        return this.f21848p;
    }

    public void setHideOnScroll(boolean z) {
        this.f21848p = z;
    }

    /* renamed from: b */
    public void m15352b(@MenuRes int i) {
        getMenu().clear();
        m37880a(i);
    }

    void setFabDiameter(@AbstractC0059Px int i) {
        float f = i;
        if (f != this.f21843k.m15317c()) {
            this.f21843k.m15316c(f);
            this.f21842j.invalidateSelf();
        }
    }

    /* renamed from: c */
    private void m15345c(int i) {
        if (this.f21847o != i && ViewCompat.m35274ae(this)) {
            Animator animator = this.f21845m;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            m15365a(i, arrayList);
            m15351b(i, arrayList);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.f21845m = animatorSet;
            this.f21845m.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    BottomAppBar.this.f21845m = null;
                }
            });
            this.f21845m.start();
        }
    }

    /* renamed from: a */
    private void m15365a(int i, List<Animator> list) {
        if (this.f21849q) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f21843k.m15321a(), m15342d(i));
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    BottomAppBar.this.f21843k.m15320a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    BottomAppBar.this.f21842j.invalidateSelf();
                }
            });
            ofFloat.setDuration(f21839h);
            list.add(ofFloat);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    /* renamed from: n */
    public FloatingActionButton m15336n() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).m36570d(this)) {
            if (view instanceof FloatingActionButton) {
                return (FloatingActionButton) view;
            }
        }
        return null;
    }

    /* renamed from: o */
    private boolean m15335o() {
        FloatingActionButton n = m15336n();
        return n != null && n.m14935e();
    }

    /* renamed from: b */
    private void m15351b(int i, List<Animator> list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m15336n(), "translationX", m15342d(i));
        ofFloat.setDuration(f21839h);
        list.add(ofFloat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15364a(int i, boolean z) {
        if (ViewCompat.m35274ae(this)) {
            Animator animator = this.f21846n;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (!m15335o()) {
                i = 0;
                z = false;
            }
            m15363a(i, z, arrayList);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.f21846n = animatorSet;
            this.f21846n.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    BottomAppBar.this.f21846n = null;
                }
            });
            this.f21846n.start();
        }
    }

    /* renamed from: a */
    private void m15363a(final int i, final boolean z, List<Animator> list) {
        final ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            Animator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            if ((this.f21849q || (z && m15335o())) && (this.f21847o == 1 || i == 1)) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.4

                    /* renamed from: a */
                    public boolean f21853a;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        this.f21853a = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (!this.f21853a) {
                            BottomAppBar.this.m15362a(actionMenuView, i, z);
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
    public void m15354a(boolean z) {
        if (ViewCompat.m35274ae(this)) {
            Animator animator = this.f21844l;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            m15353a(z && m15335o(), arrayList);
            m15346b(z, arrayList);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.f21844l = animatorSet;
            this.f21844l.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomappbar.BottomAppBar.5
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    BottomAppBar.this.f21844l = null;
                }
            });
            this.f21844l.start();
        }
    }

    /* renamed from: a */
    private void m15353a(boolean z, List<Animator> list) {
        if (z) {
            this.f21843k.m15320a(getFabTranslationX());
        }
        float[] fArr = new float[2];
        fArr[0] = this.f21842j.m14812d();
        fArr[1] = z ? 1.0f : 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.bottomappbar.BottomAppBar.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BottomAppBar.this.f21842j.m14834a(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.setDuration(f21839h);
        list.add(ofFloat);
    }

    /* renamed from: b */
    private void m15346b(boolean z, List<Animator> list) {
        FloatingActionButton n = m15336n();
        if (n != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(n, "translationY", m15347b(z));
            ofFloat.setDuration(f21839h);
            list.add(ofFloat);
        }
    }

    /* renamed from: b */
    private float m15347b(boolean z) {
        FloatingActionButton n = m15336n();
        if (n == null) {
            return 0.0f;
        }
        Rect rect = new Rect();
        n.m14952a(rect);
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
        return m15347b(this.f21849q);
    }

    /* renamed from: d */
    private int m15342d(int i) {
        int i2 = 1;
        boolean z = ViewCompat.m35191p(this) == 1;
        if (i != 1) {
            return 0;
        }
        int measuredWidth = (getMeasuredWidth() / 2) - this.f21841i;
        if (z) {
            i2 = -1;
        }
        return measuredWidth * i2;
    }

    private float getFabTranslationX() {
        return m15342d(this.f21847o);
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
    public void m15362a(ActionMenuView actionMenuView, int i, boolean z) {
        boolean z2 = ViewCompat.m35191p(this) == 1;
        int i2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).f78a & GravityCompat.f4071d) == 8388611) {
                i2 = Math.max(i2, z2 ? childAt.getLeft() : childAt.getRight());
            }
        }
        actionMenuView.setTranslationX((i != 1 || !z) ? 0.0f : i2 - (z2 ? actionMenuView.getRight() : actionMenuView.getLeft()));
    }

    /* renamed from: p */
    private void m15334p() {
        Animator animator = this.f21844l;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f21846n;
        if (animator2 != null) {
            animator2.cancel();
        }
        Animator animator3 = this.f21845m;
        if (animator3 != null) {
            animator3.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public boolean m15333q() {
        Animator animator;
        Animator animator2;
        Animator animator3 = this.f21844l;
        return (animator3 != null && animator3.isRunning()) || ((animator = this.f21846n) != null && animator.isRunning()) || ((animator2 = this.f21845m) != null && animator2.isRunning());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m15334p();
        m15332r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m15332r() {
        this.f21843k.m15320a(getFabTranslationX());
        FloatingActionButton n = m15336n();
        this.f21842j.m14834a((!this.f21849q || !m15335o()) ? 0.0f : 1.0f);
        if (n != null) {
            n.setTranslationY(getFabTranslationY());
            n.setTranslationX(getFabTranslationX());
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            actionMenuView.setAlpha(1.0f);
            if (!m15335o()) {
                m15362a(actionMenuView, 0, false);
            } else {
                m15362a(actionMenuView, this.f21847o, this.f21849q);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15355a(@NonNull FloatingActionButton floatingActionButton) {
        m15348b(floatingActionButton);
        floatingActionButton.m14940c(this.f21840g);
        floatingActionButton.m14953a(this.f21840g);
    }

    /* renamed from: b */
    private void m15348b(@NonNull FloatingActionButton floatingActionButton) {
        floatingActionButton.m14936d(this.f21840g);
        floatingActionButton.m14945b(this.f21840g);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0322a
    @NonNull
    public CoordinatorLayout.Behavior<BottomAppBar> getBehavior() {
        return new Behavior();
    }

    /* loaded from: classes.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: c */
        private final Rect f21861c = new Rect();

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: a */
        private boolean m15328a(FloatingActionButton floatingActionButton, BottomAppBar bottomAppBar) {
            ((CoordinatorLayout.C0324c) floatingActionButton.getLayoutParams()).f2706d = 17;
            bottomAppBar.m15355a(floatingActionButton);
            return true;
        }

        /* renamed from: a */
        public boolean mo6159a(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i) {
            FloatingActionButton n = bottomAppBar.m15336n();
            if (n != null) {
                m15328a(n, bottomAppBar);
                n.m14944b(this.f21861c);
                bottomAppBar.setFabDiameter(this.f21861c.height());
            }
            if (!bottomAppBar.m15333q()) {
                bottomAppBar.m15332r();
            }
            coordinatorLayout.m36580b(bottomAppBar, i);
            return super.mo6159a(coordinatorLayout, (CoordinatorLayout) bottomAppBar, i);
        }

        /* renamed from: a */
        public boolean mo6187a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull BottomAppBar bottomAppBar, @NonNull View view, @NonNull View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.mo6187a(coordinatorLayout, (CoordinatorLayout) bottomAppBar, view, view2, i, i2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void mo15327b(BottomAppBar bottomAppBar) {
            super.mo15327b((Behavior) bottomAppBar);
            FloatingActionButton n = bottomAppBar.m15336n();
            if (n != null) {
                n.clearAnimation();
                n.animate().translationY(bottomAppBar.getFabTranslationY()).setInterpolator(C3850a.f21680d).setDuration(225L);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public void mo15325c(BottomAppBar bottomAppBar) {
            super.mo15325c(bottomAppBar);
            FloatingActionButton n = bottomAppBar.m15336n();
            if (n != null) {
                n.m14952a(this.f21861c);
                n.clearAnimation();
                n.animate().translationY((-n.getPaddingBottom()) + (n.getMeasuredHeight() - this.f21861c.height())).setInterpolator(C3850a.f21679c).setDuration(175L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f21862a = this.f21847o;
        savedState.f21863b = this.f21849q;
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
        this.f21847o = savedState.f21862a;
        this.f21849q = savedState.f21863b;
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
        int f21862a;

        /* renamed from: b */
        boolean f21863b;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f21862a = parcel.readInt();
            this.f21863b = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f21862a);
            parcel.writeInt(this.f21863b ? 1 : 0);
        }
    }
}
