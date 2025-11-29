package com.google.android.material.appbar;

import android.animation.AnimatorInflater;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.qq.ssw6.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p249h8.ElevationOverlayProvider;
import tencent.p333k.AppCompatResources;
import tencent.p342k8.ThemeEnforcement;
import tencent.p458o0.NestedScrollingChild;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimationUtils;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p713w7.C6152b;
import tencent.p713w7.C6153c;
import tencent.p713w7.C6154d;
import tencent.p713w7.HeaderBehavior;
import tencent.p713w7.HeaderScrollingViewBehavior;
import tencent.p713w7.ViewOffsetHelper;
import tencent.p713w7.ViewUtilsLollipop;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.AbstractC0107b {

    /* renamed from: a */
    public int f1937a;

    /* renamed from: b */
    public int f1938b;

    /* renamed from: c */
    public int f1939c;

    /* renamed from: d */
    public int f1940d;

    /* renamed from: e */
    public boolean f1941e;

    /* renamed from: f */
    public int f1942f;

    /* renamed from: g */
    public WindowInsetsCompat f1943g;

    /* renamed from: h */
    public List<AbstractC0341b> f1944h;

    /* renamed from: i */
    public boolean f1945i;

    /* renamed from: j */
    public boolean f1946j;

    /* renamed from: k */
    public boolean f1947k;

    /* renamed from: l */
    public int f1948l;

    /* renamed from: m */
    public WeakReference<View> f1949m;

    /* renamed from: n */
    public ValueAnimator f1950n;

    /* renamed from: o */
    public int[] f1951o;

    /* renamed from: p */
    public Drawable f1952p;

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* loaded from: classes.dex */
    public static class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        public ScrollingViewBehavior() {
        }

        /* renamed from: E */
        public AppBarLayout m11882E(List<View> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = list.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: d */
        public boolean mo11637d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: g */
        public boolean mo11651g(CoordinatorLayout coordinatorLayout, View view, View view2) {
            CoordinatorLayout.AbstractC0108c cVar = ((CoordinatorLayout.C0111f) view2.getLayoutParams()).f819a;
            if (cVar instanceof BaseBehavior) {
                int bottom = (((view2.getBottom() - view.getTop()) + ((BaseBehavior) cVar).f1953j) + this.f23595e) - m1836D(view2);
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                view.offsetTopAndBottom(bottom);
            }
            if (!(view2 instanceof AppBarLayout)) {
                return false;
            }
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            if (!appBarLayout.f1947k) {
                return false;
            }
            appBarLayout.m11895e(appBarLayout.m11894f(view));
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: h */
        public void mo11881h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                ViewCompat.m6525n(AccessibilityNodeInfoCompat.C4257a.f16860h.m5037a(), coordinatorLayout);
                ViewCompat.m6529j(coordinatorLayout, 0);
                ViewCompat.m6525n(AccessibilityNodeInfoCompat.C4257a.f16861i.m5037a(), coordinatorLayout);
                ViewCompat.m6529j(coordinatorLayout, 0);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: t */
        public boolean mo11880t(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout E = m11882E(coordinatorLayout.m12351l(view));
            if (E != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f23593c;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    E.m11896d(false, !z, true);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5582a.f21226P);
            this.f23596f = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$a */
    /* loaded from: classes.dex */
    public class C0340a implements OnApplyWindowInsetsListener {
        public C0340a() {
        }

        @Override // tencent.p458o0.OnApplyWindowInsetsListener
        /* renamed from: a */
        public WindowInsetsCompat mo6541a(View view, WindowInsetsCompat b0Var) {
            AppBarLayout appBarLayout = AppBarLayout.this;
            Objects.requireNonNull(appBarLayout);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            WindowInsetsCompat b0Var2 = appBarLayout.getFitsSystemWindows() ? b0Var : null;
            if (!Objects.equals(appBarLayout.f1943g, b0Var2)) {
                appBarLayout.f1943g = b0Var2;
                appBarLayout.m11892h();
                appBarLayout.requestLayout();
            }
            return b0Var;
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC0341b<T extends AppBarLayout> {
        /* renamed from: a */
        void mo3445a(T t, int i);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC0343d extends AbstractC0341b<AppBarLayout> {
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m11899a(AbstractC0343d dVar) {
        if (this.f1944h == null) {
            this.f1944h = new ArrayList();
        }
        if (dVar != null && !this.f1944h.contains(dVar)) {
            this.f1944h.add(dVar);
        }
    }

    /* renamed from: b */
    public C0342c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new C0342c((LinearLayout.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C0342c((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C0342c(layoutParams);
    }

    /* renamed from: c */
    public void m11897c(int i) {
        this.f1937a = i;
        if (!willNotDraw()) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            postInvalidateOnAnimation();
        }
        List<AbstractC0341b> list = this.f1944h;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0341b bVar = this.f1944h.get(i2);
                if (bVar != null) {
                    bVar.mo3445a(this, i);
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0342c;
    }

    /* renamed from: d */
    public final void m11896d(boolean z, boolean z2, boolean z3) {
        int i = 0;
        int i2 = (z ? 1 : 2) | (z2 ? 4 : 0);
        if (z3) {
            i = 8;
        }
        this.f1942f = i2 | i;
        requestLayout();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f1952p != null && getTopInset() > 0) {
            int save = canvas.save();
            canvas.translate(0.0f, -this.f1937a);
            this.f1952p.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1952p;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* renamed from: e */
    public boolean m11895e(boolean z) {
        if (this.f1946j == z) {
            return false;
        }
        this.f1946j = z;
        refreshDrawableState();
        if (this.f1947k && (getBackground() instanceof MaterialShapeDrawable)) {
            MaterialShapeDrawable hVar = (MaterialShapeDrawable) getBackground();
            float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
            float f = z ? 0.0f : dimension;
            if (!z) {
                dimension = 0.0f;
            }
            ValueAnimator valueAnimator = this.f1950n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, dimension);
            this.f1950n = ofFloat;
            ofFloat.setDuration(getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.f1950n.setInterpolator(AnimationUtils.f22475a);
            this.f1950n.addUpdateListener(new tencent.p713w7.AppBarLayout(this, hVar));
            this.f1950n.start();
        }
        return true;
    }

    /* renamed from: f */
    public boolean m11894f(View view) {
        int i;
        View view2 = null;
        if (this.f1949m == null && (i = this.f1948l) != -1) {
            View findViewById = view != null ? view.findViewById(i) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.f1948l);
            }
            if (findViewById != null) {
                this.f1949m = new WeakReference<>(findViewById);
            }
        }
        WeakReference<View> weakReference = this.f1949m;
        if (weakReference != null) {
            view2 = weakReference.get();
        }
        if (view2 != null) {
            view = view2;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    /* renamed from: g */
    public final boolean m11893g() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        if (childAt.getVisibility() == 8) {
            return false;
        }
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        return !childAt.getFitsSystemWindows();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0342c(-1, -2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0107b
    public CoordinatorLayout.AbstractC0108c<AppBarLayout> getBehavior() {
        return new Behavior();
    }

    public int getDownNestedPreScrollRange() {
        int i;
        int i2 = this.f1939c;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            C0342c cVar = (C0342c) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = cVar.f1963a;
            if ((i4 & 5) == 5) {
                int i5 = ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin;
                if ((i4 & 8) != 0) {
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    i = i5 + childAt.getMinimumHeight();
                } else if ((i4 & 2) != 0) {
                    AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                    i = i5 + (measuredHeight - childAt.getMinimumHeight());
                } else {
                    i = i5 + measuredHeight;
                }
                if (childCount == 0) {
                    AtomicInteger atomicInteger3 = ViewCompat.f15283a;
                    if (childAt.getFitsSystemWindows()) {
                        i = Math.min(i, measuredHeight - getTopInset());
                    }
                }
                i3 += i;
            } else if (i3 > 0) {
                break;
            }
        }
        int max = Math.max(0, i3);
        this.f1939c = max;
        return max;
    }

    public int getDownNestedScrollRange() {
        int i = this.f1940d;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            C0342c cVar = (C0342c) childAt.getLayoutParams();
            int measuredHeight = ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin + childAt.getMeasuredHeight();
            int i4 = cVar.f1963a;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight;
            if ((i4 & 2) != 0) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                i3 -= childAt.getMinimumHeight();
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f1940d = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f1948l;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f1942f;
    }

    public Drawable getStatusBarForeground() {
        return this.f1952p;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        WindowInsetsCompat b0Var = this.f1943g;
        if (b0Var != null) {
            return b0Var.m6588e();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.f1938b;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            C0342c cVar = (C0342c) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = cVar.f1963a;
            if ((i4 & 1) == 0) {
                break;
            }
            int i5 = measuredHeight + ((LinearLayout.LayoutParams) cVar).topMargin + ((LinearLayout.LayoutParams) cVar).bottomMargin + i3;
            if (i2 == 0) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                if (childAt.getFitsSystemWindows()) {
                    i5 -= getTopInset();
                }
            }
            i3 = i5;
            if ((i4 & 2) != 0) {
                AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                i3 -= childAt.getMinimumHeight();
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f1938b = max;
        return max;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    /* renamed from: h */
    public final void m11892h() {
        setWillNotDraw(!(this.f1952p != null && getTopInset() > 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof MaterialShapeDrawable) {
            AnimatorSetCompat.m2321q0(this, (MaterialShapeDrawable) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (this.f1951o == null) {
            this.f1951o = new int[4];
        }
        int[] iArr = this.f1951o;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.f1945i;
        iArr[0] = z ? R.attr.state_liftable : -2130969611;
        iArr[1] = (!z || !this.f1946j) ? -2130969612 : R.attr.state_lifted;
        iArr[2] = z ? R.attr.state_collapsible : -2130969609;
        iArr[3] = (!z || !this.f1946j) ? -2130969608 : R.attr.state_collapsed;
        return LinearLayout.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference<View> weakReference = this.f1949m;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f1949m = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        super.onLayout(z, i, i2, i3, i4);
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        boolean z3 = true;
        if (getFitsSystemWindows() && m11893g()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                getChildAt(childCount).offsetTopAndBottom(topInset);
            }
        }
        this.f1938b = -1;
        this.f1939c = -1;
        this.f1940d = -1;
        this.f1941e = false;
        int childCount2 = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount2) {
                break;
            } else if (((C0342c) getChildAt(i5).getLayoutParams()).f1964b != null) {
                this.f1941e = true;
                break;
            } else {
                i5++;
            }
        }
        Drawable drawable = this.f1952p;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f1947k) {
            int childCount3 = getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount3) {
                    z2 = false;
                    break;
                }
                int i7 = ((C0342c) getChildAt(i6).getLayoutParams()).f1963a;
                if ((i7 & 1) == 1 && (i7 & 10) != 0) {
                    z2 = true;
                    break;
                }
                i6++;
            }
            if (!z2) {
                z3 = false;
            }
        }
        if (this.f1945i != z3) {
            this.f1945i = z3;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (getFitsSystemWindows() && m11893g()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = AppOpsManagerCompat.m9000h(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i2));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        this.f1938b = -1;
        this.f1939c = -1;
        this.f1940d = -1;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        AnimatorSetCompat.m2323p0(this, f);
    }

    public void setExpanded(boolean z) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        m11896d(z, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z) {
        this.f1947k = z;
    }

    public void setLiftOnScrollTargetViewId(int i) {
        this.f1948l = i;
        WeakReference<View> weakReference = this.f1949m;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f1949m = null;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i == 1) {
            super.setOrientation(i);
            return;
        }
        throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f1952p;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f1952p = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f1952p.setState(getDrawableState());
                }
                Drawable drawable4 = this.f1952p;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                drawable4.setLayoutDirection(getLayoutDirection());
                this.f1952p.setVisible(getVisibility() == 0, false);
                this.f1952p.setCallback(this);
            }
            m11892h();
            AtomicInteger atomicInteger2 = ViewCompat.f15283a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(int i) {
        setStatusBarForeground(AppCompatResources.m7561a(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        ViewUtilsLollipop.m1829a(this, f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f1952p;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1952p;
    }

    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends AppBarLayout> extends HeaderBehavior<T> {

        /* renamed from: j */
        public int f1953j;

        /* renamed from: k */
        public int f1954k;

        /* renamed from: l */
        public ValueAnimator f1955l;

        /* renamed from: m */
        public int f1956m = -1;

        /* renamed from: n */
        public boolean f1957n;

        /* renamed from: o */
        public float f1958o;

        /* renamed from: p */
        public WeakReference<View> f1959p;

        public BaseBehavior() {
        }

        /* renamed from: I */
        public static boolean m11890I(int i, int i2) {
            return (i & i2) == i2;
        }

        @Override // tencent.p713w7.HeaderBehavior
        /* renamed from: D */
        public int mo1841D() {
            return m1834B() + this.f1953j;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00ae  */
        @Override // tencent.p713w7.HeaderBehavior
        /* renamed from: G */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int mo1838G(androidx.coordinatorlayout.widget.CoordinatorLayout r8, android.view.View r9, int r10, int r11, int r12) {
            /*
                r7 = this;
                com.google.android.material.appbar.AppBarLayout r9 = (com.google.android.material.appbar.AppBarLayout) r9
                int r0 = r7.mo1841D()
                r1 = 0
                if (r11 == 0) goto Lb9
                if (r0 < r11) goto Lb9
                if (r0 > r12) goto Lb9
                int r3 = tencent.p147e0.AppOpsManagerCompat.m9000h(r10, r11, r12)
                if (r0 == r3) goto Lbb
                boolean r10 = r9.f1941e
                if (r10 == 0) goto L88
                int r10 = java.lang.Math.abs(r3)
                int r11 = r9.getChildCount()
                r12 = r1
            L20:
                if (r12 >= r11) goto L88
                android.view.View r2 = r9.getChildAt(r12)
                android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
                com.google.android.material.appbar.AppBarLayout$c r4 = (com.google.android.material.appbar.AppBarLayout.C0342c) r4
                android.view.animation.Interpolator r5 = r4.f1964b
                int r6 = r2.getTop()
                if (r10 < r6) goto L85
                int r6 = r2.getBottom()
                if (r10 > r6) goto L85
                if (r5 == 0) goto L88
                int r11 = r4.f1963a
                r12 = r11 & 1
                if (r12 == 0) goto L59
                int r12 = r2.getHeight()
                int r6 = r4.topMargin
                int r12 = r12 + r6
                int r4 = r4.bottomMargin
                int r12 = r12 + r4
                int r12 = r12 + r1
                r11 = r11 & 2
                if (r11 == 0) goto L5a
                java.util.concurrent.atomic.AtomicInteger r11 = tencent.p458o0.ViewCompat.f15283a
                int r11 = r2.getMinimumHeight()
                int r12 = r12 - r11
                goto L5a
            L59:
                r12 = r1
            L5a:
                java.util.concurrent.atomic.AtomicInteger r11 = tencent.p458o0.ViewCompat.f15283a
                boolean r11 = r2.getFitsSystemWindows()
                if (r11 == 0) goto L67
                int r11 = r9.getTopInset()
                int r12 = r12 - r11
            L67:
                if (r12 <= 0) goto L88
                int r11 = r2.getTop()
                int r10 = r10 - r11
                float r11 = (float) r12
                float r10 = (float) r10
                float r10 = r10 / r11
                float r10 = r5.getInterpolation(r10)
                float r10 = r10 * r11
                int r10 = java.lang.Math.round(r10)
                int r11 = java.lang.Integer.signum(r3)
                int r12 = r2.getTop()
                int r12 = r12 + r10
                int r12 = r12 * r11
                goto L89
            L85:
                int r12 = r12 + 1
                goto L20
            L88:
                r12 = r3
            L89:
                tencent.w7.i r10 = r7.f23597a
                if (r10 == 0) goto L92
                boolean r1 = r10.m1830b(r12)
                goto L94
            L92:
                r7.f23598b = r12
            L94:
                int r10 = r0 - r3
                int r11 = r3 - r12
                r7.f1953j = r11
                if (r1 != 0) goto La3
                boolean r11 = r9.f1941e
                if (r11 == 0) goto La3
                r8.m12353h(r9)
            La3:
                int r11 = r7.m1834B()
                r9.m11897c(r11)
                if (r3 >= r0) goto Lae
                r11 = -1
                goto Laf
            Lae:
                r11 = 1
            Laf:
                r4 = r11
                r5 = 0
                r0 = r7
                r1 = r8
                r2 = r9
                r0.m11883P(r1, r2, r3, r4, r5)
                r1 = r10
                goto Lbb
            Lb9:
                r7.f1953j = r1
            Lbb:
                r7.m11884O(r8, r9)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.mo1838G(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int, int, int):int");
        }

        /* renamed from: H */
        public final void m11891H(CoordinatorLayout coordinatorLayout, T t, int i, float f) {
            int i2;
            int abs = Math.abs(mo1841D() - i);
            float abs2 = Math.abs(f);
            if (abs2 > 0.0f) {
                i2 = Math.round((abs / abs2) * 1000.0f) * 3;
            } else {
                i2 = (int) (((abs / t.getHeight()) + 1.0f) * 150.0f);
            }
            int D = mo1841D();
            if (D == i) {
                ValueAnimator valueAnimator = this.f1955l;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f1955l.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.f1955l;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f1955l = valueAnimator3;
                valueAnimator3.setInterpolator(AnimationUtils.f22479e);
                this.f1955l.addUpdateListener(new C6152b(this, coordinatorLayout, t));
            } else {
                valueAnimator2.cancel();
            }
            this.f1955l.setDuration(Math.min(i2, 600));
            this.f1955l.setIntValues(D, i);
            this.f1955l.start();
        }

        /* renamed from: J */
        public final View m11889J(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof NestedScrollingChild) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* renamed from: K */
        public void m11888K(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int[] iArr) {
            int i2;
            int i3;
            if (i != 0) {
                if (i < 0) {
                    i3 = -appBarLayout.getTotalScrollRange();
                    i2 = appBarLayout.getDownNestedPreScrollRange() + i3;
                } else {
                    i3 = -appBarLayout.getUpNestedPreScrollRange();
                    i2 = 0;
                }
                int i4 = i3;
                int i5 = i2;
                if (i4 != i5) {
                    iArr[1] = m1840E(coordinatorLayout, appBarLayout, i, i4, i5);
                }
            }
            if (appBarLayout.f1947k) {
                appBarLayout.m11895e(appBarLayout.m11894f(view));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: L */
        public void m11887L(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int[] iArr) {
            if (i < 0) {
                iArr[1] = m1840E(coordinatorLayout, appBarLayout, i, -appBarLayout.getDownNestedScrollRange(), 0);
            }
            if (i == 0) {
                m11884O(coordinatorLayout, appBarLayout);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
            if (((r4.getTotalScrollRange() != 0) && r3.getHeight() - r5.getHeight() <= r4.getHeight()) != false) goto L17;
         */
        /* renamed from: M */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean m11886M(androidx.coordinatorlayout.widget.CoordinatorLayout r3, com.google.android.material.appbar.AppBarLayout r4, android.view.View r5, int r6, int r7) {
            /*
                r2 = this;
                r6 = r6 & 2
                r0 = 1
                r1 = 0
                if (r6 == 0) goto L2a
                boolean r6 = r4.f1947k
                if (r6 != 0) goto L2b
                int r6 = r4.getTotalScrollRange()
                if (r6 == 0) goto L12
                r6 = r0
                goto L13
            L12:
                r6 = r1
            L13:
                if (r6 == 0) goto L26
                int r3 = r3.getHeight()
                int r5 = r5.getHeight()
                int r3 = r3 - r5
                int r4 = r4.getHeight()
                if (r3 > r4) goto L26
                r3 = r0
                goto L27
            L26:
                r3 = r1
            L27:
                if (r3 == 0) goto L2a
                goto L2b
            L2a:
                r0 = r1
            L2b:
                if (r0 == 0) goto L34
                android.animation.ValueAnimator r3 = r2.f1955l
                if (r3 == 0) goto L34
                r3.cancel()
            L34:
                r3 = 0
                r2.f1959p = r3
                r2.f1954k = r7
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.m11886M(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.View, int, int):boolean");
        }

        /* renamed from: N */
        public final void m11885N(CoordinatorLayout coordinatorLayout, T t) {
            int D = mo1841D();
            int childCount = t.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    i = -1;
                    break;
                }
                View childAt = t.getChildAt(i);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C0342c cVar = (C0342c) childAt.getLayoutParams();
                if (m11890I(cVar.f1963a, 32)) {
                    top -= ((LinearLayout.LayoutParams) cVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) cVar).bottomMargin;
                }
                int i2 = -D;
                if (top <= i2 && bottom >= i2) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                View childAt2 = t.getChildAt(i);
                C0342c cVar2 = (C0342c) childAt2.getLayoutParams();
                int i3 = cVar2.f1963a;
                if ((i3 & 17) == 17) {
                    int i4 = -childAt2.getTop();
                    int i5 = -childAt2.getBottom();
                    if (i == t.getChildCount() - 1) {
                        i5 += t.getTopInset();
                    }
                    if (m11890I(i3, 2)) {
                        AtomicInteger atomicInteger = ViewCompat.f15283a;
                        i5 += childAt2.getMinimumHeight();
                    } else if (m11890I(i3, 5)) {
                        AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                        int minimumHeight = childAt2.getMinimumHeight() + i5;
                        if (D < minimumHeight) {
                            i4 = minimumHeight;
                        } else {
                            i5 = minimumHeight;
                        }
                    }
                    if (m11890I(i3, 32)) {
                        i4 += ((LinearLayout.LayoutParams) cVar2).topMargin;
                        i5 -= ((LinearLayout.LayoutParams) cVar2).bottomMargin;
                    }
                    if (D < (i5 + i4) / 2) {
                        i4 = i5;
                    }
                    m11891H(coordinatorLayout, t, AppOpsManagerCompat.m9000h(i4, -t.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        /* renamed from: O */
        public final void m11884O(CoordinatorLayout coordinatorLayout, T t) {
            AccessibilityNodeInfoCompat.C4257a aVar = AccessibilityNodeInfoCompat.C4257a.f16860h;
            ViewCompat.m6525n(aVar.m5037a(), coordinatorLayout);
            ViewCompat.m6529j(coordinatorLayout, 0);
            AccessibilityNodeInfoCompat.C4257a aVar2 = AccessibilityNodeInfoCompat.C4257a.f16861i;
            ViewCompat.m6525n(aVar2.m5037a(), coordinatorLayout);
            ViewCompat.m6529j(coordinatorLayout, 0);
            View J = m11889J(coordinatorLayout);
            if (J != null && t.getTotalScrollRange() != 0 && (((CoordinatorLayout.C0111f) J.getLayoutParams()).f819a instanceof ScrollingViewBehavior)) {
                if (mo1841D() != (-t.getTotalScrollRange()) && J.canScrollVertically(1)) {
                    ViewCompat.m6524o(coordinatorLayout, aVar, null, new C6154d(this, t, false));
                }
                if (mo1841D() == 0) {
                    return;
                }
                if (J.canScrollVertically(-1)) {
                    int i = -t.getDownNestedPreScrollRange();
                    if (i != 0) {
                        ViewCompat.m6524o(coordinatorLayout, aVar2, null, new C6153c(this, coordinatorLayout, t, J, i));
                        return;
                    }
                    return;
                }
                ViewCompat.m6524o(coordinatorLayout, aVar2, null, new C6154d(this, t, true));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
        /* renamed from: P */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m11883P(androidx.coordinatorlayout.widget.CoordinatorLayout r7, T r8, int r9, int r10, boolean r11) {
            /*
                r6 = this;
                int r0 = java.lang.Math.abs(r9)
                int r1 = r8.getChildCount()
                r2 = 0
                r3 = r2
            La:
                if (r3 >= r1) goto L20
                android.view.View r4 = r8.getChildAt(r3)
                int r5 = r4.getTop()
                if (r0 < r5) goto L1d
                int r5 = r4.getBottom()
                if (r0 > r5) goto L1d
                goto L21
            L1d:
                int r3 = r3 + 1
                goto La
            L20:
                r4 = 0
            L21:
                if (r4 == 0) goto L9f
                android.view.ViewGroup$LayoutParams r0 = r4.getLayoutParams()
                com.google.android.material.appbar.AppBarLayout$c r0 = (com.google.android.material.appbar.AppBarLayout.C0342c) r0
                int r0 = r0.f1963a
                r1 = r0 & 1
                r3 = 1
                if (r1 == 0) goto L5d
                java.util.concurrent.atomic.AtomicInteger r1 = tencent.p458o0.ViewCompat.f15283a
                int r1 = r4.getMinimumHeight()
                if (r10 <= 0) goto L4a
                r10 = r0 & 12
                if (r10 == 0) goto L4a
                int r9 = -r9
                int r10 = r4.getBottom()
                int r10 = r10 - r1
                int r0 = r8.getTopInset()
                int r10 = r10 - r0
                if (r9 < r10) goto L5d
                goto L5b
            L4a:
                r10 = r0 & 2
                if (r10 == 0) goto L5d
                int r9 = -r9
                int r10 = r4.getBottom()
                int r10 = r10 - r1
                int r0 = r8.getTopInset()
                int r10 = r10 - r0
                if (r9 < r10) goto L5d
            L5b:
                r9 = r3
                goto L5e
            L5d:
                r9 = r2
            L5e:
                boolean r10 = r8.f1947k
                if (r10 == 0) goto L6a
                android.view.View r9 = r6.m11889J(r7)
                boolean r9 = r8.m11894f(r9)
            L6a:
                boolean r9 = r8.m11895e(r9)
                if (r11 != 0) goto L9c
                if (r9 == 0) goto L9f
                java.util.List r7 = r7.m12350p(r8)
                int r9 = r7.size()
                r10 = r2
            L7b:
                if (r10 >= r9) goto L9a
                java.lang.Object r11 = r7.get(r10)
                android.view.View r11 = (android.view.View) r11
                android.view.ViewGroup$LayoutParams r11 = r11.getLayoutParams()
                androidx.coordinatorlayout.widget.CoordinatorLayout$f r11 = (androidx.coordinatorlayout.widget.CoordinatorLayout.C0111f) r11
                androidx.coordinatorlayout.widget.CoordinatorLayout$c r11 = r11.f819a
                boolean r0 = r11 instanceof com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior
                if (r0 == 0) goto L97
                com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior r11 = (com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior) r11
                int r7 = r11.f23596f
                if (r7 == 0) goto L9a
                r2 = r3
                goto L9a
            L97:
                int r10 = r10 + 1
                goto L7b
            L9a:
                if (r2 == 0) goto L9f
            L9c:
                r8.jumpDrawablesToCurrentState()
            L9f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.m11883P(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, int, int, boolean):void");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // tencent.p713w7.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: k */
        public boolean mo1832k(CoordinatorLayout coordinatorLayout, View view, int i) {
            int i2;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.mo1832k(coordinatorLayout, appBarLayout, i);
            int pendingAction = appBarLayout.getPendingAction();
            int i3 = this.f1956m;
            if (i3 >= 0 && (pendingAction & 8) == 0) {
                View childAt = appBarLayout.getChildAt(i3);
                int i4 = -childAt.getBottom();
                if (this.f1957n) {
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    i2 = appBarLayout.getTopInset() + childAt.getMinimumHeight() + i4;
                } else {
                    i2 = Math.round(childAt.getHeight() * this.f1958o) + i4;
                }
                m1839F(coordinatorLayout, appBarLayout, i2);
            } else if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i5 = -appBarLayout.getUpNestedPreScrollRange();
                    if (z) {
                        m11891H(coordinatorLayout, appBarLayout, i5, 0.0f);
                    } else {
                        m1839F(coordinatorLayout, appBarLayout, i5);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        m11891H(coordinatorLayout, appBarLayout, 0, 0.0f);
                    } else {
                        m1839F(coordinatorLayout, appBarLayout, 0);
                    }
                }
            }
            appBarLayout.f1942f = 0;
            this.f1956m = -1;
            int h = AppOpsManagerCompat.m9000h(m1834B(), -appBarLayout.getTotalScrollRange(), 0);
            ViewOffsetHelper iVar = this.f23597a;
            if (iVar != null) {
                iVar.m1830b(h);
            } else {
                this.f23598b = h;
            }
            m11883P(coordinatorLayout, appBarLayout, m1834B(), 0, true);
            appBarLayout.m11897c(m1834B());
            m11884O(coordinatorLayout, appBarLayout);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: l */
        public boolean mo1835l(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0111f) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.m12342x(appBarLayout, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: p */
        public /* bridge */ /* synthetic */ void mo11827p(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
            m11888K(coordinatorLayout, (AppBarLayout) view, view2, i2, iArr);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: r */
        public /* bridge */ /* synthetic */ void mo11826r(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            m11887L(coordinatorLayout, (AppBarLayout) view, i4, iArr);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: u */
        public void mo11825u(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (parcelable instanceof C0338a) {
                C0338a aVar = (C0338a) parcelable;
                this.f1956m = aVar.f1960c;
                this.f1958o = aVar.f1961d;
                this.f1957n = aVar.f1962e;
                return;
            }
            this.f1956m = -1;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: v */
        public Parcelable mo11824v(CoordinatorLayout coordinatorLayout, View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            int B = m1834B();
            int childCount = appBarLayout.getChildCount();
            boolean z = false;
            for (int i = 0; i < childCount; i++) {
                View childAt = appBarLayout.getChildAt(i);
                int bottom = childAt.getBottom() + B;
                if (childAt.getTop() + B <= 0 && bottom >= 0) {
                    C0338a aVar = new C0338a(absSavedState);
                    aVar.f1960c = i;
                    AtomicInteger atomicInteger = ViewCompat.f15283a;
                    if (bottom == appBarLayout.getTopInset() + childAt.getMinimumHeight()) {
                        z = true;
                    }
                    aVar.f1962e = z;
                    aVar.f1961d = bottom / childAt.getHeight();
                    return aVar;
                }
            }
            return absSavedState;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: x */
        public /* bridge */ /* synthetic */ boolean mo11823x(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            return m11886M(coordinatorLayout, (AppBarLayout) view, view2, i, i2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
        /* renamed from: z */
        public void mo11822z(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.f1954k == 0 || i == 1) {
                m11885N(coordinatorLayout, appBarLayout);
                if (appBarLayout.f1947k) {
                    appBarLayout.m11895e(appBarLayout.m11894f(view2));
                }
            }
            this.f1959p = new WeakReference<>(view2);
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        /* loaded from: classes.dex */
        public static class C0338a extends tencent.p613t0.AbsSavedState {
            public static final Parcelable.Creator<C0338a> CREATOR = new C0339a();

            /* renamed from: c */
            public int f1960c;

            /* renamed from: d */
            public float f1961d;

            /* renamed from: e */
            public boolean f1962e;

            /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a$a */
            /* loaded from: classes.dex */
            public static class C0339a implements Parcelable.ClassLoaderCreator<C0338a> {
                @Override // android.os.Parcelable.ClassLoaderCreator
                public C0338a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new C0338a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                public Object[] newArray(int i) {
                    return new C0338a[i];
                }

                @Override // android.os.Parcelable.Creator
                public Object createFromParcel(Parcel parcel) {
                    return new C0338a(parcel, null);
                }
            }

            public C0338a(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f1960c = parcel.readInt();
                this.f1961d = parcel.readFloat();
                this.f1962e = parcel.readByte() != 0;
            }

            @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeParcelable(this.f20428a, i);
                parcel.writeInt(this.f1960c);
                parcel.writeFloat(this.f1961d);
                parcel.writeByte(this.f1962e ? (byte) 1 : (byte) 0);
            }

            public C0338a(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.appBarLayoutStyle);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: generateDefaultLayoutParams  reason: collision with other method in class */
    public LinearLayout.LayoutParams mo12555generateDefaultLayoutParams() {
        return new C0342c(-1, -2);
    }

    /* JADX WARN: Finally extract failed */
    public AppBarLayout(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755714), attributeSet, i);
        this.f1938b = -1;
        this.f1939c = -1;
        this.f1940d = -1;
        this.f1942f = 0;
        Context context2 = getContext();
        setOrientation(1);
        setOutlineProvider(ViewOutlineProvider.BOUNDS);
        Context context3 = getContext();
        TypedArray d = ThemeEnforcement.m7401d(context3, attributeSet, ViewUtilsLollipop.f23604a, i, 2131755714, new int[0]);
        try {
            if (d.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, d.getResourceId(0, 0)));
            }
            d.recycle();
            TypedArray d2 = ThemeEnforcement.m7401d(context2, attributeSet, C5582a.f21237a, i, 2131755714, new int[0]);
            Drawable drawable = d2.getDrawable(0);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            setBackground(drawable);
            if (getBackground() instanceof ColorDrawable) {
                MaterialShapeDrawable hVar = new MaterialShapeDrawable();
                hVar.m3862q(ColorStateList.valueOf(((ColorDrawable) getBackground()).getColor()));
                hVar.f19615a.f19638b = new ElevationOverlayProvider(context2);
                hVar.m3878B();
                setBackground(hVar);
            }
            if (d2.hasValue(4)) {
                m11896d(d2.getBoolean(4, false), false, false);
            }
            if (d2.hasValue(3)) {
                ViewUtilsLollipop.m1829a(this, d2.getDimensionPixelSize(3, 0));
            }
            if (d2.hasValue(2)) {
                setKeyboardNavigationCluster(d2.getBoolean(2, false));
            }
            if (d2.hasValue(1)) {
                setTouchscreenBlocksFocus(d2.getBoolean(1, false));
            }
            this.f1947k = d2.getBoolean(5, false);
            this.f1948l = d2.getResourceId(6, -1);
            setStatusBarForeground(d2.getDrawable(7));
            d2.recycle();
            ViewCompat.m6521r(this, new C0340a());
        } catch (Throwable th) {
            d.recycle();
            throw th;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0342c(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: generateLayoutParams  reason: collision with other method in class */
    public LinearLayout.LayoutParams mo12556generateLayoutParams(AttributeSet attributeSet) {
        return new C0342c(getContext(), attributeSet);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$c */
    /* loaded from: classes.dex */
    public static class C0342c extends LinearLayout.LayoutParams {

        /* renamed from: a */
        public int f1963a;

        /* renamed from: b */
        public Interpolator f1964b;

        public C0342c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1963a = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5582a.f21239b);
            this.f1963a = obtainStyledAttributes.getInt(0, 0);
            if (obtainStyledAttributes.hasValue(1)) {
                this.f1964b = android.view.animation.AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(1, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public C0342c(int i, int i2) {
            super(i, i2);
            this.f1963a = 1;
        }

        public C0342c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1963a = 1;
        }

        public C0342c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1963a = 1;
        }

        public C0342c(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1963a = 1;
        }
    }
}
