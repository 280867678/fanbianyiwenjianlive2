package com.androidkun.xtablayout;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.design.C0318R;
import android.support.p019v4.util.Pools;
import android.support.p019v4.view.GravityCompat;
import android.support.p019v4.view.PagerAdapter;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.ViewPager;
import android.support.p019v4.widget.TextViewCompat;
import android.support.p022v7.app.ActionBar;
import android.support.p022v7.widget.AppCompatDrawableManager;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.androidkun.xtablayout.C3171d;
import com.androidkun.xtablayoutlibrary.C3192R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class XTabLayout extends HorizontalScrollView {

    /* renamed from: a */
    public static final int f9446a = 0;

    /* renamed from: b */
    public static final int f9447b = 1;

    /* renamed from: c */
    public static final int f9448c = 0;

    /* renamed from: d */
    public static final int f9449d = 1;

    /* renamed from: e */
    private static final int f9450e = 72;

    /* renamed from: f */
    private static final int f9451f = 8;

    /* renamed from: g */
    private static final int f9452g = -1;

    /* renamed from: h */
    private static final int f9453h = 48;

    /* renamed from: i */
    private static final int f9454i = 56;

    /* renamed from: j */
    private static final int f9455j = 16;

    /* renamed from: k */
    private static final int f9456k = 20;

    /* renamed from: l */
    private static final int f9457l = 24;

    /* renamed from: m */
    private static final int f9458m = 300;

    /* renamed from: n */
    private static final Pools.Pool<C3164d> f9459n = new Pools.SynchronizedPool(16);

    /* renamed from: A */
    private boolean f9460A;

    /* renamed from: B */
    private float f9461B;

    /* renamed from: C */
    private boolean f9462C;

    /* renamed from: D */
    private float f9463D;

    /* renamed from: E */
    private final int f9464E;

    /* renamed from: F */
    private final int f9465F;

    /* renamed from: G */
    private int f9466G;

    /* renamed from: H */
    private final int f9467H;

    /* renamed from: I */
    private final int f9468I;

    /* renamed from: J */
    private int f9469J;

    /* renamed from: K */
    private final int f9470K;

    /* renamed from: L */
    private int f9471L;

    /* renamed from: M */
    private int f9472M;

    /* renamed from: N */
    private int f9473N;

    /* renamed from: O */
    private int f9474O;

    /* renamed from: P */
    private int f9475P;

    /* renamed from: Q */
    private int f9476Q;

    /* renamed from: R */
    private int f9477R;

    /* renamed from: S */
    private AbstractC3162b f9478S;

    /* renamed from: T */
    private List<AbstractC3162b> f9479T;

    /* renamed from: U */
    private C3171d f9480U;

    /* renamed from: V */
    private ViewPager f9481V;

    /* renamed from: W */
    private PagerAdapter f9482W;

    /* renamed from: aa */
    private DataSetObserver f9483aa;

    /* renamed from: ab */
    private TabLayoutOnPageChangeListener f9484ab;

    /* renamed from: ac */
    private final Pools.Pool<TabView> f9485ac;

    /* renamed from: o */
    private boolean f9486o;

    /* renamed from: p */
    private boolean f9487p;

    /* renamed from: q */
    private final ArrayList<C3164d> f9488q;

    /* renamed from: r */
    private C3164d f9489r;

    /* renamed from: s */
    private final SlidingTabStrip f9490s;

    /* renamed from: t */
    private int f9491t;

    /* renamed from: u */
    private int f9492u;

    /* renamed from: v */
    private int f9493v;

    /* renamed from: w */
    private int f9494w;

    /* renamed from: x */
    private int f9495x;

    /* renamed from: y */
    private ColorStateList f9496y;

    /* renamed from: z */
    private float f9497z;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.androidkun.xtablayout.XTabLayout$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC3161a {
    }

    /* renamed from: com.androidkun.xtablayout.XTabLayout$b */
    /* loaded from: classes2.dex */
    public interface AbstractC3162b {
        /* renamed from: a */
        void mo40673a(C3164d dVar);

        /* renamed from: b */
        void mo40672b(C3164d dVar);

        /* renamed from: c */
        void mo40671c(C3164d dVar);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.androidkun.xtablayout.XTabLayout$e */
    /* loaded from: classes3.dex */
    public @interface AbstractC3165e {
    }

    public XTabLayout(Context context) {
        this(context, null);
    }

    public XTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Finally extract failed */
    public XTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9486o = false;
        this.f9487p = false;
        this.f9488q = new ArrayList<>();
        this.f9497z = 0.0f;
        this.f9461B = 0.0f;
        this.f9466G = Integer.MAX_VALUE;
        this.f9479T = new ArrayList();
        this.f9485ac = new Pools.SimplePool(12);
        C3170c.m61465a(context);
        setHorizontalScrollBarEnabled(false);
        this.f9490s = new SlidingTabStrip(context);
        super.addView(this.f9490s, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3192R.styleable.XTabLayout, i, C0318R.style.Widget_Design_TabLayout);
        this.f9490s.m61514b(obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabIndicatorHeight, m61555c(2)));
        this.f9490s.m61511c(obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabIndicatorWidth, 0));
        this.f9490s.m61521a(obtainStyledAttributes.getColor(C3192R.styleable.XTabLayout_xTabIndicatorColor, 0));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabPadding, 0);
        this.f9494w = dimensionPixelSize;
        this.f9493v = dimensionPixelSize;
        this.f9492u = dimensionPixelSize;
        this.f9491t = dimensionPixelSize;
        this.f9491t = obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabPaddingStart, this.f9491t);
        this.f9492u = obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabPaddingTop, this.f9492u);
        this.f9493v = obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabPaddingEnd, this.f9493v);
        this.f9494w = obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabPaddingBottom, this.f9494w);
        this.f9486o = obtainStyledAttributes.getBoolean(C3192R.styleable.XTabLayout_xTabTextAllCaps, false);
        this.f9495x = obtainStyledAttributes.getResourceId(C3192R.styleable.XTabLayout_xTabTextAppearance, C0318R.style.TextAppearance_Design_Tab);
        this.f9497z = obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabTextSize, 0);
        this.f9460A = obtainStyledAttributes.getBoolean(C3192R.styleable.XTabLayout_xTabTextBold, false);
        this.f9461B = obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabSelectedTextSize, 0);
        this.f9462C = obtainStyledAttributes.getBoolean(C3192R.styleable.XTabLayout_xTabTextSelectedBold, false);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(this.f9495x, C0318R.styleable.TextAppearance);
        try {
            if (this.f9497z == 0.0f) {
                this.f9497z = obtainStyledAttributes2.getDimensionPixelSize(C0318R.styleable.TextAppearance_android_textSize, 0);
            }
            this.f9496y = obtainStyledAttributes2.getColorStateList(C0318R.styleable.TextAppearance_android_textColor);
            obtainStyledAttributes2.recycle();
            if (obtainStyledAttributes.hasValue(C3192R.styleable.XTabLayout_xTabTextColor)) {
                this.f9496y = obtainStyledAttributes.getColorStateList(C3192R.styleable.XTabLayout_xTabTextColor);
            }
            if (obtainStyledAttributes.hasValue(C3192R.styleable.XTabLayout_xTabSelectedTextColor)) {
                this.f9496y = m61578a(this.f9496y.getDefaultColor(), obtainStyledAttributes.getColor(C3192R.styleable.XTabLayout_xTabSelectedTextColor, 0));
            }
            this.f9469J = obtainStyledAttributes.getInt(C3192R.styleable.XTabLayout_xTabDisplayNum, 0);
            this.f9467H = obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabMinWidth, -1);
            this.f9468I = obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabMaxWidth, -1);
            this.f9464E = obtainStyledAttributes.getColor(C3192R.styleable.XTabLayout_xTabBackgroundColor, 0);
            this.f9465F = obtainStyledAttributes.getColor(C3192R.styleable.XTabLayout_xTabSelectedBackgroundColor, 0);
            this.f9471L = obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabContentStart, 0);
            this.f9473N = obtainStyledAttributes.getInt(C3192R.styleable.XTabLayout_xTabMode, 1);
            this.f9472M = obtainStyledAttributes.getInt(C3192R.styleable.XTabLayout_xTabGravity, 0);
            this.f9474O = obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabDividerWidth, 0);
            this.f9475P = obtainStyledAttributes.getDimensionPixelSize(C3192R.styleable.XTabLayout_xTabDividerHeight, 0);
            this.f9476Q = obtainStyledAttributes.getColor(C3192R.styleable.XTabLayout_xTabDividerColor, -16777216);
            this.f9477R = obtainStyledAttributes.getInteger(C3192R.styleable.XTabLayout_xTabDividerGravity, 1);
            this.f9487p = obtainStyledAttributes.getBoolean(C3192R.styleable.XTabLayout_xTabDividerWidthWidthText, false);
            obtainStyledAttributes.recycle();
            Resources resources = getResources();
            this.f9463D = resources.getDimensionPixelSize(C0318R.dimen.design_tab_text_size_2line);
            this.f9470K = resources.getDimensionPixelSize(C0318R.dimen.design_tab_scrollable_min_width);
            m61542g();
            m61556c();
        } catch (Throwable th) {
            obtainStyledAttributes2.recycle();
            throw th;
        }
    }

    /* renamed from: c */
    private void m61556c() {
        post(new Runnable() { // from class: com.androidkun.xtablayout.XTabLayout.1
            @Override // java.lang.Runnable
            public void run() {
                if (XTabLayout.this.f9474O > 0) {
                    LinearLayout linearLayout = (LinearLayout) XTabLayout.this.getChildAt(0);
                    linearLayout.setShowDividers(2);
                    C3169b bVar = new C3169b(XTabLayout.this.getContext());
                    bVar.m61468a(XTabLayout.this.f9474O, XTabLayout.this.f9475P);
                    bVar.m61469a(XTabLayout.this.f9476Q);
                    bVar.m61466b(XTabLayout.this.f9477R);
                    linearLayout.setDividerDrawable(bVar);
                }
            }
        });
    }

    public void setDividerSize(int i, int i2) {
        this.f9474O = i;
        this.f9475P = i2;
        m61556c();
    }

    public void setDividerColor(int i) {
        this.f9476Q = i;
        m61556c();
    }

    public void setDividerGravity(int i) {
        this.f9477R = i;
        m61556c();
    }

    public void setAllCaps(boolean z) {
        this.f9486o = z;
    }

    public void setSelectedTabIndicatorColor(@AbstractC0237k int i) {
        this.f9490s.m61521a(i);
    }

    public void setSelectedTabIndicatorHeight(int i) {
        this.f9490s.m61514b(i);
    }

    public void setxTabDisplayNum(int i) {
        this.f9469J = i;
    }

    public void setScrollPosition(int i, float f, boolean z) {
        m61579a(i, f, z, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m61579a(int i, float f, boolean z, boolean z2) {
        int round = Math.round(i + f);
        if (round >= 0 && round < this.f9490s.getChildCount()) {
            if (z2) {
                this.f9490s.m61520a(i, f);
            }
            C3171d dVar = this.f9480U;
            if (dVar != null && dVar.m61457b()) {
                this.f9480U.m61454e();
            }
            scrollTo(m61580a(i, f), 0);
            if (z) {
                setSelectedTabView(round);
            }
        }
    }

    private float getScrollPosition() {
        return this.f9490s.m61512c();
    }

    /* renamed from: a */
    public void m61573a(@AbstractC0208af C3164d dVar) {
        m61570a(dVar, this.f9488q.isEmpty());
    }

    /* renamed from: a */
    public void m61572a(@AbstractC0208af C3164d dVar, int i) {
        m61571a(dVar, i, this.f9488q.isEmpty());
    }

    /* renamed from: a */
    public void m61570a(@AbstractC0208af C3164d dVar, boolean z) {
        if (dVar.f9537h == this) {
            m61553c(dVar, z);
            m61561b(dVar, this.f9488q.size());
            if (z) {
                dVar.m61476g();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    /* renamed from: a */
    public void m61571a(@AbstractC0208af C3164d dVar, int i, boolean z) {
        if (dVar.f9537h == this) {
            m61560b(dVar, i, z);
            m61561b(dVar, i);
            if (z) {
                dVar.m61476g();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    /* renamed from: a */
    private void m61574a(@AbstractC0208af TabItem tabItem) {
        C3164d a = m61582a();
        if (tabItem.f9443a != null) {
            a.m61491a(tabItem.f9443a);
        }
        if (tabItem.f9444b != null) {
            a.m61496a(tabItem.f9444b);
        }
        if (tabItem.f9445c != 0) {
            a.m61497a(tabItem.f9445c);
        }
        m61573a(a);
    }

    public void setOnTabSelectedListener(AbstractC3162b bVar) {
        this.f9478S = bVar;
    }

    public void addOnTabSelectedListener(AbstractC3162b bVar) {
        this.f9479T.add(bVar);
    }

    @AbstractC0208af
    /* renamed from: a */
    public C3164d m61582a() {
        C3164d acquire = f9459n.acquire();
        if (acquire == null) {
            acquire = new C3164d();
        }
        acquire.f9537h = this;
        acquire.f9538i = m61549d(acquire);
        return acquire;
    }

    public int getTabCount() {
        return this.f9488q.size();
    }

    @AbstractC0209ag
    /* renamed from: a */
    public C3164d m61581a(int i) {
        return this.f9488q.get(i);
    }

    public int getSelectedTabPosition() {
        C3164d dVar = this.f9489r;
        if (dVar != null) {
            return dVar.m61479e();
        }
        return -1;
    }

    /* renamed from: b */
    public void m61562b(C3164d dVar) {
        if (dVar.f9537h == this) {
            m61563b(dVar.m61479e());
            return;
        }
        throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
    }

    /* renamed from: b */
    public void m61563b(int i) {
        C3164d dVar = this.f9489r;
        int e = dVar != null ? dVar.m61479e() : 0;
        m61550d(i);
        C3164d remove = this.f9488q.remove(i);
        if (remove != null) {
            remove.m61472k();
            f9459n.release(remove);
        }
        int size = this.f9488q.size();
        for (int i2 = i; i2 < size; i2++) {
            this.f9488q.get(i2).m61488b(i2);
        }
        if (e == i) {
            m61554c(this.f9488q.isEmpty() ? null : this.f9488q.get(Math.max(0, i - 1)));
        }
    }

    /* renamed from: b */
    public void m61564b() {
        for (int childCount = this.f9490s.getChildCount() - 1; childCount >= 0; childCount--) {
            m61550d(childCount);
        }
        Iterator<C3164d> it2 = this.f9488q.iterator();
        while (it2.hasNext()) {
            C3164d next = it2.next();
            it2.remove();
            next.m61472k();
            f9459n.release(next);
        }
        this.f9489r = null;
    }

    public void setTabMode(int i) {
        if (i != this.f9473N) {
            this.f9473N = i;
            m61542g();
        }
    }

    public int getTabMode() {
        return this.f9473N;
    }

    public void setTabGravity(int i) {
        if (this.f9472M != i) {
            this.f9472M = i;
            m61542g();
        }
    }

    public int getTabGravity() {
        return this.f9472M;
    }

    public void setTabTextColors(@AbstractC0209ag ColorStateList colorStateList) {
        if (this.f9496y != colorStateList) {
            this.f9496y = colorStateList;
            m61547e();
        }
    }

    @AbstractC0209ag
    public ColorStateList getTabTextColors() {
        return this.f9496y;
    }

    public void setTabTextColors(int i, int i2) {
        setTabTextColors(m61578a(i, i2));
    }

    public void setupWithViewPager(@AbstractC0209ag ViewPager viewPager) {
        TabLayoutOnPageChangeListener tabLayoutOnPageChangeListener;
        ViewPager viewPager2 = this.f9481V;
        if (!(viewPager2 == null || (tabLayoutOnPageChangeListener = this.f9484ab) == null)) {
            viewPager2.removeOnPageChangeListener(tabLayoutOnPageChangeListener);
        }
        if (viewPager != null) {
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                this.f9481V = viewPager;
                if (this.f9484ab == null) {
                    this.f9484ab = new TabLayoutOnPageChangeListener(this);
                }
                this.f9484ab.m61509a();
                viewPager.addOnPageChangeListener(this.f9484ab);
                setOnTabSelectedListener(new C3166f(viewPager));
                m61577a(adapter, true);
                return;
            }
            throw new IllegalArgumentException("ViewPager does not have a PagerAdapter set");
        }
        this.f9481V = null;
        setOnTabSelectedListener(null);
        m61577a((PagerAdapter) null, true);
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@AbstractC0209ag PagerAdapter pagerAdapter) {
        m61577a(pagerAdapter, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f9490s.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    /* renamed from: a */
    private void m61577a(@AbstractC0209ag PagerAdapter pagerAdapter, boolean z) {
        DataSetObserver dataSetObserver;
        PagerAdapter pagerAdapter2 = this.f9482W;
        if (!(pagerAdapter2 == null || (dataSetObserver = this.f9483aa) == null)) {
            pagerAdapter2.unregisterDataSetObserver(dataSetObserver);
        }
        this.f9482W = pagerAdapter;
        if (z && pagerAdapter != null) {
            if (this.f9483aa == null) {
                this.f9483aa = new C3163c();
            }
            pagerAdapter.registerDataSetObserver(this.f9483aa);
        }
        m61551d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m61551d() {
        int currentItem;
        m61564b();
        PagerAdapter pagerAdapter = this.f9482W;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            for (int i = 0; i < count; i++) {
                m61570a(m61582a().m61491a(this.f9482W.getPageTitle(i)), false);
            }
            ViewPager viewPager = this.f9481V;
            if (viewPager != null && count > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                m61554c(m61581a(currentItem));
                return;
            }
            return;
        }
        m61564b();
    }

    /* renamed from: e */
    private void m61547e() {
        int size = this.f9488q.size();
        for (int i = 0; i < size; i++) {
            this.f9488q.get(i).m61473j();
        }
    }

    /* renamed from: d */
    private TabView m61549d(@AbstractC0208af C3164d dVar) {
        Pools.Pool<TabView> pool = this.f9485ac;
        TabView acquire = pool != null ? pool.acquire() : null;
        if (acquire == null) {
            acquire = new TabView(getContext());
        }
        acquire.m61503a(dVar);
        acquire.setFocusable(true);
        acquire.setMinimumWidth(getTabMinWidth());
        return acquire;
    }

    /* renamed from: b */
    private void m61561b(C3164d dVar, int i) {
        dVar.m61488b(i);
        this.f9488q.add(i, dVar);
        int size = this.f9488q.size();
        while (true) {
            i++;
            if (i < size) {
                this.f9488q.get(i).m61488b(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    private void m61553c(C3164d dVar, boolean z) {
        final TabView tabView = dVar.f9538i;
        if (this.f9461B != 0.0f) {
            tabView.post(new Runnable() { // from class: com.androidkun.xtablayout.XTabLayout.2
                @Override // java.lang.Runnable
                public void run() {
                    int width = tabView.getWidth();
                    String a = tabView.m61508a();
                    if (!TextUtils.isEmpty(a)) {
                        Paint paint = new Paint();
                        paint.setTextSize(XTabLayout.this.f9461B);
                        Rect rect = new Rect();
                        paint.getTextBounds(a, 0, a.length(), rect);
                        if (width - rect.width() < XTabLayout.this.m61555c(20)) {
                            int width2 = rect.width() + XTabLayout.this.m61555c(20);
                            ViewGroup.LayoutParams layoutParams = tabView.getLayoutParams();
                            layoutParams.width = width2;
                            tabView.setLayoutParams(layoutParams);
                        }
                    }
                }
            });
        }
        this.f9490s.addView(tabView, m61544f());
        if (z) {
            tabView.setSelected(true);
        }
    }

    /* renamed from: b */
    private void m61560b(C3164d dVar, int i, boolean z) {
        TabView tabView = dVar.f9538i;
        this.f9490s.addView(tabView, i, m61544f());
        if (z) {
            tabView.setSelected(true);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m61576a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        m61576a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m61576a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m61576a(view);
    }

    /* renamed from: a */
    private void m61576a(View view) {
        if (view instanceof TabItem) {
            m61574a((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* renamed from: f */
    private LinearLayout.LayoutParams m61544f() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m61575a(layoutParams);
        return layoutParams;
    }

    /* renamed from: a */
    private void m61575a(LinearLayout.LayoutParams layoutParams) {
        if (this.f9473N == 1 && this.f9472M == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
            return;
        }
        layoutParams.width = -2;
        layoutParams.weight = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public int m61555c(int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int c = m61555c(getDefaultHeight()) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(c, View.MeasureSpec.getSize(i2)), 1073741824);
        } else if (mode == 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(c, 1073741824);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            Log.w("BBB", "specWidth:" + size);
            PagerAdapter pagerAdapter = this.f9482W;
            if (pagerAdapter == null || this.f9469J == 0) {
                int i3 = this.f9468I;
                if (i3 <= 0) {
                    i3 = size - m61555c(56);
                }
                this.f9466G = i3;
            } else if (pagerAdapter.getCount() == 1 || this.f9469J == 1) {
                this.f9466G = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getWidth();
            } else {
                int i4 = this.f9468I;
                if (i4 <= 0) {
                    i4 = size - m61555c(56);
                }
                this.f9466G = i4;
            }
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            boolean z = false;
            View childAt = getChildAt(0);
            int i5 = this.f9473N;
            if (i5 == 0 ? childAt.getMeasuredWidth() < getMeasuredWidth() : !(i5 != 1 || childAt.getMeasuredWidth() == getMeasuredWidth())) {
                z = true;
            }
            if (z) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
            }
        }
    }

    /* renamed from: d */
    private void m61550d(int i) {
        TabView tabView = (TabView) this.f9490s.getChildAt(i);
        this.f9490s.removeViewAt(i);
        if (tabView != null) {
            tabView.m61499e();
            this.f9485ac.release(tabView);
        }
        requestLayout();
    }

    /* renamed from: e */
    private void m61546e(int i) {
        if (i != -1) {
            if (getWindowToken() == null || !ViewCompat.isLaidOut(this) || this.f9490s.m61515b()) {
                setScrollPosition(i, 0.0f, true);
                return;
            }
            int scrollX = getScrollX();
            int a = m61580a(i, 0.0f);
            if (scrollX != a) {
                if (this.f9480U == null) {
                    this.f9480U = C3186g.m61426a();
                    this.f9480U.m61460a(C3167a.f9541b);
                    this.f9480U.m61462a(300);
                    this.f9480U.m61458a(new C3171d.AbstractC3176c() { // from class: com.androidkun.xtablayout.XTabLayout.3
                        @Override // com.androidkun.xtablayout.C3171d.AbstractC3176c
                        /* renamed from: a */
                        public void mo61447a(C3171d dVar) {
                            XTabLayout.this.scrollTo(dVar.m61456c(), 0);
                        }
                    });
                }
                this.f9480U.m61461a(scrollX, a);
                this.f9480U.m61464a();
            }
            this.f9490s.m61519a(i, 300);
        }
    }

    private void setSelectedTabView(int i) {
        int childCount = this.f9490s.getChildCount();
        if (i < childCount && !this.f9490s.getChildAt(i).isSelected()) {
            int i2 = 0;
            while (i2 < childCount) {
                this.f9490s.getChildAt(i2).setSelected(i2 == i);
                i2++;
            }
        }
    }

    /* renamed from: c */
    void m61554c(C3164d dVar) {
        m61559b(dVar, true);
    }

    /* renamed from: b */
    void m61559b(C3164d dVar, boolean z) {
        AbstractC3162b bVar;
        AbstractC3162b bVar2;
        C3164d dVar2 = this.f9489r;
        if (dVar2 != dVar) {
            if (z) {
                int e = dVar != null ? dVar.m61479e() : -1;
                if (e != -1) {
                    setSelectedTabView(e);
                }
                C3164d dVar3 = this.f9489r;
                if ((dVar3 == null || dVar3.m61479e() == -1) && e != -1) {
                    setScrollPosition(e, 0.0f, true);
                } else {
                    m61546e(e);
                }
            }
            C3164d dVar4 = this.f9489r;
            if (!(dVar4 == null || (bVar2 = this.f9478S) == null)) {
                bVar2.mo40672b(dVar4);
            }
            for (AbstractC3162b bVar3 : this.f9479T) {
                bVar3.mo40672b(this.f9489r);
            }
            this.f9489r = dVar;
            C3164d dVar5 = this.f9489r;
            if (!(dVar5 == null || (bVar = this.f9478S) == null)) {
                bVar.mo40673a(dVar5);
            }
            for (AbstractC3162b bVar4 : this.f9479T) {
                bVar4.mo40673a(this.f9489r);
            }
        } else if (dVar2 != null) {
            AbstractC3162b bVar5 = this.f9478S;
            if (bVar5 != null) {
                bVar5.mo40671c(dVar2);
            }
            for (AbstractC3162b bVar6 : this.f9479T) {
                bVar6.mo40671c(this.f9489r);
            }
            m61546e(dVar.m61479e());
        }
    }

    /* renamed from: a */
    private int m61580a(int i, float f) {
        int i2 = 0;
        if (this.f9473N != 0) {
            return 0;
        }
        View childAt = this.f9490s.getChildAt(i);
        int i3 = i + 1;
        View childAt2 = i3 < this.f9490s.getChildCount() ? this.f9490s.getChildAt(i3) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        if (childAt2 != null) {
            i2 = childAt2.getWidth();
        }
        return ((childAt.getLeft() + ((int) (((width + i2) * f) * 0.5f))) + (childAt.getWidth() / 2)) - (getWidth() / 2);
    }

    /* renamed from: g */
    private void m61542g() {
        ViewCompat.setPaddingRelative(this.f9490s, this.f9473N == 0 ? Math.max(0, this.f9471L - this.f9491t) : 0, 0, 0, 0);
        int i = this.f9473N;
        if (i == 0) {
            this.f9490s.setGravity(GravityCompat.START);
        } else if (i == 1) {
            this.f9490s.setGravity(1);
        }
        m61565a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m61565a(boolean z) {
        for (int i = 0; i < this.f9490s.getChildCount(); i++) {
            View childAt = this.f9490s.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            m61575a((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    /* renamed from: com.androidkun.xtablayout.XTabLayout$d */
    /* loaded from: classes2.dex */
    public static final class C3164d {

        /* renamed from: a */
        public static final int f9530a = -1;

        /* renamed from: b */
        private Object f9531b;

        /* renamed from: c */
        private Drawable f9532c;

        /* renamed from: d */
        private CharSequence f9533d;

        /* renamed from: e */
        private CharSequence f9534e;

        /* renamed from: f */
        private int f9535f;

        /* renamed from: g */
        private View f9536g;

        /* renamed from: h */
        private XTabLayout f9537h;

        /* renamed from: i */
        private TabView f9538i;

        private C3164d() {
            this.f9535f = -1;
        }

        @AbstractC0209ag
        /* renamed from: a */
        public Object m61498a() {
            return this.f9531b;
        }

        /* renamed from: b */
        public int m61489b() {
            return this.f9538i.m61502b();
        }

        @AbstractC0208af
        /* renamed from: a */
        public C3164d m61490a(@AbstractC0209ag Object obj) {
            this.f9531b = obj;
            return this;
        }

        @AbstractC0209ag
        /* renamed from: c */
        public View m61485c() {
            return this.f9536g;
        }

        @AbstractC0208af
        /* renamed from: a */
        public C3164d m61495a(@AbstractC0209ag View view) {
            this.f9536g = view;
            m61473j();
            return this;
        }

        @AbstractC0208af
        /* renamed from: a */
        public C3164d m61497a(@AbstractC0203aa int i) {
            return m61495a(LayoutInflater.from(this.f9538i.getContext()).inflate(i, (ViewGroup) this.f9538i, false));
        }

        @AbstractC0209ag
        /* renamed from: d */
        public Drawable m61482d() {
            return this.f9532c;
        }

        /* renamed from: e */
        public int m61479e() {
            return this.f9535f;
        }

        /* renamed from: b */
        void m61488b(int i) {
            this.f9535f = i;
        }

        @AbstractC0209ag
        /* renamed from: f */
        public CharSequence m61477f() {
            return this.f9533d;
        }

        @AbstractC0208af
        /* renamed from: a */
        public C3164d m61496a(@AbstractC0209ag Drawable drawable) {
            this.f9532c = drawable;
            m61473j();
            return this;
        }

        @AbstractC0208af
        /* renamed from: c */
        public C3164d m61484c(@AbstractC0242p int i) {
            if (this.f9537h != null) {
                return m61496a(AppCompatDrawableManager.get().getDrawable(this.f9537h.getContext(), i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @AbstractC0208af
        /* renamed from: a */
        public C3164d m61491a(@AbstractC0209ag CharSequence charSequence) {
            this.f9533d = charSequence;
            m61473j();
            return this;
        }

        @AbstractC0208af
        /* renamed from: d */
        public C3164d m61481d(@AbstractC0220ap int i) {
            XTabLayout xTabLayout = this.f9537h;
            if (xTabLayout != null) {
                return m61491a(xTabLayout.getResources().getText(i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: g */
        public void m61476g() {
            XTabLayout xTabLayout = this.f9537h;
            if (xTabLayout != null) {
                xTabLayout.m61554c(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: h */
        public boolean m61475h() {
            XTabLayout xTabLayout = this.f9537h;
            if (xTabLayout != null) {
                return xTabLayout.getSelectedTabPosition() == this.f9535f;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @AbstractC0208af
        /* renamed from: e */
        public C3164d m61478e(@AbstractC0220ap int i) {
            XTabLayout xTabLayout = this.f9537h;
            if (xTabLayout != null) {
                return m61486b(xTabLayout.getResources().getText(i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @AbstractC0208af
        /* renamed from: b */
        public C3164d m61486b(@AbstractC0209ag CharSequence charSequence) {
            this.f9534e = charSequence;
            m61473j();
            return this;
        }

        @AbstractC0209ag
        /* renamed from: i */
        public CharSequence m61474i() {
            return this.f9534e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: j */
        public void m61473j() {
            TabView tabView = this.f9538i;
            if (tabView != null) {
                tabView.m61501c();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public void m61472k() {
            this.f9537h = null;
            this.f9538i = null;
            this.f9531b = null;
            this.f9532c = null;
            this.f9533d = null;
            this.f9534e = null;
            this.f9535f = -1;
            this.f9536g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class TabView extends LinearLayout implements View.OnLongClickListener {

        /* renamed from: b */
        private C3164d f9522b;

        /* renamed from: c */
        private TextView f9523c;

        /* renamed from: d */
        private ImageView f9524d;

        /* renamed from: e */
        private View f9525e;

        /* renamed from: f */
        private TextView f9526f;

        /* renamed from: g */
        private ImageView f9527g;

        /* renamed from: h */
        private int f9528h = 2;

        public TabView(Context context) {
            super(context);
            ViewCompat.setPaddingRelative(this, XTabLayout.this.f9491t, XTabLayout.this.f9492u, XTabLayout.this.f9493v, XTabLayout.this.f9494w);
            setGravity(17);
            setOrientation(1);
            setClickable(true);
        }

        /* renamed from: a */
        public String m61508a() {
            return this.f9523c.getText().toString();
        }

        /* renamed from: b */
        public int m61502b() {
            if (TextUtils.isEmpty(this.f9523c.getText().toString())) {
                return 0;
            }
            Rect rect = new Rect();
            String charSequence = this.f9523c.getText().toString();
            this.f9523c.getPaint().getTextBounds(charSequence, 0, charSequence.length(), rect);
            return rect.width();
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            C3164d dVar = this.f9522b;
            if (dVar == null) {
                return performClick;
            }
            dVar.m61476g();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (!z) {
                if (XTabLayout.this.f9464E != 0) {
                    setBackgroundColor(XTabLayout.this.f9464E);
                }
                this.f9523c.setTextSize(0, XTabLayout.this.f9497z);
                if (XTabLayout.this.f9460A) {
                    this.f9523c.setTypeface(Typeface.defaultFromStyle(1));
                } else {
                    this.f9523c.setTypeface(Typeface.defaultFromStyle(0));
                }
            }
            if (z2 && z) {
                if (XTabLayout.this.f9465F != 0) {
                    setBackgroundColor(XTabLayout.this.f9465F);
                }
                sendAccessibilityEvent(4);
                TextView textView = this.f9523c;
                if (textView != null) {
                    textView.setSelected(z);
                    if (XTabLayout.this.f9461B != 0.0f) {
                        this.f9523c.setTextSize(0, XTabLayout.this.f9461B);
                        if (XTabLayout.this.f9462C) {
                            this.f9523c.setTypeface(Typeface.defaultFromStyle(1));
                        } else {
                            this.f9523c.setTypeface(Typeface.defaultFromStyle(0));
                        }
                    }
                }
                ImageView imageView = this.f9524d;
                if (imageView != null) {
                    imageView.setSelected(z);
                }
            }
        }

        @Override // android.view.View
        @TargetApi(14)
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(ActionBar.Tab.class.getName());
        }

        @Override // android.view.View
        @TargetApi(14)
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(ActionBar.Tab.class.getName());
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = XTabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(XTabLayout.this.f9466G, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.f9523c != null) {
                getResources();
                float f = XTabLayout.this.f9497z;
                int i3 = this.f9528h;
                ImageView imageView = this.f9524d;
                boolean z = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f9523c;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = XTabLayout.this.f9463D;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.f9523c.getTextSize();
                int lineCount = this.f9523c.getLineCount();
                int maxLines = TextViewCompat.getMaxLines(this.f9523c);
                if (f != textSize || (maxLines >= 0 && i3 != maxLines)) {
                    if (XTabLayout.this.f9473N == 1 && f > textSize && lineCount == 1 && ((layout = this.f9523c.getLayout()) == null || m61507a(layout, 0, f) > layout.getWidth())) {
                        z = false;
                    }
                    if (z) {
                        if (!this.f9523c.isSelected() || XTabLayout.this.f9461B == 0.0f) {
                            this.f9523c.setTextSize(0, XTabLayout.this.f9497z);
                        } else {
                            this.f9523c.setTextSize(0, XTabLayout.this.f9461B);
                        }
                        this.f9523c.setMaxLines(i3);
                        super.onMeasure(i, i2);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m61503a(@AbstractC0209ag C3164d dVar) {
            if (dVar != this.f9522b) {
                this.f9522b = dVar;
                m61501c();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public void m61499e() {
            m61503a((C3164d) null);
            setSelected(false);
        }

        /* renamed from: c */
        final void m61501c() {
            C3164d dVar = this.f9522b;
            View c = dVar != null ? dVar.m61485c() : null;
            if (c != null) {
                ViewParent parent = c.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(c);
                    }
                    addView(c);
                }
                this.f9525e = c;
                TextView textView = this.f9523c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f9524d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f9524d.setImageDrawable(null);
                }
                this.f9526f = (TextView) c.findViewById(16908308);
                TextView textView2 = this.f9526f;
                if (textView2 != null) {
                    this.f9528h = TextViewCompat.getMaxLines(textView2);
                }
                this.f9527g = (ImageView) c.findViewById(16908294);
            } else {
                View view = this.f9525e;
                if (view != null) {
                    removeView(view);
                    this.f9525e = null;
                }
                this.f9526f = null;
                this.f9527g = null;
            }
            if (this.f9525e == null) {
                if (this.f9524d == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(C0318R.C0322layout.design_layout_tab_icon, (ViewGroup) this, false);
                    addView(imageView2, 0);
                    this.f9524d = imageView2;
                }
                if (this.f9523c == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(C0318R.C0322layout.design_layout_tab_text, (ViewGroup) this, false);
                    addView(textView3);
                    this.f9523c = textView3;
                    this.f9528h = TextViewCompat.getMaxLines(this.f9523c);
                }
                this.f9523c.setTextAppearance(getContext(), XTabLayout.this.f9495x);
                if (XTabLayout.this.f9496y != null) {
                    this.f9523c.setTextColor(XTabLayout.this.f9496y);
                }
                m61506a(this.f9523c, this.f9524d);
            } else if (this.f9526f != null || this.f9527g != null) {
                m61506a(this.f9526f, this.f9527g);
            }
        }

        /* renamed from: a */
        private void m61506a(@AbstractC0209ag TextView textView, @AbstractC0209ag ImageView imageView) {
            C3164d dVar = this.f9522b;
            Drawable d = dVar != null ? dVar.m61482d() : null;
            C3164d dVar2 = this.f9522b;
            CharSequence f = dVar2 != null ? dVar2.m61477f() : null;
            C3164d dVar3 = this.f9522b;
            CharSequence i = dVar3 != null ? dVar3.m61474i() : null;
            if (imageView != null) {
                if (d != null) {
                    imageView.setImageDrawable(d);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
                imageView.setContentDescription(i);
            }
            boolean z = !TextUtils.isEmpty(f);
            if (textView != null) {
                if (z) {
                    textView.setAllCaps(XTabLayout.this.f9486o);
                    textView.setText(f);
                    textView.setVisibility(0);
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
                textView.setContentDescription(i);
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int c = (!z || imageView.getVisibility() != 0) ? 0 : XTabLayout.this.m61555c(8);
                if (c != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = c;
                    imageView.requestLayout();
                }
            }
            if (z || TextUtils.isEmpty(i)) {
                setOnLongClickListener(null);
                setLongClickable(false);
                return;
            }
            setOnLongClickListener(this);
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            Context context = getContext();
            int width = getWidth();
            int height = getHeight();
            int i = context.getResources().getDisplayMetrics().widthPixels;
            Toast makeText = Toast.makeText(context, this.f9522b.m61474i(), 0);
            makeText.setGravity(49, (iArr[0] + (width / 2)) - (i / 2), height);
            makeText.show();
            return true;
        }

        /* renamed from: d */
        public C3164d m61500d() {
            return this.f9522b;
        }

        /* renamed from: a */
        private float m61507a(Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SlidingTabStrip extends LinearLayout {

        /* renamed from: b */
        private int f9503b;

        /* renamed from: c */
        private int f9504c;

        /* renamed from: f */
        private float f9507f;

        /* renamed from: i */
        private C3171d f9510i;

        /* renamed from: e */
        private int f9506e = -1;

        /* renamed from: g */
        private int f9508g = -1;

        /* renamed from: h */
        private int f9509h = -1;

        /* renamed from: d */
        private final Paint f9505d = new Paint();

        SlidingTabStrip(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        /* renamed from: a */
        void m61521a(int i) {
            if (this.f9505d.getColor() != i) {
                this.f9505d.setColor(i);
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }

        /* renamed from: b */
        void m61514b(int i) {
            if (this.f9503b != i) {
                this.f9503b = i;
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }

        /* renamed from: c */
        void m61511c(int i) {
            if (this.f9504c != i) {
                this.f9504c = i;
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }

        /* renamed from: a */
        public int m61522a() {
            return this.f9504c;
        }

        /* renamed from: b */
        boolean m61515b() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (getChildAt(i).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        void m61520a(int i, float f) {
            C3171d dVar = this.f9510i;
            if (dVar != null && dVar.m61457b()) {
                this.f9510i.m61454e();
            }
            this.f9506e = i;
            this.f9507f = f;
            m61510d();
        }

        /* renamed from: c */
        float m61512c() {
            return this.f9506e + this.f9507f;
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) == 1073741824) {
                boolean z = true;
                if (XTabLayout.this.f9473N == 1 && XTabLayout.this.f9472M == 1) {
                    int childCount = getChildCount();
                    int i3 = 0;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = getChildAt(i4);
                        if (childAt.getVisibility() == 0) {
                            i3 = Math.max(i3, childAt.getMeasuredWidth());
                        }
                    }
                    if (i3 > 0) {
                        if (i3 * childCount <= getMeasuredWidth() - (XTabLayout.this.m61555c(16) * 2)) {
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
                            XTabLayout.this.f9472M = 0;
                            XTabLayout.this.m61565a(false);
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
            C3171d dVar = this.f9510i;
            if (dVar == null || !dVar.m61457b()) {
                m61510d();
                return;
            }
            this.f9510i.m61454e();
            m61519a(this.f9506e, Math.round((1.0f - this.f9510i.m61453f()) * ((float) this.f9510i.m61451h())));
        }

        /* renamed from: d */
        private void m61510d() {
            int i;
            int i2;
            int i3;
            View childAt = getChildAt(this.f9506e);
            if (childAt == null || childAt.getWidth() <= 0) {
                i = -1;
                i2 = -1;
            } else {
                i = childAt.getLeft();
                i2 = childAt.getRight();
                int i4 = 0;
                if (this.f9504c == 0 && !XTabLayout.this.f9487p) {
                    this.f9504c = 16843039;
                }
                int i5 = this.f9504c;
                if (i5 != 0 && (i3 = this.f9509h - this.f9508g) > i5) {
                    i4 = (i3 - i5) / 2;
                    i += i4;
                    i2 -= i4;
                }
                if (this.f9507f > 0.0f && this.f9506e < getChildCount() - 1) {
                    View childAt2 = getChildAt(this.f9506e + 1);
                    int left = childAt2.getLeft() + i4;
                    int right = childAt2.getRight() - i4;
                    float f = this.f9507f;
                    i = (int) ((left * f) + ((1.0f - f) * i));
                    i2 = (int) ((right * f) + ((1.0f - f) * i2));
                }
            }
            m61513b(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m61513b(int i, int i2) {
            int i3 = i + XTabLayout.this.f9491t;
            int i4 = i2 - XTabLayout.this.f9493v;
            if (i3 != this.f9508g || i4 != this.f9509h) {
                this.f9508g = i3;
                this.f9509h = i4;
                ViewCompat.postInvalidateOnAnimation(this);
            }
        }

        /* renamed from: a */
        void m61519a(final int i, int i2) {
            final int i3;
            final int i4;
            C3171d dVar = this.f9510i;
            if (dVar != null && dVar.m61457b()) {
                this.f9510i.m61454e();
            }
            boolean z = ViewCompat.getLayoutDirection(this) == 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                m61510d();
                return;
            }
            final int left = childAt.getLeft();
            final int right = childAt.getRight();
            if (Math.abs(i - this.f9506e) <= 1) {
                i4 = this.f9508g;
                i3 = this.f9509h;
            } else {
                int c = XTabLayout.this.m61555c(24);
                i4 = (i >= this.f9506e ? !z : z) ? left - c : c + right;
                i3 = i4;
            }
            if (i4 != left || i3 != right) {
                C3171d a = C3186g.m61426a();
                this.f9510i = a;
                a.m61460a(C3167a.f9541b);
                a.m61462a(i2);
                a.m61463a(0.0f, 1.0f);
                a.m61458a(new C3171d.AbstractC3176c() { // from class: com.androidkun.xtablayout.XTabLayout.SlidingTabStrip.1
                    @Override // com.androidkun.xtablayout.C3171d.AbstractC3176c
                    /* renamed from: a */
                    public void mo61447a(C3171d dVar2) {
                        float f = dVar2.m61453f();
                        SlidingTabStrip.this.m61513b(C3167a.m61470a(i4, left, f), C3167a.m61470a(i3, right, f));
                    }
                });
                a.m61459a(new C3171d.C3175b() { // from class: com.androidkun.xtablayout.XTabLayout.SlidingTabStrip.2
                    @Override // com.androidkun.xtablayout.C3171d.C3175b, com.androidkun.xtablayout.C3171d.AbstractC3174a
                    /* renamed from: b */
                    public void mo61449b(C3171d dVar2) {
                        SlidingTabStrip.this.f9506e = i;
                        SlidingTabStrip.this.f9507f = 0.0f;
                    }
                });
                a.m61464a();
            }
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            super.draw(canvas);
            int i = this.f9508g;
            if (i >= 0 && this.f9509h > i) {
                if (this.f9504c == 0 || XTabLayout.this.f9487p) {
                    int i2 = this.f9509h - this.f9508g;
                    if (i2 > XTabLayout.this.f9489r.m61489b()) {
                        this.f9508g += (i2 - XTabLayout.this.f9489r.m61489b()) / 2;
                        this.f9509h -= (i2 - XTabLayout.this.f9489r.m61489b()) / 2;
                    }
                } else {
                    int i3 = this.f9509h;
                    int i4 = this.f9508g;
                    int i5 = i3 - i4;
                    int i6 = this.f9504c;
                    if (i5 > i6) {
                        this.f9508g = i4 + ((i5 - i6) / 2);
                        this.f9509h = i3 - ((i5 - i6) / 2);
                    }
                }
                canvas.drawRect(this.f9508g, getHeight() - this.f9503b, this.f9509h, getHeight(), this.f9505d);
            }
        }
    }

    /* renamed from: a */
    private static ColorStateList m61578a(int i, int i2) {
        return new ColorStateList(new int[][]{SELECTED_STATE_SET, EMPTY_STATE_SET}, new int[]{i2, i});
    }

    private int getDefaultHeight() {
        int size = this.f9488q.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                C3164d dVar = this.f9488q.get(i);
                if (dVar != null && dVar.m61482d() != null && !TextUtils.isEmpty(dVar.m61477f())) {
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
        if (this.f9482W != null && this.f9469J != 0) {
            WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
            if (this.f9482W.getCount() == 1 || this.f9469J == 1) {
                return windowManager.getDefaultDisplay().getWidth();
            }
            if (this.f9482W.getCount() < this.f9469J) {
                return windowManager.getDefaultDisplay().getWidth() / this.f9482W.getCount();
            }
            return windowManager.getDefaultDisplay().getWidth() / this.f9469J;
        } else if (this.f9469J != 0) {
            return ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getWidth() / this.f9469J;
        } else {
            int i = this.f9467H;
            if (i != -1) {
                return i;
            }
            if (this.f9473N == 0) {
                return this.f9470K;
            }
            return 0;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabMaxWidth() {
        return this.f9466G;
    }

    /* loaded from: classes2.dex */
    public static class TabLayoutOnPageChangeListener implements ViewPager.OnPageChangeListener {

        /* renamed from: a */
        private final WeakReference<XTabLayout> f9518a;

        /* renamed from: b */
        private int f9519b;

        /* renamed from: c */
        private int f9520c;

        public TabLayoutOnPageChangeListener(XTabLayout xTabLayout) {
            this.f9518a = new WeakReference<>(xTabLayout);
        }

        @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            this.f9519b = this.f9520c;
            this.f9520c = i;
        }

        @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            XTabLayout xTabLayout = this.f9518a.get();
            if (xTabLayout != null) {
                boolean z = false;
                boolean z2 = this.f9520c != 2 || this.f9519b == 1;
                if (!(this.f9520c == 2 && this.f9519b == 0)) {
                    z = true;
                }
                xTabLayout.m61579a(i, f, z2, z);
            }
        }

        @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            XTabLayout xTabLayout = this.f9518a.get();
            if (xTabLayout != null && xTabLayout.getSelectedTabPosition() != i) {
                int i2 = this.f9520c;
                xTabLayout.m61559b(xTabLayout.m61581a(i), i2 == 0 || (i2 == 2 && this.f9519b == 0));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m61509a() {
            this.f9520c = 0;
            this.f9519b = 0;
        }
    }

    /* renamed from: com.androidkun.xtablayout.XTabLayout$f */
    /* loaded from: classes2.dex */
    public static class C3166f implements AbstractC3162b {

        /* renamed from: a */
        private final ViewPager f9539a;

        @Override // com.androidkun.xtablayout.XTabLayout.AbstractC3162b
        /* renamed from: b */
        public void mo40672b(C3164d dVar) {
        }

        @Override // com.androidkun.xtablayout.XTabLayout.AbstractC3162b
        /* renamed from: c */
        public void mo40671c(C3164d dVar) {
        }

        public C3166f(ViewPager viewPager) {
            this.f9539a = viewPager;
        }

        @Override // com.androidkun.xtablayout.XTabLayout.AbstractC3162b
        /* renamed from: a */
        public void mo40673a(C3164d dVar) {
            this.f9539a.setCurrentItem(dVar.m61479e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.androidkun.xtablayout.XTabLayout$c */
    /* loaded from: classes2.dex */
    public class C3163c extends DataSetObserver {
        private C3163c() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            XTabLayout.this.m61551d();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            XTabLayout.this.m61551d();
        }
    }
}
