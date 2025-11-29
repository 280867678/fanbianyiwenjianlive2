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
import androidx.appcompat.view.menu.AbstractC0131m;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p381uc.crashsdk.export.LogType;
import p006b.p007a.C0845a;
import p006b.p007a.C0850f;
import p006b.p028g.p029d.C1000b;
import p006b.p028g.p038l.AbstractC1122m;
import p006b.p028g.p038l.AbstractC1123n;
import p006b.p028g.p038l.AbstractC1124o;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1125p;
import p006b.p028g.p038l.C1132w;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements AbstractC0255p, AbstractC1124o, AbstractC1122m, AbstractC1123n {

    /* renamed from: a */
    static final int[] f675a = {C0845a.f4226b, 16842841};

    /* renamed from: A */
    private OverScroller f676A;

    /* renamed from: B */
    ViewPropertyAnimator f677B;

    /* renamed from: C */
    final AnimatorListenerAdapter f678C;

    /* renamed from: D */
    private final Runnable f679D;

    /* renamed from: G */
    private final Runnable f680G;

    /* renamed from: H */
    private final C1125p f681H;

    /* renamed from: b */
    private int f682b;

    /* renamed from: c */
    private int f683c;

    /* renamed from: d */
    private ContentFrameLayout f684d;

    /* renamed from: e */
    ActionBarContainer f685e;

    /* renamed from: f */
    private AbstractC0256q f686f;

    /* renamed from: g */
    private Drawable f687g;

    /* renamed from: h */
    private boolean f688h;

    /* renamed from: i */
    private boolean f689i;

    /* renamed from: j */
    private boolean f690j;

    /* renamed from: k */
    private boolean f691k;

    /* renamed from: l */
    boolean f692l;

    /* renamed from: m */
    private int f693m;

    /* renamed from: n */
    private int f694n;

    /* renamed from: o */
    private final Rect f695o;

    /* renamed from: p */
    private final Rect f696p;

    /* renamed from: q */
    private final Rect f697q;

    /* renamed from: r */
    private final Rect f698r;

    /* renamed from: s */
    private final Rect f699s;

    /* renamed from: t */
    private final Rect f700t;

    /* renamed from: u */
    private final Rect f701u;

    /* renamed from: v */
    private C1084e0 f702v;

    /* renamed from: w */
    private C1084e0 f703w;

    /* renamed from: x */
    private C1084e0 f704x;

    /* renamed from: y */
    private C1084e0 f705y;

    /* renamed from: z */
    private AbstractC0146d f706z;

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$a */
    /* loaded from: classes.dex */
    class C0143a extends AnimatorListenerAdapter {
        C0143a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f677B = null;
            actionBarOverlayLayout.f692l = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f677B = null;
            actionBarOverlayLayout.f692l = false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$b */
    /* loaded from: classes.dex */
    class RunnableC0144b implements Runnable {
        RunnableC0144b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.mo974u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f677B = actionBarOverlayLayout.f685e.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f678C);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$c */
    /* loaded from: classes.dex */
    class RunnableC0145c implements Runnable {
        RunnableC0145c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.mo974u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f677B = actionBarOverlayLayout.f685e.animate().translationY(-ActionBarOverlayLayout.this.f685e.getHeight()).setListener(ActionBarOverlayLayout.this.f678C);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC0146d {
        /* renamed from: a */
        void mo417a();

        /* renamed from: b */
        void mo418b();

        /* renamed from: c */
        void mo419c(boolean z);

        /* renamed from: d */
        void mo420d();

        /* renamed from: e */
        void mo421e();

        /* renamed from: f */
        void mo422f(int i);
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$e */
    /* loaded from: classes.dex */
    public static class C0147e extends ViewGroup.MarginLayoutParams {
        public C0147e(int i, int i2) {
            super(i, i2);
        }

        public C0147e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0147e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f683c = 0;
        this.f695o = new Rect();
        this.f696p = new Rect();
        this.f697q = new Rect();
        this.f698r = new Rect();
        this.f699s = new Rect();
        this.f700t = new Rect();
        this.f701u = new Rect();
        C1084e0 c1084e0 = C1084e0.f5688a;
        this.f702v = c1084e0;
        this.f703w = c1084e0;
        this.f704x = c1084e0;
        this.f705y = c1084e0;
        this.f678C = new C0143a();
        this.f679D = new RunnableC0144b();
        this.f680G = new RunnableC0145c();
        m775v(context);
        this.f681H = new C1125p(this);
    }

    /* renamed from: A */
    private void m770A() {
        mo974u();
        this.f679D.run();
    }

    /* renamed from: B */
    private boolean m771B(float f) {
        this.f676A.fling(0, 0, 0, (int) f, 0, 0, Integer.MIN_VALUE, SubsamplingScaleImageView.TILE_SIZE_AUTO);
        return this.f676A.getFinalY() > this.f685e.getHeight();
    }

    /* renamed from: p */
    private void m772p() {
        mo974u();
        this.f680G.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m773q(View view, Rect rect, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        C0147e c0147e = (C0147e) view.getLayoutParams();
        if (z) {
            int i = ((ViewGroup.MarginLayoutParams) c0147e).leftMargin;
            int i2 = rect.left;
            if (i != i2) {
                ((ViewGroup.MarginLayoutParams) c0147e).leftMargin = i2;
                z5 = true;
                if (z2) {
                    int i3 = ((ViewGroup.MarginLayoutParams) c0147e).topMargin;
                    int i4 = rect.top;
                    if (i3 != i4) {
                        ((ViewGroup.MarginLayoutParams) c0147e).topMargin = i4;
                        z5 = true;
                    }
                }
                if (z4) {
                    int i5 = ((ViewGroup.MarginLayoutParams) c0147e).rightMargin;
                    int i6 = rect.right;
                    if (i5 != i6) {
                        ((ViewGroup.MarginLayoutParams) c0147e).rightMargin = i6;
                        z5 = true;
                    }
                }
                if (z3) {
                    int i7 = ((ViewGroup.MarginLayoutParams) c0147e).bottomMargin;
                    int i8 = rect.bottom;
                    if (i7 != i8) {
                        ((ViewGroup.MarginLayoutParams) c0147e).bottomMargin = i8;
                        return true;
                    }
                }
                return z5;
            }
        }
        z5 = false;
        if (z2) {
        }
        if (z4) {
        }
        if (z3) {
        }
        return z5;
    }

    /* renamed from: t */
    private AbstractC0256q m774t(View view) {
        if (view instanceof AbstractC0256q) {
            return (AbstractC0256q) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    /* renamed from: v */
    private void m775v(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f675a);
        boolean z = false;
        this.f682b = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f687g = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z = true;
        }
        this.f688h = z;
        this.f676A = new OverScroller(context);
    }

    /* renamed from: x */
    private void m776x() {
        mo974u();
        postDelayed(this.f680G, 600L);
    }

    /* renamed from: y */
    private void m777y() {
        mo974u();
        postDelayed(this.f679D, 600L);
    }

    @Override // androidx.appcompat.widget.AbstractC0255p
    /* renamed from: a */
    public void mo921a(Menu menu, AbstractC0131m.AbstractC0132a abstractC0132a) {
        mo976z();
        this.f686f.mo1727a(menu, abstractC0132a);
    }

    @Override // androidx.appcompat.widget.AbstractC0255p
    /* renamed from: b */
    public boolean mo922b() {
        mo976z();
        return this.f686f.mo1728b();
    }

    @Override // androidx.appcompat.widget.AbstractC0255p
    /* renamed from: c */
    public void mo923c() {
        mo976z();
        this.f686f.mo1729c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0147e;
    }

    @Override // androidx.appcompat.widget.AbstractC0255p
    /* renamed from: d */
    public boolean mo925d() {
        mo976z();
        return this.f686f.mo1731d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f687g == null || this.f688h) {
            return;
        }
        int bottom = this.f685e.getVisibility() == 0 ? (int) (this.f685e.getBottom() + this.f685e.getTranslationY() + 0.5f) : 0;
        this.f687g.setBounds(0, bottom, getWidth(), this.f687g.getIntrinsicHeight() + bottom);
        this.f687g.draw(canvas);
    }

    @Override // p006b.p028g.p038l.AbstractC1123n
    /* renamed from: e */
    public void mo927e(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        mo940k(view, i, i2, i3, i4, i5);
    }

    @Override // androidx.appcompat.widget.AbstractC0255p
    /* renamed from: f */
    public boolean mo928f() {
        mo976z();
        return this.f686f.mo1733f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            return super.fitSystemWindows(rect);
        }
        mo976z();
        boolean m773q = m773q(this.f685e, rect, true, true, false, true);
        this.f698r.set(rect);
        C0247m0.m1297a(this, this.f698r, this.f695o);
        if (!this.f699s.equals(this.f698r)) {
            this.f699s.set(this.f698r);
            m773q = true;
        }
        if (!this.f696p.equals(this.f695o)) {
            this.f696p.set(this.f695o);
            m773q = true;
        }
        if (m773q) {
            requestLayout();
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AbstractC0255p
    /* renamed from: g */
    public boolean mo930g() {
        mo976z();
        return this.f686f.mo1734g();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0147e(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f685e;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f681H.mo6089a();
    }

    public CharSequence getTitle() {
        mo976z();
        return this.f686f.getTitle();
    }

    @Override // androidx.appcompat.widget.AbstractC0255p
    /* renamed from: h */
    public boolean mo937h() {
        mo976z();
        return this.f686f.mo1736h();
    }

    @Override // androidx.appcompat.widget.AbstractC0255p
    /* renamed from: i */
    public void mo938i(int i) {
        mo976z();
        if (i == 2) {
            this.f686f.mo1754v();
        } else if (i == 5) {
            this.f686f.mo1755w();
        } else if (i != 109) {
        } else {
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0255p
    /* renamed from: j */
    public void mo939j() {
        mo976z();
        this.f686f.mo1737i();
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: k */
    public void mo940k(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: l */
    public boolean mo941l(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: m */
    public void mo942m(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: n */
    public void mo943n(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1122m
    /* renamed from: o */
    public void mo944o(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        mo976z();
        C1084e0 m6032p = C1084e0.m6032p(windowInsets);
        boolean m773q = m773q(this.f685e, new Rect(m6032p.mo5957f(), m6032p.mo5959h(), m6032p.mo5958g(), m6032p.mo5955e()), true, true, false, true);
        C1132w.m6304g(this, m6032p, this.f695o);
        Rect rect = this.f695o;
        C1084e0 mo5963k = m6032p.mo5963k(rect.left, rect.top, rect.right, rect.bottom);
        this.f702v = mo5963k;
        boolean z = true;
        if (!this.f703w.equals(mo5963k)) {
            this.f703w = this.f702v;
            m773q = true;
        }
        if (!this.f696p.equals(this.f695o)) {
            this.f696p.set(this.f695o);
        } else {
            z = m773q;
        }
        if (z) {
            requestLayout();
        }
        return m6032p.mo5951a().mo5953c().mo5952b().mo5966o();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m775v(getContext());
        C1132w.m6313k0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mo974u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C0147e c0147e = (C0147e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) c0147e).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) c0147e).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int measuredHeight;
        C1084e0 mo5967a;
        mo976z();
        measureChildWithMargins(this.f685e, i, 0, i2, 0);
        C0147e c0147e = (C0147e) this.f685e.getLayoutParams();
        int max = Math.max(0, this.f685e.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0147e).leftMargin + ((ViewGroup.MarginLayoutParams) c0147e).rightMargin);
        int max2 = Math.max(0, this.f685e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0147e).topMargin + ((ViewGroup.MarginLayoutParams) c0147e).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f685e.getMeasuredState());
        boolean z = (C1132w.m6269L(this) & LogType.UNEXP) != 0;
        if (z) {
            measuredHeight = this.f682b;
            if (this.f690j && this.f685e.getTabContainer() != null) {
                measuredHeight += this.f682b;
            }
        } else {
            measuredHeight = this.f685e.getVisibility() != 8 ? this.f685e.getMeasuredHeight() : 0;
        }
        this.f697q.set(this.f695o);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 21) {
            this.f704x = this.f702v;
        } else {
            this.f700t.set(this.f698r);
        }
        if (!this.f689i && !z) {
            Rect rect = this.f697q;
            rect.top += measuredHeight;
            rect.bottom += 0;
            if (i3 >= 21) {
                mo5967a = this.f704x.mo5963k(0, measuredHeight, 0, 0);
                this.f704x = mo5967a;
            }
        } else if (i3 >= 21) {
            mo5967a = new C1084e0.C1085a(this.f704x).mo5969c(C1000b.m5764a(this.f704x.mo5957f(), this.f704x.mo5959h() + measuredHeight, this.f704x.mo5958g(), this.f704x.mo5955e() + 0)).mo5967a();
            this.f704x = mo5967a;
        } else {
            Rect rect2 = this.f700t;
            rect2.top += measuredHeight;
            rect2.bottom += 0;
        }
        m773q(this.f684d, this.f697q, true, true, true, true);
        if (i3 >= 21 && !this.f705y.equals(this.f704x)) {
            C1084e0 c1084e0 = this.f704x;
            this.f705y = c1084e0;
            C1132w.m6306h(this.f684d, c1084e0);
        } else if (i3 < 21 && !this.f701u.equals(this.f700t)) {
            this.f701u.set(this.f700t);
            this.f684d.mo1262a(this.f700t);
        }
        measureChildWithMargins(this.f684d, i, 0, i2, 0);
        C0147e c0147e2 = (C0147e) this.f684d.getLayoutParams();
        int max3 = Math.max(max, this.f684d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0147e2).leftMargin + ((ViewGroup.MarginLayoutParams) c0147e2).rightMargin);
        int max4 = Math.max(max2, this.f684d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0147e2).topMargin + ((ViewGroup.MarginLayoutParams) c0147e2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f684d.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f691k || !z) {
            return false;
        }
        if (m771B(f2)) {
            m772p();
        } else {
            m770A();
        }
        this.f692l = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.f693m + i2;
        this.f693m = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f681H.mo6090b(view, view2, i);
        this.f693m = getActionBarHideOffset();
        mo974u();
        AbstractC0146d abstractC0146d = this.f706z;
        if (abstractC0146d != null) {
            abstractC0146d.mo421e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f685e.getVisibility() != 0) {
            return false;
        }
        return this.f691k;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1124o
    public void onStopNestedScroll(View view) {
        if (this.f691k && !this.f692l) {
            if (this.f693m <= this.f685e.getHeight()) {
                m777y();
            } else {
                m776x();
            }
        }
        AbstractC0146d abstractC0146d = this.f706z;
        if (abstractC0146d != null) {
            abstractC0146d.mo418b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.onWindowSystemUiVisibilityChanged(i);
        }
        mo976z();
        int i2 = this.f694n ^ i;
        this.f694n = i;
        boolean z = false;
        boolean z2 = (i & 4) == 0;
        if ((i & LogType.UNEXP) != 0) {
            z = true;
        }
        AbstractC0146d abstractC0146d = this.f706z;
        if (abstractC0146d != null) {
            abstractC0146d.mo419c(!z);
            if (z2 || !z) {
                this.f706z.mo417a();
            } else {
                this.f706z.mo420d();
            }
        }
        if ((i2 & LogType.UNEXP) == 0 || this.f706z == null) {
            return;
        }
        C1132w.m6313k0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f683c = i;
        AbstractC0146d abstractC0146d = this.f706z;
        if (abstractC0146d != null) {
            abstractC0146d.mo422f(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: r */
    public C0147e generateDefaultLayoutParams() {
        return new C0147e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: s */
    public C0147e generateLayoutParams(AttributeSet attributeSet) {
        return new C0147e(getContext(), attributeSet);
    }

    public void setActionBarHideOffset(int i) {
        mo974u();
        this.f685e.setTranslationY(-Math.max(0, Math.min(i, this.f685e.getHeight())));
    }

    public void setActionBarVisibilityCallback(AbstractC0146d abstractC0146d) {
        this.f706z = abstractC0146d;
        if (getWindowToken() != null) {
            this.f706z.mo422f(this.f683c);
            int i = this.f694n;
            if (i == 0) {
                return;
            }
            onWindowSystemUiVisibilityChanged(i);
            C1132w.m6313k0(this);
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.f690j = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.f691k) {
            this.f691k = z;
            if (z) {
                return;
            }
            mo974u();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        mo976z();
        this.f686f.setIcon(i);
    }

    public void setIcon(Drawable drawable) {
        mo976z();
        this.f686f.setIcon(drawable);
    }

    public void setLogo(int i) {
        mo976z();
        this.f686f.mo1742n(i);
    }

    public void setOverlayMode(boolean z) {
        this.f689i = z;
        this.f688h = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // androidx.appcompat.widget.AbstractC0255p
    public void setWindowCallback(Window.Callback callback) {
        mo976z();
        this.f686f.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.AbstractC0255p
    public void setWindowTitle(CharSequence charSequence) {
        mo976z();
        this.f686f.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: u */
    void mo974u() {
        removeCallbacks(this.f679D);
        removeCallbacks(this.f680G);
        ViewPropertyAnimator viewPropertyAnimator = this.f677B;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* renamed from: w */
    public boolean mo975w() {
        return this.f689i;
    }

    /* renamed from: z */
    void mo976z() {
        if (this.f684d == null) {
            this.f684d = (ContentFrameLayout) findViewById(C0850f.f4341b);
            this.f685e = (ActionBarContainer) findViewById(C0850f.f4342c);
            this.f686f = m774t(findViewById(C0850f.f4340a));
        }
    }
}
