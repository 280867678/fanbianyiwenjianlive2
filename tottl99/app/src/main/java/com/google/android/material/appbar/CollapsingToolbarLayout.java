package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.C0453b;
import androidx.core.graphics.drawable.C0474a;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.C4825a;
import com.google.android.material.internal.C4829c;
import com.google.android.material.internal.C4859n;
import com.google.android.material.theme.p326a.C5011a;
import p006b.p007a.C0853i;
import p006b.p028g.p032f.C1018a;
import p006b.p028g.p037k.C1058c;
import p006b.p028g.p038l.AbstractC1126q;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2535f;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p168m.C2542a;

/* loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* renamed from: a */
    private static final int f17995a = C2540k.f11157k;

    /* renamed from: b */
    private boolean f17996b;

    /* renamed from: c */
    private int f17997c;

    /* renamed from: d */
    private ViewGroup f17998d;

    /* renamed from: e */
    private View f17999e;

    /* renamed from: f */
    private View f18000f;

    /* renamed from: g */
    private int f18001g;

    /* renamed from: h */
    private int f18002h;

    /* renamed from: i */
    private int f18003i;

    /* renamed from: j */
    private int f18004j;

    /* renamed from: k */
    private final Rect f18005k;

    /* renamed from: l */
    final C4825a f18006l;

    /* renamed from: m */
    private boolean f18007m;

    /* renamed from: n */
    private boolean f18008n;

    /* renamed from: o */
    private Drawable f18009o;

    /* renamed from: p */
    Drawable f18010p;

    /* renamed from: q */
    private int f18011q;

    /* renamed from: r */
    private boolean f18012r;

    /* renamed from: s */
    private ValueAnimator f18013s;

    /* renamed from: t */
    private long f18014t;

    /* renamed from: u */
    private int f18015u;

    /* renamed from: v */
    private AppBarLayout.AbstractC4643e f18016v;

    /* renamed from: w */
    int f18017w;

    /* renamed from: x */
    C1084e0 f18018x;

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$a */
    /* loaded from: classes.dex */
    class C4644a implements AbstractC1126q {
        C4644a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1126q
        /* renamed from: a */
        public C1084e0 mo332a(View view, C1084e0 c1084e0) {
            return CollapsingToolbarLayout.this.mo16228l(c1084e0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$b */
    /* loaded from: classes.dex */
    public class C4645b implements ValueAnimator.AnimatorUpdateListener {
        C4645b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$c */
    /* loaded from: classes.dex */
    public static class C4646c extends FrameLayout.LayoutParams {

        /* renamed from: a */
        int f18021a;

        /* renamed from: b */
        float f18022b;

        public C4646c(int i, int i2) {
            super(i, i2);
            this.f18021a = 0;
            this.f18022b = 0.5f;
        }

        public C4646c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f18021a = 0;
            this.f18022b = 0.5f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2541l.f11540j2);
            this.f18021a = obtainStyledAttributes.getInt(C2541l.f11551k2, 0);
            mo16266a(obtainStyledAttributes.getFloat(C2541l.f11562l2, 0.5f));
            obtainStyledAttributes.recycle();
        }

        public C4646c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f18021a = 0;
            this.f18022b = 0.5f;
        }

        /* renamed from: a */
        public void mo16266a(float f) {
            this.f18022b = f;
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$d */
    /* loaded from: classes.dex */
    private class C4647d implements AppBarLayout.AbstractC4643e {
        C4647d() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4641c
        /* renamed from: a */
        public void mo16199a(AppBarLayout appBarLayout, int i) {
            int m5856b;
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f18017w = i;
            C1084e0 c1084e0 = collapsingToolbarLayout.f18018x;
            int mo5959h = c1084e0 != null ? c1084e0.mo5959h() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                C4646c c4646c = (C4646c) childAt.getLayoutParams();
                C4652d m20422i = CollapsingToolbarLayout.m20422i(childAt);
                int i3 = c4646c.f18021a;
                if (i3 == 1) {
                    m5856b = C1018a.m5856b(-i, 0, CollapsingToolbarLayout.this.mo16209g(childAt));
                } else if (i3 == 2) {
                    m5856b = Math.round((-i) * c4646c.f18022b);
                }
                m20422i.mo16285f(m5856b);
            }
            CollapsingToolbarLayout.this.mo16235q();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.f18010p != null && mo5959h > 0) {
                C1132w.m6299d0(collapsingToolbarLayout2);
            }
            CollapsingToolbarLayout.this.f18006l.mo17495d0(Math.abs(i) / ((CollapsingToolbarLayout.this.getHeight() - C1132w.m6251C(CollapsingToolbarLayout.this)) - mo5959h));
        }
    }

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10900l);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f17995a;
        this.f17996b = true;
        this.f18005k = new Rect();
        this.f18015u = -1;
        Context context2 = getContext();
        C4825a c4825a = new C4825a(this);
        this.f18006l = c4825a;
        c4825a.mo17501j0(C2542a.f11728e);
        TypedArray m21717h = C4859n.m21717h(context2, attributeSet, C2541l.f11350R1, i, i2, new int[0]);
        c4825a.mo17491Z(m21717h.getInt(C2541l.f11390V1, 8388691));
        c4825a.mo17485R(m21717h.getInt(C2541l.f11360S1, 8388627));
        int dimensionPixelSize = m21717h.getDimensionPixelSize(C2541l.f11400W1, 0);
        this.f18004j = dimensionPixelSize;
        this.f18003i = dimensionPixelSize;
        this.f18002h = dimensionPixelSize;
        this.f18001g = dimensionPixelSize;
        int i3 = C2541l.f11430Z1;
        if (m21717h.hasValue(i3)) {
            this.f18001g = m21717h.getDimensionPixelSize(i3, 0);
        }
        int i4 = C2541l.f11420Y1;
        if (m21717h.hasValue(i4)) {
            this.f18003i = m21717h.getDimensionPixelSize(i4, 0);
        }
        int i5 = C2541l.f11441a2;
        if (m21717h.hasValue(i5)) {
            this.f18002h = m21717h.getDimensionPixelSize(i5, 0);
        }
        int i6 = C2541l.f11410X1;
        if (m21717h.hasValue(i6)) {
            this.f18004j = m21717h.getDimensionPixelSize(i6, 0);
        }
        this.f18007m = m21717h.getBoolean(C2541l.f11518h2, true);
        setTitle(m21717h.getText(C2541l.f11507g2));
        c4825a.mo17489W(C2540k.f11149c);
        c4825a.mo17483O(C0853i.f4403b);
        int i7 = C2541l.f11452b2;
        if (m21717h.hasValue(i7)) {
            c4825a.mo17489W(m21717h.getResourceId(i7, 0));
        }
        int i8 = C2541l.f11370T1;
        if (m21717h.hasValue(i8)) {
            c4825a.mo17483O(m21717h.getResourceId(i8, 0));
        }
        this.f18015u = m21717h.getDimensionPixelSize(C2541l.f11485e2, -1);
        int i9 = C2541l.f11463c2;
        if (m21717h.hasValue(i9)) {
            c4825a.mo17496f0(m21717h.getInt(i9, 1));
        }
        this.f18014t = m21717h.getInt(C2541l.f11474d2, 600);
        setContentScrim(m21717h.getDrawable(C2541l.f11380U1));
        setStatusBarScrim(m21717h.getDrawable(C2541l.f11496f2));
        this.f17997c = m21717h.getResourceId(C2541l.f11529i2, -1);
        m21717h.recycle();
        setWillNotDraw(false);
        C1132w.m6250B0(this, new C4644a());
    }

    /* renamed from: a */
    private void m20417a(int i) {
        m20418b();
        ValueAnimator valueAnimator = this.f18013s;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.f18013s = valueAnimator2;
            valueAnimator2.setDuration(this.f18014t);
            this.f18013s.setInterpolator(i > this.f18011q ? C2542a.f11726c : C2542a.f11727d);
            this.f18013s.addUpdateListener(new C4645b());
        } else if (valueAnimator.isRunning()) {
            this.f18013s.cancel();
        }
        this.f18013s.setIntValues(this.f18011q, i);
        this.f18013s.start();
    }

    /* renamed from: b */
    private void m20418b() {
        if (!this.f17996b) {
            return;
        }
        ViewGroup viewGroup = null;
        this.f17998d = null;
        this.f17999e = null;
        int i = this.f17997c;
        if (i != -1) {
            ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
            this.f17998d = viewGroup2;
            if (viewGroup2 != null) {
                this.f17999e = m20419c(viewGroup2);
            }
        }
        if (this.f17998d == null) {
            int childCount = getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i2);
                if (m20423j(childAt)) {
                    viewGroup = (ViewGroup) childAt;
                    break;
                }
                i2++;
            }
            this.f17998d = viewGroup;
        }
        m20427p();
        this.f17996b = false;
    }

    /* renamed from: c */
    private View m20419c(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return view;
    }

    /* renamed from: f */
    private static int m20420f(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        }
        return view.getMeasuredHeight();
    }

    /* renamed from: h */
    private static CharSequence m20421h(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (Build.VERSION.SDK_INT >= 21 && (view instanceof android.widget.Toolbar)) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    /* renamed from: i */
    static C4652d m20422i(View view) {
        int i = C2535f.f11053i0;
        C4652d c4652d = (C4652d) view.getTag(i);
        if (c4652d == null) {
            C4652d c4652d2 = new C4652d(view);
            view.setTag(i, c4652d2);
            return c4652d2;
        }
        return c4652d;
    }

    /* renamed from: j */
    private static boolean m20423j(View view) {
        return (view instanceof Toolbar) || (Build.VERSION.SDK_INT >= 21 && (view instanceof android.widget.Toolbar));
    }

    /* renamed from: k */
    private boolean m20424k(View view) {
        View view2 = this.f17999e;
        if (view2 == null || view2 == this) {
            if (view == this.f17998d) {
                return true;
            }
        } else if (view == view2) {
            return true;
        }
        return false;
    }

    /* renamed from: n */
    private void m20425n(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.f17999e;
        if (view == null) {
            view = this.f17998d;
        }
        int mo16209g = mo16209g(view);
        C4829c.m21619a(this, this.f18000f, this.f18005k);
        ViewGroup viewGroup = this.f17998d;
        int i4 = 0;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            i4 = toolbar.getTitleMarginStart();
            i2 = toolbar.getTitleMarginEnd();
            i3 = toolbar.getTitleMarginTop();
            i = toolbar.getTitleMarginBottom();
        } else if (Build.VERSION.SDK_INT < 24 || !(viewGroup instanceof android.widget.Toolbar)) {
            i = 0;
            i2 = 0;
            i3 = 0;
        } else {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            i4 = toolbar2.getTitleMarginStart();
            i2 = toolbar2.getTitleMarginEnd();
            i3 = toolbar2.getTitleMarginTop();
            i = toolbar2.getTitleMarginBottom();
        }
        C4825a c4825a = this.f18006l;
        Rect rect = this.f18005k;
        int i5 = rect.left + (z ? i2 : i4);
        int i6 = rect.top + mo16209g + i3;
        int i7 = rect.right;
        if (!z) {
            i4 = i2;
        }
        c4825a.mo17481M(i5, i6, i7 - i4, (rect.bottom + mo16209g) - i);
    }

    /* renamed from: o */
    private void m20426o() {
        setContentDescription(getTitle());
    }

    /* renamed from: p */
    private void m20427p() {
        View view;
        if (!this.f18007m && (view = this.f18000f) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f18000f);
            }
        }
        if (!this.f18007m || this.f17998d == null) {
            return;
        }
        if (this.f18000f == null) {
            this.f18000f = new View(getContext());
        }
        if (this.f18000f.getParent() != null) {
            return;
        }
        this.f17998d.addView(this.f18000f, -1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4646c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: d */
    public C4646c mo33095generateDefaultLayoutParams() {
        return new C4646c(-1, -1);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m20418b();
        if (this.f17998d == null && (drawable = this.f18009o) != null && this.f18011q > 0) {
            drawable.mutate().setAlpha(this.f18011q);
            this.f18009o.draw(canvas);
        }
        if (this.f18007m && this.f18008n) {
            this.f18006l.mo17500j(canvas);
        }
        if (this.f18010p == null || this.f18011q <= 0) {
            return;
        }
        C1084e0 c1084e0 = this.f18018x;
        int mo5959h = c1084e0 != null ? c1084e0.mo5959h() : 0;
        if (mo5959h <= 0) {
            return;
        }
        this.f18010p.setBounds(0, -this.f18017w, getWidth(), mo5959h - this.f18017w);
        this.f18010p.mutate().setAlpha(this.f18011q);
        this.f18010p.draw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.f18009o == null || this.f18011q <= 0 || !m20424k(view)) {
            z = false;
        } else {
            this.f18009o.mutate().setAlpha(this.f18011q);
            this.f18009o.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f18010p;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f18009o;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        C4825a c4825a = this.f18006l;
        if (c4825a != null) {
            z |= c4825a.mo17498h0(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: e */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C4646c(layoutParams);
    }

    /* renamed from: g */
    final int mo16209g(View view) {
        return ((getHeight() - m20422i(view).mo16281b()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((C4646c) view.getLayoutParams())).bottomMargin;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C4646c(getContext(), attributeSet);
    }

    public int getCollapsedTitleGravity() {
        return this.f18006l.mo17505o();
    }

    public Typeface getCollapsedTitleTypeface() {
        return this.f18006l.mo17507s();
    }

    public Drawable getContentScrim() {
        return this.f18009o;
    }

    public int getExpandedTitleGravity() {
        return this.f18006l.mo17509w();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f18004j;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f18003i;
    }

    public int getExpandedTitleMarginStart() {
        return this.f18001g;
    }

    public int getExpandedTitleMarginTop() {
        return this.f18002h;
    }

    public Typeface getExpandedTitleTypeface() {
        return this.f18006l.mo17511y();
    }

    public int getMaxLines() {
        return this.f18006l.mo17476A();
    }

    int getScrimAlpha() {
        return this.f18011q;
    }

    public long getScrimAnimationDuration() {
        return this.f18014t;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.f18015u;
        if (i >= 0) {
            return i;
        }
        C1084e0 c1084e0 = this.f18018x;
        int mo5959h = c1084e0 != null ? c1084e0.mo5959h() : 0;
        int m6251C = C1132w.m6251C(this);
        return m6251C > 0 ? Math.min((m6251C * 2) + mo5959h, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f18010p;
    }

    public CharSequence getTitle() {
        if (this.f18007m) {
            return this.f18006l.mo17477B();
        }
        return null;
    }

    /* renamed from: l */
    C1084e0 mo16228l(C1084e0 c1084e0) {
        C1084e0 c1084e02 = C1132w.m6340y(this) ? c1084e0 : null;
        if (!C1058c.m5954a(this.f18018x, c1084e02)) {
            this.f18018x = c1084e02;
            requestLayout();
        }
        return c1084e0.mo5953c();
    }

    /* renamed from: m */
    public void mo16229m(boolean z, boolean z2) {
        if (this.f18012r != z) {
            int i = 255;
            if (z2) {
                if (!z) {
                    i = 0;
                }
                m20417a(i);
            } else {
                if (!z) {
                    i = 0;
                }
                setScrimAlpha(i);
            }
            this.f18012r = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            C1132w.m6337w0(this, C1132w.m6340y((View) parent));
            if (this.f18016v == null) {
                this.f18016v = new C4647d();
            }
            ((AppBarLayout) parent).mo16119b(this.f18016v);
            C1132w.m6313k0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.AbstractC4643e abstractC4643e = this.f18016v;
        if (abstractC4643e != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).mo16150p(abstractC4643e);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        C1084e0 c1084e0 = this.f18018x;
        if (c1084e0 != null) {
            int mo5959h = c1084e0.mo5959h();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!C1132w.m6340y(childAt) && childAt.getTop() < mo5959h) {
                    C1132w.m6290Y(childAt, mo5959h);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            m20422i(getChildAt(i6)).mo16283d();
        }
        if (this.f18007m && (view = this.f18000f) != null) {
            boolean z2 = true;
            boolean z3 = C1132w.m6281R(view) && this.f18000f.getVisibility() == 0;
            this.f18008n = z3;
            if (z3) {
                if (C1132w.m6249B(this) != 1) {
                    z2 = false;
                }
                m20425n(z2);
                this.f18006l.mo17487U(z2 ? this.f18003i : this.f18001g, this.f18005k.top + this.f18002h, (i3 - i) - (z2 ? this.f18001g : this.f18003i), (i4 - i2) - this.f18004j);
                this.f18006l.mo17480K();
            }
        }
        if (this.f17998d != null && this.f18007m && TextUtils.isEmpty(this.f18006l.mo17477B())) {
            setTitle(m20421h(this.f17998d));
        }
        mo16235q();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            m20422i(getChildAt(i7)).mo16280a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        m20418b();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        C1084e0 c1084e0 = this.f18018x;
        int mo5959h = c1084e0 != null ? c1084e0.mo5959h() : 0;
        if (mode == 0 && mo5959h > 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + mo5959h, 1073741824));
        }
        ViewGroup viewGroup = this.f17998d;
        if (viewGroup != null) {
            View view = this.f17999e;
            setMinimumHeight((view == null || view == this) ? m20420f(viewGroup) : m20420f(view));
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.f18009o;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
        }
    }

    /* renamed from: q */
    final void mo16235q() {
        if (this.f18009o == null && this.f18010p == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f18017w < getScrimVisibleHeightTrigger());
    }

    public void setCollapsedTitleGravity(int i) {
        this.f18006l.mo17485R(i);
    }

    /* renamed from: setCollapsedTitleTextAppearance */
    public void m32976x12d65794(int i) {
        this.f18006l.mo17483O(i);
    }

    public void setCollapsedTitleTextColor(int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.f18006l.mo17484Q(colorStateList);
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.f18006l.mo17486S(typeface);
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f18009o;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f18009o = drawable3;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getWidth(), getHeight());
                this.f18009o.setCallback(this);
                this.f18009o.setAlpha(this.f18011q);
            }
            C1132w.m6299d0(this);
        }
    }

    public void setContentScrimColor(int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(int i) {
        setContentScrim(C0453b.m2468d(getContext(), i));
    }

    public void setExpandedTitleColor(int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        this.f18006l.mo17491Z(i);
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.f18004j = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.f18003i = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.f18001g = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.f18002h = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i) {
        this.f18006l.mo17489W(i);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        this.f18006l.mo17490Y(colorStateList);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.f18006l.mo17493b0(typeface);
    }

    public void setMaxLines(int i) {
        this.f18006l.mo17496f0(i);
    }

    void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.f18011q) {
            if (this.f18009o != null && (viewGroup = this.f17998d) != null) {
                C1132w.m6299d0(viewGroup);
            }
            this.f18011q = i;
            C1132w.m6299d0(this);
        }
    }

    public void setScrimAnimationDuration(long j) {
        this.f18014t = j;
    }

    public void setScrimVisibleHeightTrigger(int i) {
        if (this.f18015u != i) {
            this.f18015u = i;
            mo16235q();
        }
    }

    public void setScrimsShown(boolean z) {
        mo16229m(z, C1132w.m6283S(this) && !isInEditMode());
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f18010p;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f18010p = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f18010p.setState(getDrawableState());
                }
                C0474a.m2573m(this.f18010p, C1132w.m6249B(this));
                this.f18010p.setVisible(getVisibility() == 0, false);
                this.f18010p.setCallback(this);
                this.f18010p.setAlpha(this.f18011q);
            }
            C1132w.m6299d0(this);
        }
    }

    public void setStatusBarScrimColor(int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(int i) {
        setStatusBarScrim(C0453b.m2468d(getContext(), i));
    }

    public void setTitle(CharSequence charSequence) {
        this.f18006l.mo17499i0(charSequence);
        m20426o();
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.f18007m) {
            this.f18007m = z;
            m20426o();
            m20427p();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f18010p;
        if (drawable != null && drawable.isVisible() != z) {
            this.f18010p.setVisible(z, false);
        }
        Drawable drawable2 = this.f18009o;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.f18009o.setVisible(z, false);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f18009o || drawable == this.f18010p;
    }
}
