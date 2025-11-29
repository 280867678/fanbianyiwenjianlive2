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
import com.google.android.material.internal.C4849a;
import com.google.android.material.internal.C4853c;
import com.google.android.material.internal.C4883n;
import com.google.android.material.theme.p325a.C5035a;
import p006b.p007a.C0871i;
import p006b.p028g.p032f.C1036a;
import p006b.p028g.p037k.C1076c;
import p006b.p028g.p038l.AbstractC1144q;
import p006b.p028g.p038l.C1102e0;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2553f;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p168m.C2560a;

/* loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* renamed from: a */
    private static final int f18008a = C2558k.f11163k;

    /* renamed from: b */
    private boolean f18009b;

    /* renamed from: c */
    private int f18010c;

    /* renamed from: d */
    private ViewGroup f18011d;

    /* renamed from: e */
    private View f18012e;

    /* renamed from: f */
    private View f18013f;

    /* renamed from: g */
    private int f18014g;

    /* renamed from: h */
    private int f18015h;

    /* renamed from: i */
    private int f18016i;

    /* renamed from: j */
    private int f18017j;

    /* renamed from: k */
    private final Rect f18018k;

    /* renamed from: l */
    final C4849a f18019l;

    /* renamed from: m */
    private boolean f18020m;

    /* renamed from: n */
    private boolean f18021n;

    /* renamed from: o */
    private Drawable f18022o;

    /* renamed from: p */
    Drawable f18023p;

    /* renamed from: q */
    private int f18024q;

    /* renamed from: r */
    private boolean f18025r;

    /* renamed from: s */
    private ValueAnimator f18026s;

    /* renamed from: t */
    private long f18027t;

    /* renamed from: u */
    private int f18028u;

    /* renamed from: v */
    private AppBarLayout.AbstractC4665e f18029v;

    /* renamed from: w */
    int f18030w;

    /* renamed from: x */
    C1102e0 f18031x;

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$a */
    /* loaded from: classes.dex */
    class C4666a implements AbstractC1144q {
        C4666a() {
        }

        @Override // p006b.p028g.p038l.AbstractC1144q
        /* renamed from: a */
        public C1102e0 mo8993a(View view, C1102e0 c1102e0) {
            return CollapsingToolbarLayout.this.m10450l(c1102e0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$b */
    /* loaded from: classes.dex */
    public class C4667b implements ValueAnimator.AnimatorUpdateListener {
        C4667b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$c */
    /* loaded from: classes.dex */
    public static class C4668c extends FrameLayout.LayoutParams {

        /* renamed from: a */
        int f18034a;

        /* renamed from: b */
        float f18035b;

        public C4668c(int i, int i2) {
            super(i, i2);
            this.f18034a = 0;
            this.f18035b = 0.5f;
        }

        public C4668c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f18034a = 0;
            this.f18035b = 0.5f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2559l.f11546j2);
            this.f18034a = obtainStyledAttributes.getInt(C2559l.f11557k2, 0);
            m10443a(obtainStyledAttributes.getFloat(C2559l.f11568l2, 0.5f));
            obtainStyledAttributes.recycle();
        }

        public C4668c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f18034a = 0;
            this.f18035b = 0.5f;
        }

        /* renamed from: a */
        public void m10443a(float f) {
            this.f18035b = f;
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$d */
    /* loaded from: classes.dex */
    private class C4669d implements AppBarLayout.AbstractC4665e {
        C4669d() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4663c
        /* renamed from: a */
        public void mo5087a(AppBarLayout appBarLayout, int i) {
            int m21947b;
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f18030w = i;
            C1102e0 c1102e0 = collapsingToolbarLayout.f18031x;
            int m21789h = c1102e0 != null ? c1102e0.m21789h() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                C4668c c4668c = (C4668c) childAt.getLayoutParams();
                C4674d m10453i = CollapsingToolbarLayout.m10453i(childAt);
                int i3 = c4668c.f18034a;
                if (i3 == 1) {
                    m21947b = C1036a.m21947b(-i, 0, CollapsingToolbarLayout.this.m10455g(childAt));
                } else if (i3 == 2) {
                    m21947b = Math.round((-i) * c4668c.f18035b);
                }
                m10453i.m10412f(m21947b);
            }
            CollapsingToolbarLayout.this.m10445q();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.f18023p != null && m21789h > 0) {
                C1150w.m21549d0(collapsingToolbarLayout2);
            }
            CollapsingToolbarLayout.this.f18019l.m9434d0(Math.abs(i) / ((CollapsingToolbarLayout.this.getHeight() - C1150w.m21597C(CollapsingToolbarLayout.this)) - m21789h));
        }
    }

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10906l);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18008a;
        this.f18009b = true;
        this.f18018k = new Rect();
        this.f18028u = -1;
        Context context2 = getContext();
        C4849a c4849a = new C4849a(this);
        this.f18019l = c4849a;
        c4849a.m9422j0(C2560a.f11734e);
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, C2559l.f11356R1, i, i2, new int[0]);
        c4849a.m9442Z(m9304h.getInt(C2559l.f11396V1, 8388691));
        c4849a.m9450R(m9304h.getInt(C2559l.f11366S1, 8388627));
        int dimensionPixelSize = m9304h.getDimensionPixelSize(C2559l.f11406W1, 0);
        this.f18017j = dimensionPixelSize;
        this.f18016i = dimensionPixelSize;
        this.f18015h = dimensionPixelSize;
        this.f18014g = dimensionPixelSize;
        int i3 = C2559l.f11436Z1;
        if (m9304h.hasValue(i3)) {
            this.f18014g = m9304h.getDimensionPixelSize(i3, 0);
        }
        int i4 = C2559l.f11426Y1;
        if (m9304h.hasValue(i4)) {
            this.f18016i = m9304h.getDimensionPixelSize(i4, 0);
        }
        int i5 = C2559l.f11447a2;
        if (m9304h.hasValue(i5)) {
            this.f18015h = m9304h.getDimensionPixelSize(i5, 0);
        }
        int i6 = C2559l.f11416X1;
        if (m9304h.hasValue(i6)) {
            this.f18017j = m9304h.getDimensionPixelSize(i6, 0);
        }
        this.f18020m = m9304h.getBoolean(C2559l.f11524h2, true);
        setTitle(m9304h.getText(C2559l.f11513g2));
        c4849a.m9445W(C2558k.f11155c);
        c4849a.m9453O(C0871i.f4409b);
        int i7 = C2559l.f11458b2;
        if (m9304h.hasValue(i7)) {
            c4849a.m9445W(m9304h.getResourceId(i7, 0));
        }
        int i8 = C2559l.f11376T1;
        if (m9304h.hasValue(i8)) {
            c4849a.m9453O(m9304h.getResourceId(i8, 0));
        }
        this.f18028u = m9304h.getDimensionPixelSize(C2559l.f11491e2, -1);
        int i9 = C2559l.f11469c2;
        if (m9304h.hasValue(i9)) {
            c4849a.m9430f0(m9304h.getInt(i9, 1));
        }
        this.f18027t = m9304h.getInt(C2559l.f11480d2, 600);
        setContentScrim(m9304h.getDrawable(C2559l.f11386U1));
        setStatusBarScrim(m9304h.getDrawable(C2559l.f11502f2));
        this.f18010c = m9304h.getResourceId(C2559l.f11535i2, -1);
        m9304h.recycle();
        setWillNotDraw(false);
        C1150w.m21598B0(this, new C4666a());
    }

    /* renamed from: a */
    private void m10461a(int i) {
        m10460b();
        ValueAnimator valueAnimator = this.f18026s;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.f18026s = valueAnimator2;
            valueAnimator2.setDuration(this.f18027t);
            this.f18026s.setInterpolator(i > this.f18024q ? C2560a.f11732c : C2560a.f11733d);
            this.f18026s.addUpdateListener(new C4667b());
        } else if (valueAnimator.isRunning()) {
            this.f18026s.cancel();
        }
        this.f18026s.setIntValues(this.f18024q, i);
        this.f18026s.start();
    }

    /* renamed from: b */
    private void m10460b() {
        if (!this.f18009b) {
            return;
        }
        ViewGroup viewGroup = null;
        this.f18011d = null;
        this.f18012e = null;
        int i = this.f18010c;
        if (i != -1) {
            ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
            this.f18011d = viewGroup2;
            if (viewGroup2 != null) {
                this.f18012e = m10459c(viewGroup2);
            }
        }
        if (this.f18011d == null) {
            int childCount = getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i2);
                if (m10452j(childAt)) {
                    viewGroup = (ViewGroup) childAt;
                    break;
                }
                i2++;
            }
            this.f18011d = viewGroup;
        }
        m10446p();
        this.f18009b = false;
    }

    /* renamed from: c */
    private View m10459c(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return view;
    }

    /* renamed from: f */
    private static int m10456f(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        }
        return view.getMeasuredHeight();
    }

    /* renamed from: h */
    private static CharSequence m10454h(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (Build.VERSION.SDK_INT >= 21 && (view instanceof android.widget.Toolbar)) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    /* renamed from: i */
    static C4674d m10453i(View view) {
        int i = C2553f.f11059i0;
        C4674d c4674d = (C4674d) view.getTag(i);
        if (c4674d == null) {
            C4674d c4674d2 = new C4674d(view);
            view.setTag(i, c4674d2);
            return c4674d2;
        }
        return c4674d;
    }

    /* renamed from: j */
    private static boolean m10452j(View view) {
        return (view instanceof Toolbar) || (Build.VERSION.SDK_INT >= 21 && (view instanceof android.widget.Toolbar));
    }

    /* renamed from: k */
    private boolean m10451k(View view) {
        View view2 = this.f18012e;
        if (view2 == null || view2 == this) {
            if (view == this.f18011d) {
                return true;
            }
        } else if (view == view2) {
            return true;
        }
        return false;
    }

    /* renamed from: n */
    private void m10448n(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.f18012e;
        if (view == null) {
            view = this.f18011d;
        }
        int m10455g = m10455g(view);
        C4853c.m9401a(this, this.f18013f, this.f18018k);
        ViewGroup viewGroup = this.f18011d;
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
        C4849a c4849a = this.f18019l;
        Rect rect = this.f18018k;
        int i5 = rect.left + (z ? i2 : i4);
        int i6 = rect.top + m10455g + i3;
        int i7 = rect.right;
        if (!z) {
            i4 = i2;
        }
        c4849a.m9455M(i5, i6, i7 - i4, (rect.bottom + m10455g) - i);
    }

    /* renamed from: o */
    private void m10447o() {
        setContentDescription(getTitle());
    }

    /* renamed from: p */
    private void m10446p() {
        View view;
        if (!this.f18020m && (view = this.f18013f) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f18013f);
            }
        }
        if (!this.f18020m || this.f18011d == null) {
            return;
        }
        if (this.f18013f == null) {
            this.f18013f = new View(getContext());
        }
        if (this.f18013f.getParent() != null) {
            return;
        }
        this.f18011d.addView(this.f18013f, -1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4668c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: d */
    public C4668c mo26630generateDefaultLayoutParams() {
        return new C4668c(-1, -1);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m10460b();
        if (this.f18011d == null && (drawable = this.f18022o) != null && this.f18024q > 0) {
            drawable.mutate().setAlpha(this.f18024q);
            this.f18022o.draw(canvas);
        }
        if (this.f18020m && this.f18021n) {
            this.f18019l.m9423j(canvas);
        }
        if (this.f18023p == null || this.f18024q <= 0) {
            return;
        }
        C1102e0 c1102e0 = this.f18031x;
        int m21789h = c1102e0 != null ? c1102e0.m21789h() : 0;
        if (m21789h <= 0) {
            return;
        }
        this.f18023p.setBounds(0, -this.f18030w, getWidth(), m21789h - this.f18030w);
        this.f18023p.mutate().setAlpha(this.f18024q);
        this.f18023p.draw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.f18022o == null || this.f18024q <= 0 || !m10451k(view)) {
            z = false;
        } else {
            this.f18022o.mutate().setAlpha(this.f18024q);
            this.f18022o.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f18023p;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f18022o;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        C4849a c4849a = this.f18019l;
        if (c4849a != null) {
            z |= c4849a.m9426h0(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: e */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C4668c(layoutParams);
    }

    /* renamed from: g */
    final int m10455g(View view) {
        return ((getHeight() - m10453i(view).m10416b()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((C4668c) view.getLayoutParams())).bottomMargin;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C4668c(getContext(), attributeSet);
    }

    public int getCollapsedTitleGravity() {
        return this.f18019l.m9415o();
    }

    public Typeface getCollapsedTitleTypeface() {
        return this.f18019l.m9411s();
    }

    public Drawable getContentScrim() {
        return this.f18022o;
    }

    public int getExpandedTitleGravity() {
        return this.f18019l.m9407w();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f18017j;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f18016i;
    }

    public int getExpandedTitleMarginStart() {
        return this.f18014g;
    }

    public int getExpandedTitleMarginTop() {
        return this.f18015h;
    }

    public Typeface getExpandedTitleTypeface() {
        return this.f18019l.m9405y();
    }

    public int getMaxLines() {
        return this.f18019l.m9467A();
    }

    int getScrimAlpha() {
        return this.f18024q;
    }

    public long getScrimAnimationDuration() {
        return this.f18027t;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.f18028u;
        if (i >= 0) {
            return i;
        }
        C1102e0 c1102e0 = this.f18031x;
        int m21789h = c1102e0 != null ? c1102e0.m21789h() : 0;
        int m21597C = C1150w.m21597C(this);
        return m21597C > 0 ? Math.min((m21597C * 2) + m21789h, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f18023p;
    }

    public CharSequence getTitle() {
        if (this.f18020m) {
            return this.f18019l.m9466B();
        }
        return null;
    }

    /* renamed from: l */
    C1102e0 m10450l(C1102e0 c1102e0) {
        C1102e0 c1102e02 = C1150w.m21508y(this) ? c1102e0 : null;
        if (!C1076c.m21856a(this.f18031x, c1102e02)) {
            this.f18031x = c1102e02;
            requestLayout();
        }
        return c1102e0.m21794c();
    }

    /* renamed from: m */
    public void m10449m(boolean z, boolean z2) {
        if (this.f18025r != z) {
            int i = 255;
            if (z2) {
                if (!z) {
                    i = 0;
                }
                m10461a(i);
            } else {
                if (!z) {
                    i = 0;
                }
                setScrimAlpha(i);
            }
            this.f18025r = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            C1150w.m21511w0(this, C1150w.m21508y((View) parent));
            if (this.f18029v == null) {
                this.f18029v = new C4669d();
            }
            ((AppBarLayout) parent).m10527b(this.f18029v);
            C1150w.m21535k0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.AbstractC4665e abstractC4665e = this.f18029v;
        if (abstractC4665e != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).m10512p(abstractC4665e);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        C1102e0 c1102e0 = this.f18031x;
        if (c1102e0 != null) {
            int m21789h = c1102e0.m21789h();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!C1150w.m21508y(childAt) && childAt.getTop() < m21789h) {
                    C1150w.m21558Y(childAt, m21789h);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            m10453i(getChildAt(i6)).m10414d();
        }
        if (this.f18020m && (view = this.f18013f) != null) {
            boolean z2 = true;
            boolean z3 = C1150w.m21567R(view) && this.f18013f.getVisibility() == 0;
            this.f18021n = z3;
            if (z3) {
                if (C1150w.m21599B(this) != 1) {
                    z2 = false;
                }
                m10448n(z2);
                this.f18019l.m9447U(z2 ? this.f18016i : this.f18014g, this.f18018k.top + this.f18015h, (i3 - i) - (z2 ? this.f18014g : this.f18016i), (i4 - i2) - this.f18017j);
                this.f18019l.m9457K();
            }
        }
        if (this.f18011d != null && this.f18020m && TextUtils.isEmpty(this.f18019l.m9466B())) {
            setTitle(m10454h(this.f18011d));
        }
        m10445q();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            m10453i(getChildAt(i7)).m10417a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        m10460b();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        C1102e0 c1102e0 = this.f18031x;
        int m21789h = c1102e0 != null ? c1102e0.m21789h() : 0;
        if (mode == 0 && m21789h > 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + m21789h, 1073741824));
        }
        ViewGroup viewGroup = this.f18011d;
        if (viewGroup != null) {
            View view = this.f18012e;
            setMinimumHeight((view == null || view == this) ? m10456f(viewGroup) : m10456f(view));
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.f18022o;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
        }
    }

    /* renamed from: q */
    final void m10445q() {
        if (this.f18022o == null && this.f18023p == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f18030w < getScrimVisibleHeightTrigger());
    }

    public void setCollapsedTitleGravity(int i) {
        this.f18019l.m9450R(i);
    }

    /* renamed from: setCollapsedTitleTextAppearance */
    public void m10444x12d65794(int i) {
        this.f18019l.m9453O(i);
    }

    public void setCollapsedTitleTextColor(int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.f18019l.m9451Q(colorStateList);
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.f18019l.m9449S(typeface);
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f18022o;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f18022o = drawable3;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getWidth(), getHeight());
                this.f18022o.setCallback(this);
                this.f18022o.setAlpha(this.f18024q);
            }
            C1150w.m21549d0(this);
        }
    }

    public void setContentScrimColor(int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(int i) {
        setContentScrim(C0464b.m24645d(getContext(), i));
    }

    public void setExpandedTitleColor(int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        this.f18019l.m9442Z(i);
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.f18017j = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.f18016i = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.f18014g = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.f18015h = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i) {
        this.f18019l.m9445W(i);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        this.f18019l.m9443Y(colorStateList);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.f18019l.m9438b0(typeface);
    }

    public void setMaxLines(int i) {
        this.f18019l.m9430f0(i);
    }

    void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.f18024q) {
            if (this.f18022o != null && (viewGroup = this.f18011d) != null) {
                C1150w.m21549d0(viewGroup);
            }
            this.f18024q = i;
            C1150w.m21549d0(this);
        }
    }

    public void setScrimAnimationDuration(long j) {
        this.f18027t = j;
    }

    public void setScrimVisibleHeightTrigger(int i) {
        if (this.f18028u != i) {
            this.f18028u = i;
            m10445q();
        }
    }

    public void setScrimsShown(boolean z) {
        m10449m(z, C1150w.m21565S(this) && !isInEditMode());
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f18023p;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f18023p = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f18023p.setState(getDrawableState());
                }
                C0485a.m24542m(this.f18023p, C1150w.m21599B(this));
                this.f18023p.setVisible(getVisibility() == 0, false);
                this.f18023p.setCallback(this);
                this.f18023p.setAlpha(this.f18024q);
            }
            C1150w.m21549d0(this);
        }
    }

    public void setStatusBarScrimColor(int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(int i) {
        setStatusBarScrim(C0464b.m24645d(getContext(), i));
    }

    public void setTitle(CharSequence charSequence) {
        this.f18019l.m9424i0(charSequence);
        m10447o();
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.f18020m) {
            this.f18020m = z;
            m10447o();
            m10446p();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f18023p;
        if (drawable != null && drawable.isVisible() != z) {
            this.f18023p.setVisible(z, false);
        }
        Drawable drawable2 = this.f18022o;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.f18022o.setVisible(z, false);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f18022o || drawable == this.f18023p;
    }
}
