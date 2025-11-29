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
import androidx.core.p029f.MathUtils;
import androidx.core.p032h.ObjectsCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.C4209R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p222a.C4213a;

/* loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* renamed from: e */
    private static final int f23772e = 600;

    /* renamed from: a */
    final CollapsingTextHelper f23773a;

    /* renamed from: b */
    Drawable f23774b;

    /* renamed from: c */
    int f23775c;

    /* renamed from: d */
    WindowInsetsCompat f23776d;

    /* renamed from: f */
    private boolean f23777f;

    /* renamed from: g */
    private int f23778g;

    /* renamed from: h */
    private Toolbar f23779h;

    /* renamed from: i */
    private View f23780i;

    /* renamed from: j */
    private View f23781j;

    /* renamed from: k */
    private int f23782k;

    /* renamed from: l */
    private int f23783l;

    /* renamed from: m */
    private int f23784m;

    /* renamed from: n */
    private int f23785n;

    /* renamed from: o */
    private final Rect f23786o;

    /* renamed from: p */
    private boolean f23787p;

    /* renamed from: q */
    private boolean f23788q;

    /* renamed from: r */
    private Drawable f23789r;

    /* renamed from: s */
    private int f23790s;

    /* renamed from: t */
    private boolean f23791t;

    /* renamed from: u */
    private ValueAnimator f23792u;

    /* renamed from: v */
    private long f23793v;

    /* renamed from: w */
    private int f23794w;

    /* renamed from: x */
    private AppBarLayout.AbstractC4220b f23795x;

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23777f = true;
        this.f23786o = new Rect();
        this.f23794w = -1;
        this.f23773a = new CollapsingTextHelper(this);
        this.f23773a.m17329a(C4213a.f23707e);
        TypedArray a = ThemeEnforcement.m17220a(context, attributeSet, C4209R.styleable.CollapsingToolbarLayout, i, C4209R.style.Widget_Design_CollapsingToolbar, new int[0]);
        this.f23773a.m17332a(a.getInt(C4209R.styleable.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
        this.f23773a.m17318b(a.getInt(C4209R.styleable.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = a.getDimensionPixelSize(C4209R.styleable.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.f23785n = dimensionPixelSize;
        this.f23784m = dimensionPixelSize;
        this.f23783l = dimensionPixelSize;
        this.f23782k = dimensionPixelSize;
        if (a.hasValue(C4209R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.f23782k = a.getDimensionPixelSize(C4209R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if (a.hasValue(C4209R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.f23784m = a.getDimensionPixelSize(C4209R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if (a.hasValue(C4209R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.f23783l = a.getDimensionPixelSize(C4209R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if (a.hasValue(C4209R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.f23785n = a.getDimensionPixelSize(C4209R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        this.f23787p = a.getBoolean(C4209R.styleable.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(a.getText(C4209R.styleable.CollapsingToolbarLayout_title));
        this.f23773a.m17306d(C4209R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        this.f23773a.m17310c(C0060R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (a.hasValue(C4209R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            this.f23773a.m17306d(a.getResourceId(C4209R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if (a.hasValue(C4209R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            this.f23773a.m17310c(a.getResourceId(C4209R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        this.f23794w = a.getDimensionPixelSize(C4209R.styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        this.f23793v = a.getInt(C4209R.styleable.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        setContentScrim(a.getDrawable(C4209R.styleable.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(a.getDrawable(C4209R.styleable.CollapsingToolbarLayout_statusBarScrim));
        this.f23778g = a.getResourceId(C4209R.styleable.CollapsingToolbarLayout_toolbarId, -1);
        a.recycle();
        setWillNotDraw(false);
        ViewCompat.m39054a(this, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.appbar.CollapsingToolbarLayout.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat anVar) {
                return CollapsingToolbarLayout.this.m18017a(anVar);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            ViewCompat.m39004b(this, ViewCompat.m39097U((View) parent));
            if (this.f23795x == null) {
                this.f23795x = new C4223a();
            }
            ((AppBarLayout) parent).m18076a(this.f23795x);
            ViewCompat.m39098T(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.AbstractC4220b bVar = this.f23795x;
        if (bVar != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).m18070b(bVar);
        }
        super.onDetachedFromWindow();
    }

    /* renamed from: a */
    WindowInsetsCompat m18017a(WindowInsetsCompat anVar) {
        WindowInsetsCompat anVar2 = ViewCompat.m39097U(this) ? anVar : null;
        if (!ObjectsCompat.m39346a(this.f23776d, anVar2)) {
            this.f23776d = anVar2;
            requestLayout();
        }
        return anVar.m38528i();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m18011d();
        if (this.f23779h == null && (drawable = this.f23789r) != null && this.f23790s > 0) {
            drawable.mutate().setAlpha(this.f23790s);
            this.f23789r.draw(canvas);
        }
        if (this.f23787p && this.f23788q) {
            this.f23773a.m17327a(canvas);
        }
        if (this.f23774b != null && this.f23790s > 0) {
            WindowInsetsCompat anVar = this.f23776d;
            int b = anVar != null ? anVar.m38536b() : 0;
            if (b > 0) {
                this.f23774b.setBounds(0, -this.f23775c, getWidth(), b - this.f23775c);
                this.f23774b.mutate().setAlpha(this.f23790s);
                this.f23774b.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.f23789r == null || this.f23790s <= 0 || !m18012c(view)) {
            z = false;
        } else {
            this.f23789r.mutate().setAlpha(this.f23790s);
            this.f23789r.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.f23789r;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
        }
    }

    /* renamed from: d */
    private void m18011d() {
        if (this.f23777f) {
            Toolbar toolbar = null;
            this.f23779h = null;
            this.f23780i = null;
            int i = this.f23778g;
            if (i != -1) {
                this.f23779h = (Toolbar) findViewById(i);
                Toolbar toolbar2 = this.f23779h;
                if (toolbar2 != null) {
                    this.f23780i = m18010d(toolbar2);
                }
            }
            if (this.f23779h == null) {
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
                this.f23779h = toolbar;
            }
            m18009e();
            this.f23777f = false;
        }
    }

    /* renamed from: c */
    private boolean m18012c(View view) {
        View view2 = this.f23780i;
        if (view2 == null || view2 == this) {
            if (view == this.f23779h) {
                return true;
            }
        } else if (view == view2) {
            return true;
        }
        return false;
    }

    /* renamed from: d */
    private View m18010d(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return view;
    }

    /* renamed from: e */
    private void m18009e() {
        View view;
        if (!this.f23787p && (view = this.f23781j) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f23781j);
            }
        }
        if (this.f23787p && this.f23779h != null) {
            if (this.f23781j == null) {
                this.f23781j = new View(getContext());
            }
            if (this.f23781j.getParent() == null) {
                this.f23779h.addView(this.f23781j, -1, -1);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        m18011d();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        WindowInsetsCompat anVar = this.f23776d;
        int b = anVar != null ? anVar.m38536b() : 0;
        if (mode == 0 && b > 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + b, 1073741824));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        WindowInsetsCompat anVar = this.f23776d;
        if (anVar != null) {
            int b = anVar.m38536b();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!ViewCompat.m39097U(childAt) && childAt.getTop() < b) {
                    ViewCompat.m38957n(childAt, b);
                }
            }
        }
        if (this.f23787p && (view = this.f23781j) != null) {
            boolean z2 = true;
            this.f23788q = ViewCompat.m39031ak(view) && this.f23781j.getVisibility() == 0;
            if (this.f23788q) {
                if (ViewCompat.m38953p(this) != 1) {
                    z2 = false;
                }
                View view2 = this.f23780i;
                if (view2 == null) {
                    view2 = this.f23779h;
                }
                int b2 = m18014b(view2);
                DescendantOffsetUtils.m17282b(this, this.f23781j, this.f23786o);
                this.f23773a.m17317b(this.f23786o.left + (z2 ? this.f23779h.getTitleMarginEnd() : this.f23779h.getTitleMarginStart()), this.f23786o.top + b2 + this.f23779h.getTitleMarginTop(), this.f23786o.right + (z2 ? this.f23779h.getTitleMarginStart() : this.f23779h.getTitleMarginEnd()), (this.f23786o.bottom + b2) - this.f23779h.getTitleMarginBottom());
                this.f23773a.m17330a(z2 ? this.f23784m : this.f23782k, this.f23786o.top + this.f23783l, (i3 - i) - (z2 ? this.f23782k : this.f23784m), (i4 - i2) - this.f23785n);
                this.f23773a.m17293m();
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            m18019a(getChildAt(i6)).m17978a();
        }
        if (this.f23779h != null) {
            if (this.f23787p && TextUtils.isEmpty(this.f23773a.m17292n())) {
                setTitle(this.f23779h.getTitle());
            }
            View view3 = this.f23780i;
            if (view3 == null || view3 == this) {
                setMinimumHeight(m18008e(this.f23779h));
            } else {
                setMinimumHeight(m18008e(view3));
            }
        }
        m18013c();
    }

    /* renamed from: e */
    private static int m18008e(@NonNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: a */
    static ViewOffsetHelper m18019a(View view) {
        ViewOffsetHelper aVar = (ViewOffsetHelper) view.getTag(C4209R.C4211id.view_offset_helper);
        if (aVar != null) {
            return aVar;
        }
        ViewOffsetHelper aVar2 = new ViewOffsetHelper(view);
        view.setTag(C4209R.C4211id.view_offset_helper, aVar2);
        return aVar2;
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.f23773a.m17322a(charSequence);
        m18007f();
    }

    @Nullable
    public CharSequence getTitle() {
        if (this.f23787p) {
            return this.f23773a.m17292n();
        }
        return null;
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.f23787p) {
            this.f23787p = z;
            m18007f();
            m18009e();
            requestLayout();
        }
    }

    /* renamed from: a */
    public boolean m18022a() {
        return this.f23787p;
    }

    public void setScrimsShown(boolean z) {
        m18016a(z, ViewCompat.m39035ag(this) && !isInEditMode());
    }

    /* renamed from: a */
    public void m18016a(boolean z, boolean z2) {
        if (this.f23791t != z) {
            int i = 255;
            if (z2) {
                if (!z) {
                    i = 0;
                }
                m18021a(i);
            } else {
                if (!z) {
                    i = 0;
                }
                setScrimAlpha(i);
            }
            this.f23791t = z;
        }
    }

    /* renamed from: a */
    private void m18021a(int i) {
        m18011d();
        ValueAnimator valueAnimator = this.f23792u;
        if (valueAnimator == null) {
            this.f23792u = new ValueAnimator();
            this.f23792u.setDuration(this.f23793v);
            this.f23792u.setInterpolator(i > this.f23790s ? C4213a.f23705c : C4213a.f23706d);
            this.f23792u.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.CollapsingToolbarLayout.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                }
            });
        } else if (valueAnimator.isRunning()) {
            this.f23792u.cancel();
        }
        this.f23792u.setIntValues(this.f23790s, i);
        this.f23792u.start();
    }

    void setScrimAlpha(int i) {
        Toolbar toolbar;
        if (i != this.f23790s) {
            if (!(this.f23789r == null || (toolbar = this.f23779h) == null)) {
                ViewCompat.m38979h(toolbar);
            }
            this.f23790s = i;
            ViewCompat.m38979h(this);
        }
    }

    int getScrimAlpha() {
        return this.f23790s;
    }

    public void setContentScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f23789r;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f23789r = drawable3;
            Drawable drawable4 = this.f23789r;
            if (drawable4 != null) {
                drawable4.setBounds(0, 0, getWidth(), getHeight());
                this.f23789r.setCallback(this);
                this.f23789r.setAlpha(this.f23790s);
            }
            ViewCompat.m38979h(this);
        }
    }

    public void setContentScrimColor(@ColorInt int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(@DrawableRes int i) {
        setContentScrim(ContextCompat.m39737a(getContext(), i));
    }

    @Nullable
    public Drawable getContentScrim() {
        return this.f23789r;
    }

    public void setStatusBarScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f23774b;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f23774b = drawable3;
            Drawable drawable4 = this.f23774b;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.f23774b.setState(getDrawableState());
                }
                DrawableCompat.m39481b(this.f23774b, ViewCompat.m38953p(this));
                this.f23774b.setVisible(getVisibility() == 0, false);
                this.f23774b.setCallback(this);
                this.f23774b.setAlpha(this.f23790s);
            }
            ViewCompat.m38979h(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f23774b;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f23789r;
        if (drawable2 != null && drawable2.isStateful()) {
            z |= drawable2.setState(drawableState);
        }
        CollapsingTextHelper cVar = this.f23773a;
        if (cVar != null) {
            z |= cVar.m17321a(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f23789r || drawable == this.f23774b;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f23774b;
        if (!(drawable == null || drawable.isVisible() == z)) {
            this.f23774b.setVisible(z, false);
        }
        Drawable drawable2 = this.f23789r;
        if (drawable2 != null && drawable2.isVisible() != z) {
            this.f23789r.setVisible(z, false);
        }
    }

    public void setStatusBarScrimColor(@ColorInt int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(@DrawableRes int i) {
        setStatusBarScrim(ContextCompat.m39737a(getContext(), i));
    }

    @Nullable
    public Drawable getStatusBarScrim() {
        return this.f23774b;
    }

    public void setCollapsedTitleTextAppearance(@StyleRes int i) {
        this.f23773a.m17310c(i);
    }

    public void setCollapsedTitleTextColor(@ColorInt int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f23773a.m17328a(colorStateList);
    }

    public void setCollapsedTitleGravity(int i) {
        this.f23773a.m17318b(i);
    }

    public int getCollapsedTitleGravity() {
        return this.f23773a.m17305e();
    }

    public void setExpandedTitleTextAppearance(@StyleRes int i) {
        this.f23773a.m17306d(i);
    }

    public void setExpandedTitleColor(@ColorInt int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f23773a.m17315b(colorStateList);
    }

    public void setExpandedTitleGravity(int i) {
        this.f23773a.m17332a(i);
    }

    public int getExpandedTitleGravity() {
        return this.f23773a.m17308d();
    }

    public void setCollapsedTitleTypeface(@Nullable Typeface typeface) {
        this.f23773a.m17324a(typeface);
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        return this.f23773a.m17302f();
    }

    public void setExpandedTitleTypeface(@Nullable Typeface typeface) {
        this.f23773a.m17314b(typeface);
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        return this.f23773a.m17300g();
    }

    /* renamed from: a */
    public void m18020a(int i, int i2, int i3, int i4) {
        this.f23782k = i;
        this.f23783l = i2;
        this.f23784m = i3;
        this.f23785n = i4;
        requestLayout();
    }

    public int getExpandedTitleMarginStart() {
        return this.f23782k;
    }

    public void setExpandedTitleMarginStart(int i) {
        this.f23782k = i;
        requestLayout();
    }

    public int getExpandedTitleMarginTop() {
        return this.f23783l;
    }

    public void setExpandedTitleMarginTop(int i) {
        this.f23783l = i;
        requestLayout();
    }

    public int getExpandedTitleMarginEnd() {
        return this.f23784m;
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.f23784m = i;
        requestLayout();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f23785n;
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.f23785n = i;
        requestLayout();
    }

    public void setScrimVisibleHeightTrigger(@IntRange(from = 0) int i) {
        if (this.f23794w != i) {
            this.f23794w = i;
            m18013c();
        }
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.f23794w;
        if (i >= 0) {
            return i;
        }
        WindowInsetsCompat anVar = this.f23776d;
        int b = anVar != null ? anVar.m38536b() : 0;
        int E = ViewCompat.m39113E(this);
        if (E > 0) {
            return Math.min((E * 2) + b, getHeight());
        }
        return getHeight() / 3;
    }

    public void setScrimAnimationDuration(@IntRange(from = 0) long j) {
        this.f23793v = j;
    }

    public long getScrimAnimationDuration() {
        return this.f23793v;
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
        public static final int f23798a = 0;

        /* renamed from: b */
        public static final int f23799b = 1;

        /* renamed from: c */
        public static final int f23800c = 2;

        /* renamed from: f */
        private static final float f23801f = 0.5f;

        /* renamed from: d */
        int f23802d;

        /* renamed from: e */
        float f23803e;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f23802d = 0;
            this.f23803e = 0.5f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4209R.styleable.CollapsingToolbarLayout_Layout);
            this.f23802d = obtainStyledAttributes.getInt(C4209R.styleable.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            m18005a(obtainStyledAttributes.getFloat(C4209R.styleable.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f23802d = 0;
            this.f23803e = 0.5f;
        }

        public LayoutParams(int i, int i2, int i3) {
            super(i, i2, i3);
            this.f23802d = 0;
            this.f23803e = 0.5f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f23802d = 0;
            this.f23803e = 0.5f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f23802d = 0;
            this.f23803e = 0.5f;
        }

        @RequiresApi(19)
        public LayoutParams(FrameLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f23802d = 0;
            this.f23803e = 0.5f;
        }

        /* renamed from: a */
        public void m18004a(int i) {
            this.f23802d = i;
        }

        /* renamed from: a */
        public int m18006a() {
            return this.f23802d;
        }

        /* renamed from: a */
        public void m18005a(float f) {
            this.f23803e = f;
        }

        /* renamed from: b */
        public float m18003b() {
            return this.f23803e;
        }
    }

    /* renamed from: c */
    final void m18013c() {
        if (this.f23789r != null || this.f23774b != null) {
            setScrimsShown(getHeight() + this.f23775c < getScrimVisibleHeightTrigger());
        }
    }

    /* renamed from: b */
    final int m18014b(View view) {
        return ((getHeight() - m18019a(view).m17973d()) - view.getHeight()) - ((LayoutParams) view.getLayoutParams()).bottomMargin;
    }

    /* renamed from: f */
    private void m18007f() {
        setContentDescription(getTitle());
    }

    /* renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$a */
    /* loaded from: classes.dex */
    private class C4223a implements AppBarLayout.AbstractC4220b {
        C4223a() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4220b, com.google.android.material.appbar.AppBarLayout.AbstractC4219a
        /* renamed from: a */
        public void mo5800a(AppBarLayout appBarLayout, int i) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f23775c = i;
            int b = collapsingToolbarLayout.f23776d != null ? CollapsingToolbarLayout.this.f23776d.m38536b() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                ViewOffsetHelper a = CollapsingToolbarLayout.m18019a(childAt);
                switch (layoutParams.f23802d) {
                    case 1:
                        a.m17977a(MathUtils.m39564a(-i, 0, CollapsingToolbarLayout.this.m18014b(childAt)));
                        break;
                    case 2:
                        a.m17977a(Math.round((-i) * layoutParams.f23803e));
                        break;
                }
            }
            CollapsingToolbarLayout.this.m18013c();
            if (CollapsingToolbarLayout.this.f23774b != null && b > 0) {
                ViewCompat.m38979h(CollapsingToolbarLayout.this);
            }
            CollapsingToolbarLayout.this.f23773a.m17311c(Math.abs(i) / ((CollapsingToolbarLayout.this.getHeight() - ViewCompat.m39113E(CollapsingToolbarLayout.this)) - b));
        }
    }
}
