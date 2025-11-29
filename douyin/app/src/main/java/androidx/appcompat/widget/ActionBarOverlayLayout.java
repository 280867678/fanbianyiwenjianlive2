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
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.m;
import androidx.core.graphics.e;
import androidx.core.view.ViewCompat;
import androidx.core.view.n0;
import androidx.core.view.u;
import androidx.core.view.v;
import androidx.core.view.w;
import androidx.core.view.x;

@SuppressLint({"UnknownNullness"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements n, w, u, v {
    private static final String T0 = "ActionBarOverlayLayout";
    private static final int U0 = 600;
    static final int[] V0 = {R.attr.actionBarSize, 16842841};
    private int A0;
    private final Rect B0;
    private final Rect C0;
    private final Rect D0;
    private final Rect E0;
    private final Rect F0;
    private final Rect G0;
    private final Rect H0;
    @NonNull
    private n0 I0;
    @NonNull
    private n0 J0;
    @NonNull
    private n0 K0;
    @NonNull
    private n0 L0;
    private d M0;
    private OverScroller N0;
    ViewPropertyAnimator O0;
    final AnimatorListenerAdapter P0;
    private final Runnable Q0;
    private final Runnable R0;
    private final x S0;
    private int o0;
    private int p0;
    private ContentFrameLayout q0;
    ActionBarContainer r0;
    private o s0;
    private Drawable t0;
    private boolean u0;
    private boolean v0;
    private boolean w0;
    private boolean x0;
    boolean y0;
    private int z0;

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

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.O0 = null;
            actionBarOverlayLayout.y0 = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.O0 = null;
            actionBarOverlayLayout.y0 = false;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.b();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.O0 = actionBarOverlayLayout.r0.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.P0);
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.b();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.O0 = actionBarOverlayLayout.r0.animate().translationY(-ActionBarOverlayLayout.this.r0.getHeight()).setListener(ActionBarOverlayLayout.this.P0);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a();

        void a(int i);

        void a(boolean z);

        void b();

        void c();

        void d();
    }

    public ActionBarOverlayLayout(@NonNull Context context) {
        this(context, null);
    }

    private void a(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(V0);
        boolean z = false;
        this.o0 = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.t0 = obtainStyledAttributes.getDrawable(1);
        setWillNotDraw(this.t0 == null);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z = true;
        }
        this.u0 = z;
        this.N0 = new OverScroller(context);
    }

    private void n() {
        b();
        this.R0.run();
    }

    private void o() {
        b();
        postDelayed(this.R0, 600L);
    }

    private void p() {
        b();
        postDelayed(this.Q0, 600L);
    }

    private void q() {
        b();
        this.Q0.run();
    }

    @Override // androidx.core.view.u
    public void b(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // androidx.appcompat.widget.n
    public void c() {
        m();
        this.s0.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.appcompat.widget.n
    public boolean d() {
        m();
        return this.s0.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.t0 != null && !this.u0) {
            int bottom = this.r0.getVisibility() == 0 ? (int) (this.r0.getBottom() + this.r0.getTranslationY() + 0.5f) : 0;
            this.t0.setBounds(0, bottom, getWidth(), this.t0.getIntrinsicHeight() + bottom);
            this.t0.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.n
    public boolean e() {
        m();
        return this.s0.e();
    }

    @Override // androidx.appcompat.widget.n
    public boolean f() {
        m();
        return this.s0.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            return super.fitSystemWindows(rect);
        }
        m();
        boolean a2 = a((View) this.r0, rect, true, true, false, true);
        this.E0.set(rect);
        l0.a(this, this.E0, this.B0);
        if (!this.F0.equals(this.E0)) {
            this.F0.set(this.E0);
            a2 = true;
        }
        if (!this.C0.equals(this.B0)) {
            this.C0.set(this.B0);
            a2 = true;
        }
        if (a2) {
            requestLayout();
        }
        return true;
    }

    @Override // androidx.appcompat.widget.n
    public boolean g() {
        m();
        return this.s0.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.r0;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup, androidx.core.view.w
    public int getNestedScrollAxes() {
        return this.S0.a();
    }

    @Override // androidx.appcompat.widget.n
    public CharSequence getTitle() {
        m();
        return this.s0.getTitle();
    }

    @Override // androidx.appcompat.widget.n
    public boolean h() {
        m();
        return this.s0.h();
    }

    @Override // androidx.appcompat.widget.n
    public boolean i() {
        m();
        return this.s0.i();
    }

    @Override // androidx.appcompat.widget.n
    public void j() {
        m();
        this.s0.j();
    }

    public boolean k() {
        return this.x0;
    }

    public boolean l() {
        return this.v0;
    }

    void m() {
        if (this.q0 == null) {
            this.q0 = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.r0 = (ActionBarContainer) findViewById(R.id.action_bar_container);
            this.s0 = a(findViewById(R.id.action_bar));
        }
    }

    @Override // android.view.View
    @RequiresApi(21)
    public WindowInsets onApplyWindowInsets(@NonNull WindowInsets windowInsets) {
        m();
        n0 a2 = n0.a(windowInsets);
        boolean a3 = a((View) this.r0, new Rect(a2.m(), a2.o(), a2.n(), a2.l()), true, true, false, true);
        ViewCompat.a(this, a2, this.B0);
        Rect rect = this.B0;
        this.I0 = a2.a(rect.left, rect.top, rect.right, rect.bottom);
        if (!this.J0.equals(this.I0)) {
            this.J0 = this.I0;
            a3 = true;
        }
        if (!this.C0.equals(this.B0)) {
            this.C0.set(this.B0);
            a3 = true;
        }
        if (a3) {
            requestLayout();
        }
        return a2.a().c().b().w();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        a(getContext());
        ViewCompat.y0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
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
    protected void onMeasure(int i, int i2) {
        int i3;
        m();
        measureChildWithMargins(this.r0, i, 0, i2, 0);
        LayoutParams layoutParams = (LayoutParams) this.r0.getLayoutParams();
        int max = Math.max(0, this.r0.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
        int max2 = Math.max(0, this.r0.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.r0.getMeasuredState());
        boolean z = (ViewCompat.Z(this) & 256) != 0;
        if (z) {
            i3 = this.o0;
            if (this.w0 && this.r0.getTabContainer() != null) {
                i3 += this.o0;
            }
        } else {
            i3 = this.r0.getVisibility() != 8 ? this.r0.getMeasuredHeight() : 0;
        }
        this.D0.set(this.B0);
        if (Build.VERSION.SDK_INT >= 21) {
            this.K0 = this.I0;
        } else {
            this.G0.set(this.E0);
        }
        if (!this.v0 && !z) {
            Rect rect = this.D0;
            rect.top += i3;
            rect.bottom += 0;
            if (Build.VERSION.SDK_INT >= 21) {
                this.K0 = this.K0.a(0, i3, 0, 0);
            }
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.K0 = new n0.a(this.K0).d(e.a(this.K0.m(), this.K0.o() + i3, this.K0.n(), this.K0.l() + 0)).a();
        } else {
            Rect rect2 = this.G0;
            rect2.top += i3;
            rect2.bottom += 0;
        }
        a((View) this.q0, this.D0, true, true, true, true);
        if (Build.VERSION.SDK_INT >= 21 && !this.L0.equals(this.K0)) {
            n0 n0Var = this.K0;
            this.L0 = n0Var;
            ViewCompat.a(this.q0, n0Var);
        } else if (Build.VERSION.SDK_INT < 21 && !this.H0.equals(this.G0)) {
            this.H0.set(this.G0);
            this.q0.a(this.G0);
        }
        measureChildWithMargins(this.q0, i, 0, i2, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.q0.getLayoutParams();
        int max3 = Math.max(max, this.q0.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
        int max4 = Math.max(max2, this.q0.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.q0.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.x0 || !z) {
            return false;
        }
        if (a(f2)) {
            n();
        } else {
            q();
        }
        this.y0 = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        this.z0 += i2;
        setActionBarHideOffset(this.z0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.S0.a(view, view2, i);
        this.z0 = getActionBarHideOffset();
        b();
        d dVar = this.M0;
        if (dVar != null) {
            dVar.d();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.r0.getVisibility() != 0) {
            return false;
        }
        return this.x0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public void onStopNestedScroll(View view) {
        if (this.x0 && !this.y0) {
            if (this.z0 <= this.r0.getHeight()) {
                p();
            } else {
                o();
            }
        }
        d dVar = this.M0;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.onWindowSystemUiVisibilityChanged(i);
        }
        m();
        int i2 = this.A0 ^ i;
        this.A0 = i;
        boolean z = false;
        boolean z2 = (i & 4) == 0;
        if ((i & 256) != 0) {
            z = true;
        }
        d dVar = this.M0;
        if (dVar != null) {
            dVar.a(!z);
            if (z2 || !z) {
                this.M0.a();
            } else {
                this.M0.c();
            }
        }
        if ((i2 & 256) != 0 && this.M0 != null) {
            ViewCompat.y0(this);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.p0 = i;
        d dVar = this.M0;
        if (dVar != null) {
            dVar.a(i);
        }
    }

    public void setActionBarHideOffset(int i) {
        b();
        this.r0.setTranslationY(-Math.max(0, Math.min(i, this.r0.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.M0 = dVar;
        if (getWindowToken() != null) {
            this.M0.a(this.p0);
            int i = this.A0;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                ViewCompat.y0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.w0 = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.x0) {
            this.x0 = z;
            if (!z) {
                b();
                setActionBarHideOffset(0);
            }
        }
    }

    @Override // androidx.appcompat.widget.n
    public void setIcon(int i) {
        m();
        this.s0.setIcon(i);
    }

    @Override // androidx.appcompat.widget.n
    public void setLogo(int i) {
        m();
        this.s0.setLogo(i);
    }

    public void setOverlayMode(boolean z) {
        this.v0 = z;
        this.u0 = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    @Override // androidx.appcompat.widget.n
    public void setUiOptions(int i) {
    }

    @Override // androidx.appcompat.widget.n
    public void setWindowCallback(Window.Callback callback) {
        m();
        this.s0.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.n
    public void setWindowTitle(CharSequence charSequence) {
        m();
        this.s0.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p0 = 0;
        this.B0 = new Rect();
        this.C0 = new Rect();
        this.D0 = new Rect();
        this.E0 = new Rect();
        this.F0 = new Rect();
        this.G0 = new Rect();
        this.H0 = new Rect();
        n0 n0Var = n0.f1131c;
        this.I0 = n0Var;
        this.J0 = n0Var;
        this.K0 = n0Var;
        this.L0 = n0Var;
        this.P0 = new a();
        this.Q0 = new b();
        this.R0 = new c();
        a(context);
        this.S0 = new x(this);
    }

    void b() {
        removeCallbacks(this.Q0);
        removeCallbacks(this.R0);
        ViewPropertyAnimator viewPropertyAnimator = this.O0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.appcompat.widget.n
    public void setIcon(Drawable drawable) {
        m();
        this.s0.setIcon(drawable);
    }

    @Override // androidx.appcompat.widget.n
    public void b(SparseArray<Parcelable> sparseArray) {
        m();
        this.s0.b(sparseArray);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(@androidx.annotation.NonNull android.view.View r3, @androidx.annotation.NonNull android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$LayoutParams r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.LayoutParams) r3
            r0 = 1
            if (r5 == 0) goto L_0x0013
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L_0x0013
            r3.leftMargin = r1
            r5 = 1
            goto L_0x0014
        L_0x0013:
            r5 = 0
        L_0x0014:
            if (r6 == 0) goto L_0x001f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L_0x001f
            r3.topMargin = r1
            r5 = 1
        L_0x001f:
            if (r8 == 0) goto L_0x002a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L_0x002a
            r3.rightMargin = r8
            r5 = 1
        L_0x002a:
            if (r7 == 0) goto L_0x0035
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L_0x0035
            r3.bottomMargin = r4
            r5 = 1
        L_0x0035:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.a(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    @Override // androidx.core.view.v
    public void a(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        a(view, i, i2, i3, i4, i5);
    }

    @Override // androidx.core.view.u
    public boolean a(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // androidx.core.view.u
    public void a(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.u
    public void a(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // androidx.core.view.u
    public void a(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    private o a(View view) {
        if (view instanceof o) {
            return (o) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private boolean a(float f) {
        this.N0.fling(0, 0, 0, (int) f, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.N0.getFinalY() > this.r0.getHeight();
    }

    @Override // androidx.appcompat.widget.n
    public void a(int i) {
        m();
        if (i == 2) {
            this.s0.u();
        } else if (i == 5) {
            this.s0.w();
        } else if (i == 109) {
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.n
    public boolean a() {
        m();
        return this.s0.a();
    }

    @Override // androidx.appcompat.widget.n
    public void a(Menu menu, m.a aVar) {
        m();
        this.s0.a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.n
    public void a(SparseArray<Parcelable> sparseArray) {
        m();
        this.s0.a(sparseArray);
    }
}
