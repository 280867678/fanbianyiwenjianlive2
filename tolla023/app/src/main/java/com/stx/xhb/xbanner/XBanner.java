package com.stx.xhb.xbanner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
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
import androidx.viewpager.widget.AbstractC0842a;
import androidx.viewpager.widget.ViewPager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.stx.xhb.xbanner.XBannerViewPager;
import com.stx.xhb.xbanner.p371h.AbstractC6668a;
import com.stx.xhb.xbanner.p372i.AbstractC6671c;
import com.stx.xhb.xbanner.p372i.EnumC6680k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class XBanner extends RelativeLayout implements XBannerViewPager.AbstractC6660a, ViewPager.AbstractC0835j {

    /* renamed from: a */
    private static final ImageView.ScaleType[] f26153a = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: A */
    private int f26154A;

    /* renamed from: B */
    private boolean f26155B;

    /* renamed from: C */
    private int f26156C;

    /* renamed from: D */
    private boolean f26157D;

    /* renamed from: G */
    private List<String> f26158G;

    /* renamed from: H */
    private int f26159H;

    /* renamed from: I */
    private AbstractC6657d f26160I;

    /* renamed from: J */
    private RelativeLayout.LayoutParams f26161J;

    /* renamed from: K */
    private boolean f26162K;

    /* renamed from: L */
    private TextView f26163L;

    /* renamed from: M */
    private Drawable f26164M;

    /* renamed from: N */
    private boolean f26165N;

    /* renamed from: O */
    private int f26166O;

    /* renamed from: P */
    private boolean f26167P;

    /* renamed from: Q */
    private boolean f26168Q;

    /* renamed from: R */
    private boolean f26169R;

    /* renamed from: S */
    private EnumC6680k f26170S;

    /* renamed from: T */
    private int f26171T;

    /* renamed from: U */
    private ImageView f26172U;

    /* renamed from: V */
    private boolean f26173V;

    /* renamed from: W */
    private int f26174W;

    /* renamed from: a0 */
    private int f26175a0;

    /* renamed from: b */
    private int f26176b;

    /* renamed from: b0 */
    private int f26177b0;

    /* renamed from: c */
    private float f26178c;

    /* renamed from: c0 */
    private boolean f26179c0;

    /* renamed from: d */
    private ViewPager.AbstractC0835j f26180d;

    /* renamed from: d0 */
    public int f26181d0;

    /* renamed from: e */
    private AbstractC6656c f26182e;

    /* renamed from: e0 */
    private int f26183e0;

    /* renamed from: f */
    private boolean f26184f;

    /* renamed from: f0 */
    private ImageView.ScaleType f26185f0;

    /* renamed from: g */
    private RunnableC6655b f26186g;

    /* renamed from: h */
    private LinearLayout f26187h;

    /* renamed from: i */
    private XBannerViewPager f26188i;

    /* renamed from: j */
    private int f26189j;

    /* renamed from: k */
    private int f26190k;

    /* renamed from: l */
    private int f26191l;

    /* renamed from: m */
    private List<?> f26192m;

    /* renamed from: n */
    private List<View> f26193n;

    /* renamed from: o */
    private List<View> f26194o;

    /* renamed from: p */
    private boolean f26195p;

    /* renamed from: q */
    private boolean f26196q;

    /* renamed from: r */
    private int f26197r;

    /* renamed from: s */
    private boolean f26198s;

    /* renamed from: t */
    private int f26199t;

    /* renamed from: u */
    private int f26200u;

    /* renamed from: v */
    private int f26201v;

    /* renamed from: w */
    private int f26202w;

    /* renamed from: x */
    private Drawable f26203x;

    /* renamed from: y */
    private RelativeLayout.LayoutParams f26204y;

    /* renamed from: z */
    private TextView f26205z;

    /* renamed from: com.stx.xhb.xbanner.XBanner$a */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC6654a implements View.OnTouchListener {
        View$OnTouchListenerC6654a() {
            XBanner.this = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return XBanner.this.f26188i.dispatchTouchEvent(motionEvent);
        }
    }

    /* renamed from: com.stx.xhb.xbanner.XBanner$b */
    /* loaded from: classes.dex */
    public static class RunnableC6655b implements Runnable {

        /* renamed from: a */
        private final WeakReference<XBanner> f26207a;

        private RunnableC6655b(XBanner xBanner) {
            this.f26207a = new WeakReference<>(xBanner);
        }

        /* synthetic */ RunnableC6655b(XBanner xBanner, View$OnTouchListenerC6654a view$OnTouchListenerC6654a) {
            this(xBanner);
        }

        @Override // java.lang.Runnable
        public void run() {
            XBanner xBanner = this.f26207a.get();
            if (xBanner != null) {
                if (xBanner.f26188i != null) {
                    xBanner.f26188i.setCurrentItem(xBanner.f26188i.getCurrentItem() + 1);
                }
                xBanner.m5005B();
            }
        }
    }

    /* renamed from: com.stx.xhb.xbanner.XBanner$c */
    /* loaded from: classes.dex */
    public interface AbstractC6656c {
        /* renamed from: a */
        void mo4977a(XBanner xBanner, Object obj, View view, int i);
    }

    /* renamed from: com.stx.xhb.xbanner.XBanner$d */
    /* loaded from: classes.dex */
    public interface AbstractC6657d {
        /* renamed from: a */
        void mo4976a(XBanner xBanner, Object obj, View view, int i);
    }

    /* renamed from: com.stx.xhb.xbanner.XBanner$e */
    /* loaded from: classes.dex */
    public class C6658e extends AbstractC0842a {

        /* renamed from: com.stx.xhb.xbanner.XBanner$e$a */
        /* loaded from: classes.dex */
        class C6659a extends AbstractView$OnClickListenerC6661a {

            /* renamed from: c */
            final /* synthetic */ int f26209c;

            C6659a(int i) {
                C6658e.this = r1;
                this.f26209c = i;
            }

            @Override // com.stx.xhb.xbanner.AbstractView$OnClickListenerC6661a
            /* renamed from: a */
            public void mo4969a(View view) {
                int m4989o = XBanner.this.m4989o(this.f26209c);
                AbstractC6656c abstractC6656c = XBanner.this.f26182e;
                XBanner xBanner = XBanner.this;
                abstractC6656c.mo4977a(xBanner, xBanner.f26192m.get(m4989o), view, m4989o);
            }
        }

        private C6658e() {
            XBanner.this = r1;
        }

        /* synthetic */ C6658e(XBanner xBanner, View$OnTouchListenerC6654a view$OnTouchListenerC6654a) {
            this();
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: b */
        public void mo4975b(ViewGroup viewGroup, int i, Object obj) {
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: e */
        public int mo4974e() {
            if (XBanner.this.f26195p) {
                return 1;
            }
            return (!XBanner.this.f26196q && !XBanner.this.f26169R) ? XBanner.this.getRealCount() : SubsamplingScaleImageView.TILE_SIZE_AUTO;
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: f */
        public int mo4973f(Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: j */
        public Object mo4972j(ViewGroup viewGroup, int i) {
            if (XBanner.this.getRealCount() == 0) {
                return null;
            }
            int realCount = i % XBanner.this.getRealCount();
            View view = (View) ((XBanner.this.f26194o.size() >= 3 || XBanner.this.f26193n == null) ? XBanner.this.f26194o.get(realCount) : XBanner.this.f26193n.get(i % XBanner.this.f26193n.size()));
            view.setTag(Integer.valueOf(i));
            if (viewGroup.equals(view.getParent())) {
                viewGroup.removeView(view);
            }
            if (XBanner.this.f26182e != null && XBanner.this.f26192m.size() != 0) {
                view.setOnClickListener(new C6659a(realCount));
            }
            if (XBanner.this.f26160I != null && XBanner.this.f26192m.size() != 0) {
                AbstractC6657d abstractC6657d = XBanner.this.f26160I;
                XBanner xBanner = XBanner.this;
                abstractC6657d.mo4976a(xBanner, xBanner.f26192m.get(realCount), view, realCount);
            }
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            viewGroup.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: k */
        public boolean mo4971k(View view, Object obj) {
            return view == obj;
        }
    }

    public XBanner(Context context) {
        this(context, null);
    }

    public XBanner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public XBanner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26195p = false;
        this.f26196q = true;
        this.f26197r = 5000;
        this.f26198s = true;
        this.f26199t = 0;
        this.f26200u = 1;
        this.f26155B = true;
        this.f26159H = 12;
        this.f26162K = false;
        this.f26165N = false;
        this.f26166O = IjkMediaCodecInfo.RANK_MAX;
        this.f26167P = false;
        this.f26168Q = true;
        this.f26169R = false;
        this.f26171T = -1;
        this.f26181d0 = 0;
        this.f26183e0 = -1;
        this.f26185f0 = ImageView.ScaleType.FIT_XY;
        m4988p(context);
        m4987q(context, attributeSet);
        m4985s();
    }

    /* renamed from: A */
    private void m5006A() {
        if (this.f26171T == -1 || this.f26172U != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.f26172U = imageView;
        imageView.setScaleType(this.f26185f0);
        this.f26172U.setImageResource(this.f26171T);
        addView(this.f26172U, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* renamed from: D */
    private void m5003D(int i) {
        List<String> list;
        TextView textView;
        String str;
        TextView textView2;
        List<?> list2;
        if (((this.f26187h != null) & (this.f26192m != null)) && getRealCount() > 1) {
            int i2 = 0;
            while (i2 < this.f26187h.getChildCount()) {
                ((ImageView) this.f26187h.getChildAt(i2)).setImageResource(i2 == i ? this.f26202w : this.f26201v);
                this.f26187h.getChildAt(i2).requestLayout();
                i2++;
            }
        }
        if (this.f26205z == null || (list2 = this.f26192m) == null || list2.size() == 0 || !(this.f26192m.get(0) instanceof AbstractC6668a)) {
            if (this.f26205z != null && (list = this.f26158G) != null && !list.isEmpty()) {
                textView = this.f26205z;
                str = this.f26158G.get(i);
            }
            textView2 = this.f26163L;
            if (textView2 != null || this.f26194o == null) {
            }
            if (!this.f26165N && this.f26195p) {
                return;
            }
            textView2.setText(String.valueOf((i + 1) + "/" + this.f26194o.size()));
            return;
        }
        textView = this.f26205z;
        str = ((AbstractC6668a) this.f26192m.get(i)).getXBannerTitle();
        textView.setText(str);
        textView2 = this.f26163L;
        if (textView2 != null) {
        }
    }

    /* renamed from: o */
    public int m4989o(int i) {
        if (this.f26183e0 == 0 && i > getBannerCurrentItem()) {
            i--;
        } else if (this.f26183e0 == 0 && getBannerCurrentItem() == getRealCount() - 1) {
            i = getBannerCurrentItem();
        }
        if (i != getBannerCurrentItem()) {
            if (i == 0 && getBannerCurrentItem() == getRealCount() - 1) {
                setBannerCurrentItem(i);
            } else {
                m4980x(i, true);
            }
        }
        return i;
    }

    /* renamed from: p */
    private void m4988p(Context context) {
        this.f26186g = new RunnableC6655b(this, null);
        this.f26189j = C6667g.m4968a(context, 3.0f);
        this.f26190k = C6667g.m4968a(context, 6.0f);
        this.f26191l = C6667g.m4968a(context, 10.0f);
        this.f26174W = C6667g.m4968a(context, 30.0f);
        this.f26175a0 = C6667g.m4968a(context, 10.0f);
        this.f26177b0 = C6667g.m4968a(context, 10.0f);
        this.f26156C = C6667g.m4965d(context, 10.0f);
        this.f26170S = EnumC6680k.Default;
        this.f26154A = -1;
        this.f26203x = new ColorDrawable(Color.parseColor("#44aaaaaa"));
    }

    /* renamed from: q */
    private void m4987q(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6665e.f26223a);
        if (obtainStyledAttributes != null) {
            this.f26196q = obtainStyledAttributes.getBoolean(C6665e.f26229g, true);
            this.f26169R = obtainStyledAttributes.getBoolean(C6665e.f26232j, false);
            this.f26167P = obtainStyledAttributes.getBoolean(C6665e.f26236n, false);
            this.f26197r = obtainStyledAttributes.getInteger(C6665e.f26225c, 5000);
            this.f26155B = obtainStyledAttributes.getBoolean(C6665e.f26248z, true);
            this.f26200u = obtainStyledAttributes.getInt(C6665e.f26247y, 1);
            this.f26191l = obtainStyledAttributes.getDimensionPixelSize(C6665e.f26240r, this.f26191l);
            this.f26189j = obtainStyledAttributes.getDimensionPixelSize(C6665e.f26242t, this.f26189j);
            this.f26190k = obtainStyledAttributes.getDimensionPixelSize(C6665e.f26245w, this.f26190k);
            this.f26159H = obtainStyledAttributes.getInt(C6665e.f26241s, 12);
            this.f26203x = obtainStyledAttributes.getDrawable(C6665e.f26246x);
            this.f26201v = obtainStyledAttributes.getResourceId(C6665e.f26243u, C6662b.f26215a);
            this.f26202w = obtainStyledAttributes.getResourceId(C6665e.f26244v, C6662b.f26216b);
            this.f26154A = obtainStyledAttributes.getColor(C6665e.f26219A, this.f26154A);
            this.f26156C = obtainStyledAttributes.getDimensionPixelSize(C6665e.f26220B, this.f26156C);
            this.f26162K = obtainStyledAttributes.getBoolean(C6665e.f26234l, this.f26162K);
            this.f26164M = obtainStyledAttributes.getDrawable(C6665e.f26237o);
            this.f26165N = obtainStyledAttributes.getBoolean(C6665e.f26233k, this.f26165N);
            this.f26166O = obtainStyledAttributes.getInt(C6665e.f26238p, this.f26166O);
            this.f26171T = obtainStyledAttributes.getResourceId(C6665e.f26239q, this.f26171T);
            this.f26173V = obtainStyledAttributes.getBoolean(C6665e.f26230h, false);
            this.f26174W = obtainStyledAttributes.getDimensionPixelSize(C6665e.f26227e, this.f26174W);
            this.f26175a0 = obtainStyledAttributes.getDimensionPixelSize(C6665e.f26228f, this.f26175a0);
            this.f26177b0 = obtainStyledAttributes.getDimensionPixelSize(C6665e.f26222D, this.f26177b0);
            this.f26179c0 = obtainStyledAttributes.getBoolean(C6665e.f26231i, false);
            this.f26157D = obtainStyledAttributes.getBoolean(C6665e.f26235m, false);
            this.f26181d0 = obtainStyledAttributes.getDimensionPixelSize(C6665e.f26226d, this.f26181d0);
            this.f26184f = obtainStyledAttributes.getBoolean(C6665e.f26221C, false);
            int i = obtainStyledAttributes.getInt(C6665e.f26224b, -1);
            if (i >= 0) {
                ImageView.ScaleType[] scaleTypeArr = f26153a;
                if (i < scaleTypeArr.length) {
                    this.f26185f0 = scaleTypeArr[i];
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f26173V) {
            this.f26170S = EnumC6680k.Scale;
        }
    }

    /* renamed from: r */
    private void m4986r() {
        TextView textView;
        LinearLayout linearLayout = this.f26187h;
        int i = 0;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            if (getRealCount() > 0 && (this.f26165N || !this.f26195p)) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 16;
                int i2 = this.f26189j;
                int i3 = this.f26190k;
                layoutParams.setMargins(i2, i3, i2, i3);
                for (int i4 = 0; i4 < getRealCount(); i4++) {
                    ImageView imageView = new ImageView(getContext());
                    imageView.setLayoutParams(layoutParams);
                    int i5 = this.f26201v;
                    if (i5 != 0 && this.f26202w != 0) {
                        imageView.setImageResource(i5);
                    }
                    this.f26187h.addView(imageView);
                }
            }
        }
        if (this.f26163L != null) {
            if (getRealCount() <= 0 || (!this.f26165N && this.f26195p)) {
                textView = this.f26163L;
                i = 8;
            } else {
                textView = this.f26163L;
            }
            textView.setVisibility(i);
        }
    }

    /* renamed from: s */
    private void m4985s() {
        View view;
        RelativeLayout.LayoutParams layoutParams;
        int i;
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        int i2 = Build.VERSION.SDK_INT;
        Drawable drawable = this.f26203x;
        if (i2 >= 16) {
            relativeLayout.setBackground(drawable);
        } else {
            relativeLayout.setBackgroundDrawable(drawable);
        }
        int i3 = this.f26191l;
        int i4 = this.f26190k;
        relativeLayout.setPadding(i3, i4, i3, i4);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        this.f26161J = layoutParams2;
        layoutParams2.addRule(this.f26159H);
        if (this.f26173V) {
            RelativeLayout.LayoutParams layoutParams3 = this.f26161J;
            int i5 = this.f26174W;
            layoutParams3.setMargins(i5, 0, i5, this.f26175a0);
        }
        addView(relativeLayout, this.f26161J);
        this.f26204y = new RelativeLayout.LayoutParams(-2, -2);
        if (this.f26162K) {
            TextView textView = new TextView(getContext());
            this.f26163L = textView;
            textView.setId(C6663c.f26217a);
            this.f26163L.setGravity(17);
            this.f26163L.setSingleLine(true);
            this.f26163L.setEllipsize(TextUtils.TruncateAt.END);
            this.f26163L.setTextColor(this.f26154A);
            this.f26163L.setTextSize(0, this.f26156C);
            this.f26163L.setVisibility(4);
            Drawable drawable2 = this.f26164M;
            if (drawable2 != null) {
                if (i2 >= 16) {
                    this.f26163L.setBackground(drawable2);
                } else {
                    this.f26163L.setBackgroundDrawable(drawable2);
                }
            }
            view = this.f26163L;
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.f26187h = linearLayout;
            linearLayout.setOrientation(0);
            this.f26187h.setId(C6663c.f26217a);
            view = this.f26187h;
        }
        relativeLayout.addView(view, this.f26204y);
        LinearLayout linearLayout2 = this.f26187h;
        if (linearLayout2 != null) {
            if (this.f26155B) {
                linearLayout2.setVisibility(0);
            } else {
                linearLayout2.setVisibility(8);
            }
        }
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(15);
        if (this.f26157D) {
            TextView textView2 = new TextView(getContext());
            this.f26205z = textView2;
            textView2.setGravity(16);
            this.f26205z.setSingleLine(true);
            if (this.f26167P) {
                this.f26205z.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                this.f26205z.setMarqueeRepeatLimit(3);
                this.f26205z.setSelected(true);
            } else {
                this.f26205z.setEllipsize(TextUtils.TruncateAt.END);
            }
            this.f26205z.setTextColor(this.f26154A);
            this.f26205z.setTextSize(0, this.f26156C);
            relativeLayout.addView(this.f26205z, layoutParams4);
        }
        int i6 = this.f26200u;
        if (1 != i6) {
            if (i6 == 0) {
                this.f26204y.addRule(9);
                TextView textView3 = this.f26205z;
                if (textView3 != null) {
                    textView3.setGravity(21);
                }
                layoutParams4.addRule(1, C6663c.f26217a);
            } else if (2 == i6) {
                layoutParams = this.f26204y;
                i = 11;
            }
            m5006A();
        }
        layoutParams = this.f26204y;
        i = 14;
        layoutParams.addRule(i);
        layoutParams4.addRule(0, C6663c.f26217a);
        m5006A();
    }

    /* renamed from: t */
    private void m4984t() {
        XBannerViewPager xBannerViewPager = this.f26188i;
        if (xBannerViewPager != null && equals(xBannerViewPager.getParent())) {
            removeView(this.f26188i);
            this.f26188i = null;
        }
        XBannerViewPager xBannerViewPager2 = new XBannerViewPager(getContext());
        this.f26188i = xBannerViewPager2;
        xBannerViewPager2.setAdapter(new C6658e(this, null));
        this.f26188i.addOnPageChangeListener(this);
        this.f26188i.setOverScrollMode(this.f26199t);
        this.f26188i.setIsAllowUserScroll(this.f26198s);
        this.f26188i.setPageTransformer(true, AbstractC6671c.m4963b(this.f26170S));
        setPageChangeDuration(this.f26166O);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 0, 0, this.f26181d0);
        if (this.f26173V) {
            this.f26188i.setPageMargin(this.f26177b0);
            this.f26188i.setClipChildren(this.f26184f);
            setClipChildren(false);
            int i = this.f26174W;
            int i2 = this.f26175a0;
            layoutParams.setMargins(i, i2, i, this.f26181d0 + i2);
            setOnTouchListener(new View$OnTouchListenerC6654a());
        }
        addView(this.f26188i, 0, layoutParams);
        if (!this.f26195p && this.f26196q && getRealCount() != 0) {
            this.f26188i.setAutoPlayDelegate(this);
            this.f26188i.setCurrentItem(1073741823 - (1073741823 % getRealCount()), false);
            m5005B();
            return;
        }
        if (this.f26169R && getRealCount() != 0) {
            this.f26188i.setCurrentItem(1073741823 - (1073741823 % getRealCount()), false);
        }
        m5003D(0);
    }

    /* renamed from: v */
    private void m4982v() {
        m5004C();
        if (!this.f26168Q && this.f26196q && this.f26188i != null && getRealCount() > 0 && this.f26178c != 0.0f) {
            XBannerViewPager xBannerViewPager = this.f26188i;
            xBannerViewPager.setCurrentItem(xBannerViewPager.getCurrentItem() - 1, false);
            XBannerViewPager xBannerViewPager2 = this.f26188i;
            xBannerViewPager2.setCurrentItem(xBannerViewPager2.getCurrentItem() + 1, false);
        }
        this.f26168Q = false;
    }

    /* renamed from: w */
    private void m4981w() {
        ImageView imageView = this.f26172U;
        if (imageView == null || !equals(imageView.getParent())) {
            return;
        }
        removeView(this.f26172U);
        this.f26172U = null;
    }

    /* renamed from: z */
    private void m4978z(List<View> list, List<? extends AbstractC6668a> list2) {
        boolean z = false;
        if (this.f26196q && list.size() < 3 && this.f26193n == null) {
            this.f26196q = false;
        }
        if (!this.f26179c0 && list.size() < 3) {
            this.f26173V = false;
        }
        this.f26192m = list2;
        this.f26194o = list;
        if (list2.size() <= 1) {
            z = true;
        }
        this.f26195p = z;
        m4986r();
        m4984t();
        m4981w();
        if (!list2.isEmpty()) {
            m4981w();
        } else {
            m5006A();
        }
    }

    /* renamed from: B */
    public void m5005B() {
        m5004C();
        if (this.f26196q) {
            postDelayed(this.f26186g, this.f26197r);
        }
    }

    /* renamed from: C */
    public void m5004C() {
        RunnableC6655b runnableC6655b = this.f26186g;
        if (runnableC6655b != null) {
            removeCallbacks(runnableC6655b);
        }
    }

    @Override // com.stx.xhb.xbanner.XBannerViewPager.AbstractC6660a
    /* renamed from: a */
    public void mo4970a(float f) {
        XBannerViewPager xBannerViewPager;
        int i;
        if (this.f26176b >= this.f26188i.getCurrentItem() ? this.f26176b != this.f26188i.getCurrentItem() || (f >= -400.0f && (this.f26178c <= 0.3f || f >= 400.0f)) : f > 400.0f || (this.f26178c < 0.7f && f > -400.0f)) {
            xBannerViewPager = this.f26188i;
            i = this.f26176b;
        } else {
            xBannerViewPager = this.f26188i;
            i = this.f26176b + 1;
        }
        xBannerViewPager.setBannerCurrentItemInternal(i, true);
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: b */
    public void mo5002b(int i, float f, int i2) {
        List<String> list;
        TextView textView;
        String str;
        TextView textView2;
        String str2;
        List<?> list2;
        this.f26176b = i;
        this.f26178c = f;
        if (this.f26205z == null || (list2 = this.f26192m) == null || list2.size() == 0 || !(this.f26192m.get(0) instanceof AbstractC6668a)) {
            if (this.f26205z != null && (list = this.f26158G) != null && !list.isEmpty()) {
                if (f > 0.5d) {
                    textView2 = this.f26205z;
                    List<String> list3 = this.f26158G;
                    str2 = list3.get((i + 1) % list3.size());
                    textView2.setText(str2);
                    this.f26205z.setAlpha(f);
                } else {
                    textView = this.f26205z;
                    List<String> list4 = this.f26158G;
                    str = list4.get(i % list4.size());
                    textView.setText(str);
                    this.f26205z.setAlpha(1.0f - f);
                }
            }
        } else if (f > 0.5d) {
            textView2 = this.f26205z;
            List<?> list5 = this.f26192m;
            str2 = ((AbstractC6668a) list5.get((i + 1) % list5.size())).getXBannerTitle();
            textView2.setText(str2);
            this.f26205z.setAlpha(f);
        } else {
            textView = this.f26205z;
            List<?> list6 = this.f26192m;
            str = ((AbstractC6668a) list6.get(i % list6.size())).getXBannerTitle();
            textView.setText(str);
            this.f26205z.setAlpha(1.0f - f);
        }
        if (this.f26180d == null || getRealCount() == 0) {
            return;
        }
        this.f26180d.mo5002b(i % getRealCount(), f, i2);
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: c */
    public void mo5001c(int i) {
        ViewPager.AbstractC0835j abstractC0835j = this.f26180d;
        if (abstractC0835j != null) {
            abstractC0835j.mo5001c(i);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: d */
    public void mo5000d(int i) {
        if (getRealCount() == 0) {
            return;
        }
        int realCount = i % getRealCount();
        m5003D(realCount);
        ViewPager.AbstractC0835j abstractC0835j = this.f26180d;
        if (abstractC0835j == null) {
            return;
        }
        abstractC0835j.mo5000d(realCount);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
        if (r0 != 4) goto L31;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f26196q) {
            if ((!this.f26195p) & (this.f26188i != null)) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 3) {
                        }
                    } else if (this.f26173V && this.f26183e0 == 0) {
                        m4980x(getBannerCurrentItem() - 1, true);
                    }
                    m5005B();
                } else {
                    if (motionEvent.getX() < this.f26188i.getX()) {
                        this.f26183e0 = 0;
                    } else {
                        this.f26183e0 = 1;
                    }
                    float rawX = motionEvent.getRawX();
                    int left = this.f26188i.getLeft();
                    if (rawX >= left && rawX < C6667g.m4967b(getContext()) - left) {
                        m5004C();
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getBannerCurrentItem() {
        List<?> list;
        if (this.f26188i == null || (list = this.f26192m) == null || list.size() == 0) {
            return -1;
        }
        return this.f26188i.getCurrentItem() % getRealCount();
    }

    public int getRealCount() {
        List<View> list = this.f26194o;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public XBannerViewPager getViewPager() {
        return this.f26188i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m5005B();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m4982v();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            m5005B();
        } else if (8 != i && 4 != i) {
        } else {
            m4982v();
        }
    }

    public void setAllowUserScrollable(boolean z) {
        this.f26198s = z;
        XBannerViewPager xBannerViewPager = this.f26188i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setIsAllowUserScroll(z);
        }
    }

    public void setAutoPalyTime(int i) {
        this.f26197r = i;
    }

    public void setAutoPlayAble(boolean z) {
        this.f26196q = z;
        m5004C();
        XBannerViewPager xBannerViewPager = this.f26188i;
        if (xBannerViewPager == null || xBannerViewPager.getAdapter() == null) {
            return;
        }
        this.f26188i.getAdapter().m23881l();
    }

    public void setBannerCurrentItem(int i) {
        m4980x(i, false);
    }

    public void setBannerData(List<? extends AbstractC6668a> list) {
        m4979y(C6664d.f26218a, list);
    }

    public void setCustomPageTransformer(ViewPager.AbstractC0836k abstractC0836k) {
        XBannerViewPager xBannerViewPager;
        if (abstractC0836k == null || (xBannerViewPager = this.f26188i) == null) {
            return;
        }
        xBannerViewPager.setPageTransformer(true, abstractC0836k);
    }

    public void setHandLoop(boolean z) {
        this.f26169R = z;
    }

    public void setIsClipChildrenMode(boolean z) {
        this.f26173V = z;
    }

    public void setOnItemClickListener(AbstractC6656c abstractC6656c) {
        this.f26182e = abstractC6656c;
    }

    public void setOnPageChangeListener(ViewPager.AbstractC0835j abstractC0835j) {
        this.f26180d = abstractC0835j;
    }

    public void setPageChangeDuration(int i) {
        XBannerViewPager xBannerViewPager = this.f26188i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setScrollDuration(i);
        }
    }

    public void setPageTransformer(EnumC6680k enumC6680k) {
        this.f26170S = enumC6680k;
        if (this.f26188i != null) {
            m4984t();
            List<View> list = this.f26193n;
            if (list == null) {
                list = this.f26194o;
            }
            C6667g.m4966c(list);
        }
    }

    public void setPointContainerPosition(int i) {
        int i2 = 12;
        if (12 != i) {
            i2 = 10;
            if (10 != i) {
                return;
            }
        }
        this.f26161J.addRule(i2);
    }

    public void setPointPosition(int i) {
        RelativeLayout.LayoutParams layoutParams;
        int i2;
        if (1 == i) {
            layoutParams = this.f26204y;
            i2 = 14;
        } else if (i == 0) {
            layoutParams = this.f26204y;
            i2 = 9;
        } else if (2 != i) {
            return;
        } else {
            layoutParams = this.f26204y;
            i2 = 11;
        }
        layoutParams.addRule(i2);
    }

    public void setPointsIsVisible(boolean z) {
        LinearLayout linearLayout = this.f26187h;
        if (linearLayout != null) {
            linearLayout.setVisibility(z ? 0 : 8);
        }
    }

    public void setShowIndicatorOnlyOne(boolean z) {
        this.f26165N = z;
    }

    public void setSlideScrollMode(int i) {
        this.f26199t = i;
        XBannerViewPager xBannerViewPager = this.f26188i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setOverScrollMode(i);
        }
    }

    public void setViewPagerClipChildren(boolean z) {
        this.f26184f = z;
        XBannerViewPager xBannerViewPager = this.f26188i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setClipChildren(z);
        }
    }

    public void setViewPagerMargin(int i) {
        this.f26177b0 = i;
        XBannerViewPager xBannerViewPager = this.f26188i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setPageMargin(C6667g.m4968a(getContext(), i));
        }
    }

    @Deprecated
    public void setmAdapter(AbstractC6657d abstractC6657d) {
        this.f26160I = abstractC6657d;
    }

    /* renamed from: u */
    public void m4983u(AbstractC6657d abstractC6657d) {
        this.f26160I = abstractC6657d;
    }

    /* renamed from: x */
    public void m4980x(int i, boolean z) {
        if (this.f26188i == null || this.f26192m == null) {
            return;
        }
        if (i > getRealCount() - 1) {
            return;
        }
        if (!this.f26196q && !this.f26169R) {
            this.f26188i.setCurrentItem(i, z);
            return;
        }
        int currentItem = this.f26188i.getCurrentItem();
        int realCount = i - (currentItem % getRealCount());
        if (realCount < 0) {
            for (int i2 = -1; i2 >= realCount; i2--) {
                this.f26188i.setCurrentItem(currentItem + i2, z);
            }
        } else if (realCount > 0) {
            for (int i3 = 1; i3 <= realCount; i3++) {
                this.f26188i.setCurrentItem(currentItem + i3, z);
            }
        }
        if (!this.f26196q) {
            return;
        }
        m5005B();
    }

    /* renamed from: y */
    public void m4979y(int i, List<? extends AbstractC6668a> list) {
        this.f26194o = new ArrayList();
        if (list == null) {
            list = new ArrayList<>();
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f26194o.add(View.inflate(getContext(), i, null));
        }
        if (this.f26194o.isEmpty()) {
            this.f26196q = false;
            this.f26173V = false;
        }
        if ((this.f26196q && this.f26194o.size() < 3) || (this.f26169R && this.f26194o.size() < 3)) {
            ArrayList arrayList = new ArrayList(this.f26194o);
            this.f26193n = arrayList;
            arrayList.add(View.inflate(getContext(), i, null));
            if (this.f26193n.size() == 2) {
                this.f26193n.add(View.inflate(getContext(), i, null));
            }
        }
        m4978z(this.f26194o, list);
    }
}
