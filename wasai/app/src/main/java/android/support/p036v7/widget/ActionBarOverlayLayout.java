package android.support.p036v7.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p025v4.view.NestedScrollingParent;
import android.support.p025v4.view.NestedScrollingParentHelper;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.view.menu.MenuPresenter;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.OverScroller;
import com.zhihu.matisse.filter.Filter;

/* renamed from: android.support.v7.widget.ActionBarOverlayLayout */
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements NestedScrollingParent, DecorContentParent {

    /* renamed from: e */
    static final int[] f3363e = {C0512a.C0513a.actionBarSize, 16842841};

    /* renamed from: a */
    ActionBarContainer f3366a;

    /* renamed from: b */
    boolean f3367b;

    /* renamed from: c */
    ViewPropertyAnimator f3368c;

    /* renamed from: f */
    private int f3370f;

    /* renamed from: h */
    private ContentFrameLayout f3372h;

    /* renamed from: i */
    private DecorToolbar f3373i;

    /* renamed from: j */
    private Drawable f3374j;

    /* renamed from: k */
    private boolean f3375k;

    /* renamed from: l */
    private boolean f3376l;

    /* renamed from: m */
    private boolean f3377m;

    /* renamed from: n */
    private boolean f3378n;

    /* renamed from: o */
    private int f3379o;

    /* renamed from: p */
    private int f3380p;

    /* renamed from: x */
    private AbstractC0622a f3388x;

    /* renamed from: y */
    private OverScroller f3389y;

    /* renamed from: g */
    private int f3371g = 0;

    /* renamed from: q */
    private final Rect f3381q = new Rect();

    /* renamed from: r */
    private final Rect f3382r = new Rect();

    /* renamed from: s */
    private final Rect f3383s = new Rect();

    /* renamed from: t */
    private final Rect f3384t = new Rect();

    /* renamed from: u */
    private final Rect f3385u = new Rect();

    /* renamed from: v */
    private final Rect f3386v = new Rect();

    /* renamed from: w */
    private final Rect f3387w = new Rect();

    /* renamed from: d */
    final AnimatorListenerAdapter f3369d = new AnimatorListenerAdapter() { // from class: android.support.v7.widget.ActionBarOverlayLayout.1
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f3368c = null;
            actionBarOverlayLayout.f3367b = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f3368c = null;
            actionBarOverlayLayout.f3367b = false;
        }
    };

    /* renamed from: z */
    private final Runnable f3390z = new Runnable() { // from class: android.support.v7.widget.ActionBarOverlayLayout.2
        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m22868d();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f3368c = actionBarOverlayLayout.f3366a.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f3369d);
        }
    };

    /* renamed from: A */
    private final Runnable f3364A = new Runnable() { // from class: android.support.v7.widget.ActionBarOverlayLayout.3
        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m22868d();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f3368c = actionBarOverlayLayout.f3366a.animate().translationY(-ActionBarOverlayLayout.this.f3366a.getHeight()).setListener(ActionBarOverlayLayout.this.f3369d);
        }
    };

    /* renamed from: B */
    private final NestedScrollingParentHelper f3365B = new NestedScrollingParentHelper(this);

    /* renamed from: android.support.v7.widget.ActionBarOverlayLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC0622a {
        /* renamed from: b */
        void mo22863b(int i);

        /* renamed from: h */
        void mo22862h(boolean z);

        /* renamed from: j */
        void mo22861j();

        /* renamed from: k */
        void mo22860k();

        /* renamed from: l */
        void mo22859l();

        /* renamed from: m */
        void mo22858m();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m22874a(context);
    }

    /* renamed from: a */
    private void m22874a(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f3363e);
        boolean z = false;
        this.f3370f = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f3374j = obtainStyledAttributes.getDrawable(1);
        setWillNotDraw(this.f3374j == null);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z = true;
        }
        this.f3375k = z;
        this.f3389y = new OverScroller(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m22868d();
    }

    public void setActionBarVisibilityCallback(AbstractC0622a aVar) {
        this.f3388x = aVar;
        if (getWindowToken() != null) {
            this.f3388x.mo22863b(this.f3371g);
            int i = this.f3380p;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                ViewCompat.m23659o(this);
            }
        }
    }

    public void setOverlayMode(boolean z) {
        this.f3376l = z;
        this.f3375k = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    /* renamed from: a */
    public boolean m22876a() {
        return this.f3376l;
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.f3377m = z;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m22874a(getContext());
        ViewCompat.m23659o(this);
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.onWindowSystemUiVisibilityChanged(i);
        }
        m22869c();
        int i2 = this.f3380p ^ i;
        this.f3380p = i;
        boolean z = false;
        boolean z2 = (i & 4) == 0;
        if ((i & 256) != 0) {
            z = true;
        }
        AbstractC0622a aVar = this.f3388x;
        if (aVar != null) {
            aVar.mo22862h(!z);
            if (z2 || !z) {
                this.f3388x.mo22861j();
            } else {
                this.f3388x.mo22860k();
            }
        }
        if ((i2 & 256) != 0 && this.f3388x != null) {
            ViewCompat.m23659o(this);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f3371g = i;
        AbstractC0622a aVar = this.f3388x;
        if (aVar != null) {
            aVar.mo22863b(i);
        }
    }

    /* renamed from: a */
    private boolean m22871a(View view, Rect rect, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        C0623b bVar = (C0623b) view.getLayoutParams();
        if (!z || bVar.leftMargin == rect.left) {
            z5 = false;
        } else {
            bVar.leftMargin = rect.left;
            z5 = true;
        }
        if (z2 && bVar.topMargin != rect.top) {
            bVar.topMargin = rect.top;
            z5 = true;
        }
        if (z4 && bVar.rightMargin != rect.right) {
            bVar.rightMargin = rect.right;
            z5 = true;
        }
        if (!z3 || bVar.bottomMargin == rect.bottom) {
            return z5;
        }
        bVar.bottomMargin = rect.bottom;
        return true;
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        m22869c();
        int n = ViewCompat.m23660n(this) & 256;
        boolean a = m22871a(this.f3366a, rect, true, true, false, true);
        this.f3384t.set(rect);
        C0776by.m21892a(this, this.f3384t, this.f3381q);
        if (!this.f3385u.equals(this.f3384t)) {
            this.f3385u.set(this.f3384t);
            a = true;
        }
        if (!this.f3382r.equals(this.f3381q)) {
            this.f3382r.set(this.f3381q);
            a = true;
        }
        if (a) {
            requestLayout();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C0623b generateDefaultLayoutParams() {
        return new C0623b(-1, -1);
    }

    /* renamed from: a */
    public C0623b generateLayoutParams(AttributeSet attributeSet) {
        return new C0623b(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0623b(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0623b;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        m22869c();
        measureChildWithMargins(this.f3366a, i, 0, i2, 0);
        C0623b bVar = (C0623b) this.f3366a.getLayoutParams();
        int max = Math.max(0, this.f3366a.getMeasuredWidth() + bVar.leftMargin + bVar.rightMargin);
        int max2 = Math.max(0, this.f3366a.getMeasuredHeight() + bVar.topMargin + bVar.bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f3366a.getMeasuredState());
        boolean z = (ViewCompat.m23660n(this) & 256) != 0;
        if (z) {
            i3 = this.f3370f;
            if (this.f3377m && this.f3366a.getTabContainer() != null) {
                i3 += this.f3370f;
            }
        } else {
            i3 = this.f3366a.getVisibility() != 8 ? this.f3366a.getMeasuredHeight() : 0;
        }
        this.f3383s.set(this.f3381q);
        this.f3386v.set(this.f3384t);
        if (this.f3376l || z) {
            this.f3386v.top += i3;
            this.f3386v.bottom += 0;
        } else {
            this.f3383s.top += i3;
            this.f3383s.bottom += 0;
        }
        m22871a(this.f3372h, this.f3383s, true, true, true, true);
        if (!this.f3387w.equals(this.f3386v)) {
            this.f3387w.set(this.f3386v);
            this.f3372h.m22814a(this.f3386v);
        }
        measureChildWithMargins(this.f3372h, i, 0, i2, 0);
        C0623b bVar2 = (C0623b) this.f3372h.getLayoutParams();
        int max3 = Math.max(max, this.f3372h.getMeasuredWidth() + bVar2.leftMargin + bVar2.rightMargin);
        int max4 = Math.max(max2, this.f3372h.getMeasuredHeight() + bVar2.topMargin + bVar2.bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f3372h.getMeasuredState());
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
                C0623b bVar = (C0623b) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = bVar.leftMargin + paddingLeft;
                int i7 = bVar.topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f3374j != null && !this.f3375k) {
            int bottom = this.f3366a.getVisibility() == 0 ? (int) (this.f3366a.getBottom() + this.f3366a.getTranslationY() + 0.5f) : 0;
            this.f3374j.setBounds(0, bottom, getWidth(), this.f3374j.getIntrinsicHeight() + bottom);
            this.f3374j.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f3366a.getVisibility() != 0) {
            return false;
        }
        return this.f3378n;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f3365B.m23711a(view, view2, i);
        this.f3379o = getActionBarHideOffset();
        m22868d();
        AbstractC0622a aVar = this.f3388x;
        if (aVar != null) {
            aVar.mo22859l();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        this.f3379o += i2;
        setActionBarHideOffset(this.f3379o);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        if (this.f3378n && !this.f3367b) {
            if (this.f3379o <= this.f3366a.getHeight()) {
                m22867l();
            } else {
                m22866m();
            }
        }
        AbstractC0622a aVar = this.f3388x;
        if (aVar != null) {
            aVar.mo22858m();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.p025v4.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f3378n || !z) {
            return false;
        }
        if (m22875a(f, f2)) {
            m22864o();
        } else {
            m22865n();
        }
        this.f3367b = true;
        return true;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f3365B.m23714a();
    }

    /* renamed from: c */
    void m22869c() {
        if (this.f3372h == null) {
            this.f3372h = (ContentFrameLayout) findViewById(C0512a.C0518f.action_bar_activity_content);
            this.f3366a = (ActionBarContainer) findViewById(C0512a.C0518f.action_bar_container);
            this.f3373i = m22872a(findViewById(C0512a.C0518f.action_bar));
        }
    }

    /* renamed from: a */
    private DecorToolbar m22872a(View view) {
        if (view instanceof DecorToolbar) {
            return (DecorToolbar) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.f3378n) {
            this.f3378n = z;
            if (!z) {
                m22868d();
                setActionBarHideOffset(0);
            }
        }
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f3366a;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public void setActionBarHideOffset(int i) {
        m22868d();
        this.f3366a.setTranslationY(-Math.max(0, Math.min(i, this.f3366a.getHeight())));
    }

    /* renamed from: d */
    void m22868d() {
        removeCallbacks(this.f3390z);
        removeCallbacks(this.f3364A);
        ViewPropertyAnimator viewPropertyAnimator = this.f3368c;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* renamed from: l */
    private void m22867l() {
        m22868d();
        postDelayed(this.f3390z, 600L);
    }

    /* renamed from: m */
    private void m22866m() {
        m22868d();
        postDelayed(this.f3364A, 600L);
    }

    /* renamed from: n */
    private void m22865n() {
        m22868d();
        this.f3390z.run();
    }

    /* renamed from: o */
    private void m22864o() {
        m22868d();
        this.f3364A.run();
    }

    /* renamed from: a */
    private boolean m22875a(float f, float f2) {
        this.f3389y.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Filter.MAX);
        return this.f3389y.getFinalY() > this.f3366a.getHeight();
    }

    @Override // android.support.p036v7.widget.DecorContentParent
    public void setWindowCallback(Window.Callback callback) {
        m22869c();
        this.f3373i.mo21984a(callback);
    }

    @Override // android.support.p036v7.widget.DecorContentParent
    public void setWindowTitle(CharSequence charSequence) {
        m22869c();
        this.f3373i.mo21983a(charSequence);
    }

    public CharSequence getTitle() {
        m22869c();
        return this.f3373i.mo21969e();
    }

    @Override // android.support.p036v7.widget.DecorContentParent
    /* renamed from: a */
    public void mo22327a(int i) {
        m22869c();
        if (i == 2) {
            this.f3373i.mo21966f();
        } else if (i == 5) {
            this.f3373i.mo21964g();
        } else if (i == 109) {
            setOverlayMode(true);
        }
    }

    public void setIcon(int i) {
        m22869c();
        this.f3373i.mo21991a(i);
    }

    public void setIcon(Drawable drawable) {
        m22869c();
        this.f3373i.mo21989a(drawable);
    }

    public void setLogo(int i) {
        m22869c();
        this.f3373i.mo21980b(i);
    }

    @Override // android.support.p036v7.widget.DecorContentParent
    /* renamed from: e */
    public boolean mo22325e() {
        m22869c();
        return this.f3373i.mo21963h();
    }

    @Override // android.support.p036v7.widget.DecorContentParent
    /* renamed from: f */
    public boolean mo22324f() {
        m22869c();
        return this.f3373i.mo21962i();
    }

    @Override // android.support.p036v7.widget.DecorContentParent
    /* renamed from: g */
    public boolean mo22323g() {
        m22869c();
        return this.f3373i.mo21961j();
    }

    @Override // android.support.p036v7.widget.DecorContentParent
    /* renamed from: h */
    public boolean mo22322h() {
        m22869c();
        return this.f3373i.mo21960k();
    }

    @Override // android.support.p036v7.widget.DecorContentParent
    /* renamed from: i */
    public boolean mo22321i() {
        m22869c();
        return this.f3373i.mo21959l();
    }

    @Override // android.support.p036v7.widget.DecorContentParent
    /* renamed from: j */
    public void mo22320j() {
        m22869c();
        this.f3373i.mo21958m();
    }

    @Override // android.support.p036v7.widget.DecorContentParent
    /* renamed from: a */
    public void mo22326a(Menu menu, MenuPresenter.AbstractC0614a aVar) {
        m22869c();
        this.f3373i.mo21986a(menu, aVar);
    }

    @Override // android.support.p036v7.widget.DecorContentParent
    /* renamed from: k */
    public void mo22319k() {
        m22869c();
        this.f3373i.mo21957n();
    }

    /* renamed from: android.support.v7.widget.ActionBarOverlayLayout$b */
    /* loaded from: classes.dex */
    public static class C0623b extends ViewGroup.MarginLayoutParams {
        public C0623b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0623b(int i, int i2) {
            super(i, i2);
        }

        public C0623b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }
}
