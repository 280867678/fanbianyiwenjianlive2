package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;

import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p179f0.ContextCompat;
import tencent.p249h8.ElevationOverlayProvider;
import tencent.p342k8.CollapsingTextHelper;
import tencent.p342k8.DescendantOffsetUtils;
import tencent.p342k8.ThemeEnforcement;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;
import tencent.p583s1.outline;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimationUtils;
import tencent.p713w7.ViewOffsetHelper;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* renamed from: A */
    public boolean f1965A;

    /* renamed from: B */
    public int f1966B;

    /* renamed from: C */
    public boolean f1967C;

    /* renamed from: a */
    public boolean f1968a;

    /* renamed from: b */
    public int f1969b;

    /* renamed from: c */
    public ViewGroup f1970c;

    /* renamed from: d */
    public View f1971d;

    /* renamed from: e */
    public View f1972e;

    /* renamed from: f */
    public int f1973f;

    /* renamed from: g */
    public int f1974g;

    /* renamed from: h */
    public int f1975h;

    /* renamed from: i */
    public int f1976i;

    /* renamed from: j */
    public final Rect f1977j;

    /* renamed from: k */
    public final CollapsingTextHelper f1978k;

    /* renamed from: l */
    public final ElevationOverlayProvider f1979l;

    /* renamed from: m */
    public boolean f1980m;

    /* renamed from: n */
    public boolean f1981n;

    /* renamed from: o */
    public Drawable f1982o;

    /* renamed from: p */
    public Drawable f1983p;

    /* renamed from: q */
    public int f1984q;

    /* renamed from: r */
    public boolean f1985r;

    /* renamed from: s */
    public ValueAnimator f1986s;

    /* renamed from: t */
    public long f1987t;

    /* renamed from: u */
    public int f1988u;

    /* renamed from: v */
    public AppBarLayout.AbstractC0343d f1989v;

    /* renamed from: w */
    public int f1990w;

    /* renamed from: x */
    public int f1991x;

    /* renamed from: y */
    public WindowInsetsCompat f1992y;

    /* renamed from: z */
    public int f1993z;

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$a */
    /* loaded from: classes.dex */
    public class C0344a implements OnApplyWindowInsetsListener {
        public C0344a() {
        }

        @Override // tencent.p458o0.OnApplyWindowInsetsListener
        /* renamed from: a */
        public WindowInsetsCompat mo6541a(View view, WindowInsetsCompat b0Var) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            Objects.requireNonNull(collapsingToolbarLayout);
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            WindowInsetsCompat b0Var2 = collapsingToolbarLayout.getFitsSystemWindows() ? b0Var : null;
            if (!Objects.equals(collapsingToolbarLayout.f1992y, b0Var2)) {
                collapsingToolbarLayout.f1992y = b0Var2;
                collapsingToolbarLayout.requestLayout();
            }
            return b0Var.m6592a();
        }
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$c */
    /* loaded from: classes.dex */
    public class C0346c implements AppBarLayout.AbstractC0343d {
        public C0346c() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC0341b
        /* renamed from: a */
        public void mo3445a(AppBarLayout appBarLayout, int i) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f1990w = i;
            WindowInsetsCompat b0Var = collapsingToolbarLayout.f1992y;
            int e = b0Var != null ? b0Var.m6588e() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                C0345b bVar = (C0345b) childAt.getLayoutParams();
                ViewOffsetHelper d = CollapsingToolbarLayout.m11876d(childAt);
                int i3 = bVar.f1994a;
                if (i3 == 1) {
                    d.m1830b(AppOpsManagerCompat.m9000h(-i, 0, CollapsingToolbarLayout.this.m11877c(childAt)));
                } else if (i3 == 2) {
                    d.m1830b(Math.round((-i) * bVar.f1995b));
                }
            }
            CollapsingToolbarLayout.this.m11872h();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.f1983p != null && e > 0) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                collapsingToolbarLayout2.postInvalidateOnAnimation();
            }
            int height = CollapsingToolbarLayout.this.getHeight();
            CollapsingToolbarLayout collapsingToolbarLayout3 = CollapsingToolbarLayout.this;
            AtomicInteger atomicInteger2 = ViewCompat.f15283a;
            int minimumHeight = (height - collapsingToolbarLayout3.getMinimumHeight()) - e;
            int scrimVisibleHeightTrigger = height - CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger();
            CollapsingTextHelper aVar = CollapsingToolbarLayout.this.f1978k;
            float f = minimumHeight;
            float min = Math.min(1.0f, scrimVisibleHeightTrigger / f);
            aVar.f12653e = min;
            aVar.f12655f = outline.m3639a(1.0f, min, 0.5f, min);
            CollapsingToolbarLayout collapsingToolbarLayout4 = CollapsingToolbarLayout.this;
            CollapsingTextHelper aVar2 = collapsingToolbarLayout4.f1978k;
            aVar2.f12657g = collapsingToolbarLayout4.f1990w + minimumHeight;
            aVar2.m7421w(Math.abs(i) / f);
        }
    }

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public static int m11878b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: d */
    public static ViewOffsetHelper m11876d(View view) {
        ViewOffsetHelper iVar = (ViewOffsetHelper) view.getTag(R.id.view_offset_helper);
        if (iVar != null) {
            return iVar;
        }
        ViewOffsetHelper iVar2 = new ViewOffsetHelper(view);
        view.setTag(R.id.view_offset_helper, iVar2);
        return iVar2;
    }

    /* renamed from: a */
    public final void m11879a() {
        if (this.f1968a) {
            ViewGroup viewGroup = null;
            this.f1970c = null;
            this.f1971d = null;
            int i = this.f1969b;
            if (i != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
                this.f1970c = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    View view = viewGroup2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                        parent = parent.getParent();
                        view = view;
                    }
                    this.f1971d = view;
                }
            }
            if (this.f1970c == null) {
                int childCount = getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i2);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                    i2++;
                }
                this.f1970c = viewGroup;
            }
            m11873g();
            this.f1968a = false;
        }
    }

    /* renamed from: c */
    public final int m11877c(View view) {
        return ((getHeight() - m11876d(view).f23600b) - view.getHeight()) - ((FrameLayout.LayoutParams) ((C0345b) view.getLayoutParams())).bottomMargin;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0345b;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m11879a();
        if (this.f1970c == null && (drawable = this.f1982o) != null && this.f1984q > 0) {
            drawable.mutate().setAlpha(this.f1984q);
            this.f1982o.draw(canvas);
        }
        if (this.f1980m && this.f1981n) {
            if (this.f1970c != null && this.f1982o != null && this.f1984q > 0 && m11875e()) {
                CollapsingTextHelper aVar = this.f1978k;
                if (aVar.f12649c < aVar.f12655f) {
                    int save = canvas.save();
                    canvas.clipRect(this.f1982o.getBounds(), Region.Op.DIFFERENCE);
                    this.f1978k.m7437g(canvas);
                    canvas.restoreToCount(save);
                }
            }
            this.f1978k.m7437g(canvas);
        }
        if (this.f1983p != null && this.f1984q > 0) {
            WindowInsetsCompat b0Var = this.f1992y;
            int e = b0Var != null ? b0Var.m6588e() : 0;
            if (e > 0) {
                this.f1983p.setBounds(0, -this.f1990w, getWidth(), e - this.f1990w);
                this.f1983p.mutate().setAlpha(this.f1984q);
                this.f1983p.draw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0018, code lost:
        r3 = true;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean drawChild(android.graphics.Canvas r6, android.view.View r7, long r8) {
        /*
            r5 = this;
            android.graphics.drawable.Drawable r0 = r5.f1982o
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L3a
            int r3 = r5.f1984q
            if (r3 <= 0) goto L3a
            android.view.View r3 = r5.f1971d
            if (r3 == 0) goto L14
            if (r3 != r5) goto L11
            goto L14
        L11:
            if (r7 != r3) goto L1a
            goto L18
        L14:
            android.view.ViewGroup r3 = r5.f1970c
            if (r7 != r3) goto L1a
        L18:
            r3 = r1
            goto L1b
        L1a:
            r3 = r2
        L1b:
            if (r3 == 0) goto L3a
            int r3 = r5.getWidth()
            int r4 = r5.getHeight()
            r5.m11874f(r0, r7, r3, r4)
            android.graphics.drawable.Drawable r0 = r5.f1982o
            android.graphics.drawable.Drawable r0 = r0.mutate()
            int r3 = r5.f1984q
            r0.setAlpha(r3)
            android.graphics.drawable.Drawable r0 = r5.f1982o
            r0.draw(r6)
            r0 = r1
            goto L3b
        L3a:
            r0 = r2
        L3b:
            boolean r6 = super.drawChild(r6, r7, r8)
            if (r6 != 0) goto L45
            if (r0 == 0) goto L44
            goto L45
        L44:
            r1 = r2
        L45:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.CollapsingToolbarLayout.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1983p;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f1982o;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        CollapsingTextHelper aVar = this.f1978k;
        if (aVar != null) {
            z |= aVar.m7419y(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final boolean m11875e() {
        return this.f1991x == 1;
    }

    /* renamed from: f */
    public final void m11874f(Drawable drawable, View view, int i, int i2) {
        if (m11875e() && view != null && this.f1980m) {
            i2 = view.getBottom();
        }
        drawable.setBounds(0, 0, i, i2);
    }

    /* renamed from: g */
    public final void m11873g() {
        View view;
        if (!this.f1980m && (view = this.f1972e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1972e);
            }
        }
        if (this.f1980m && this.f1970c != null) {
            if (this.f1972e == null) {
                this.f1972e = new View(getContext());
            }
            if (this.f1972e.getParent() == null) {
                this.f1970c.addView(this.f1972e, -1, -1);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0345b(-1, -1);
    }

    public int getCollapsedTitleGravity() {
        return this.f1978k.f12663l;
    }

    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.f1978k.f12674w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public Drawable getContentScrim() {
        return this.f1982o;
    }

    public int getExpandedTitleGravity() {
        return this.f1978k.f12662k;
    }

    public int getExpandedTitleMarginBottom() {
        return this.f1976i;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f1975h;
    }

    public int getExpandedTitleMarginStart() {
        return this.f1973f;
    }

    public int getExpandedTitleMarginTop() {
        return this.f1974g;
    }

    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.f1978k.f12675x;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public int getHyphenationFrequency() {
        return this.f1978k.f12658g0;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.f1978k.f12643Y;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float getLineSpacingAdd() {
        return this.f1978k.f12643Y.getSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.f1978k.f12643Y.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.f1978k.f12652d0;
    }

    public int getScrimAlpha() {
        return this.f1984q;
    }

    public long getScrimAnimationDuration() {
        return this.f1987t;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.f1988u;
        if (i >= 0) {
            return i + this.f1993z + this.f1966B;
        }
        WindowInsetsCompat b0Var = this.f1992y;
        int e = b0Var != null ? b0Var.m6588e() : 0;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight > 0) {
            return Math.min((minimumHeight * 2) + e, getHeight());
        }
        return getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f1983p;
    }

    public CharSequence getTitle() {
        if (this.f1980m) {
            return this.f1978k.f12620B;
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.f1991x;
    }

    /* renamed from: h */
    public final void m11872h() {
        if (this.f1982o != null || this.f1983p != null) {
            setScrimsShown(getHeight() + this.f1990w < getScrimVisibleHeightTrigger());
        }
    }

    /* renamed from: i */
    public final void m11871i(int i, int i2, int i3, int i4, boolean z) {
        View view;
        int i5;
        int i6;
        int i7;
        if (this.f1980m && (view = this.f1972e) != null) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            int i8 = 0;
            boolean z2 = view.isAttachedToWindow() && this.f1972e.getVisibility() == 0;
            this.f1981n = z2;
            if (z2 || z) {
                boolean z3 = getLayoutDirection() == 1;
                View view2 = this.f1971d;
                if (view2 == null) {
                    view2 = this.f1970c;
                }
                int c = m11877c(view2);
                DescendantOffsetUtils.m7417a(this, this.f1972e, this.f1977j);
                ViewGroup viewGroup = this.f1970c;
                if (viewGroup instanceof Toolbar) {
                    Toolbar toolbar = (Toolbar) viewGroup;
                    i8 = toolbar.getTitleMarginStart();
                    i6 = toolbar.getTitleMarginEnd();
                    i5 = toolbar.getTitleMarginTop();
                    i7 = toolbar.getTitleMarginBottom();
                } else if (viewGroup instanceof android.widget.Toolbar) {
                    android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                    i8 = toolbar2.getTitleMarginStart();
                    i6 = toolbar2.getTitleMarginEnd();
                    i5 = toolbar2.getTitleMarginTop();
                    i7 = toolbar2.getTitleMarginBottom();
                } else {
                    i7 = 0;
                    i6 = 0;
                    i5 = 0;
                }
                CollapsingTextHelper aVar = this.f1978k;
                Rect rect = this.f1977j;
                int i9 = rect.left + (z3 ? i6 : i8);
                int i10 = rect.top + c + i5;
                int i11 = rect.right;
                if (!z3) {
                    i8 = i6;
                }
                int i12 = i11 - i8;
                int i13 = (rect.bottom + c) - i7;
                if (!CollapsingTextHelper.m7430n(aVar.f12660i, i9, i10, i12, i13)) {
                    aVar.f12660i.set(i9, i10, i12, i13);
                    aVar.f12628J = true;
                    aVar.m7432l();
                }
                CollapsingTextHelper aVar2 = this.f1978k;
                int i14 = z3 ? this.f1975h : this.f1973f;
                int i15 = this.f1977j.top + this.f1974g;
                int i16 = (i3 - i) - (z3 ? this.f1973f : this.f1975h);
                int i17 = (i4 - i2) - this.f1976i;
                if (!CollapsingTextHelper.m7430n(aVar2.f12659h, i14, i15, i16, i17)) {
                    aVar2.f12659h.set(i14, i15, i16, i17);
                    aVar2.f12628J = true;
                    aVar2.m7432l();
                }
                this.f1978k.m7431m(z);
            }
        }
    }

    /* renamed from: j */
    public final void m11870j() {
        CharSequence charSequence;
        if (this.f1970c != null && this.f1980m && TextUtils.isEmpty(this.f1978k.f12620B)) {
            ViewGroup viewGroup = this.f1970c;
            if (viewGroup instanceof Toolbar) {
                charSequence = ((Toolbar) viewGroup).getTitle();
            } else {
                charSequence = viewGroup instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup).getTitle() : null;
            }
            setTitle(charSequence);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (m11875e()) {
                appBarLayout.setLiftOnScroll(false);
            }
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            if (this.f1989v == null) {
                this.f1989v = new C0346c();
            }
            appBarLayout.m11899a(this.f1989v);
            requestApplyInsets();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        List<AppBarLayout.AbstractC0341b> list;
        ViewParent parent = getParent();
        AppBarLayout.AbstractC0343d dVar = this.f1989v;
        if (!(dVar == null || !(parent instanceof AppBarLayout) || (list = ((AppBarLayout) parent).f1944h) == null || dVar == null)) {
            list.remove(dVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        WindowInsetsCompat b0Var = this.f1992y;
        if (b0Var != null) {
            int e = b0Var.m6588e();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < e) {
                    childAt.offsetTopAndBottom(e);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            ViewOffsetHelper d = m11876d(getChildAt(i6));
            d.f23600b = d.f23599a.getTop();
            d.f23601c = d.f23599a.getLeft();
        }
        m11871i(i, i2, i3, i4, false);
        m11870j();
        m11872h();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            m11876d(getChildAt(i7)).m1831a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        m11879a();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        WindowInsetsCompat b0Var = this.f1992y;
        int i3 = 0;
        int e = b0Var != null ? b0Var.m6588e() : 0;
        if ((mode == 0 || this.f1965A) && e > 0) {
            this.f1993z = e;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + e, 1073741824));
        }
        if (this.f1967C && this.f1978k.f12652d0 > 1) {
            m11870j();
            m11871i(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            StaticLayout staticLayout = this.f1978k.f12643Y;
            if (staticLayout != null) {
                i3 = staticLayout.getLineCount();
            }
            if (i3 > 1) {
                CollapsingTextHelper aVar = this.f1978k;
                TextPaint textPaint = aVar.f12630L;
                textPaint.setTextSize(aVar.f12664m);
                textPaint.setTypeface(aVar.f12675x);
                textPaint.setLetterSpacing(aVar.f12642X);
                this.f1966B = (i3 - 1) * Math.round(aVar.f12630L.descent() + (-aVar.f12630L.ascent()));
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + this.f1966B, 1073741824));
            }
        }
        ViewGroup viewGroup = this.f1970c;
        if (viewGroup != null) {
            View view = this.f1971d;
            if (view == null || view == this) {
                setMinimumHeight(m11878b(viewGroup));
            } else {
                setMinimumHeight(m11878b(view));
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.f1982o;
        if (drawable != null) {
            m11874f(drawable, this.f1970c, i, i2);
        }
    }

    public void setCollapsedTitleGravity(int i) {
        CollapsingTextHelper aVar = this.f1978k;
        if (aVar.f12663l != i) {
            aVar.f12663l = i;
            aVar.m7431m(false);
        }
    }

    public void setCollapsedTitleTextAppearance(int i) {
        this.f1978k.m7429o(i);
    }

    public void setCollapsedTitleTextColor(int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.f1978k.m7426r(typeface);
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f1982o;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f1982o = drawable3;
            if (drawable3 != null) {
                m11874f(drawable3, this.f1970c, getWidth(), getHeight());
                this.f1982o.setCallback(this);
                this.f1982o.setAlpha(this.f1984q);
            }
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(int i) {
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        setContentScrim(context.getDrawable(i));
    }

    public void setExpandedTitleColor(int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        CollapsingTextHelper aVar = this.f1978k;
        if (aVar.f12662k != i) {
            aVar.f12662k = i;
            aVar.m7431m(false);
        }
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.f1976i = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.f1975h = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.f1973f = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.f1974g = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i) {
        this.f1978k.m7425s(i);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        CollapsingTextHelper aVar = this.f1978k;
        if (aVar.f12666o != colorStateList) {
            aVar.f12666o = colorStateList;
            aVar.m7431m(false);
        }
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.f1978k.m7422v(typeface);
    }

    public void setExtraMultilineHeightEnabled(boolean z) {
        this.f1967C = z;
    }

    public void setForceApplySystemWindowInsetTop(boolean z) {
        this.f1965A = z;
    }

    public void setHyphenationFrequency(int i) {
        this.f1978k.f12658g0 = i;
    }

    public void setLineSpacingAdd(float f) {
        this.f1978k.f12654e0 = f;
    }

    public void setLineSpacingMultiplier(float f) {
        this.f1978k.f12656f0 = f;
    }

    public void setMaxLines(int i) {
        CollapsingTextHelper aVar = this.f1978k;
        if (i != aVar.f12652d0) {
            aVar.f12652d0 = i;
            aVar.m7438f();
            aVar.m7431m(false);
        }
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.f1978k.f12623E = z;
    }

    public void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.f1984q) {
            if (!(this.f1982o == null || (viewGroup = this.f1970c) == null)) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                viewGroup.postInvalidateOnAnimation();
            }
            this.f1984q = i;
            AtomicInteger atomicInteger2 = ViewCompat.f15283a;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j) {
        this.f1987t = j;
    }

    public void setScrimVisibleHeightTrigger(int i) {
        if (this.f1988u != i) {
            this.f1988u = i;
            m11872h();
        }
    }

    public void setScrimsShown(boolean z) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        int i = 0;
        boolean z2 = isLaidOut() && !isInEditMode();
        if (this.f1985r != z) {
            int i2 = NeuQuant.maxnetpos;
            if (z2) {
                if (!z) {
                    i2 = 0;
                }
                m11879a();
                ValueAnimator valueAnimator = this.f1986s;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.f1986s = valueAnimator2;
                    valueAnimator2.setDuration(this.f1987t);
                    this.f1986s.setInterpolator(i2 > this.f1984q ? AnimationUtils.f22477c : AnimationUtils.f22478d);
                    this.f1986s.addUpdateListener(new tencent.p713w7.CollapsingToolbarLayout(this));
                } else if (valueAnimator.isRunning()) {
                    this.f1986s.cancel();
                }
                this.f1986s.setIntValues(this.f1984q, i2);
                this.f1986s.start();
            } else {
                if (z) {
                    i = 255;
                }
                setScrimAlpha(i);
            }
            this.f1985r = z;
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.f1983p;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f1983p = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f1983p.setState(getDrawableState());
                }
                Drawable drawable4 = this.f1983p;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                drawable4.setLayoutDirection(getLayoutDirection());
                this.f1983p.setVisible(getVisibility() == 0, false);
                this.f1983p.setCallback(this);
                this.f1983p.setAlpha(this.f1984q);
            }
            AtomicInteger atomicInteger2 = ViewCompat.f15283a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(int i) {
        Context context = getContext();
        Object obj = ContextCompat.f8603a;
        setStatusBarScrim(context.getDrawable(i));
    }

    public void setTitle(CharSequence charSequence) {
        this.f1978k.m7418z(charSequence);
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i) {
        this.f1991x = i;
        boolean e = m11875e();
        this.f1978k.f12651d = e;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (m11875e()) {
                appBarLayout.setLiftOnScroll(false);
            }
        }
        if (e && this.f1982o == null) {
            float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
            ElevationOverlayProvider aVar = this.f1979l;
            setContentScrimColor(aVar.m8319a(aVar.f10152c, dimension));
        }
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.f1980m) {
            this.f1980m = z;
            setContentDescription(getTitle());
            m11873g();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f1983p;
        if (!(drawable == null || drawable.isVisible() == z)) {
            this.f1983p.setVisible(z, false);
        }
        Drawable drawable2 = this.f1982o;
        if (drawable2 != null && drawable2.isVisible() != z) {
            this.f1982o.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1982o || drawable == this.f1983p;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.collapsingToolbarLayoutStyle);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* renamed from: generateDefaultLayoutParams  reason: collision with other method in class */
    public FrameLayout.LayoutParams mo12557generateDefaultLayoutParams() {
        return new C0345b(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0345b(getContext(), attributeSet);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        CollapsingTextHelper aVar = this.f1978k;
        if (aVar.f12667p != colorStateList) {
            aVar.f12667p = colorStateList;
            aVar.m7431m(false);
        }
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755717), attributeSet, i);
        int i2;
        this.f1968a = true;
        this.f1977j = new Rect();
        this.f1988u = -1;
        this.f1993z = 0;
        this.f1966B = 0;
        Context context2 = getContext();
        CollapsingTextHelper aVar = new CollapsingTextHelper(this);
        this.f1978k = aVar;
        aVar.f12632N = AnimationUtils.f22479e;
        aVar.m7431m(false);
        aVar.f12623E = false;
        this.f1979l = new ElevationOverlayProvider(context2);
        TypedArray d = ThemeEnforcement.m7401d(context2, attributeSet, C5582a.f21252n, i, 2131755717, new int[0]);
        aVar.m7423u(d.getInt(3, 8388691));
        aVar.m7427q(d.getInt(0, 8388627));
        int dimensionPixelSize = d.getDimensionPixelSize(4, 0);
        this.f1976i = dimensionPixelSize;
        this.f1975h = dimensionPixelSize;
        this.f1974g = dimensionPixelSize;
        this.f1973f = dimensionPixelSize;
        if (d.hasValue(7)) {
            this.f1973f = d.getDimensionPixelSize(7, 0);
        }
        if (d.hasValue(6)) {
            this.f1975h = d.getDimensionPixelSize(6, 0);
        }
        if (d.hasValue(8)) {
            this.f1974g = d.getDimensionPixelSize(8, 0);
        }
        if (d.hasValue(5)) {
            this.f1976i = d.getDimensionPixelSize(5, 0);
        }
        this.f1980m = d.getBoolean(18, true);
        setTitle(d.getText(16));
        aVar.m7425s(2131755481);
        aVar.m7429o(2131755455);
        if (d.hasValue(9)) {
            aVar.m7425s(d.getResourceId(9, 0));
        }
        if (d.hasValue(1)) {
            aVar.m7429o(d.getResourceId(1, 0));
        }
        this.f1988u = d.getDimensionPixelSize(14, -1);
        if (d.hasValue(12) && (i2 = d.getInt(12, 1)) != aVar.f12652d0) {
            aVar.f12652d0 = i2;
            aVar.m7438f();
            aVar.m7431m(false);
        }
        this.f1987t = d.getInt(13, 600);
        setContentScrim(d.getDrawable(2));
        setStatusBarScrim(d.getDrawable(15));
        setTitleCollapseMode(d.getInt(17, 0));
        this.f1969b = d.getResourceId(19, -1);
        this.f1965A = d.getBoolean(11, false);
        this.f1967C = d.getBoolean(10, false);
        d.recycle();
        setWillNotDraw(false);
        ViewCompat.m6521r(this, new C0344a());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0345b(layoutParams);
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$b */
    /* loaded from: classes.dex */
    public static class C0345b extends FrameLayout.LayoutParams {

        /* renamed from: a */
        public int f1994a;

        /* renamed from: b */
        public float f1995b;

        public C0345b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1994a = 0;
            this.f1995b = 0.5f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5582a.f21253o);
            this.f1994a = obtainStyledAttributes.getInt(0, 0);
            this.f1995b = obtainStyledAttributes.getFloat(1, 0.5f);
            obtainStyledAttributes.recycle();
        }

        public C0345b(int i, int i2) {
            super(i, i2);
            this.f1994a = 0;
            this.f1995b = 0.5f;
        }

        public C0345b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1994a = 0;
            this.f1995b = 0.5f;
        }
    }
}
