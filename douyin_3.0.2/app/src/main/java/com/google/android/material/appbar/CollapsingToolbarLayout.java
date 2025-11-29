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
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.StyleRes;
import androidx.appcompat.C0060R;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.p026f.MathUtils;
import androidx.core.p029h.ObjectsCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.C3846R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p202a.C3850a;

/* loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* renamed from: e */
    private static final int f21746e = 600;

    /* renamed from: a */
    final CollapsingTextHelper f21747a;

    /* renamed from: b */
    Drawable f21748b;

    /* renamed from: c */
    int f21749c;

    /* renamed from: d */
    WindowInsetsCompat f21750d;

    /* renamed from: f */
    private boolean f21751f;

    /* renamed from: g */
    private int f21752g;

    /* renamed from: h */
    private Toolbar f21753h;

    /* renamed from: i */
    private View f21754i;

    /* renamed from: j */
    private View f21755j;

    /* renamed from: k */
    private int f21756k;

    /* renamed from: l */
    private int f21757l;

    /* renamed from: m */
    private int f21758m;

    /* renamed from: n */
    private int f21759n;

    /* renamed from: o */
    private final Rect f21760o;

    /* renamed from: p */
    private boolean f21761p;

    /* renamed from: q */
    private boolean f21762q;

    /* renamed from: r */
    private Drawable f21763r;

    /* renamed from: s */
    private int f21764s;

    /* renamed from: t */
    private boolean f21765t;

    /* renamed from: u */
    private ValueAnimator f21766u;

    /* renamed from: v */
    private long f21767v;

    /* renamed from: w */
    private int f21768w;

    /* renamed from: x */
    private AppBarLayout.AbstractC3857b f21769x;

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f21751f = true;
        this.f21760o = new Rect();
        this.f21768w = -1;
        this.f21747a = new CollapsingTextHelper(this);
        this.f21747a.m14744a(C3850a.f21681e);
        TypedArray a = ThemeEnforcement.m14635a(context, attributeSet, C3846R.styleable.CollapsingToolbarLayout, i, C3846R.style.Widget_Design_CollapsingToolbar, new int[0]);
        this.f21747a.m14747a(a.getInt(C3846R.styleable.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
        this.f21747a.m14733b(a.getInt(C3846R.styleable.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = a.getDimensionPixelSize(C3846R.styleable.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.f21759n = dimensionPixelSize;
        this.f21758m = dimensionPixelSize;
        this.f21757l = dimensionPixelSize;
        this.f21756k = dimensionPixelSize;
        if (a.hasValue(C3846R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.f21756k = a.getDimensionPixelSize(C3846R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if (a.hasValue(C3846R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.f21758m = a.getDimensionPixelSize(C3846R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if (a.hasValue(C3846R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.f21757l = a.getDimensionPixelSize(C3846R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if (a.hasValue(C3846R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.f21759n = a.getDimensionPixelSize(C3846R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        this.f21761p = a.getBoolean(C3846R.styleable.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(a.getText(C3846R.styleable.CollapsingToolbarLayout_title));
        this.f21747a.m14721d(C3846R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        this.f21747a.m14725c(C0060R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (a.hasValue(C3846R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            this.f21747a.m14721d(a.getResourceId(C3846R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if (a.hasValue(C3846R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            this.f21747a.m14725c(a.getResourceId(C3846R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        this.f21768w = a.getDimensionPixelSize(C3846R.styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        this.f21767v = a.getInt(C3846R.styleable.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        setContentScrim(a.getDrawable(C3846R.styleable.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(a.getDrawable(C3846R.styleable.CollapsingToolbarLayout_statusBarScrim));
        this.f21752g = a.getResourceId(C3846R.styleable.CollapsingToolbarLayout_toolbarId, -1);
        a.recycle();
        setWillNotDraw(false);
        ViewCompat.m35289a(this, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.appbar.CollapsingToolbarLayout.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat amVar) {
                return CollapsingToolbarLayout.this.m15432a(amVar);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            ViewCompat.m35242b(this, ViewCompat.m35329U((View) parent));
            if (this.f21769x == null) {
                this.f21769x = new C3860a();
            }
            ((AppBarLayout) parent).m15491a(this.f21769x);
            ViewCompat.m35330T(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.AbstractC3857b bVar = this.f21769x;
        if (bVar != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).m15485b(bVar);
        }
        super.onDetachedFromWindow();
    }

    /* renamed from: a */
    WindowInsetsCompat m15432a(WindowInsetsCompat amVar) {
        WindowInsetsCompat amVar2 = ViewCompat.m35329U(this) ? amVar : null;
        if (!ObjectsCompat.m35571a(this.f21750d, amVar2)) {
            this.f21750d = amVar2;
            requestLayout();
        }
        return amVar.m34778i();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m15426d();
        if (this.f21753h == null && (drawable = this.f21763r) != null && this.f21764s > 0) {
            drawable.mutate().setAlpha(this.f21764s);
            this.f21763r.draw(canvas);
        }
        if (this.f21761p && this.f21762q) {
            this.f21747a.m14742a(canvas);
        }
        if (this.f21748b != null && this.f21764s > 0) {
            WindowInsetsCompat amVar = this.f21750d;
            int b = amVar != null ? amVar.m34785b() : 0;
            if (b > 0) {
                this.f21748b.setBounds(0, -this.f21749c, getWidth(), b - this.f21749c);
                this.f21748b.mutate().setAlpha(this.f21764s);
                this.f21748b.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.f21763r == null || this.f21764s <= 0 || !m15427c(view)) {
            z = false;
        } else {
            this.f21763r.mutate().setAlpha(this.f21764s);
            this.f21763r.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.f21763r;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
        }
    }

    /* renamed from: d */
    private void m15426d() {
        if (this.f21751f) {
            Toolbar toolbar = null;
            this.f21753h = null;
            this.f21754i = null;
            int i = this.f21752g;
            if (i != -1) {
                this.f21753h = (Toolbar) findViewById(i);
                Toolbar toolbar2 = this.f21753h;
                if (toolbar2 != null) {
                    this.f21754i = m15425d(toolbar2);
                }
            }
            if (this.f21753h == null) {
                int childCount = getChildCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= childCount) {
                        break;
                    }
                    View childAt = getChildAt(i2);
                    if (childAt instanceof Toolbar) {
                        toolbar = (Toolbar) childAt;
                        break;
                    }
                    i2++;
                }
                this.f21753h = toolbar;
            }
            m15424e();
            this.f21751f = false;
        }
    }

    /* renamed from: c */
    private boolean m15427c(View view) {
        View view2 = this.f21754i;
        if (view2 == null || view2 == this) {
            if (view == this.f21753h) {
                return true;
            }
        } else if (view == view2) {
            return true;
        }
        return false;
    }

    /* renamed from: d */
    private View m15425d(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return view;
    }

    /* renamed from: e */
    private void m15424e() {
        View view;
        if (!this.f21761p && (view = this.f21755j) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f21755j);
            }
        }
        if (this.f21761p && this.f21753h != null) {
            if (this.f21755j == null) {
                this.f21755j = new View(getContext());
            }
            if (this.f21755j.getParent() == null) {
                this.f21753h.addView(this.f21755j, -1, -1);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        m15426d();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        WindowInsetsCompat amVar = this.f21750d;
        int b = amVar != null ? amVar.m34785b() : 0;
        if (mode == 0 && b > 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + b, 1073741824));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        WindowInsetsCompat amVar = this.f21750d;
        if (amVar != null) {
            int b = amVar.m34785b();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!ViewCompat.m35329U(childAt) && childAt.getTop() < b) {
                    ViewCompat.m35195n(childAt, b);
                }
            }
        }
        if (this.f21761p && (view = this.f21755j) != null) {
            boolean z2 = true;
            this.f21762q = ViewCompat.m35270ai(view) && this.f21755j.getVisibility() == 0;
            if (this.f21762q) {
                if (ViewCompat.m35191p(this) != 1) {
                    z2 = false;
                }
                View view2 = this.f21754i;
                if (view2 == null) {
                    view2 = this.f21753h;
                }
                int b2 = m15429b(view2);
                DescendantOffsetUtils.m14697b(this, this.f21755j, this.f21760o);
                this.f21747a.m14732b(this.f21760o.left + (z2 ? this.f21753h.getTitleMarginEnd() : this.f21753h.getTitleMarginStart()), this.f21760o.top + b2 + this.f21753h.getTitleMarginTop(), this.f21760o.right + (z2 ? this.f21753h.getTitleMarginStart() : this.f21753h.getTitleMarginEnd()), (this.f21760o.bottom + b2) - this.f21753h.getTitleMarginBottom());
                this.f21747a.m14745a(z2 ? this.f21758m : this.f21756k, this.f21760o.top + this.f21757l, (i3 - i) - (z2 ? this.f21756k : this.f21758m), (i4 - i2) - this.f21759n);
                this.f21747a.m14708m();
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            m15434a(getChildAt(i6)).m15393a();
        }
        if (this.f21753h != null) {
            if (this.f21761p && TextUtils.isEmpty(this.f21747a.m14707n())) {
                setTitle(this.f21753h.getTitle());
            }
            View view3 = this.f21754i;
            if (view3 == null || view3 == this) {
                setMinimumHeight(m15423e(this.f21753h));
            } else {
                setMinimumHeight(m15423e(view3));
            }
        }
        m15428c();
    }

    /* renamed from: e */
    private static int m15423e(@NonNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: a */
    static ViewOffsetHelper m15434a(View view) {
        ViewOffsetHelper aVar = (ViewOffsetHelper) view.getTag(C3846R.C3848id.view_offset_helper);
        if (aVar != null) {
            return aVar;
        }
        ViewOffsetHelper aVar2 = new ViewOffsetHelper(view);
        view.setTag(C3846R.C3848id.view_offset_helper, aVar2);
        return aVar2;
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.f21747a.m14737a(charSequence);
        m15422f();
    }

    @Nullable
    public CharSequence getTitle() {
        if (this.f21761p) {
            return this.f21747a.m14707n();
        }
        return null;
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.f21761p) {
            this.f21761p = z;
            m15422f();
            m15424e();
            requestLayout();
        }
    }

    /* renamed from: a */
    public boolean m15437a() {
        return this.f21761p;
    }

    public void setScrimsShown(boolean z) {
        m15431a(z, ViewCompat.m35274ae(this) && !isInEditMode());
    }

    /* renamed from: a */
    public void m15431a(boolean z, boolean z2) {
        if (this.f21765t != z) {
            int i = 255;
            if (z2) {
                if (!z) {
                    i = 0;
                }
                m15436a(i);
            } else {
                if (!z) {
                    i = 0;
                }
                setScrimAlpha(i);
            }
            this.f21765t = z;
        }
    }

    /* renamed from: a */
    private void m15436a(int i) {
        m15426d();
        ValueAnimator valueAnimator = this.f21766u;
        if (valueAnimator == null) {
            this.f21766u = new ValueAnimator();
            this.f21766u.setDuration(this.f21767v);
            this.f21766u.setInterpolator(i > this.f21764s ? C3850a.f21679c : C3850a.f21680d);
            this.f21766u.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.CollapsingToolbarLayout.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                }
            });
        } else if (valueAnimator.isRunning()) {
            this.f21766u.cancel();
        }
        this.f21766u.setIntValues(this.f21764s, i);
        this.f21766u.start();
    }

    void setScrimAlpha(int i) {
        Toolbar toolbar;
        if (i != this.f21764s) {
            if (!(this.f21763r == null || (toolbar = this.f21753h) == null)) {
                ViewCompat.m35217h(toolbar);
            }
            this.f21764s = i;
            ViewCompat.m35217h(this);
        }
    }

    int getScrimAlpha() {
        return this.f21764s;
    }

    public void setContentScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f21763r;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f21763r = drawable3;
            Drawable drawable4 = this.f21763r;
            if (drawable4 != null) {
                drawable4.setBounds(0, 0, getWidth(), getHeight());
                this.f21763r.setCallback(this);
                this.f21763r.setAlpha(this.f21764s);
            }
            ViewCompat.m35217h(this);
        }
    }

    public void setContentScrimColor(@ColorInt int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(@DrawableRes int i) {
        setContentScrim(ContextCompat.m35941a(getContext(), i));
    }

    @Nullable
    public Drawable getContentScrim() {
        return this.f21763r;
    }

    public void setStatusBarScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f21748b;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f21748b = drawable3;
            Drawable drawable4 = this.f21748b;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.f21748b.setState(getDrawableState());
                }
                DrawableCompat.m35682b(this.f21748b, ViewCompat.m35191p(this));
                this.f21748b.setVisible(getVisibility() == 0, false);
                this.f21748b.setCallback(this);
                this.f21748b.setAlpha(this.f21764s);
            }
            ViewCompat.m35217h(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f21748b;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f21763r;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        CollapsingTextHelper cVar = this.f21747a;
        if (cVar != null) {
            z |= cVar.m14736a(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f21763r || drawable == this.f21748b;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f21748b;
        if (!(drawable == null || drawable.isVisible() == z)) {
            this.f21748b.setVisible(z, false);
        }
        Drawable drawable2 = this.f21763r;
        if (drawable2 != null && drawable2.isVisible() != z) {
            this.f21763r.setVisible(z, false);
        }
    }

    public void setStatusBarScrimColor(@ColorInt int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(@DrawableRes int i) {
        setStatusBarScrim(ContextCompat.m35941a(getContext(), i));
    }

    @Nullable
    public Drawable getStatusBarScrim() {
        return this.f21748b;
    }

    public void setCollapsedTitleTextAppearance(@StyleRes int i) {
        this.f21747a.m14725c(i);
    }

    public void setCollapsedTitleTextColor(@ColorInt int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f21747a.m14743a(colorStateList);
    }

    public void setCollapsedTitleGravity(int i) {
        this.f21747a.m14733b(i);
    }

    public int getCollapsedTitleGravity() {
        return this.f21747a.m14720e();
    }

    public void setExpandedTitleTextAppearance(@StyleRes int i) {
        this.f21747a.m14721d(i);
    }

    public void setExpandedTitleColor(@ColorInt int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f21747a.m14730b(colorStateList);
    }

    public void setExpandedTitleGravity(int i) {
        this.f21747a.m14747a(i);
    }

    public int getExpandedTitleGravity() {
        return this.f21747a.m14723d();
    }

    public void setCollapsedTitleTypeface(@Nullable Typeface typeface) {
        this.f21747a.m14739a(typeface);
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        return this.f21747a.m14717f();
    }

    public void setExpandedTitleTypeface(@Nullable Typeface typeface) {
        this.f21747a.m14729b(typeface);
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        return this.f21747a.m14715g();
    }

    /* renamed from: a */
    public void m15435a(int i, int i2, int i3, int i4) {
        this.f21756k = i;
        this.f21757l = i2;
        this.f21758m = i3;
        this.f21759n = i4;
        requestLayout();
    }

    public int getExpandedTitleMarginStart() {
        return this.f21756k;
    }

    public void setExpandedTitleMarginStart(int i) {
        this.f21756k = i;
        requestLayout();
    }

    public int getExpandedTitleMarginTop() {
        return this.f21757l;
    }

    public void setExpandedTitleMarginTop(int i) {
        this.f21757l = i;
        requestLayout();
    }

    public int getExpandedTitleMarginEnd() {
        return this.f21758m;
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.f21758m = i;
        requestLayout();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f21759n;
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.f21759n = i;
        requestLayout();
    }

    public void setScrimVisibleHeightTrigger(@IntRange(from = 0) int i) {
        if (this.f21768w != i) {
            this.f21768w = i;
            m15428c();
        }
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.f21768w;
        if (i >= 0) {
            return i;
        }
        WindowInsetsCompat amVar = this.f21750d;
        int b = amVar != null ? amVar.m34785b() : 0;
        int E = ViewCompat.m35345E(this);
        if (E > 0) {
            return Math.min((E * 2) + b, getHeight());
        }
        return getHeight() / 3;
    }

    public void setScrimAnimationDuration(@IntRange(from = 0) long j) {
        this.f21767v = j;
    }

    public long getScrimAnimationDuration() {
        return this.f21767v;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends FrameLayout.LayoutParams {

        /* renamed from: a */
        public static final int f21772a = 0;

        /* renamed from: b */
        public static final int f21773b = 1;

        /* renamed from: c */
        public static final int f21774c = 2;

        /* renamed from: f */
        private static final float f21775f = 0.5f;

        /* renamed from: d */
        int f21776d;

        /* renamed from: e */
        float f21777e;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f21776d = 0;
            this.f21777e = 0.5f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3846R.styleable.CollapsingToolbarLayout_Layout);
            this.f21776d = obtainStyledAttributes.getInt(C3846R.styleable.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            m15420a(obtainStyledAttributes.getFloat(C3846R.styleable.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f21776d = 0;
            this.f21777e = 0.5f;
        }

        public LayoutParams(int i, int i2, int i3) {
            super(i, i2, i3);
            this.f21776d = 0;
            this.f21777e = 0.5f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f21776d = 0;
            this.f21777e = 0.5f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f21776d = 0;
            this.f21777e = 0.5f;
        }

        @RequiresApi(19)
        public LayoutParams(FrameLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f21776d = 0;
            this.f21777e = 0.5f;
        }

        /* renamed from: a */
        public void m15419a(int i) {
            this.f21776d = i;
        }

        /* renamed from: a */
        public int m15421a() {
            return this.f21776d;
        }

        /* renamed from: a */
        public void m15420a(float f) {
            this.f21777e = f;
        }

        /* renamed from: b */
        public float m15418b() {
            return this.f21777e;
        }
    }

    /* renamed from: c */
    final void m15428c() {
        if (this.f21763r != null || this.f21748b != null) {
            setScrimsShown(getHeight() + this.f21749c < getScrimVisibleHeightTrigger());
        }
    }

    /* renamed from: b */
    final int m15429b(View view) {
        return ((getHeight() - m15434a(view).m15388d()) - view.getHeight()) - ((LayoutParams) view.getLayoutParams()).bottomMargin;
    }

    /* renamed from: f */
    private void m15422f() {
        setContentDescription(getTitle());
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$a */
    /* loaded from: classes.dex */
    private class C3860a implements AppBarLayout.AbstractC3857b {
        C3860a() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC3857b, com.google.android.material.appbar.AppBarLayout.AbstractC3856a
        /* renamed from: a */
        public void mo5879a(AppBarLayout appBarLayout, int i) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f21749c = i;
            int b = collapsingToolbarLayout.f21750d != null ? CollapsingToolbarLayout.this.f21750d.m34785b() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                ViewOffsetHelper a = CollapsingToolbarLayout.m15434a(childAt);
                switch (layoutParams.f21776d) {
                    case 1:
                        a.m15392a(MathUtils.m35774a(-i, 0, CollapsingToolbarLayout.this.m15429b(childAt)));
                        break;
                    case 2:
                        a.m15392a(Math.round((-i) * layoutParams.f21777e));
                        break;
                }
            }
            CollapsingToolbarLayout.this.m15428c();
            if (CollapsingToolbarLayout.this.f21748b != null && b > 0) {
                ViewCompat.m35217h(CollapsingToolbarLayout.this);
            }
            CollapsingToolbarLayout.this.f21747a.m14726c(Math.abs(i) / ((CollapsingToolbarLayout.this.getHeight() - ViewCompat.m35345E(CollapsingToolbarLayout.this)) - b));
        }
    }
}
