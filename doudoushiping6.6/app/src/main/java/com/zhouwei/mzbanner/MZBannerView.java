package com.zhouwei.mzbanner;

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
import com.zhouwei.mzbanner.p458a.AbstractC17441a;
import com.zhouwei.mzbanner.p458a.AbstractC17442b;
import com.zhouwei.mzbanner.transformer.CoverModeTransformer;
import com.zhouwei.mzbanner.transformer.ScaleYTransformer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class MZBannerView<T> extends RelativeLayout {

    /* renamed from: a */
    private static final String f55483a = "MZBannerView";

    /* renamed from: b */
    private CustomViewPager f55484b;

    /* renamed from: c */
    private MZPagerAdapter f55485c;

    /* renamed from: d */
    private List<T> f55486d;

    /* renamed from: i */
    private C17434b f55491i;

    /* renamed from: l */
    private LinearLayout f55494l;

    /* renamed from: u */
    private ViewPager.OnPageChangeListener f55503u;

    /* renamed from: v */
    private AbstractC17433a f55504v;

    /* renamed from: e */
    private boolean f55487e = true;

    /* renamed from: f */
    private int f55488f = 0;

    /* renamed from: g */
    private Handler f55489g = new Handler();

    /* renamed from: h */
    private int f55490h = 3000;

    /* renamed from: j */
    private boolean f55492j = true;

    /* renamed from: k */
    private boolean f55493k = true;

    /* renamed from: m */
    private ArrayList<ImageView> f55495m = new ArrayList<>();

    /* renamed from: n */
    private int[] f55496n = {C17435R.C17437drawable.indicator_normal, C17435R.C17437drawable.indicator_selected};

    /* renamed from: o */
    private int f55497o = 0;

    /* renamed from: p */
    private int f55498p = 0;

    /* renamed from: q */
    private int f55499q = 0;

    /* renamed from: r */
    private int f55500r = 0;

    /* renamed from: s */
    private int f55501s = 0;

    /* renamed from: t */
    private int f55502t = 1;

    /* renamed from: w */
    private boolean f55505w = true;

    /* renamed from: x */
    private final Runnable f55506x = new Runnable() { // from class: com.zhouwei.mzbanner.MZBannerView.1
        @Override // java.lang.Runnable
        public void run() {
            if (MZBannerView.this.f55487e) {
                MZBannerView mZBannerView = MZBannerView.this;
                mZBannerView.f55488f = mZBannerView.f55484b.getCurrentItem();
                MZBannerView.m18273c(MZBannerView.this);
                if (MZBannerView.this.f55488f == MZBannerView.this.f55485c.getCount() - 1) {
                    MZBannerView.this.f55488f = 0;
                    MZBannerView.this.f55484b.setCurrentItem(MZBannerView.this.f55488f, false);
                    MZBannerView.this.f55489g.postDelayed(this, MZBannerView.this.f55490h);
                    return;
                }
                MZBannerView.this.f55484b.setCurrentItem(MZBannerView.this.f55488f);
                MZBannerView.this.f55489g.postDelayed(this, MZBannerView.this.f55490h);
                return;
            }
            MZBannerView.this.f55489g.postDelayed(this, MZBannerView.this.f55490h);
        }
    };

    /* loaded from: classes5.dex */
    public enum IndicatorAlign {
        LEFT,
        CENTER,
        RIGHT
    }

    /* renamed from: com.zhouwei.mzbanner.MZBannerView$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17433a {
        /* renamed from: a */
        void mo18252a(View view, int i);
    }

    /* renamed from: c */
    static /* synthetic */ int m18273c(MZBannerView mZBannerView) {
        int i = mZBannerView.f55488f;
        mZBannerView.f55488f = i + 1;
        return i;
    }

    public MZBannerView(@AbstractC0208af Context context) {
        super(context);
        m18274c();
    }

    public MZBannerView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m18280a(context, attributeSet);
        m18274c();
    }

    public MZBannerView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, @AbstractC0232f int i) {
        super(context, attributeSet, i);
        m18280a(context, attributeSet);
        m18274c();
    }

    @AbstractC0213ak(m72228b = 21)
    public MZBannerView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, @AbstractC0232f int i, @AbstractC0221aq int i2) {
        super(context, attributeSet, i, i2);
        m18280a(context, attributeSet);
        m18274c();
    }

    /* renamed from: a */
    private void m18280a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C17435R.styleable.MZBannerView);
        this.f55492j = obtainStyledAttributes.getBoolean(C17435R.styleable.MZBannerView_open_mz_mode, true);
        this.f55505w = obtainStyledAttributes.getBoolean(C17435R.styleable.MZBannerView_middle_page_cover, true);
        this.f55493k = obtainStyledAttributes.getBoolean(C17435R.styleable.MZBannerView_canLoop, true);
        this.f55502t = obtainStyledAttributes.getInt(C17435R.styleable.MZBannerView_indicatorAlign, IndicatorAlign.CENTER.ordinal());
        this.f55497o = obtainStyledAttributes.getDimensionPixelSize(C17435R.styleable.MZBannerView_indicatorPaddingLeft, 0);
        this.f55498p = obtainStyledAttributes.getDimensionPixelSize(C17435R.styleable.MZBannerView_indicatorPaddingRight, 0);
        this.f55499q = obtainStyledAttributes.getDimensionPixelSize(C17435R.styleable.MZBannerView_indicatorPaddingTop, 0);
        this.f55500r = obtainStyledAttributes.getDimensionPixelSize(C17435R.styleable.MZBannerView_indicatorPaddingBottom, 0);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: c */
    private void m18274c() {
        View view;
        if (this.f55492j) {
            view = LayoutInflater.from(getContext()).inflate(C17435R.C17439layout.mz_banner_effect_layout, (ViewGroup) this, true);
        } else {
            view = LayoutInflater.from(getContext()).inflate(C17435R.C17439layout.mz_banner_normal_layout, (ViewGroup) this, true);
        }
        this.f55494l = (LinearLayout) view.findViewById(C17435R.C17438id.banner_indicator_container);
        this.f55484b = (CustomViewPager) view.findViewById(C17435R.C17438id.mzbanner_vp);
        this.f55484b.setOffscreenPageLimit(4);
        this.f55501s = m18282a(30);
        m18268f();
        m18270e();
    }

    /* renamed from: d */
    private void m18272d() {
        if (!this.f55492j) {
            return;
        }
        if (this.f55505w) {
            CustomViewPager customViewPager = this.f55484b;
            customViewPager.setPageTransformer(true, new CoverModeTransformer(customViewPager));
            return;
        }
        this.f55484b.setPageTransformer(false, new ScaleYTransformer());
    }

    /* renamed from: e */
    private void m18270e() {
        if (this.f55502t == IndicatorAlign.LEFT.ordinal()) {
            setIndicatorAlign(IndicatorAlign.LEFT);
        } else if (this.f55502t == IndicatorAlign.CENTER.ordinal()) {
            setIndicatorAlign(IndicatorAlign.CENTER);
        } else {
            setIndicatorAlign(IndicatorAlign.RIGHT);
        }
    }

    /* renamed from: f */
    private void m18268f() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            this.f55491i = new C17434b(this.f55484b.getContext());
            declaredField.set(this.f55484b, this.f55491i);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
        }
    }

    /* renamed from: g */
    private void m18266g() {
        this.f55494l.removeAllViews();
        this.f55495m.clear();
        for (int i = 0; i < this.f55486d.size(); i++) {
            ImageView imageView = new ImageView(getContext());
            if (this.f55502t == IndicatorAlign.LEFT.ordinal()) {
                if (i == 0) {
                    imageView.setPadding((this.f55492j ? this.f55497o + this.f55501s : this.f55497o) + 6, 0, 6, 0);
                } else {
                    imageView.setPadding(6, 0, 6, 0);
                }
            } else if (this.f55502t != IndicatorAlign.RIGHT.ordinal()) {
                imageView.setPadding(6, 0, 6, 0);
            } else if (i == this.f55486d.size() - 1) {
                imageView.setPadding(6, 0, (this.f55492j ? this.f55501s + this.f55498p : this.f55498p) + 6, 0);
            } else {
                imageView.setPadding(6, 0, 6, 0);
            }
            if (i == this.f55488f % this.f55486d.size()) {
                imageView.setImageResource(this.f55496n[1]);
            } else {
                imageView.setImageResource(this.f55496n[0]);
            }
            this.f55495m.add(imageView);
            this.f55494l.addView(imageView);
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
            boolean r0 = r3.f55493k
            if (r0 != 0) goto L9
            boolean r4 = super.dispatchTouchEvent(r4)
            return r4
        L9:
            int r0 = r4.getAction()
            if (r0 == 0) goto L1f
            r1 = 1
            if (r0 == r1) goto L1c
            r1 = 2
            if (r0 == r1) goto L1f
            r1 = 3
            if (r0 == r1) goto L1f
            r1 = 4
            if (r0 == r1) goto L1f
            goto L3f
        L1c:
            r3.f55487e = r1
            goto L3f
        L1f:
            com.zhouwei.mzbanner.CustomViewPager r0 = r3.f55484b
            int r0 = r0.getLeft()
            float r1 = r4.getRawX()
            float r2 = (float) r0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L3f
            android.content.Context r2 = r3.getContext()
            int r2 = m18281a(r2)
            int r2 = r2 - r0
            float r0 = (float) r2
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L3f
            r0 = 0
            r3.f55487e = r0
        L3f:
            boolean r4 = super.dispatchTouchEvent(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zhouwei.mzbanner.MZBannerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: a */
    public static int m18281a(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: a */
    public void m18283a() {
        if (this.f55485c != null && this.f55493k) {
            this.f55487e = true;
            this.f55489g.postDelayed(this.f55506x, this.f55490h);
        }
    }

    /* renamed from: b */
    public void m18276b() {
        this.f55487e = false;
        this.f55489g.removeCallbacks(this.f55506x);
    }

    public void setDelayedTime(int i) {
        this.f55490h = i;
    }

    public void addPageChangeLisnter(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f55503u = onPageChangeListener;
    }

    public void setBannerPageClickListener(AbstractC17433a aVar) {
        this.f55504v = aVar;
    }

    public void setIndicatorVisible(boolean z) {
        if (z) {
            this.f55494l.setVisibility(0);
        } else {
            this.f55494l.setVisibility(8);
        }
    }

    public void setIndicatorPadding(int i, int i2, int i3, int i4) {
        this.f55497o = i;
        this.f55499q = i2;
        this.f55498p = i3;
        this.f55500r = i4;
        m18270e();
    }

    public ViewPager getViewPager() {
        return this.f55484b;
    }

    public void setIndicatorRes(@AbstractC0242p int i, @AbstractC0242p int i2) {
        int[] iArr = this.f55496n;
        iArr[0] = i;
        iArr[1] = i2;
    }

    public void setPages(List<T> list, AbstractC17441a aVar) {
        if (list != null && aVar != null) {
            this.f55486d = list;
            m18276b();
            if (list.size() < 3) {
                this.f55492j = false;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f55484b.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                this.f55484b.setLayoutParams(marginLayoutParams);
                setClipChildren(true);
                this.f55484b.setClipChildren(true);
            }
            m18272d();
            m18266g();
            this.f55485c = new MZPagerAdapter(list, aVar, this.f55493k);
            this.f55485c.m18257a(this.f55484b);
            this.f55485c.m18255a(this.f55504v);
            this.f55484b.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.zhouwei.mzbanner.MZBannerView.2
                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageScrolled(int i, float f, int i2) {
                    int size = i % MZBannerView.this.f55495m.size();
                    if (MZBannerView.this.f55503u != null) {
                        MZBannerView.this.f55503u.onPageScrolled(size, f, i2);
                    }
                }

                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageSelected(int i) {
                    MZBannerView.this.f55488f = i;
                    int size = MZBannerView.this.f55488f % MZBannerView.this.f55495m.size();
                    for (int i2 = 0; i2 < MZBannerView.this.f55486d.size(); i2++) {
                        if (i2 == size) {
                            ((ImageView) MZBannerView.this.f55495m.get(i2)).setImageResource(MZBannerView.this.f55496n[1]);
                        } else {
                            ((ImageView) MZBannerView.this.f55495m.get(i2)).setImageResource(MZBannerView.this.f55496n[0]);
                        }
                    }
                    if (MZBannerView.this.f55503u != null) {
                        MZBannerView.this.f55503u.onPageSelected(size);
                    }
                }

                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int i) {
                    if (i == 1) {
                        MZBannerView.this.f55487e = false;
                    } else if (i == 2) {
                        MZBannerView.this.f55487e = true;
                    }
                    if (MZBannerView.this.f55503u != null) {
                        MZBannerView.this.f55503u.onPageScrollStateChanged(i);
                    }
                }
            });
        }
    }

    public void setIndicatorAlign(IndicatorAlign indicatorAlign) {
        this.f55502t = indicatorAlign.ordinal();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f55494l.getLayoutParams();
        if (indicatorAlign == IndicatorAlign.LEFT) {
            layoutParams.addRule(9);
        } else if (indicatorAlign == IndicatorAlign.RIGHT) {
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(14);
        }
        layoutParams.setMargins(0, this.f55499q, 0, this.f55500r);
        this.f55494l.setLayoutParams(layoutParams);
    }

    public LinearLayout getIndicatorContainer() {
        return this.f55494l;
    }

    public void setDuration(int i) {
        this.f55491i.m18250a(i);
    }

    public void setUseDefaultDuration(boolean z) {
        this.f55491i.m18249a(z);
    }

    public int getDuration() {
        return this.f55491i.m18248b();
    }

    /* loaded from: classes5.dex */
    public static class MZPagerAdapter<T> extends PagerAdapter {

        /* renamed from: a */
        private List<T> f55510a;

        /* renamed from: b */
        private AbstractC17441a f55511b;

        /* renamed from: c */
        private ViewPager f55512c;

        /* renamed from: d */
        private boolean f55513d;

        /* renamed from: e */
        private AbstractC17433a f55514e;

        /* renamed from: f */
        private final int f55515f = 500;

        @Override // android.support.p019v4.view.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public MZPagerAdapter(List<T> list, AbstractC17441a aVar, boolean z) {
            if (this.f55510a == null) {
                this.f55510a = new ArrayList();
            }
            for (T t : list) {
                this.f55510a.add(t);
            }
            this.f55511b = aVar;
            this.f55513d = z;
        }

        /* renamed from: a */
        public void m18255a(AbstractC17433a aVar) {
            this.f55514e = aVar;
        }

        /* renamed from: a */
        public void m18257a(ViewPager viewPager) {
            this.f55512c = viewPager;
            this.f55512c.setAdapter(this);
            this.f55512c.getAdapter().notifyDataSetChanged();
            this.f55512c.setCurrentItem(this.f55513d ? m18260a() : 0);
        }

        /* renamed from: a */
        private int m18260a() {
            int b = (m18253b() * 500) / 2;
            if (b % m18253b() == 0) {
                return b;
            }
            while (b % m18253b() != 0) {
                b++;
            }
            return b;
        }

        /* renamed from: a */
        public void m18254a(List<T> list) {
            this.f55510a = list;
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return this.f55513d ? m18253b() * 500 : m18253b();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View a = m18258a(i, viewGroup);
            viewGroup.addView(a);
            return a;
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public void finishUpdate(ViewGroup viewGroup) {
            if (this.f55513d && this.f55512c.getCurrentItem() == getCount() - 1) {
                m18259a(0);
            }
        }

        /* renamed from: a */
        private void m18259a(int i) {
            try {
                this.f55512c.setCurrentItem(i, false);
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
        }

        /* renamed from: b */
        private int m18253b() {
            List<T> list = this.f55510a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        /* renamed from: a */
        private View m18258a(int i, ViewGroup viewGroup) {
            final int b = i % m18253b();
            AbstractC17442b createViewHolder = this.f55511b.createViewHolder();
            if (createViewHolder != null) {
                View a = createViewHolder.mo18247a(viewGroup.getContext());
                List<T> list = this.f55510a;
                if (list != null && list.size() > 0) {
                    createViewHolder.mo18246a(viewGroup.getContext(), b, this.f55510a.get(b));
                }
                a.setOnClickListener(new View.OnClickListener() { // from class: com.zhouwei.mzbanner.MZBannerView.MZPagerAdapter.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (MZPagerAdapter.this.f55514e != null) {
                            MZPagerAdapter.this.f55514e.mo18252a(view, b);
                        }
                    }
                });
                return a;
            }
            throw new RuntimeException("can not return a null holder");
        }
    }

    /* renamed from: com.zhouwei.mzbanner.MZBannerView$b */
    /* loaded from: classes5.dex */
    public static class C17434b extends Scroller {

        /* renamed from: a */
        private int f55518a = 800;

        /* renamed from: b */
        private boolean f55519b = false;

        public C17434b(Context context) {
            super(context);
        }

        public C17434b(Context context, Interpolator interpolator) {
            super(context, interpolator);
        }

        public C17434b(Context context, Interpolator interpolator, boolean z) {
            super(context, interpolator, z);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4) {
            super.startScroll(i, i2, i3, i4, this.f55518a);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i, int i2, int i3, int i4, int i5) {
            if (!this.f55519b) {
                i5 = this.f55518a;
            }
            super.startScroll(i, i2, i3, i4, i5);
        }

        /* renamed from: a */
        public void m18249a(boolean z) {
            this.f55519b = z;
        }

        /* renamed from: a */
        public boolean m18251a() {
            return this.f55519b;
        }

        /* renamed from: a */
        public void m18250a(int i) {
            this.f55518a = i;
        }

        /* renamed from: b */
        public int m18248b() {
            return this.f55518a;
        }
    }

    /* renamed from: a */
    public static int m18282a(int i) {
        return (int) TypedValue.applyDimension(1, i, Resources.getSystem().getDisplayMetrics());
    }
}
