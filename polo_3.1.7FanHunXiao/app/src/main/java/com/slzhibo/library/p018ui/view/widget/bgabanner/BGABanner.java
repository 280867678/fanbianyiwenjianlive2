package com.slzhibo.library.p018ui.view.widget.bgabanner;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.DimenRes;
import android.support.annotation.DrawableRes;
import android.support.annotation.LayoutRes;
import android.support.annotation.Nullable;
import android.support.p001v4.view.PagerAdapter;
import android.support.p001v4.view.ViewCompat;
import android.support.p001v4.view.ViewPager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.p018ui.view.widget.BannerWebView;
import com.slzhibo.library.p018ui.view.widget.bgabanner.BGAViewPager;
import com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.BGAPageTransformer;
import com.slzhibo.library.p018ui.view.widget.bgabanner.transformer.TransitionEffect;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p067e.p304t.p305a.p316h.p328f.p352k.p366l.AbstractView$OnClickListenerC5818d;
import p067e.p304t.p305a.p316h.p328f.p352k.p366l.BGABannerUtil;
import p067e.p304t.p305a.p316h.p328f.p352k.p366l.BGALocalImageSize;

/* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.BGABanner */
/* loaded from: classes2.dex */
public class BGABanner extends RelativeLayout implements BGAViewPager.AbstractC2874a, ViewPager.OnPageChangeListener {

    /* renamed from: T */
    public static final ImageView.ScaleType[] f8328T = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: A */
    public AbstractC2870d f8329A;

    /* renamed from: B */
    public AbstractC2868b f8330B;

    /* renamed from: C */
    public int f8331C;

    /* renamed from: D */
    public ViewPager.OnPageChangeListener f8332D;

    /* renamed from: E */
    public RelativeLayout f8333E;

    /* renamed from: F */
    public boolean f8334F;

    /* renamed from: G */
    public TextView f8335G;

    /* renamed from: H */
    public int f8336H;

    /* renamed from: I */
    public int f8337I;

    /* renamed from: J */
    public Drawable f8338J;

    /* renamed from: K */
    public boolean f8339K;

    /* renamed from: L */
    public int f8340L;

    /* renamed from: M */
    public float f8341M;

    /* renamed from: N */
    public boolean f8342N;

    /* renamed from: O */
    public View f8343O;

    /* renamed from: P */
    public View f8344P;

    /* renamed from: Q */
    public AbstractC2871e f8345Q;

    /* renamed from: R */
    public boolean f8346R;

    /* renamed from: S */
    public AbstractView$OnClickListenerC5818d f8347S;

    /* renamed from: b */
    public BGAViewPager f8348b;

    /* renamed from: c */
    public List<View> f8349c;

    /* renamed from: d */
    public List<View> f8350d;

    /* renamed from: e */
    public List<String> f8351e;

    /* renamed from: f */
    public LinearLayout f8352f;

    /* renamed from: g */
    public TextView f8353g;

    /* renamed from: h */
    public boolean f8354h;

    /* renamed from: i */
    public int f8355i;

    /* renamed from: j */
    public int f8356j;

    /* renamed from: k */
    public int f8357k;

    /* renamed from: l */
    public int f8358l;

    /* renamed from: m */
    public int f8359m;

    /* renamed from: n */
    public int f8360n;

    /* renamed from: o */
    public int f8361o;

    /* renamed from: p */
    public int f8362p;

    /* renamed from: q */
    public int f8363q;

    /* renamed from: r */
    public Drawable f8364r;

    /* renamed from: s */
    public RunnableC2869c f8365s;

    /* renamed from: t */
    public int f8366t;

    /* renamed from: u */
    public float f8367u;

    /* renamed from: v */
    public TransitionEffect f8368v;

    /* renamed from: w */
    public ImageView f8369w;

    /* renamed from: x */
    public ImageView.ScaleType f8370x;

    /* renamed from: y */
    public int f8371y;

    /* renamed from: z */
    public List<? extends Object> f8372z;

    /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.BGABanner$a */
    /* loaded from: classes2.dex */
    public class C2867a extends AbstractView$OnClickListenerC5818d {
        public C2867a() {
        }

