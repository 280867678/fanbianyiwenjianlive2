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
import androidx.appcompat.widget.Toolbar;
import androidx.core.i.e;
import androidx.core.view.ViewCompat;
import androidx.core.view.n0;
import androidx.core.view.y;
import com.google.android.material.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.d;
import com.google.android.material.internal.k;

/* loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    private static final int L0 = 600;
    private boolean A0;
    private Drawable B0;
    Drawable C0;
    private int D0;
    private boolean E0;
    private ValueAnimator F0;
    private long G0;
    private int H0;
    private AppBarLayout.c I0;
    int J0;
    n0 K0;
    private boolean o0;
    private int p0;
    private Toolbar q0;
    private View r0;
    private View s0;
    private int t0;
    private int u0;
    private int v0;
    private int w0;
    private final Rect x0;
    final com.google.android.material.internal.c y0;
    private boolean z0;

    /* loaded from: classes.dex */
    public static class LayoutParams extends FrameLayout.LayoutParams {

        /* renamed from: c  reason: collision with root package name */
        private static final float f6782c = 0.5f;

        /* renamed from: d  reason: collision with root package name */
        public static final int f6783d = 0;
        public static final int e = 1;
        public static final int f = 2;

        /* renamed from: a  reason: collision with root package name */
        int f6784a;

        /* renamed from: b  reason: collision with root package name */
        float f6785b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6784a = 0;
            this.f6785b = 0.5f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CollapsingToolbarLayout_Layout);
            this.f6784a = obtainStyledAttributes.getInt(R.styleable.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            a(obtainStyledAttributes.getFloat(R.styleable.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            obtainStyledAttributes.recycle();
        }

        public void a(int i) {
            this.f6784a = i;
        }

        public float b() {
            return this.f6785b;
        }

        public int a() {
            return this.f6784a;
        }

        public void a(float f2) {
            this.f6785b = f2;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f6784a = 0;
            this.f6785b = 0.5f;
        }

        public LayoutParams(int i, int i2, int i3) {
            super(i, i2, i3);
            this.f6784a = 0;
            this.f6785b = 0.5f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6784a = 0;
            this.f6785b = 0.5f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f6784a = 0;
            this.f6785b = 0.5f;
        }

        @RequiresApi(19)
        public LayoutParams(FrameLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6784a = 0;
            this.f6785b = 0.5f;
        }
    }

    /* loaded from: classes.dex */
    class a implements y {
        a() {
        }

        @Override // androidx.core.view.y
        public n0 onApplyWindowInsets(View view, n0 n0Var) {
            return CollapsingToolbarLayout.this.a(n0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* loaded from: classes.dex */
    private class c implements AppBarLayout.c {
        c() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.c, com.google.android.material.appbar.AppBarLayout.b
        public void a(AppBarLayout appBarLayout, int i) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.J0 = i;
            n0 n0Var = collapsingToolbarLayout.K0;
            int o = n0Var != null ? n0Var.o() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                com.google.android.material.appbar.a d2 = CollapsingToolbarLayout.d(childAt);
                int i3 = layoutParams.f6784a;
                if (i3 == 1) {
                    d2.b(androidx.core.f.a.a(-i, 0, CollapsingToolbarLayout.this.a(childAt)));
                } else if (i3 == 2) {
                    d2.b(Math.round((-i) * layoutParams.f6785b));
                }
            }
            CollapsingToolbarLayout.this.b();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.C0 != null && o > 0) {
                ViewCompat.x0(collapsingToolbarLayout2);
            }
            CollapsingToolbarLayout.this.y0.c(Math.abs(i) / ((CollapsingToolbarLayout.this.getHeight() - ViewCompat.D(CollapsingToolbarLayout.this)) - o));
        }
    }

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    private View b(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return view;
    }

    private void c() {
        if (this.o0) {
            Toolbar toolbar = null;
            this.q0 = null;
            this.r0 = null;
            int i = this.p0;
            if (i != -1) {
                this.q0 = (Toolbar) findViewById(i);
                Toolbar toolbar2 = this.q0;
                if (toolbar2 != null) {
                    this.r0 = b(toolbar2);
                }
            }
            if (this.q0 == null) {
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
                this.q0 = toolbar;
            }
            e();
            this.o0 = false;
        }
    }

    static com.google.android.material.appbar.a d(View view) {
        com.google.android.material.appbar.a aVar = (com.google.android.material.appbar.a) view.getTag(R.id.view_offset_helper);
        if (aVar != null) {
            return aVar;
        }
        com.google.android.material.appbar.a aVar2 = new com.google.android.material.appbar.a(view);
        view.setTag(R.id.view_offset_helper, aVar2);
        return aVar2;
    }

    private boolean e(View view) {
        View view2 = this.r0;
        if (view2 == null || view2 == this) {
            if (view == this.q0) {
                return true;
            }
        } else if (view == view2) {
            return true;
        }
        return false;
    }

    n0 a(n0 n0Var) {
        n0 n0Var2 = ViewCompat.t(this) ? n0Var : null;
        if (!e.a(this.K0, n0Var2)) {
            this.K0 = n0Var2;
            requestLayout();
        }
        return n0Var.c();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        c();
        if (this.q0 == null && (drawable = this.B0) != null && this.D0 > 0) {
            drawable.mutate().setAlpha(this.D0);
            this.B0.draw(canvas);
        }
        if (this.z0 && this.A0) {
            this.y0.a(canvas);
        }
        if (this.C0 != null && this.D0 > 0) {
            n0 n0Var = this.K0;
            int o = n0Var != null ? n0Var.o() : 0;
            if (o > 0) {
                this.C0.setBounds(0, -this.J0, getWidth(), o - this.J0);
                this.C0.mutate().setAlpha(this.D0);
                this.C0.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.B0 == null || this.D0 <= 0 || !e(view)) {
            z = false;
        } else {
            this.B0.mutate().setAlpha(this.D0);
            this.B0.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.C0;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.B0;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        com.google.android.material.internal.c cVar = this.y0;
        if (cVar != null) {
            z |= cVar.a(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    public int getCollapsedTitleGravity() {
        return this.y0.c();
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        return this.y0.f();
    }

    @Nullable
    public Drawable getContentScrim() {
        return this.B0;
    }

    public int getExpandedTitleGravity() {
        return this.y0.i();
    }

    public int getExpandedTitleMarginBottom() {
        return this.w0;
    }

    public int getExpandedTitleMarginEnd() {
        return this.v0;
    }

    public int getExpandedTitleMarginStart() {
        return this.t0;
    }

    public int getExpandedTitleMarginTop() {
        return this.u0;
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        return this.y0.k();
    }

    int getScrimAlpha() {
        return this.D0;
    }

    public long getScrimAnimationDuration() {
        return this.G0;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.H0;
        if (i >= 0) {
            return i;
        }
        n0 n0Var = this.K0;
        int o = n0Var != null ? n0Var.o() : 0;
        int D = ViewCompat.D(this);
        if (D > 0) {
            return Math.min((D * 2) + o, getHeight());
        }
        return getHeight() / 3;
    }

    @Nullable
    public Drawable getStatusBarScrim() {
        return this.C0;
    }

    @Nullable
    public CharSequence getTitle() {
        if (this.z0) {
            return this.y0.m();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            ViewCompat.c(this, ViewCompat.t((View) parent));
            if (this.I0 == null) {
                this.I0 = new c();
            }
            ((AppBarLayout) parent).a(this.I0);
            ViewCompat.y0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.c cVar = this.I0;
        if (cVar != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).b(cVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        n0 n0Var = this.K0;
        if (n0Var != null) {
            int o = n0Var.o();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!ViewCompat.t(childAt) && childAt.getTop() < o) {
                    ViewCompat.h(childAt, o);
                }
            }
        }
        if (this.z0 && (view = this.s0) != null) {
            boolean z2 = true;
            this.A0 = ViewCompat.k0(view) && this.s0.getVisibility() == 0;
            if (this.A0) {
                if (ViewCompat.y(this) != 1) {
                    z2 = false;
                }
                View view2 = this.r0;
                if (view2 == null) {
                    view2 = this.q0;
                }
                int a2 = a(view2);
                d.a(this, this.s0, this.x0);
                this.y0.a(this.x0.left + (z2 ? this.q0.getTitleMarginEnd() : this.q0.getTitleMarginStart()), this.x0.top + a2 + this.q0.getTitleMarginTop(), this.x0.right + (z2 ? this.q0.getTitleMarginStart() : this.q0.getTitleMarginEnd()), (this.x0.bottom + a2) - this.q0.getTitleMarginBottom());
                this.y0.b(z2 ? this.v0 : this.t0, this.x0.top + this.u0, (i3 - i) - (z2 ? this.t0 : this.v0), (i4 - i2) - this.w0);
                this.y0.p();
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            d(getChildAt(i6)).e();
        }
        if (this.q0 != null) {
            if (this.z0 && TextUtils.isEmpty(this.y0.m())) {
                setTitle(this.q0.getTitle());
            }
            View view3 = this.r0;
            if (view3 == null || view3 == this) {
                setMinimumHeight(c(this.q0));
            } else {
                setMinimumHeight(c(view3));
            }
        }
        b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        c();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        n0 n0Var = this.K0;
        int o = n0Var != null ? n0Var.o() : 0;
        if (mode == 0 && o > 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + o, 1073741824));
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.B0;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
        }
    }

    public void setCollapsedTitleGravity(int i) {
        this.y0.b(i);
    }

    public void setCollapsedTitleTextAppearance(@StyleRes int i) {
        this.y0.a(i);
    }

    public void setCollapsedTitleTextColor(@ColorInt int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTypeface(@Nullable Typeface typeface) {
        this.y0.a(typeface);
    }

    public void setContentScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.B0;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.B0 = drawable3;
            Drawable drawable4 = this.B0;
            if (drawable4 != null) {
                drawable4.setBounds(0, 0, getWidth(), getHeight());
                this.B0.setCallback(this);
                this.B0.setAlpha(this.D0);
            }
            ViewCompat.x0(this);
        }
    }

    public void setContentScrimColor(@ColorInt int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(@DrawableRes int i) {
        setContentScrim(androidx.core.content.c.c(getContext(), i));
    }

    public void setExpandedTitleColor(@ColorInt int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        this.y0.d(i);
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.w0 = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.v0 = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.t0 = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.u0 = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(@StyleRes int i) {
        this.y0.c(i);
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.y0.b(colorStateList);
    }

    public void setExpandedTitleTypeface(@Nullable Typeface typeface) {
        this.y0.b(typeface);
    }

    void setScrimAlpha(int i) {
        Toolbar toolbar;
        if (i != this.D0) {
            if (!(this.B0 == null || (toolbar = this.q0) == null)) {
                ViewCompat.x0(toolbar);
            }
            this.D0 = i;
            ViewCompat.x0(this);
        }
    }

    public void setScrimAnimationDuration(@IntRange(from = 0) long j) {
        this.G0 = j;
    }

    public void setScrimVisibleHeightTrigger(@IntRange(from = 0) int i) {
        if (this.H0 != i) {
            this.H0 = i;
            b();
        }
    }

    public void setScrimsShown(boolean z) {
        a(z, ViewCompat.q0(this) && !isInEditMode());
    }

    public void setStatusBarScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.C0;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.C0 = drawable3;
            Drawable drawable4 = this.C0;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.C0.setState(getDrawableState());
                }
                androidx.core.graphics.drawable.a.a(this.C0, ViewCompat.y(this));
                this.C0.setVisible(getVisibility() == 0, false);
                this.C0.setCallback(this);
                this.C0.setAlpha(this.D0);
            }
            ViewCompat.x0(this);
        }
    }

    public void setStatusBarScrimColor(@ColorInt int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(@DrawableRes int i) {
        setStatusBarScrim(androidx.core.content.c.c(getContext(), i));
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.y0.a(charSequence);
        d();
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.z0) {
            this.z0 = z;
            d();
            e();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.C0;
        if (!(drawable == null || drawable.isVisible() == z)) {
            this.C0.setVisible(z, false);
        }
        Drawable drawable2 = this.B0;
        if (drawable2 != null && drawable2.isVisible() != z) {
            this.B0.setVisible(z, false);
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.B0 || drawable == this.C0;
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void e() {
        View view;
        if (!this.z0 && (view = this.s0) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.s0);
            }
        }
        if (this.z0 && this.q0 != null) {
            if (this.s0 == null) {
                this.s0 = new View(getContext());
            }
            if (this.s0.getParent() == null) {
                this.q0.addView(this.s0, -1, -1);
            }
        }
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.y0.a(colorStateList);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = true;
        this.x0 = new Rect();
        this.H0 = -1;
        this.y0 = new com.google.android.material.internal.c(this);
        this.y0.b(com.google.android.material.a.a.e);
        TypedArray c2 = k.c(context, attributeSet, R.styleable.CollapsingToolbarLayout, i, R.style.Widget_Design_CollapsingToolbar, new int[0]);
        this.y0.d(c2.getInt(R.styleable.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
        this.y0.b(c2.getInt(R.styleable.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = c2.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.w0 = dimensionPixelSize;
        this.v0 = dimensionPixelSize;
        this.u0 = dimensionPixelSize;
        this.t0 = dimensionPixelSize;
        if (c2.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.t0 = c2.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if (c2.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.v0 = c2.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if (c2.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.u0 = c2.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if (c2.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.w0 = c2.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        this.z0 = c2.getBoolean(R.styleable.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(c2.getText(R.styleable.CollapsingToolbarLayout_title));
        this.y0.c(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        this.y0.a(androidx.appcompat.R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (c2.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            this.y0.c(c2.getResourceId(R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if (c2.hasValue(R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            this.y0.a(c2.getResourceId(R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        this.H0 = c2.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        this.G0 = c2.getInt(R.styleable.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        setContentScrim(c2.getDrawable(R.styleable.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(c2.getDrawable(R.styleable.CollapsingToolbarLayout_statusBarScrim));
        this.p0 = c2.getResourceId(R.styleable.CollapsingToolbarLayout_toolbarId, -1);
        c2.recycle();
        setWillNotDraw(false);
        ViewCompat.a(this, new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    private void d() {
        setContentDescription(getTitle());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    final void b() {
        if (this.B0 != null || this.C0 != null) {
            setScrimsShown(getHeight() + this.J0 < getScrimVisibleHeightTrigger());
        }
    }

    public boolean a() {
        return this.z0;
    }

    public void a(boolean z, boolean z2) {
        if (this.E0 != z) {
            int i = 255;
            if (z2) {
                if (!z) {
                    i = 0;
                }
                a(i);
            } else {
                if (!z) {
                    i = 0;
                }
                setScrimAlpha(i);
            }
            this.E0 = z;
        }
    }

    private void a(int i) {
        c();
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator == null) {
            this.F0 = new ValueAnimator();
            this.F0.setDuration(this.G0);
            this.F0.setInterpolator(i > this.D0 ? com.google.android.material.a.a.f6758c : com.google.android.material.a.a.f6759d);
            this.F0.addUpdateListener(new b());
        } else if (valueAnimator.isRunning()) {
            this.F0.cancel();
        }
        this.F0.setIntValues(this.D0, i);
        this.F0.start();
    }

    private static int c(@NonNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public void a(int i, int i2, int i3, int i4) {
        this.t0 = i;
        this.u0 = i2;
        this.v0 = i3;
        this.w0 = i4;
        requestLayout();
    }

    final int a(View view) {
        return ((getHeight() - d(view).b()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
    }
}
