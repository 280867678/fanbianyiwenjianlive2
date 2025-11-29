package com.one.cucumber.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.p019v4.util.Pools;
import android.support.p019v4.view.GravityCompat;
import android.support.p019v4.view.PagerAdapter;
import android.support.p019v4.view.PointerIconCompat;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.ViewPager;
import android.support.p019v4.widget.TextViewCompat;
import android.support.p022v7.app.ActionBar;
import android.support.p022v7.appcompat.C0865R;
import android.support.p022v7.content.res.AppCompatResources;
import android.support.p022v7.widget.TooltipCompat;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

@ViewPager.DecorView
/* loaded from: classes4.dex */
public class FixTabLayout extends HorizontalScrollView {

    /* renamed from: a */
    static final int f37206a = 8;

    /* renamed from: b */
    static final int f37207b = 16;

    /* renamed from: c */
    static final int f37208c = 24;

    /* renamed from: d */
    public static final int f37209d = 0;

    /* renamed from: e */
    public static final int f37210e = 1;

    /* renamed from: f */
    public static final int f37211f = 0;

    /* renamed from: g */
    public static final int f37212g = 1;

    /* renamed from: u */
    private static final int f37213u = 72;

    /* renamed from: v */
    private static final int f37214v = -1;

    /* renamed from: w */
    private static final int f37215w = 48;

    /* renamed from: x */
    private static final int f37216x = 56;

    /* renamed from: y */
    private static final int f37217y = 300;

    /* renamed from: z */
    private static final Pools.Pool<C10924e> f37218z = new Pools.SynchronizedPool(16);

    /* renamed from: A */
    private final ArrayList<C10924e> f37219A;

    /* renamed from: B */
    private C10924e f37220B;

    /* renamed from: C */
    private final SlidingTabStrip f37221C;

    /* renamed from: D */
    private final int f37222D;

    /* renamed from: E */
    private final int f37223E;

    /* renamed from: F */
    private final int f37224F;

    /* renamed from: G */
    private int f37225G;

    /* renamed from: H */
    private AbstractC10922c f37226H;

    /* renamed from: I */
    private final ArrayList<AbstractC10922c> f37227I;

    /* renamed from: J */
    private AbstractC10922c f37228J;

    /* renamed from: K */
    private ValueAnimator f37229K;

    /* renamed from: L */
    private PagerAdapter f37230L;

    /* renamed from: M */
    private DataSetObserver f37231M;

    /* renamed from: N */
    private TabLayoutOnPageChangeListener f37232N;

    /* renamed from: O */
    private C10920a f37233O;

    /* renamed from: P */
    private boolean f37234P;

    /* renamed from: Q */
    private final Pools.Pool<TabView> f37235Q;

    /* renamed from: h */
    int f37236h;

    /* renamed from: i */
    int f37237i;

    /* renamed from: j */
    int f37238j;

    /* renamed from: k */
    int f37239k;

    /* renamed from: l */
    int f37240l;

    /* renamed from: m */
    ColorStateList f37241m;

    /* renamed from: n */
    float f37242n;

    /* renamed from: o */
    float f37243o;

    /* renamed from: p */
    final int f37244p;

    /* renamed from: q */
    int f37245q;

    /* renamed from: r */
    int f37246r;

    /* renamed from: s */
    int f37247s;

    /* renamed from: t */
    ViewPager f37248t;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: com.one.cucumber.widget.FixTabLayout$b */
    /* loaded from: classes3.dex */
    public @interface AbstractC10921b {
    }

    /* renamed from: com.one.cucumber.widget.FixTabLayout$c */
    /* loaded from: classes4.dex */
    public interface AbstractC10922c {
        /* renamed from: a */
        void mo35377a(C10924e eVar);

        /* renamed from: b */
        void mo35376b(C10924e eVar);

        /* renamed from: c */
        void mo35375c(C10924e eVar);
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: com.one.cucumber.widget.FixTabLayout$f */
    /* loaded from: classes3.dex */
    public @interface AbstractC10925f {
    }

    public FixTabLayout(Context context) {
        this(context, null);
    }

