package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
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
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.C0060R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.p032h.C0534h;
import androidx.core.view.GravityCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.C4209R;
import com.google.android.material.internal.C4310l;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p222a.C4213a;
import com.google.android.material.p227f.MaterialResources;
import com.google.android.material.p228g.RippleUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

@ViewPager.DecorView
/* loaded from: classes2.dex */
public class TabLayout extends HorizontalScrollView {
    @Dimension(unit = 0)

    /* renamed from: G */
    private static final int f24627G = 72;
    @Dimension(unit = 0)

    /* renamed from: H */
    private static final int f24628H = 48;
    @Dimension(unit = 0)

    /* renamed from: I */
    private static final int f24629I = 56;
    @Dimension(unit = 0)

    /* renamed from: J */
    private static final int f24630J = 24;

    /* renamed from: K */
    private static final int f24631K = -1;

    /* renamed from: L */
    private static final int f24632L = 300;

    /* renamed from: M */
    private static final C0534h.AbstractC0535a<C4347f> f24633M = new C0534h.C0537c(16);
    @Dimension(unit = 0)

    /* renamed from: a */
    static final int f24634a = 8;
    @Dimension(unit = 0)

    /* renamed from: b */
    static final int f24635b = 16;

    /* renamed from: c */
    public static final int f24636c = 0;

    /* renamed from: d */
    public static final int f24637d = 1;

    /* renamed from: e */
    public static final int f24638e = 0;

    /* renamed from: f */
    public static final int f24639f = 1;

    /* renamed from: g */
    public static final int f24640g = 0;

    /* renamed from: h */
    public static final int f24641h = 1;

    /* renamed from: i */
    public static final int f24642i = 2;

    /* renamed from: j */
    public static final int f24643j = 3;

    /* renamed from: A */
    int f24644A;

    /* renamed from: B */
    int f24645B;

    /* renamed from: C */
    boolean f24646C;

    /* renamed from: D */
    boolean f24647D;

    /* renamed from: E */
    boolean f24648E;

    /* renamed from: F */
    ViewPager f24649F;

    /* renamed from: N */
    private final ArrayList<C4347f> f24650N;

    /* renamed from: O */
    private C4347f f24651O;

    /* renamed from: P */
    private final RectF f24652P;

    /* renamed from: Q */
    private final C4344e f24653Q;

    /* renamed from: R */
    private final int f24654R;

    /* renamed from: S */
    private final int f24655S;

    /* renamed from: T */
    private final int f24656T;

    /* renamed from: U */
    private int f24657U;

    /* renamed from: V */
    private AbstractC4341b f24658V;

    /* renamed from: W */
    private final ArrayList<AbstractC4341b> f24659W;

    /* renamed from: aa */
    private AbstractC4341b f24660aa;

    /* renamed from: ab */
    private ValueAnimator f24661ab;

    /* renamed from: ac */
    private PagerAdapter f24662ac;

    /* renamed from: ad */
    private DataSetObserver f24663ad;

    /* renamed from: ae */
    private C4348g f24664ae;

    /* renamed from: af */
    private C4340a f24665af;

    /* renamed from: ag */
    private boolean f24666ag;

    /* renamed from: ah */
    private final C0534h.AbstractC0535a<C4349h> f24667ah;

    /* renamed from: k */
    int f24668k;

    /* renamed from: l */
    int f24669l;

    /* renamed from: m */
    int f24670m;

    /* renamed from: n */
    int f24671n;

    /* renamed from: o */
    int f24672o;

    /* renamed from: p */
    ColorStateList f24673p;

    /* renamed from: q */
    ColorStateList f24674q;

    /* renamed from: r */
    ColorStateList f24675r;
    @Nullable

    /* renamed from: s */
    Drawable f24676s;

    /* renamed from: t */
    PorterDuff.Mode f24677t;

    /* renamed from: u */
    float f24678u;

    /* renamed from: v */
    float f24679v;

    /* renamed from: w */
    final int f24680w;

    /* renamed from: x */
    int f24681x;

    /* renamed from: y */
    int f24682y;

    /* renamed from: z */
    int f24683z;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes2.dex */
    public @interface Mode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes2.dex */
    public @interface TabGravity {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes2.dex */
    public @interface TabIndicatorGravity {
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4341b<T extends C4347f> {
        /* renamed from: a */
        void mo17023a(T t);

        /* renamed from: b */
        void mo17022b(T t);

        /* renamed from: c */
        void mo17021c(T t);
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4342c extends AbstractC4341b<C4347f> {
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4209R.attr.tabStyle);
    }

