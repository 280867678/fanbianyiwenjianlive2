package android.support.design.widget;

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
import android.support.design.C0101a;
import android.support.design.internal.C0131c;
import android.support.design.internal.ThemeEnforcement;
import android.support.design.p015a.AnimationUtils;
import android.support.design.p020e.MaterialResources;
import android.support.design.p021f.RippleUtils;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.p033f.C0357k;
import android.support.p025v4.view.MarginLayoutParamsCompat;
import android.support.p025v4.view.PagerAdapter;
import android.support.p025v4.view.PointerIconCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.ViewPager;
import android.support.p025v4.widget.TextViewCompat;
import android.support.p036v7.app.ActionBar;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.support.p036v7.widget.TooltipCompat;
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
import com.zhihu.matisse.filter.Filter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

@ViewPager.AbstractC0462a
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: w */
    private static final C0357k.AbstractC0358a<C0198f> f1252w = new C0357k.C0360c(16);

    /* renamed from: A */
    private final C0195e f1253A;

    /* renamed from: B */
    private final int f1254B;

    /* renamed from: C */
    private final int f1255C;

    /* renamed from: D */
    private final int f1256D;

    /* renamed from: E */
    private int f1257E;

    /* renamed from: F */
    private AbstractC0192b f1258F;

    /* renamed from: G */
    private final ArrayList<AbstractC0192b> f1259G;

    /* renamed from: H */
    private AbstractC0192b f1260H;

    /* renamed from: I */
    private ValueAnimator f1261I;

    /* renamed from: J */
    private PagerAdapter f1262J;

    /* renamed from: K */
    private DataSetObserver f1263K;

    /* renamed from: L */
    private C0199g f1264L;

    /* renamed from: M */
    private C0191a f1265M;

    /* renamed from: N */
    private boolean f1266N;

    /* renamed from: O */
    private final C0357k.AbstractC0358a<C0200h> f1267O;

    /* renamed from: a */
    int f1268a;

    /* renamed from: b */
    int f1269b;

    /* renamed from: c */
    int f1270c;

    /* renamed from: d */
    int f1271d;

    /* renamed from: e */
    int f1272e;

    /* renamed from: f */
    ColorStateList f1273f;

    /* renamed from: g */
    ColorStateList f1274g;

    /* renamed from: h */
    ColorStateList f1275h;

    /* renamed from: i */
    Drawable f1276i;

    /* renamed from: j */
    PorterDuff.Mode f1277j;

    /* renamed from: k */
    float f1278k;

    /* renamed from: l */
    float f1279l;

    /* renamed from: m */
    final int f1280m;

    /* renamed from: n */
    int f1281n;

    /* renamed from: o */
    int f1282o;

    /* renamed from: p */
    int f1283p;

    /* renamed from: q */
    int f1284q;

    /* renamed from: r */
    int f1285r;

    /* renamed from: s */
    boolean f1286s;

    /* renamed from: t */
    boolean f1287t;

    /* renamed from: u */
    boolean f1288u;

    /* renamed from: v */
    ViewPager f1289v;

    /* renamed from: x */
    private final ArrayList<C0198f> f1290x;

    /* renamed from: y */
    private C0198f f1291y;

    /* renamed from: z */
    private final RectF f1292z;

    /* renamed from: android.support.design.widget.TabLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC0192b<T extends C0198f> {
        /* renamed from: a */
        void mo25105a(T t);

        /* renamed from: b */
        void mo25104b(T t);

        /* renamed from: c */
        void mo25103c(T t);
    }

    /* renamed from: android.support.design.widget.TabLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC0193c extends AbstractC0192b {
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0101a.C0103b.tabStyle);
    }

    /* JADX WARN: Finally extract failed */
    public TabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1290x = new ArrayList<>();
        this.f1292z = new RectF();
        this.f1281n = Filter.MAX;
        this.f1259G = new ArrayList<>();
        this.f1267O = new C0357k.C0359b(12);
        setHorizontalScrollBarEnabled(false);
        this.f1253A = new C0195e(context);
        super.addView(this.f1253A, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray a = ThemeEnforcement.m25469a(context, attributeSet, C0101a.C0110i.TabLayout, i, C0101a.C0109h.Widget_Design_TabLayout, C0101a.C0110i.TabLayout_tabTextAppearance);
        this.f1253A.m25136b(a.getDimensionPixelSize(C0101a.C0110i.TabLayout_tabIndicatorHeight, -1));
        this.f1253A.m25141a(a.getColor(C0101a.C0110i.TabLayout_tabIndicatorColor, 0));
        setSelectedTabIndicator(MaterialResources.m25513b(context, a, C0101a.C0110i.TabLayout_tabIndicator));
        setSelectedTabIndicatorGravity(a.getInt(C0101a.C0110i.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorFullWidth(a.getBoolean(C0101a.C0110i.TabLayout_tabIndicatorFullWidth, true));
        int dimensionPixelSize = a.getDimensionPixelSize(C0101a.C0110i.TabLayout_tabPadding, 0);
        this.f1271d = dimensionPixelSize;
        this.f1270c = dimensionPixelSize;
        this.f1269b = dimensionPixelSize;
        this.f1268a = dimensionPixelSize;
        this.f1268a = a.getDimensionPixelSize(C0101a.C0110i.TabLayout_tabPaddingStart, this.f1268a);
        this.f1269b = a.getDimensionPixelSize(C0101a.C0110i.TabLayout_tabPaddingTop, this.f1269b);
        this.f1270c = a.getDimensionPixelSize(C0101a.C0110i.TabLayout_tabPaddingEnd, this.f1270c);
        this.f1271d = a.getDimensionPixelSize(C0101a.C0110i.TabLayout_tabPaddingBottom, this.f1271d);
        this.f1272e = a.getResourceId(C0101a.C0110i.TabLayout_tabTextAppearance, C0101a.C0109h.TextAppearance_Design_Tab);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(this.f1272e, C0512a.C0522j.TextAppearance);
        try {
            this.f1278k = obtainStyledAttributes.getDimensionPixelSize(C0512a.C0522j.TextAppearance_android_textSize, 0);
            this.f1273f = MaterialResources.m25514a(context, obtainStyledAttributes, C0512a.C0522j.TextAppearance_android_textColor);
            obtainStyledAttributes.recycle();
            if (a.hasValue(C0101a.C0110i.TabLayout_tabTextColor)) {
                this.f1273f = MaterialResources.m25514a(context, a, C0101a.C0110i.TabLayout_tabTextColor);
            }
            if (a.hasValue(C0101a.C0110i.TabLayout_tabSelectedTextColor)) {
                this.f1273f = m25176a(this.f1273f.getDefaultColor(), a.getColor(C0101a.C0110i.TabLayout_tabSelectedTextColor, 0));
            }
            this.f1274g = MaterialResources.m25514a(context, a, C0101a.C0110i.TabLayout_tabIconTint);
            this.f1277j = C0131c.m25463a(a.getInt(C0101a.C0110i.TabLayout_tabIconTintMode, -1), null);
            this.f1275h = MaterialResources.m25514a(context, a, C0101a.C0110i.TabLayout_tabRippleColor);
            this.f1283p = a.getInt(C0101a.C0110i.TabLayout_tabIndicatorAnimationDuration, 300);
            this.f1254B = a.getDimensionPixelSize(C0101a.C0110i.TabLayout_tabMinWidth, -1);
            this.f1255C = a.getDimensionPixelSize(C0101a.C0110i.TabLayout_tabMaxWidth, -1);
            this.f1280m = a.getResourceId(C0101a.C0110i.TabLayout_tabBackground, 0);
            this.f1257E = a.getDimensionPixelSize(C0101a.C0110i.TabLayout_tabContentStart, 0);
            this.f1285r = a.getInt(C0101a.C0110i.TabLayout_tabMode, 1);
            this.f1282o = a.getInt(C0101a.C0110i.TabLayout_tabGravity, 0);
            this.f1286s = a.getBoolean(C0101a.C0110i.TabLayout_tabInlineLabel, false);
            this.f1288u = a.getBoolean(C0101a.C0110i.TabLayout_tabUnboundedRipple, false);
            a.recycle();
            Resources resources = getResources();
            this.f1279l = resources.getDimensionPixelSize(C0101a.C0104c.design_tab_text_size_2line);
            this.f1256D = resources.getDimensionPixelSize(C0101a.C0104c.design_tab_scrollable_min_width);
            m25145h();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.f1253A.m25141a(i);
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.f1253A.m25136b(i);
    }

    /* renamed from: a */
    public void m25178a(int i, float f, boolean z) {
        m25177a(i, f, z, true);
    }

    /* renamed from: a */
    void m25177a(int i, float f, boolean z, boolean z2) {
        int round = Math.round(i + f);
        if (round >= 0 && round < this.f1253A.getChildCount()) {
            if (z2) {
                this.f1253A.m25140a(i, f);
            }
            ValueAnimator valueAnimator = this.f1261I;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f1261I.cancel();
            }
            scrollTo(m25179a(i, f), 0);
            if (z) {
                setSelectedTabView(round);
            }
        }
    }

    /* renamed from: a */
    public void m25174a(C0198f fVar) {
        m25171a(fVar, this.f1290x.isEmpty());
    }

    /* renamed from: a */
    public void m25171a(C0198f fVar, boolean z) {
        m25172a(fVar, this.f1290x.size(), z);
    }

    /* renamed from: a */
    public void m25172a(C0198f fVar, int i, boolean z) {
        if (fVar.f1314a == this) {
            m25173a(fVar, i);
            m25150e(fVar);
            if (z) {
                fVar.m25122e();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    /* renamed from: a */
    private void m25169a(TabItem nVar) {
        C0198f a = m25181a();
        if (nVar.f1505a != null) {
            a.m25129a(nVar.f1505a);
        }
        if (nVar.f1506b != null) {
            a.m25132a(nVar.f1506b);
        }
        if (nVar.f1507c != 0) {
            a.m25133a(nVar.f1507c);
        }
        if (!TextUtils.isEmpty(nVar.getContentDescription())) {
            a.m25125b(nVar.getContentDescription());
        }
        m25174a(a);
    }

    @Deprecated
    public void setOnTabSelectedListener(AbstractC0192b bVar) {
        AbstractC0192b bVar2 = this.f1258F;
        if (bVar2 != null) {
            m25160b(bVar2);
        }
        this.f1258F = bVar;
        if (bVar != null) {
            m25175a(bVar);
        }
    }

    /* renamed from: a */
    public void m25175a(AbstractC0192b bVar) {
        if (!this.f1259G.contains(bVar)) {
            this.f1259G.add(bVar);
        }
    }

    /* renamed from: b */
    public void m25160b(AbstractC0192b bVar) {
        this.f1259G.remove(bVar);
    }

    /* renamed from: a */
    public C0198f m25181a() {
        C0198f b = m25162b();
        b.f1314a = this;
        b.f1315b = m25152d(b);
        return b;
    }

    /* renamed from: b */
    protected C0198f m25162b() {
        C0198f a = f1252w.mo11247a();
        return a == null ? new C0198f() : a;
    }

    /* renamed from: b */
    protected boolean m25159b(C0198f fVar) {
        return f1252w.mo11246a(fVar);
    }

    public int getTabCount() {
        return this.f1290x.size();
    }

    /* renamed from: a */
    public C0198f m25180a(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return this.f1290x.get(i);
    }

    public int getSelectedTabPosition() {
        C0198f fVar = this.f1291y;
        if (fVar != null) {
            return fVar.m25124c();
        }
        return -1;
    }

    /* renamed from: c */
    public void m25157c() {
        for (int childCount = this.f1253A.getChildCount() - 1; childCount >= 0; childCount--) {
            m25156c(childCount);
        }
        Iterator<C0198f> it2 = this.f1290x.iterator();
        while (it2.hasNext()) {
            C0198f next = it2.next();
            it2.remove();
            next.m25119h();
            m25159b(next);
        }
        this.f1291y = null;
    }

    public void setTabMode(int i) {
        if (i != this.f1285r) {
            this.f1285r = i;
            m25145h();
        }
    }

    public int getTabMode() {
        return this.f1285r;
    }

    public void setTabGravity(int i) {
        if (this.f1282o != i) {
            this.f1282o = i;
            m25145h();
        }
    }

    public int getTabGravity() {
        return this.f1282o;
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.f1284q != i) {
            this.f1284q = i;
            ViewCompat.m23675d(this.f1253A);
        }
    }

    public int getTabIndicatorGravity() {
        return this.f1284q;
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.f1287t = z;
        ViewCompat.m23675d(this.f1253A);
    }

    public void setInlineLabel(boolean z) {
        if (this.f1286s != z) {
            this.f1286s = z;
            for (int i = 0; i < this.f1253A.getChildCount(); i++) {
                View childAt = this.f1253A.getChildAt(i);
                if (childAt instanceof C0200h) {
                    ((C0200h) childAt).m25107c();
                }
            }
            m25145h();
        }
    }

    public void setInlineLabelResource(int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    public void setUnboundedRipple(boolean z) {
        if (this.f1288u != z) {
            this.f1288u = z;
            for (int i = 0; i < this.f1253A.getChildCount(); i++) {
                View childAt = this.f1253A.getChildAt(i);
                if (childAt instanceof C0200h) {
                    ((C0200h) childAt).m25116a(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f1273f != colorStateList) {
            this.f1273f = colorStateList;
            m25151e();
        }
    }

    public ColorStateList getTabTextColors() {
        return this.f1273f;
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.f1274g != colorStateList) {
            this.f1274g = colorStateList;
            m25151e();
        }
    }

    public void setTabIconTintResource(int i) {
        setTabIconTint(AppCompatResources.m23189a(getContext(), i));
    }

    public ColorStateList getTabIconTint() {
        return this.f1274g;
    }

    public ColorStateList getTabRippleColor() {
        return this.f1275h;
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f1275h != colorStateList) {
            this.f1275h = colorStateList;
            for (int i = 0; i < this.f1253A.getChildCount(); i++) {
                View childAt = this.f1253A.getChildAt(i);
                if (childAt instanceof C0200h) {
                    ((C0200h) childAt).m25116a(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i) {
        setTabRippleColor(AppCompatResources.m23189a(getContext(), i));
    }

    public Drawable getTabSelectedIndicator() {
        return this.f1276i;
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (this.f1276i != drawable) {
            this.f1276i = drawable;
            ViewCompat.m23675d(this.f1253A);
        }
    }

    public void setSelectedTabIndicator(int i) {
        if (i != 0) {
            setSelectedTabIndicator(AppCompatResources.m23187b(getContext(), i));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    public void setupWithViewPager(ViewPager viewPager) {
        m25168a(viewPager, true);
    }

    /* renamed from: a */
    public void m25168a(ViewPager viewPager, boolean z) {
        m25167a(viewPager, z, false);
    }

    /* renamed from: a */
    private void m25167a(ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.f1289v;
        if (viewPager2 != null) {
            C0199g gVar = this.f1264L;
            if (gVar != null) {
                viewPager2.removeOnPageChangeListener(gVar);
            }
            C0191a aVar = this.f1265M;
            if (aVar != null) {
                this.f1289v.removeOnAdapterChangeListener(aVar);
            }
        }
        AbstractC0192b bVar = this.f1260H;
        if (bVar != null) {
            m25160b(bVar);
            this.f1260H = null;
        }
        if (viewPager != null) {
            this.f1289v = viewPager;
            if (this.f1264L == null) {
                this.f1264L = new C0199g(this);
            }
            this.f1264L.m25118a();
            viewPager.addOnPageChangeListener(this.f1264L);
            this.f1260H = new C0201i(viewPager);
            m25175a(this.f1260H);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                m25166a(adapter, z);
            }
            if (this.f1265M == null) {
                this.f1265M = new C0191a();
            }
            this.f1265M.m25143a(z);
            viewPager.addOnAdapterChangeListener(this.f1265M);
            m25178a(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f1289v = null;
            m25166a((PagerAdapter) null, false);
        }
        this.f1266N = z2;
    }

    @Deprecated
    public void setTabsFromPagerAdapter(PagerAdapter qVar) {
        m25166a(qVar, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f1289v == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m25167a((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f1266N) {
            setupWithViewPager(null);
            this.f1266N = false;
        }
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f1253A.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    /* renamed from: a */
    void m25166a(PagerAdapter qVar, boolean z) {
        DataSetObserver dataSetObserver;
        PagerAdapter qVar2 = this.f1262J;
        if (!(qVar2 == null || (dataSetObserver = this.f1263K) == null)) {
            qVar2.unregisterDataSetObserver(dataSetObserver);
        }
        this.f1262J = qVar;
        if (z && qVar != null) {
            if (this.f1263K == null) {
                this.f1263K = new C0194d();
            }
            qVar.registerDataSetObserver(this.f1263K);
        }
        m25154d();
    }

    /* renamed from: d */
    void m25154d() {
        int currentItem;
        m25157c();
        PagerAdapter qVar = this.f1262J;
        if (qVar != null) {
            int count = qVar.getCount();
            for (int i = 0; i < count; i++) {
                m25171a(m25181a().m25129a(this.f1262J.getPageTitle(i)), false);
            }
            ViewPager viewPager = this.f1289v;
            if (viewPager != null && count > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                m25155c(m25180a(currentItem));
            }
        }
    }

    /* renamed from: e */
    private void m25151e() {
        int size = this.f1290x.size();
        for (int i = 0; i < size; i++) {
            this.f1290x.get(i).m25120g();
        }
    }

    /* renamed from: d */
    private C0200h m25152d(C0198f fVar) {
        C0357k.AbstractC0358a<C0200h> aVar = this.f1267O;
        C0200h a = aVar != null ? aVar.mo11247a() : null;
        if (a == null) {
            a = new C0200h(getContext());
        }
        a.m25114a(fVar);
        a.setFocusable(true);
        a.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(fVar.f1319f)) {
            a.setContentDescription(fVar.f1318e);
        } else {
            a.setContentDescription(fVar.f1319f);
        }
        return a;
    }

    /* renamed from: a */
    private void m25173a(C0198f fVar, int i) {
        fVar.m25127b(i);
        this.f1290x.add(i, fVar);
        int size = this.f1290x.size();
        while (true) {
            i++;
            if (i < size) {
                this.f1290x.get(i).m25127b(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: e */
    private void m25150e(C0198f fVar) {
        this.f1253A.addView(fVar.f1315b, fVar.m25124c(), m25149f());
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m25165a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        m25165a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m25165a(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        m25165a(view);
    }

    /* renamed from: a */
    private void m25165a(View view) {
        if (view instanceof TabItem) {
            m25169a((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    /* renamed from: f */
    private LinearLayout.LayoutParams m25149f() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m25164a(layoutParams);
        return layoutParams;
    }

    /* renamed from: a */
    private void m25164a(LinearLayout.LayoutParams layoutParams) {
        if (this.f1285r == 1 && this.f1282o == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
            return;
        }
        layoutParams.width = -2;
        layoutParams.weight = 0.0f;
    }

    /* renamed from: b */
    int m25161b(int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i = 0; i < this.f1253A.getChildCount(); i++) {
            View childAt = this.f1253A.getChildAt(i);
            if (childAt instanceof C0200h) {
                ((C0200h) childAt).m25115a(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int b = m25161b(getDefaultHeight()) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(b, View.MeasureSpec.getSize(i2)), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
        } else if (mode == 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(b, NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int i3 = this.f1255C;
            if (i3 <= 0) {
                i3 = size - m25161b(56);
            }
            this.f1281n = i3;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            boolean z = false;
            View childAt = getChildAt(0);
            switch (this.f1285r) {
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
                childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), NTLMConstants.FLAG_NEGOTIATE_KEY_EXCHANGE), getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
            }
        }
    }

    /* renamed from: c */
    private void m25156c(int i) {
        C0200h hVar = (C0200h) this.f1253A.getChildAt(i);
        this.f1253A.removeViewAt(i);
        if (hVar != null) {
            hVar.m25117a();
            this.f1267O.mo11246a(hVar);
        }
        requestLayout();
    }

    /* renamed from: d */
    private void m25153d(int i) {
        if (i != -1) {
            if (getWindowToken() == null || !ViewCompat.m23651w(this) || this.f1253A.m25142a()) {
                m25178a(i, 0.0f, true);
                return;
            }
            int scrollX = getScrollX();
            int a = m25179a(i, 0.0f);
            if (scrollX != a) {
                m25147g();
                this.f1261I.setIntValues(scrollX, a);
                this.f1261I.start();
            }
            this.f1253A.m25135b(i, this.f1283p);
        }
    }

    /* renamed from: g */
    private void m25147g() {
        if (this.f1261I == null) {
            this.f1261I = new ValueAnimator();
            this.f1261I.setInterpolator(AnimationUtils.f823b);
            this.f1261I.setDuration(this.f1283p);
            this.f1261I.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.TabLayout.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                }
            });
        }
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m25147g();
        this.f1261I.addListener(animatorListener);
    }

    private void setSelectedTabView(int i) {
        int childCount = this.f1253A.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = this.f1253A.getChildAt(i2);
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

    /* renamed from: c */
    void m25155c(C0198f fVar) {
        m25158b(fVar, true);
    }

    /* renamed from: b */
    void m25158b(C0198f fVar, boolean z) {
        C0198f fVar2 = this.f1291y;
        if (fVar2 != fVar) {
            int c = fVar != null ? fVar.m25124c() : -1;
            if (z) {
                if ((fVar2 == null || fVar2.m25124c() == -1) && c != -1) {
                    m25178a(c, 0.0f, true);
                } else {
                    m25153d(c);
                }
                if (c != -1) {
                    setSelectedTabView(c);
                }
            }
            this.f1291y = fVar;
            if (fVar2 != null) {
                m25146g(fVar2);
            }
            if (fVar != null) {
                m25148f(fVar);
            }
        } else if (fVar2 != null) {
            m25144h(fVar);
            m25153d(fVar.m25124c());
        }
    }

    /* renamed from: f */
    private void m25148f(C0198f fVar) {
        for (int size = this.f1259G.size() - 1; size >= 0; size--) {
            this.f1259G.get(size).mo25105a(fVar);
        }
    }

    /* renamed from: g */
    private void m25146g(C0198f fVar) {
        for (int size = this.f1259G.size() - 1; size >= 0; size--) {
            this.f1259G.get(size).mo25104b(fVar);
        }
    }

    /* renamed from: h */
    private void m25144h(C0198f fVar) {
        for (int size = this.f1259G.size() - 1; size >= 0; size--) {
            this.f1259G.get(size).mo25103c(fVar);
        }
    }

    /* renamed from: a */
    private int m25179a(int i, float f) {
        int i2 = 0;
        if (this.f1285r != 0) {
            return 0;
        }
        View childAt = this.f1253A.getChildAt(i);
        int i3 = i + 1;
        View childAt2 = i3 < this.f1253A.getChildCount() ? this.f1253A.getChildAt(i3) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        if (childAt2 != null) {
            i2 = childAt2.getWidth();
        }
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i4 = (int) ((width + i2) * 0.5f * f);
        return ViewCompat.m23671f(this) == 0 ? left + i4 : left - i4;
    }

    /* renamed from: h */
    private void m25145h() {
        ViewCompat.m23697a(this.f1253A, this.f1285r == 0 ? Math.max(0, this.f1257E - this.f1268a) : 0, 0, 0, 0);
        switch (this.f1285r) {
            case 0:
                this.f1253A.setGravity(8388611);
                break;
            case 1:
                this.f1253A.setGravity(1);
                break;
        }
        m25163a(true);
    }

    /* renamed from: a */
    void m25163a(boolean z) {
        for (int i = 0; i < this.f1253A.getChildCount(); i++) {
            View childAt = this.f1253A.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            m25164a((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    /* renamed from: android.support.design.widget.TabLayout$f */
    /* loaded from: classes.dex */
    public static class C0198f {

        /* renamed from: a */
        public TabLayout f1314a;

        /* renamed from: b */
        public C0200h f1315b;

        /* renamed from: c */
        private Object f1316c;

        /* renamed from: d */
        private Drawable f1317d;

        /* renamed from: e */
        private CharSequence f1318e;

        /* renamed from: f */
        private CharSequence f1319f;

        /* renamed from: g */
        private int f1320g = -1;

        /* renamed from: h */
        private View f1321h;

        /* renamed from: a */
        public View m25134a() {
            return this.f1321h;
        }

        /* renamed from: a */
        public C0198f m25130a(View view) {
            this.f1321h = view;
            m25120g();
            return this;
        }

        /* renamed from: a */
        public C0198f m25133a(int i) {
            return m25130a(LayoutInflater.from(this.f1315b.getContext()).inflate(i, (ViewGroup) this.f1315b, false));
        }

        /* renamed from: b */
        public Drawable m25128b() {
            return this.f1317d;
        }

        /* renamed from: c */
        public int m25124c() {
            return this.f1320g;
        }

        /* renamed from: b */
        void m25127b(int i) {
            this.f1320g = i;
        }

        /* renamed from: d */
        public CharSequence m25123d() {
            return this.f1318e;
        }

        /* renamed from: a */
        public C0198f m25132a(Drawable drawable) {
            this.f1317d = drawable;
            m25120g();
            return this;
        }

        /* renamed from: a */
        public C0198f m25129a(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f1319f) && !TextUtils.isEmpty(charSequence)) {
                this.f1315b.setContentDescription(charSequence);
            }
            this.f1318e = charSequence;
            m25120g();
            return this;
        }

        /* renamed from: e */
        public void m25122e() {
            TabLayout tabLayout = this.f1314a;
            if (tabLayout != null) {
                tabLayout.m25155c(this);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: f */
        public boolean m25121f() {
            TabLayout tabLayout = this.f1314a;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.f1320g;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        /* renamed from: b */
        public C0198f m25125b(CharSequence charSequence) {
            this.f1319f = charSequence;
            m25120g();
            return this;
        }

        /* renamed from: g */
        void m25120g() {
            C0200h hVar = this.f1315b;
            if (hVar != null) {
                hVar.m25108b();
            }
        }

        /* renamed from: h */
        void m25119h() {
            this.f1314a = null;
            this.f1315b = null;
            this.f1316c = null;
            this.f1317d = null;
            this.f1318e = null;
            this.f1319f = null;
            this.f1320g = -1;
            this.f1321h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.design.widget.TabLayout$h */
    /* loaded from: classes.dex */
    public class C0200h extends LinearLayout {

        /* renamed from: b */
        private C0198f f1326b;

        /* renamed from: c */
        private TextView f1327c;

        /* renamed from: d */
        private ImageView f1328d;

        /* renamed from: e */
        private View f1329e;

        /* renamed from: f */
        private TextView f1330f;

        /* renamed from: g */
        private ImageView f1331g;

        /* renamed from: h */
        private Drawable f1332h;

        /* renamed from: i */
        private int f1333i = 2;

        public C0200h(Context context) {
            super(context);
            m25116a(context);
            ViewCompat.m23697a(this, TabLayout.this.f1268a, TabLayout.this.f1269b, TabLayout.this.f1270c, TabLayout.this.f1271d);
            setGravity(17);
            setOrientation(!TabLayout.this.f1286s ? 1 : 0);
            setClickable(true);
            ViewCompat.m23688a(this, PointerIconCompat.m23708a(getContext(), 1002));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m25116a(Context context) {
            if (TabLayout.this.f1280m != 0) {
                this.f1332h = AppCompatResources.m23187b(context, TabLayout.this.f1280m);
                Drawable drawable = this.f1332h;
                if (drawable != null && drawable.isStateful()) {
                    this.f1332h.setState(getDrawableState());
                }
            } else {
                this.f1332h = null;
            }
            Drawable gradientDrawable = new GradientDrawable();
            ((GradientDrawable) gradientDrawable).setColor(0);
            if (TabLayout.this.f1275h != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList a = RippleUtils.m25511a(TabLayout.this.f1275h);
                if (Build.VERSION.SDK_INT >= 21) {
                    if (TabLayout.this.f1288u) {
                        gradientDrawable = null;
                    }
                    if (TabLayout.this.f1288u) {
                        gradientDrawable2 = null;
                    }
                    gradientDrawable = new RippleDrawable(a, gradientDrawable, gradientDrawable2);
                } else {
                    Drawable g = DrawableCompat.m24188g(gradientDrawable2);
                    DrawableCompat.m24199a(g, a);
                    gradientDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, g});
                }
            }
            ViewCompat.m23692a(this, gradientDrawable);
            TabLayout.this.invalidate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m25115a(Canvas canvas) {
            Drawable drawable = this.f1332h;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f1332h.draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f1332h;
            boolean z = false;
            if (drawable != null && drawable.isStateful()) {
                z = false | this.f1332h.setState(drawableState);
            }
            if (z) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f1326b == null) {
                return performClick;
            }
            if (!performClick) {
                playSoundEffect(0);
            }
            this.f1326b.m25122e();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z && Build.VERSION.SDK_INT < 16) {
                sendAccessibilityEvent(4);
            }
            TextView textView = this.f1327c;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.f1328d;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.f1329e;
            if (view != null) {
                view.setSelected(z);
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(ActionBar.AbstractC0539c.class.getName());
        }

        @Override // android.view.View
        @TargetApi(14)
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(ActionBar.AbstractC0539c.class.getName());
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f1281n, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.f1327c != null) {
                float f = TabLayout.this.f1278k;
                int i3 = this.f1333i;
                ImageView imageView = this.f1328d;
                boolean z = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f1327c;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = TabLayout.this.f1279l;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.f1327c.getTextSize();
                int lineCount = this.f1327c.getLineCount();
                int a = TextViewCompat.m23466a(this.f1327c);
                int i4 = (f > textSize ? 1 : (f == textSize ? 0 : -1));
                if (i4 != 0 || (a >= 0 && i3 != a)) {
                    if (TabLayout.this.f1285r == 1 && i4 > 0 && lineCount == 1 && ((layout = this.f1327c.getLayout()) == null || m25110a(layout, 0, f) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        z = false;
                    }
                    if (z) {
                        this.f1327c.setTextSize(0, f);
                        this.f1327c.setMaxLines(i3);
                        super.onMeasure(i, i2);
                    }
                }
            }
        }

        /* renamed from: a */
        void m25114a(C0198f fVar) {
            if (fVar != this.f1326b) {
                this.f1326b = fVar;
                m25108b();
            }
        }

        /* renamed from: a */
        void m25117a() {
            m25114a((C0198f) null);
            setSelected(false);
        }

        /* renamed from: b */
        final void m25108b() {
            C0198f fVar = this.f1326b;
            Drawable drawable = null;
            View a = fVar != null ? fVar.m25134a() : null;
            if (a != null) {
                ViewParent parent = a.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(a);
                    }
                    addView(a);
                }
                this.f1329e = a;
                TextView textView = this.f1327c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1328d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1328d.setImageDrawable(null);
                }
                this.f1330f = (TextView) a.findViewById(16908308);
                TextView textView2 = this.f1330f;
                if (textView2 != null) {
                    this.f1333i = TextViewCompat.m23466a(textView2);
                }
                this.f1331g = (ImageView) a.findViewById(16908294);
            } else {
                View view = this.f1329e;
                if (view != null) {
                    removeView(view);
                    this.f1329e = null;
                }
                this.f1330f = null;
                this.f1331g = null;
            }
            boolean z = false;
            if (this.f1329e == null) {
                if (this.f1328d == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(C0101a.C0108g.design_layout_tab_icon, (ViewGroup) this, false);
                    addView(imageView2, 0);
                    this.f1328d = imageView2;
                }
                if (!(fVar == null || fVar.m25128b() == null)) {
                    drawable = DrawableCompat.m24188g(fVar.m25128b()).mutate();
                }
                if (drawable != null) {
                    DrawableCompat.m24199a(drawable, TabLayout.this.f1274g);
                    if (TabLayout.this.f1277j != null) {
                        DrawableCompat.m24196a(drawable, TabLayout.this.f1277j);
                    }
                }
                if (this.f1327c == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(C0101a.C0108g.design_layout_tab_text, (ViewGroup) this, false);
                    addView(textView3);
                    this.f1327c = textView3;
                    this.f1333i = TextViewCompat.m23466a(this.f1327c);
                }
                TextViewCompat.m23465a(this.f1327c, TabLayout.this.f1272e);
                if (TabLayout.this.f1273f != null) {
                    this.f1327c.setTextColor(TabLayout.this.f1273f);
                }
                m25109a(this.f1327c, this.f1328d);
            } else if (!(this.f1330f == null && this.f1331g == null)) {
                m25109a(this.f1330f, this.f1331g);
            }
            if (fVar != null && !TextUtils.isEmpty(fVar.f1319f)) {
                setContentDescription(fVar.f1319f);
            }
            if (fVar != null && fVar.m25121f()) {
                z = true;
            }
            setSelected(z);
        }

        /* renamed from: c */
        final void m25107c() {
            setOrientation(!TabLayout.this.f1286s ? 1 : 0);
            if (this.f1330f == null && this.f1331g == null) {
                m25109a(this.f1327c, this.f1328d);
            } else {
                m25109a(this.f1330f, this.f1331g);
            }
        }

        /* renamed from: a */
        private void m25109a(TextView textView, ImageView imageView) {
            C0198f fVar = this.f1326b;
            Drawable mutate = (fVar == null || fVar.m25128b() == null) ? null : DrawableCompat.m24188g(this.f1326b.m25128b()).mutate();
            C0198f fVar2 = this.f1326b;
            CharSequence d = fVar2 != null ? fVar2.m25123d() : null;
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
            boolean z = !TextUtils.isEmpty(d);
            if (textView != null) {
                if (z) {
                    textView.setText(d);
                    textView.setVisibility(0);
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int b = (!z || imageView.getVisibility() != 0) ? 0 : TabLayout.this.m25161b(8);
                if (TabLayout.this.f1286s) {
                    if (b != MarginLayoutParamsCompat.m23741b(marginLayoutParams)) {
                        MarginLayoutParamsCompat.m23742a(marginLayoutParams, b);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (b != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = b;
                    MarginLayoutParamsCompat.m23742a(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            C0198f fVar3 = this.f1326b;
            CharSequence charSequence = fVar3 != null ? fVar3.f1319f : null;
            if (z) {
                charSequence = null;
            }
            TooltipCompat.m21946a(this, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public int m25106d() {
            View[] viewArr;
            int i = 0;
            int i2 = 0;
            boolean z = false;
            for (View view : new View[]{this.f1327c, this.f1328d, this.f1329e}) {
                if (view != null && view.getVisibility() == 0) {
                    i2 = z ? Math.min(i2, view.getLeft()) : view.getLeft();
                    i = z ? Math.max(i, view.getRight()) : view.getRight();
                    z = true;
                }
            }
            return i - i2;
        }

        /* renamed from: a */
        private float m25110a(Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.widget.TabLayout$e */
    /* loaded from: classes.dex */
    public class C0195e extends LinearLayout {

        /* renamed from: b */
        float f1298b;

        /* renamed from: d */
        private int f1300d;

        /* renamed from: j */
        private ValueAnimator f1306j;

        /* renamed from: a */
        int f1297a = -1;

        /* renamed from: g */
        private int f1303g = -1;

        /* renamed from: h */
        private int f1304h = -1;

        /* renamed from: i */
        private int f1305i = -1;

        /* renamed from: e */
        private final Paint f1301e = new Paint();

        /* renamed from: f */
        private final GradientDrawable f1302f = new GradientDrawable();

        C0195e(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        /* renamed from: a */
        void m25141a(int i) {
            if (this.f1301e.getColor() != i) {
                this.f1301e.setColor(i);
                ViewCompat.m23675d(this);
            }
        }

        /* renamed from: b */
        void m25136b(int i) {
            if (this.f1300d != i) {
                this.f1300d = i;
                ViewCompat.m23675d(this);
            }
        }

        /* renamed from: a */
        boolean m25142a() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (getChildAt(i).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        void m25140a(int i, float f) {
            ValueAnimator valueAnimator = this.f1306j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f1306j.cancel();
            }
            this.f1297a = i;
            this.f1298b = f;
            m25137b();
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
            if (Build.VERSION.SDK_INT < 23 && this.f1303g != i) {
                requestLayout();
                this.f1303g = i;
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) == 1073741824) {
                boolean z = true;
                if (TabLayout.this.f1285r == 1 && TabLayout.this.f1282o == 1) {
                    int childCount = getChildCount();
                    int i3 = 0;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = getChildAt(i4);
                        if (childAt.getVisibility() == 0) {
                            i3 = Math.max(i3, childAt.getMeasuredWidth());
                        }
                    }
                    if (i3 > 0) {
                        if (i3 * childCount <= getMeasuredWidth() - (TabLayout.this.m25161b(16) * 2)) {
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
                            tabLayout.f1282o = 0;
                            tabLayout.m25163a(false);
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
            ValueAnimator valueAnimator = this.f1306j;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m25137b();
                return;
            }
            this.f1306j.cancel();
            m25135b(this.f1297a, Math.round((1.0f - this.f1306j.getAnimatedFraction()) * ((float) this.f1306j.getDuration())));
        }

        /* renamed from: b */
        private void m25137b() {
            int i;
            int i2;
            View childAt = getChildAt(this.f1297a);
            if (childAt == null || childAt.getWidth() <= 0) {
                i2 = -1;
                i = -1;
            } else {
                i2 = childAt.getLeft();
                i = childAt.getRight();
                if (!TabLayout.this.f1287t && (childAt instanceof C0200h)) {
                    m25138a((C0200h) childAt, TabLayout.this.f1292z);
                    i2 = (int) TabLayout.this.f1292z.left;
                    i = (int) TabLayout.this.f1292z.right;
                }
                if (this.f1298b > 0.0f && this.f1297a < getChildCount() - 1) {
                    View childAt2 = getChildAt(this.f1297a + 1);
                    int left = childAt2.getLeft();
                    int right = childAt2.getRight();
                    if (!TabLayout.this.f1287t && (childAt2 instanceof C0200h)) {
                        m25138a((C0200h) childAt2, TabLayout.this.f1292z);
                        left = (int) TabLayout.this.f1292z.left;
                        right = (int) TabLayout.this.f1292z.right;
                    }
                    float f = this.f1298b;
                    i2 = (int) ((left * f) + ((1.0f - f) * i2));
                    i = (int) ((right * f) + ((1.0f - f) * i));
                }
            }
            m25139a(i2, i);
        }

        /* renamed from: a */
        void m25139a(int i, int i2) {
            if (i != this.f1304h || i2 != this.f1305i) {
                this.f1304h = i;
                this.f1305i = i2;
                ViewCompat.m23675d(this);
            }
        }

        /* renamed from: b */
        void m25135b(final int i, int i2) {
            final int i3;
            final int i4;
            ValueAnimator valueAnimator = this.f1306j;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f1306j.cancel();
            }
            View childAt = getChildAt(i);
            if (childAt == null) {
                m25137b();
                return;
            }
            int left = childAt.getLeft();
            int right = childAt.getRight();
            if (TabLayout.this.f1287t || !(childAt instanceof C0200h)) {
                i4 = left;
                i3 = right;
            } else {
                m25138a((C0200h) childAt, TabLayout.this.f1292z);
                i4 = (int) TabLayout.this.f1292z.left;
                i3 = (int) TabLayout.this.f1292z.right;
            }
            final int i5 = this.f1304h;
            final int i6 = this.f1305i;
            if (i5 != i4 || i6 != i3) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.f1306j = valueAnimator2;
                valueAnimator2.setInterpolator(AnimationUtils.f823b);
                valueAnimator2.setDuration(i2);
                valueAnimator2.setFloatValues(0.0f, 1.0f);
                valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.TabLayout.e.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float animatedFraction = valueAnimator3.getAnimatedFraction();
                        C0195e.this.m25139a(AnimationUtils.m25651a(i5, i4, animatedFraction), AnimationUtils.m25651a(i6, i3, animatedFraction));
                    }
                });
                valueAnimator2.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.TabLayout.e.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        C0195e eVar = C0195e.this;
                        eVar.f1297a = i;
                        eVar.f1298b = 0.0f;
                    }
                });
                valueAnimator2.start();
            }
        }

        /* renamed from: a */
        private void m25138a(C0200h hVar, RectF rectF) {
            int d = hVar.m25106d();
            if (d < TabLayout.this.m25161b(24)) {
                d = TabLayout.this.m25161b(24);
            }
            int left = (hVar.getLeft() + hVar.getRight()) / 2;
            int i = d / 2;
            rectF.set(left - i, 0.0f, left + i, 0.0f);
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int i = 0;
            int intrinsicHeight = TabLayout.this.f1276i != null ? TabLayout.this.f1276i.getIntrinsicHeight() : 0;
            int i2 = this.f1300d;
            if (i2 >= 0) {
                intrinsicHeight = i2;
            }
            switch (TabLayout.this.f1284q) {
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
            int i3 = this.f1304h;
            if (i3 >= 0 && this.f1305i > i3) {
                Drawable g = DrawableCompat.m24188g(TabLayout.this.f1276i != null ? TabLayout.this.f1276i : this.f1302f);
                g.setBounds(this.f1304h, i, this.f1305i, intrinsicHeight);
                if (this.f1301e != null) {
                    if (Build.VERSION.SDK_INT == 21) {
                        g.setColorFilter(this.f1301e.getColor(), PorterDuff.Mode.SRC_IN);
                    } else {
                        DrawableCompat.m24201a(g, this.f1301e.getColor());
                    }
                }
                g.draw(canvas);
            }
            super.draw(canvas);
        }
    }

    /* renamed from: a */
    private static ColorStateList m25176a(int i, int i2) {
        return new ColorStateList(new int[][]{SELECTED_STATE_SET, EMPTY_STATE_SET}, new int[]{i2, i});
    }

    private int getDefaultHeight() {
        int size = this.f1290x.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < size) {
                C0198f fVar = this.f1290x.get(i);
                if (fVar != null && fVar.m25128b() != null && !TextUtils.isEmpty(fVar.m25123d())) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return (!z || this.f1286s) ? 48 : 72;
    }

    private int getTabMinWidth() {
        int i = this.f1254B;
        if (i != -1) {
            return i;
        }
        if (this.f1285r == 0) {
            return this.f1256D;
        }
        return 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    int getTabMaxWidth() {
        return this.f1281n;
    }

    /* renamed from: android.support.design.widget.TabLayout$g */
    /* loaded from: classes.dex */
    public static class C0199g implements ViewPager.AbstractC0467f {

        /* renamed from: a */
        private final WeakReference<TabLayout> f1322a;

        /* renamed from: b */
        private int f1323b;

        /* renamed from: c */
        private int f1324c;

        public C0199g(TabLayout tabLayout) {
            this.f1322a = new WeakReference<>(tabLayout);
        }

        @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
        public void onPageScrollStateChanged(int i) {
            this.f1323b = this.f1324c;
            this.f1324c = i;
        }

        @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
        public void onPageScrolled(int i, float f, int i2) {
            TabLayout tabLayout = this.f1322a.get();
            if (tabLayout != null) {
                boolean z = false;
                boolean z2 = this.f1324c != 2 || this.f1323b == 1;
                if (!(this.f1324c == 2 && this.f1323b == 0)) {
                    z = true;
                }
                tabLayout.m25177a(i, f, z2, z);
            }
        }

        @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
        public void onPageSelected(int i) {
            TabLayout tabLayout = this.f1322a.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i && i < tabLayout.getTabCount()) {
                int i2 = this.f1324c;
                tabLayout.m25158b(tabLayout.m25180a(i), i2 == 0 || (i2 == 2 && this.f1323b == 0));
            }
        }

        /* renamed from: a */
        void m25118a() {
            this.f1324c = 0;
            this.f1323b = 0;
        }
    }

    /* renamed from: android.support.design.widget.TabLayout$i */
    /* loaded from: classes.dex */
    public static class C0201i implements AbstractC0193c {

        /* renamed from: a */
        private final ViewPager f1334a;

        @Override // android.support.design.widget.TabLayout.AbstractC0192b
        /* renamed from: b */
        public void mo25104b(C0198f fVar) {
        }

        @Override // android.support.design.widget.TabLayout.AbstractC0192b
        /* renamed from: c */
        public void mo25103c(C0198f fVar) {
        }

        public C0201i(ViewPager viewPager) {
            this.f1334a = viewPager;
        }

        @Override // android.support.design.widget.TabLayout.AbstractC0192b
        /* renamed from: a */
        public void mo25105a(C0198f fVar) {
            this.f1334a.setCurrentItem(fVar.m25124c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.widget.TabLayout$d */
    /* loaded from: classes.dex */
    public class C0194d extends DataSetObserver {
        C0194d() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.m25154d();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.m25154d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.design.widget.TabLayout$a */
    /* loaded from: classes.dex */
    public class C0191a implements ViewPager.AbstractC0466e {

        /* renamed from: b */
        private boolean f1295b;

        C0191a() {
        }

        @Override // android.support.p025v4.view.ViewPager.AbstractC0466e
        /* renamed from: a */
        public void mo23830a(ViewPager viewPager, PagerAdapter qVar, PagerAdapter qVar2) {
            if (TabLayout.this.f1289v == viewPager) {
                TabLayout.this.m25166a(qVar2, this.f1295b);
            }
        }

        /* renamed from: a */
        void m25143a(boolean z) {
            this.f1295b = z;
        }
    }
}
