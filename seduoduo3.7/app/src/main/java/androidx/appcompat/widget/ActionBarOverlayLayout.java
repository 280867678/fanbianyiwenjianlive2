package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.graphics.Insets;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements DecorContentParent, NestedScrollingParent, NestedScrollingParent2, NestedScrollingParent3 {

    /* renamed from: a */
    public static final int[] f821a = {C0072R.attr.actionBarSize, 16842841};

    /* renamed from: A */
    public OverScroller f822A;

    /* renamed from: B */
    public ViewPropertyAnimator f823B;

    /* renamed from: C */
    public final AnimatorListenerAdapter f824C;

    /* renamed from: D */
    public final Runnable f825D;

    /* renamed from: E */
    public final Runnable f826E;

    /* renamed from: F */
    public final NestedScrollingParentHelper f827F;

    /* renamed from: b */
    public int f828b;

    /* renamed from: c */
    public int f829c;

    /* renamed from: d */
    public ContentFrameLayout f830d;

    /* renamed from: e */
    public ActionBarContainer f831e;

    /* renamed from: f */
    public DecorToolbar f832f;

    /* renamed from: g */
    public Drawable f833g;

    /* renamed from: h */
    public boolean f834h;

    /* renamed from: i */
    public boolean f835i;

    /* renamed from: j */
    public boolean f836j;

    /* renamed from: k */
    public boolean f837k;

    /* renamed from: l */
    public boolean f838l;

    /* renamed from: m */
    public int f839m;

    /* renamed from: n */
    public int f840n;

    /* renamed from: o */
    public final Rect f841o;

    /* renamed from: p */
    public final Rect f842p;

    /* renamed from: q */
    public final Rect f843q;

    /* renamed from: r */
    public final Rect f844r;

    /* renamed from: s */
    public final Rect f845s;

    /* renamed from: t */
    public final Rect f846t;

    /* renamed from: u */
    public final Rect f847u;
    @NonNull

    /* renamed from: v */
    public WindowInsetsCompat f848v;
    @NonNull

    /* renamed from: w */
    public WindowInsetsCompat f849w;
    @NonNull

    /* renamed from: x */
    public WindowInsetsCompat f850x;
    @NonNull

    /* renamed from: y */
    public WindowInsetsCompat f851y;

    /* renamed from: z */
    public ActionBarVisibilityCallback f852z;

    /* loaded from: classes.dex */
    public interface ActionBarVisibilityCallback {
        /* renamed from: a */
        void mo42168a();

        /* renamed from: a */
        void mo42167a(int i);

        /* renamed from: a */
        void mo42166a(boolean z);

        /* renamed from: b */
        void mo42165b();

        /* renamed from: c */
        void mo42164c();

        /* renamed from: d */
        void mo42163d();
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m42178a(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f821a);
        boolean z = false;
        this.f828b = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f833g = obtainStyledAttributes.getDrawable(1);
        setWillNotDraw(this.f833g == null);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z = true;
        }
        this.f834h = z;
        this.f822A = new OverScroller(context);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: b */
    public boolean mo39220b(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    /* renamed from: c */
    public final void m42175c() {
        m42174i();
        this.f826E.run();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: d */
    public boolean mo41925d() {
        m42170m();
        return this.f832f.mo41607d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f833g != null && !this.f834h) {
            int bottom = this.f831e.getVisibility() == 0 ? (int) (this.f831e.getBottom() + this.f831e.getTranslationY() + 0.5f) : 0;
            this.f833g.setBounds(0, bottom, getWidth(), this.f833g.getIntrinsicHeight() + bottom);
            this.f833g.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: e */
    public boolean mo41924e() {
        m42170m();
        return this.f832f.mo41604e();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: f */
    public void mo41923f() {
        m42170m();
        this.f832f.mo41603f();
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            return super.fitSystemWindows(rect);
        }
        m42170m();
        boolean a = m42176a((View) this.f831e, rect, true, true, false, true);
        this.f844r.set(rect);
        ViewUtils.m41569a(this, this.f844r, this.f841o);
        if (!this.f845s.equals(this.f844r)) {
            this.f845s.set(this.f844r);
            a = true;
        }
        if (!this.f842p.equals(this.f841o)) {
            this.f842p.set(this.f841o);
            a = true;
        }
        if (a) {
            requestLayout();
        }
        return true;
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: g */
    public boolean mo41922g() {
        m42170m();
        return this.f832f.mo41602g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f831e;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f827F.m39687a();
    }

    public CharSequence getTitle() {
        m42170m();
        return this.f832f.getTitle();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: h */
    public void mo41921h() {
        m42170m();
        this.f832f.mo41596m();
    }

    /* renamed from: i */
    public void m42174i() {
        removeCallbacks(this.f825D);
        removeCallbacks(this.f826E);
        ViewPropertyAnimator viewPropertyAnimator = this.f823B;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* renamed from: j */
    public boolean m42173j() {
        return this.f835i;
    }

    /* renamed from: k */
    public final void m42172k() {
        m42174i();
        postDelayed(this.f826E, 600L);
    }

    /* renamed from: l */
    public final void m42171l() {
        m42174i();
        postDelayed(this.f825D, 600L);
    }

    /* renamed from: m */
    public void m42170m() {
        if (this.f830d == null) {
            this.f830d = (ContentFrameLayout) findViewById(C0072R.C0076id.action_bar_activity_content);
            this.f831e = (ActionBarContainer) findViewById(C0072R.C0076id.action_bar_container);
            this.f832f = m42177a(findViewById(C0072R.C0076id.action_bar));
        }
    }

    /* renamed from: n */
    public final void m42169n() {
        m42174i();
        this.f825D.run();
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(@NonNull WindowInsets windowInsets) {
        m42170m();
        WindowInsetsCompat a = WindowInsetsCompat.m39496a(windowInsets, this);
        boolean a2 = m42176a((View) this.f831e, new Rect(a.m39483h(), a.m39481j(), a.m39482i(), a.m39484g()), true, true, false, true);
        ViewCompat.m39637a(this, a, this.f841o);
        Rect rect = this.f841o;
        this.f848v = a.m39499a(rect.left, rect.top, rect.right, rect.bottom);
        if (!this.f849w.equals(this.f848v)) {
            this.f849w = this.f848v;
            a2 = true;
        }
        if (!this.f842p.equals(this.f841o)) {
            this.f842p.set(this.f841o);
            a2 = true;
        }
        if (a2) {
            requestLayout();
        }
        return a.m39501a().m39488c().m39491b().m39478m();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m42178a(getContext());
        ViewCompat.m39661P(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m42174i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        m42170m();
        measureChildWithMargins(this.f831e, i, 0, i2, 0);
        LayoutParams layoutParams = (LayoutParams) this.f831e.getLayoutParams();
        int max = Math.max(0, this.f831e.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
        int max2 = Math.max(0, this.f831e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f831e.getMeasuredState());
        boolean z = (ViewCompat.m39673D(this) & 256) != 0;
        if (z) {
            i3 = this.f828b;
            if (this.f836j && this.f831e.getTabContainer() != null) {
                i3 += this.f828b;
            }
        } else {
            i3 = this.f831e.getVisibility() != 8 ? this.f831e.getMeasuredHeight() : 0;
        }
        this.f843q.set(this.f841o);
        if (Build.VERSION.SDK_INT >= 21) {
            this.f850x = this.f848v;
        } else {
            this.f846t.set(this.f844r);
        }
        if (!this.f835i && !z) {
            Rect rect = this.f843q;
            rect.top += i3;
            rect.bottom += 0;
            if (Build.VERSION.SDK_INT >= 21) {
                this.f850x = this.f850x.m39499a(0, i3, 0, 0);
            }
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.f850x = new WindowInsetsCompat.Builder(this.f850x).m39473b(Insets.m40044a(this.f850x.m39483h(), this.f850x.m39481j() + i3, this.f850x.m39482i(), this.f850x.m39484g() + 0)).m39476a();
        } else {
            Rect rect2 = this.f846t;
            rect2.top += i3;
            rect2.bottom += 0;
        }
        m42176a((View) this.f830d, this.f843q, true, true, true, true);
        if (Build.VERSION.SDK_INT >= 21 && !this.f851y.equals(this.f850x)) {
            WindowInsetsCompat windowInsetsCompat = this.f850x;
            this.f851y = windowInsetsCompat;
            ViewCompat.m39638a(this.f830d, windowInsetsCompat);
        } else if (Build.VERSION.SDK_INT < 21 && !this.f847u.equals(this.f846t)) {
            this.f847u.set(this.f846t);
            this.f830d.m41931a(this.f846t);
        }
        measureChildWithMargins(this.f830d, i, 0, i2, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.f830d.getLayoutParams();
        int max3 = Math.max(max, this.f830d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
        int max4 = Math.max(max2, this.f830d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f830d.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f837k || !z) {
            return false;
        }
        if (m42179a(f2)) {
            m42175c();
        } else {
            m42169n();
        }
        this.f838l = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        this.f839m += i2;
        setActionBarHideOffset(this.f839m);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f827F.m39684a(view, view2, i);
        this.f839m = getActionBarHideOffset();
        m42174i();
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.f852z;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.mo42163d();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f831e.getVisibility() != 0) {
            return false;
        }
        return this.f837k;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        if (this.f837k && !this.f838l) {
            if (this.f839m <= this.f831e.getHeight()) {
                m42171l();
            } else {
                m42172k();
            }
        }
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.f852z;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.mo42165b();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.onWindowSystemUiVisibilityChanged(i);
        }
        m42170m();
        int i2 = this.f840n ^ i;
        this.f840n = i;
        boolean z = false;
        boolean z2 = (i & 4) == 0;
        if ((i & 256) != 0) {
            z = true;
        }
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.f852z;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.mo42166a(!z);
            if (z2 || !z) {
                this.f852z.mo42168a();
            } else {
                this.f852z.mo42164c();
            }
        }
        if ((i2 & 256) != 0 && this.f852z != null) {
            ViewCompat.m39661P(this);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f829c = i;
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.f852z;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.mo42167a(i);
        }
    }

    public void setActionBarHideOffset(int i) {
        m42174i();
        this.f831e.setTranslationY(-Math.max(0, Math.min(i, this.f831e.getHeight())));
    }

    public void setActionBarVisibilityCallback(ActionBarVisibilityCallback actionBarVisibilityCallback) {
        this.f852z = actionBarVisibilityCallback;
        if (getWindowToken() != null) {
            this.f852z.mo42167a(this.f829c);
            int i = this.f840n;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                ViewCompat.m39661P(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.f836j = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.f837k) {
            this.f837k = z;
            if (!z) {
                m42174i();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i) {
        m42170m();
        this.f832f.setIcon(i);
    }

    public void setLogo(int i) {
        m42170m();
        this.f832f.mo41609c(i);
    }

    public void setOverlayMode(boolean z) {
        this.f835i = z;
        this.f834h = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setWindowCallback(Window.Callback callback) {
        m42170m();
        this.f832f.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setWindowTitle(CharSequence charSequence) {
        m42170m();
        this.f832f.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f829c = 0;
        this.f841o = new Rect();
        this.f842p = new Rect();
        this.f843q = new Rect();
        this.f844r = new Rect();
        this.f845s = new Rect();
        this.f846t = new Rect();
        this.f847u = new Rect();
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.f3661a;
        this.f848v = windowInsetsCompat;
        this.f849w = windowInsetsCompat;
        this.f850x = windowInsetsCompat;
        this.f851y = windowInsetsCompat;
        this.f824C = new AnimatorListenerAdapter() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f823B = null;
                actionBarOverlayLayout.f838l = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f823B = null;
                actionBarOverlayLayout.f838l = false;
            }
        };
        this.f825D = new Runnable() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.2
            @Override // java.lang.Runnable
            public void run() {
                ActionBarOverlayLayout.this.m42174i();
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f823B = actionBarOverlayLayout.f831e.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f824C);
            }
        };
        this.f826E = new Runnable() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.3
            @Override // java.lang.Runnable
            public void run() {
                ActionBarOverlayLayout.this.m42174i();
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f823B = actionBarOverlayLayout.f831e.animate().translationY(-ActionBarOverlayLayout.this.f831e.getHeight()).setListener(ActionBarOverlayLayout.this.f824C);
            }
        };
        m42178a(context);
        this.f827F = new NestedScrollingParentHelper(this);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: b */
    public boolean mo41926b() {
        m42170m();
        return this.f832f.mo41615b();
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m42170m();
        this.f832f.setIcon(drawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m42176a(@androidx.annotation.NonNull android.view.View r3, @androidx.annotation.NonNull android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.LayoutParams) r3
            r0 = 1
            if (r5 == 0) goto L13
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L13
            r3.leftMargin = r1
            r5 = 1
            goto L14
        L13:
            r5 = 0
        L14:
            if (r6 == 0) goto L1f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L1f
            r3.topMargin = r1
            r5 = 1
        L1f:
            if (r8 == 0) goto L2a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L2a
            r3.rightMargin = r8
            r5 = 1
        L2a:
            if (r7 == 0) goto L35
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L35
            r3.bottomMargin = r4
            r5 = 1
        L35:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.m42176a(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* renamed from: a */
    public void mo39232a(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        mo39233a(view, i, i2, i3, i4, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39229a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39235a(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39233a(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39231a(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    /* renamed from: a */
    public final DecorToolbar m42177a(View view) {
        if (view instanceof DecorToolbar) {
            return (DecorToolbar) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    /* renamed from: a */
    public final boolean m42179a(float f) {
        this.f822A.fling(0, 0, 0, (int) f, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f822A.getFinalY() > this.f831e.getHeight();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: a */
    public void mo41928a(int i) {
        m42170m();
        if (i == 2) {
            this.f832f.mo41597l();
        } else if (i == 5) {
            this.f832f.mo41594o();
        } else if (i == 109) {
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: a */
    public boolean mo41929a() {
        m42170m();
        return this.f832f.mo41625a();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: a */
    public void mo41927a(Menu menu, MenuPresenter.Callback callback) {
        m42170m();
        this.f832f.mo41621a(menu, callback);
    }
}