        @Override // p067e.p304t.p305a.p316h.p328f.p352k.p366l.AbstractView$OnClickListenerC5818d
        /* renamed from: a */
        public void mo2692a(View view) {
            if (BGABanner.this.f8345Q != null) {
                BGABanner.this.f8345Q.m14193a();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.BGABanner$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2868b<V extends View, M> {
        /* renamed from: a */
        void mo3191a(BGABanner bGABanner, V v, @Nullable M m, int i);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.BGABanner$c */
    /* loaded from: classes2.dex */
    public static class RunnableC2869c implements Runnable {

        /* renamed from: b */
        public final WeakReference<BGABanner> f8374b;

        public /* synthetic */ RunnableC2869c(BGABanner bGABanner, C2867a aVar) {
            this(bGABanner);
        }

        @Override // java.lang.Runnable
        public void run() {
            BGABanner bGABanner = this.f8374b.get();
            if (bGABanner != null) {
                bGABanner.m14199g();
                bGABanner.m14195i();
            }
        }

        public RunnableC2869c(BGABanner bGABanner) {
            this.f8374b = new WeakReference<>(bGABanner);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.BGABanner$d */
    /* loaded from: classes2.dex */
    public interface AbstractC2870d<V extends View, M> {
        /* renamed from: a */
        void mo3192a(BGABanner bGABanner, V v, @Nullable M m, int i);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.BGABanner$e */
    /* loaded from: classes2.dex */
    public interface AbstractC2871e {
        /* renamed from: a */
        void m14193a();
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.BGABanner$f */
    /* loaded from: classes2.dex */
    public class C2872f extends PagerAdapter {

        /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.BGABanner$f$a */
        /* loaded from: classes2.dex */
        public class C2873a extends AbstractView$OnClickListenerC5818d {
            public C2873a() {
            }

            @Override // p067e.p304t.p305a.p316h.p328f.p352k.p366l.AbstractView$OnClickListenerC5818d
            /* renamed from: a */
            public void mo2692a(View view) {
                int currentItem = BGABanner.this.f8348b.getCurrentItem() % BGABanner.this.f8350d.size();
                if (BGABannerUtil.m2706a(currentItem, BGABanner.this.f8372z)) {
                    AbstractC2870d dVar = BGABanner.this.f8329A;
                    BGABanner bGABanner = BGABanner.this;
                    dVar.mo3192a(bGABanner, view, bGABanner.f8372z.get(currentItem), currentItem);
                } else if (BGABannerUtil.m2700a(BGABanner.this.f8372z, new Collection[0])) {
                    BGABanner.this.f8329A.mo3192a(BGABanner.this, view, null, currentItem);
                }
            }
        }

        public C2872f() {
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public int getCount() {
            if (BGABanner.this.f8350d == null) {
                return 0;
            }
            if (BGABanner.this.f8354h) {
                return Integer.MAX_VALUE;
            }
            return BGABanner.this.f8350d.size();
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public int getItemPosition(Object obj) {
            return -2;
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            if (BGABannerUtil.m2700a(BGABanner.this.f8350d, new Collection[0])) {
                return null;
            }
            int size = i % BGABanner.this.f8350d.size();
            View view = BGABanner.this.f8349c == null ? (View) BGABanner.this.f8350d.get(size) : (View) BGABanner.this.f8349c.get(i % BGABanner.this.f8349c.size());
            if (BGABanner.this.f8329A != null) {
                view.setOnClickListener(new C2873a());
            }
            if (BGABanner.this.f8330B != null) {
                if (BGABannerUtil.m2706a(size, BGABanner.this.f8372z)) {
                    AbstractC2868b bVar = BGABanner.this.f8330B;
                    BGABanner bGABanner = BGABanner.this;
                    bVar.mo3191a(bGABanner, view, bGABanner.f8372z.get(size), size);
                } else if (BGABannerUtil.m2700a(BGABanner.this.f8372z, new Collection[0])) {
                    BGABanner.this.f8330B.mo3191a(BGABanner.this, view, null, size);
                }
            }
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            viewGroup.addView(view);
            return view;
        }

        @Override // android.support.p001v4.view.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public /* synthetic */ C2872f(BGABanner bGABanner, C2867a aVar) {
            this();
        }
    }

    public BGABanner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.BGAViewPager.AbstractC2874a
    /* renamed from: a */
    public void mo14189a(MotionEvent motionEvent) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f8354h) {
            int action = motionEvent.getAction();
            if (action == 0) {
                m14197h();
            } else if (action == 1 || action == 3) {
                m14199g();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getCurrentItem() {
        if (this.f8348b == null || BGABannerUtil.m2700a(this.f8350d, new Collection[0])) {
            return -1;
        }
        return this.f8348b.getCurrentItem() % this.f8350d.size();
    }

    public int getItemCount() {
        List<View> list = this.f8350d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<String> getTips() {
        return this.f8351e;
    }

    public BGAViewPager getViewPager() {
        return this.f8348b;
    }

    public List<? extends View> getViews() {
        return this.f8350d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m14199g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m14205d();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        try {
            if (this.f8341M > 0.0f) {
                i2 = View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i) / this.f8341M), AntiCollisionHashMap.MAXIMUM_CAPACITY);
            }
            setMeasuredDimension(i, i2);
            super.onMeasure(i, i2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f8332D;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
    }

    @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
        if (!BGABannerUtil.m2700a(this.f8350d, new Collection[0])) {
            m14216a(i % this.f8350d.size(), f);
            this.f8366t = i;
            this.f8367u = f;
            if (this.f8353g != null) {
                if (BGABannerUtil.m2697b(this.f8351e, new Collection[0])) {
                    this.f8353g.setVisibility(0);
                    int size = i % this.f8351e.size();
                    int size2 = (i + 1) % this.f8351e.size();
                    if (size2 < this.f8351e.size() && size < this.f8351e.size()) {
                        if (f > 0.5d) {
                            this.f8353g.setText(this.f8351e.get(size2));
                            ViewCompat.setAlpha(this.f8353g, f);
                        } else {
                            ViewCompat.setAlpha(this.f8353g, 1.0f - f);
                            this.f8353g.setText(this.f8351e.get(size));
                        }
                    }
                } else {
                    this.f8353g.setVisibility(8);
                }
            }
            ViewPager.OnPageChangeListener onPageChangeListener = this.f8332D;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageScrolled(i % this.f8350d.size(), f, i2);
            }
        }
    }

    @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        if (!BGABannerUtil.m2700a(this.f8350d, new Collection[0])) {
            int size = i % this.f8350d.size();
            m14210b(size);
            ViewPager.OnPageChangeListener onPageChangeListener = this.f8332D;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageSelected(size);
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            m14199g();
        } else if (i == 4 || i == 8) {
            m14205d();
        }
    }

    public void setAdapter(AbstractC2868b bVar) {
        this.f8330B = bVar;
    }

    public void setAllowUserScrollable(boolean z) {
        this.f8342N = z;
        BGAViewPager bGAViewPager = this.f8348b;
        if (bGAViewPager != null) {
            bGAViewPager.setAllowUserScrollable(this.f8342N);
        }
    }

    public void setAspectRatio(float f) {
        this.f8341M = f;
        requestLayout();
    }

    public void setAutoPlayAble(boolean z) {
        this.f8354h = z;
        m14197h();
        BGAViewPager bGAViewPager = this.f8348b;
        if (bGAViewPager != null && bGAViewPager.getAdapter() != null) {
            this.f8348b.getAdapter().notifyDataSetChanged();
        }
    }

    public void setAutoPlayInterval(int i) {
        this.f8355i = i;
    }

    public void setCurrentItem(int i) {
        if (!(this.f8348b == null || this.f8350d == null)) {
            if (i <= getItemCount() - 1) {
                if (this.f8354h) {
                    int currentItem = this.f8348b.getCurrentItem();
                    int size = i - (currentItem % this.f8350d.size());
                    if (size < 0) {
                        for (int i2 = -1; i2 >= size; i2--) {
                            this.f8348b.setCurrentItem(currentItem + i2, false);
                        }
                    } else if (size > 0) {
                        for (int i3 = 1; i3 <= size; i3++) {
                            this.f8348b.setCurrentItem(currentItem + i3, false);
                        }
                    }
                    m14199g();
                    return;
                }
                this.f8348b.setCurrentItem(i, false);
            }
        }
    }

    public void setData(List<View> list, List<? extends Object> list2, List<String> list3) {
        if (BGABannerUtil.m2700a(list, new Collection[0])) {
            this.f8354h = false;
            list = new ArrayList<>();
            list2 = new ArrayList<>();
            list3 = new ArrayList<>();
        }
        if (this.f8354h && list.size() < 3 && this.f8349c == null) {
            this.f8354h = false;
        }
        this.f8372z = list2;
        this.f8350d = list;
        this.f8351e = list3;
        m14218a();
        m14211b();
        m14203e();
        m14216a(0, 0.0f);
    }

    public void setDataWithWebView(List<View> list, List<? extends Object> list2) {
        if (BGABannerUtil.m2700a(list, new Collection[0])) {
            this.f8354h = false;
            list = new ArrayList<>();
            list2 = new ArrayList<>();
        }
        this.f8372z = list2;
        this.f8350d = list;
        m14218a();
        m14211b();
        m14203e();
        m14216a(0, 0.0f);
    }

    public void setDelegate(AbstractC2870d dVar) {
        this.f8329A = dVar;
    }

    public void setEnterSkipViewId(int i, int i2) {
        if (i != 0) {
            this.f8344P = ((Activity) getContext()).findViewById(i);
        }
        if (i2 != 0) {
            this.f8343O = ((Activity) getContext()).findViewById(i2);
        }
    }

    public void setEnterSkipViewIdAndDelegate(int i, int i2, AbstractC2871e eVar) {
        if (eVar != null) {
            this.f8345Q = eVar;
            if (i != 0) {
                this.f8344P = ((Activity) getContext()).findViewById(i);
                this.f8344P.setOnClickListener(this.f8347S);
            }
            if (i2 != 0) {
                this.f8343O = ((Activity) getContext()).findViewById(i2);
                this.f8343O.setOnClickListener(this.f8347S);
            }
        }
        m14216a(0, 0.0f);
    }

    public void setIndicatorTopBottomMarginDp(int i) {
        setIndicatorTopBottomMarginPx(BGABannerUtil.m2705a(getContext(), i));
    }

    public void setIndicatorTopBottomMarginPx(int i) {
        this.f8359m = i;
        RelativeLayout relativeLayout = this.f8333E;
        int i2 = this.f8360n;
        int i3 = this.f8359m;
        relativeLayout.setPadding(i2, i3, i2, i3);
    }

    public void setIndicatorTopBottomMarginRes(@DimenRes int i) {
        setIndicatorTopBottomMarginPx(getResources().getDimensionPixelOffset(i));
    }

    public void setIndicatorVisibility(boolean z) {
        this.f8333E.setVisibility(z ? 0 : 8);
    }

    public void setIsNeedShowIndicatorOnOnlyOnePage(boolean z) {
        this.f8339K = z;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f8332D = onPageChangeListener;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        this.f8331C = i;
        BGAViewPager bGAViewPager = this.f8348b;
        if (bGAViewPager != null) {
            bGAViewPager.setOverScrollMode(this.f8331C);
        }
    }

    public void setPageChangeDuration(int i) {
        if (i >= 0 && i <= 2000) {
            this.f8356j = i;
            BGAViewPager bGAViewPager = this.f8348b;
            if (bGAViewPager != null) {
                bGAViewPager.setPageChangeDuration(i);
            }
        }
    }

    public void setPageTransformer(ViewPager.PageTransformer pageTransformer) {
        BGAViewPager bGAViewPager;
        if (pageTransformer != null && (bGAViewPager = this.f8348b) != null) {
            bGAViewPager.setPageTransformer(true, pageTransformer);
        }
    }

    public void setPointDrawable(@DrawableRes int i) {
        this.f8363q = i;
    }

    public void setTransitionEffect(TransitionEffect transitionEffect) {
        this.f8368v = transitionEffect;
        if (this.f8348b != null) {
            m14211b();
            List<View> list = this.f8349c;
            if (list == null) {
                BGABannerUtil.m2699a(this.f8350d);
            } else {
                BGABannerUtil.m2699a(list);
            }
        }
    }

    public BGABanner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8354h = true;
        this.f8355i = 3000;
        this.f8356j = 800;
        this.f8357k = 81;
        this.f8362p = -1;
        this.f8363q = R$drawable.fq_bga_banner_selector_point_solid;
        this.f8370x = ImageView.ScaleType.CENTER_CROP;
        this.f8371y = -1;
        this.f8331C = 2;
        this.f8334F = false;
        this.f8336H = -1;
        this.f8342N = true;
        this.f8346R = true;
        this.f8347S = new C2867a();
        m14214a(context);
        m14213a(context, attributeSet);
        m14209b(context);
    }

    /* renamed from: a */
    public final void m14214a(Context context) {
        this.f8365s = new RunnableC2869c(this, null);
        this.f8358l = BGABannerUtil.m2705a(context, 3.0f);
        this.f8359m = BGABannerUtil.m2705a(context, 6.0f);
        this.f8360n = BGABannerUtil.m2705a(context, 10.0f);
        this.f8361o = BGABannerUtil.m2698b(context, 10.0f);
        this.f8364r = new ColorDrawable(Color.parseColor("#44aaaaaa"));
        this.f8368v = TransitionEffect.Default;
        this.f8337I = BGABannerUtil.m2698b(context, 10.0f);
        this.f8340L = 0;
        this.f8341M = 0.0f;
    }

    /* renamed from: b */
    public final void m14209b(Context context) {
        this.f8333E = new RelativeLayout(context);
        if (Build.VERSION.SDK_INT >= 16) {
            this.f8333E.setBackground(this.f8364r);
        } else {
            this.f8333E.setBackgroundDrawable(this.f8364r);
        }
        RelativeLayout relativeLayout = this.f8333E;
        int i = this.f8360n;
        int i2 = this.f8359m;
        relativeLayout.setPadding(i, i2, i, i2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if ((this.f8357k & 112) == 48) {
            layoutParams.addRule(10);
        } else {
            layoutParams.addRule(12);
        }
        addView(this.f8333E, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        if (this.f8334F) {
            this.f8335G = new TextView(context);
            this.f8335G.setId(R$id.fq_banner_indicatorId);
            this.f8335G.setGravity(16);
            this.f8335G.setSingleLine(true);
            this.f8335G.setEllipsize(TextUtils.TruncateAt.END);
            this.f8335G.setTextColor(this.f8336H);
            this.f8335G.setTextSize(0, this.f8337I);
            this.f8335G.setVisibility(4);
            Drawable drawable = this.f8338J;
            if (drawable != null) {
                if (Build.VERSION.SDK_INT >= 16) {
                    this.f8335G.setBackground(drawable);
                } else {
                    this.f8335G.setBackgroundDrawable(drawable);
                }
            }
            this.f8333E.addView(this.f8335G, layoutParams2);
        } else {
            this.f8352f = new LinearLayout(context);
            this.f8352f.setId(R$id.fq_banner_indicatorId);
            this.f8352f.setOrientation(0);
            this.f8352f.setGravity(16);
            this.f8333E.addView(this.f8352f, layoutParams2);
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(15);
        this.f8353g = new TextView(context);
        this.f8353g.setGravity(16);
        this.f8353g.setSingleLine(true);
        this.f8353g.setEllipsize(TextUtils.TruncateAt.END);
        this.f8353g.setTextColor(this.f8362p);
        this.f8353g.setTextSize(0, this.f8361o);
        this.f8333E.addView(this.f8353g, layoutParams3);
        int i3 = this.f8357k & 7;
        if (i3 == 3) {
            layoutParams2.addRule(9);
            layoutParams3.addRule(1, R$id.fq_banner_indicatorId);
            this.f8353g.setGravity(21);
        } else if (i3 == 5) {
            layoutParams2.addRule(11);
            layoutParams3.addRule(0, R$id.fq_banner_indicatorId);
        } else {
            layoutParams2.addRule(14);
            layoutParams3.addRule(0, R$id.fq_banner_indicatorId);
        }
        m14201f();
    }

    /* renamed from: c */
    public void m14207c() {
        m14197h();
        List<View> list = this.f8350d;
        if (list != null) {
            for (View view : list) {
                if (view instanceof BannerWebView) {
                    ((BannerWebView) view).m14377c();
                }
            }
        }
    }

    /* renamed from: d */
    public final void m14205d() {
        m14197h();
        if (!this.f8346R && this.f8354h && this.f8348b != null && getItemCount() > 0 && this.f8367u != 0.0f) {
            BGAViewPager bGAViewPager = this.f8348b;
            bGAViewPager.setCurrentItem(bGAViewPager.getCurrentItem() - 1);
            BGAViewPager bGAViewPager2 = this.f8348b;
            bGAViewPager2.setCurrentItem(bGAViewPager2.getCurrentItem() + 1);
        }
        this.f8346R = false;
    }

    /* renamed from: e */
    public void m14203e() {
        ImageView imageView = this.f8369w;
        if (imageView != null && equals(imageView.getParent())) {
            removeView(this.f8369w);
            this.f8369w = null;
        }
    }

    /* renamed from: f */
    public void m14201f() {
        if (this.f8369w == null && this.f8371y != -1) {
            this.f8369w = BGABannerUtil.m2702a(getContext(), this.f8371y, new BGALocalImageSize(720, 360, 640.0f, 320.0f), this.f8370x);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.setMargins(0, 0, 0, this.f8340L);
            addView(this.f8369w, layoutParams);
        }
    }

    /* renamed from: g */
    public void m14199g() {
        m14197h();
        if (this.f8354h) {
            postDelayed(this.f8365s, this.f8355i);
        }
    }

    /* renamed from: h */
    public void m14197h() {
        RunnableC2869c cVar = this.f8365s;
        if (cVar != null) {
            removeCallbacks(cVar);
        }
    }

    /* renamed from: i */
    public final void m14195i() {
        BGAViewPager bGAViewPager = this.f8348b;
        if (bGAViewPager != null) {
            bGAViewPager.setCurrentItem(bGAViewPager.getCurrentItem() + 1);
        }
    }

    /* renamed from: a */
    public final void m14213a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BGABanner);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            m14215a(obtainStyledAttributes.getIndex(i), obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
    }

    public void setData(@LayoutRes int i, List<? extends Object> list, List<String> list2) {
        this.f8350d = new ArrayList();
        if (list == null) {
            list = new ArrayList<>();
            list2 = new ArrayList<>();
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f8350d.add(m14217a(i));
        }
        if (this.f8354h && this.f8350d.size() < 3) {
            this.f8349c = new ArrayList(this.f8350d);
            this.f8349c.add(m14217a(i));
            if (this.f8349c.size() == 2) {
                this.f8349c.add(m14217a(i));
            }
        }
        setData(this.f8350d, list, list2);
    }

    /* renamed from: a */
    public final void m14215a(int i, TypedArray typedArray) {
        int i2;
        if (i == R$styleable.BGABanner_banner_pointDrawable) {
            this.f8363q = typedArray.getResourceId(i, R$drawable.fq_bga_banner_selector_point_solid);
        } else if (i == R$styleable.BGABanner_banner_pointContainerBackground) {
            this.f8364r = typedArray.getDrawable(i);
        } else if (i == R$styleable.BGABanner_banner_pointLeftRightMargin) {
            this.f8358l = typedArray.getDimensionPixelSize(i, this.f8358l);
        } else if (i == R$styleable.BGABanner_banner_pointContainerLeftRightPadding) {
            this.f8360n = typedArray.getDimensionPixelSize(i, this.f8360n);
        } else if (i == R$styleable.BGABanner_banner_pointTopBottomMargin) {
            this.f8359m = typedArray.getDimensionPixelSize(i, this.f8359m);
        } else if (i == R$styleable.BGABanner_banner_indicatorGravity) {
            this.f8357k = typedArray.getInt(i, this.f8357k);
        } else if (i == R$styleable.BGABanner_banner_pointAutoPlayAble) {
            this.f8354h = typedArray.getBoolean(i, this.f8354h);
        } else if (i == R$styleable.BGABanner_banner_pointAutoPlayInterval) {
            this.f8355i = typedArray.getInteger(i, this.f8355i);
        } else if (i == R$styleable.BGABanner_banner_pageChangeDuration) {
            this.f8356j = typedArray.getInteger(i, this.f8356j);
        } else if (i == R$styleable.BGABanner_banner_transitionEffect) {
            this.f8368v = TransitionEffect.values()[typedArray.getInt(i, TransitionEffect.Accordion.ordinal())];
        } else if (i == R$styleable.BGABanner_banner_tipTextColor) {
            this.f8362p = typedArray.getColor(i, this.f8362p);
        } else if (i == R$styleable.BGABanner_banner_tipTextSize) {
            this.f8361o = typedArray.getDimensionPixelSize(i, this.f8361o);
        } else if (i == R$styleable.BGABanner_banner_placeholderDrawable) {
            this.f8371y = typedArray.getResourceId(i, this.f8371y);
        } else if (i == R$styleable.BGABanner_banner_isNumberIndicator) {
            this.f8334F = typedArray.getBoolean(i, this.f8334F);
        } else if (i == R$styleable.BGABanner_banner_numberIndicatorTextColor) {
            this.f8336H = typedArray.getColor(i, this.f8336H);
        } else if (i == R$styleable.BGABanner_banner_numberIndicatorTextSize) {
            this.f8337I = typedArray.getDimensionPixelSize(i, this.f8337I);
        } else if (i == R$styleable.BGABanner_banner_numberIndicatorBackground) {
            this.f8338J = typedArray.getDrawable(i);
        } else if (i == R$styleable.BGABanner_banner_isNeedShowIndicatorOnOnlyOnePage) {
            this.f8339K = typedArray.getBoolean(i, this.f8339K);
        } else if (i == R$styleable.BGABanner_banner_contentBottomMargin) {
            this.f8340L = typedArray.getDimensionPixelSize(i, this.f8340L);
        } else if (i == R$styleable.BGABanner_banner_aspectRatio) {
            this.f8341M = typedArray.getFloat(i, this.f8341M);
        } else if (i == R$styleable.BGABanner_android_scaleType && (i2 = typedArray.getInt(i, -1)) >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f8328T;
            if (i2 < scaleTypeArr.length) {
                this.f8370x = scaleTypeArr[i2];
            }
        }
    }

    public void setData(List<? extends Object> list, List<String> list2) {
        setData(R$layout.fq_bga_banner_item_image, list, list2);
    }

    public void setData(List<View> list) {
        setData(list, (List<? extends Object>) null, (List<String>) null);
    }

    public void setData(@Nullable BGALocalImageSize cVar, @Nullable ImageView.ScaleType scaleType, @DrawableRes int... iArr) {
        if (cVar == null) {
            cVar = new BGALocalImageSize(720, 1280, 320.0f, 640.0f);
        }
        if (scaleType != null) {
            this.f8370x = scaleType;
        }
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            arrayList.add(BGABannerUtil.m2702a(getContext(), i, cVar, this.f8370x));
        }
        setData(arrayList);
    }

    /* renamed from: b */
    public final void m14211b() {
        BGAViewPager bGAViewPager = this.f8348b;
        if (bGAViewPager != null && equals(bGAViewPager.getParent())) {
            removeView(this.f8348b);
            this.f8348b = null;
        }
        this.f8348b = new BGAViewPager(getContext());
        this.f8348b.setAdapter(new C2872f(this, null));
        this.f8348b.addOnPageChangeListener(this);
        this.f8348b.setOverScrollMode(this.f8331C);
        this.f8348b.setAllowUserScrollable(this.f8342N);
        this.f8348b.setPageTransformer(true, BGAPageTransformer.m14167a(this.f8368v));
        setPageChangeDuration(this.f8356j);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 0, 0, this.f8340L);
        addView(this.f8348b, 0, layoutParams);
        if (!this.f8354h || BGABannerUtil.m2700a(this.f8350d, new Collection[0])) {
            m14210b(0);
            return;
        }
        this.f8348b.setAutoPlayDelegate(this);
        this.f8348b.setCurrentItem(1073741823 - (1073741823 % this.f8350d.size()));
        m14199g();
    }

    /* renamed from: a */
    public final View m14217a(@LayoutRes int i) {
        View inflate = View.inflate(getContext(), i, null);
        if (inflate instanceof ImageView) {
            ((ImageView) inflate).setScaleType(this.f8370x);
        }
        return inflate;
    }

    /* renamed from: a */
    public final void m14218a() {
        LinearLayout linearLayout = this.f8352f;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            boolean z = this.f8339K;
            if (z || (!z && this.f8350d.size() > 1)) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int i = this.f8358l;
                layoutParams.setMargins(i, 0, i, 0);
                for (int i2 = 0; i2 < this.f8350d.size(); i2++) {
                    ImageView imageView = new ImageView(getContext());
                    imageView.setLayoutParams(layoutParams);
                    imageView.setImageResource(this.f8363q);
                    this.f8352f.addView(imageView);
                }
            }
        }
        if (this.f8335G != null) {
            boolean z2 = this.f8339K;
            if (z2 || (!z2 && this.f8350d.size() > 1)) {
                this.f8335G.setVisibility(0);
            } else {
                this.f8335G.setVisibility(4);
            }
        }
    }

    /* renamed from: b */
    public final void m14210b(int i) {
        boolean z;
        boolean z2;
        if (this.f8353g != null) {
            List<String> list = this.f8351e;
            if (list == null || list.size() < 1 || i >= this.f8351e.size()) {
                this.f8353g.setVisibility(8);
            } else {
                this.f8353g.setVisibility(0);
                this.f8353g.setText(this.f8351e.get(i));
            }
        }
        if (this.f8352f != null) {
            List<View> list2 = this.f8350d;
            if (list2 == null || list2.size() <= 0 || i >= this.f8350d.size() || (!(z2 = this.f8339K) && (z2 || this.f8350d.size() <= 1))) {
                this.f8352f.setVisibility(8);
            } else {
                this.f8352f.setVisibility(0);
                int i2 = 0;
                while (i2 < this.f8352f.getChildCount()) {
                    this.f8352f.getChildAt(i2).setSelected(i2 == i);
                    this.f8352f.getChildAt(i2).requestLayout();
                    i2++;
                }
            }
        }
        if (this.f8335G != null) {
            List<View> list3 = this.f8350d;
            if (list3 == null || list3.size() <= 0 || i >= this.f8350d.size() || (!(z = this.f8339K) && (z || this.f8350d.size() <= 1))) {
                this.f8335G.setVisibility(8);
                return;
            }
            this.f8335G.setVisibility(0);
            TextView textView = this.f8335G;
            textView.setText((i + 1) + "/" + this.f8350d.size());
        }
    }

    @Override // com.slzhibo.library.p018ui.view.widget.bgabanner.BGAViewPager.AbstractC2874a
    /* renamed from: a */
    public void mo14191a(float f) {
        BGAViewPager bGAViewPager = this.f8348b;
        if (bGAViewPager == null) {
            return;
        }
        if (this.f8366t < bGAViewPager.getCurrentItem()) {
            if (f > 400.0f || (this.f8367u < 0.7f && f > -400.0f)) {
                this.f8348b.setBannerCurrentItemInternal(this.f8366t, true);
            } else {
                this.f8348b.setBannerCurrentItemInternal(this.f8366t + 1, true);
            }
        } else if (this.f8366t != this.f8348b.getCurrentItem()) {
            this.f8348b.setBannerCurrentItemInternal(this.f8366t, true);
        } else if (f < -400.0f || (this.f8367u > 0.3f && f < 400.0f)) {
            this.f8348b.setBannerCurrentItemInternal(this.f8366t + 1, true);
        } else {
            this.f8348b.setBannerCurrentItemInternal(this.f8366t, true);
        }
    }

    /* renamed from: a */
    public final void m14216a(int i, float f) {
        if (this.f8344P != null || this.f8343O != null) {
            if (getItemCount() < 2) {
                View view = this.f8344P;
                if (view != null) {
                    view.setVisibility(0);
                    View view2 = this.f8343O;
                    if (view2 != null) {
                        view2.setVisibility(8);
                        return;
                    }
                    return;
                }
                View view3 = this.f8343O;
                if (view3 != null) {
                    view3.setVisibility(0);
                    return;
                }
            }
            if (i == getItemCount() - 2) {
                View view4 = this.f8344P;
                if (view4 != null) {
                    ViewCompat.setAlpha(view4, f);
                }
                View view5 = this.f8343O;
                if (view5 != null) {
                    ViewCompat.setAlpha(view5, 1.0f - f);
                }
                if (f > 0.5f) {
                    View view6 = this.f8344P;
                    if (view6 != null) {
                        view6.setVisibility(0);
                    }
                    View view7 = this.f8343O;
                    if (view7 != null) {
                        view7.setVisibility(8);
                        return;
                    }
                    return;
                }
                View view8 = this.f8344P;
                if (view8 != null) {
                    view8.setVisibility(8);
                }
                View view9 = this.f8343O;
                if (view9 != null) {
                    view9.setVisibility(0);
                }
            } else if (i == getItemCount() - 1) {
                View view10 = this.f8344P;
                if (view10 != null) {
                    ViewCompat.setAlpha(view10, 1.0f - f);
                }
                View view11 = this.f8343O;
                if (view11 != null) {
                    ViewCompat.setAlpha(view11, f);
                }
                if (f < 0.5f) {
                    View view12 = this.f8344P;
                    if (view12 != null) {
                        view12.setVisibility(0);
                    }
                    View view13 = this.f8343O;
                    if (view13 != null) {
                        view13.setVisibility(8);
                        return;
                    }
                    return;
                }
                View view14 = this.f8344P;
                if (view14 != null) {
                    view14.setVisibility(8);
                }
                View view15 = this.f8343O;
                if (view15 != null) {
                    view15.setVisibility(0);
                }
            } else {
                View view16 = this.f8343O;
                if (view16 != null) {
                    view16.setVisibility(0);
                    ViewCompat.setAlpha(this.f8343O, 1.0f);
                }
                View view17 = this.f8344P;
                if (view17 != null) {
                    view17.setVisibility(8);
                }
            }
        }
    }
}
