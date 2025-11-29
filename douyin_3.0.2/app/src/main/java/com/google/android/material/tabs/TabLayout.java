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
import androidx.core.p029h.C0414h;
import androidx.core.view.GravityCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.C3846R;
import com.google.android.material.internal.C3947l;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p202a.C3850a;
import com.google.android.material.p207f.MaterialResources;
import com.google.android.material.p208g.RippleUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

@ViewPager.DecorView
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {
    @Dimension(unit = 0)

    /* renamed from: G */
    private static final int f22601G = 72;
    @Dimension(unit = 0)

    /* renamed from: H */
    private static final int f22602H = 48;
    @Dimension(unit = 0)

    /* renamed from: I */
    private static final int f22603I = 56;
    @Dimension(unit = 0)

    /* renamed from: J */
    private static final int f22604J = 24;

    /* renamed from: K */
    private static final int f22605K = -1;

    /* renamed from: L */
    private static final int f22606L = 300;

    /* renamed from: M */
    private static final C0414h.AbstractC0415a<C3984f> f22607M = new C0414h.C0417c(16);
    @Dimension(unit = 0)

    /* renamed from: a */
    static final int f22608a = 8;
    @Dimension(unit = 0)

    /* renamed from: b */
    static final int f22609b = 16;

    /* renamed from: c */
    public static final int f22610c = 0;

    /* renamed from: d */
    public static final int f22611d = 1;

    /* renamed from: e */
    public static final int f22612e = 0;

    /* renamed from: f */
    public static final int f22613f = 1;

    /* renamed from: g */
    public static final int f22614g = 0;

    /* renamed from: h */
    public static final int f22615h = 1;

    /* renamed from: i */
    public static final int f22616i = 2;

    /* renamed from: j */
    public static final int f22617j = 3;

    /* renamed from: A */
    int f22618A;

    /* renamed from: B */
    int f22619B;

    /* renamed from: C */
    boolean f22620C;

    /* renamed from: D */
    boolean f22621D;

    /* renamed from: E */
    boolean f22622E;

    /* renamed from: F */
    ViewPager f22623F;

    /* renamed from: N */
    private final ArrayList<C3984f> f22624N;

    /* renamed from: O */
    private C3984f f22625O;

    /* renamed from: P */
    private final RectF f22626P;

    /* renamed from: Q */
    private final C3981e f22627Q;

    /* renamed from: R */
    private final int f22628R;

    /* renamed from: S */
    private final int f22629S;

    /* renamed from: T */
    private final int f22630T;

    /* renamed from: U */
    private int f22631U;

    /* renamed from: V */
    private AbstractC3978b f22632V;

    /* renamed from: W */
    private final ArrayList<AbstractC3978b> f22633W;

    /* renamed from: aa */
    private AbstractC3978b f22634aa;

    /* renamed from: ab */
    private ValueAnimator f22635ab;

    /* renamed from: ac */
    private PagerAdapter f22636ac;

    /* renamed from: ad */
    private DataSetObserver f22637ad;

    /* renamed from: ae */
    private C3985g f22638ae;

    /* renamed from: af */
    private C3977a f22639af;

    /* renamed from: ag */
    private boolean f22640ag;

    /* renamed from: ah */
    private final C0414h.AbstractC0415a<C3986h> f22641ah;

    /* renamed from: k */
    int f22642k;

    /* renamed from: l */
    int f22643l;

    /* renamed from: m */
    int f22644m;

    /* renamed from: n */
    int f22645n;

    /* renamed from: o */
    int f22646o;

    /* renamed from: p */
    ColorStateList f22647p;

    /* renamed from: q */
    ColorStateList f22648q;

    /* renamed from: r */
    ColorStateList f22649r;
    @Nullable

    /* renamed from: s */
    Drawable f22650s;

    /* renamed from: t */
    PorterDuff.Mode f22651t;

    /* renamed from: u */
    float f22652u;

    /* renamed from: v */
    float f22653v;

    /* renamed from: w */
    final int f22654w;

    /* renamed from: x */
    int f22655x;

    /* renamed from: y */
    int f22656y;

    /* renamed from: z */
    int f22657z;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface TabGravity {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public @interface TabIndicatorGravity {
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC3978b<T extends C3984f> {
        /* renamed from: a */
        void mo14438a(T t);

        /* renamed from: b */
        void mo14437b(T t);

        /* renamed from: c */
        void mo14436c(T t);
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC3979c extends AbstractC3978b<C3984f> {
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C3846R.attr.tabStyle);
    }

    /* JADX WARN: Finally extract failed */
    public TabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22624N = new ArrayList<>();
        this.f22626P = new RectF();
        this.f22655x = Integer.MAX_VALUE;
        this.f22633W = new ArrayList<>();
        this.f22641ah = new C0414h.C0416b(12);
        setHorizontalScrollBarEnabled(false);
        this.f22627Q = new C3981e(context);
        super.addView(this.f22627Q, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray a = ThemeEnforcement.m14635a(context, attributeSet, C3846R.styleable.TabLayout, i, C3846R.style.Widget_Design_TabLayout, C3846R.styleable.TabLayout_tabTextAppearance);
        this.f22627Q.m14477b(a.getDimensionPixelSize(C3846R.styleable.TabLayout_tabIndicatorHeight, -1));
        this.f22627Q.m14482a(a.getColor(C3846R.styleable.TabLayout_tabIndicatorColor, 0));
        setSelectedTabIndicator(MaterialResources.m14971b(context, a, C3846R.styleable.TabLayout_tabIndicator));
        setSelectedTabIndicatorGravity(a.getInt(C3846R.styleable.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorFullWidth(a.getBoolean(C3846R.styleable.TabLayout_tabIndicatorFullWidth, true));
        int dimensionPixelSize = a.getDimensionPixelSize(C3846R.styleable.TabLayout_tabPadding, 0);
        this.f22645n = dimensionPixelSize;
        this.f22644m = dimensionPixelSize;
        this.f22643l = dimensionPixelSize;
        this.f22642k = dimensionPixelSize;
        this.f22642k = a.getDimensionPixelSize(C3846R.styleable.TabLayout_tabPaddingStart, this.f22642k);
        this.f22643l = a.getDimensionPixelSize(C3846R.styleable.TabLayout_tabPaddingTop, this.f22643l);
        this.f22644m = a.getDimensionPixelSize(C3846R.styleable.TabLayout_tabPaddingEnd, this.f22644m);
        this.f22645n = a.getDimensionPixelSize(C3846R.styleable.TabLayout_tabPaddingBottom, this.f22645n);
        this.f22646o = a.getResourceId(C3846R.styleable.TabLayout_tabTextAppearance, C3846R.style.TextAppearance_Design_Tab);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(this.f22646o, C0060R.styleable.TextAppearance);
        try {
            this.f22652u = obtainStyledAttributes.getDimensionPixelSize(C0060R.styleable.TextAppearance_android_textSize, 0);
            this.f22647p = MaterialResources.m14973a(context, obtainStyledAttributes, C0060R.styleable.TextAppearance_android_textColor);
            obtainStyledAttributes.recycle();
            if (a.hasValue(C3846R.styleable.TabLayout_tabTextColor)) {
                this.f22647p = MaterialResources.m14973a(context, a, C3846R.styleable.TabLayout_tabTextColor);
            }
            if (a.hasValue(C3846R.styleable.TabLayout_tabSelectedTextColor)) {
                this.f22647p = m14510b(this.f22647p.getDefaultColor(), a.getColor(C3846R.styleable.TabLayout_tabSelectedTextColor, 0));
            }
            this.f22648q = MaterialResources.m14973a(context, a, C3846R.styleable.TabLayout_tabIconTint);
            this.f22651t = C3947l.m14626a(a.getInt(C3846R.styleable.TabLayout_tabIconTintMode, -1), null);
            this.f22649r = MaterialResources.m14973a(context, a, C3846R.styleable.TabLayout_tabRippleColor);
            this.f22657z = a.getInt(C3846R.styleable.TabLayout_tabIndicatorAnimationDuration, 300);
            this.f22628R = a.getDimensionPixelSize(C3846R.styleable.TabLayout_tabMinWidth, -1);
            this.f22629S = a.getDimensionPixelSize(C3846R.styleable.TabLayout_tabMaxWidth, -1);
            this.f22654w = a.getResourceId(C3846R.styleable.TabLayout_tabBackground, 0);
            this.f22631U = a.getDimensionPixelSize(C3846R.styleable.TabLayout_tabContentStart, 0);
            this.f22619B = a.getInt(C3846R.styleable.TabLayout_tabMode, 1);
            this.f22656y = a.getInt(C3846R.styleable.TabLayout_tabGravity, 0);
            this.f22620C = a.getBoolean(C3846R.styleable.TabLayout_tabInlineLabel, false);
            this.f22622E = a.getBoolean(C3846R.styleable.TabLayout_tabUnboundedRipple, false);
            a.recycle();
            Resources resources = getResources();
            this.f22653v = resources.getDimensionPixelSize(C3846R.dimen.design_tab_text_size_2line);
            this.f22630T = resources.getDimensionPixelSize(C3846R.dimen.design_tab_scrollable_min_width);
            m14486l();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i) {
        this.f22627Q.m14482a(i);
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.f22627Q.m14477b(i);
    }

    /* renamed from: a */
    public void m14528a(int i, float f, boolean z) {
        m14527a(i, f, z, true);
    }

    /* renamed from: a */
    void m14527a(int i, float f, boolean z, boolean z2) {
        int round = Math.round(i + f);
        if (round >= 0 && round < this.f22627Q.getChildCount()) {
            if (z2) {
                this.f22627Q.m14481a(i, f);
            }
            ValueAnimator valueAnimator = this.f22635ab;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f22635ab.cancel();
            }
            scrollTo(m14529a(i, f), 0);
            if (z) {
                setSelectedTabView(round);
            }
        }
    }

    /* renamed from: a */
    public void m14518a(@NonNull C3984f fVar) {
        m14515a(fVar, this.f22624N.isEmpty());
    }

    /* renamed from: a */
    public void m14517a(@NonNull C3984f fVar, int i) {
        m14516a(fVar, i, this.f22624N.isEmpty());
    }

    /* renamed from: a */
    public void m14515a(@NonNull C3984f fVar, boolean z) {
        m14516a(fVar, this.f22624N.size(), z);
    }

    /* renamed from: a */
    public void m14516a(@NonNull C3984f fVar, int i, boolean z) {
        if (fVar.f22680b == this) {
            m14507b(fVar, i);
            m14495f(fVar);
            if (z) {
                fVar.m14457f();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    /* renamed from: a */
    private void m14520a(@NonNull TabItem tabItem) {
        C3984f b = m14512b();
        if (tabItem.f22598a != null) {
            b.m14469a(tabItem.f22598a);
        }
        if (tabItem.f22599b != null) {
            b.m14472a(tabItem.f22599b);
        }
        if (tabItem.f22600c != 0) {
            b.m14473a(tabItem.f22600c);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            b.m14464b(tabItem.getContentDescription());
        }
        m14518a(b);
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable AbstractC3978b bVar) {
        AbstractC3978b bVar2 = this.f22632V;
        if (bVar2 != null) {
            m14509b(bVar2);
        }
        this.f22632V = bVar;
        if (bVar != null) {
            m14519a(bVar);
        }
    }

    /* renamed from: a */
    public void m14519a(@NonNull AbstractC3978b bVar) {
        if (!this.f22633W.contains(bVar)) {
            this.f22633W.add(bVar);
        }
    }

    /* renamed from: b */
    public void m14509b(@NonNull AbstractC3978b bVar) {
        this.f22633W.remove(bVar);
    }

    /* renamed from: a */
    public void m14531a() {
        this.f22633W.clear();
    }

    @NonNull
    /* renamed from: b */
    public C3984f m14512b() {
        C3984f c = m14505c();
        c.f22680b = this;
        c.f22681c = m14497e(c);
        return c;
    }

    /* renamed from: c */
    protected C3984f m14505c() {
        C3984f a = f22607M.mo24236a();
        return a == null ? new C3984f() : a;
    }

    /* renamed from: b */
    protected boolean m14508b(C3984f fVar) {
        return f22607M.mo24235a(fVar);
    }

    public int getTabCount() {
        return this.f22624N.size();
    }

    @Nullable
    /* renamed from: a */
    public C3984f m14530a(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return this.f22624N.get(i);
    }

    public int getSelectedTabPosition() {
        C3984f fVar = this.f22625O;
        if (fVar != null) {
            return fVar.m14461d();
        }
        return -1;
    }

    /* renamed from: c */
    public void m14503c(C3984f fVar) {
        if (fVar.f22680b == this) {
            m14511b(fVar.m14461d());
            return;
        }
        throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
    }

    /* renamed from: b */
    public void m14511b(int i) {
        C3984f fVar = this.f22625O;
        int d = fVar != null ? fVar.m14461d() : 0;
        m14501d(i);
        C3984f remove = this.f22624N.remove(i);
        if (remove != null) {
            remove.m14453j();
            m14508b(remove);
        }
        int size = this.f22624N.size();
        for (int i2 = i; i2 < size; i2++) {
            this.f22624N.get(i2).m14466b(i2);
        }
        if (d == i) {
            m14500d(this.f22624N.isEmpty() ? null : this.f22624N.get(Math.max(0, i - 1)));
        }
    }

    /* renamed from: d */
    public void m14502d() {
        for (int childCount = this.f22627Q.getChildCount() - 1; childCount >= 0; childCount--) {
            m14501d(childCount);
        }
        Iterator<C3984f> it = this.f22624N.iterator();
        while (it.hasNext()) {
            C3984f next = it.next();
            it.remove();
            next.m14453j();
            m14508b(next);
        }
        this.f22625O = null;
    }

    public void setTabMode(int i) {
        if (i != this.f22619B) {
            this.f22619B = i;
            m14486l();
        }
    }

    public int getTabMode() {
        return this.f22619B;
    }

    public void setTabGravity(int i) {
        if (this.f22656y != i) {
            this.f22656y = i;
            m14486l();
        }
    }

    public int getTabGravity() {
        return this.f22656y;
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.f22618A != i) {
            this.f22618A = i;
            ViewCompat.m35217h(this.f22627Q);
        }
    }

    public int getTabIndicatorGravity() {
        return this.f22618A;
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.f22621D = z;
        ViewCompat.m35217h(this.f22627Q);
    }

    /* renamed from: e */
    public boolean m14499e() {
        return this.f22621D;
    }

    public void setInlineLabel(boolean z) {
        if (this.f22620C != z) {
            this.f22620C = z;
            for (int i = 0; i < this.f22627Q.getChildCount(); i++) {
                View childAt = this.f22627Q.getChildAt(i);
                if (childAt instanceof C3986h) {
                    ((C3986h) childAt).m14441c();
                }
            }
            m14486l();
        }
    }

    public void setInlineLabelResource(@BoolRes int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    /* renamed from: f */
    public boolean m14496f() {
        return this.f22620C;
    }

    public void setUnboundedRipple(boolean z) {
        if (this.f22622E != z) {
            this.f22622E = z;
            for (int i = 0; i < this.f22627Q.getChildCount(); i++) {
                View childAt = this.f22627Q.getChildAt(i);
                if (childAt instanceof C3986h) {
                    ((C3986h) childAt).m14450a(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(@BoolRes int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    /* renamed from: g */
    public boolean m14494g() {
        return this.f22622E;
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.f22647p != colorStateList) {
            this.f22647p = colorStateList;
            m14490i();
        }
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.f22647p;
    }

    /* renamed from: a */
    public void m14526a(int i, int i2) {
        setTabTextColors(m14510b(i, i2));
    }

    public void setTabIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f22648q != colorStateList) {
            this.f22648q = colorStateList;
            m14490i();
        }
    }

    public void setTabIconTintResource(@ColorRes int i) {
        setTabIconTint(AppCompatResources.m38903a(getContext(), i));
    }

    @Nullable
    public ColorStateList getTabIconTint() {
        return this.f22648q;
    }

    @Nullable
    public ColorStateList getTabRippleColor() {
        return this.f22649r;
    }

    public void setTabRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f22649r != colorStateList) {
            this.f22649r = colorStateList;
            for (int i = 0; i < this.f22627Q.getChildCount(); i++) {
                View childAt = this.f22627Q.getChildAt(i);
                if (childAt instanceof C3986h) {
                    ((C3986h) childAt).m14450a(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(@ColorRes int i) {
        setTabRippleColor(AppCompatResources.m38903a(getContext(), i));
    }

    @Nullable
    public Drawable getTabSelectedIndicator() {
        return this.f22650s;
    }

    public void setSelectedTabIndicator(@Nullable Drawable drawable) {
        if (this.f22650s != drawable) {
            this.f22650s = drawable;
            ViewCompat.m35217h(this.f22627Q);
        }
    }

    public void setSelectedTabIndicator(@DrawableRes int i) {
        if (i != 0) {
            setSelectedTabIndicator(AppCompatResources.m38901b(getContext(), i));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        m14523a(viewPager, true);
    }

    /* renamed from: a */
    public void m14523a(@Nullable ViewPager viewPager, boolean z) {
        m14522a(viewPager, z, false);
    }

    /* renamed from: a */
    private void m14522a(@Nullable ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.f22623F;
        if (viewPager2 != null) {
            C3985g gVar = this.f22638ae;
            if (gVar != null) {
                viewPager2.m31133b(gVar);
            }
            C3977a aVar = this.f22639af;
            if (aVar != null) {
                this.f22623F.m31134b(aVar);
            }
        }
        AbstractC3978b bVar = this.f22634aa;
        if (bVar != null) {
            m14509b(bVar);
            this.f22634aa = null;
        }
        if (viewPager != null) {
            this.f22623F = viewPager;
            if (this.f22638ae == null) {
                this.f22638ae = new C3985g(this);
            }
            this.f22638ae.m14452a();
            viewPager.m31144a(this.f22638ae);
            this.f22634aa = new C3987i(viewPager);
            m14519a(this.f22634aa);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                m14521a(adapter, z);
            }
            if (this.f22639af == null) {
                this.f22639af = new C3977a();
            }
            this.f22639af.m14484a(z);
            viewPager.m31145a(this.f22639af);
            m14528a(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f22623F = null;
            m14521a((PagerAdapter) null, false);
        }
        this.f22640ag = z2;
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable PagerAdapter aVar) {
        m14521a(aVar, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f22623F == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m14522a((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f22640ag) {
            setupWithViewPager(null);
            this.f22640ag = false;
        }
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f22627Q.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    /* renamed from: a */
    void m14521a(@Nullable PagerAdapter aVar, boolean z) {
        DataSetObserver dataSetObserver;
        PagerAdapter aVar2 = this.f22636ac;
        if (!(aVar2 == null || (dataSetObserver = this.f22637ad) == null)) {
            aVar2.m31098b(dataSetObserver);
        }
        this.f22636ac = aVar;
        if (z && aVar != null) {
            if (this.f22637ad == null) {
                this.f22637ad = new C3980d();
            }
            aVar.m31104a(this.f22637ad);
        }
        m14492h();
    }

    /* renamed from: h */
    void m14492h() {
        int currentItem;
        m14502d();
        PagerAdapter aVar = this.f22636ac;
        if (aVar != null) {
            int b = aVar.mo4051b();
            for (int i = 0; i < b; i++) {
                m14515a(m14512b().m14469a(this.f22636ac.mo7095c(i)), false);
            }
            ViewPager viewPager = this.f22623F;
            if (viewPager != null && b > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                m14500d(m14530a(currentItem));
            }
        }
    }

    /* renamed from: i */
    private void m14490i() {
        int size = this.f22624N.size();
        for (int i = 0; i < size; i++) {
            this.f22624N.get(i).m14454i();
        }
    }

    /* renamed from: e */
    private C3986h m14497e(@NonNull C3984f fVar) {
        C0414h.AbstractC0415a<C3986h> aVar = this.f22641ah;
        C3986h a = aVar != null ? aVar.mo24236a() : null;
        if (a == null) {
            a = new C3986h(getContext());
        }
        a.m14446a(fVar);
        a.setFocusable(true);
        a.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(fVar.f22685g)) {
            a.setContentDescription(fVar.f22684f);
        } else {
            a.setContentDescription(fVar.f22685g);
        }
        return a;
    }

    /* renamed from: b */
    private void m14507b(C3984f fVar, int i) {
        fVar.m14466b(i);
        this.f22624N.add(i, fVar);
        int size = this.f22624N.size();
        while (true) {
            i++;
            if (i < size) {
                this.f22624N.get(i).m14466b(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: f */
    private void m14495f(C3984f fVar) {
        this.f22627Q.addView(fVar.f22681c, fVar.m14461d(), m14488j());
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m14525a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        m14525a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m14525a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m14525a(view);
    }

    /* renamed from: a */
    private void m14525a(View view) {
        if (view instanceof TabItem) {
            m14520a((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* renamed from: j */
    private LinearLayout.LayoutParams m14488j() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m14524a(layoutParams);
        return layoutParams;
    }

    /* renamed from: a */
    private void m14524a(LinearLayout.LayoutParams layoutParams) {
        if (this.f22619B == 1 && this.f22656y == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
            return;
        }
        layoutParams.width = -2;
        layoutParams.weight = 0.0f;
    }

    @Dimension(unit = 1)
    /* renamed from: c */
    int m14504c(@Dimension(unit = 0) int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i = 0; i < this.f22627Q.getChildCount(); i++) {
            View childAt = this.f22627Q.getChildAt(i);
            if (childAt instanceof C3986h) {
                ((C3986h) childAt).m14449a(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int c = m14504c(getDefaultHeight()) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(c, View.MeasureSpec.getSize(i2)), 1073741824);
        } else if (mode == 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(c, 1073741824);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int i3 = this.f22629S;
            if (i3 <= 0) {
                i3 = size - m14504c(56);
            }
            this.f22655x = i3;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            boolean z = false;
            View childAt = getChildAt(0);
            switch (this.f22619B) {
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
    private void m14501d(int i) {
        C3986h hVar = (C3986h) this.f22627Q.getChildAt(i);
        this.f22627Q.removeViewAt(i);
        if (hVar != null) {
            hVar.m14451a();
            this.f22641ah.mo24235a(hVar);
        }
        requestLayout();
    }

    /* renamed from: e */
    private void m14498e(int i) {
        if (i != -1) {
            if (getWindowToken() == null || !ViewCompat.m35274ae(this) || this.f22627Q.m14483a()) {
                m14528a(i, 0.0f, true);
                return;
            }
            int scrollX = getScrollX();
            int a = m14529a(i, 0.0f);
            if (scrollX != a) {
                m14487k();
                this.f22635ab.setIntValues(scrollX, a);
                this.f22635ab.start();
            }
            this.f22627Q.m14476b(i, this.f22657z);
        }
    }

    /* renamed from: k */
    private void m14487k() {
        if (this.f22635ab == null) {
            this.f22635ab = new ValueAnimator();
            this.f22635ab.setInterpolator(C3850a.f21678b);
            this.f22635ab.setDuration(this.f22657z);
            this.f22635ab.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.tabs.TabLayout.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                }
            });
        }
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m14487k();
        this.f22635ab.addListener(animatorListener);
    }

    private void setSelectedTabView(int i) {
        int childCount = this.f22627Q.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = this.f22627Q.getChildAt(i2);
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
    void m14500d(C3984f fVar) {
        m14506b(fVar, true);
    }

    /* renamed from: b */
    void m14506b(C3984f fVar, boolean z) {
        C3984f fVar2 = this.f22625O;
        if (fVar2 != fVar) {
            int d = fVar != null ? fVar.m14461d() : -1;
            if (z) {
                if ((fVar2 == null || fVar2.m14461d() == -1) && d != -1) {
                    m14528a(d, 0.0f, true);
                } else {
                    m14498e(d);
                }
                if (d != -1) {
                    setSelectedTabView(d);
                }
            }
            this.f22625O = fVar;
            if (fVar2 != null) {
                m14491h(fVar2);
            }
            if (fVar != null) {
                m14493g(fVar);
            }
        } else if (fVar2 != null) {
            m14489i(fVar);
            m14498e(fVar.m14461d());
        }
    }

    /* renamed from: g */
    private void m14493g(@NonNull C3984f fVar) {
        for (int size = this.f22633W.size() - 1; size >= 0; size--) {
            this.f22633W.get(size).mo14438a(fVar);
        }
    }

    /* renamed from: h */
    private void m14491h(@NonNull C3984f fVar) {
        for (int size = this.f22633W.size() - 1; size >= 0; size--) {
            this.f22633W.get(size).mo14437b(fVar);
        }
    }

    /* renamed from: i */
    private void m14489i(@NonNull C3984f fVar) {
        for (int size = this.f22633W.size() - 1; size >= 0; size--) {
            this.f22633W.get(size).mo14436c(fVar);
        }
    }

    /* renamed from: a */
    private int m14529a(int i, float f) {
        int i2 = 0;
        if (this.f22619B != 0) {
            return 0;
        }
        View childAt = this.f22627Q.getChildAt(i);
        int i3 = i + 1;
        View childAt2 = i3 < this.f22627Q.getChildCount() ? this.f22627Q.getChildAt(i3) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        if (childAt2 != null) {
            i2 = childAt2.getWidth();
        }
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i4 = (int) ((width + i2) * 0.5f * f);
        return ViewCompat.m35191p(this) == 0 ? left + i4 : left - i4;
    }

    /* renamed from: l */
    private void m14486l() {
        ViewCompat.m35248b(this.f22627Q, this.f22619B == 0 ? Math.max(0, this.f22631U - this.f22642k) : 0, 0, 0, 0);
        switch (this.f22619B) {
            case 0:
                this.f22627Q.setGravity(GravityCompat.f4069b);
                break;
            case 1:
                this.f22627Q.setGravity(1);
                break;
        }
        m14513a(true);
    }

    /* renamed from: a */
    void m14513a(boolean z) {
        for (int i = 0; i < this.f22627Q.getChildCount(); i++) {
            View childAt = this.f22627Q.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            m14524a((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$f */
    /* loaded from: classes.dex */
    public static class C3984f {

        /* renamed from: a */
        public static final int f22679a = -1;

        /* renamed from: b */
        public TabLayout f22680b;

        /* renamed from: c */
        public C3986h f22681c;

        /* renamed from: d */
        private Object f22682d;

        /* renamed from: e */
        private Drawable f22683e;

        /* renamed from: f */
        private CharSequence f22684f;

        /* renamed from: g */
        private CharSequence f22685g;

        /* renamed from: h */
        private int f22686h = -1;

        /* renamed from: i */
        private View f22687i;

        @Nullable
        /* renamed from: a */
        public Object m14474a() {
            return this.f22682d;
        }

        @NonNull
        /* renamed from: a */
        public C3984f m14468a(@Nullable Object obj) {
            this.f22682d = obj;
            return this;
        }

        @Nullable
        /* renamed from: b */
        public View m14467b() {
            return this.f22687i;
        }

        @NonNull
        /* renamed from: a */
        public C3984f m14471a(@Nullable View view) {
            this.f22687i = view;
            m14454i();
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C3984f m14473a(@LayoutRes int i) {
            return m14471a(LayoutInflater.from(this.f22681c.getContext()).inflate(i, (ViewGroup) this.f22681c, false));
        }

        @Nullable
        /* renamed from: c */
        public Drawable m14463c() {
            return this.f22683e;
        }

        /* renamed from: d */
        public int m14461d() {
            return this.f22686h;
        }

        /* renamed from: b */
        void m14466b(int i) {
            this.f22686h = i;
        }

        @Nullable
        /* renamed from: e */
        public CharSequence m14459e() {
            return this.f22684f;
        }

        @NonNull
        /* renamed from: a */
        public C3984f m14472a(@Nullable Drawable drawable) {
            this.f22683e = drawable;
            m14454i();
            return this;
        }

        @NonNull
        /* renamed from: c */
        public C3984f m14462c(@DrawableRes int i) {
            TabLayout tabLayout = this.f22680b;
            if (tabLayout != null) {
                return m14472a(AppCompatResources.m38901b(tabLayout.getContext(), i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        /* renamed from: a */
        public C3984f m14469a(@Nullable CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f22685g) && !TextUtils.isEmpty(charSequence)) {
                this.f22681c.setContentDescription(charSequence);
            }
            this.f22684f = charSequence;
            m14454i();
            return this;
        }

        @NonNull
        /* renamed from: d */
        public C3984f m14460d(@StringRes int i) {
            TabLayout tabLayout = this.f22680b;
            if (tabLayout != null) {
                return m14469a(tabLayout.getResources().getText(i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: f */
        public void m14457f() {
            TabLayout tabLayout = this.f22680b;
            if (tabLayout != null) {
                tabLayout.m14500d(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: g */
        public boolean m14456g() {
            TabLayout tabLayout = this.f22680b;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.f22686h;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        /* renamed from: e */
        public C3984f m14458e(@StringRes int i) {
            TabLayout tabLayout = this.f22680b;
            if (tabLayout != null) {
                return m14464b(tabLayout.getResources().getText(i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        /* renamed from: b */
        public C3984f m14464b(@Nullable CharSequence charSequence) {
            this.f22685g = charSequence;
            m14454i();
            return this;
        }

        @Nullable
        /* renamed from: h */
        public CharSequence m14455h() {
            C3986h hVar = this.f22681c;
            if (hVar == null) {
                return null;
            }
            return hVar.getContentDescription();
        }

        /* renamed from: i */
        void m14454i() {
            C3986h hVar = this.f22681c;
            if (hVar != null) {
                hVar.m14442b();
            }
        }

        /* renamed from: j */
        void m14453j() {
            this.f22680b = null;
            this.f22681c = null;
            this.f22682d = null;
            this.f22683e = null;
            this.f22684f = null;
            this.f22685g = null;
            this.f22686h = -1;
            this.f22687i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.tabs.TabLayout$h */
    /* loaded from: classes.dex */
    public class C3986h extends LinearLayout {

        /* renamed from: b */
        private C3984f f22692b;

        /* renamed from: c */
        private TextView f22693c;

        /* renamed from: d */
        private ImageView f22694d;

        /* renamed from: e */
        private View f22695e;

        /* renamed from: f */
        private TextView f22696f;

        /* renamed from: g */
        private ImageView f22697g;
        @Nullable

        /* renamed from: h */
        private Drawable f22698h;

        /* renamed from: i */
        private int f22699i = 2;

        public C3986h(Context context) {
            super(context);
            m14450a(context);
            ViewCompat.m35248b(this, TabLayout.this.f22642k, TabLayout.this.f22643l, TabLayout.this.f22644m, TabLayout.this.f22645n);
            setGravity(17);
            setOrientation(!TabLayout.this.f22620C ? 1 : 0);
            setClickable(true);
            ViewCompat.m35288a(this, PointerIconCompat.m34611a(getContext(), 1002));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m14450a(Context context) {
            if (TabLayout.this.f22654w != 0) {
                this.f22698h = AppCompatResources.m38901b(context, TabLayout.this.f22654w);
                Drawable drawable = this.f22698h;
                if (drawable != null && drawable.isStateful()) {
                    this.f22698h.setState(getDrawableState());
                }
            } else {
                this.f22698h = null;
            }
            Drawable gradientDrawable = new GradientDrawable();
            ((GradientDrawable) gradientDrawable).setColor(0);
            if (TabLayout.this.f22649r != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList a = RippleUtils.m14863a(TabLayout.this.f22649r);
                if (Build.VERSION.SDK_INT >= 21) {
                    if (TabLayout.this.f22622E) {
                        gradientDrawable = null;
                    }
                    if (TabLayout.this.f22622E) {
                        gradientDrawable2 = null;
                    }
                    gradientDrawable = new RippleDrawable(a, gradientDrawable, gradientDrawable2);
                } else {
                    Drawable g = DrawableCompat.m35677g(gradientDrawable2);
                    DrawableCompat.m35688a(g, a);
                    gradientDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, g});
                }
            }
            ViewCompat.m35300a(this, gradientDrawable);
            TabLayout.this.invalidate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m14449a(Canvas canvas) {
            Drawable drawable = this.f22698h;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f22698h.draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f22698h;
            boolean z = false;
            if (drawable != null && drawable.isStateful()) {
                z = false | this.f22698h.setState(drawableState);
            }
            if (z) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f22692b == null) {
                return performClick;
            }
            if (!performClick) {
                playSoundEffect(0);
            }
            this.f22692b.m14457f();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z && Build.VERSION.SDK_INT < 16) {
                sendAccessibilityEvent(4);
            }
            TextView textView = this.f22693c;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.f22694d;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.f22695e;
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
                i = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f22655x, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.f22693c != null) {
                float f = TabLayout.this.f22652u;
                int i3 = this.f22699i;
                ImageView imageView = this.f22694d;
                boolean z = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f22693c;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = TabLayout.this.f22653v;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.f22693c.getTextSize();
                int lineCount = this.f22693c.getLineCount();
                int a = TextViewCompat.m34562a(this.f22693c);
                int i4 = (f > textSize ? 1 : (f == textSize ? 0 : -1));
                if (i4 != 0 || (a >= 0 && i3 != a)) {
                    if (TabLayout.this.f22619B == 1 && i4 > 0 && lineCount == 1 && ((layout = this.f22693c.getLayout()) == null || m14448a(layout, 0, f) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        z = false;
                    }
                    if (z) {
                        this.f22693c.setTextSize(0, f);
                        this.f22693c.setMaxLines(i3);
                        super.onMeasure(i, i2);
                    }
                }
            }
        }

        /* renamed from: a */
        void m14446a(@Nullable C3984f fVar) {
            if (fVar != this.f22692b) {
                this.f22692b = fVar;
                m14442b();
            }
        }

        /* renamed from: a */
        void m14451a() {
            m14446a((C3984f) null);
            setSelected(false);
        }

        /* renamed from: b */
        final void m14442b() {
            C3984f fVar = this.f22692b;
            Drawable drawable = null;
            View b = fVar != null ? fVar.m14467b() : null;
            if (b != null) {
                ViewParent parent = b.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(b);
                    }
                    addView(b);
                }
                this.f22695e = b;
                TextView textView = this.f22693c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f22694d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f22694d.setImageDrawable(null);
                }
                this.f22696f = (TextView) b.findViewById(16908308);
                TextView textView2 = this.f22696f;
                if (textView2 != null) {
                    this.f22699i = TextViewCompat.m34562a(textView2);
                }
                this.f22697g = (ImageView) b.findViewById(16908294);
            } else {
                View view = this.f22695e;
                if (view != null) {
                    removeView(view);
                    this.f22695e = null;
                }
                this.f22696f = null;
                this.f22697g = null;
            }
            boolean z = false;
            if (this.f22695e == null) {
                if (this.f22694d == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(C3846R.C3849layout.design_layout_tab_icon, (ViewGroup) this, false);
                    addView(imageView2, 0);
                    this.f22694d = imageView2;
                }
                if (!(fVar == null || fVar.m14463c() == null)) {
                    drawable = DrawableCompat.m35677g(fVar.m14463c()).mutate();
                }
                if (drawable != null) {
                    DrawableCompat.m35688a(drawable, TabLayout.this.f22648q);
                    if (TabLayout.this.f22651t != null) {
                        DrawableCompat.m35685a(drawable, TabLayout.this.f22651t);
                    }
                }
                if (this.f22693c == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(C3846R.C3849layout.design_layout_tab_text, (ViewGroup) this, false);
                    addView(textView3);
                    this.f22693c = textView3;
                    this.f22699i = TextViewCompat.m34562a(this.f22693c);
                }
                TextViewCompat.m34561a(this.f22693c, TabLayout.this.f22646o);
                if (TabLayout.this.f22647p != null) {
                    this.f22693c.setTextColor(TabLayout.this.f22647p);
                }
                m14447a(this.f22693c, this.f22694d);
            } else if (!(this.f22696f == null && this.f22697g == null)) {
                m14447a(this.f22696f, this.f22697g);
            }
            if (fVar != null && !TextUtils.isEmpty(fVar.f22685g)) {
                setContentDescription(fVar.f22685g);
            }
            if (fVar != null && fVar.m14456g()) {
                z = true;
            }
            setSelected(z);
        }

        /* renamed from: c */
        final void m14441c() {
            setOrientation(!TabLayout.this.f22620C ? 1 : 0);
            if (this.f22696f == null && this.f22697g == null) {
                m14447a(this.f22693c, this.f22694d);
            } else {
                m14447a(this.f22696f, this.f22697g);
            }
        }

        /* renamed from: a */
        private void m14447a(@Nullable TextView textView, @Nullable ImageView imageView) {
            C3984f fVar = this.f22692b;
            Drawable mutate = (fVar == null || fVar.m14463c() == null) ? null : DrawableCompat.m35677g(this.f22692b.m14463c()).mutate();
            C3984f fVar2 = this.f22692b;
            CharSequence e = fVar2 != null ? fVar2.m14459e() : null;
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
                int c = (!z || imageView.getVisibility() != 0) ? 0 : TabLayout.this.m14504c(8);
                if (TabLayout.this.f22620C) {
                    if (c != MarginLayoutParamsCompat.m34685b(marginLayoutParams)) {
                        MarginLayoutParamsCompat.m34684b(marginLayoutParams, c);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (c != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = c;
                    MarginLayoutParamsCompat.m34684b(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            C3984f fVar3 = this.f22692b;
            CharSequence charSequence = fVar3 != null ? fVar3.f22685g : null;
            if (z) {
                charSequence = null;
            }
            TooltipCompat.m37758a(this, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public int m14439e() {
            View[] viewArr;
            int i = 0;
            int i2 = 0;
            boolean z = false;
            for (View view : new View[]{this.f22693c, this.f22694d, this.f22695e}) {
                if (view != null && view.getVisibility() == 0) {
                    i2 = z ? Math.min(i2, view.getLeft()) : view.getLeft();
                    i = z ? Math.max(i, view.getRight()) : view.getRight();
                    z = true;
                }
            }
            return i - i2;
        }

        /* renamed from: d */
        public C3984f m14440d() {
            return this.f22692b;
        }

        /* renamed from: a */
        private float m14448a(Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.tabs.TabLayout$e */
    /* loaded from: classes.dex */
    public class C3981e extends LinearLayout {

        /* renamed from: b */
        float f22663b;

        /* renamed from: d */
        private int f22665d;

        /* renamed from: j */
        private ValueAnimator f22671j;

        /* renamed from: a */
        int f22662a = -1;

        /* renamed from: g */
        private int f22668g = -1;

        /* renamed from: h */
        private int f22669h = -1;

        /* renamed from: i */
        private int f22670i = -1;

        /* renamed from: e */
        private final Paint f22666e = new Paint();

        /* renamed from: f */
        private final GradientDrawable f22667f = new GradientDrawable();

        C3981e(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        /* renamed from: a */
        void m14482a(int i) {
            if (this.f22666e.getColor() != i) {
                this.f22666e.setColor(i);
                ViewCompat.m35217h(this);
            }
        }

        /* renamed from: b */
        void m14477b(int i) {
            if (this.f22665d != i) {
                this.f22665d = i;
                ViewCompat.m35217h(this);
            }
        }

        /* renamed from: a */
        boolean m14483a() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (getChildAt(i).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        void m14481a(int i, float f) {
            ValueAnimator valueAnimator = this.f22671j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f22671j.cancel();
            }
            this.f22662a = i;
            this.f22663b = f;
            m14475c();
        }

        /* renamed from: b */
        float m14478b() {
            return this.f22662a + this.f22663b;
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
            if (Build.VERSION.SDK_INT < 23 && this.f22668g != i) {
                requestLayout();
                this.f22668g = i;
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) == 1073741824) {
                boolean z = true;
                if (TabLayout.this.f22619B == 1 && TabLayout.this.f22656y == 1) {
                    int childCount = getChildCount();
                    int i3 = 0;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = getChildAt(i4);
                        if (childAt.getVisibility() == 0) {
                            i3 = Math.max(i3, childAt.getMeasuredWidth());
                        }
                    }
                    if (i3 > 0) {
                        if (i3 * childCount <= getMeasuredWidth() - (TabLayout.this.m14504c(16) * 2)) {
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
                            tabLayout.f22656y = 0;
                            tabLayout.m14513a(false);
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
            ValueAnimator valueAnimator = this.f22671j;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m14475c();
                return;
            }
            this.f22671j.cancel();
            m14476b(this.f22662a, Math.round((1.0f - this.f22671j.getAnimatedFraction()) * ((float) this.f22671j.getDuration())));
        }

        /* renamed from: c */
        private void m14475c() {
            int i;
            int i2;
            View childAt = getChildAt(this.f22662a);
            if (childAt == null || childAt.getWidth() <= 0) {
                i2 = -1;
                i = -1;
            } else {
                i2 = childAt.getLeft();
                i = childAt.getRight();
                if (!TabLayout.this.f22621D && (childAt instanceof C3986h)) {
                    m14479a((C3986h) childAt, TabLayout.this.f22626P);
                    i2 = (int) TabLayout.this.f22626P.left;
                    i = (int) TabLayout.this.f22626P.right;
                }
                if (this.f22663b > 0.0f && this.f22662a < getChildCount() - 1) {
                    View childAt2 = getChildAt(this.f22662a + 1);
                    int left = childAt2.getLeft();
                    int right = childAt2.getRight();
                    if (!TabLayout.this.f22621D && (childAt2 instanceof C3986h)) {
                        m14479a((C3986h) childAt2, TabLayout.this.f22626P);
                        left = (int) TabLayout.this.f22626P.left;
                        right = (int) TabLayout.this.f22626P.right;
                    }
                    float f = this.f22663b;
                    i2 = (int) ((left * f) + ((1.0f - f) * i2));
                    i = (int) ((right * f) + ((1.0f - f) * i));
                }
            }
            m14480a(i2, i);
        }

        /* renamed from: a */
        void m14480a(int i, int i2) {
            if (i != this.f22669h || i2 != this.f22670i) {
                this.f22669h = i;
                this.f22670i = i2;
                ViewCompat.m35217h(this);
            }
        }

        /* renamed from: b */
        void m14476b(final int i, int i2) {
            final int i3;
            final int i4;
            ValueAnimator valueAnimator = this.f22671j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f22671j.cancel();
            }
            View childAt = getChildAt(i);
            if (childAt == null) {
                m14475c();
                return;
            }
            int left = childAt.getLeft();
            int right = childAt.getRight();
            if (TabLayout.this.f22621D || !(childAt instanceof C3986h)) {
                i4 = left;
                i3 = right;
            } else {
                m14479a((C3986h) childAt, TabLayout.this.f22626P);
                i4 = (int) TabLayout.this.f22626P.left;
                i3 = (int) TabLayout.this.f22626P.right;
            }
            final int i5 = this.f22669h;
            final int i6 = this.f22670i;
            if (i5 != i4 || i6 != i3) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.f22671j = valueAnimator2;
                valueAnimator2.setInterpolator(C3850a.f21678b);
                valueAnimator2.setDuration(i2);
                valueAnimator2.setFloatValues(0.0f, 1.0f);
                valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.tabs.TabLayout.e.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float animatedFraction = valueAnimator3.getAnimatedFraction();
                        C3981e.this.m14480a(C3850a.m15524a(i5, i4, animatedFraction), C3850a.m15524a(i6, i3, animatedFraction));
                    }
                });
                valueAnimator2.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.tabs.TabLayout.e.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        C3981e eVar = C3981e.this;
                        eVar.f22662a = i;
                        eVar.f22663b = 0.0f;
                    }
                });
                valueAnimator2.start();
            }
        }

        /* renamed from: a */
        private void m14479a(C3986h hVar, RectF rectF) {
            int e = hVar.m14439e();
            if (e < TabLayout.this.m14504c(24)) {
                e = TabLayout.this.m14504c(24);
            }
            int left = (hVar.getLeft() + hVar.getRight()) / 2;
            int i = e / 2;
            rectF.set(left - i, 0.0f, left + i, 0.0f);
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int i = 0;
            int intrinsicHeight = TabLayout.this.f22650s != null ? TabLayout.this.f22650s.getIntrinsicHeight() : 0;
            int i2 = this.f22665d;
            if (i2 >= 0) {
                intrinsicHeight = i2;
            }
            switch (TabLayout.this.f22618A) {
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
            int i3 = this.f22669h;
            if (i3 >= 0 && this.f22670i > i3) {
                Drawable g = DrawableCompat.m35677g(TabLayout.this.f22650s != null ? TabLayout.this.f22650s : this.f22667f);
                g.setBounds(this.f22669h, i, this.f22670i, intrinsicHeight);
                if (this.f22666e != null) {
                    if (Build.VERSION.SDK_INT == 21) {
                        g.setColorFilter(this.f22666e.getColor(), PorterDuff.Mode.SRC_IN);
                    } else {
                        DrawableCompat.m35690a(g, this.f22666e.getColor());
                    }
                }
                g.draw(canvas);
            }
            super.draw(canvas);
        }
    }

    /* renamed from: b */
    private static ColorStateList m14510b(int i, int i2) {
        return new ColorStateList(new int[][]{SELECTED_STATE_SET, EMPTY_STATE_SET}, new int[]{i2, i});
    }

    @Dimension(unit = 0)
    private int getDefaultHeight() {
        int size = this.f22624N.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                C3984f fVar = this.f22624N.get(i);
                if (fVar != null && fVar.m14463c() != null && !TextUtils.isEmpty(fVar.m14459e())) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return (!z || this.f22620C) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i = this.f22628R;
        if (i != -1) {
            return i;
        }
        if (this.f22619B == 0) {
            return this.f22630T;
        }
        return 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    int getTabMaxWidth() {
        return this.f22655x;
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$g */
    /* loaded from: classes.dex */
    public static class C3985g implements ViewPager.AbstractC1085d {

        /* renamed from: a */
        private final WeakReference<TabLayout> f22688a;

        /* renamed from: b */
        private int f22689b;

        /* renamed from: c */
        private int f22690c;

        public C3985g(TabLayout tabLayout) {
            this.f22688a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: b */
        public void mo4082b(int i) {
            this.f22689b = this.f22690c;
            this.f22690c = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4095a(int i, float f, int i2) {
            TabLayout tabLayout = this.f22688a.get();
            if (tabLayout != null) {
                boolean z = false;
                boolean z2 = this.f22690c != 2 || this.f22689b == 1;
                if (!(this.f22690c == 2 && this.f22689b == 0)) {
                    z = true;
                }
                tabLayout.m14527a(i, f, z2, z);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4096a(int i) {
            TabLayout tabLayout = this.f22688a.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i && i < tabLayout.getTabCount()) {
                int i2 = this.f22690c;
                tabLayout.m14506b(tabLayout.m14530a(i), i2 == 0 || (i2 == 2 && this.f22689b == 0));
            }
        }

        /* renamed from: a */
        void m14452a() {
            this.f22690c = 0;
            this.f22689b = 0;
        }
    }

    /* renamed from: com.google.android.material.tabs.TabLayout$i */
    /* loaded from: classes.dex */
    public static class C3987i implements AbstractC3979c {

        /* renamed from: a */
        private final ViewPager f22700a;

        @Override // com.google.android.material.tabs.TabLayout.AbstractC3978b
        /* renamed from: b */
        public void mo14437b(C3984f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC3978b
        /* renamed from: c */
        public void mo14436c(C3984f fVar) {
        }

        public C3987i(ViewPager viewPager) {
            this.f22700a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.AbstractC3978b
        /* renamed from: a */
        public void mo14438a(C3984f fVar) {
            this.f22700a.setCurrentItem(fVar.m14461d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.tabs.TabLayout$d */
    /* loaded from: classes.dex */
    public class C3980d extends DataSetObserver {
        C3980d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.m14492h();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.m14492h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.tabs.TabLayout$a */
    /* loaded from: classes.dex */
    public class C3977a implements ViewPager.AbstractC1084c {

        /* renamed from: b */
        private boolean f22660b;

        C3977a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1084c
        /* renamed from: a */
        public void mo14485a(@NonNull ViewPager viewPager, @Nullable PagerAdapter aVar, @Nullable PagerAdapter aVar2) {
            if (TabLayout.this.f22623F == viewPager) {
                TabLayout.this.m14521a(aVar2, this.f22660b);
            }
        }

        /* renamed from: a */
        void m14484a(boolean z) {
            this.f22660b = z;
        }
    }
}