    /* JADX WARN: Finally extract failed */
    public TabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24650N = new ArrayList<>();
        this.f24652P = new RectF();
        this.f24681x = Integer.MAX_VALUE;
        this.f24659W = new ArrayList<>();
        this.f24667ah = new C0534h.C0536b(12);
        setHorizontalScrollBarEnabled(false);
        this.f24653Q = new C4344e(context);
        super.addView(this.f24653Q, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray a = ThemeEnforcement.m17220a(context, attributeSet, C4209R.styleable.TabLayout, i, C4209R.style.Widget_Design_TabLayout, C4209R.styleable.TabLayout_tabTextAppearance);
        this.f24653Q.m17062b(a.getDimensionPixelSize(C4209R.styleable.TabLayout_tabIndicatorHeight, -1));
        this.f24653Q.m17067a(a.getColor(C4209R.styleable.TabLayout_tabIndicatorColor, 0));
        setSelectedTabIndicator(MaterialResources.m17556b(context, a, C4209R.styleable.TabLayout_tabIndicator));
        setSelectedTabIndicatorGravity(a.getInt(C4209R.styleable.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorFullWidth(a.getBoolean(C4209R.styleable.TabLayout_tabIndicatorFullWidth, true));
        int dimensionPixelSize = a.getDimensionPixelSize(C4209R.styleable.TabLayout_tabPadding, 0);
        this.f24671n = dimensionPixelSize;
        this.f24670m = dimensionPixelSize;
        this.f24669l = dimensionPixelSize;
        this.f24668k = dimensionPixelSize;
        this.f24668k = a.getDimensionPixelSize(C4209R.styleable.TabLayout_tabPaddingStart, this.f24668k);
        this.f24669l = a.getDimensionPixelSize(C4209R.styleable.TabLayout_tabPaddingTop, this.f24669l);
        this.f24670m = a.getDimensionPixelSize(C4209R.styleable.TabLayout_tabPaddingEnd, this.f24670m);
        this.f24671n = a.getDimensionPixelSize(C4209R.styleable.TabLayout_tabPaddingBottom, this.f24671n);
        this.f24672o = a.getResourceId(C4209R.styleable.TabLayout_tabTextAppearance, C4209R.style.TextAppearance_Design_Tab);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(this.f24672o, C0060R.styleable.TextAppearance);
        try {
            this.f24678u = obtainStyledAttributes.getDimensionPixelSize(C0060R.styleable.TextAppearance_android_textSize, 0);
            this.f24673p = MaterialResources.m17558a(context, obtainStyledAttributes, C0060R.styleable.TextAppearance_android_textColor);
            obtainStyledAttributes.recycle();
            if (a.hasValue(C4209R.styleable.TabLayout_tabTextColor)) {
                this.f24673p = MaterialResources.m17558a(context, a, C4209R.styleable.TabLayout_tabTextColor);
            }
            if (a.hasValue(C4209R.styleable.TabLayout_tabSelectedTextColor)) {
                this.f24673p = m17095b(this.f24673p.getDefaultColor(), a.getColor(C4209R.styleable.TabLayout_tabSelectedTextColor, 0));
            }
            this.f24674q = MaterialResources.m17558a(context, a, C4209R.styleable.TabLayout_tabIconTint);
            this.f24677t = C4310l.m17211a(a.getInt(C4209R.styleable.TabLayout_tabIconTintMode, -1), null);
            this.f24675r = MaterialResources.m17558a(context, a, C4209R.styleable.TabLayout_tabRippleColor);
            this.f24683z = a.getInt(C4209R.styleable.TabLayout_tabIndicatorAnimationDuration, 300);
            this.f24654R = a.getDimensionPixelSize(C4209R.styleable.TabLayout_tabMinWidth, -1);
            this.f24655S = a.getDimensionPixelSize(C4209R.styleable.TabLayout_tabMaxWidth, -1);
            this.f24680w = a.getResourceId(C4209R.styleable.TabLayout_tabBackground, 0);
            this.f24657U = a.getDimensionPixelSize(C4209R.styleable.TabLayout_tabContentStart, 0);
            this.f24645B = a.getInt(C4209R.styleable.TabLayout_tabMode, 1);
            this.f24682y = a.getInt(C4209R.styleable.TabLayout_tabGravity, 0);
            this.f24646C = a.getBoolean(C4209R.styleable.TabLayout_tabInlineLabel, false);
            this.f24648E = a.getBoolean(C4209R.styleable.TabLayout_tabUnboundedRipple, false);
            a.recycle();
            Resources resources = getResources();
            this.f24679v = resources.getDimensionPixelSize(C4209R.dimen.design_tab_text_size_2line);
            this.f24656T = resources.getDimensionPixelSize(C4209R.dimen.design_tab_scrollable_min_width);
            m17071l();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i) {
        this.f24653Q.m17067a(i);
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.f24653Q.m17062b(i);
    }

    /* renamed from: a */
    public void m17113a(int i, float f, boolean z) {
        m17112a(i, f, z, true);
    }

    /* renamed from: a */
    void m17112a(int i, float f, boolean z, boolean z2) {
        int round = Math.round(i + f);
        if (round >= 0 && round < this.f24653Q.getChildCount()) {
            if (z2) {
                this.f24653Q.m17066a(i, f);
            }
            ValueAnimator valueAnimator = this.f24661ab;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f24661ab.cancel();
            }
            scrollTo(m17114a(i, f), 0);
            if (z) {
                setSelectedTabView(round);
            }
        }
    }

    /* renamed from: a */
    public void m17103a(@NonNull C4347f fVar) {
        m17100a(fVar, this.f24650N.isEmpty());
    }

    /* renamed from: a */
    public void m17102a(@NonNull C4347f fVar, int i) {
        m17101a(fVar, i, this.f24650N.isEmpty());
    }

    /* renamed from: a */
    public void m17100a(@NonNull C4347f fVar, boolean z) {
        m17101a(fVar, this.f24650N.size(), z);
    }

    /* renamed from: a */
    public void m17101a(@NonNull C4347f fVar, int i, boolean z) {
        if (fVar.f24706b == this) {
            m17092b(fVar, i);
            m17080f(fVar);
            if (z) {
                fVar.m17042f();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    /* renamed from: a */
    private void m17105a(@NonNull TabItem tabItem) {
        C4347f b = m17097b();
        if (tabItem.f24624a != null) {
            b.m17054a(tabItem.f24624a);
        }
        if (tabItem.f24625b != null) {
            b.m17057a(tabItem.f24625b);
        }
        if (tabItem.f24626c != 0) {
            b.m17058a(tabItem.f24626c);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            b.m17049b(tabItem.getContentDescription());
        }
        m17103a(b);
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable AbstractC4341b bVar) {
        AbstractC4341b bVar2 = this.f24658V;
        if (bVar2 != null) {
            m17094b(bVar2);
        }
        this.f24658V = bVar;
        if (bVar != null) {
            m17104a(bVar);
        }
    }

    /* renamed from: a */
    public void m17104a(@NonNull AbstractC4341b bVar) {
        if (!this.f24659W.contains(bVar)) {
            this.f24659W.add(bVar);
        }
    }

    /* renamed from: b */
    public void m17094b(@NonNull AbstractC4341b bVar) {
        this.f24659W.remove(bVar);
    }

    /* renamed from: a */
    public void m17116a() {
        this.f24659W.clear();
    }

    @NonNull
    /* renamed from: b */
    public C4347f m17097b() {
        C4347f c = m17090c();
        c.f24706b = this;
        c.f24707c = m17082e(c);
        return c;
    }

    /* renamed from: c */
    protected C4347f m17090c() {
        C4347f a = f24633M.mo27369a();
        return a == null ? new C4347f() : a;
    }

    /* renamed from: b */
    protected boolean m17093b(C4347f fVar) {
        return f24633M.mo27368a(fVar);
    }

    public int getTabCount() {
        return this.f24650N.size();
    }

    @Nullable
    /* renamed from: a */
    public C4347f m17115a(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return this.f24650N.get(i);
    }

    public int getSelectedTabPosition() {
        C4347f fVar = this.f24651O;
        if (fVar != null) {
            return fVar.m17046d();
        }
        return -1;
    }

    /* renamed from: c */
    public void m17088c(C4347f fVar) {
        if (fVar.f24706b == this) {
            m17096b(fVar.m17046d());
            return;
        }
        throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
    }

    /* renamed from: b */
    public void m17096b(int i) {
        C4347f fVar = this.f24651O;
        int d = fVar != null ? fVar.m17046d() : 0;
        m17086d(i);
        C4347f remove = this.f24650N.remove(i);
        if (remove != null) {
            remove.m17038j();
            m17093b(remove);
        }
        int size = this.f24650N.size();
        for (int i2 = i; i2 < size; i2++) {
            this.f24650N.get(i2).m17051b(i2);
        }
        if (d == i) {
            m17085d(this.f24650N.isEmpty() ? null : this.f24650N.get(Math.max(0, i - 1)));
        }
    }

    /* renamed from: d */
    public void m17087d() {
        for (int childCount = this.f24653Q.getChildCount() - 1; childCount >= 0; childCount--) {
            m17086d(childCount);
        }
        Iterator<C4347f> it = this.f24650N.iterator();
        while (it.hasNext()) {
            C4347f next = it.next();
            it.remove();
            next.m17038j();
            m17093b(next);
        }
        this.f24651O = null;
    }

    public void setTabMode(int i) {
        if (i != this.f24645B) {
            this.f24645B = i;
            m17071l();
        }
    }

    public int getTabMode() {
        return this.f24645B;
    }

    public void setTabGravity(int i) {
        if (this.f24682y != i) {
            this.f24682y = i;
            m17071l();
        }
    }

    public int getTabGravity() {
        return this.f24682y;
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.f24644A != i) {
            this.f24644A = i;
            ViewCompat.m38979h(this.f24653Q);
        }
    }

    public int getTabIndicatorGravity() {
        return this.f24644A;
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.f24647D = z;
        ViewCompat.m38979h(this.f24653Q);
    }

    /* renamed from: e */
    public boolean m17084e() {
        return this.f24647D;
    }

    public void setInlineLabel(boolean z) {
        if (this.f24646C != z) {
            this.f24646C = z;
            for (int i = 0; i < this.f24653Q.getChildCount(); i++) {
                View childAt = this.f24653Q.getChildAt(i);
                if (childAt instanceof C4349h) {
                    ((C4349h) childAt).m17026c();
                }
            }
            m17071l();
        }
    }

    public void setInlineLabelResource(@BoolRes int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    /* renamed from: f */
    public boolean m17081f() {
        return this.f24646C;
    }

    public void setUnboundedRipple(boolean z) {
        if (this.f24648E != z) {
            this.f24648E = z;
            for (int i = 0; i < this.f24653Q.getChildCount(); i++) {
                View childAt = this.f24653Q.getChildAt(i);
                if (childAt instanceof C4349h) {
                    ((C4349h) childAt).m17035a(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(@BoolRes int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    /* renamed from: g */
    public boolean m17079g() {
        return this.f24648E;
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.f24673p != colorStateList) {
            this.f24673p = colorStateList;
            m17075i();
        }
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.f24673p;
    }

    /* renamed from: a */
    public void m17111a(int i, int i2) {
        setTabTextColors(m17095b(i, i2));
    }

    public void setTabIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f24674q != colorStateList) {
            this.f24674q = colorStateList;
            m17075i();
        }
    }

    public void setTabIconTintResource(@ColorRes int i) {
        setTabIconTint(AppCompatResources.m43836a(getContext(), i));
    }

    @Nullable
    public ColorStateList getTabIconTint() {
        return this.f24674q;
    }

    @Nullable
    public ColorStateList getTabRippleColor() {
        return this.f24675r;
    }

    public void setTabRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f24675r != colorStateList) {
            this.f24675r = colorStateList;
            for (int i = 0; i < this.f24653Q.getChildCount(); i++) {
                View childAt = this.f24653Q.getChildAt(i);
                if (childAt instanceof C4349h) {
                    ((C4349h) childAt).m17035a(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(@ColorRes int i) {
        setTabRippleColor(AppCompatResources.m43836a(getContext(), i));
    }

    @Nullable
    public Drawable getTabSelectedIndicator() {
        return this.f24676s;
    }

    public void setSelectedTabIndicator(@Nullable Drawable drawable) {
        if (this.f24676s != drawable) {
            this.f24676s = drawable;
            ViewCompat.m38979h(this.f24653Q);
        }
    }

    public void setSelectedTabIndicator(@DrawableRes int i) {
        if (i != 0) {
            setSelectedTabIndicator(AppCompatResources.m43834b(getContext(), i));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        m17108a(viewPager, true);
    }

    /* renamed from: a */
    public void m17108a(@Nullable ViewPager viewPager, boolean z) {
        m17107a(viewPager, z, false);
    }

    /* renamed from: a */
    private void m17107a(@Nullable ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.f24649F;
        if (viewPager2 != null) {
            C4348g gVar = this.f24664ae;
            if (gVar != null) {
                viewPager2.m35119b(gVar);
            }
            C4340a aVar = this.f24665af;
            if (aVar != null) {
                this.f24649F.m35120b(aVar);
            }
        }
        AbstractC4341b bVar = this.f24660aa;
        if (bVar != null) {
            m17094b(bVar);
            this.f24660aa = null;
        }
        if (viewPager != null) {
            this.f24649F = viewPager;
            if (this.f24664ae == null) {
                this.f24664ae = new C4348g(this);
            }
            this.f24664ae.m17037a();
            viewPager.m35130a(this.f24664ae);
            this.f24660aa = new C4350i(viewPager);
            m17104a(this.f24660aa);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                m17106a(adapter, z);
            }
            if (this.f24665af == null) {
                this.f24665af = new C4340a();
            }
            this.f24665af.m17069a(z);
            viewPager.m35131a(this.f24665af);
            m17113a(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f24649F = null;
            m17106a((PagerAdapter) null, false);
        }
        this.f24666ag = z2;
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable PagerAdapter aVar) {
        m17106a(aVar, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f24649F == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m17107a((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f24666ag) {
            setupWithViewPager(null);
            this.f24666ag = false;
        }
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f24653Q.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    /* renamed from: a */
    void m17106a(@Nullable PagerAdapter aVar, boolean z) {
        DataSetObserver dataSetObserver;
        PagerAdapter aVar2 = this.f24662ac;
        if (!(aVar2 == null || (dataSetObserver = this.f24663ad) == null)) {
            aVar2.m35083b(dataSetObserver);
        }
        this.f24662ac = aVar;
        if (z && aVar != null) {
            if (this.f24663ad == null) {
                this.f24663ad = new C4343d();
            }
            aVar.m35089a(this.f24663ad);
        }
        m17077h();
    }

    /* renamed from: h */
    void m17077h() {
        int currentItem;
        m17087d();
        PagerAdapter aVar = this.f24662ac;
        if (aVar != null) {
            int b = aVar.mo6275b();
            for (int i = 0; i < b; i++) {
                m17100a(m17097b().m17054a(this.f24662ac.mo6889c(i)), false);
            }
            ViewPager viewPager = this.f24649F;
            if (viewPager != null && b > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                m17085d(m17115a(currentItem));
            }
        }
    }

    /* renamed from: i */
    private void m17075i() {
        int size = this.f24650N.size();
        for (int i = 0; i < size; i++) {
            this.f24650N.get(i).m17039i();
        }
    }

    /* renamed from: e */
    private C4349h m17082e(@NonNull C4347f fVar) {
        C0534h.AbstractC0535a<C4349h> aVar = this.f24667ah;
        C4349h a = aVar != null ? aVar.mo27369a() : null;
        if (a == null) {
            a = new C4349h(getContext());
        }
        a.m17031a(fVar);
        a.setFocusable(true);
        a.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(fVar.f24711g)) {
            a.setContentDescription(fVar.f24710f);
        } else {
            a.setContentDescription(fVar.f24711g);
        }
        return a;
    }

    /* renamed from: b */
    private void m17092b(C4347f fVar, int i) {
        fVar.m17051b(i);
        this.f24650N.add(i, fVar);
        int size = this.f24650N.size();
        while (true) {
            i++;
            if (i < size) {
                this.f24650N.get(i).m17051b(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: f */
    private void m17080f(C4347f fVar) {
        this.f24653Q.addView(fVar.f24707c, fVar.m17046d(), m17073j());
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m17110a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        m17110a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m17110a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m17110a(view);
    }

    /* renamed from: a */
    private void m17110a(View view) {
        if (view instanceof TabItem) {
            m17105a((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* renamed from: j */
    private LinearLayout.LayoutParams m17073j() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m17109a(layoutParams);
        return layoutParams;
    }

    /* renamed from: a */
    private void m17109a(LinearLayout.LayoutParams layoutParams) {
        if (this.f24645B == 1 && this.f24682y == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
            return;
        }
        layoutParams.width = -2;
        layoutParams.weight = 0.0f;
    }

    @Dimension(unit = 1)
    /* renamed from: c */
    int m17089c(@Dimension(unit = 0) int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i = 0; i < this.f24653Q.getChildCount(); i++) {
            View childAt = this.f24653Q.getChildAt(i);
            if (childAt instanceof C4349h) {
                ((C4349h) childAt).m17034a(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int c = m17089c(getDefaultHeight()) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(c, View.MeasureSpec.getSize(i2)), 1073741824);
        } else if (mode == 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(c, 1073741824);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int i3 = this.f24655S;
            if (i3 <= 0) {
                i3 = size - m17089c(56);
            }
            this.f24681x = i3;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            boolean z = false;
            View childAt = getChildAt(0);
            switch (this.f24645B) {
                case 0:
                    if (childAt.getMeasuredWidth() < getMeasuredWidth()) {
                        z = true;
                        break;
                    }
                    break;
                case 1:
                    if (childAt.getMeasuredWidth() != getMeasuredWidth()) {
                        z = true;
                        break;
                    }
                    break;
            }
            if (z) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
            }
        }
    }

    /* renamed from: d */
    private void m17086d(int i) {
        C4349h hVar = (C4349h) this.f24653Q.getChildAt(i);
        this.f24653Q.removeViewAt(i);
        if (hVar != null) {
            hVar.m17036a();
            this.f24667ah.mo27368a(hVar);
        }
        requestLayout();
    }

    /* renamed from: e */
    private void m17083e(int i) {
        if (i != -1) {
            if (getWindowToken() == null || !ViewCompat.m39035ag(this) || this.f24653Q.m17068a()) {
                m17113a(i, 0.0f, true);
                return;
            }
            int scrollX = getScrollX();
            int a = m17114a(i, 0.0f);
            if (scrollX != a) {
                m17072k();
                this.f24661ab.setIntValues(scrollX, a);
                this.f24661ab.start();
            }
            this.f24653Q.m17061b(i, this.f24683z);
        }
    }

    /* renamed from: k */
    private void m17072k() {
        if (this.f24661ab == null) {
            this.f24661ab = new ValueAnimator();
            this.f24661ab.setInterpolator(C4213a.f23704b);
            this.f24661ab.setDuration(this.f24683z);
            this.f24661ab.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.tabs.TabLayout.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                }
            });
        }
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m17072k();
        this.f24661ab.addListener(animatorListener);
    }

    private void setSelectedTabView(int i) {
        int childCount = this.f24653Q.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = this.f24653Q.getChildAt(i2);
                boolean z = true;
                childAt.setSelected(i2 == i);
                if (i2 != i) {
                    z = false;
                }
                childAt.setActivated(z);
                i2++;
            }
        }
    }

    /* renamed from: d */
    void m17085d(C4347f fVar) {
        m17091b(fVar, true);
    }

    /* renamed from: b */
    void m17091b(C4347f fVar, boolean z) {
        C4347f fVar2 = this.f24651O;
        if (fVar2 != fVar) {
            int d = fVar != null ? fVar.m17046d() : -1;
            if (z) {
                if ((fVar2 == null || fVar2.m17046d() == -1) && d != -1) {
                    m17113a(d, 0.0f, true);
                } else {
                    m17083e(d);
                }
                if (d != -1) {
                    setSelectedTabView(d);
                }
            }
            this.f24651O = fVar;
            if (fVar2 != null) {
                m17076h(fVar2);
            }
            if (fVar != null) {
                m17078g(fVar);
            }
        } else if (fVar2 != null) {
            m17074i(fVar);
            m17083e(fVar.m17046d());
        }
    }

    /* renamed from: g */
    private void m17078g(@NonNull C4347f fVar) {
        for (int size = this.f24659W.size() - 1; size >= 0; size--) {
            this.f24659W.get(size).mo17023a(fVar);
        }
    }

    /* renamed from: h */
    private void m17076h(@NonNull C4347f fVar) {
        for (int size = this.f24659W.size() - 1; size >= 0; size--) {
            this.f24659W.get(size).mo17022b(fVar);
        }
    }

    /* renamed from: i */
    private void m17074i(@NonNull C4347f fVar) {
        for (int size = this.f24659W.size() - 1; size >= 0; size--) {
            this.f24659W.get(size).mo17021c(fVar);
        }
    }

    /* renamed from: a */
    private int m17114a(int i, float f) {
        int i2 = 0;
        if (this.f24645B != 0) {
            return 0;
        }
        View childAt = this.f24653Q.getChildAt(i);
        int i3 = i + 1;
        View childAt2 = i3 < this.f24653Q.getChildCount() ? this.f24653Q.getChildAt(i3) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        if (childAt2 != null) {
            i2 = childAt2.getWidth();
        }
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i4 = (int) ((width + i2) * 0.5f * f);
        return ViewCompat.m38953p(this) == 0 ? left + i4 : left - i4;
    }

    /* renamed from: l */
    private void m17071l() {
        ViewCompat.m39010b(this.f24653Q, this.f24645B == 0 ? Math.max(0, this.f24657U - this.f24668k) : 0, 0, 0, 0);
        switch (this.f24645B) {
            case 0:
                this.f24653Q.setGravity(GravityCompat.f5497b);
                break;
            case 1:
                this.f24653Q.setGravity(1);
                break;
        }
        m17098a(true);
    }

    /* renamed from: a */
    void m17098a(boolean z) {
        for (int i = 0; i < this.f24653Q.getChildCount(); i++) {
            View childAt = this.f24653Q.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            m17109a((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$f */
    /* loaded from: classes2.dex */
    public static class C4347f {

        /* renamed from: a */
        public static final int f24705a = -1;

        /* renamed from: b */
        public TabLayout f24706b;

        /* renamed from: c */
        public C4349h f24707c;

        /* renamed from: d */
        private Object f24708d;

        /* renamed from: e */
        private Drawable f24709e;

        /* renamed from: f */
        private CharSequence f24710f;

        /* renamed from: g */
        private CharSequence f24711g;

        /* renamed from: h */
        private int f24712h = -1;

        /* renamed from: i */
        private View f24713i;

        @Nullable
        /* renamed from: a */
        public Object m17059a() {
            return this.f24708d;
        }

        @NonNull
        /* renamed from: a */
        public C4347f m17053a(@Nullable Object obj) {
            this.f24708d = obj;
            return this;
        }

        @Nullable
        /* renamed from: b */
        public View m17052b() {
            return this.f24713i;
        }

        @NonNull
        /* renamed from: a */
        public C4347f m17056a(@Nullable View view) {
            this.f24713i = view;
            m17039i();
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C4347f m17058a(@LayoutRes int i) {
            return m17056a(LayoutInflater.from(this.f24707c.getContext()).inflate(i, (ViewGroup) this.f24707c, false));
        }

        @Nullable
        /* renamed from: c */
        public Drawable m17048c() {
            return this.f24709e;
        }

        /* renamed from: d */
        public int m17046d() {
            return this.f24712h;
        }

        /* renamed from: b */
        void m17051b(int i) {
            this.f24712h = i;
        }

        @Nullable
        /* renamed from: e */
        public CharSequence m17044e() {
            return this.f24710f;
        }

        @NonNull
        /* renamed from: a */
        public C4347f m17057a(@Nullable Drawable drawable) {
            this.f24709e = drawable;
            m17039i();
            return this;
        }

        @NonNull
        /* renamed from: c */
        public C4347f m17047c(@DrawableRes int i) {
            TabLayout tabLayout = this.f24706b;
            if (tabLayout != null) {
                return m17057a(AppCompatResources.m43834b(tabLayout.getContext(), i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        /* renamed from: a */
        public C4347f m17054a(@Nullable CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f24711g) && !TextUtils.isEmpty(charSequence)) {
                this.f24707c.setContentDescription(charSequence);
            }
            this.f24710f = charSequence;
            m17039i();
            return this;
        }

        @NonNull
        /* renamed from: d */
        public C4347f m17045d(@StringRes int i) {
            TabLayout tabLayout = this.f24706b;
            if (tabLayout != null) {
                return m17054a(tabLayout.getResources().getText(i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: f */
        public void m17042f() {
            TabLayout tabLayout = this.f24706b;
            if (tabLayout != null) {
                tabLayout.m17085d(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: g */
        public boolean m17041g() {
            TabLayout tabLayout = this.f24706b;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.f24712h;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        /* renamed from: e */
        public C4347f m17043e(@StringRes int i) {
            TabLayout tabLayout = this.f24706b;
            if (tabLayout != null) {
                return m17049b(tabLayout.getResources().getText(i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        /* renamed from: b */
        public C4347f m17049b(@Nullable CharSequence charSequence) {
            this.f24711g = charSequence;
            m17039i();
            return this;
        }

        @Nullable
        /* renamed from: h */
        public CharSequence m17040h() {
            C4349h hVar = this.f24707c;
            if (hVar == null) {
                return null;
            }
            return hVar.getContentDescription();
        }

        /* renamed from: i */
        void m17039i() {
            C4349h hVar = this.f24707c;
            if (hVar != null) {
                hVar.m17027b();
            }
        }

        /* renamed from: j */
        void m17038j() {
            this.f24706b = null;
            this.f24707c = null;
            this.f24708d = null;
            this.f24709e = null;
            this.f24710f = null;
            this.f24711g = null;
            this.f24712h = -1;
            this.f24713i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.tabs.TabLayout$h */
    /* loaded from: classes2.dex */
    public class C4349h extends LinearLayout {

        /* renamed from: b */
        private C4347f f24718b;

        /* renamed from: c */
        private TextView f24719c;

        /* renamed from: d */
        private ImageView f24720d;

        /* renamed from: e */
        private View f24721e;

        /* renamed from: f */
        private TextView f24722f;

        /* renamed from: g */
        private ImageView f24723g;
        @Nullable

        /* renamed from: h */
        private Drawable f24724h;

        /* renamed from: i */
        private int f24725i = 2;

        public C4349h(Context context) {
            super(context);
            m17035a(context);
            ViewCompat.m39010b(this, TabLayout.this.f24668k, TabLayout.this.f24669l, TabLayout.this.f24670m, TabLayout.this.f24671n);
            setGravity(17);
            setOrientation(!TabLayout.this.f24646C ? 1 : 0);
            setClickable(true);
            ViewCompat.m39057a(this, PointerIconCompat.m38622a(getContext(), 1002));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m17035a(Context context) {
            if (TabLayout.this.f24680w != 0) {
                this.f24724h = AppCompatResources.m43834b(context, TabLayout.this.f24680w);
                Drawable drawable = this.f24724h;
                if (drawable != null && drawable.isStateful()) {
                    this.f24724h.setState(getDrawableState());
                }
            } else {
                this.f24724h = null;
            }
            Drawable gradientDrawable = new GradientDrawable();
            ((GradientDrawable) gradientDrawable).setColor(0);
            if (TabLayout.this.f24675r != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList a = RippleUtils.m17448a(TabLayout.this.f24675r);
                if (Build.VERSION.SDK_INT >= 21) {
                    if (TabLayout.this.f24648E) {
                        gradientDrawable = null;
                    }
                    if (TabLayout.this.f24648E) {
                        gradientDrawable2 = null;
                    }
                    gradientDrawable = new RippleDrawable(a, gradientDrawable, gradientDrawable2);
                } else {
                    Drawable g = DrawableCompat.m39476g(gradientDrawable2);
                    DrawableCompat.m39487a(g, a);
                    gradientDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, g});
                }
            }
            ViewCompat.m39067a(this, gradientDrawable);
            TabLayout.this.invalidate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m17034a(Canvas canvas) {
            Drawable drawable = this.f24724h;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f24724h.draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f24724h;
            boolean z = false;
            if (drawable != null && drawable.isStateful()) {
                z = false | this.f24724h.setState(drawableState);
            }
            if (z) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f24718b == null) {
                return performClick;
            }
            if (!performClick) {
                playSoundEffect(0);
            }
            this.f24718b.m17042f();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z && Build.VERSION.SDK_INT < 16) {
                sendAccessibilityEvent(4);
            }
            TextView textView = this.f24719c;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.f24720d;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.f24721e;
            if (view != null) {
                view.setSelected(z);
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(ActionBar.AbstractC0067c.class.getName());
        }

        @Override // android.view.View
        @TargetApi(14)
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(ActionBar.AbstractC0067c.class.getName());
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f24681x, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.f24719c != null) {
                float f = TabLayout.this.f24678u;
                int i3 = this.f24725i;
                ImageView imageView = this.f24720d;
                boolean z = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f24719c;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = TabLayout.this.f24679v;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.f24719c.getTextSize();
                int lineCount = this.f24719c.getLineCount();
                int a = TextViewCompat.m38266a(this.f24719c);
                int i4 = (f > textSize ? 1 : (f == textSize ? 0 : -1));
                if (i4 != 0 || (a >= 0 && i3 != a)) {
                    if (TabLayout.this.f24645B == 1 && i4 > 0 && lineCount == 1 && ((layout = this.f24719c.getLayout()) == null || m17033a(layout, 0, f) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        z = false;
                    }
                    if (z) {
                        this.f24719c.setTextSize(0, f);
                        this.f24719c.setMaxLines(i3);
                        super.onMeasure(i, i2);
                    }
                }
            }
        }

        /* renamed from: a */
        void m17031a(@Nullable C4347f fVar) {
            if (fVar != this.f24718b) {
                this.f24718b = fVar;
                m17027b();
            }
        }

        /* renamed from: a */
        void m17036a() {
            m17031a((C4347f) null);
            setSelected(false);
        }

        /* renamed from: b */
        final void m17027b() {
            C4347f fVar = this.f24718b;
            Drawable drawable = null;
            View b = fVar != null ? fVar.m17052b() : null;
            if (b != null) {
                ViewParent parent = b.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(b);
                    }
                    addView(b);
                }
                this.f24721e = b;
                TextView textView = this.f24719c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f24720d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f24720d.setImageDrawable(null);
                }
                this.f24722f = (TextView) b.findViewById(16908308);
                TextView textView2 = this.f24722f;
                if (textView2 != null) {
                    this.f24725i = TextViewCompat.m38266a(textView2);
                }
                this.f24723g = (ImageView) b.findViewById(16908294);
            } else {
                View view = this.f24721e;
                if (view != null) {
                    removeView(view);
                    this.f24721e = null;
                }
                this.f24722f = null;
                this.f24723g = null;
            }
            boolean z = false;
            if (this.f24721e == null) {
                if (this.f24720d == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(C4209R.C4212layout.design_layout_tab_icon, (ViewGroup) this, false);
                    addView(imageView2, 0);
                    this.f24720d = imageView2;
                }
                if (!(fVar == null || fVar.m17048c() == null)) {
                    drawable = DrawableCompat.m39476g(fVar.m17048c()).mutate();
                }
                if (drawable != null) {
                    DrawableCompat.m39487a(drawable, TabLayout.this.f24674q);
                    if (TabLayout.this.f24677t != null) {
                        DrawableCompat.m39484a(drawable, TabLayout.this.f24677t);
                    }
                }
                if (this.f24719c == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(C4209R.C4212layout.design_layout_tab_text, (ViewGroup) this, false);
                    addView(textView3);
                    this.f24719c = textView3;
                    this.f24725i = TextViewCompat.m38266a(this.f24719c);
                }
                TextViewCompat.m38265a(this.f24719c, TabLayout.this.f24672o);
                if (TabLayout.this.f24673p != null) {
                    this.f24719c.setTextColor(TabLayout.this.f24673p);
                }
                m17032a(this.f24719c, this.f24720d);
            } else if (!(this.f24722f == null && this.f24723g == null)) {
                m17032a(this.f24722f, this.f24723g);
            }
            if (fVar != null && !TextUtils.isEmpty(fVar.f24711g)) {
                setContentDescription(fVar.f24711g);
            }
            if (fVar != null && fVar.m17041g()) {
                z = true;
            }
            setSelected(z);
        }

        /* renamed from: c */
        final void m17026c() {
            setOrientation(!TabLayout.this.f24646C ? 1 : 0);
            if (this.f24722f == null && this.f24723g == null) {
                m17032a(this.f24719c, this.f24720d);
            } else {
                m17032a(this.f24722f, this.f24723g);
            }
        }

        /* renamed from: a */
        private void m17032a(@Nullable TextView textView, @Nullable ImageView imageView) {
            C4347f fVar = this.f24718b;
            Drawable mutate = (fVar == null || fVar.m17048c() == null) ? null : DrawableCompat.m39476g(this.f24718b.m17048c()).mutate();
            C4347f fVar2 = this.f24718b;
            CharSequence e = fVar2 != null ? fVar2.m17044e() : null;
            if (imageView != null) {
                if (mutate != null) {
                    imageView.setImageDrawable(mutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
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
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int c = (!z || imageView.getVisibility() != 0) ? 0 : TabLayout.this.m17089c(8);
                if (TabLayout.this.f24646C) {
                    if (c != MarginLayoutParamsCompat.m38389b(marginLayoutParams)) {
                        MarginLayoutParamsCompat.m38388b(marginLayoutParams, c);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (c != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = c;
                    MarginLayoutParamsCompat.m38388b(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            C4347f fVar3 = this.f24718b;
            CharSequence charSequence = fVar3 != null ? fVar3.f24711g : null;
            if (z) {
                charSequence = null;
            }
            TooltipCompat.m42678a(this, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public int m17024e() {
            View[] viewArr;
            int i = 0;
            int i2 = 0;
            boolean z = false;
            for (View view : new View[]{this.f24719c, this.f24720d, this.f24721e}) {
                if (view != null && view.getVisibility() == 0) {
                    i2 = z ? Math.min(i2, view.getLeft()) : view.getLeft();
                    i = z ? Math.max(i, view.getRight()) : view.getRight();
                    z = true;
                }
            }
            return i - i2;
        }

        /* renamed from: d */
        public C4347f m17025d() {
            return this.f24718b;
        }

        /* renamed from: a */
        private float m17033a(Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.tabs.TabLayout$e */
    /* loaded from: classes2.dex */
    public class C4344e extends LinearLayout {

        /* renamed from: b */
        float f24689b;

        /* renamed from: d */
        private int f24691d;

        /* renamed from: j */
        private ValueAnimator f24697j;

        /* renamed from: a */
        int f24688a = -1;

        /* renamed from: g */
        private int f24694g = -1;

        /* renamed from: h */
        private int f24695h = -1;

        /* renamed from: i */
        private int f24696i = -1;

        /* renamed from: e */
        private final Paint f24692e = new Paint();

        /* renamed from: f */
        private final GradientDrawable f24693f = new GradientDrawable();

        C4344e(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        /* renamed from: a */
        void m17067a(int i) {
            if (this.f24692e.getColor() != i) {
                this.f24692e.setColor(i);
                ViewCompat.m38979h(this);
            }
        }

        /* renamed from: b */
        void m17062b(int i) {
            if (this.f24691d != i) {
                this.f24691d = i;
                ViewCompat.m38979h(this);
            }
        }

        /* renamed from: a */
        boolean m17068a() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (getChildAt(i).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        void m17066a(int i, float f) {
            ValueAnimator valueAnimator = this.f24697j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f24697j.cancel();
            }
            this.f24688a = i;
            this.f24689b = f;
            m17060c();
        }

        /* renamed from: b */
        float m17063b() {
            return this.f24688a + this.f24689b;
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
            if (Build.VERSION.SDK_INT < 23 && this.f24694g != i) {
                requestLayout();
                this.f24694g = i;
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) == 1073741824) {
                boolean z = true;
                if (TabLayout.this.f24645B == 1 && TabLayout.this.f24682y == 1) {
                    int childCount = getChildCount();
                    int i3 = 0;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = getChildAt(i4);
                        if (childAt.getVisibility() == 0) {
                            i3 = Math.max(i3, childAt.getMeasuredWidth());
                        }
                    }
                    if (i3 > 0) {
                        if (i3 * childCount <= getMeasuredWidth() - (TabLayout.this.m17089c(16) * 2)) {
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
                            TabLayout tabLayout = TabLayout.this;
                            tabLayout.f24682y = 0;
                            tabLayout.m17098a(false);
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
            ValueAnimator valueAnimator = this.f24697j;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m17060c();
                return;
            }
            this.f24697j.cancel();
            m17061b(this.f24688a, Math.round((1.0f - this.f24697j.getAnimatedFraction()) * ((float) this.f24697j.getDuration())));
        }

        /* renamed from: c */
        private void m17060c() {
            int i;
            int i2;
            View childAt = getChildAt(this.f24688a);
            if (childAt == null || childAt.getWidth() <= 0) {
                i2 = -1;
                i = -1;
            } else {
                i2 = childAt.getLeft();
                i = childAt.getRight();
                if (!TabLayout.this.f24647D && (childAt instanceof C4349h)) {
                    m17064a((C4349h) childAt, TabLayout.this.f24652P);
                    i2 = (int) TabLayout.this.f24652P.left;
                    i = (int) TabLayout.this.f24652P.right;
                }
                if (this.f24689b > 0.0f && this.f24688a < getChildCount() - 1) {
                    View childAt2 = getChildAt(this.f24688a + 1);
                    int left = childAt2.getLeft();
                    int right = childAt2.getRight();
                    if (!TabLayout.this.f24647D && (childAt2 instanceof C4349h)) {
                        m17064a((C4349h) childAt2, TabLayout.this.f24652P);
                        left = (int) TabLayout.this.f24652P.left;
                        right = (int) TabLayout.this.f24652P.right;
                    }
                    float f = this.f24689b;
                    i2 = (int) ((left * f) + ((1.0f - f) * i2));
                    i = (int) ((right * f) + ((1.0f - f) * i));
                }
            }
            m17065a(i2, i);
        }

        /* renamed from: a */
        void m17065a(int i, int i2) {
            if (i != this.f24695h || i2 != this.f24696i) {
                this.f24695h = i;
                this.f24696i = i2;
                ViewCompat.m38979h(this);
            }
        }

        /* renamed from: b */
        void m17061b(final int i, int i2) {
            final int i3;
            final int i4;
            ValueAnimator valueAnimator = this.f24697j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f24697j.cancel();
            }
            View childAt = getChildAt(i);
            if (childAt == null) {
                m17060c();
                return;
            }
            int left = childAt.getLeft();
            int right = childAt.getRight();
            if (TabLayout.this.f24647D || !(childAt instanceof C4349h)) {
                i4 = left;
                i3 = right;
            } else {
                m17064a((C4349h) childAt, TabLayout.this.f24652P);
                i4 = (int) TabLayout.this.f24652P.left;
                i3 = (int) TabLayout.this.f24652P.right;
            }
            final int i5 = this.f24695h;
            final int i6 = this.f24696i;
            if (i5 != i4 || i6 != i3) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.f24697j = valueAnimator2;
                valueAnimator2.setInterpolator(C4213a.f23704b);
                valueAnimator2.setDuration(i2);
                valueAnimator2.setFloatValues(0.0f, 1.0f);
                valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.tabs.TabLayout.e.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float animatedFraction = valueAnimator3.getAnimatedFraction();
                        C4344e.this.m17065a(C4213a.m18109a(i5, i4, animatedFraction), C4213a.m18109a(i6, i3, animatedFraction));
                    }
                });
                valueAnimator2.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.tabs.TabLayout.e.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        C4344e eVar = C4344e.this;
                        eVar.f24688a = i;
                        eVar.f24689b = 0.0f;
                    }
                });
                valueAnimator2.start();
            }
        }

        /* renamed from: a */
        private void m17064a(C4349h hVar, RectF rectF) {
            int e = hVar.m17024e();
            if (e < TabLayout.this.m17089c(24)) {
                e = TabLayout.this.m17089c(24);
            }
            int left = (hVar.getLeft() + hVar.getRight()) / 2;
            int i = e / 2;
            rectF.set(left - i, 0.0f, left + i, 0.0f);
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int i = 0;
            int intrinsicHeight = TabLayout.this.f24676s != null ? TabLayout.this.f24676s.getIntrinsicHeight() : 0;
            int i2 = this.f24691d;
            if (i2 >= 0) {
                intrinsicHeight = i2;
            }
            switch (TabLayout.this.f24644A) {
                case 0:
                    i = getHeight() - intrinsicHeight;
                    intrinsicHeight = getHeight();
                    break;
                case 1:
                    i = (getHeight() - intrinsicHeight) / 2;
                    intrinsicHeight = (getHeight() + intrinsicHeight) / 2;
                    break;
                case 2:
                    break;
                case 3:
                    intrinsicHeight = getHeight();
                    break;
                default:
                    intrinsicHeight = 0;
                    break;
            }
            int i3 = this.f24695h;
            if (i3 >= 0 && this.f24696i > i3) {
                Drawable g = DrawableCompat.m39476g(TabLayout.this.f24676s != null ? TabLayout.this.f24676s : this.f24693f);
                g.setBounds(this.f24695h, i, this.f24696i, intrinsicHeight);
                if (this.f24692e != null) {
                    if (Build.VERSION.SDK_INT == 21) {
                        g.setColorFilter(this.f24692e.getColor(), PorterDuff.Mode.SRC_IN);
                    } else {
                        DrawableCompat.m39489a(g, this.f24692e.getColor());
                    }
                }
                g.draw(canvas);
            }
            super.draw(canvas);
        }
    }

    /* renamed from: b */
    private static ColorStateList m17095b(int i, int i2) {
        return new ColorStateList(new int[][]{SELECTED_STATE_SET, EMPTY_STATE_SET}, new int[]{i2, i});
    }

    @Dimension(unit = 0)
    private int getDefaultHeight() {
        int size = this.f24650N.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                C4347f fVar = this.f24650N.get(i);
                if (fVar != null && fVar.m17048c() != null && !TextUtils.isEmpty(fVar.m17044e())) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return (!z || this.f24646C) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i = this.f24654R;
        if (i != -1) {
            return i;
        }
        if (this.f24645B == 0) {
            return this.f24656T;
        }
        return 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    int getTabMaxWidth() {
        return this.f24681x;
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$g */
    /* loaded from: classes2.dex */
    public static class C4348g implements ViewPager.AbstractC1246d {

        /* renamed from: a */
        private final WeakReference<TabLayout> f24714a;

        /* renamed from: b */
        private int f24715b;

        /* renamed from: c */
        private int f24716c;

        public C4348g(TabLayout tabLayout) {
            this.f24714a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
            this.f24715b = this.f24716c;
            this.f24716c = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
            TabLayout tabLayout = this.f24714a.get();
            if (tabLayout != null) {
                boolean z = false;
                boolean z2 = this.f24716c != 2 || this.f24715b == 1;
                if (!(this.f24716c == 2 && this.f24715b == 0)) {
                    z = true;
                }
                tabLayout.m17112a(i, f, z2, z);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            TabLayout tabLayout = this.f24714a.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i && i < tabLayout.getTabCount()) {
                int i2 = this.f24716c;
                tabLayout.m17091b(tabLayout.m17115a(i), i2 == 0 || (i2 == 2 && this.f24715b == 0));
            }
        }

        /* renamed from: a */
        void m17037a() {
            this.f24716c = 0;
            this.f24715b = 0;
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$i */
    /* loaded from: classes2.dex */
    public static class C4350i implements AbstractC4342c {

        /* renamed from: a */
        private final ViewPager f24726a;

        @Override // com.google.android.material.tabs.TabLayout.AbstractC4341b
        /* renamed from: b */
        public void mo17022b(C4347f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC4341b
        /* renamed from: c */
        public void mo17021c(C4347f fVar) {
        }

        public C4350i(ViewPager viewPager) {
            this.f24726a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC4341b
        /* renamed from: a */
        public void mo17023a(C4347f fVar) {
            this.f24726a.setCurrentItem(fVar.m17046d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.tabs.TabLayout$d */
    /* loaded from: classes2.dex */
    public class C4343d extends DataSetObserver {
        C4343d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.m17077h();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.m17077h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.tabs.TabLayout$a */
    /* loaded from: classes2.dex */
    public class C4340a implements ViewPager.AbstractC1245c {

        /* renamed from: b */
        private boolean f24686b;

        C4340a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1245c
        /* renamed from: a */
        public void mo17070a(@NonNull ViewPager viewPager, @Nullable PagerAdapter aVar, @Nullable PagerAdapter aVar2) {
            if (TabLayout.this.f24649F == viewPager) {
                TabLayout.this.m17106a(aVar2, this.f24686b);
            }
        }

        /* renamed from: a */
        void m17069a(boolean z) {
            this.f24686b = z;
        }
    }
}
