package com.youth.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.youth.banner.loader.ImageLoaderInterface;
import com.youth.banner.p311a.OnBannerClickListener;
import com.youth.banner.p311a.OnBannerListener;
import com.youth.banner.view.BannerViewPager;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class Banner extends FrameLayout implements ViewPager.AbstractC1085d {

    /* renamed from: A */
    private List<ImageView> f31563A;

    /* renamed from: B */
    private Context f31564B;

    /* renamed from: C */
    private BannerViewPager f31565C;

    /* renamed from: D */
    private TextView f31566D;

    /* renamed from: E */
    private TextView f31567E;

    /* renamed from: F */
    private TextView f31568F;

    /* renamed from: G */
    private LinearLayout f31569G;

    /* renamed from: H */
    private LinearLayout f31570H;

    /* renamed from: I */
    private LinearLayout f31571I;

    /* renamed from: J */
    private ImageView f31572J;

    /* renamed from: K */
    private ImageLoaderInterface f31573K;

    /* renamed from: L */
    private C5902a f31574L;

    /* renamed from: M */
    private ViewPager.AbstractC1085d f31575M;

    /* renamed from: N */
    private BannerScroller f31576N;

    /* renamed from: O */
    private OnBannerClickListener f31577O;

    /* renamed from: P */
    private OnBannerListener f31578P;

    /* renamed from: Q */
    private DisplayMetrics f31579Q;

    /* renamed from: R */
    private WeakHandler f31580R;

    /* renamed from: S */
    private final Runnable f31581S;

    /* renamed from: a */
    public String f31582a;

    /* renamed from: b */
    private int f31583b;

    /* renamed from: c */
    private int f31584c;

    /* renamed from: d */
    private int f31585d;

    /* renamed from: e */
    private int f31586e;

    /* renamed from: f */
    private int f31587f;

    /* renamed from: g */
    private int f31588g;

    /* renamed from: h */
    private int f31589h;

    /* renamed from: i */
    private int f31590i;

    /* renamed from: j */
    private boolean f31591j;

    /* renamed from: k */
    private boolean f31592k;

    /* renamed from: l */
    private int f31593l;

    /* renamed from: m */
    private int f31594m;

    /* renamed from: n */
    private int f31595n;

    /* renamed from: o */
    private int f31596o;

    /* renamed from: p */
    private int f31597p;

    /* renamed from: q */
    private int f31598q;

    /* renamed from: r */
    private int f31599r;

    /* renamed from: s */
    private int f31600s;

    /* renamed from: t */
    private int f31601t;

    /* renamed from: u */
    private int f31602u;

    /* renamed from: v */
    private int f31603v;

    /* renamed from: w */
    private int f31604w;

    /* renamed from: x */
    private List<String> f31605x;

    /* renamed from: y */
    private List f31606y;

    /* renamed from: z */
    private List<View> f31607z;

    public Banner(Context context) {
        this(context, null);
    }

    public Banner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Banner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f31582a = "banner";
        this.f31583b = 5;
        this.f31588g = 1;
        this.f31589h = 2000;
        this.f31590i = 800;
        this.f31591j = true;
        this.f31592k = true;
        this.f31593l = C5905R.C5906drawable.gray_radius;
        this.f31594m = C5905R.C5906drawable.white_radius;
        this.f31595n = C5905R.C5908layout.banner;
        this.f31600s = 0;
        this.f31602u = -1;
        this.f31603v = 1;
        this.f31604w = 1;
        this.f31580R = new WeakHandler();
        this.f31581S = new Runnable() { // from class: com.youth.banner.Banner.1
            @Override // java.lang.Runnable
            public void run() {
                if (Banner.this.f31600s > 1 && Banner.this.f31591j) {
                    Banner banner = Banner.this;
                    banner.f31601t = (banner.f31601t % (Banner.this.f31600s + 1)) + 1;
                    if (Banner.this.f31601t == 1) {
                        Banner.this.f31565C.mo6326a(Banner.this.f31601t, false);
                        Banner.this.f31580R.m4032a(Banner.this.f31581S);
                        return;
                    }
                    Banner.this.f31565C.setCurrentItem(Banner.this.f31601t);
                    Banner.this.f31580R.m4022b(Banner.this.f31581S, Banner.this.f31589h);
                }
            }
        };
        this.f31564B = context;
        this.f31605x = new ArrayList();
        this.f31606y = new ArrayList();
        this.f31607z = new ArrayList();
        this.f31563A = new ArrayList();
        this.f31579Q = context.getResources().getDisplayMetrics();
        this.f31586e = this.f31579Q.widthPixels / 80;
        m4094a(context, attributeSet);
    }

    /* renamed from: a */
    private void m4094a(Context context, AttributeSet attributeSet) {
        this.f31607z.clear();
        m4081b(context, attributeSet);
        View inflate = LayoutInflater.from(context).inflate(this.f31595n, (ViewGroup) this, true);
        this.f31572J = (ImageView) inflate.findViewById(C5905R.C5907id.bannerDefaultImage);
        this.f31565C = (BannerViewPager) inflate.findViewById(C5905R.C5907id.bannerViewPager);
        this.f31571I = (LinearLayout) inflate.findViewById(C5905R.C5907id.titleView);
        this.f31569G = (LinearLayout) inflate.findViewById(C5905R.C5907id.circleIndicator);
        this.f31570H = (LinearLayout) inflate.findViewById(C5905R.C5907id.indicatorInside);
        this.f31566D = (TextView) inflate.findViewById(C5905R.C5907id.bannerTitle);
        this.f31568F = (TextView) inflate.findViewById(C5905R.C5907id.numIndicator);
        this.f31567E = (TextView) inflate.findViewById(C5905R.C5907id.numIndicatorInside);
        this.f31572J.setImageResource(this.f31587f);
        m4070e();
    }

    /* renamed from: b */
    private void m4081b(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5905R.styleable.Banner);
            this.f31584c = obtainStyledAttributes.getDimensionPixelSize(C5905R.styleable.Banner_indicator_width, this.f31586e);
            this.f31585d = obtainStyledAttributes.getDimensionPixelSize(C5905R.styleable.Banner_indicator_height, this.f31586e);
            this.f31583b = obtainStyledAttributes.getDimensionPixelSize(C5905R.styleable.Banner_indicator_margin, 5);
            this.f31593l = obtainStyledAttributes.getResourceId(C5905R.styleable.Banner_indicator_drawable_selected, C5905R.C5906drawable.gray_radius);
            this.f31594m = obtainStyledAttributes.getResourceId(C5905R.styleable.Banner_indicator_drawable_unselected, C5905R.C5906drawable.white_radius);
            this.f31604w = obtainStyledAttributes.getInt(C5905R.styleable.Banner_image_scale_type, this.f31604w);
            this.f31589h = obtainStyledAttributes.getInt(C5905R.styleable.Banner_delay_time, 2000);
            this.f31590i = obtainStyledAttributes.getInt(C5905R.styleable.Banner_scroll_time, 800);
            this.f31591j = obtainStyledAttributes.getBoolean(C5905R.styleable.Banner_is_auto_play, true);
            this.f31597p = obtainStyledAttributes.getColor(C5905R.styleable.Banner_title_background, -1);
            this.f31596o = obtainStyledAttributes.getDimensionPixelSize(C5905R.styleable.Banner_title_height, -1);
            this.f31598q = obtainStyledAttributes.getColor(C5905R.styleable.Banner_title_textcolor, -1);
            this.f31599r = obtainStyledAttributes.getDimensionPixelSize(C5905R.styleable.Banner_title_textsize, -1);
            this.f31595n = obtainStyledAttributes.getResourceId(C5905R.styleable.Banner_banner_layout, this.f31595n);
            this.f31587f = obtainStyledAttributes.getResourceId(C5905R.styleable.Banner_banner_default_image, C5905R.C5906drawable.no_banner);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: e */
    private void m4070e() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("x");
            declaredField.setAccessible(true);
            this.f31576N = new BannerScroller(this.f31565C.getContext());
            this.f31576N.m4048a(this.f31590i);
            declaredField.set(this.f31565C, this.f31576N);
        } catch (Exception e) {
            Log.e(this.f31582a, e.getMessage());
        }
    }

    /* renamed from: a */
    public Banner m4085a(boolean z) {
        this.f31591j = z;
        return this;
    }

    /* renamed from: a */
    public Banner m4089a(ImageLoaderInterface imageLoaderInterface) {
        this.f31573K = imageLoaderInterface;
        return this;
    }

    /* renamed from: c */
    public Banner m4076c(int i) {
        this.f31589h = i;
        return this;
    }

    /* renamed from: d */
    public Banner m4072d(int i) {
        switch (i) {
            case 5:
                this.f31602u = 19;
                break;
            case 6:
                this.f31602u = 17;
                break;
            case 7:
                this.f31602u = 21;
                break;
        }
        return this;
    }

    /* renamed from: a */
    public Banner m4088a(Class<? extends ViewPager.AbstractC1086e> cls) {
        try {
            m4084a(true, (ViewPager.AbstractC1086e) cls.newInstance());
        } catch (Exception unused) {
            Log.e(this.f31582a, "Please set the PageTransformer class");
        }
        return this;
    }

    /* renamed from: e */
    public Banner m4069e(int i) {
        BannerViewPager bannerViewPager = this.f31565C;
        if (bannerViewPager != null) {
            bannerViewPager.setOffscreenPageLimit(i);
        }
        return this;
    }

    /* renamed from: a */
    public Banner m4084a(boolean z, ViewPager.AbstractC1086e eVar) {
        this.f31565C.m31142a(z, eVar);
        return this;
    }

    /* renamed from: a */
    public Banner m4087a(List<String> list) {
        this.f31605x = list;
        return this;
    }

    /* renamed from: f */
    public Banner m4066f(int i) {
        this.f31588g = i;
        return this;
    }

    /* renamed from: b */
    public Banner m4078b(boolean z) {
        this.f31592k = z;
        return this;
    }

    /* renamed from: b */
    public Banner m4079b(List<?> list) {
        this.f31606y = list;
        this.f31600s = list.size();
        return this;
    }

    /* renamed from: a */
    public void m4086a(List<?> list, List<String> list2) {
        this.f31605x.clear();
        this.f31605x.addAll(list2);
        m4074c(list);
    }

    /* renamed from: c */
    public void m4074c(List<?> list) {
        this.f31606y.clear();
        this.f31607z.clear();
        this.f31563A.clear();
        this.f31606y.addAll(list);
        this.f31600s = this.f31606y.size();
        m4097a();
    }

    /* renamed from: g */
    public void m4063g(int i) {
        this.f31569G.setVisibility(8);
        this.f31568F.setVisibility(8);
        this.f31567E.setVisibility(8);
        this.f31570H.setVisibility(8);
        this.f31566D.setVisibility(8);
        this.f31571I.setVisibility(8);
        this.f31588g = i;
        m4097a();
    }

    /* renamed from: a */
    public Banner m4097a() {
        m4064g();
        setImageList(this.f31606y);
        m4056j();
        return this;
    }

    /* renamed from: f */
    private void m4067f() {
        if (this.f31605x.size() == this.f31606y.size()) {
            int i = this.f31597p;
            if (i != -1) {
                this.f31571I.setBackgroundColor(i);
            }
            int i2 = this.f31596o;
            if (i2 != -1) {
                this.f31571I.setLayoutParams(new RelativeLayout.LayoutParams(-1, i2));
            }
            int i3 = this.f31598q;
            if (i3 != -1) {
                this.f31566D.setTextColor(i3);
            }
            int i4 = this.f31599r;
            if (i4 != -1) {
                this.f31566D.setTextSize(0, i4);
            }
            List<String> list = this.f31605x;
            if (list != null && list.size() > 0) {
                this.f31566D.setText(this.f31605x.get(0));
                this.f31566D.setVisibility(0);
                this.f31571I.setVisibility(0);
                return;
            }
            return;
        }
        throw new RuntimeException("[Banner] --> The number of titles and images is different");
    }

    /* renamed from: g */
    private void m4064g() {
        int i = this.f31600s > 1 ? 0 : 8;
        switch (this.f31588g) {
            case 1:
                this.f31569G.setVisibility(i);
                return;
            case 2:
                this.f31568F.setVisibility(i);
                return;
            case 3:
                this.f31567E.setVisibility(i);
                m4067f();
                return;
            case 4:
                this.f31569G.setVisibility(i);
                m4067f();
                return;
            case 5:
                this.f31570H.setVisibility(i);
                m4067f();
                return;
            default:
                return;
        }
    }

    /* renamed from: h */
    private void m4061h() {
        this.f31607z.clear();
        int i = this.f31588g;
        if (i == 1 || i == 4 || i == 5) {
            m4058i();
        } else if (i == 3) {
            TextView textView = this.f31567E;
            textView.setText("1/" + this.f31600s);
        } else if (i == 2) {
            TextView textView2 = this.f31568F;
            textView2.setText("1/" + this.f31600s);
        }
    }

    private void setImageList(List<?> list) {
        Object obj;
        if (list == null || list.size() <= 0) {
            this.f31572J.setVisibility(0);
            Log.e(this.f31582a, "The image data set is empty.");
            return;
        }
        this.f31572J.setVisibility(8);
        m4061h();
        for (int i = 0; i <= this.f31600s + 1; i++) {
            View view = null;
            ImageLoaderInterface imageLoaderInterface = this.f31573K;
            if (imageLoaderInterface != null) {
                view = imageLoaderInterface.createImageView(this.f31564B);
            }
            if (view == null) {
                view = new ImageView(this.f31564B);
            }
            setScaleType(view);
            if (i == 0) {
                obj = list.get(this.f31600s - 1);
            } else if (i == this.f31600s + 1) {
                obj = list.get(0);
            } else {
                obj = list.get(i - 1);
            }
            this.f31607z.add(view);
            ImageLoaderInterface imageLoaderInterface2 = this.f31573K;
            if (imageLoaderInterface2 != null) {
                imageLoaderInterface2.displayImage(this.f31564B, obj, view);
            } else {
                Log.e(this.f31582a, "Please set images loader.");
            }
        }
    }

    private void setScaleType(View view) {
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            switch (this.f31604w) {
                case 0:
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    return;
                case 1:
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    return;
                case 2:
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    return;
                case 3:
                    imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    return;
                case 4:
                    imageView.setScaleType(ImageView.ScaleType.FIT_END);
                    return;
                case 5:
                    imageView.setScaleType(ImageView.ScaleType.FIT_START);
                    return;
                case 6:
                    imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                    return;
                case 7:
                    imageView.setScaleType(ImageView.ScaleType.MATRIX);
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: i */
    private void m4058i() {
        this.f31563A.clear();
        this.f31569G.removeAllViews();
        this.f31570H.removeAllViews();
        for (int i = 0; i < this.f31600s; i++) {
            ImageView imageView = new ImageView(this.f31564B);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f31584c, this.f31585d);
            int i2 = this.f31583b;
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
            if (i == 0) {
                imageView.setImageResource(this.f31593l);
            } else {
                imageView.setImageResource(this.f31594m);
            }
            this.f31563A.add(imageView);
            int i3 = this.f31588g;
            if (i3 == 1 || i3 == 4) {
                this.f31569G.addView(imageView, layoutParams);
            } else if (i3 == 5) {
                this.f31570H.addView(imageView, layoutParams);
            }
        }
    }

    /* renamed from: j */
    private void m4056j() {
        this.f31601t = 1;
        if (this.f31574L == null) {
            this.f31574L = new C5902a();
            this.f31565C.m31144a((ViewPager.AbstractC1085d) this);
        }
        this.f31565C.setAdapter(this.f31574L);
        this.f31565C.setFocusable(true);
        this.f31565C.setCurrentItem(1);
        int i = this.f31602u;
        if (i != -1) {
            this.f31569G.setGravity(i);
        }
        if (!this.f31592k || this.f31600s <= 1) {
            this.f31565C.setScrollable(false);
        } else {
            this.f31565C.setScrollable(true);
        }
        if (this.f31591j) {
            m4083b();
        }
    }

    /* renamed from: b */
    public void m4083b() {
        this.f31580R.m4020c(this.f31581S);
        this.f31580R.m4022b(this.f31581S, this.f31589h);
    }

    /* renamed from: c */
    public void m4077c() {
        this.f31580R.m4020c(this.f31581S);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f31591j) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                m4083b();
            } else if (action == 0) {
                m4077c();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h */
    public int m4060h(int i) {
        int i2 = this.f31600s;
        int i3 = (i - 1) % i2;
        return i3 < 0 ? i3 + i2 : i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.youth.banner.Banner$a */
    /* loaded from: classes2.dex */
    public class C5902a extends PagerAdapter {
        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public boolean mo4054a(View view, Object obj) {
            return view == obj;
        }

        C5902a() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: b */
        public int mo4051b() {
            return Banner.this.f31607z.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public Object mo4053a(ViewGroup viewGroup, final int i) {
            viewGroup.addView((View) Banner.this.f31607z.get(i));
            View view = (View) Banner.this.f31607z.get(i);
            if (Banner.this.f31577O != null) {
                view.setOnClickListener(new View.OnClickListener() { // from class: com.youth.banner.Banner.a.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Log.e(Banner.this.f31582a, "你正在使用旧版点击事件接口，下标是从1开始，为了体验请更换为setOnBannerListener，下标从0开始计算");
                        Banner.this.f31577O.m4050a(i);
                    }
                });
            }
            if (Banner.this.f31578P != null) {
                view.setOnClickListener(new View.OnClickListener() { // from class: com.youth.banner.Banner.a.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Banner.this.f31578P.mo4049a(Banner.this.m4060h(i));
                    }
                });
            }
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public void mo4052a(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
    /* renamed from: b */
    public void mo4082b(int i) {
        ViewPager.AbstractC1085d dVar = this.f31575M;
        if (dVar != null) {
            dVar.mo4082b(i);
        }
        switch (i) {
            case 0:
                int i2 = this.f31601t;
                if (i2 == 0) {
                    this.f31565C.mo6326a(this.f31600s, false);
                    return;
                } else if (i2 == this.f31600s + 1) {
                    this.f31565C.mo6326a(1, false);
                    return;
                } else {
                    return;
                }
            case 1:
                int i3 = this.f31601t;
                int i4 = this.f31600s;
                if (i3 == i4 + 1) {
                    this.f31565C.mo6326a(1, false);
                    return;
                } else if (i3 == 0) {
                    this.f31565C.mo6326a(i4, false);
                    return;
                } else {
                    return;
                }
            default:
                return;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
    /* renamed from: a */
    public void mo4095a(int i, float f, int i2) {
        ViewPager.AbstractC1085d dVar = this.f31575M;
        if (dVar != null) {
            dVar.mo4095a(m4060h(i), f, i2);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
    /* renamed from: a */
    public void mo4096a(int i) {
        this.f31601t = i;
        ViewPager.AbstractC1085d dVar = this.f31575M;
        if (dVar != null) {
            dVar.mo4096a(m4060h(i));
        }
        int i2 = this.f31588g;
        if (i2 == 1 || i2 == 4 || i2 == 5) {
            List<ImageView> list = this.f31563A;
            int i3 = this.f31600s;
            list.get(((this.f31603v - 1) + i3) % i3).setImageResource(this.f31594m);
            List<ImageView> list2 = this.f31563A;
            int i4 = this.f31600s;
            list2.get(((i - 1) + i4) % i4).setImageResource(this.f31593l);
            this.f31603v = i;
        }
        if (i == 0) {
            i = this.f31600s;
        }
        if (i > this.f31600s) {
            i = 1;
        }
        switch (this.f31588g) {
            case 1:
            default:
                return;
            case 2:
                TextView textView = this.f31568F;
                textView.setText(i + "/" + this.f31600s);
                return;
            case 3:
                TextView textView2 = this.f31567E;
                textView2.setText(i + "/" + this.f31600s);
                this.f31566D.setText(this.f31605x.get(i - 1));
                return;
            case 4:
                this.f31566D.setText(this.f31605x.get(i - 1));
                return;
            case 5:
                this.f31566D.setText(this.f31605x.get(i - 1));
                return;
        }
    }

    @Deprecated
    /* renamed from: a */
    public Banner m4091a(OnBannerClickListener aVar) {
        this.f31577O = aVar;
        return this;
    }

    /* renamed from: a */
    public Banner m4090a(OnBannerListener bVar) {
        this.f31578P = bVar;
        return this;
    }

    public void setOnPageChangeListener(ViewPager.AbstractC1085d dVar) {
        this.f31575M = dVar;
    }

    /* renamed from: d */
    public void m4073d() {
        this.f31580R.m4033a((Object) null);
    }
}