    public FixTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Finally extract failed */
    public FixTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f37219A = new ArrayList<>();
        this.f37245q = Integer.MAX_VALUE;
        this.f37227I = new ArrayList<>();
        this.f37235Q = new Pools.SimplePool(12);
        C11132x.m34554a(context);
        setHorizontalScrollBarEnabled(false);
        this.f37221C = new SlidingTabStrip(context);
        super.addView(this.f37221C, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.TabLayout, i, C0318R.style.Widget_Design_TabLayout);
        this.f37221C.m35406c(obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.TabLayout_tabIndicatorHeight, 0));
        this.f37221C.m35413a(obtainStyledAttributes.getColor(C0318R.styleable.TabLayout_tabIndicatorColor, 0));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.TabLayout_tabPadding, 0);
        this.f37239k = dimensionPixelSize;
        this.f37238j = dimensionPixelSize;
        this.f37237i = dimensionPixelSize;
        this.f37236h = dimensionPixelSize;
        this.f37236h = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.TabLayout_tabPaddingStart, this.f37236h);
        this.f37237i = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.TabLayout_tabPaddingTop, this.f37237i);
        this.f37238j = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.TabLayout_tabPaddingEnd, this.f37238j);
        this.f37239k = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.TabLayout_tabPaddingBottom, this.f37239k);
        this.f37240l = obtainStyledAttributes.getResourceId(C0318R.styleable.TabLayout_tabTextAppearance, C0318R.style.TextAppearance_Design_Tab);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(this.f37240l, C0865R.styleable.TextAppearance);
        try {
            this.f37242n = obtainStyledAttributes2.getDimensionPixelSize(C0865R.styleable.TextAppearance_android_textSize, 0);
            this.f37241m = obtainStyledAttributes2.getColorStateList(C0865R.styleable.TextAppearance_android_textColor);
            obtainStyledAttributes2.recycle();
            if (obtainStyledAttributes.hasValue(C0318R.styleable.TabLayout_tabTextColor)) {
                this.f37241m = obtainStyledAttributes.getColorStateList(C0318R.styleable.TabLayout_tabTextColor);
            }
            if (obtainStyledAttributes.hasValue(C0318R.styleable.TabLayout_tabSelectedTextColor)) {
                this.f37241m = m35445a(this.f37241m.getDefaultColor(), obtainStyledAttributes.getColor(C0318R.styleable.TabLayout_tabSelectedTextColor, 0));
            }
            this.f37222D = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.TabLayout_tabMinWidth, -1);
            this.f37223E = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.TabLayout_tabMaxWidth, -1);
            this.f37244p = obtainStyledAttributes.getResourceId(C0318R.styleable.TabLayout_tabBackground, 0);
            this.f37225G = obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.TabLayout_tabContentStart, 0);
            this.f37247s = obtainStyledAttributes.getInt(C0318R.styleable.TabLayout_tabMode, 1);
            this.f37246r = obtainStyledAttributes.getInt(C0318R.styleable.TabLayout_tabGravity, 0);
            obtainStyledAttributes.recycle();
            Resources resources = getResources();
            this.f37243o = resources.getDimensionPixelSize(C0318R.dimen.design_tab_text_size_2line);
            this.f37224F = resources.getDimensionPixelSize(C0318R.dimen.design_tab_scrollable_min_width);
            m35416h();
        } catch (Throwable th) {
            obtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public void setSelectedTabIndicatorColor(@AbstractC0237k int i) {
        this.f37221C.m35413a(i);
    }

    public void setSelectedTabIndicatorWidth(int i) {
        this.f37221C.m35409b(i);
    }

    public void setSelectedTabIndicatorHeight(int i) {
        this.f37221C.m35406c(i);
    }

    public SlidingTabStrip getTabStrip() {
        return this.f37221C;
    }

    public void setScrollPosition(int i, float f, boolean z) {
        m35446a(i, f, z, true);
    }

    /* renamed from: a */
    void m35446a(int i, float f, boolean z, boolean z2) {
        int round = Math.round(i + f);
        if (round >= 0 && round < this.f37221C.getChildCount()) {
            if (z2) {
                this.f37221C.m35412a(i, f);
            }
            ValueAnimator valueAnimator = this.f37229K;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f37229K.cancel();
            }
            scrollTo(m35447a(i, f), 0);
            if (z) {
                setSelectedTabView(round);
            }
        }
    }

    private float getScrollPosition() {
        return this.f37221C.m35410b();
    }

    /* renamed from: a */
    public void m35440a(@AbstractC0208af C10924e eVar) {
        m35437a(eVar, this.f37219A.isEmpty());
    }

    /* renamed from: a */
    public void m35439a(@AbstractC0208af C10924e eVar, int i) {
        m35438a(eVar, i, this.f37219A.isEmpty());
    }

    /* renamed from: a */
    public void m35437a(@AbstractC0208af C10924e eVar, boolean z) {
        m35438a(eVar, this.f37219A.size(), z);
    }

    /* renamed from: a */
    public void m35438a(@AbstractC0208af C10924e eVar, int i, boolean z) {
        if (eVar.f37282b == this) {
            m35431b(eVar, i);
            m35421e(eVar);
            if (z) {
                eVar.m35382f();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    /* renamed from: a */
    private void m35436a(@AbstractC0208af TabItem tabItem) {
        C10924e b = m35434b();
        if (tabItem.f37613a != null) {
            b.m35393a(tabItem.f37613a);
        }
        if (tabItem.f37614b != null) {
            b.m35395a(tabItem.f37614b);
        }
        if (tabItem.f37615c != 0) {
            b.m35396a(tabItem.f37615c);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            b.m35389b(tabItem.getContentDescription());
        }
        m35440a(b);
    }

    @Deprecated
    public void setOnTabSelectedListener(@AbstractC0209ag AbstractC10922c cVar) {
        AbstractC10922c cVar2 = this.f37226H;
        if (cVar2 != null) {
            removeOnTabSelectedListener(cVar2);
        }
        this.f37226H = cVar;
        if (cVar != null) {
            addOnTabSelectedListener(cVar);
        }
    }

    public void addOnTabSelectedListener(@AbstractC0208af AbstractC10922c cVar) {
        if (!this.f37227I.contains(cVar)) {
            this.f37227I.add(cVar);
        }
    }

    public void removeOnTabSelectedListener(@AbstractC0208af AbstractC10922c cVar) {
        this.f37227I.remove(cVar);
    }

    /* renamed from: a */
    public void m35449a() {
        this.f37227I.clear();
    }

    @AbstractC0208af
    /* renamed from: b */
    public C10924e m35434b() {
        C10924e acquire = f37218z.acquire();
        if (acquire == null) {
            acquire = new C10924e();
        }
        acquire.f37282b = this;
        acquire.f37283c = m35424d(acquire);
        return acquire;
    }

    public int getTabCount() {
        return this.f37219A.size();
    }

    @AbstractC0209ag
    /* renamed from: a */
    public C10924e m35448a(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return this.f37219A.get(i);
    }

    public int getSelectedTabPosition() {
        C10924e eVar = this.f37220B;
        if (eVar != null) {
            return eVar.m35386d();
        }
        return -1;
    }

    /* renamed from: b */
    public void m35432b(C10924e eVar) {
        if (eVar.f37282b == this) {
            m35433b(eVar.m35386d());
            return;
        }
        throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
    }

    /* renamed from: b */
    public void m35433b(int i) {
        C10924e eVar = this.f37220B;
        int d = eVar != null ? eVar.m35386d() : 0;
        m35425d(i);
        C10924e remove = this.f37219A.remove(i);
        if (remove != null) {
            remove.m35378j();
            f37218z.release(remove);
        }
        int size = this.f37219A.size();
        for (int i2 = i; i2 < size; i2++) {
            this.f37219A.get(i2).m35390b(i2);
        }
        if (d == i) {
            m35427c(this.f37219A.isEmpty() ? null : this.f37219A.get(Math.max(0, i - 1)));
        }
    }

    /* renamed from: c */
    public void m35429c() {
        for (int childCount = this.f37221C.getChildCount() - 1; childCount >= 0; childCount--) {
            m35425d(childCount);
        }
        Iterator<C10924e> it2 = this.f37219A.iterator();
        while (it2.hasNext()) {
            C10924e next = it2.next();
            it2.remove();
            next.m35378j();
            f37218z.release(next);
        }
        this.f37220B = null;
    }

    public void setTabMode(int i) {
        if (i != this.f37247s) {
            this.f37247s = i;
            m35416h();
        }
    }

    public int getTabMode() {
        return this.f37247s;
    }

    public void setTabGravity(int i) {
        if (this.f37246r != i) {
            this.f37246r = i;
            m35416h();
        }
    }

    public int getTabGravity() {
        return this.f37246r;
    }

    public void setTabTextColors(@AbstractC0209ag ColorStateList colorStateList) {
        if (this.f37241m != colorStateList) {
            this.f37241m = colorStateList;
            m35423e();
        }
    }

    @AbstractC0209ag
    public ColorStateList getTabTextColors() {
        return this.f37241m;
    }

    public void setTabTextColors(int i, int i2) {
        setTabTextColors(m35445a(i, i2));
    }

    public void setupWithViewPager(@AbstractC0209ag ViewPager viewPager) {
        setupWithViewPager(viewPager, true);
    }

    public void setupWithViewPager(@AbstractC0209ag ViewPager viewPager, boolean z) {
        m35443a(viewPager, z, false);
    }

    /* renamed from: a */
    private void m35443a(@AbstractC0209ag ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.f37248t;
        if (viewPager2 != null) {
            TabLayoutOnPageChangeListener tabLayoutOnPageChangeListener = this.f37232N;
            if (tabLayoutOnPageChangeListener != null) {
                viewPager2.removeOnPageChangeListener(tabLayoutOnPageChangeListener);
            }
            C10920a aVar = this.f37233O;
            if (aVar != null) {
                this.f37248t.removeOnAdapterChangeListener(aVar);
            }
        }
        AbstractC10922c cVar = this.f37228J;
        if (cVar != null) {
            removeOnTabSelectedListener(cVar);
            this.f37228J = null;
        }
        if (viewPager != null) {
            this.f37248t = viewPager;
            if (this.f37232N == null) {
                this.f37232N = new TabLayoutOnPageChangeListener(this);
            }
            this.f37232N.m35405a();
            viewPager.addOnPageChangeListener(this.f37232N);
            this.f37228J = new C10926g(viewPager);
            addOnTabSelectedListener(this.f37228J);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                m35444a(adapter, z);
            }
            if (this.f37233O == null) {
                this.f37233O = new C10920a();
            }
            this.f37233O.m35398a(z);
            viewPager.addOnAdapterChangeListener(this.f37233O);
            setScrollPosition(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f37248t = null;
            m35444a((PagerAdapter) null, false);
        }
        this.f37234P = z2;
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@AbstractC0209ag PagerAdapter pagerAdapter) {
        m35444a(pagerAdapter, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f37248t == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m35443a((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f37234P) {
            setupWithViewPager(null);
            this.f37234P = false;
        }
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f37221C.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    /* renamed from: a */
    void m35444a(@AbstractC0209ag PagerAdapter pagerAdapter, boolean z) {
        DataSetObserver dataSetObserver;
        PagerAdapter pagerAdapter2 = this.f37230L;
        if (!(pagerAdapter2 == null || (dataSetObserver = this.f37231M) == null)) {
            pagerAdapter2.unregisterDataSetObserver(dataSetObserver);
        }
        this.f37230L = pagerAdapter;
        if (z && pagerAdapter != null) {
            if (this.f37231M == null) {
                this.f37231M = new C10923d();
            }
            pagerAdapter.registerDataSetObserver(this.f37231M);
        }
        m35426d();
    }

    /* renamed from: d */
    void m35426d() {
        int currentItem;
        m35429c();
        PagerAdapter pagerAdapter = this.f37230L;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            for (int i = 0; i < count; i++) {
                m35437a(m35434b().m35393a(this.f37230L.getPageTitle(i)), false);
            }
            ViewPager viewPager = this.f37248t;
            if (viewPager != null && count > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                m35427c(m35448a(currentItem));
            }
        }
    }

    /* renamed from: e */
    private void m35423e() {
        int size = this.f37219A.size();
        for (int i = 0; i < size; i++) {
            this.f37219A.get(i).m35379i();
        }
    }

    /* renamed from: d */
    private TabView m35424d(@AbstractC0208af C10924e eVar) {
        Pools.Pool<TabView> pool = this.f37235Q;
        TabView acquire = pool != null ? pool.acquire() : null;
        if (acquire == null) {
            acquire = new TabView(getContext());
        }
        acquire.m35401a(eVar);
        acquire.setFocusable(true);
        acquire.setMinimumWidth(getTabMinWidth());
        return acquire;
    }

    /* renamed from: b */
    private void m35431b(C10924e eVar, int i) {
        eVar.m35390b(i);
        this.f37219A.add(i, eVar);
        int size = this.f37219A.size();
        while (true) {
            i++;
            if (i < size) {
                this.f37219A.get(i).m35390b(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: e */
    private void m35421e(C10924e eVar) {
        this.f37221C.addView(eVar.f37283c, eVar.m35386d(), m35420f());
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m35442a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        m35442a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m35442a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m35442a(view);
    }

    /* renamed from: a */
    private void m35442a(View view) {
        if (view instanceof TabItem) {
            m35436a((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* renamed from: f */
    private LinearLayout.LayoutParams m35420f() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m35441a(layoutParams);
        return layoutParams;
    }

    /* renamed from: a */
    private void m35441a(LinearLayout.LayoutParams layoutParams) {
        if (this.f37247s == 1 && this.f37246r == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
            return;
        }
        layoutParams.width = -2;
        layoutParams.weight = 0.0f;
    }

    /* renamed from: c */
    int m35428c(int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int c = m35428c(getDefaultHeight()) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(c, View.MeasureSpec.getSize(i2)), 1073741824);
        } else if (mode == 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(c, 1073741824);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int i3 = this.f37223E;
            if (i3 <= 0) {
                i3 = size - m35428c(56);
            }
            this.f37245q = i3;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            boolean z = false;
            View childAt = getChildAt(0);
            int i4 = this.f37247s;
            if (i4 == 0 ? childAt.getMeasuredWidth() < getMeasuredWidth() : !(i4 != 1 || childAt.getMeasuredWidth() == getMeasuredWidth())) {
                z = true;
            }
            if (z) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
            }
        }
    }

    /* renamed from: d */
    private void m35425d(int i) {
        TabView tabView = (TabView) this.f37221C.getChildAt(i);
        this.f37221C.removeViewAt(i);
        if (tabView != null) {
            tabView.m35404a();
            this.f37235Q.release(tabView);
        }
        requestLayout();
    }

    /* renamed from: e */
    private void m35422e(int i) {
        if (i != -1) {
            if (getWindowToken() == null || !ViewCompat.isLaidOut(this) || this.f37221C.m35414a()) {
                setScrollPosition(i, 0.0f, true);
                return;
            }
            int scrollX = getScrollX();
            int a = m35447a(i, 0.0f);
            if (scrollX != a) {
                m35418g();
                this.f37229K.setIntValues(scrollX, a);
                this.f37229K.start();
            }
            this.f37221C.m35408b(i, 300);
        }
    }

    /* renamed from: g */
    private void m35418g() {
        if (this.f37229K == null) {
            this.f37229K = new ValueAnimator();
            this.f37229K.setInterpolator(C11054i.f37843b);
            this.f37229K.setDuration(300L);
            this.f37229K.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.widget.FixTabLayout.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    FixTabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                }
            });
        }
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m35418g();
        this.f37229K.addListener(animatorListener);
    }

    private void setSelectedTabView(int i) {
        int childCount = this.f37221C.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                this.f37221C.getChildAt(i2).setSelected(i2 == i);
                i2++;
            }
        }
    }

    /* renamed from: c */
    void m35427c(C10924e eVar) {
        m35430b(eVar, true);
    }

    /* renamed from: b */
    void m35430b(C10924e eVar, boolean z) {
        C10924e eVar2 = this.f37220B;
        if (eVar2 != eVar) {
            int d = eVar != null ? eVar.m35386d() : -1;
            if (z) {
                if ((eVar2 == null || eVar2.m35386d() == -1) && d != -1) {
                    setScrollPosition(d, 0.0f, true);
                } else {
                    m35422e(d);
                }
                if (d != -1) {
                    setSelectedTabView(d);
                }
            }
            if (eVar2 != null) {
                m35417g(eVar2);
            }
            this.f37220B = eVar;
            if (eVar != null) {
                m35419f(eVar);
            }
        } else if (eVar2 != null) {
            m35415h(eVar);
            m35422e(eVar.m35386d());
        }
    }

    /* renamed from: f */
    private void m35419f(@AbstractC0208af C10924e eVar) {
        for (int size = this.f37227I.size() - 1; size >= 0; size--) {
            this.f37227I.get(size).mo35377a(eVar);
        }
    }

    /* renamed from: g */
    private void m35417g(@AbstractC0208af C10924e eVar) {
        for (int size = this.f37227I.size() - 1; size >= 0; size--) {
            this.f37227I.get(size).mo35376b(eVar);
        }
    }

    /* renamed from: h */
    private void m35415h(@AbstractC0208af C10924e eVar) {
        for (int size = this.f37227I.size() - 1; size >= 0; size--) {
            this.f37227I.get(size).mo35375c(eVar);
        }
    }

    /* renamed from: a */
    private int m35447a(int i, float f) {
        int i2 = 0;
        if (this.f37247s != 0) {
            return 0;
        }
        View childAt = this.f37221C.getChildAt(i);
        int i3 = i + 1;
        View childAt2 = i3 < this.f37221C.getChildCount() ? this.f37221C.getChildAt(i3) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        if (childAt2 != null) {
            i2 = childAt2.getWidth();
        }
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i4 = (int) ((width + i2) * 0.5f * f);
        return ViewCompat.getLayoutDirection(this) == 0 ? left + i4 : left - i4;
    }

    /* renamed from: h */
    private void m35416h() {
        ViewCompat.setPaddingRelative(this.f37221C, this.f37247s == 0 ? Math.max(0, this.f37225G - this.f37236h) : 0, 0, 0, 0);
        int i = this.f37247s;
        if (i == 0) {
            this.f37221C.setGravity(GravityCompat.START);
        } else if (i == 1) {
            this.f37221C.setGravity(1);
        }
        m35435a(true);
    }

    /* renamed from: a */
    void m35435a(boolean z) {
        for (int i = 0; i < this.f37221C.getChildCount(); i++) {
            View childAt = this.f37221C.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            m35441a((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    /* renamed from: com.one.cucumber.widget.FixTabLayout$e */
    /* loaded from: classes4.dex */
    public static final class C10924e {

        /* renamed from: a */
        public static final int f37281a = -1;

        /* renamed from: b */
        FixTabLayout f37282b;

        /* renamed from: c */
        TabView f37283c;

        /* renamed from: d */
        private Object f37284d;

        /* renamed from: e */
        private Drawable f37285e;

        /* renamed from: f */
        private CharSequence f37286f;

        /* renamed from: g */
        private CharSequence f37287g;

        /* renamed from: h */
        private int f37288h = -1;

        /* renamed from: i */
        private View f37289i;

        C10924e() {
        }

        @AbstractC0209ag
        /* renamed from: a */
        public Object m35397a() {
            return this.f37284d;
        }

        @AbstractC0208af
        /* renamed from: a */
        public C10924e m35392a(@AbstractC0209ag Object obj) {
            this.f37284d = obj;
            return this;
        }

        @AbstractC0209ag
        /* renamed from: b */
        public View m35391b() {
            return this.f37289i;
        }

        @AbstractC0208af
        /* renamed from: a */
        public C10924e m35394a(@AbstractC0209ag View view) {
            this.f37289i = view;
            m35379i();
            return this;
        }

        @AbstractC0208af
        /* renamed from: a */
        public C10924e m35396a(@AbstractC0203aa int i) {
            return m35394a(LayoutInflater.from(this.f37283c.getContext()).inflate(i, (ViewGroup) this.f37283c, false));
        }

        @AbstractC0209ag
        /* renamed from: c */
        public Drawable m35388c() {
            return this.f37285e;
        }

        /* renamed from: d */
        public int m35386d() {
            return this.f37288h;
        }

        /* renamed from: b */
        void m35390b(int i) {
            this.f37288h = i;
        }

        @AbstractC0209ag
        /* renamed from: e */
        public CharSequence m35384e() {
            return this.f37286f;
        }

        @AbstractC0208af
        /* renamed from: a */
        public C10924e m35395a(@AbstractC0209ag Drawable drawable) {
            this.f37285e = drawable;
            m35379i();
            return this;
        }

        @AbstractC0208af
        /* renamed from: c */
        public C10924e m35387c(@AbstractC0242p int i) {
            FixTabLayout fixTabLayout = this.f37282b;
            if (fixTabLayout != null) {
                return m35395a(AppCompatResources.getDrawable(fixTabLayout.getContext(), i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @AbstractC0208af
        /* renamed from: a */
        public C10924e m35393a(@AbstractC0209ag CharSequence charSequence) {
            this.f37286f = charSequence;
            m35379i();
            return this;
        }

        @AbstractC0208af
        /* renamed from: d */
        public C10924e m35385d(@AbstractC0220ap int i) {
            FixTabLayout fixTabLayout = this.f37282b;
            if (fixTabLayout != null) {
                return m35393a(fixTabLayout.getResources().getText(i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: f */
        public void m35382f() {
            FixTabLayout fixTabLayout = this.f37282b;
            if (fixTabLayout != null) {
                fixTabLayout.m35427c(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: g */
        public boolean m35381g() {
            FixTabLayout fixTabLayout = this.f37282b;
            if (fixTabLayout != null) {
                return fixTabLayout.getSelectedTabPosition() == this.f37288h;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @AbstractC0208af
        /* renamed from: e */
        public C10924e m35383e(@AbstractC0220ap int i) {
            FixTabLayout fixTabLayout = this.f37282b;
            if (fixTabLayout != null) {
                return m35389b(fixTabLayout.getResources().getText(i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @AbstractC0208af
        /* renamed from: b */
        public C10924e m35389b(@AbstractC0209ag CharSequence charSequence) {
            this.f37287g = charSequence;
            m35379i();
            return this;
        }

        @AbstractC0209ag
        /* renamed from: h */
        public CharSequence m35380h() {
            return this.f37287g;
        }

        /* renamed from: i */
        void m35379i() {
            TabView tabView = this.f37283c;
            if (tabView != null) {
                tabView.m35400b();
            }
        }

        /* renamed from: j */
        void m35378j() {
            this.f37282b = null;
            this.f37283c = null;
            this.f37284d = null;
            this.f37285e = null;
            this.f37286f = null;
            this.f37287g = null;
            this.f37288h = -1;
            this.f37289i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class TabView extends LinearLayout {

        /* renamed from: b */
        private C10924e f37271b;

        /* renamed from: c */
        private TextView f37272c;

        /* renamed from: d */
        private ImageView f37273d;

        /* renamed from: e */
        private View f37274e;

        /* renamed from: f */
        private TextView f37275f;

        /* renamed from: g */
        private ImageView f37276g;

        /* renamed from: h */
        private int f37277h = 2;

        public TabView(Context context) {
            super(context);
            if (FixTabLayout.this.f37244p != 0) {
                ViewCompat.setBackground(this, AppCompatResources.getDrawable(context, FixTabLayout.this.f37244p));
            }
            ViewCompat.setPaddingRelative(this, FixTabLayout.this.f37236h, FixTabLayout.this.f37237i, FixTabLayout.this.f37238j, FixTabLayout.this.f37239k);
            setGravity(17);
            setOrientation(1);
            setClickable(true);
            ViewCompat.setPointerIcon(this, PointerIconCompat.getSystemIcon(getContext(), 1002));
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f37271b == null) {
                return performClick;
            }
            if (!performClick) {
                playSoundEffect(0);
            }
            this.f37271b.m35382f();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z && Build.VERSION.SDK_INT < 16) {
                sendAccessibilityEvent(4);
            }
            TextView textView = this.f37272c;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.f37273d;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.f37274e;
            if (view != null) {
                view.setSelected(z);
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(ActionBar.Tab.class.getName());
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(ActionBar.Tab.class.getName());
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = FixTabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(FixTabLayout.this.f37245q, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.f37272c != null) {
                getResources();
                float f = FixTabLayout.this.f37242n;
                int i3 = this.f37277h;
                ImageView imageView = this.f37273d;
                boolean z = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f37272c;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = FixTabLayout.this.f37243o;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.f37272c.getTextSize();
                int lineCount = this.f37272c.getLineCount();
                int maxLines = TextViewCompat.getMaxLines(this.f37272c);
                if (f != textSize || (maxLines >= 0 && i3 != maxLines)) {
                    if (FixTabLayout.this.f37247s == 1 && f > textSize && lineCount == 1 && ((layout = this.f37272c.getLayout()) == null || m35403a(layout, 0, f) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        z = false;
                    }
                    if (z) {
                        this.f37272c.setTextSize(0, f);
                        this.f37272c.setMaxLines(i3);
                        super.onMeasure(i, i2);
                    }
                }
            }
        }

        /* renamed from: a */
        void m35401a(@AbstractC0209ag C10924e eVar) {
            if (eVar != this.f37271b) {
                this.f37271b = eVar;
                m35400b();
            }
        }

        /* renamed from: a */
        void m35404a() {
            m35401a(null);
            setSelected(false);
        }

        /* renamed from: b */
        final void m35400b() {
            C10924e eVar = this.f37271b;
            View b = eVar != null ? eVar.m35391b() : null;
            if (b != null) {
                ViewParent parent = b.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(b);
                    }
                    addView(b);
                }
                this.f37274e = b;
                TextView textView = this.f37272c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f37273d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f37273d.setImageDrawable(null);
                }
                this.f37275f = (TextView) b.findViewById(16908308);
                TextView textView2 = this.f37275f;
                if (textView2 != null) {
                    this.f37277h = TextViewCompat.getMaxLines(textView2);
                }
                this.f37276g = (ImageView) b.findViewById(16908294);
            } else {
                View view = this.f37274e;
                if (view != null) {
                    removeView(view);
                    this.f37274e = null;
                }
                this.f37275f = null;
                this.f37276g = null;
            }
            boolean z = false;
            if (this.f37274e == null) {
                if (this.f37273d == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(C0318R.C0322layout.design_layout_tab_icon, (ViewGroup) this, false);
                    addView(imageView2, 0);
                    this.f37273d = imageView2;
                }
                if (this.f37272c == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(C0318R.C0322layout.design_layout_tab_text, (ViewGroup) this, false);
                    addView(textView3);
                    this.f37272c = textView3;
                    this.f37277h = TextViewCompat.getMaxLines(this.f37272c);
                }
                TextViewCompat.setTextAppearance(this.f37272c, FixTabLayout.this.f37240l);
                if (FixTabLayout.this.f37241m != null) {
                    this.f37272c.setTextColor(FixTabLayout.this.f37241m);
                }
                m35402a(this.f37272c, this.f37273d);
            } else if (!(this.f37275f == null && this.f37276g == null)) {
                m35402a(this.f37275f, this.f37276g);
            }
            if (eVar != null && eVar.m35381g()) {
                z = true;
            }
            setSelected(z);
        }

        /* renamed from: a */
        private void m35402a(@AbstractC0209ag TextView textView, @AbstractC0209ag ImageView imageView) {
            C10924e eVar = this.f37271b;
            CharSequence charSequence = null;
            Drawable c = eVar != null ? eVar.m35388c() : null;
            C10924e eVar2 = this.f37271b;
            CharSequence e = eVar2 != null ? eVar2.m35384e() : null;
            C10924e eVar3 = this.f37271b;
            CharSequence h = eVar3 != null ? eVar3.m35380h() : null;
            int i = 0;
            if (imageView != null) {
                if (c != null) {
                    imageView.setImageDrawable(c);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
                imageView.setContentDescription(h);
            }
            boolean z = !TextUtils.isEmpty(e);
            if (textView != null) {
                if (z) {
                    textView.setText(e);
                    textView.setVisibility(0);
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
                textView.setContentDescription(h);
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                if (z && imageView.getVisibility() == 0) {
                    i = FixTabLayout.this.m35428c(8);
                }
                if (i != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = i;
                    imageView.requestLayout();
                }
            }
            if (!z) {
                charSequence = h;
            }
            TooltipCompat.setTooltipText(this, charSequence);
        }

        /* renamed from: c */
        public C10924e m35399c() {
            return this.f37271b;
        }

        /* renamed from: a */
        private float m35403a(Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public class SlidingTabStrip extends LinearLayout {

        /* renamed from: b */
        float f37251b;

        /* renamed from: d */
        private int f37253d;

        /* renamed from: f */
        private int f37255f;

        /* renamed from: j */
        private ValueAnimator f37259j;

        /* renamed from: a */
        int f37250a = -1;

        /* renamed from: g */
        private int f37256g = -1;

        /* renamed from: h */
        private int f37257h = -1;

        /* renamed from: i */
        private int f37258i = -1;

        /* renamed from: e */
        private final Paint f37254e = new Paint();

        SlidingTabStrip(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        /* renamed from: a */
        void m35413a(int i) {
            if (this.f37254e.getColor() != i) {
                this.f37254e.setColor(i);
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }

        /* renamed from: b */
        void m35409b(int i) {
            if (this.f37255f != i) {
                this.f37255f = i;
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }

        /* renamed from: c */
        void m35406c(int i) {
            if (this.f37253d != i) {
                this.f37253d = i;
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }

        /* renamed from: a */
        boolean m35414a() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (getChildAt(i).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        void m35412a(int i, float f) {
            ValueAnimator valueAnimator = this.f37259j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f37259j.cancel();
            }
            this.f37250a = i;
            this.f37251b = f;
            m35407c();
        }

        /* renamed from: b */
        float m35410b() {
            return this.f37250a + this.f37251b;
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
            if (Build.VERSION.SDK_INT < 23 && this.f37256g != i) {
                requestLayout();
                this.f37256g = i;
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) == 1073741824) {
                boolean z = true;
                if (FixTabLayout.this.f37247s == 1 && FixTabLayout.this.f37246r == 1) {
                    int childCount = getChildCount();
                    int i3 = 0;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = getChildAt(i4);
                        if (childAt.getVisibility() == 0) {
                            i3 = Math.max(i3, childAt.getMeasuredWidth());
                        }
                    }
                    if (i3 > 0) {
                        if (i3 * childCount <= getMeasuredWidth() - (FixTabLayout.this.m35428c(16) * 2)) {
                            boolean z2 = false;
                            for (int i5 = 0; i5 < childCount; i5++) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i5).getLayoutParams();
                                if (layoutParams.width != i3 || layoutParams.weight != 0.0f) {
                                    layoutParams.width = i3;
                                    layoutParams.weight = 0.0f;
                                    z2 = true;
                                }
                            }
                            z = z2;
                        } else {
                            FixTabLayout fixTabLayout = FixTabLayout.this;
                            fixTabLayout.f37246r = 0;
                            fixTabLayout.m35435a(false);
                        }
                        if (z) {
                            super.onMeasure(i, i2);
                        }
                    }
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.f37259j;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m35407c();
                return;
            }
            this.f37259j.cancel();
            m35408b(this.f37250a, Math.round((1.0f - this.f37259j.getAnimatedFraction()) * ((float) this.f37259j.getDuration())));
        }

        /* renamed from: c */
        private void m35407c() {
            int i;
            int i2;
            View childAt = getChildAt(this.f37250a);
            if (childAt == null || childAt.getWidth() <= 0) {
                i = -1;
                i2 = -1;
            } else {
                i = childAt.getLeft();
                i2 = childAt.getRight();
                if (this.f37251b > 0.0f && this.f37250a < getChildCount() - 1) {
                    View childAt2 = getChildAt(this.f37250a + 1);
                    float left = this.f37251b * childAt2.getLeft();
                    float f = this.f37251b;
                    i = (int) (left + ((1.0f - f) * i));
                    i2 = (int) ((f * childAt2.getRight()) + ((1.0f - this.f37251b) * i2));
                }
            }
            m35411a(i, i2);
        }

        /* renamed from: a */
        void m35411a(int i, int i2) {
            if (i != this.f37257h || i2 != this.f37258i) {
                this.f37257h = i;
                this.f37258i = i2;
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }

        /* renamed from: b */
        void m35408b(final int i, int i2) {
            final int i3;
            final int i4;
            ValueAnimator valueAnimator = this.f37259j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f37259j.cancel();
            }
            boolean z = ViewCompat.getLayoutDirection(this) == 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                m35407c();
                return;
            }
            final int left = childAt.getLeft();
            final int right = childAt.getRight();
            if (Math.abs(i - this.f37250a) <= 1) {
                i4 = this.f37257h;
                i3 = this.f37258i;
            } else {
                int c = FixTabLayout.this.m35428c(24);
                i4 = (i >= this.f37250a ? !z : z) ? left - c : c + right;
                i3 = i4;
            }
            if (i4 != left || i3 != right) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.f37259j = valueAnimator2;
                valueAnimator2.setInterpolator(C11054i.f37843b);
                valueAnimator2.setDuration(i2);
                valueAnimator2.setFloatValues(0.0f, 1.0f);
                valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.widget.FixTabLayout.SlidingTabStrip.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float animatedFraction = valueAnimator3.getAnimatedFraction();
                        SlidingTabStrip.this.m35411a(C11054i.m34851a(i4, left, animatedFraction), C11054i.m34851a(i3, right, animatedFraction));
                    }
                });
                valueAnimator2.addListener(new AnimatorListenerAdapter() { // from class: com.one.cucumber.widget.FixTabLayout.SlidingTabStrip.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        SlidingTabStrip slidingTabStrip = SlidingTabStrip.this;
                        slidingTabStrip.f37250a = i;
                        slidingTabStrip.f37251b = 0.0f;
                    }
                });
                valueAnimator2.start();
            }
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            super.draw(canvas);
            int i = this.f37257h;
            if (i >= 0 && this.f37258i > i) {
                Rect rect = new Rect(i, getHeight() - this.f37253d, this.f37258i, getHeight());
                if (this.f37255f <= rect.width() && this.f37255f >= 0) {
                    int width = (rect.width() - this.f37255f) / 2;
                    rect.left += width;
                    rect.right -= width;
                }
                canvas.drawRect(rect, this.f37254e);
            }
        }
    }

    /* renamed from: a */
    private static ColorStateList m35445a(int i, int i2) {
        return new ColorStateList(new int[][]{SELECTED_STATE_SET, EMPTY_STATE_SET}, new int[]{i2, i});
    }

    private int getDefaultHeight() {
        int size = this.f37219A.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                C10924e eVar = this.f37219A.get(i);
                if (eVar != null && eVar.m35388c() != null && !TextUtils.isEmpty(eVar.m35384e())) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return z ? 72 : 48;
    }

    private int getTabMinWidth() {
        int i = this.f37222D;
        if (i != -1) {
            return i;
        }
        if (this.f37247s == 0) {
            return this.f37224F;
        }
        return 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    int getTabMaxWidth() {
        return this.f37245q;
    }

    /* loaded from: classes4.dex */
    public static class TabLayoutOnPageChangeListener implements ViewPager.OnPageChangeListener {

        /* renamed from: a */
        private final WeakReference<FixTabLayout> f37267a;

        /* renamed from: b */
        private int f37268b;

        /* renamed from: c */
        private int f37269c;

        public TabLayoutOnPageChangeListener(FixTabLayout fixTabLayout) {
            this.f37267a = new WeakReference<>(fixTabLayout);
        }

        @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            this.f37268b = this.f37269c;
            this.f37269c = i;
        }

        @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            FixTabLayout fixTabLayout = this.f37267a.get();
            if (fixTabLayout != null) {
                boolean z = false;
                boolean z2 = this.f37269c != 2 || this.f37268b == 1;
                if (!(this.f37269c == 2 && this.f37268b == 0)) {
                    z = true;
                }
                fixTabLayout.m35446a(i, f, z2, z);
            }
        }

        @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            FixTabLayout fixTabLayout = this.f37267a.get();
            if (fixTabLayout != null && fixTabLayout.getSelectedTabPosition() != i && i < fixTabLayout.getTabCount()) {
                int i2 = this.f37269c;
                fixTabLayout.m35430b(fixTabLayout.m35448a(i), i2 == 0 || (i2 == 2 && this.f37268b == 0));
            }
        }

        /* renamed from: a */
        void m35405a() {
            this.f37269c = 0;
            this.f37268b = 0;
        }
    }

    /* renamed from: com.one.cucumber.widget.FixTabLayout$g */
    /* loaded from: classes4.dex */
    public static class C10926g implements AbstractC10922c {

        /* renamed from: a */
        private final ViewPager f37290a;

        @Override // com.one.cucumber.widget.FixTabLayout.AbstractC10922c
        /* renamed from: b */
        public void mo35376b(C10924e eVar) {
        }

        @Override // com.one.cucumber.widget.FixTabLayout.AbstractC10922c
        /* renamed from: c */
        public void mo35375c(C10924e eVar) {
        }

        public C10926g(ViewPager viewPager) {
            this.f37290a = viewPager;
        }

        @Override // com.one.cucumber.widget.FixTabLayout.AbstractC10922c
        /* renamed from: a */
        public void mo35377a(C10924e eVar) {
            this.f37290a.setCurrentItem(eVar.m35386d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.widget.FixTabLayout$d */
    /* loaded from: classes4.dex */
    public class C10923d extends DataSetObserver {
        C10923d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            FixTabLayout.this.m35426d();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            FixTabLayout.this.m35426d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.widget.FixTabLayout$a */
    /* loaded from: classes4.dex */
    public class C10920a implements ViewPager.OnAdapterChangeListener {

        /* renamed from: b */
        private boolean f37279b;

        C10920a() {
        }

        @Override // android.support.p019v4.view.ViewPager.OnAdapterChangeListener
        public void onAdapterChanged(@AbstractC0208af ViewPager viewPager, @AbstractC0209ag PagerAdapter pagerAdapter, @AbstractC0209ag PagerAdapter pagerAdapter2) {
            if (FixTabLayout.this.f37248t == viewPager) {
                FixTabLayout.this.m35444a(pagerAdapter2, this.f37279b);
            }
        }

        /* renamed from: a */
        void m35398a(boolean z) {
            this.f37279b = z;
        }
    }
}
