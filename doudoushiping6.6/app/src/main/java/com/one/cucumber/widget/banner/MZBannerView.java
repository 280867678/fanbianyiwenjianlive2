package com.one.cucumber.widget.banner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Handler;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0221aq;
import android.support.annotation.AbstractC0232f;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.view.PagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import com.one.cucumber.C8607R;
import com.one.cucumber.widget.banner.p304a.AbstractC11018a;
import com.zhouwei.mzbanner.CustomViewPager;
import com.zhouwei.mzbanner.p458a.AbstractC17442b;
import com.zhouwei.mzbanner.transformer.CoverModeTransformer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class MZBannerView<T> extends RelativeLayout {

    /* renamed from: b */
    private static final String f37681b = "MZBannerView";

    /* renamed from: a */
    public boolean f37682a;

    /* renamed from: c */
    private CustomViewPager f37683c;

    /* renamed from: d */
    private MZPagerAdapter f37684d;

    /* renamed from: e */
    private List<T> f37685e;

    /* renamed from: j */
    private C11017b f37690j;

    /* renamed from: m */
    private LinearLayout f37693m;

    /* renamed from: v */
    private ViewPager.OnPageChangeListener f37702v;

    /* renamed from: w */
    private AbstractC11016a f37703w;

    /* renamed from: f */
    private boolean f37686f = true;

    /* renamed from: g */
    private int f37687g = 0;

    /* renamed from: h */
    private Handler f37688h = new Handler();

    /* renamed from: i */
    private int f37689i = 3000;

    /* renamed from: k */
    private boolean f37691k = true;

    /* renamed from: l */
    private boolean f37692l = true;

    /* renamed from: n */
    private ArrayList<ImageView> f37694n = new ArrayList<>();

    /* renamed from: o */
    private int[] f37695o = {C8607R.C8609drawable.indicator_normal, C8607R.C8609drawable.indicator_selected};

    /* renamed from: p */
    private int f37696p = 0;

    /* renamed from: q */
    private int f37697q = 0;

    /* renamed from: r */
    private int f37698r = 0;

    /* renamed from: s */
    private int f37699s = 0;

    /* renamed from: t */
    private int f37700t = 0;

    /* renamed from: u */
    private int f37701u = 1;

    /* renamed from: x */
    private boolean f37704x = true;

    /* renamed from: y */
    private final Runnable f37705y = new Runnable() { // from class: com.one.cucumber.widget.banner.MZBannerView.1
        @Override // java.lang.Runnable
        public void run() {
            if (MZBannerView.this.f37686f) {
                MZBannerView mZBannerView = MZBannerView.this;
                mZBannerView.f37687g = mZBannerView.f37683c.getCurrentItem();
                MZBannerView.m35036c(MZBannerView.this);
                if (MZBannerView.this.f37687g == MZBannerView.this.f37684d.getCount() - 1) {
                    MZBannerView.this.f37687g = 0;
                    MZBannerView.this.f37683c.setCurrentItem(MZBannerView.this.f37687g, false);
                    MZBannerView.this.f37688h.postDelayed(this, MZBannerView.this.f37689i);
                    return;
                }
                MZBannerView.this.f37683c.setCurrentItem(MZBannerView.this.f37687g);
                MZBannerView.this.f37688h.postDelayed(this, MZBannerView.this.f37689i);
                return;
            }
            MZBannerView.this.f37688h.postDelayed(this, MZBannerView.this.f37689i);
        }
    };

    /* loaded from: classes4.dex */
    public enum IndicatorAlign {
        LEFT,
        CENTER,
        RIGHT
    }

    /* renamed from: com.one.cucumber.widget.banner.MZBannerView$a */
    /* loaded from: classes4.dex */
    public interface AbstractC11016a {
        void onPageClick(View view, int i);
    }

    /* renamed from: c */
    static /* synthetic */ int m35036c(MZBannerView mZBannerView) {
        int i = mZBannerView.f37687g;
        mZBannerView.f37687g = i + 1;
        return i;
    }

    public void setIsFullScreen(boolean z) {
        this.f37682a = z;
    }

    public MZBannerView(@AbstractC0208af Context context) {
        super(context);
        m35037c();
    }

    public MZBannerView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m35043a(context, attributeSet);
        m35037c();
    }

    public MZBannerView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, @AbstractC0232f int i) {
        super(context, attributeSet, i);
        m35043a(context, attributeSet);
        m35037c();
    }

    @AbstractC0213ak(m72228b = 21)
    public MZBannerView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, @AbstractC0232f int i, @AbstractC0221aq int i2) {
        super(context, attributeSet, i, i2);
        m35043a(context, attributeSet);
        m35037c();
    }

    /* renamed from: a */
    private void m35043a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.MZBannerView);
        this.f37691k = obtainStyledAttributes.getBoolean(C8607R.styleable.MZBannerView_open_mz_mode, true);
        this.f37704x = obtainStyledAttributes.getBoolean(C8607R.styleable.MZBannerView_middle_page_cover, true);
        this.f37692l = obtainStyledAttributes.getBoolean(C8607R.styleable.MZBannerView_canLoop, true);
        this.f37701u = obtainStyledAttributes.getInt(C8607R.styleable.MZBannerView_indicatorAlign, IndicatorAlign.CENTER.ordinal());
        this.f37696p = obtainStyledAttributes.getDimensionPixelSize(C8607R.styleable.MZBannerView_indicatorPaddingLeft, 0);
        this.f37697q = obtainStyledAttributes.getDimensionPixelSize(C8607R.styleable.MZBannerView_indicatorPaddingRight, 0);
        this.f37698r = obtainStyledAttributes.getDimensionPixelSize(C8607R.styleable.MZBannerView_indicatorPaddingTop, 0);
        this.f37699s = obtainStyledAttributes.getDimensionPixelSize(C8607R.styleable.MZBannerView_indicatorPaddingBottom, 0);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: c */
    private void m35037c() {
        View view;
        if (this.f37691k) {
            view = LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.mz_banner_effect_layout, (ViewGroup) this, true);
        } else {
            view = LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.mz_banner_normal_layout, (ViewGroup) this, true);
        }
        this.f37693m = (LinearLayout) view.findViewById(C8607R.C8610id.banner_indicator_container);
        this.f37683c = (CustomViewPager) view.findViewById(C8607R.C8610id.mzbanner_vp);
        this.f37683c.setOffscreenPageLimit(4);
        this.f37700t = m35045a(30);
        m35031f();
        m35033e();
    }

    /* renamed from: d */
    private void m35035d() {
        if (!this.f37691k) {
            return;
        }
        if (this.f37704x) {
            CustomViewPager customViewPager = this.f37683c;
            customViewPager.setPageTransformer(true, new CoverModeTransformer(customViewPager));
            return;
        }
        this.f37683c.setPageTransformer(false, new ScaleYTransformer());
    }

    /* renamed from: e */
    private void m35033e() {
        if (this.f37701u == IndicatorAlign.LEFT.ordinal()) {
            setIndicatorAlign(IndicatorAlign.LEFT);
        } else if (this.f37701u == IndicatorAlign.CENTER.ordinal()) {
            setIndicatorAlign(IndicatorAlign.CENTER);
        } else {
            setIndicatorAlign(IndicatorAlign.RIGHT);
        }
    }

    /* renamed from: f */
    private void m35031f() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            this.f37690j = new C11017b(this.f37683c.getContext());
            declaredField.set(this.f37683c, this.f37690j);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
        }
    }

    /* renamed from: g */
    private void m35029g() {
        this.f37693m.removeAllViews();
        this.f37694n.clear();
        for (int i = 0; i < this.f37685e.size(); i++) {
            ImageView imageView = new ImageView(getContext());
            if (this.f37701u == IndicatorAlign.LEFT.ordinal()) {
                if (i == 0) {
                    imageView.setPadding((this.f37691k ? this.f37696p + this.f37700t : this.f37696p) + 6, 0, 6, 0);
                } else {
                    imageView.setPadding(6, 0, 6, 0);
                }
            } else if (this.f37701u != IndicatorAlign.RIGHT.ordinal()) {
                imageView.setPadding(6, 0, 6, 0);
            } else if (i == this.f37685e.size() - 1) {
                imageView.setPadding(6, 0, (this.f37691k ? this.f37700t + this.f37697q : this.f37697q) + 6, 0);
            } else {
                imageView.setPadding(6, 0, 6, 0);
            }
            if (i == this.f37687g % this.f37685e.size()) {
                imageView.setImageResource(this.f37695o[1]);
            } else {
                imageView.setImageResource(this.f37695o[0]);
            }
            this.f37694n.add(imageView);
            this.f37693m.addView(imageView);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0019, code lost:
        if (r0 != 4) goto L22;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            boolean r0 = r3.f37692l
            if (r0 != 0) goto L9
            boolean r4 = super.dispatchTouchEvent(r4)
            return r4
        L9:
            int r0 = r4.getAction()
            if (r0 == 0) goto L20
            r1 = 1
            if (r0 == r1) goto L1c
            r1 = 2
            if (r0 == r1) goto L20
            r1 = 3
            if (r0 == r1) goto L20
            r1 = 4
            if (r0 == r1) goto L20
            goto L40
        L1c:
            r3.m35046a()
            goto L40
        L20:
            com.zhouwei.mzbanner.CustomViewPager r0 = r3.f37683c
            int r0 = r0.getLeft()
            float r1 = r4.getRawX()
            float r2 = (float) r0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L40
            android.content.Context r2 = r3.getContext()
            int r2 = m35044a(r2)
            int r2 = r2 - r0
            float r0 = (float) r2
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L40
            r3.m35039b()
        L40:
            boolean r4 = super.dispatchTouchEvent(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.widget.banner.MZBannerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: a */
    public static int m35044a(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: a */
    public void m35046a() {
        if (this.f37684d != null && this.f37692l) {
            m35039b();
            this.f37686f = true;
            this.f37688h.postDelayed(this.f37705y, this.f37689i);
        }
    }

    /* renamed from: b */
    public void m35039b() {
        this.f37686f = false;
        this.f37688h.removeCallbacks(this.f37705y);
    }

    public void setCanLoop(boolean z) {
        this.f37692l = z;
        if (!z) {
            m35039b();
        }
    }

    public void setDelayedTime(int i) {
        this.f37689i = i;
    }

    public void addPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f37702v = onPageChangeListener;
    }

    public void setBannerPageClickListener(AbstractC11016a aVar) {
        this.f37703w = aVar;
    }

    public void setIndicatorVisible(boolean z) {
        if (z) {
            this.f37693m.setVisibility(0);
        } else {
            this.f37693m.setVisibility(8);
        }
    }

    public void setIndicatorPadding(int i, int i2, int i3, int i4) {
        this.f37696p = i;
        this.f37698r = i2;
        this.f37697q = i3;
        this.f37699s = i4;
        m35033e();
    }

    public ViewPager getViewPager() {
        return this.f37683c;
    }

    public void setIndicatorRes(@AbstractC0242p int i, @AbstractC0242p int i2) {
        int[] iArr = this.f37695o;
        iArr[0] = i;
        iArr[1] = i2;
    }

    public void setPages(List<T> list, AbstractC11018a aVar) {
        if (list != null && aVar != null) {
            this.f37685e = list;
            m35039b();
            if (list.size() < 3 || this.f37682a) {
                this.f37691k = false;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f37683c.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                this.f37683c.setLayoutParams(marginLayoutParams);
                setClipChildren(true);
                this.f37683c.setClipChildren(true);
            }
            m35035d();
            m35029g();
            MZPagerAdapter mZPagerAdapter = this.f37684d;
            if (mZPagerAdapter == null) {
                this.f37684d = new MZPagerAdapter(list, aVar, this.f37692l);
                this.f37684d.m35020a(this.f37683c);
                this.f37684d.m35018a(this.f37703w);
            } else {
                mZPagerAdapter.m35017a(list);
                this.f37684d.notifyDataSetChanged();
            }
            this.f37683c.clearOnPageChangeListeners();
            this.f37683c.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.one.cucumber.widget.banner.MZBannerView.2
                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageScrolled(int i, float f, int i2) {
                    int size = i % MZBannerView.this.f37694n.size();
                    if (MZBannerView.this.f37702v != null) {
                        MZBannerView.this.f37702v.onPageScrolled(size, f, i2);
                    }
                }

                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageSelected(int i) {
                    MZBannerView.this.f37687g = i;
                    int size = MZBannerView.this.f37687g % MZBannerView.this.f37694n.size();
                    for (int i2 = 0; i2 < MZBannerView.this.f37685e.size(); i2++) {
                        if (i2 == size) {
                            ((ImageView) MZBannerView.this.f37694n.get(i2)).setImageResource(MZBannerView.this.f37695o[1]);
                        } else {
                            ((ImageView) MZBannerView.this.f37694n.get(i2)).setImageResource(MZBannerView.this.f37695o[0]);
                        }
                    }
                    if (MZBannerView.this.f37702v != null) {
                        MZBannerView.this.f37702v.onPageSelected(size);
                    }
                }

                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int i) {
                    if (i == 1) {
                        MZBannerView.this.f37686f = false;
                    } else if (i == 2) {
                        MZBannerView.this.f37686f = true;
                    }
                    if (MZBannerView.this.f37702v != null) {
                        MZBannerView.this.f37702v.onPageScrollStateChanged(i);
                    }
                }
            });
        }
    }

    public void setIndicatorAlign(IndicatorAlign indicatorAlign) {
        this.f37701u = indicatorAlign.ordinal();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f37693m.getLayoutParams();
        if (indicatorAlign == IndicatorAlign.LEFT) {
            layoutParams.addRule(9);
        } else if (indicatorAlign == IndicatorAlign.RIGHT) {
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(14);
        }
        layoutParams.setMargins(0, this.f37698r, 0, this.f37699s);
        this.f37693m.setLayoutParams(layoutParams);
    }

    public LinearLayout getIndicatorContainer() {
        return this.f37693m;
    }

    public void setDuration(int i) {
        this.f37690j.m35014a(i);
    }

    public void setUseDefaultDuration(boolean z) {
        this.f37690j.m35013a(z);
    }

    public int getDuration() {
        return this.f37690j.m35012b();
    }

    /* loaded from: classes4.dex */
    public static class MZPagerAdapter<T> extends PagerAdapter {

        /* renamed from: a */
        private List<T> f37709a;

        /* renamed from: b */
        private AbstractC11018a f37710b;

        /* renamed from: c */
        private ViewPager f37711c;

        /* renamed from: d */
        private boolean f37712d;

        /* renamed from: e */
        private AbstractC11016a f37713e;

        /* renamed from: f */
        private final int f37714f = 500;

        @Override // android.support.p019v4.view.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public MZPagerAdapter(List<T> list, AbstractC11018a aVar, boolean z) {
            if (this.f37709a == null) {
                this.f37709a = new ArrayList();
            }
            for (T t : list) {
                this.f37709a.add(t);
            }
            this.f37710b = aVar;
            this.f37712d = z;
        }

        /* renamed from: a */
        public void m35018a(AbstractC11016a aVar) {
            this.f37713e = aVar;
        }

        /* renamed from: a */
        public void m35020a(ViewPager viewPager) {
            this.f37711c = viewPager;
            this.f37711c.setAdapter(this);
            this.f37711c.getAdapter().notifyDataSetChanged();
            this.f37711c.setCurrentItem(this.f37712d ? m35023a() : 0);
        }

        /* renamed from: a */
        private int m35023a() {
            if (m35016b() == 0) {
                return 0;
            }
            int b = (m35016b() * 500) / 2;
            if (b % m35016b() == 0) {
                return b;
            }
            while (b % m35016b() != 0) {
                b++;
            }
            return b;
        }

        /* renamed from: a */
        public void m35017a(List<T> list) {
            this.f37709a = list;
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return this.f37712d ? m35016b() * 500 : m35016b();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View a = m35021a(i, viewGroup);
            viewGroup.addView(a);
            return a;
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public void finishUpdate(ViewGroup viewGroup) {
            if (this.f37712d && this.f37711c.getCurrentItem() == getCount() - 1) {
                m35022a(0);
            }
        }

        /* renamed from: a */
        private void m35022a(int i) {
            try {
                this.f37711c.setCurrentItem(i, false);
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
        }

        /* renamed from: b */
        private int m35016b() {
            List<T> list = this.f37709a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* renamed from: a */
        private View m35021a(int i, ViewGroup viewGroup) {
            final int b = i % m35016b();
            AbstractC17442b createViewHolder = this.f37710b.createViewHolder();
            if (createViewHolder != null) {
                View a = createViewHolder.mo18247a(viewGroup.getContext());
                List<T> list = this.f37709a;
                if (list != null && list.size() > 0) {
                    createViewHolder.mo18246a(viewGroup.getContext(), b, this.f37709a.get(b));
                }
                a.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.banner.MZBannerView.MZPagerAdapter.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (MZPagerAdapter.this.f37713e != null) {
                            MZPagerAdapter.this.f37713e.onPageClick(view, b);
                        }
                    }
                });
                return a;
            }
            throw new RuntimeException("can not return a null holder");
        }
    }

    /* renamed from: com.one.cucumber.widget.banner.MZBannerView$b */
    /* loaded from: classes4.dex */
    public static class C11017b extends Scroller {

        /* renamed from: a */
        private int f37717a = 800;

        /* renamed from: b */
        private boolean f37718b = false;

        public C11017b(Context context) {
            super(context);
        }

        public C11017b(Context context, Interpolator interpolator) {
            super(context, interpolator);
        }

        public C11017b(Context context, Interpolator interpolator, boolean z) {
            super(context, interpolator, z);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, this.f37717a);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            if (!this.f37718b) {
                i5 = this.f37717a;
            }
            super.startScroll(i, i2, i3, i4, i5);
        }

        /* renamed from: a */
        public void m35013a(boolean z) {
            this.f37718b = z;
        }

        /* renamed from: a */
        public boolean m35015a() {
            return this.f37718b;
        }

        /* renamed from: a */
        public void m35014a(int i) {
            this.f37717a = i;
        }

        /* renamed from: b */
        public int m35012b() {
            return this.f37717a;
        }
    }

    /* renamed from: a */
    public static int m35045a(int i) {
        return (int) TypedValue.applyDimension(1, i, Resources.getSystem().getDisplayMetrics());
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            m35046a();
        } else {
            m35039b();
        }
    }
}
