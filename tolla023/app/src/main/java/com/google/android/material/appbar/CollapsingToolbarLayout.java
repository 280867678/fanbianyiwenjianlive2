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
import androidx.core.content.C0464b;
import androidx.core.graphics.drawable.C0485a;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.C4922a;
import com.google.android.material.internal.C4926c;
import com.google.android.material.internal.C4956n;
import com.google.android.material.theme.p330a.C5108a;
import p006b.p007a.C0879i;
import p006b.p028g.p032f.C1044a;
import p006b.p028g.p037k.C1084c;
import p006b.p028g.p038l.AbstractC1152q;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2577f;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p170m.C2584a;

/* loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* renamed from: a */
    private static final int f18181a = C2582k.f11191k;

    /* renamed from: b */
    private boolean f18182b;

    /* renamed from: c */
    private int f18183c;

    /* renamed from: d */
    private ViewGroup f18184d;

    /* renamed from: e */
    private View f18185e;

    /* renamed from: f */
    private View f18186f;

    /* renamed from: g */
    private int f18187g;

    /* renamed from: h */
    private int f18188h;

    /* renamed from: i */
    private int f18189i;

    /* renamed from: j */
    private int f18190j;

    /* renamed from: k */
    private final Rect f18191k;

    /* renamed from: l */
    final C4922a f18192l;

    /* renamed from: m */
    private boolean f18193m;

    /* renamed from: n */
    private boolean f18194n;

    /* renamed from: o */
    private Drawable f18195o;

    /* renamed from: p */
    Drawable f18196p;

    /* renamed from: q */
    private int f18197q;

    /* renamed from: r */
    private boolean f18198r;

    /* renamed from: s */
    private ValueAnimator f18199s;

    /* renamed from: t */
    private long f18200t;

    /* renamed from: u */
    private int f18201u;

    /* renamed from: v */
    private AppBarLayout.AbstractC4738e f18202v;

    /* renamed from: w */
    int f18203w;

    /* renamed from: x */
    C1110e0 f18204x;

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$a */
    /* loaded from: classes.dex */
    class C4739a implements AbstractC1152q {
        C4739a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1152q
        /* renamed from: a */
        public C1110e0 mo9903a(View view, C1110e0 c1110e0) {
            return CollapsingToolbarLayout.this.m11360l(c1110e0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$b */
    /* loaded from: classes.dex */
    public class C4740b implements ValueAnimator.AnimatorUpdateListener {
        C4740b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$c */
    /* loaded from: classes.dex */
    public static class C4741c extends FrameLayout.LayoutParams {

        /* renamed from: a */
        int f18207a;

        /* renamed from: b */
        float f18208b;

        public C4741c(int i, int i2) {
            super(i, i2);
            this.f18207a = 0;
            this.f18208b = 0.5f;
        }

        public C4741c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f18207a = 0;
            this.f18208b = 0.5f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2583l.f11574j2);
            this.f18207a = obtainStyledAttributes.getInt(C2583l.f11585k2, 0);
            m11353a(obtainStyledAttributes.getFloat(C2583l.f11596l2, 0.5f));
            obtainStyledAttributes.recycle();
        }

        public C4741c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f18207a = 0;
            this.f18208b = 0.5f;
        }

        /* renamed from: a */
        public void m11353a(float f) {
            this.f18208b = f;
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$d */
    /* loaded from: classes.dex */
    private class C4742d implements AppBarLayout.AbstractC4738e {
        C4742d() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4736c
        /* renamed from: a */
        public void mo5214a(AppBarLayout appBarLayout, int i) {
            int m22992b;
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f18203w = i;
            C1110e0 c1110e0 = collapsingToolbarLayout.f18204x;
            int m22834h = c1110e0 != null ? c1110e0.m22834h() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                C4741c c4741c = (C4741c) childAt.getLayoutParams();
                C4747d m11363i = CollapsingToolbarLayout.m11363i(childAt);
                int i3 = c4741c.f18207a;
                if (i3 == 1) {
                    m22992b = C1044a.m22992b(-i, 0, CollapsingToolbarLayout.this.m11365g(childAt));
                } else if (i3 == 2) {
                    m22992b = Math.round((-i) * c4741c.f18208b);
                }
                m11363i.m11322f(m22992b);
            }
            CollapsingToolbarLayout.this.m11355q();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.f18196p != null && m22834h > 0) {
                C1158w.m22594d0(collapsingToolbarLayout2);
            }
            CollapsingToolbarLayout.this.f18192l.m10344d0(Math.abs(i) / ((CollapsingToolbarLayout.this.getHeight() - C1158w.m22642C(CollapsingToolbarLayout.this)) - m22834h));
        }
    }

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10934l);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18181a;
        this.f18182b = true;
        this.f18191k = new Rect();
        this.f18201u = -1;
        Context context2 = getContext();
        C4922a c4922a = new C4922a(this);
        this.f18192l = c4922a;
        c4922a.m10332j0(C2584a.f11762e);
        TypedArray m10214h = C4956n.m10214h(context2, attributeSet, C2583l.f11384R1, i, i2, new int[0]);
        c4922a.m10352Z(m10214h.getInt(C2583l.f11424V1, 8388691));
        c4922a.m10360R(m10214h.getInt(C2583l.f11394S1, 8388627));
        int dimensionPixelSize = m10214h.getDimensionPixelSize(C2583l.f11434W1, 0);
        this.f18190j = dimensionPixelSize;
        this.f18189i = dimensionPixelSize;
        this.f18188h = dimensionPixelSize;
        this.f18187g = dimensionPixelSize;
        int i3 = C2583l.f11464Z1;
        if (m10214h.hasValue(i3)) {
            this.f18187g = m10214h.getDimensionPixelSize(i3, 0);
        }
        int i4 = C2583l.f11454Y1;
        if (m10214h.hasValue(i4)) {
            this.f18189i = m10214h.getDimensionPixelSize(i4, 0);
        }
        int i5 = C2583l.f11475a2;
        if (m10214h.hasValue(i5)) {
            this.f18188h = m10214h.getDimensionPixelSize(i5, 0);
        }
        int i6 = C2583l.f11444X1;
        if (m10214h.hasValue(i6)) {
            this.f18190j = m10214h.getDimensionPixelSize(i6, 0);
        }
        this.f18193m = m10214h.getBoolean(C2583l.f11552h2, true);
        setTitle(m10214h.getText(C2583l.f11541g2));
        c4922a.m10355W(C2582k.f11183c);
        c4922a.m10363O(C0879i.f4394b);
        int i7 = C2583l.f11486b2;
        if (m10214h.hasValue(i7)) {
            c4922a.m10355W(m10214h.getResourceId(i7, 0));
        }
        int i8 = C2583l.f11404T1;
        if (m10214h.hasValue(i8)) {
            c4922a.m10363O(m10214h.getResourceId(i8, 0));
        }
        this.f18201u = m10214h.getDimensionPixelSize(C2583l.f11519e2, -1);
        int i9 = C2583l.f11497c2;
        if (m10214h.hasValue(i9)) {
            c4922a.m10340f0(m10214h.getInt(i9, 1));
        }
        this.f18200t = m10214h.getInt(C2583l.f11508d2, 600);
        setContentScrim(m10214h.getDrawable(C2583l.f11414U1));
        setStatusBarScrim(m10214h.getDrawable(C2583l.f11530f2));
        this.f18183c = m10214h.getResourceId(C2583l.f11563i2, -1);
        m10214h.recycle();
        setWillNotDraw(false);
        C1158w.m22643B0(this, new C4739a());
    }

    /* renamed from: a */
    private void m11371a(int i) {
        m11370b();
        ValueAnimator valueAnimator = this.f18199s;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.f18199s = valueAnimator2;
            valueAnimator2.setDuration(this.f18200t);
            this.f18199s.setInterpolator(i > this.f18197q ? C2584a.f11760c : C2584a.f11761d);
            this.f18199s.addUpdateListener(new C4740b());
        } else if (valueAnimator.isRunning()) {
            this.f18199s.cancel();
        }
        this.f18199s.setIntValues(this.f18197q, i);
        this.f18199s.start();
    }

    /* renamed from: b */
    private void m11370b() {
        if (!this.f18182b) {
            return;
        }
        ViewGroup viewGroup = null;
        this.f18184d = null;
        this.f18185e = null;
        int i = this.f18183c;
        if (i != -1) {
            ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
            this.f18184d = viewGroup2;
            if (viewGroup2 != null) {
                this.f18185e = m11369c(viewGroup2);
            }
        }
        if (this.f18184d == null) {
            int childCount = getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i2);
                if (m11362j(childAt)) {
                    viewGroup = (ViewGroup) childAt;
                    break;
                }
                i2++;
            }
            this.f18184d = viewGroup;
        }
        m11356p();
        this.f18182b = false;
    }

    /* renamed from: c */
    private View m11369c(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return view;
    }

    /* renamed from: f */
    private static int m11366f(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        }
        return view.getMeasuredHeight();
    }

    /* renamed from: h */
    private static CharSequence m11364h(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (Build.VERSION.SDK_INT >= 21 && (view instanceof android.widget.Toolbar)) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    /* renamed from: i */
    static C4747d m11363i(View view) {
        int i = C2577f.f11087i0;
        C4747d c4747d = (C4747d) view.getTag(i);
        if (c4747d == null) {
            C4747d c4747d2 = new C4747d(view);
            view.setTag(i, c4747d2);
            return c4747d2;
        }
        return c4747d;
    }

    /* renamed from: j */
    private static boolean m11362j(View view) {
        return (view instanceof Toolbar) || (Build.VERSION.SDK_INT >= 21 && (view instanceof android.widget.Toolbar));
    }

    /* renamed from: k */
    private boolean m11361k(View view) {
        View view2 = this.f18185e;
        if (view2 == null || view2 == this) {
            if (view == this.f18184d) {
                return true;
            }
        } else if (view == view2) {
            return true;
        }
        return false;
    }

    /* renamed from: n */
    private void m11358n(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.f18185e;
        if (view == null) {
            view = this.f18184d;
        }
        int m11365g = m11365g(view);
        C4926c.m10311a(this, this.f18186f, this.f18191k);
        ViewGroup viewGroup = this.f18184d;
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
        C4922a c4922a = this.f18192l;
        Rect rect = this.f18191k;
        int i5 = rect.left + (z ? i2 : i4);
        int i6 = rect.top + m11365g + i3;
        int i7 = rect.right;
        if (!z) {
            i4 = i2;
        }
        c4922a.m10365M(i5, i6, i7 - i4, (rect.bottom + m11365g) - i);
    }

    /* renamed from: o */
    private void m11357o() {
        setContentDescription(getTitle());
    }

    /* renamed from: p */
    private void m11356p() {
        View view;
        if (!this.f18193m && (view = this.f18186f) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f18186f);
            }
        }
        if (!this.f18193m || this.f18184d == null) {
            return;
        }
        if (this.f18186f == null) {
            this.f18186f = new View(getContext());
        }
        if (this.f18186f.getParent() != null) {
            return;
        }
        this.f18184d.addView(this.f18186f, -1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4741c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: d */
    public C4741c mo27665generateDefaultLayoutParams() {
        return new C4741c(-1, -1);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m11370b();
        if (this.f18184d == null && (drawable = this.f18195o) != null && this.f18197q > 0) {
            drawable.mutate().setAlpha(this.f18197q);
            this.f18195o.draw(canvas);
        }
        if (this.f18193m && this.f18194n) {
            this.f18192l.m10333j(canvas);
        }
        if (this.f18196p == null || this.f18197q <= 0) {
            return;
        }
        C1110e0 c1110e0 = this.f18204x;
        int m22834h = c1110e0 != null ? c1110e0.m22834h() : 0;
        if (m22834h <= 0) {
            return;
        }
        this.f18196p.setBounds(0, -this.f18203w, getWidth(), m22834h - this.f18203w);
        this.f18196p.mutate().setAlpha(this.f18197q);
        this.f18196p.draw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.f18195o == null || this.f18197q <= 0 || !m11361k(view)) {
            z = false;
        } else {
            this.f18195o.mutate().setAlpha(this.f18197q);
            this.f18195o.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f18196p;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f18195o;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        C4922a c4922a = this.f18192l;
        if (c4922a != null) {
            z |= c4922a.m10336h0(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: e */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C4741c(layoutParams);
    }

    /* renamed from: g */
    final int m11365g(View view) {
        return ((getHeight() - m11363i(view).m11326b()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((C4741c) view.getLayoutParams())).bottomMargin;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C4741c(getContext(), attributeSet);
    }

    public int getCollapsedTitleGravity() {
        return this.f18192l.m10325o();
    }

    public Typeface getCollapsedTitleTypeface() {
        return this.f18192l.m10321s();
    }

    public Drawable getContentScrim() {
        return this.f18195o;
    }

    public int getExpandedTitleGravity() {
        return this.f18192l.m10317w();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f18190j;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f18189i;
    }

    public int getExpandedTitleMarginStart() {
        return this.f18187g;
    }

    public int getExpandedTitleMarginTop() {
        return this.f18188h;
    }

    public Typeface getExpandedTitleTypeface() {
        return this.f18192l.m10315y();
    }

    public int getMaxLines() {
        return this.f18192l.m10377A();
    }

    int getScrimAlpha() {
        return this.f18197q;
    }

    public long getScrimAnimationDuration() {
        return this.f18200t;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.f18201u;
        if (i >= 0) {
            return i;
        }
        C1110e0 c1110e0 = this.f18204x;
        int m22834h = c1110e0 != null ? c1110e0.m22834h() : 0;
        int m22642C = C1158w.m22642C(this);
        return m22642C > 0 ? Math.min((m22642C * 2) + m22834h, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f18196p;
    }

    public CharSequence getTitle() {
        if (this.f18193m) {
            return this.f18192l.m10376B();
        }
        return null;
    }

    /* renamed from: l */
    C1110e0 m11360l(C1110e0 c1110e0) {
        C1110e0 c1110e02 = C1158w.m22553y(this) ? c1110e0 : null;
        if (!C1084c.m22901a(this.f18204x, c1110e02)) {
            this.f18204x = c1110e02;
            requestLayout();
        }
        return c1110e0.m22839c();
    }

    /* renamed from: m */
    public void m11359m(boolean z, boolean z2) {
        if (this.f18198r != z) {
            int i = 255;
            if (z2) {
                if (!z) {
                    i = 0;
                }
                m11371a(i);
            } else {
                if (!z) {
                    i = 0;
                }
                setScrimAlpha(i);
            }
            this.f18198r = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            C1158w.m22556w0(this, C1158w.m22553y((View) parent));
            if (this.f18202v == null) {
                this.f18202v = new C4742d();
            }
            ((AppBarLayout) parent).m11437b(this.f18202v);
            C1158w.m22580k0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.AbstractC4738e abstractC4738e = this.f18202v;
        if (abstractC4738e != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).m11422p(abstractC4738e);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        C1110e0 c1110e0 = this.f18204x;
        if (c1110e0 != null) {
            int m22834h = c1110e0.m22834h();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!C1158w.m22553y(childAt) && childAt.getTop() < m22834h) {
                    C1158w.m22603Y(childAt, m22834h);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            m11363i(getChildAt(i6)).m11324d();
        }
        if (this.f18193m && (view = this.f18186f) != null) {
            boolean z2 = true;
            boolean z3 = C1158w.m22612R(view) && this.f18186f.getVisibility() == 0;
            this.f18194n = z3;
            if (z3) {
                if (C1158w.m22644B(this) != 1) {
                    z2 = false;
                }
                m11358n(z2);
                this.f18192l.m10357U(z2 ? this.f18189i : this.f18187g, this.f18191k.top + this.f18188h, (i3 - i) - (z2 ? this.f18187g : this.f18189i), (i4 - i2) - this.f18190j);
                this.f18192l.m10367K();
            }
        }
        if (this.f18184d != null && this.f18193m && TextUtils.isEmpty(this.f18192l.m10376B())) {
            setTitle(m11364h(this.f18184d));
        }
        m11355q();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            m11363i(getChildAt(i7)).m11327a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        m11370b();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        C1110e0 c1110e0 = this.f18204x;
        int m22834h = c1110e0 != null ? c1110e0.m22834h() : 0;
        if (mode == 0 && m22834h > 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + m22834h, 1073741824));
        }
        ViewGroup viewGroup = this.f18184d;
        if (viewGroup != null) {
            View view = this.f18185e;
            setMinimumHeight((view == null || view == this) ? m11366f(viewGroup) : m11366f(view));
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.f18195o;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
        }
    }

    /* renamed from: q */
    final void m11355q() {
        if (this.f18195o == null && this.f18196p == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f18203w < getScrimVisibleHeightTrigger());
    }

    public void setCollapsedTitleGravity(int i) {
        this.f18192l.m10360R(i);
    }

    /* renamed from: setCollapsedTitleTextAppearance */
    public void m11354x12d65794(int i) {
        this.f18192l.m10363O(i);
    }

    public void setCollapsedTitleTextColor(int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.f18192l.m10361Q(colorStateList);
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.f18192l.m10359S(typeface);
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f18195o;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f18195o = drawable3;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getWidth(), getHeight());
                this.f18195o.setCallback(this);
                this.f18195o.setAlpha(this.f18197q);
            }
            C1158w.m22594d0(this);
        }
    }

    public void setContentScrimColor(int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(int i) {
        setContentScrim(C0464b.m25680d(getContext(), i));
    }

    public void setExpandedTitleColor(int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        this.f18192l.m10352Z(i);
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.f18190j = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.f18189i = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.f18187g = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.f18188h = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i) {
        this.f18192l.m10355W(i);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        this.f18192l.m10353Y(colorStateList);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.f18192l.m10348b0(typeface);
    }

    public void setMaxLines(int i) {
        this.f18192l.m10340f0(i);
    }

    void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.f18197q) {
            if (this.f18195o != null && (viewGroup = this.f18184d) != null) {
                C1158w.m22594d0(viewGroup);
            }
            this.f18197q = i;
            C1158w.m22594d0(this);
        }
    }

    public void setScrimAnimationDuration(long j) {
        this.f18200t = j;
    }

    public void setScrimVisibleHeightTrigger(int i) {
        if (this.f18201u != i) {
            this.f18201u = i;
            m11355q();
        }
    }

    public void setScrimsShown(boolean z) {
        m11359m(z, C1158w.m22610S(this) && !isInEditMode());
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f18196p;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f18196p = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f18196p.setState(getDrawableState());
                }
                C0485a.m25577m(this.f18196p, C1158w.m22644B(this));
                this.f18196p.setVisible(getVisibility() == 0, false);
                this.f18196p.setCallback(this);
                this.f18196p.setAlpha(this.f18197q);
            }
            C1158w.m22594d0(this);
        }
    }

    public void setStatusBarScrimColor(int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(int i) {
        setStatusBarScrim(C0464b.m25680d(getContext(), i));
    }

    public void setTitle(CharSequence charSequence) {
        this.f18192l.m10334i0(charSequence);
        m11357o();
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.f18193m) {
            this.f18193m = z;
            m11357o();
            m11356p();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f18196p;
        if (drawable != null && drawable.isVisible() != z) {
            this.f18196p.setVisible(z, false);
        }
        Drawable drawable2 = this.f18195o;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.f18195o.setVisible(z, false);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f18195o || drawable == this.f18196p;
    }
}
