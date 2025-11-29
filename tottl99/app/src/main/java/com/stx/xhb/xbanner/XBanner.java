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
import androidx.viewpager.widget.AbstractC0817a;
import androidx.viewpager.widget.ViewPager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.stx.xhb.xbanner.XBannerViewPager;
import com.stx.xhb.xbanner.p367h.AbstractC6299a;
import com.stx.xhb.xbanner.p368i.AbstractC6302c;
import com.stx.xhb.xbanner.p368i.EnumC6311k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class XBanner extends RelativeLayout implements XBannerViewPager.AbstractC6291a, ViewPager.AbstractC0811j {

    /* renamed from: a */
    private static final ImageView.ScaleType[] f23238a = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: A */
    private int f23239A;

    /* renamed from: B */
    private boolean f23240B;

    /* renamed from: C */
    private int f23241C;

    /* renamed from: D */
    private boolean f23242D;

    /* renamed from: G */
    private List<String> f23243G;

    /* renamed from: H */
    private int f23244H;

    /* renamed from: I */
    private AbstractC6288d f23245I;

    /* renamed from: J */
    private RelativeLayout.LayoutParams f23246J;

    /* renamed from: K */
    private boolean f23247K;

    /* renamed from: L */
    private TextView f23248L;

    /* renamed from: M */
    private Drawable f23249M;

    /* renamed from: N */
    private boolean f23250N;

    /* renamed from: O */
    private int f23251O;

    /* renamed from: P */
    private boolean f23252P;

    /* renamed from: Q */
    private boolean f23253Q;

    /* renamed from: R */
    private boolean f23254R;

    /* renamed from: S */
    private EnumC6311k f23255S;

    /* renamed from: T */
    private int f23256T;

    /* renamed from: U */
    private ImageView f23257U;

    /* renamed from: V */
    private boolean f23258V;

    /* renamed from: W */
    private int f23259W;

    /* renamed from: a0 */
    private int f23260a0;

    /* renamed from: b */
    private int f23261b;

    /* renamed from: b0 */
    private int f23262b0;

    /* renamed from: c */
    private float f23263c;

    /* renamed from: c0 */
    private boolean f23264c0;

    /* renamed from: d */
    private ViewPager.AbstractC0811j f23265d;

    /* renamed from: d0 */
    public int f23266d0;

    /* renamed from: e */
    private AbstractC6287c f23267e;

    /* renamed from: e0 */
    private int f23268e0;

    /* renamed from: f */
    private boolean f23269f;

    /* renamed from: f0 */
    private ImageView.ScaleType f23270f0;

    /* renamed from: g */
    private RunnableC6286b f23271g;

    /* renamed from: h */
    private LinearLayout f23272h;

    /* renamed from: i */
    private XBannerViewPager f23273i;

    /* renamed from: j */
    private int f23274j;

    /* renamed from: k */
    private int f23275k;

    /* renamed from: l */
    private int f23276l;

    /* renamed from: m */
    private List<?> f23277m;

    /* renamed from: n */
    private List<View> f23278n;

    /* renamed from: o */
    private List<View> f23279o;

    /* renamed from: p */
    private boolean f23280p;

    /* renamed from: q */
    private boolean f23281q;

    /* renamed from: r */
    private int f23282r;

    /* renamed from: s */
    private boolean f23283s;

    /* renamed from: t */
    private int f23284t;

    /* renamed from: u */
    private int f23285u;

    /* renamed from: v */
    private int f23286v;

    /* renamed from: w */
    private int f23287w;

    /* renamed from: x */
    private Drawable f23288x;

    /* renamed from: y */
    private RelativeLayout.LayoutParams f23289y;

    /* renamed from: z */
    private TextView f23290z;

    /* renamed from: com.stx.xhb.xbanner.XBanner$a */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC6285a implements View.OnTouchListener {
        View$OnTouchListenerC6285a() {
            XBanner.this = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return XBanner.this.f23273i.dispatchTouchEvent(motionEvent);
        }
    }

    /* renamed from: com.stx.xhb.xbanner.XBanner$b */
    /* loaded from: classes.dex */
    public static class RunnableC6286b implements Runnable {

        /* renamed from: a */
        private final WeakReference<XBanner> f23292a;

        private RunnableC6286b(XBanner xBanner) {
            this.f23292a = new WeakReference<>(xBanner);
        }

        /* synthetic */ RunnableC6286b(XBanner xBanner, View$OnTouchListenerC6285a view$OnTouchListenerC6285a) {
            this(xBanner);
        }

        @Override // java.lang.Runnable
        public void run() {
            XBanner xBanner = this.f23292a.get();
            if (xBanner != null) {
                if (xBanner.f23273i != null) {
                    xBanner.f23273i.setCurrentItem(xBanner.f23273i.getCurrentItem() + 1);
                }
                xBanner.mo23191B();
            }
        }
    }

    /* renamed from: com.stx.xhb.xbanner.XBanner$c */
    /* loaded from: classes.dex */
    public interface AbstractC6287c {
        /* renamed from: a */
        void mo19343a(XBanner xBanner, Object obj, View view, int i);
    }

    /* renamed from: com.stx.xhb.xbanner.XBanner$d */
    /* loaded from: classes.dex */
    public interface AbstractC6288d {
        /* renamed from: a */
        void mo19346a(XBanner xBanner, Object obj, View view, int i);
    }

    /* renamed from: com.stx.xhb.xbanner.XBanner$e */
    /* loaded from: classes.dex */
    public class C6289e extends AbstractC0817a {

        /* renamed from: com.stx.xhb.xbanner.XBanner$e$a */
        /* loaded from: classes.dex */
        class C6290a extends AbstractView$OnClickListenerC6292a {

            /* renamed from: c */
            final /* synthetic */ int f23294c;

            C6290a(int i) {
                C6289e.this = r1;
                this.f23294c = i;
            }

            @Override // com.stx.xhb.xbanner.AbstractView$OnClickListenerC6292a
            /* renamed from: a */
            public void mo23226a(View view) {
                int m27176o = XBanner.this.m27176o(this.f23294c);
                AbstractC6287c abstractC6287c = XBanner.this.f23267e;
                XBanner xBanner = XBanner.this;
                abstractC6287c.mo19343a(xBanner, xBanner.f23277m.get(m27176o), view, m27176o);
            }
        }

        private C6289e() {
            XBanner.this = r1;
        }

        /* synthetic */ C6289e(XBanner xBanner, View$OnTouchListenerC6285a view$OnTouchListenerC6285a) {
            this();
        }

        @Override // androidx.viewpager.widget.AbstractC0817a
        /* renamed from: b */
        public void mo3440b(ViewGroup viewGroup, int i, Object obj) {
        }

        @Override // androidx.viewpager.widget.AbstractC0817a
        /* renamed from: e */
        public int mo4931e() {
            if (XBanner.this.f23280p) {
                return 1;
            }
            return (!XBanner.this.f23281q && !XBanner.this.f23254R) ? XBanner.this.getRealCount() : SubsamplingScaleImageView.TILE_SIZE_AUTO;
        }

        @Override // androidx.viewpager.widget.AbstractC0817a
        /* renamed from: f */
        public int mo4932f(Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.AbstractC0817a
        /* renamed from: j */
        public Object mo3442j(ViewGroup viewGroup, int i) {
            if (XBanner.this.getRealCount() == 0) {
                return null;
            }
            int realCount = i % XBanner.this.getRealCount();
            View view = (View) ((XBanner.this.f23279o.size() >= 3 || XBanner.this.f23278n == null) ? XBanner.this.f23279o.get(realCount) : XBanner.this.f23278n.get(i % XBanner.this.f23278n.size()));
            view.setTag(Integer.valueOf(i));
            if (viewGroup.equals(view.getParent())) {
                viewGroup.removeView(view);
            }
            if (XBanner.this.f23267e != null && XBanner.this.f23277m.size() != 0) {
                view.setOnClickListener(new C6290a(realCount));
            }
            if (XBanner.this.f23245I != null && XBanner.this.f23277m.size() != 0) {
                AbstractC6288d abstractC6288d = XBanner.this.f23245I;
                XBanner xBanner = XBanner.this;
                abstractC6288d.mo19346a(xBanner, xBanner.f23277m.get(realCount), view, realCount);
            }
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            viewGroup.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.AbstractC0817a
        /* renamed from: k */
        public boolean mo3443k(View view, Object obj) {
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
        this.f23280p = false;
        this.f23281q = true;
        this.f23282r = 5000;
        this.f23283s = true;
        this.f23284t = 0;
        this.f23285u = 1;
        this.f23240B = true;
        this.f23244H = 12;
        this.f23247K = false;
        this.f23250N = false;
        this.f23251O = IjkMediaCodecInfo.RANK_MAX;
        this.f23252P = false;
        this.f23253Q = true;
        this.f23254R = false;
        this.f23256T = -1;
        this.f23266d0 = 0;
        this.f23268e0 = -1;
        this.f23270f0 = ImageView.ScaleType.FIT_XY;
        m27177p(context);
        m27178q(context, attributeSet);
        m27180s();
    }

    /* renamed from: A */
    private void m27164A() {
        if (this.f23256T == -1 || this.f23257U != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.f23257U = imageView;
        imageView.setScaleType(this.f23270f0);
        this.f23257U.setImageResource(this.f23256T);
        addView(this.f23257U, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* renamed from: D */
    private void m27165D(int i) {
        List<String> list;
        TextView textView;
        String str;
        TextView textView2;
        List<?> list2;
        if (((this.f23272h != null) & (this.f23277m != null)) && getRealCount() > 1) {
            int i2 = 0;
            while (i2 < this.f23272h.getChildCount()) {
                ((ImageView) this.f23272h.getChildAt(i2)).setImageResource(i2 == i ? this.f23287w : this.f23286v);
                this.f23272h.getChildAt(i2).requestLayout();
                i2++;
            }
        }
        if (this.f23290z == null || (list2 = this.f23277m) == null || list2.size() == 0 || !(this.f23277m.get(0) instanceof AbstractC6299a)) {
            if (this.f23290z != null && (list = this.f23243G) != null && !list.isEmpty()) {
                textView = this.f23290z;
                str = this.f23243G.get(i);
            }
            textView2 = this.f23248L;
            if (textView2 != null || this.f23279o == null) {
            }
            if (!this.f23250N && this.f23280p) {
                return;
            }
            textView2.setText(String.valueOf((i + 1) + "/" + this.f23279o.size()));
            return;
        }
        textView = this.f23290z;
        str = ((AbstractC6299a) this.f23277m.get(i)).getXBannerTitle();
        textView.setText(str);
        textView2 = this.f23248L;
        if (textView2 != null) {
        }
    }

    /* renamed from: o */
    public int m27176o(int i) {
        if (this.f23268e0 == 0 && i > getBannerCurrentItem()) {
            i--;
        } else if (this.f23268e0 == 0 && getBannerCurrentItem() == getRealCount() - 1) {
            i = getBannerCurrentItem();
        }
        if (i != getBannerCurrentItem()) {
            if (i == 0 && getBannerCurrentItem() == getRealCount() - 1) {
                setBannerCurrentItem(i);
            } else {
                mo23222x(i, true);
            }
        }
        return i;
    }

    /* renamed from: p */
    private void m27177p(Context context) {
        this.f23271g = new RunnableC6286b(this, null);
        this.f23274j = C6298g.m27206a(context, 3.0f);
        this.f23275k = C6298g.m27206a(context, 6.0f);
        this.f23276l = C6298g.m27206a(context, 10.0f);
        this.f23259W = C6298g.m27206a(context, 30.0f);
        this.f23260a0 = C6298g.m27206a(context, 10.0f);
        this.f23262b0 = C6298g.m27206a(context, 10.0f);
        this.f23241C = C6298g.m27209d(context, 10.0f);
        this.f23255S = EnumC6311k.Default;
        this.f23239A = -1;
        this.f23288x = new ColorDrawable(Color.parseColor("#44aaaaaa"));
    }

    /* renamed from: q */
    private void m27178q(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6296e.f23308a);
        if (obtainStyledAttributes != null) {
            this.f23281q = obtainStyledAttributes.getBoolean(C6296e.f23314g, true);
            this.f23254R = obtainStyledAttributes.getBoolean(C6296e.f23317j, false);
            this.f23252P = obtainStyledAttributes.getBoolean(C6296e.f23321n, false);
            this.f23282r = obtainStyledAttributes.getInteger(C6296e.f23310c, 5000);
            this.f23240B = obtainStyledAttributes.getBoolean(C6296e.f23333z, true);
            this.f23285u = obtainStyledAttributes.getInt(C6296e.f23332y, 1);
            this.f23276l = obtainStyledAttributes.getDimensionPixelSize(C6296e.f23325r, this.f23276l);
            this.f23274j = obtainStyledAttributes.getDimensionPixelSize(C6296e.f23327t, this.f23274j);
            this.f23275k = obtainStyledAttributes.getDimensionPixelSize(C6296e.f23330w, this.f23275k);
            this.f23244H = obtainStyledAttributes.getInt(C6296e.f23326s, 12);
            this.f23288x = obtainStyledAttributes.getDrawable(C6296e.f23331x);
            this.f23286v = obtainStyledAttributes.getResourceId(C6296e.f23328u, C6293b.f23300a);
            this.f23287w = obtainStyledAttributes.getResourceId(C6296e.f23329v, C6293b.f23301b);
            this.f23239A = obtainStyledAttributes.getColor(C6296e.f23304A, this.f23239A);
            this.f23241C = obtainStyledAttributes.getDimensionPixelSize(C6296e.f23305B, this.f23241C);
            this.f23247K = obtainStyledAttributes.getBoolean(C6296e.f23319l, this.f23247K);
            this.f23249M = obtainStyledAttributes.getDrawable(C6296e.f23322o);
            this.f23250N = obtainStyledAttributes.getBoolean(C6296e.f23318k, this.f23250N);
            this.f23251O = obtainStyledAttributes.getInt(C6296e.f23323p, this.f23251O);
            this.f23256T = obtainStyledAttributes.getResourceId(C6296e.f23324q, this.f23256T);
            this.f23258V = obtainStyledAttributes.getBoolean(C6296e.f23315h, false);
            this.f23259W = obtainStyledAttributes.getDimensionPixelSize(C6296e.f23312e, this.f23259W);
            this.f23260a0 = obtainStyledAttributes.getDimensionPixelSize(C6296e.f23313f, this.f23260a0);
            this.f23262b0 = obtainStyledAttributes.getDimensionPixelSize(C6296e.f23307D, this.f23262b0);
            this.f23264c0 = obtainStyledAttributes.getBoolean(C6296e.f23316i, false);
            this.f23242D = obtainStyledAttributes.getBoolean(C6296e.f23320m, false);
            this.f23266d0 = obtainStyledAttributes.getDimensionPixelSize(C6296e.f23311d, this.f23266d0);
            this.f23269f = obtainStyledAttributes.getBoolean(C6296e.f23306C, false);
            int i = obtainStyledAttributes.getInt(C6296e.f23309b, -1);
            if (i >= 0) {
                ImageView.ScaleType[] scaleTypeArr = f23238a;
                if (i < scaleTypeArr.length) {
                    this.f23270f0 = scaleTypeArr[i];
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f23258V) {
            this.f23255S = EnumC6311k.Scale;
        }
    }

    /* renamed from: r */
    private void m27179r() {
        TextView textView;
        LinearLayout linearLayout = this.f23272h;
        int i = 0;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            if (getRealCount() > 0 && (this.f23250N || !this.f23280p)) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 16;
                int i2 = this.f23274j;
                int i3 = this.f23275k;
                layoutParams.setMargins(i2, i3, i2, i3);
                for (int i4 = 0; i4 < getRealCount(); i4++) {
                    ImageView imageView = new ImageView(getContext());
                    imageView.setLayoutParams(layoutParams);
                    int i5 = this.f23286v;
                    if (i5 != 0 && this.f23287w != 0) {
                        imageView.setImageResource(i5);
                    }
                    this.f23272h.addView(imageView);
                }
            }
        }
        if (this.f23248L != null) {
            if (getRealCount() <= 0 || (!this.f23250N && this.f23280p)) {
                textView = this.f23248L;
                i = 8;
            } else {
                textView = this.f23248L;
            }
            textView.setVisibility(i);
        }
    }

    /* renamed from: s */
    private void m27180s() {
        View view;
        RelativeLayout.LayoutParams layoutParams;
        int i;
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        int i2 = Build.VERSION.SDK_INT;
        Drawable drawable = this.f23288x;
        if (i2 >= 16) {
            relativeLayout.setBackground(drawable);
        } else {
            relativeLayout.setBackgroundDrawable(drawable);
        }
        int i3 = this.f23276l;
        int i4 = this.f23275k;
        relativeLayout.setPadding(i3, i4, i3, i4);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        this.f23246J = layoutParams2;
        layoutParams2.addRule(this.f23244H);
        if (this.f23258V) {
            RelativeLayout.LayoutParams layoutParams3 = this.f23246J;
            int i5 = this.f23259W;
            layoutParams3.setMargins(i5, 0, i5, this.f23260a0);
        }
        addView(relativeLayout, this.f23246J);
        this.f23289y = new RelativeLayout.LayoutParams(-2, -2);
        if (this.f23247K) {
            TextView textView = new TextView(getContext());
            this.f23248L = textView;
            textView.setId(C6294c.f23302a);
            this.f23248L.setGravity(17);
            this.f23248L.setSingleLine(true);
            this.f23248L.setEllipsize(TextUtils.TruncateAt.END);
            this.f23248L.setTextColor(this.f23239A);
            this.f23248L.setTextSize(0, this.f23241C);
            this.f23248L.setVisibility(4);
            Drawable drawable2 = this.f23249M;
            if (drawable2 != null) {
                if (i2 >= 16) {
                    this.f23248L.setBackground(drawable2);
                } else {
                    this.f23248L.setBackgroundDrawable(drawable2);
                }
            }
            view = this.f23248L;
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.f23272h = linearLayout;
            linearLayout.setOrientation(0);
            this.f23272h.setId(C6294c.f23302a);
            view = this.f23272h;
        }
        relativeLayout.addView(view, this.f23289y);
        LinearLayout linearLayout2 = this.f23272h;
        if (linearLayout2 != null) {
            if (this.f23240B) {
                linearLayout2.setVisibility(0);
            } else {
                linearLayout2.setVisibility(8);
            }
        }
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(15);
        if (this.f23242D) {
            TextView textView2 = new TextView(getContext());
            this.f23290z = textView2;
            textView2.setGravity(16);
            this.f23290z.setSingleLine(true);
            if (this.f23252P) {
                this.f23290z.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                this.f23290z.setMarqueeRepeatLimit(3);
                this.f23290z.setSelected(true);
            } else {
                this.f23290z.setEllipsize(TextUtils.TruncateAt.END);
            }
            this.f23290z.setTextColor(this.f23239A);
            this.f23290z.setTextSize(0, this.f23241C);
            relativeLayout.addView(this.f23290z, layoutParams4);
        }
        int i6 = this.f23285u;
        if (1 != i6) {
            if (i6 == 0) {
                this.f23289y.addRule(9);
                TextView textView3 = this.f23290z;
                if (textView3 != null) {
                    textView3.setGravity(21);
                }
                layoutParams4.addRule(1, C6294c.f23302a);
            } else if (2 == i6) {
                layoutParams = this.f23289y;
                i = 11;
            }
            m27164A();
        }
        layoutParams = this.f23289y;
        i = 14;
        layoutParams.addRule(i);
        layoutParams4.addRule(0, C6294c.f23302a);
        m27164A();
    }

    /* renamed from: t */
    private void m27181t() {
        XBannerViewPager xBannerViewPager = this.f23273i;
        if (xBannerViewPager != null && equals(xBannerViewPager.getParent())) {
            removeView(this.f23273i);
            this.f23273i = null;
        }
        XBannerViewPager xBannerViewPager2 = new XBannerViewPager(getContext());
        this.f23273i = xBannerViewPager2;
        xBannerViewPager2.setAdapter(new C6289e(this, null));
        this.f23273i.mo4866c(this);
        this.f23273i.setOverScrollMode(this.f23284t);
        this.f23273i.setIsAllowUserScroll(this.f23283s);
        this.f23273i.mo23228U(true, AbstractC6302c.m27216b(this.f23255S));
        setPageChangeDuration(this.f23251O);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 0, 0, this.f23266d0);
        if (this.f23258V) {
            this.f23273i.setPageMargin(this.f23262b0);
            this.f23273i.setClipChildren(this.f23269f);
            setClipChildren(false);
            int i = this.f23259W;
            int i2 = this.f23260a0;
            layoutParams.setMargins(i, i2, i, this.f23266d0 + i2);
            setOnTouchListener(new View$OnTouchListenerC6285a());
        }
        addView(this.f23273i, 0, layoutParams);
        if (!this.f23280p && this.f23281q && getRealCount() != 0) {
            this.f23273i.setAutoPlayDelegate(this);
            this.f23273i.mo4856N(1073741823 - (1073741823 % getRealCount()), false);
            mo23191B();
            return;
        }
        if (this.f23254R && getRealCount() != 0) {
            this.f23273i.mo4856N(1073741823 - (1073741823 % getRealCount()), false);
        }
        m27165D(0);
    }

    /* renamed from: v */
    private void m27182v() {
        mo23192C();
        if (!this.f23253Q && this.f23281q && this.f23273i != null && getRealCount() > 0 && this.f23263c != 0.0f) {
            XBannerViewPager xBannerViewPager = this.f23273i;
            xBannerViewPager.mo4856N(xBannerViewPager.getCurrentItem() - 1, false);
            XBannerViewPager xBannerViewPager2 = this.f23273i;
            xBannerViewPager2.mo4856N(xBannerViewPager2.getCurrentItem() + 1, false);
        }
        this.f23253Q = false;
    }

    /* renamed from: w */
    private void m27183w() {
        ImageView imageView = this.f23257U;
        if (imageView == null || !equals(imageView.getParent())) {
            return;
        }
        removeView(this.f23257U);
        this.f23257U = null;
    }

    /* renamed from: z */
    private void m27184z(List<View> list, List<? extends AbstractC6299a> list2) {
        boolean z = false;
        if (this.f23281q && list.size() < 3 && this.f23278n == null) {
            this.f23281q = false;
        }
        if (!this.f23264c0 && list.size() < 3) {
            this.f23258V = false;
        }
        this.f23277m = list2;
        this.f23279o = list;
        if (list2.size() <= 1) {
            z = true;
        }
        this.f23280p = z;
        m27179r();
        m27181t();
        m27183w();
        if (!list2.isEmpty()) {
            m27183w();
        } else {
            m27164A();
        }
    }

    /* renamed from: B */
    public void mo23191B() {
        mo23192C();
        if (this.f23281q) {
            postDelayed(this.f23271g, this.f23282r);
        }
    }

    /* renamed from: C */
    public void mo23192C() {
        RunnableC6286b runnableC6286b = this.f23271g;
        if (runnableC6286b != null) {
            removeCallbacks(runnableC6286b);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
    /* renamed from: a */
    public void mo4844a(int i, float f, int i2) {
        List<String> list;
        TextView textView;
        String str;
        TextView textView2;
        String str2;
        List<?> list2;
        this.f23261b = i;
        this.f23263c = f;
        if (this.f23290z == null || (list2 = this.f23277m) == null || list2.size() == 0 || !(this.f23277m.get(0) instanceof AbstractC6299a)) {
            if (this.f23290z != null && (list = this.f23243G) != null && !list.isEmpty()) {
                if (f > 0.5d) {
                    textView2 = this.f23290z;
                    List<String> list3 = this.f23243G;
                    str2 = list3.get((i + 1) % list3.size());
                    textView2.setText(str2);
                    this.f23290z.setAlpha(f);
                } else {
                    textView = this.f23290z;
                    List<String> list4 = this.f23243G;
                    str = list4.get(i % list4.size());
                    textView.setText(str);
                    this.f23290z.setAlpha(1.0f - f);
                }
            }
        } else if (f > 0.5d) {
            textView2 = this.f23290z;
            List<?> list5 = this.f23277m;
            str2 = ((AbstractC6299a) list5.get((i + 1) % list5.size())).getXBannerTitle();
            textView2.setText(str2);
            this.f23290z.setAlpha(f);
        } else {
            textView = this.f23290z;
            List<?> list6 = this.f23277m;
            str = ((AbstractC6299a) list6.get(i % list6.size())).getXBannerTitle();
            textView.setText(str);
            this.f23290z.setAlpha(1.0f - f);
        }
        if (this.f23265d == null || getRealCount() == 0) {
            return;
        }
        this.f23265d.mo4844a(i % getRealCount(), f, i2);
    }

    @Override // com.stx.xhb.xbanner.XBannerViewPager.AbstractC6291a
    /* renamed from: b */
    public void mo23193b(float f) {
        XBannerViewPager xBannerViewPager;
        int i;
        if (this.f23261b >= this.f23273i.getCurrentItem() ? this.f23261b != this.f23273i.getCurrentItem() || (f >= -400.0f && (this.f23263c <= 0.3f || f >= 400.0f)) : f > 400.0f || (this.f23263c < 0.7f && f > -400.0f)) {
            xBannerViewPager = this.f23273i;
            i = this.f23261b;
        } else {
            xBannerViewPager = this.f23273i;
            i = this.f23261b + 1;
        }
        xBannerViewPager.mo23227T(i, true);
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
    /* renamed from: c */
    public void mo4846c(int i) {
        ViewPager.AbstractC0811j abstractC0811j = this.f23265d;
        if (abstractC0811j != null) {
            abstractC0811j.mo4846c(i);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
    /* renamed from: d */
    public void mo4847d(int i) {
        if (getRealCount() == 0) {
            return;
        }
        int realCount = i % getRealCount();
        m27165D(realCount);
        ViewPager.AbstractC0811j abstractC0811j = this.f23265d;
        if (abstractC0811j == null) {
            return;
        }
        abstractC0811j.mo4847d(realCount);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
        if (r0 != 4) goto L31;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f23281q) {
            if ((!this.f23280p) & (this.f23273i != null)) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 3) {
                        }
                    } else if (this.f23258V && this.f23268e0 == 0) {
                        mo23222x(getBannerCurrentItem() - 1, true);
                    }
                    mo23191B();
                } else {
                    if (motionEvent.getX() < this.f23273i.getX()) {
                        this.f23268e0 = 0;
                    } else {
                        this.f23268e0 = 1;
                    }
                    float rawX = motionEvent.getRawX();
                    int left = this.f23273i.getLeft();
                    if (rawX >= left && rawX < C6298g.m27207b(getContext()) - left) {
                        mo23192C();
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getBannerCurrentItem() {
        List<?> list;
        if (this.f23273i == null || (list = this.f23277m) == null || list.size() == 0) {
            return -1;
        }
        return this.f23273i.getCurrentItem() % getRealCount();
    }

    public int getRealCount() {
        List<View> list = this.f23279o;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public XBannerViewPager getViewPager() {
        return this.f23273i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        mo23191B();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m27182v();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            mo23191B();
        } else if (8 != i && 4 != i) {
        } else {
            m27182v();
        }
    }

    public void setAllowUserScrollable(boolean z) {
        this.f23283s = z;
        XBannerViewPager xBannerViewPager = this.f23273i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setIsAllowUserScroll(z);
        }
    }

    public void setAutoPalyTime(int i) {
        this.f23282r = i;
    }

    public void setAutoPlayAble(boolean z) {
        this.f23281q = z;
        mo23192C();
        XBannerViewPager xBannerViewPager = this.f23273i;
        if (xBannerViewPager == null || xBannerViewPager.getAdapter() == null) {
            return;
        }
        this.f23273i.getAdapter().mo4936l();
    }

    public void setBannerCurrentItem(int i) {
        mo23222x(i, false);
    }

    public void setBannerData(List<? extends AbstractC6299a> list) {
        mo23223y(C6295d.f23303a, list);
    }

    public void setCustomPageTransformer(ViewPager.AbstractC0812k abstractC0812k) {
        XBannerViewPager xBannerViewPager;
        if (abstractC0812k == null || (xBannerViewPager = this.f23273i) == null) {
            return;
        }
        xBannerViewPager.mo23228U(true, abstractC0812k);
    }

    public void setHandLoop(boolean z) {
        this.f23254R = z;
    }

    public void setIsClipChildrenMode(boolean z) {
        this.f23258V = z;
    }

    public void setOnItemClickListener(AbstractC6287c abstractC6287c) {
        this.f23267e = abstractC6287c;
    }

    public void setOnPageChangeListener(ViewPager.AbstractC0811j abstractC0811j) {
        this.f23265d = abstractC0811j;
    }

    public void setPageChangeDuration(int i) {
        XBannerViewPager xBannerViewPager = this.f23273i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setScrollDuration(i);
        }
    }

    public void setPageTransformer(EnumC6311k enumC6311k) {
        this.f23255S = enumC6311k;
        if (this.f23273i != null) {
            m27181t();
            List<View> list = this.f23278n;
            if (list == null) {
                list = this.f23279o;
            }
            C6298g.m27208c(list);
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
        this.f23246J.addRule(i2);
    }

    public void setPointPosition(int i) {
        RelativeLayout.LayoutParams layoutParams;
        int i2;
        if (1 == i) {
            layoutParams = this.f23289y;
            i2 = 14;
        } else if (i == 0) {
            layoutParams = this.f23289y;
            i2 = 9;
        } else if (2 != i) {
            return;
        } else {
            layoutParams = this.f23289y;
            i2 = 11;
        }
        layoutParams.addRule(i2);
    }

    public void setPointsIsVisible(boolean z) {
        LinearLayout linearLayout = this.f23272h;
        if (linearLayout != null) {
            linearLayout.setVisibility(z ? 0 : 8);
        }
    }

    public void setShowIndicatorOnlyOne(boolean z) {
        this.f23250N = z;
    }

    public void setSlideScrollMode(int i) {
        this.f23284t = i;
        XBannerViewPager xBannerViewPager = this.f23273i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setOverScrollMode(i);
        }
    }

    public void setViewPagerClipChildren(boolean z) {
        this.f23269f = z;
        XBannerViewPager xBannerViewPager = this.f23273i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setClipChildren(z);
        }
    }

    public void setViewPagerMargin(int i) {
        this.f23262b0 = i;
        XBannerViewPager xBannerViewPager = this.f23273i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setPageMargin(C6298g.m27206a(getContext(), i));
        }
    }

    @Deprecated
    public void setmAdapter(AbstractC6288d abstractC6288d) {
        this.f23245I = abstractC6288d;
    }

    /* renamed from: u */
    public void mo23221u(AbstractC6288d abstractC6288d) {
        this.f23245I = abstractC6288d;
    }

    /* renamed from: x */
    public void mo23222x(int i, boolean z) {
        if (this.f23273i == null || this.f23277m == null) {
            return;
        }
        if (i > getRealCount() - 1) {
            return;
        }
        if (!this.f23281q && !this.f23254R) {
            this.f23273i.mo4856N(i, z);
            return;
        }
        int currentItem = this.f23273i.getCurrentItem();
        int realCount = i - (currentItem % getRealCount());
        if (realCount < 0) {
            for (int i2 = -1; i2 >= realCount; i2--) {
                this.f23273i.mo4856N(currentItem + i2, z);
            }
        } else if (realCount > 0) {
            for (int i3 = 1; i3 <= realCount; i3++) {
                this.f23273i.mo4856N(currentItem + i3, z);
            }
        }
        if (!this.f23281q) {
            return;
        }
        mo23191B();
    }

    /* renamed from: y */
    public void mo23223y(int i, List<? extends AbstractC6299a> list) {
        this.f23279o = new ArrayList();
        if (list == null) {
            list = new ArrayList<>();
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f23279o.add(View.inflate(getContext(), i, null));
        }
        if (this.f23279o.isEmpty()) {
            this.f23281q = false;
            this.f23258V = false;
        }
        if ((this.f23281q && this.f23279o.size() < 3) || (this.f23254R && this.f23279o.size() < 3)) {
            ArrayList arrayList = new ArrayList(this.f23279o);
            this.f23278n = arrayList;
            arrayList.add(View.inflate(getContext(), i, null));
            if (this.f23278n.size() == 2) {
                this.f23278n.add(View.inflate(getContext(), i, null));
            }
        }
        m27184z(this.f23279o, list);
    }
}
