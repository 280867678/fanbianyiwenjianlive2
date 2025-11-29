package android.support.design.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0221aq;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.AbstractC0250x;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.design.widget.AppBarLayout;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.math.MathUtils;
import android.support.p019v4.util.ObjectsCompat;
import android.support.p019v4.view.OnApplyWindowInsetsListener;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.WindowInsetsCompat;
import android.support.p019v4.widget.ViewGroupUtils;
import android.support.p022v7.appcompat.C0865R;
import android.support.p022v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* renamed from: e */
    private static final int f1209e = 600;

    /* renamed from: a */
    final C0429d f1210a;

    /* renamed from: b */
    Drawable f1211b;

    /* renamed from: c */
    int f1212c;

    /* renamed from: d */
    WindowInsetsCompat f1213d;

    /* renamed from: f */
    private boolean f1214f;

    /* renamed from: g */
    private int f1215g;

    /* renamed from: h */
    private Toolbar f1216h;

    /* renamed from: i */
    private View f1217i;

    /* renamed from: j */
    private View f1218j;

    /* renamed from: k */
    private int f1219k;

    /* renamed from: l */
    private int f1220l;

    /* renamed from: m */
    private int f1221m;

    /* renamed from: n */
    private int f1222n;

    /* renamed from: o */
    private final Rect f1223o;

    /* renamed from: p */
    private boolean f1224p;

    /* renamed from: q */
    private boolean f1225q;

    /* renamed from: r */
    private Drawable f1226r;

    /* renamed from: s */
    private int f1227s;

    /* renamed from: t */
    private boolean f1228t;

    /* renamed from: u */
    private ValueAnimator f1229u;

    /* renamed from: v */
    private long f1230v;

    /* renamed from: w */
    private int f1231w;

    /* renamed from: x */
    private AppBarLayout.AbstractC0347a f1232x;

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1214f = true;
        this.f1223o = new Rect();
        this.f1231w = -1;
        C0451l.m71142a(context);
        this.f1210a = new C0429d(this);
        this.f1210a.m71260a(C0426a.f1478e);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.CollapsingToolbarLayout, i, C0318R.style.Widget_Design_CollapsingToolbar);
        this.f1210a.m71268a(obtainStyledAttributes.getInt(C0318R.styleable.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
        this.f1210a.m71255b(obtainStyledAttributes.getInt(C0318R.styleable.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.f1222n = dimensionPixelSize;
        this.f1221m = dimensionPixelSize;
        this.f1220l = dimensionPixelSize;
        this.f1219k = dimensionPixelSize;
        if (obtainStyledAttributes.hasValue(C0318R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.f1219k = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if (obtainStyledAttributes.hasValue(C0318R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.f1221m = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if (obtainStyledAttributes.hasValue(C0318R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.f1220l = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if (obtainStyledAttributes.hasValue(C0318R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.f1222n = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        this.f1224p = obtainStyledAttributes.getBoolean(C0318R.styleable.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(obtainStyledAttributes.getText(C0318R.styleable.CollapsingToolbarLayout_title));
        this.f1210a.m71243d(C0318R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        this.f1210a.m71247c(C0865R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (obtainStyledAttributes.hasValue(C0318R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            this.f1210a.m71243d(obtainStyledAttributes.getResourceId(C0318R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if (obtainStyledAttributes.hasValue(C0318R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            this.f1210a.m71247c(obtainStyledAttributes.getResourceId(C0318R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        this.f1231w = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        this.f1230v = obtainStyledAttributes.getInt(C0318R.styleable.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        setContentScrim(obtainStyledAttributes.getDrawable(C0318R.styleable.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(obtainStyledAttributes.getDrawable(C0318R.styleable.CollapsingToolbarLayout_statusBarScrim));
        this.f1215g = obtainStyledAttributes.getResourceId(C0318R.styleable.CollapsingToolbarLayout_toolbarId, -1);
        obtainStyledAttributes.recycle();
        setWillNotDraw(false);
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: android.support.design.widget.CollapsingToolbarLayout.1
            @Override // android.support.p019v4.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return CollapsingToolbarLayout.this.m71520a(windowInsetsCompat);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            ViewCompat.setFitsSystemWindows(this, ViewCompat.getFitsSystemWindows((View) parent));
            if (this.f1232x == null) {
                this.f1232x = new C0386a();
            }
            ((AppBarLayout) parent).addOnOffsetChangedListener(this.f1232x);
            ViewCompat.requestApplyInsets(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.AbstractC0347a aVar = this.f1232x;
        if (aVar != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).removeOnOffsetChangedListener(aVar);
        }
        super.onDetachedFromWindow();
    }

    /* renamed from: a */
    WindowInsetsCompat m71520a(WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = ViewCompat.getFitsSystemWindows(this) ? windowInsetsCompat : null;
        if (!ObjectsCompat.equals(this.f1213d, windowInsetsCompat2)) {
            this.f1213d = windowInsetsCompat2;
            requestLayout();
        }
        return windowInsetsCompat.consumeSystemWindowInsets();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m71513d();
        if (this.f1216h == null && (drawable = this.f1226r) != null && this.f1227s > 0) {
            drawable.mutate().setAlpha(this.f1227s);
            this.f1226r.draw(canvas);
        }
        if (this.f1224p && this.f1225q) {
            this.f1210a.m71264a(canvas);
        }
        if (this.f1211b != null && this.f1227s > 0) {
            WindowInsetsCompat windowInsetsCompat = this.f1213d;
            int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
            if (systemWindowInsetTop > 0) {
                this.f1211b.setBounds(0, -this.f1212c, getWidth(), systemWindowInsetTop - this.f1212c);
                this.f1211b.mutate().setAlpha(this.f1227s);
                this.f1211b.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.f1226r == null || this.f1227s <= 0 || !m71514c(view)) {
            z = false;
        } else {
            this.f1226r.mutate().setAlpha(this.f1227s);
            this.f1226r.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.f1226r;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
        }
    }

    /* renamed from: d */
    private void m71513d() {
        if (this.f1214f) {
            Toolbar toolbar = null;
            this.f1216h = null;
            this.f1217i = null;
            int i = this.f1215g;
            if (i != -1) {
                this.f1216h = (Toolbar) findViewById(i);
                Toolbar toolbar2 = this.f1216h;
                if (toolbar2 != null) {
                    this.f1217i = m71512d(toolbar2);
                }
            }
            if (this.f1216h == null) {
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
                this.f1216h = toolbar;
            }
            m71511e();
            this.f1214f = false;
        }
    }

    /* renamed from: c */
    private boolean m71514c(View view) {
        View view2 = this.f1217i;
        if (view2 == null || view2 == this) {
            if (view == this.f1216h) {
                return true;
            }
        } else if (view == view2) {
            return true;
        }
        return false;
    }

    /* renamed from: d */
    private View m71512d(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return view;
    }

    /* renamed from: e */
    private void m71511e() {
        View view;
        if (!this.f1224p && (view = this.f1218j) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1218j);
            }
        }
        if (this.f1224p && this.f1216h != null) {
            if (this.f1218j == null) {
                this.f1218j = new View(getContext());
            }
            if (this.f1218j.getParent() == null) {
                this.f1216h.addView(this.f1218j, -1, -1);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        m71513d();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        WindowInsetsCompat windowInsetsCompat = this.f1213d;
        int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
        if (mode == 0 && systemWindowInsetTop > 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + systemWindowInsetTop, 1073741824));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        int i5;
        int i6;
        super.onLayout(z, i, i2, i3, i4);
        WindowInsetsCompat windowInsetsCompat = this.f1213d;
        if (windowInsetsCompat != null) {
            int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                if (!ViewCompat.getFitsSystemWindows(childAt) && childAt.getTop() < systemWindowInsetTop) {
                    ViewCompat.offsetTopAndBottom(childAt, systemWindowInsetTop);
                }
            }
        }
        if (this.f1224p && (view = this.f1218j) != null) {
            boolean z2 = true;
            this.f1225q = ViewCompat.isAttachedToWindow(view) && this.f1218j.getVisibility() == 0;
            if (this.f1225q) {
                if (ViewCompat.getLayoutDirection(this) != 1) {
                    z2 = false;
                }
                View view2 = this.f1217i;
                if (view2 == null) {
                    view2 = this.f1216h;
                }
                int b = m71516b(view2);
                ViewGroupUtils.getDescendantRect(this, this.f1218j, this.f1223o);
                C0429d dVar = this.f1210a;
                int i8 = this.f1223o.left;
                if (z2) {
                    i5 = this.f1216h.getTitleMarginEnd();
                } else {
                    i5 = this.f1216h.getTitleMarginStart();
                }
                int i9 = i8 + i5;
                int titleMarginTop = this.f1223o.top + b + this.f1216h.getTitleMarginTop();
                int i10 = this.f1223o.right;
                if (z2) {
                    i6 = this.f1216h.getTitleMarginStart();
                } else {
                    i6 = this.f1216h.getTitleMarginEnd();
                }
                dVar.m71254b(i9, titleMarginTop, i10 + i6, (this.f1223o.bottom + b) - this.f1216h.getTitleMarginBottom());
                this.f1210a.m71266a(z2 ? this.f1221m : this.f1219k, this.f1223o.top + this.f1220l, (i3 - i) - (z2 ? this.f1219k : this.f1221m), (i4 - i2) - this.f1222n);
                this.f1210a.m71233j();
            }
        }
        int childCount2 = getChildCount();
        for (int i11 = 0; i11 < childCount2; i11++) {
            m71519a(getChildAt(i11)).m71141a();
        }
        if (this.f1216h != null) {
            if (this.f1224p && TextUtils.isEmpty(this.f1210a.m71232k())) {
                this.f1210a.m71259a(this.f1216h.getTitle());
            }
            View view3 = this.f1217i;
            if (view3 == null || view3 == this) {
                setMinimumHeight(m71510e(this.f1216h));
            } else {
                setMinimumHeight(m71510e(view3));
            }
        }
        m71515c();
    }

    /* renamed from: e */
    private static int m71510e(@AbstractC0208af View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: a */
    static C0452m m71519a(View view) {
        C0452m mVar = (C0452m) view.getTag(C0318R.C0321id.view_offset_helper);
        if (mVar != null) {
            return mVar;
        }
        C0452m mVar2 = new C0452m(view);
        view.setTag(C0318R.C0321id.view_offset_helper, mVar2);
        return mVar2;
    }

    public void setTitle(@AbstractC0209ag CharSequence charSequence) {
        this.f1210a.m71259a(charSequence);
    }

    @AbstractC0209ag
    public CharSequence getTitle() {
        if (this.f1224p) {
            return this.f1210a.m71232k();
        }
        return null;
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.f1224p) {
            this.f1224p = z;
            m71511e();
            requestLayout();
        }
    }

    /* renamed from: a */
    public boolean m71522a() {
        return this.f1224p;
    }

    public void setScrimsShown(boolean z) {
        setScrimsShown(z, ViewCompat.isLaidOut(this) && !isInEditMode());
    }

    public void setScrimsShown(boolean z, boolean z2) {
        if (this.f1228t != z) {
            int i = 255;
            if (z2) {
                if (!z) {
                    i = 0;
                }
                m71521a(i);
            } else {
                if (!z) {
                    i = 0;
                }
                setScrimAlpha(i);
            }
            this.f1228t = z;
        }
    }

    /* renamed from: a */
    private void m71521a(int i) {
        m71513d();
        ValueAnimator valueAnimator = this.f1229u;
        if (valueAnimator == null) {
            this.f1229u = new ValueAnimator();
            this.f1229u.setDuration(this.f1230v);
            this.f1229u.setInterpolator(i > this.f1227s ? C0426a.f1476c : C0426a.f1477d);
            this.f1229u.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.CollapsingToolbarLayout.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                }
            });
        } else if (valueAnimator.isRunning()) {
            this.f1229u.cancel();
        }
        this.f1229u.setIntValues(this.f1227s, i);
        this.f1229u.start();
    }

    void setScrimAlpha(int i) {
        Toolbar toolbar;
        if (i != this.f1227s) {
            if (!(this.f1226r == null || (toolbar = this.f1216h) == null)) {
                ViewCompat.postInvalidateOnAnimation(toolbar);
            }
            this.f1227s = i;
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    int getScrimAlpha() {
        return this.f1227s;
    }

    public void setContentScrim(@AbstractC0209ag Drawable drawable) {
        Drawable drawable2 = this.f1226r;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f1226r = drawable3;
            Drawable drawable4 = this.f1226r;
            if (drawable4 != null) {
                drawable4.setBounds(0, 0, getWidth(), getHeight());
                this.f1226r.setCallback(this);
                this.f1226r.setAlpha(this.f1227s);
            }
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    public void setContentScrimColor(@AbstractC0237k int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(@AbstractC0242p int i) {
        setContentScrim(ContextCompat.getDrawable(getContext(), i));
    }

    @AbstractC0209ag
    public Drawable getContentScrim() {
        return this.f1226r;
    }

    public void setStatusBarScrim(@AbstractC0209ag Drawable drawable) {
        Drawable drawable2 = this.f1211b;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f1211b = drawable3;
            Drawable drawable4 = this.f1211b;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.f1211b.setState(getDrawableState());
                }
                DrawableCompat.setLayoutDirection(this.f1211b, ViewCompat.getLayoutDirection(this));
                this.f1211b.setVisible(getVisibility() == 0, false);
                this.f1211b.setCallback(this);
                this.f1211b.setAlpha(this.f1227s);
            }
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1211b;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f1226r;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        C0429d dVar = this.f1210a;
        if (dVar != null) {
            z |= dVar.m71258a(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1226r || drawable == this.f1211b;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f1211b;
        if (!(drawable == null || drawable.isVisible() == z)) {
            this.f1211b.setVisible(z, false);
        }
        Drawable drawable2 = this.f1226r;
        if (drawable2 != null && drawable2.isVisible() != z) {
            this.f1226r.setVisible(z, false);
        }
    }

    public void setStatusBarScrimColor(@AbstractC0237k int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(@AbstractC0242p int i) {
        setStatusBarScrim(ContextCompat.getDrawable(getContext(), i));
    }

    @AbstractC0209ag
    public Drawable getStatusBarScrim() {
        return this.f1211b;
    }

    public void setCollapsedTitleTextAppearance(@AbstractC0221aq int i) {
        this.f1210a.m71247c(i);
    }

    public void setCollapsedTitleTextColor(@AbstractC0237k int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextColor(@AbstractC0208af ColorStateList colorStateList) {
        this.f1210a.m71265a(colorStateList);
    }

    public void setCollapsedTitleGravity(int i) {
        this.f1210a.m71255b(i);
    }

    public int getCollapsedTitleGravity() {
        return this.f1210a.m71249c();
    }

    public void setExpandedTitleTextAppearance(@AbstractC0221aq int i) {
        this.f1210a.m71243d(i);
    }

    public void setExpandedTitleColor(@AbstractC0237k int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleTextColor(@AbstractC0208af ColorStateList colorStateList) {
        this.f1210a.m71253b(colorStateList);
    }

    public void setExpandedTitleGravity(int i) {
        this.f1210a.m71268a(i);
    }

    public int getExpandedTitleGravity() {
        return this.f1210a.m71257b();
    }

    public void setCollapsedTitleTypeface(@AbstractC0209ag Typeface typeface) {
        this.f1210a.m71262a(typeface);
    }

    @AbstractC0208af
    public Typeface getCollapsedTitleTypeface() {
        return this.f1210a.m71245d();
    }

    public void setExpandedTitleTypeface(@AbstractC0209ag Typeface typeface) {
        this.f1210a.m71252b(typeface);
    }

    @AbstractC0208af
    public Typeface getExpandedTitleTypeface() {
        return this.f1210a.m71242e();
    }

    public void setExpandedTitleMargin(int i, int i2, int i3, int i4) {
        this.f1219k = i;
        this.f1220l = i2;
        this.f1221m = i3;
        this.f1222n = i4;
        requestLayout();
    }

    public int getExpandedTitleMarginStart() {
        return this.f1219k;
    }

    public void setExpandedTitleMarginStart(int i) {
        this.f1219k = i;
        requestLayout();
    }

    public int getExpandedTitleMarginTop() {
        return this.f1220l;
    }

    public void setExpandedTitleMarginTop(int i) {
        this.f1220l = i;
        requestLayout();
    }

    public int getExpandedTitleMarginEnd() {
        return this.f1221m;
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.f1221m = i;
        requestLayout();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f1222n;
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.f1222n = i;
        requestLayout();
    }

    public void setScrimVisibleHeightTrigger(@AbstractC0250x(m72204a = 0) int i) {
        if (this.f1231w != i) {
            this.f1231w = i;
            m71515c();
        }
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.f1231w;
        if (i >= 0) {
            return i;
        }
        WindowInsetsCompat windowInsetsCompat = this.f1213d;
        int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
        int minimumHeight = ViewCompat.getMinimumHeight(this);
        if (minimumHeight > 0) {
            return Math.min((minimumHeight * 2) + systemWindowInsetTop, getHeight());
        }
        return getHeight() / 3;
    }

    public void setScrimAnimationDuration(@AbstractC0250x(m72204a = 0) long j) {
        this.f1230v = j;
    }

    public long getScrimAnimationDuration() {
        return this.f1230v;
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

    /* loaded from: classes3.dex */
    public static class LayoutParams extends FrameLayout.LayoutParams {

        /* renamed from: a */
        public static final int f1235a = 0;

        /* renamed from: b */
        public static final int f1236b = 1;

        /* renamed from: c */
        public static final int f1237c = 2;

        /* renamed from: f */
        private static final float f1238f = 0.5f;

        /* renamed from: d */
        int f1239d;

        /* renamed from: e */
        float f1240e;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: android.support.design.widget.CollapsingToolbarLayout$LayoutParams$a */
        /* loaded from: classes3.dex */
        @interface AbstractC0385a {
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1239d = 0;
            this.f1240e = 0.5f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.CollapsingToolbarLayout_Layout);
            this.f1239d = obtainStyledAttributes.getInt(C0318R.styleable.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            m71508a(obtainStyledAttributes.getFloat(C0318R.styleable.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f1239d = 0;
            this.f1240e = 0.5f;
        }

        public LayoutParams(int i, int i2, int i3) {
            super(i, i2, i3);
            this.f1239d = 0;
            this.f1240e = 0.5f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1239d = 0;
            this.f1240e = 0.5f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1239d = 0;
            this.f1240e = 0.5f;
        }

        @AbstractC0213ak(m72229a = 19)
        public LayoutParams(FrameLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1239d = 0;
            this.f1240e = 0.5f;
        }

        /* renamed from: a */
        public void m71507a(int i) {
            this.f1239d = i;
        }

        /* renamed from: a */
        public int m71509a() {
            return this.f1239d;
        }

        /* renamed from: a */
        public void m71508a(float f) {
            this.f1240e = f;
        }

        /* renamed from: b */
        public float m71506b() {
            return this.f1240e;
        }
    }

    /* renamed from: c */
    final void m71515c() {
        if (this.f1226r != null || this.f1211b != null) {
            setScrimsShown(getHeight() + this.f1212c < getScrimVisibleHeightTrigger());
        }
    }

    /* renamed from: b */
    final int m71516b(View view) {
        return ((getHeight() - m71519a(view).m71136d()) - view.getHeight()) - ((LayoutParams) view.getLayoutParams()).bottomMargin;
    }

    /* renamed from: android.support.design.widget.CollapsingToolbarLayout$a */
    /* loaded from: classes3.dex */
    private class C0386a implements AppBarLayout.AbstractC0347a {
        C0386a() {
        }

        @Override // android.support.design.widget.AppBarLayout.AbstractC0347a
        public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f1212c = i;
            int systemWindowInsetTop = collapsingToolbarLayout.f1213d != null ? CollapsingToolbarLayout.this.f1213d.getSystemWindowInsetTop() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                C0452m a = CollapsingToolbarLayout.m71519a(childAt);
                int i3 = layoutParams.f1239d;
                if (i3 == 1) {
                    a.m71140a(MathUtils.clamp(-i, 0, CollapsingToolbarLayout.this.m71516b(childAt)));
                } else if (i3 == 2) {
                    a.m71140a(Math.round((-i) * layoutParams.f1240e));
                }
            }
            CollapsingToolbarLayout.this.m71515c();
            if (CollapsingToolbarLayout.this.f1211b != null && systemWindowInsetTop > 0) {
                ViewCompat.postInvalidateOnAnimation(CollapsingToolbarLayout.this);
            }
            CollapsingToolbarLayout.this.f1210a.m71248c(Math.abs(i) / ((CollapsingToolbarLayout.this.getHeight() - ViewCompat.getMinimumHeight(CollapsingToolbarLayout.this)) - systemWindowInsetTop));
        }
    }
}
