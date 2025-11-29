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
import androidx.appcompat.view.menu.AbstractC0141m;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p385uc.crashsdk.export.LogType;
import p006b.p007a.C0871a;
import p006b.p007a.C0876f;
import p006b.p028g.p029d.C1026b;
import p006b.p028g.p038l.AbstractC1148m;
import p006b.p028g.p038l.AbstractC1149n;
import p006b.p028g.p038l.AbstractC1150o;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1151p;
import p006b.p028g.p038l.C1158w;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements AbstractC0266p, AbstractC1150o, AbstractC1148m, AbstractC1149n {

    /* renamed from: a */
    static final int[] f675a = {C0871a.f4217b, 16842841};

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
    private final C1151p f681H;

    /* renamed from: b */
    private int f682b;

    /* renamed from: c */
    private int f683c;

    /* renamed from: d */
    private ContentFrameLayout f684d;

    /* renamed from: e */
    ActionBarContainer f685e;

    /* renamed from: f */
    private AbstractC0267q f686f;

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
    private C1110e0 f702v;

    /* renamed from: w */
    private C1110e0 f703w;

    /* renamed from: x */
    private C1110e0 f704x;

    /* renamed from: y */
    private C1110e0 f705y;

    /* renamed from: z */
    private AbstractC0156d f706z;

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$a */
    /* loaded from: classes.dex */
    class C0153a extends AnimatorListenerAdapter {
        C0153a() {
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
    class RunnableC0154b implements Runnable {
        RunnableC0154b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m27095u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f677B = actionBarOverlayLayout.f685e.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f678C);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$c */
    /* loaded from: classes.dex */
    class RunnableC0155c implements Runnable {
        RunnableC0155c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m27095u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f677B = actionBarOverlayLayout.f685e.animate().translationY(-ActionBarOverlayLayout.this.f685e.getHeight()).setListener(ActionBarOverlayLayout.this.f678C);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC0156d {
        /* renamed from: a */
        void mo27089a();

        /* renamed from: b */
        void mo27088b();

        /* renamed from: c */
        void mo27087c(boolean z);

        /* renamed from: d */
        void mo27086d();

        /* renamed from: e */
        void mo27085e();

        /* renamed from: f */
        void mo27084f(int i);
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$e */
    /* loaded from: classes.dex */
    public static class C0157e extends ViewGroup.MarginLayoutParams {
        public C0157e(int i, int i2) {
            super(i, i2);
        }

        public C0157e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0157e(ViewGroup.LayoutParams layoutParams) {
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
        C1110e0 c1110e0 = C1110e0.f5679a;
        this.f702v = c1110e0;
        this.f703w = c1110e0;
        this.f704x = c1110e0;
        this.f705y = c1110e0;
        this.f678C = new C0153a();
        this.f679D = new RunnableC0154b();
        this.f680G = new RunnableC0155c();
        m27094v(context);
        this.f681H = new C1151p(this);
    }

    /* renamed from: A */
    private void m27102A() {
        m27095u();
        this.f679D.run();
    }

    /* renamed from: B */
    private boolean m27101B(float f) {
        this.f676A.fling(0, 0, 0, (int) f, 0, 0, Integer.MIN_VALUE, SubsamplingScaleImageView.TILE_SIZE_AUTO);
        return this.f676A.getFinalY() > this.f685e.getHeight();
    }

    /* renamed from: p */
    private void m27100p() {
        m27095u();
        this.f680G.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m27099q(View view, Rect rect, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        C0157e c0157e = (C0157e) view.getLayoutParams();
        if (z) {
            int i = ((ViewGroup.MarginLayoutParams) c0157e).leftMargin;
            int i2 = rect.left;
            if (i != i2) {
                ((ViewGroup.MarginLayoutParams) c0157e).leftMargin = i2;
                z5 = true;
                if (z2) {
                    int i3 = ((ViewGroup.MarginLayoutParams) c0157e).topMargin;
                    int i4 = rect.top;
                    if (i3 != i4) {
                        ((ViewGroup.MarginLayoutParams) c0157e).topMargin = i4;
                        z5 = true;
                    }
                }
                if (z4) {
                    int i5 = ((ViewGroup.MarginLayoutParams) c0157e).rightMargin;
                    int i6 = rect.right;
                    if (i5 != i6) {
                        ((ViewGroup.MarginLayoutParams) c0157e).rightMargin = i6;
                        z5 = true;
                    }
                }
                if (z3) {
                    int i7 = ((ViewGroup.MarginLayoutParams) c0157e).bottomMargin;
                    int i8 = rect.bottom;
                    if (i7 != i8) {
                        ((ViewGroup.MarginLayoutParams) c0157e).bottomMargin = i8;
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
    private AbstractC0267q m27096t(View view) {
        if (view instanceof AbstractC0267q) {
            return (AbstractC0267q) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    /* renamed from: v */
    private void m27094v(Context context) {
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
    private void m27092x() {
        m27095u();
        postDelayed(this.f680G, 600L);
    }

    /* renamed from: y */
    private void m27091y() {
        m27095u();
        postDelayed(this.f679D, 600L);
    }

    @Override // androidx.appcompat.widget.AbstractC0266p
    /* renamed from: a */
    public void mo26613a(Menu menu, AbstractC0141m.AbstractC0142a abstractC0142a) {
        m27090z();
        this.f686f.mo26604a(menu, abstractC0142a);
    }

    @Override // androidx.appcompat.widget.AbstractC0266p
    /* renamed from: b */
    public boolean mo26612b() {
        m27090z();
        return this.f686f.mo26603b();
    }

    @Override // androidx.appcompat.widget.AbstractC0266p
    /* renamed from: c */
    public void mo26611c() {
        m27090z();
        this.f686f.mo26602c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0157e;
    }

    @Override // androidx.appcompat.widget.AbstractC0266p
    /* renamed from: d */
    public boolean mo26610d() {
        m27090z();
        return this.f686f.mo26601d();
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

    @Override // p006b.p028g.p038l.AbstractC1149n
    /* renamed from: e */
    public void mo22657e(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        mo22662k(view, i, i2, i3, i4, i5);
    }

    @Override // androidx.appcompat.widget.AbstractC0266p
    /* renamed from: f */
    public boolean mo26609f() {
        m27090z();
        return this.f686f.mo26599f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            return super.fitSystemWindows(rect);
        }
        m27090z();
        boolean m27099q = m27099q(this.f685e, rect, true, true, false, true);
        this.f698r.set(rect);
        C0258m0.m26678a(this, this.f698r, this.f695o);
        if (!this.f699s.equals(this.f698r)) {
            this.f699s.set(this.f698r);
            m27099q = true;
        }
        if (!this.f696p.equals(this.f695o)) {
            this.f696p.set(this.f695o);
            m27099q = true;
        }
        if (m27099q) {
            requestLayout();
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AbstractC0266p
    /* renamed from: g */
    public boolean mo26608g() {
        m27090z();
        return this.f686f.mo26598g();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0157e(layoutParams);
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
        return this.f681H.m22656a();
    }

    public CharSequence getTitle() {
        m27090z();
        return this.f686f.getTitle();
    }

    @Override // androidx.appcompat.widget.AbstractC0266p
    /* renamed from: h */
    public boolean mo26607h() {
        m27090z();
        return this.f686f.mo26597h();
    }

    @Override // androidx.appcompat.widget.AbstractC0266p
    /* renamed from: i */
    public void mo26606i(int i) {
        m27090z();
        if (i == 2) {
            this.f686f.mo26583v();
        } else if (i == 5) {
            this.f686f.mo26582w();
        } else if (i != 109) {
        } else {
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC0266p
    /* renamed from: j */
    public void mo26605j() {
        m27090z();
        this.f686f.mo26596i();
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: k */
    public void mo22662k(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: l */
    public boolean mo22661l(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: m */
    public void mo22660m(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: n */
    public void mo22659n(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: o */
    public void mo22658o(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m27090z();
        C1110e0 m22826p = C1110e0.m22826p(windowInsets);
        boolean m27099q = m27099q(this.f685e, new Rect(m22826p.m22836f(), m22826p.m22834h(), m22826p.m22835g(), m22826p.m22837e()), true, true, false, true);
        C1158w.m22589g(this, m22826p, this.f695o);
        Rect rect = this.f695o;
        C1110e0 m22831k = m22826p.m22831k(rect.left, rect.top, rect.right, rect.bottom);
        this.f702v = m22831k;
        boolean z = true;
        if (!this.f703w.equals(m22831k)) {
            this.f703w = this.f702v;
            m27099q = true;
        }
        if (!this.f696p.equals(this.f695o)) {
            this.f696p.set(this.f695o);
        } else {
            z = m27099q;
        }
        if (z) {
            requestLayout();
        }
        return m22826p.m22841a().m22839c().m22840b().m22827o();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m27094v(getContext());
        C1158w.m22580k0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m27095u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C0157e c0157e = (C0157e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) c0157e).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) c0157e).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int measuredHeight;
        C1110e0 m22825a;
        m27090z();
        measureChildWithMargins(this.f685e, i, 0, i2, 0);
        C0157e c0157e = (C0157e) this.f685e.getLayoutParams();
        int max = Math.max(0, this.f685e.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0157e).leftMargin + ((ViewGroup.MarginLayoutParams) c0157e).rightMargin);
        int max2 = Math.max(0, this.f685e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0157e).topMargin + ((ViewGroup.MarginLayoutParams) c0157e).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f685e.getMeasuredState());
        boolean z = (C1158w.m22624L(this) & LogType.UNEXP) != 0;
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
                m22825a = this.f704x.m22831k(0, measuredHeight, 0, 0);
                this.f704x = m22825a;
            }
        } else if (i3 >= 21) {
            m22825a = new C1110e0.C1111a(this.f704x).m22823c(C1026b.m23066a(this.f704x.m22836f(), this.f704x.m22834h() + measuredHeight, this.f704x.m22835g(), this.f704x.m22837e() + 0)).m22825a();
            this.f704x = m22825a;
        } else {
            Rect rect2 = this.f700t;
            rect2.top += measuredHeight;
            rect2.bottom += 0;
        }
        m27099q(this.f684d, this.f697q, true, true, true, true);
        if (i3 >= 21 && !this.f705y.equals(this.f704x)) {
            C1110e0 c1110e0 = this.f704x;
            this.f705y = c1110e0;
            C1158w.m22587h(this.f684d, c1110e0);
        } else if (i3 < 21 && !this.f701u.equals(this.f700t)) {
            this.f701u.set(this.f700t);
            this.f684d.m27017a(this.f700t);
        }
        measureChildWithMargins(this.f684d, i, 0, i2, 0);
        C0157e c0157e2 = (C0157e) this.f684d.getLayoutParams();
        int max3 = Math.max(max, this.f684d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0157e2).leftMargin + ((ViewGroup.MarginLayoutParams) c0157e2).rightMargin);
        int max4 = Math.max(max2, this.f684d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0157e2).topMargin + ((ViewGroup.MarginLayoutParams) c0157e2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f684d.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f691k || !z) {
            return false;
        }
        if (m27101B(f2)) {
            m27100p();
        } else {
            m27102A();
        }
        this.f692l = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.f693m + i2;
        this.f693m = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f681H.m22655b(view, view2, i);
        this.f693m = getActionBarHideOffset();
        m27095u();
        AbstractC0156d abstractC0156d = this.f706z;
        if (abstractC0156d != null) {
            abstractC0156d.mo27085e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f685e.getVisibility() != 0) {
            return false;
        }
        return this.f691k;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public void onStopNestedScroll(View view) {
        if (this.f691k && !this.f692l) {
            if (this.f693m <= this.f685e.getHeight()) {
                m27091y();
            } else {
                m27092x();
            }
        }
        AbstractC0156d abstractC0156d = this.f706z;
        if (abstractC0156d != null) {
            abstractC0156d.mo27088b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.onWindowSystemUiVisibilityChanged(i);
        }
        m27090z();
        int i2 = this.f694n ^ i;
        this.f694n = i;
        boolean z = false;
        boolean z2 = (i & 4) == 0;
        if ((i & LogType.UNEXP) != 0) {
            z = true;
        }
        AbstractC0156d abstractC0156d = this.f706z;
        if (abstractC0156d != null) {
            abstractC0156d.mo27087c(!z);
            if (z2 || !z) {
                this.f706z.mo27089a();
            } else {
                this.f706z.mo27086d();
            }
        }
        if ((i2 & LogType.UNEXP) == 0 || this.f706z == null) {
            return;
        }
        C1158w.m22580k0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f683c = i;
        AbstractC0156d abstractC0156d = this.f706z;
        if (abstractC0156d != null) {
            abstractC0156d.mo27084f(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: r */
    public C0157e generateDefaultLayoutParams() {
        return new C0157e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: s */
    public C0157e generateLayoutParams(AttributeSet attributeSet) {
        return new C0157e(getContext(), attributeSet);
    }

    public void setActionBarHideOffset(int i) {
        m27095u();
        this.f685e.setTranslationY(-Math.max(0, Math.min(i, this.f685e.getHeight())));
    }

    public void setActionBarVisibilityCallback(AbstractC0156d abstractC0156d) {
        this.f706z = abstractC0156d;
        if (getWindowToken() != null) {
            this.f706z.mo27084f(this.f683c);
            int i = this.f694n;
            if (i == 0) {
                return;
            }
            onWindowSystemUiVisibilityChanged(i);
            C1158w.m22580k0(this);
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
            m27095u();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        m27090z();
        this.f686f.setIcon(i);
    }

    public void setIcon(Drawable drawable) {
        m27090z();
        this.f686f.setIcon(drawable);
    }

    public void setLogo(int i) {
        m27090z();
        this.f686f.mo26591n(i);
    }

    public void setOverlayMode(boolean z) {
        this.f689i = z;
        this.f688h = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // androidx.appcompat.widget.AbstractC0266p
    public void setWindowCallback(Window.Callback callback) {
        m27090z();
        this.f686f.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.AbstractC0266p
    public void setWindowTitle(CharSequence charSequence) {
        m27090z();
        this.f686f.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: u */
    void m27095u() {
        removeCallbacks(this.f679D);
        removeCallbacks(this.f680G);
        ViewPropertyAnimator viewPropertyAnimator = this.f677B;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* renamed from: w */
    public boolean m27093w() {
        return this.f689i;
    }

    /* renamed from: z */
    void m27090z() {
        if (this.f684d == null) {
            this.f684d = (ContentFrameLayout) findViewById(C0876f.f4332b);
            this.f685e = (ActionBarContainer) findViewById(C0876f.f4333c);
            this.f686f = m27096t(findViewById(C0876f.f4331a));
        }
    }
}
