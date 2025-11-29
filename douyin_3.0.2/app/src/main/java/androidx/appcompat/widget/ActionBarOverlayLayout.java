package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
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
import android.widget.OverScroller;
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements DecorContentParent, NestedScrollingParent, NestedScrollingParent2, NestedScrollingParent3 {

    /* renamed from: e */
    static final int[] f930e = {C0060R.attr.actionBarSize, 16842841};

    /* renamed from: f */
    private static final String f931f = "ActionBarOverlayLayout";

    /* renamed from: z */
    private static final int f932z = 600;

    /* renamed from: A */
    private OverScroller f933A;

    /* renamed from: B */
    private final Runnable f934B;

    /* renamed from: C */
    private final Runnable f935C;

    /* renamed from: D */
    private final NestedScrollingParentHelper f936D;

    /* renamed from: a */
    ActionBarContainer f937a;

    /* renamed from: b */
    boolean f938b;

    /* renamed from: c */
    ViewPropertyAnimator f939c;

    /* renamed from: d */
    final AnimatorListenerAdapter f940d;

    /* renamed from: g */
    private int f941g;

    /* renamed from: h */
    private int f942h;

    /* renamed from: i */
    private ContentFrameLayout f943i;

    /* renamed from: j */
    private DecorToolbar f944j;

    /* renamed from: k */
    private Drawable f945k;

    /* renamed from: l */
    private boolean f946l;

    /* renamed from: m */
    private boolean f947m;

    /* renamed from: n */
    private boolean f948n;

    /* renamed from: o */
    private boolean f949o;

    /* renamed from: p */
    private int f950p;

    /* renamed from: q */
    private int f951q;

    /* renamed from: r */
    private final Rect f952r;

    /* renamed from: s */
    private final Rect f953s;

    /* renamed from: t */
    private final Rect f954t;

    /* renamed from: u */
    private final Rect f955u;

    /* renamed from: v */
    private final Rect f956v;

    /* renamed from: w */
    private final Rect f957w;

    /* renamed from: x */
    private final Rect f958x;

    /* renamed from: y */
    private AbstractC0167a f959y;

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC0167a {
        /* renamed from: B */
        void mo38163B();

        /* renamed from: C */
        void mo38162C();

        /* renamed from: D */
        void mo38161D();

        /* renamed from: E */
        void mo38160E();

        /* renamed from: k */
        void mo38159k(boolean z);

        /* renamed from: n */
        void mo38158n(int i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    public void setShowingForActionMode(boolean z) {
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setUiOptions(int i) {
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f942h = 0;
        this.f952r = new Rect();
        this.f953s = new Rect();
        this.f954t = new Rect();
        this.f955u = new Rect();
        this.f956v = new Rect();
        this.f957w = new Rect();
        this.f958x = new Rect();
        this.f940d = new AnimatorListenerAdapter() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f939c = null;
                actionBarOverlayLayout.f938b = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f939c = null;
                actionBarOverlayLayout.f938b = false;
            }
        };
        this.f934B = new Runnable() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.2
            @Override // java.lang.Runnable
            public void run() {
                ActionBarOverlayLayout.this.m38168e();
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f939c = actionBarOverlayLayout.f937a.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f940d);
            }
        };
        this.f935C = new Runnable() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.3
            @Override // java.lang.Runnable
            public void run() {
                ActionBarOverlayLayout.this.m38168e();
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f939c = actionBarOverlayLayout.f937a.animate().translationY(-ActionBarOverlayLayout.this.f937a.getHeight()).setListener(ActionBarOverlayLayout.this.f940d);
            }
        };
        m38175a(context);
        this.f936D = new NestedScrollingParentHelper(this);
    }

    /* renamed from: a */
    private void m38175a(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f930e);
        boolean z = false;
        this.f941g = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f945k = obtainStyledAttributes.getDrawable(1);
        setWillNotDraw(this.f945k == null);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z = true;
        }
        this.f946l = z;
        this.f933A = new OverScroller(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m38168e();
    }

    public void setActionBarVisibilityCallback(AbstractC0167a aVar) {
        this.f959y = aVar;
        if (getWindowToken() != null) {
            this.f959y.mo38158n(this.f942h);
            int i = this.f951q;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                ViewCompat.m35330T(this);
            }
        }
    }

    public void setOverlayMode(boolean z) {
        this.f947m = z;
        this.f946l = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    /* renamed from: a */
    public boolean m38177a() {
        return this.f947m;
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.f948n = z;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m38175a(getContext());
        ViewCompat.m35330T(this);
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.onWindowSystemUiVisibilityChanged(i);
        }
        m38170c();
        int i2 = this.f951q ^ i;
        this.f951q = i;
        boolean z = false;
        boolean z2 = (i & 4) == 0;
        if ((i & 256) != 0) {
            z = true;
        }
        AbstractC0167a aVar = this.f959y;
        if (aVar != null) {
            aVar.mo38159k(!z);
            if (z2 || !z) {
                this.f959y.mo38163B();
            } else {
                this.f959y.mo38162C();
            }
        }
        if ((i2 & 256) != 0 && this.f959y != null) {
            ViewCompat.m35330T(this);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f942h = i;
        AbstractC0167a aVar = this.f959y;
        if (aVar != null) {
            aVar.mo38158n(i);
        }
    }

    /* renamed from: a */
    private boolean m38172a(View view, Rect rect, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!z || layoutParams.leftMargin == rect.left) {
            z5 = false;
        } else {
            layoutParams.leftMargin = rect.left;
            z5 = true;
        }
        if (z2 && layoutParams.topMargin != rect.top) {
            layoutParams.topMargin = rect.top;
            z5 = true;
        }
        if (z4 && layoutParams.rightMargin != rect.right) {
            layoutParams.rightMargin = rect.right;
            z5 = true;
        }
        if (!z3 || layoutParams.bottomMargin == rect.bottom) {
            return z5;
        }
        layoutParams.bottomMargin = rect.bottom;
        return true;
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        m38170c();
        int S = ViewCompat.m35331S(this) & 256;
        boolean a = m38172a((View) this.f937a, rect, true, true, false, true);
        this.f955u.set(rect);
        ViewUtils.m37739a(this, this.f955u, this.f952r);
        if (!this.f956v.equals(this.f955u)) {
            this.f956v.set(this.f955u);
            a = true;
        }
        if (!this.f953s.equals(this.f952r)) {
            this.f953s.set(this.f952r);
            a = true;
        }
        if (a) {
            requestLayout();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        m38170c();
        measureChildWithMargins(this.f937a, i, 0, i2, 0);
        LayoutParams layoutParams = (LayoutParams) this.f937a.getLayoutParams();
        int max = Math.max(0, this.f937a.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
        int max2 = Math.max(0, this.f937a.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f937a.getMeasuredState());
        boolean z = (ViewCompat.m35331S(this) & 256) != 0;
        if (z) {
            i3 = this.f941g;
            if (this.f948n && this.f937a.getTabContainer() != null) {
                i3 += this.f941g;
            }
        } else {
            i3 = this.f937a.getVisibility() != 8 ? this.f937a.getMeasuredHeight() : 0;
        }
        this.f954t.set(this.f952r);
        this.f957w.set(this.f955u);
        if (this.f947m || z) {
            this.f957w.top += i3;
            this.f957w.bottom += 0;
        } else {
            this.f954t.top += i3;
            this.f954t.bottom += 0;
        }
        m38172a((View) this.f943i, this.f954t, true, true, true, true);
        if (!this.f958x.equals(this.f957w)) {
            this.f958x.set(this.f957w);
            this.f943i.m38061a(this.f957w);
        }
        measureChildWithMargins(this.f943i, i, 0, i2, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.f943i.getLayoutParams();
        int max3 = Math.max(max, this.f943i.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
        int max4 = Math.max(max2, this.f943i.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f943i.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        getPaddingRight();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = layoutParams.leftMargin + paddingLeft;
                int i7 = layoutParams.topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f945k != null && !this.f946l) {
            int bottom = this.f937a.getVisibility() == 0 ? (int) (this.f937a.getBottom() + this.f937a.getTranslationY() + 0.5f) : 0;
            this.f945k.setBounds(0, bottom, getWidth(), this.f945k.getIntrinsicHeight() + bottom);
            this.f945k.draw(canvas);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* renamed from: a */
    public void mo34592a(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        mo34593a(view, i, i2, i3, i4, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public boolean mo34589a(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: b */
    public void mo34582b(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo34595a(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo34593a(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo34591a(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f937a.getVisibility() != 0) {
            return false;
        }
        return this.f949o;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f936D.m34616a(view, view2, i);
        this.f950p = getActionBarHideOffset();
        m38168e();
        AbstractC0167a aVar = this.f959y;
        if (aVar != null) {
            aVar.mo38161D();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        this.f950p += i2;
        setActionBarHideOffset(this.f950p);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        if (this.f949o && !this.f938b) {
            if (this.f950p <= this.f937a.getHeight()) {
                m38167o();
            } else {
                m38166p();
            }
        }
        AbstractC0167a aVar = this.f959y;
        if (aVar != null) {
            aVar.mo38160E();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f949o || !z) {
            return false;
        }
        if (m38176a(f, f2)) {
            m38164r();
        } else {
            m38165q();
        }
        this.f938b = true;
        return true;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f936D.m34619a();
    }

    /* renamed from: c */
    void m38170c() {
        if (this.f943i == null) {
            this.f943i = (ContentFrameLayout) findViewById(C0060R.C0062id.action_bar_activity_content);
            this.f937a = (ActionBarContainer) findViewById(C0060R.C0062id.action_bar_container);
            this.f944j = m38173a(findViewById(C0060R.C0062id.action_bar));
        }
    }

    /* renamed from: a */
    private DecorToolbar m38173a(View view) {
        if (view instanceof DecorToolbar) {
            return (DecorToolbar) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.f949o) {
            this.f949o = z;
            if (!z) {
                m38168e();
                setActionBarHideOffset(0);
            }
        }
    }

    /* renamed from: d */
    public boolean m38169d() {
        return this.f949o;
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f937a;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public void setActionBarHideOffset(int i) {
        m38168e();
        this.f937a.setTranslationY(-Math.max(0, Math.min(i, this.f937a.getHeight())));
    }

    /* renamed from: e */
    void m38168e() {
        removeCallbacks(this.f934B);
        removeCallbacks(this.f935C);
        ViewPropertyAnimator viewPropertyAnimator = this.f939c;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* renamed from: o */
    private void m38167o() {
        m38168e();
        postDelayed(this.f934B, 600L);
    }

    /* renamed from: p */
    private void m38166p() {
        m38168e();
        postDelayed(this.f935C, 600L);
    }

    /* renamed from: q */
    private void m38165q() {
        m38168e();
        this.f934B.run();
    }

    /* renamed from: r */
    private void m38164r() {
        m38168e();
        this.f935C.run();
    }

    /* renamed from: a */
    private boolean m38176a(float f, float f2) {
        this.f933A.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f933A.getFinalY() > this.f937a.getHeight();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setWindowCallback(Window.Callback callback) {
        m38170c();
        this.f944j.mo37563a(callback);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setWindowTitle(CharSequence charSequence) {
        m38170c();
        this.f944j.mo37559a(charSequence);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public CharSequence getTitle() {
        m38170c();
        return this.f944j.mo37543e();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: a */
    public void mo37584a(int i) {
        m38170c();
        if (i == 2) {
            this.f944j.mo37538g();
        } else if (i == 5) {
            this.f944j.mo37536h();
        } else if (i == 109) {
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: f */
    public boolean mo37580f() {
        m38170c();
        return this.f944j.mo37534i();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: g */
    public boolean mo37579g() {
        m38170c();
        return this.f944j.mo37532j();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setIcon(int i) {
        m38170c();
        this.f944j.mo37569a(i);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setIcon(Drawable drawable) {
        m38170c();
        this.f944j.mo37567a(drawable);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setLogo(int i) {
        m38170c();
        this.f944j.mo37556b(i);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: h */
    public boolean mo37578h() {
        m38170c();
        return this.f944j.mo37530k();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: i */
    public boolean mo37577i() {
        m38170c();
        return this.f944j.mo37529l();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: j */
    public boolean mo37576j() {
        m38170c();
        return this.f944j.mo37528m();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: k */
    public boolean mo37575k() {
        m38170c();
        return this.f944j.mo37527n();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: l */
    public boolean mo37574l() {
        m38170c();
        return this.f944j.mo37526o();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: m */
    public void mo37573m() {
        m38170c();
        this.f944j.mo37525p();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: a */
    public void mo37582a(Menu menu, MenuPresenter.AbstractC0159a aVar) {
        m38170c();
        this.f944j.mo37565a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: a */
    public void mo37583a(SparseArray<Parcelable> sparseArray) {
        m38170c();
        this.f944j.mo37566a(sparseArray);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: b */
    public void mo37581b(SparseArray<Parcelable> sparseArray) {
        m38170c();
        this.f944j.mo37554b(sparseArray);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: n */
    public void mo37572n() {
        m38170c();
        this.f944j.mo37524q();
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

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }
}
