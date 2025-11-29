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
import androidx.annotation.Dimension;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.i.h;
import com.google.android.material.internal.k;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {
    private static final long o1 = 300;
    public static final int p1 = 0;
    public static final int q1 = 1;
    private final int e1;
    private final com.google.android.material.i.e f1;
    private final com.google.android.material.bottomappbar.a g1;
    @Nullable
    private Animator h1;
    @Nullable
    private Animator i1;
    @Nullable
    private Animator j1;
    private int k1;
    private boolean l1;
    private boolean m1;
    AnimatorListenerAdapter n1;

    /* loaded from: classes.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {
        private final Rect h = new Rect();

        public Behavior() {
        }

        private boolean a(FloatingActionButton floatingActionButton, BottomAppBar bottomAppBar) {
            ((CoordinatorLayout.d) floatingActionButton.getLayoutParams()).f635d = 17;
            bottomAppBar.a(floatingActionButton);
            return true;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public void c(BottomAppBar bottomAppBar) {
            super.c(bottomAppBar);
            FloatingActionButton n = bottomAppBar.n();
            if (n != null) {
                n.clearAnimation();
                n.animate().translationY(bottomAppBar.getFabTranslationY()).setInterpolator(com.google.android.material.a.a.f6759d).setDuration(225L);
            }
        }

        public boolean a(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i) {
            FloatingActionButton n = bottomAppBar.n();
            if (n != null) {
                a(n, bottomAppBar);
                n.b(this.h);
                bottomAppBar.setFabDiameter(this.h.height());
            }
            if (!bottomAppBar.o()) {
                bottomAppBar.q();
            }
            coordinatorLayout.c(bottomAppBar, i);
            return super.a(coordinatorLayout, (CoordinatorLayout) bottomAppBar, i);
        }

        /* renamed from: a */
        public boolean b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull BottomAppBar bottomAppBar, @NonNull View view, @NonNull View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.b(coordinatorLayout, bottomAppBar, view, view2, i, i2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void b(BottomAppBar bottomAppBar) {
            super.b((Behavior) bottomAppBar);
            FloatingActionButton n = bottomAppBar.n();
            if (n != null) {
                n.a(this.h);
                n.clearAnimation();
                n.animate().translationY((-n.getPaddingBottom()) + (n.getMeasuredHeight() - this.h.height())).setInterpolator(com.google.android.material.a.a.f6758c).setDuration(175L);
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface FabAlignmentMode {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int o0;
        boolean p0;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0);
            parcel.writeInt(this.p0 ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0 = parcel.readInt();
            this.p0 = parcel.readInt() != 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.i1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BottomAppBar.this.g1.e(((Float) valueAnimator.getAnimatedValue()).floatValue());
            BottomAppBar.this.f1.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.j1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {
        public boolean o0;
        final /* synthetic */ ActionMenuView p0;
        final /* synthetic */ int q0;
        final /* synthetic */ boolean r0;

        d(ActionMenuView actionMenuView, int i, boolean z) {
            this.p0 = actionMenuView;
            this.q0 = i;
            this.r0 = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.o0 = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.o0) {
                BottomAppBar.this.a(this.p0, this.q0, this.r0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.h1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements ValueAnimator.AnimatorUpdateListener {
        f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BottomAppBar.this.f1.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* loaded from: classes.dex */
    class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.b(bottomAppBar.m1);
            BottomAppBar bottomAppBar2 = BottomAppBar.this;
            bottomAppBar2.a(bottomAppBar2.k1, BottomAppBar.this.m1);
        }
    }

    public BottomAppBar(Context context) {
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

    private float getFabTranslationX() {
        return c(this.k1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationY() {
        return a(this.m1);
    }

    private void m() {
        Animator animator = this.h1;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.j1;
        if (animator2 != null) {
            animator2.cancel();
        }
        Animator animator3 = this.i1;
        if (animator3 != null) {
            animator3.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public FloatingActionButton n() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).c(this)) {
            if (view instanceof FloatingActionButton) {
                return (FloatingActionButton) view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o() {
        Animator animator;
        Animator animator2;
        Animator animator3 = this.h1;
        return (animator3 != null && animator3.isRunning()) || ((animator = this.j1) != null && animator.isRunning()) || ((animator2 = this.i1) != null && animator2.isRunning());
    }

    private boolean p() {
        FloatingActionButton n = n();
        return n != null && n.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        this.g1.e(getFabTranslationX());
        FloatingActionButton n = n();
        this.f1.a((!this.m1 || !p()) ? 0.0f : 1.0f);
        if (n != null) {
            n.setTranslationY(getFabTranslationY());
            n.setTranslationX(getFabTranslationX());
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            actionMenuView.setAlpha(1.0f);
            if (!p()) {
                a(actionMenuView, 0, false);
            } else {
                a(actionMenuView, this.k1, this.m1);
            }
        }
    }

    @Nullable
    public ColorStateList getBackgroundTint() {
        return this.f1.h();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public CoordinatorLayout.Behavior<BottomAppBar> getBehavior() {
        return new Behavior();
    }

    @Dimension
    public float getCradleVerticalOffset() {
        return this.g1.a();
    }

    public int getFabAlignmentMode() {
        return this.k1;
    }

    public float getFabCradleMargin() {
        return this.g1.b();
    }

    @Dimension
    public float getFabCradleRoundedCornerRadius() {
        return this.g1.c();
    }

    public boolean getHideOnScroll() {
        return this.l1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m();
        q();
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
        this.k1 = savedState.o0;
        this.m1 = savedState.p0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.o0 = this.k1;
        savedState.p0 = this.m1;
        return savedState;
    }

    public void setBackgroundTint(@Nullable ColorStateList colorStateList) {
        androidx.core.graphics.drawable.a.a(this.f1, colorStateList);
    }

    public void setCradleVerticalOffset(@Dimension float f2) {
        if (f2 != getCradleVerticalOffset()) {
            this.g1.a(f2);
            this.f1.invalidateSelf();
        }
    }

    public void setFabAlignmentMode(int i) {
        d(i);
        a(i, this.m1);
        this.k1 = i;
    }

    public void setFabCradleMargin(@Dimension float f2) {
        if (f2 != getFabCradleMargin()) {
            this.g1.b(f2);
            this.f1.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(@Dimension float f2) {
        if (f2 != getFabCradleRoundedCornerRadius()) {
            this.g1.c(f2);
            this.f1.invalidateSelf();
        }
    }

    void setFabDiameter(@Px int i) {
        float f2 = i;
        if (f2 != this.g1.d()) {
            this.g1.d(f2);
            this.f1.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.l1 = z;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public BottomAppBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomAppBarStyle);
    }

    private void d(int i) {
        if (this.k1 != i && ViewCompat.q0(this)) {
            Animator animator = this.i1;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            a(i, arrayList);
            b(i, arrayList);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.i1 = animatorSet;
            this.i1.addListener(new a());
            this.i1.start();
        }
    }

    public BottomAppBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m1 = true;
        this.n1 = new g();
        TypedArray c2 = k.c(context, attributeSet, R.styleable.BottomAppBar, i, R.style.Widget_MaterialComponents_BottomAppBar, new int[0]);
        ColorStateList a2 = com.google.android.material.f.a.a(context, c2, R.styleable.BottomAppBar_backgroundTint);
        this.k1 = c2.getInt(R.styleable.BottomAppBar_fabAlignmentMode, 0);
        this.l1 = c2.getBoolean(R.styleable.BottomAppBar_hideOnScroll, false);
        c2.recycle();
        this.e1 = getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        this.g1 = new com.google.android.material.bottomappbar.a(c2.getDimensionPixelOffset(R.styleable.BottomAppBar_fabCradleMargin, 0), c2.getDimensionPixelOffset(R.styleable.BottomAppBar_fabCradleRoundedCornerRadius, 0), c2.getDimensionPixelOffset(R.styleable.BottomAppBar_fabCradleVerticalOffset, 0));
        h hVar = new h();
        hVar.e(this.g1);
        this.f1 = new com.google.android.material.i.e(hVar);
        this.f1.a(true);
        this.f1.a(Paint.Style.FILL);
        androidx.core.graphics.drawable.a.a(this.f1, a2);
        ViewCompat.a(this, this.f1);
    }

    private int c(int i) {
        int i2 = 1;
        boolean z = ViewCompat.y(this) == 1;
        if (i != 1) {
            return 0;
        }
        int measuredWidth = (getMeasuredWidth() / 2) - this.e1;
        if (z) {
            i2 = -1;
        }
        return measuredWidth * i2;
    }

    public void b(@MenuRes int i) {
        getMenu().clear();
        a(i);
    }

    private void b(int i, List<Animator> list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(n(), "translationX", c(i));
        ofFloat.setDuration(o1);
        list.add(ofFloat);
    }

    private void a(int i, List<Animator> list) {
        if (this.m1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g1.e(), c(i));
            ofFloat.addUpdateListener(new b());
            ofFloat.setDuration(o1);
            list.add(ofFloat);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        if (ViewCompat.q0(this)) {
            Animator animator = this.h1;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            a(z && p(), arrayList);
            b(z, arrayList);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.h1 = animatorSet;
            this.h1.addListener(new e());
            this.h1.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, boolean z) {
        if (ViewCompat.q0(this)) {
            Animator animator = this.j1;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (!p()) {
                i = 0;
                z = false;
            }
            a(i, z, arrayList);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            this.j1 = animatorSet;
            this.j1.addListener(new c());
            this.j1.start();
        }
    }

    private void b(boolean z, List<Animator> list) {
        FloatingActionButton n = n();
        if (n != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(n, "translationY", a(z));
            ofFloat.setDuration(o1);
            list.add(ofFloat);
        }
    }

    private void b(@NonNull FloatingActionButton floatingActionButton) {
        floatingActionButton.c(this.n1);
        floatingActionButton.d(this.n1);
    }

    private void a(int i, boolean z, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null) {
            Animator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            if ((this.m1 || (z && p())) && (this.k1 == 1 || i == 1)) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                ofFloat2.addListener(new d(actionMenuView, i, z));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(150L);
                animatorSet.playSequentially(ofFloat2, ofFloat);
                list.add(animatorSet);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                list.add(ofFloat);
            }
        }
    }

    private void a(boolean z, List<Animator> list) {
        if (z) {
            this.g1.e(getFabTranslationX());
        }
        float[] fArr = new float[2];
        fArr[0] = this.f1.a();
        fArr[1] = z ? 1.0f : 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.addUpdateListener(new f());
        ofFloat.setDuration(o1);
        list.add(ofFloat);
    }

    private float a(boolean z) {
        FloatingActionButton n = n();
        if (n == null) {
            return 0.0f;
        }
        Rect rect = new Rect();
        n.a(rect);
        float height = rect.height();
        if (height == 0.0f) {
            height = n.getMeasuredHeight();
        }
        float height2 = n.getHeight() - rect.height();
        r0 = (-getCradleVerticalOffset()) + (height / 2.0f) + (n.getHeight() - rect.bottom);
        float paddingBottom = height2 - n.getPaddingBottom();
        float f2 = -getMeasuredHeight();
        if (z) {
        }
        return f2 + paddingBottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ActionMenuView actionMenuView, int i, boolean z) {
        boolean z2 = ViewCompat.y(this) == 1;
        int i2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).f42a & androidx.core.view.h.f1107d) == 8388611) {
                i2 = Math.max(i2, z2 ? childAt.getLeft() : childAt.getRight());
            }
        }
        actionMenuView.setTranslationX((i != 1 || !z) ? 0.0f : i2 - (z2 ? actionMenuView.getRight() : actionMenuView.getLeft()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(@NonNull FloatingActionButton floatingActionButton) {
        b(floatingActionButton);
        floatingActionButton.a(this.n1);
        floatingActionButton.b(this.n1);
    }
}
