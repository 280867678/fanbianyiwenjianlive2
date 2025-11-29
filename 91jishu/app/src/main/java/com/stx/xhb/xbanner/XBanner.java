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
import androidx.viewpager.widget.AbstractC0834a;
import androidx.viewpager.widget.ViewPager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.stx.xhb.xbanner.XBannerViewPager;
import com.stx.xhb.xbanner.p366h.AbstractC6326a;
import com.stx.xhb.xbanner.p367i.AbstractC6329c;
import com.stx.xhb.xbanner.p367i.EnumC6338k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class XBanner extends RelativeLayout implements XBannerViewPager.AbstractC6318a, ViewPager.AbstractC0828j {

    /* renamed from: a */
    private static final ImageView.ScaleType[] f25395a = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: A */
    private int f25396A;

    /* renamed from: B */
    private boolean f25397B;

    /* renamed from: C */
    private int f25398C;

    /* renamed from: D */
    private boolean f25399D;

    /* renamed from: G */
    private List<String> f25400G;

    /* renamed from: H */
    private int f25401H;

    /* renamed from: I */
    private AbstractC6315d f25402I;

    /* renamed from: J */
    private RelativeLayout.LayoutParams f25403J;

    /* renamed from: K */
    private boolean f25404K;

    /* renamed from: L */
    private TextView f25405L;

    /* renamed from: M */
    private Drawable f25406M;

    /* renamed from: N */
    private boolean f25407N;

    /* renamed from: O */
    private int f25408O;

    /* renamed from: P */
    private boolean f25409P;

    /* renamed from: Q */
    private boolean f25410Q;

    /* renamed from: R */
    private boolean f25411R;

    /* renamed from: S */
    private EnumC6338k f25412S;

    /* renamed from: T */
    private int f25413T;

    /* renamed from: U */
    private ImageView f25414U;

    /* renamed from: V */
    private boolean f25415V;

    /* renamed from: W */
    private int f25416W;

    /* renamed from: a0 */
    private int f25417a0;

    /* renamed from: b */
    private int f25418b;

    /* renamed from: b0 */
    private int f25419b0;

    /* renamed from: c */
    private float f25420c;

    /* renamed from: c0 */
    private boolean f25421c0;

    /* renamed from: d */
    private ViewPager.AbstractC0828j f25422d;

    /* renamed from: d0 */
    public int f25423d0;

    /* renamed from: e */
    private AbstractC6314c f25424e;

    /* renamed from: e0 */
    private int f25425e0;

    /* renamed from: f */
    private boolean f25426f;

    /* renamed from: f0 */
    private ImageView.ScaleType f25427f0;

    /* renamed from: g */
    private RunnableC6313b f25428g;

    /* renamed from: h */
    private LinearLayout f25429h;

    /* renamed from: i */
    private XBannerViewPager f25430i;

    /* renamed from: j */
    private int f25431j;

    /* renamed from: k */
    private int f25432k;

    /* renamed from: l */
    private int f25433l;

    /* renamed from: m */
    private List<?> f25434m;

    /* renamed from: n */
    private List<View> f25435n;

    /* renamed from: o */
    private List<View> f25436o;

    /* renamed from: p */
    private boolean f25437p;

    /* renamed from: q */
    private boolean f25438q;

    /* renamed from: r */
    private int f25439r;

    /* renamed from: s */
    private boolean f25440s;

    /* renamed from: t */
    private int f25441t;

    /* renamed from: u */
    private int f25442u;

    /* renamed from: v */
    private int f25443v;

    /* renamed from: w */
    private int f25444w;

    /* renamed from: x */
    private Drawable f25445x;

    /* renamed from: y */
    private RelativeLayout.LayoutParams f25446y;

    /* renamed from: z */
    private TextView f25447z;

    /* renamed from: com.stx.xhb.xbanner.XBanner$a */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC6312a implements View.OnTouchListener {
        View$OnTouchListenerC6312a() {
            XBanner.this = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return XBanner.this.f25430i.dispatchTouchEvent(motionEvent);
        }
    }

    /* renamed from: com.stx.xhb.xbanner.XBanner$b */
    /* loaded from: classes.dex */
    public static class RunnableC6313b implements Runnable {

        /* renamed from: a */
        private final WeakReference<XBanner> f25449a;

        private RunnableC6313b(XBanner xBanner) {
            this.f25449a = new WeakReference<>(xBanner);
        }

        /* synthetic */ RunnableC6313b(XBanner xBanner, View$OnTouchListenerC6312a view$OnTouchListenerC6312a) {
            this(xBanner);
        }

        @Override // java.lang.Runnable
        public void run() {
            XBanner xBanner = this.f25449a.get();
            if (xBanner != null) {
                if (xBanner.f25430i != null) {
                    xBanner.f25430i.setCurrentItem(xBanner.f25430i.getCurrentItem() + 1);
                }
                xBanner.m4878B();
            }
        }
    }

    /* renamed from: com.stx.xhb.xbanner.XBanner$c */
    /* loaded from: classes.dex */
    public interface AbstractC6314c {
        /* renamed from: a */
        void mo4850a(XBanner xBanner, Object obj, View view, int i);
    }

    /* renamed from: com.stx.xhb.xbanner.XBanner$d */
    /* loaded from: classes.dex */
    public interface AbstractC6315d {
        /* renamed from: a */
        void mo4849a(XBanner xBanner, Object obj, View view, int i);
    }

    /* renamed from: com.stx.xhb.xbanner.XBanner$e */
    /* loaded from: classes.dex */
    public class C6316e extends AbstractC0834a {

        /* renamed from: com.stx.xhb.xbanner.XBanner$e$a */
        /* loaded from: classes.dex */
        class C6317a extends AbstractView$OnClickListenerC6319a {

            /* renamed from: c */
            final /* synthetic */ int f25451c;

            C6317a(int i) {
                C6316e.this = r1;
                this.f25451c = i;
            }

            @Override // com.stx.xhb.xbanner.AbstractView$OnClickListenerC6319a
            /* renamed from: a */
            public void mo4840a(View view) {
                int m4862o = XBanner.this.m4862o(this.f25451c);
                AbstractC6314c abstractC6314c = XBanner.this.f25424e;
                XBanner xBanner = XBanner.this;
                abstractC6314c.mo4850a(xBanner, xBanner.f25434m.get(m4862o), view, m4862o);
            }
        }

        private C6316e() {
            XBanner.this = r1;
        }

        /* synthetic */ C6316e(XBanner xBanner, View$OnTouchListenerC6312a view$OnTouchListenerC6312a) {
            this();
        }

        @Override // androidx.viewpager.widget.AbstractC0834a
        /* renamed from: b */
        public void mo4848b(ViewGroup viewGroup, int i, Object obj) {
        }

        @Override // androidx.viewpager.widget.AbstractC0834a
        /* renamed from: e */
        public int mo4847e() {
            if (XBanner.this.f25437p) {
                return 1;
            }
            return (!XBanner.this.f25438q && !XBanner.this.f25411R) ? XBanner.this.getRealCount() : SubsamplingScaleImageView.TILE_SIZE_AUTO;
        }

        @Override // androidx.viewpager.widget.AbstractC0834a
        /* renamed from: f */
        public int mo4846f(Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.AbstractC0834a
        /* renamed from: j */
        public Object mo4845j(ViewGroup viewGroup, int i) {
            if (XBanner.this.getRealCount() == 0) {
                return null;
            }
            int realCount = i % XBanner.this.getRealCount();
            View view = (View) ((XBanner.this.f25436o.size() >= 3 || XBanner.this.f25435n == null) ? XBanner.this.f25436o.get(realCount) : XBanner.this.f25435n.get(i % XBanner.this.f25435n.size()));
            view.setTag(Integer.valueOf(i));
            if (viewGroup.equals(view.getParent())) {
                viewGroup.removeView(view);
            }
            if (XBanner.this.f25424e != null && XBanner.this.f25434m.size() != 0) {
                view.setOnClickListener(new C6317a(realCount));
            }
            if (XBanner.this.f25402I != null && XBanner.this.f25434m.size() != 0) {
                AbstractC6315d abstractC6315d = XBanner.this.f25402I;
                XBanner xBanner = XBanner.this;
                abstractC6315d.mo4849a(xBanner, xBanner.f25434m.get(realCount), view, realCount);
            }
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            viewGroup.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.AbstractC0834a
        /* renamed from: k */
        public boolean mo4844k(View view, Object obj) {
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
        this.f25437p = false;
        this.f25438q = true;
        this.f25439r = 5000;
        this.f25440s = true;
        this.f25441t = 0;
        this.f25442u = 1;
        this.f25397B = true;
        this.f25401H = 12;
        this.f25404K = false;
        this.f25407N = false;
        this.f25408O = IjkMediaCodecInfo.RANK_MAX;
        this.f25409P = false;
        this.f25410Q = true;
        this.f25411R = false;
        this.f25413T = -1;
        this.f25423d0 = 0;
        this.f25425e0 = -1;
        this.f25427f0 = ImageView.ScaleType.FIT_XY;
        m4861p(context);
        m4860q(context, attributeSet);
        m4858s();
    }

    /* renamed from: A */
    private void m4879A() {
        if (this.f25413T == -1 || this.f25414U != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.f25414U = imageView;
        imageView.setScaleType(this.f25427f0);
        this.f25414U.setImageResource(this.f25413T);
        addView(this.f25414U, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* renamed from: D */
    private void m4876D(int i) {
        List<String> list;
        TextView textView;
        String str;
        TextView textView2;
        List<?> list2;
        if (((this.f25429h != null) & (this.f25434m != null)) && getRealCount() > 1) {
            int i2 = 0;
            while (i2 < this.f25429h.getChildCount()) {
                ((ImageView) this.f25429h.getChildAt(i2)).setImageResource(i2 == i ? this.f25444w : this.f25443v);
                this.f25429h.getChildAt(i2).requestLayout();
                i2++;
            }
        }
        if (this.f25447z == null || (list2 = this.f25434m) == null || list2.size() == 0 || !(this.f25434m.get(0) instanceof AbstractC6326a)) {
            if (this.f25447z != null && (list = this.f25400G) != null && !list.isEmpty()) {
                textView = this.f25447z;
                str = this.f25400G.get(i);
            }
            textView2 = this.f25405L;
            if (textView2 != null || this.f25436o == null) {
            }
            if (!this.f25407N && this.f25437p) {
                return;
            }
            textView2.setText(String.valueOf((i + 1) + "/" + this.f25436o.size()));
            return;
        }
        textView = this.f25447z;
        str = ((AbstractC6326a) this.f25434m.get(i)).getXBannerTitle();
        textView.setText(str);
        textView2 = this.f25405L;
        if (textView2 != null) {
        }
    }

    /* renamed from: o */
    public int m4862o(int i) {
        if (this.f25425e0 == 0 && i > getBannerCurrentItem()) {
            i--;
        } else if (this.f25425e0 == 0 && getBannerCurrentItem() == getRealCount() - 1) {
            i = getBannerCurrentItem();
        }
        if (i != getBannerCurrentItem()) {
            if (i == 0 && getBannerCurrentItem() == getRealCount() - 1) {
                setBannerCurrentItem(i);
            } else {
                m4853x(i, true);
            }
        }
        return i;
    }

    /* renamed from: p */
    private void m4861p(Context context) {
        this.f25428g = new RunnableC6313b(this, null);
        this.f25431j = C6325g.m4839a(context, 3.0f);
        this.f25432k = C6325g.m4839a(context, 6.0f);
        this.f25433l = C6325g.m4839a(context, 10.0f);
        this.f25416W = C6325g.m4839a(context, 30.0f);
        this.f25417a0 = C6325g.m4839a(context, 10.0f);
        this.f25419b0 = C6325g.m4839a(context, 10.0f);
        this.f25398C = C6325g.m4836d(context, 10.0f);
        this.f25412S = EnumC6338k.Default;
        this.f25396A = -1;
        this.f25445x = new ColorDrawable(Color.parseColor("#44aaaaaa"));
    }

    /* renamed from: q */
    private void m4860q(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6323e.f25465a);
        if (obtainStyledAttributes != null) {
            this.f25438q = obtainStyledAttributes.getBoolean(C6323e.f25471g, true);
            this.f25411R = obtainStyledAttributes.getBoolean(C6323e.f25474j, false);
            this.f25409P = obtainStyledAttributes.getBoolean(C6323e.f25478n, false);
            this.f25439r = obtainStyledAttributes.getInteger(C6323e.f25467c, 5000);
            this.f25397B = obtainStyledAttributes.getBoolean(C6323e.f25490z, true);
            this.f25442u = obtainStyledAttributes.getInt(C6323e.f25489y, 1);
            this.f25433l = obtainStyledAttributes.getDimensionPixelSize(C6323e.f25482r, this.f25433l);
            this.f25431j = obtainStyledAttributes.getDimensionPixelSize(C6323e.f25484t, this.f25431j);
            this.f25432k = obtainStyledAttributes.getDimensionPixelSize(C6323e.f25487w, this.f25432k);
            this.f25401H = obtainStyledAttributes.getInt(C6323e.f25483s, 12);
            this.f25445x = obtainStyledAttributes.getDrawable(C6323e.f25488x);
            this.f25443v = obtainStyledAttributes.getResourceId(C6323e.f25485u, C6320b.f25457a);
            this.f25444w = obtainStyledAttributes.getResourceId(C6323e.f25486v, C6320b.f25458b);
            this.f25396A = obtainStyledAttributes.getColor(C6323e.f25461A, this.f25396A);
            this.f25398C = obtainStyledAttributes.getDimensionPixelSize(C6323e.f25462B, this.f25398C);
            this.f25404K = obtainStyledAttributes.getBoolean(C6323e.f25476l, this.f25404K);
            this.f25406M = obtainStyledAttributes.getDrawable(C6323e.f25479o);
            this.f25407N = obtainStyledAttributes.getBoolean(C6323e.f25475k, this.f25407N);
            this.f25408O = obtainStyledAttributes.getInt(C6323e.f25480p, this.f25408O);
            this.f25413T = obtainStyledAttributes.getResourceId(C6323e.f25481q, this.f25413T);
            this.f25415V = obtainStyledAttributes.getBoolean(C6323e.f25472h, false);
            this.f25416W = obtainStyledAttributes.getDimensionPixelSize(C6323e.f25469e, this.f25416W);
            this.f25417a0 = obtainStyledAttributes.getDimensionPixelSize(C6323e.f25470f, this.f25417a0);
            this.f25419b0 = obtainStyledAttributes.getDimensionPixelSize(C6323e.f25464D, this.f25419b0);
            this.f25421c0 = obtainStyledAttributes.getBoolean(C6323e.f25473i, false);
            this.f25399D = obtainStyledAttributes.getBoolean(C6323e.f25477m, false);
            this.f25423d0 = obtainStyledAttributes.getDimensionPixelSize(C6323e.f25468d, this.f25423d0);
            this.f25426f = obtainStyledAttributes.getBoolean(C6323e.f25463C, false);
            int i = obtainStyledAttributes.getInt(C6323e.f25466b, -1);
            if (i >= 0) {
                ImageView.ScaleType[] scaleTypeArr = f25395a;
                if (i < scaleTypeArr.length) {
                    this.f25427f0 = scaleTypeArr[i];
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f25415V) {
            this.f25412S = EnumC6338k.Scale;
        }
    }

    /* renamed from: r */
    private void m4859r() {
        TextView textView;
        LinearLayout linearLayout = this.f25429h;
        int i = 0;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            if (getRealCount() > 0 && (this.f25407N || !this.f25437p)) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 16;
                int i2 = this.f25431j;
                int i3 = this.f25432k;
                layoutParams.setMargins(i2, i3, i2, i3);
                for (int i4 = 0; i4 < getRealCount(); i4++) {
                    ImageView imageView = new ImageView(getContext());
                    imageView.setLayoutParams(layoutParams);
                    int i5 = this.f25443v;
                    if (i5 != 0 && this.f25444w != 0) {
                        imageView.setImageResource(i5);
                    }
                    this.f25429h.addView(imageView);
                }
            }
        }
        if (this.f25405L != null) {
            if (getRealCount() <= 0 || (!this.f25407N && this.f25437p)) {
                textView = this.f25405L;
                i = 8;
            } else {
                textView = this.f25405L;
            }
            textView.setVisibility(i);
        }
    }

    /* renamed from: s */
    private void m4858s() {
        View view;
        RelativeLayout.LayoutParams layoutParams;
        int i;
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        int i2 = Build.VERSION.SDK_INT;
        Drawable drawable = this.f25445x;
        if (i2 >= 16) {
            relativeLayout.setBackground(drawable);
        } else {
            relativeLayout.setBackgroundDrawable(drawable);
        }
        int i3 = this.f25433l;
        int i4 = this.f25432k;
        relativeLayout.setPadding(i3, i4, i3, i4);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        this.f25403J = layoutParams2;
        layoutParams2.addRule(this.f25401H);
        if (this.f25415V) {
            RelativeLayout.LayoutParams layoutParams3 = this.f25403J;
            int i5 = this.f25416W;
            layoutParams3.setMargins(i5, 0, i5, this.f25417a0);
        }
        addView(relativeLayout, this.f25403J);
        this.f25446y = new RelativeLayout.LayoutParams(-2, -2);
        if (this.f25404K) {
            TextView textView = new TextView(getContext());
            this.f25405L = textView;
            textView.setId(C6321c.f25459a);
            this.f25405L.setGravity(17);
            this.f25405L.setSingleLine(true);
            this.f25405L.setEllipsize(TextUtils.TruncateAt.END);
            this.f25405L.setTextColor(this.f25396A);
            this.f25405L.setTextSize(0, this.f25398C);
            this.f25405L.setVisibility(4);
            Drawable drawable2 = this.f25406M;
            if (drawable2 != null) {
                if (i2 >= 16) {
                    this.f25405L.setBackground(drawable2);
                } else {
                    this.f25405L.setBackgroundDrawable(drawable2);
                }
            }
            view = this.f25405L;
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.f25429h = linearLayout;
            linearLayout.setOrientation(0);
            this.f25429h.setId(C6321c.f25459a);
            view = this.f25429h;
        }
        relativeLayout.addView(view, this.f25446y);
        LinearLayout linearLayout2 = this.f25429h;
        if (linearLayout2 != null) {
            if (this.f25397B) {
                linearLayout2.setVisibility(0);
            } else {
                linearLayout2.setVisibility(8);
            }
        }
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(15);
        if (this.f25399D) {
            TextView textView2 = new TextView(getContext());
            this.f25447z = textView2;
            textView2.setGravity(16);
            this.f25447z.setSingleLine(true);
            if (this.f25409P) {
                this.f25447z.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                this.f25447z.setMarqueeRepeatLimit(3);
                this.f25447z.setSelected(true);
            } else {
                this.f25447z.setEllipsize(TextUtils.TruncateAt.END);
            }
            this.f25447z.setTextColor(this.f25396A);
            this.f25447z.setTextSize(0, this.f25398C);
            relativeLayout.addView(this.f25447z, layoutParams4);
        }
        int i6 = this.f25442u;
        if (1 != i6) {
            if (i6 == 0) {
                this.f25446y.addRule(9);
                TextView textView3 = this.f25447z;
                if (textView3 != null) {
                    textView3.setGravity(21);
                }
                layoutParams4.addRule(1, C6321c.f25459a);
            } else if (2 == i6) {
                layoutParams = this.f25446y;
                i = 11;
            }
            m4879A();
        }
        layoutParams = this.f25446y;
        i = 14;
        layoutParams.addRule(i);
        layoutParams4.addRule(0, C6321c.f25459a);
        m4879A();
    }

    /* renamed from: t */
    private void m4857t() {
        XBannerViewPager xBannerViewPager = this.f25430i;
        if (xBannerViewPager != null && equals(xBannerViewPager.getParent())) {
            removeView(this.f25430i);
            this.f25430i = null;
        }
        XBannerViewPager xBannerViewPager2 = new XBannerViewPager(getContext());
        this.f25430i = xBannerViewPager2;
        xBannerViewPager2.setAdapter(new C6316e(this, null));
        this.f25430i.m22871c(this);
        this.f25430i.setOverScrollMode(this.f25441t);
        this.f25430i.setIsAllowUserScroll(this.f25440s);
        this.f25430i.m4842U(true, AbstractC6329c.m4834b(this.f25412S));
        setPageChangeDuration(this.f25408O);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 0, 0, this.f25423d0);
        if (this.f25415V) {
            this.f25430i.setPageMargin(this.f25419b0);
            this.f25430i.setClipChildren(this.f25426f);
            setClipChildren(false);
            int i = this.f25416W;
            int i2 = this.f25417a0;
            layoutParams.setMargins(i, i2, i, this.f25423d0 + i2);
            setOnTouchListener(new View$OnTouchListenerC6312a());
        }
        addView(this.f25430i, 0, layoutParams);
        if (!this.f25437p && this.f25438q && getRealCount() != 0) {
            this.f25430i.setAutoPlayDelegate(this);
            this.f25430i.mo14580N(1073741823 - (1073741823 % getRealCount()), false);
            m4878B();
            return;
        }
        if (this.f25411R && getRealCount() != 0) {
            this.f25430i.mo14580N(1073741823 - (1073741823 % getRealCount()), false);
        }
        m4876D(0);
    }

    /* renamed from: v */
    private void m4855v() {
        m4877C();
        if (!this.f25410Q && this.f25438q && this.f25430i != null && getRealCount() > 0 && this.f25420c != 0.0f) {
            XBannerViewPager xBannerViewPager = this.f25430i;
            xBannerViewPager.mo14580N(xBannerViewPager.getCurrentItem() - 1, false);
            XBannerViewPager xBannerViewPager2 = this.f25430i;
            xBannerViewPager2.mo14580N(xBannerViewPager2.getCurrentItem() + 1, false);
        }
        this.f25410Q = false;
    }

    /* renamed from: w */
    private void m4854w() {
        ImageView imageView = this.f25414U;
        if (imageView == null || !equals(imageView.getParent())) {
            return;
        }
        removeView(this.f25414U);
        this.f25414U = null;
    }

    /* renamed from: z */
    private void m4851z(List<View> list, List<? extends AbstractC6326a> list2) {
        boolean z = false;
        if (this.f25438q && list.size() < 3 && this.f25435n == null) {
            this.f25438q = false;
        }
        if (!this.f25421c0 && list.size() < 3) {
            this.f25415V = false;
        }
        this.f25434m = list2;
        this.f25436o = list;
        if (list2.size() <= 1) {
            z = true;
        }
        this.f25437p = z;
        m4859r();
        m4857t();
        m4854w();
        if (!list2.isEmpty()) {
            m4854w();
        } else {
            m4879A();
        }
    }

    /* renamed from: B */
    public void m4878B() {
        m4877C();
        if (this.f25438q) {
            postDelayed(this.f25428g, this.f25439r);
        }
    }

    /* renamed from: C */
    public void m4877C() {
        RunnableC6313b runnableC6313b = this.f25428g;
        if (runnableC6313b != null) {
            removeCallbacks(runnableC6313b);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
    /* renamed from: a */
    public void mo4875a(int i, float f, int i2) {
        List<String> list;
        TextView textView;
        String str;
        TextView textView2;
        String str2;
        List<?> list2;
        this.f25418b = i;
        this.f25420c = f;
        if (this.f25447z == null || (list2 = this.f25434m) == null || list2.size() == 0 || !(this.f25434m.get(0) instanceof AbstractC6326a)) {
            if (this.f25447z != null && (list = this.f25400G) != null && !list.isEmpty()) {
                if (f > 0.5d) {
                    textView2 = this.f25447z;
                    List<String> list3 = this.f25400G;
                    str2 = list3.get((i + 1) % list3.size());
                    textView2.setText(str2);
                    this.f25447z.setAlpha(f);
                } else {
                    textView = this.f25447z;
                    List<String> list4 = this.f25400G;
                    str = list4.get(i % list4.size());
                    textView.setText(str);
                    this.f25447z.setAlpha(1.0f - f);
                }
            }
        } else if (f > 0.5d) {
            textView2 = this.f25447z;
            List<?> list5 = this.f25434m;
            str2 = ((AbstractC6326a) list5.get((i + 1) % list5.size())).getXBannerTitle();
            textView2.setText(str2);
            this.f25447z.setAlpha(f);
        } else {
            textView = this.f25447z;
            List<?> list6 = this.f25434m;
            str = ((AbstractC6326a) list6.get(i % list6.size())).getXBannerTitle();
            textView.setText(str);
            this.f25447z.setAlpha(1.0f - f);
        }
        if (this.f25422d == null || getRealCount() == 0) {
            return;
        }
        this.f25422d.mo4875a(i % getRealCount(), f, i2);
    }

    @Override // com.stx.xhb.xbanner.XBannerViewPager.AbstractC6318a
    /* renamed from: b */
    public void mo4841b(float f) {
        XBannerViewPager xBannerViewPager;
        int i;
        if (this.f25418b >= this.f25430i.getCurrentItem() ? this.f25418b != this.f25430i.getCurrentItem() || (f >= -400.0f && (this.f25420c <= 0.3f || f >= 400.0f)) : f > 400.0f || (this.f25420c < 0.7f && f > -400.0f)) {
            xBannerViewPager = this.f25430i;
            i = this.f25418b;
        } else {
            xBannerViewPager = this.f25430i;
            i = this.f25418b + 1;
        }
        xBannerViewPager.m4843T(i, true);
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
    /* renamed from: c */
    public void mo4874c(int i) {
        ViewPager.AbstractC0828j abstractC0828j = this.f25422d;
        if (abstractC0828j != null) {
            abstractC0828j.mo4874c(i);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
    /* renamed from: d */
    public void mo4873d(int i) {
        if (getRealCount() == 0) {
            return;
        }
        int realCount = i % getRealCount();
        m4876D(realCount);
        ViewPager.AbstractC0828j abstractC0828j = this.f25422d;
        if (abstractC0828j == null) {
            return;
        }
        abstractC0828j.mo4873d(realCount);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
        if (r0 != 4) goto L31;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f25438q) {
            if ((!this.f25437p) & (this.f25430i != null)) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 3) {
                        }
                    } else if (this.f25415V && this.f25425e0 == 0) {
                        m4853x(getBannerCurrentItem() - 1, true);
                    }
                    m4878B();
                } else {
                    if (motionEvent.getX() < this.f25430i.getX()) {
                        this.f25425e0 = 0;
                    } else {
                        this.f25425e0 = 1;
                    }
                    float rawX = motionEvent.getRawX();
                    int left = this.f25430i.getLeft();
                    if (rawX >= left && rawX < C6325g.m4838b(getContext()) - left) {
                        m4877C();
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getBannerCurrentItem() {
        List<?> list;
        if (this.f25430i == null || (list = this.f25434m) == null || list.size() == 0) {
            return -1;
        }
        return this.f25430i.getCurrentItem() % getRealCount();
    }

    public int getRealCount() {
        List<View> list = this.f25436o;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public XBannerViewPager getViewPager() {
        return this.f25430i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m4878B();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m4855v();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            m4878B();
        } else if (8 != i && 4 != i) {
        } else {
            m4855v();
        }
    }

    public void setAllowUserScrollable(boolean z) {
        this.f25440s = z;
        XBannerViewPager xBannerViewPager = this.f25430i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setIsAllowUserScroll(z);
        }
    }

    public void setAutoPalyTime(int i) {
        this.f25439r = i;
    }

    public void setAutoPlayAble(boolean z) {
        this.f25438q = z;
        m4877C();
        XBannerViewPager xBannerViewPager = this.f25430i;
        if (xBannerViewPager == null || xBannerViewPager.getAdapter() == null) {
            return;
        }
        this.f25430i.getAdapter().m22836l();
    }

    public void setBannerCurrentItem(int i) {
        m4853x(i, false);
    }

    public void setBannerData(List<? extends AbstractC6326a> list) {
        m4852y(C6322d.f25460a, list);
    }

    public void setCustomPageTransformer(ViewPager.AbstractC0829k abstractC0829k) {
        XBannerViewPager xBannerViewPager;
        if (abstractC0829k == null || (xBannerViewPager = this.f25430i) == null) {
            return;
        }
        xBannerViewPager.m4842U(true, abstractC0829k);
    }

    public void setHandLoop(boolean z) {
        this.f25411R = z;
    }

    public void setIsClipChildrenMode(boolean z) {
        this.f25415V = z;
    }

    public void setOnItemClickListener(AbstractC6314c abstractC6314c) {
        this.f25424e = abstractC6314c;
    }

    public void setOnPageChangeListener(ViewPager.AbstractC0828j abstractC0828j) {
        this.f25422d = abstractC0828j;
    }

    public void setPageChangeDuration(int i) {
        XBannerViewPager xBannerViewPager = this.f25430i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setScrollDuration(i);
        }
    }

    public void setPageTransformer(EnumC6338k enumC6338k) {
        this.f25412S = enumC6338k;
        if (this.f25430i != null) {
            m4857t();
            List<View> list = this.f25435n;
            if (list == null) {
                list = this.f25436o;
            }
            C6325g.m4837c(list);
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
        this.f25403J.addRule(i2);
    }

    public void setPointPosition(int i) {
        RelativeLayout.LayoutParams layoutParams;
        int i2;
        if (1 == i) {
            layoutParams = this.f25446y;
            i2 = 14;
        } else if (i == 0) {
            layoutParams = this.f25446y;
            i2 = 9;
        } else if (2 != i) {
            return;
        } else {
            layoutParams = this.f25446y;
            i2 = 11;
        }
        layoutParams.addRule(i2);
    }

    public void setPointsIsVisible(boolean z) {
        LinearLayout linearLayout = this.f25429h;
        if (linearLayout != null) {
            linearLayout.setVisibility(z ? 0 : 8);
        }
    }

    public void setShowIndicatorOnlyOne(boolean z) {
        this.f25407N = z;
    }

    public void setSlideScrollMode(int i) {
        this.f25441t = i;
        XBannerViewPager xBannerViewPager = this.f25430i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setOverScrollMode(i);
        }
    }

    public void setViewPagerClipChildren(boolean z) {
        this.f25426f = z;
        XBannerViewPager xBannerViewPager = this.f25430i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setClipChildren(z);
        }
    }

    public void setViewPagerMargin(int i) {
        this.f25419b0 = i;
        XBannerViewPager xBannerViewPager = this.f25430i;
        if (xBannerViewPager != null) {
            xBannerViewPager.setPageMargin(C6325g.m4839a(getContext(), i));
        }
    }

    @Deprecated
    public void setmAdapter(AbstractC6315d abstractC6315d) {
        this.f25402I = abstractC6315d;
    }

    /* renamed from: u */
    public void m4856u(AbstractC6315d abstractC6315d) {
        this.f25402I = abstractC6315d;
    }

    /* renamed from: x */
    public void m4853x(int i, boolean z) {
        if (this.f25430i == null || this.f25434m == null) {
            return;
        }
        if (i > getRealCount() - 1) {
            return;
        }
        if (!this.f25438q && !this.f25411R) {
            this.f25430i.mo14580N(i, z);
            return;
        }
        int currentItem = this.f25430i.getCurrentItem();
        int realCount = i - (currentItem % getRealCount());
        if (realCount < 0) {
            for (int i2 = -1; i2 >= realCount; i2--) {
                this.f25430i.mo14580N(currentItem + i2, z);
            }
        } else if (realCount > 0) {
            for (int i3 = 1; i3 <= realCount; i3++) {
                this.f25430i.mo14580N(currentItem + i3, z);
            }
        }
        if (!this.f25438q) {
            return;
        }
        m4878B();
    }

    /* renamed from: y */
    public void m4852y(int i, List<? extends AbstractC6326a> list) {
        this.f25436o = new ArrayList();
        if (list == null) {
            list = new ArrayList<>();
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f25436o.add(View.inflate(getContext(), i, null));
        }
        if (this.f25436o.isEmpty()) {
            this.f25438q = false;
            this.f25415V = false;
        }
        if ((this.f25438q && this.f25436o.size() < 3) || (this.f25411R && this.f25436o.size() < 3)) {
            ArrayList arrayList = new ArrayList(this.f25436o);
            this.f25435n = arrayList;
            arrayList.add(View.inflate(getContext(), i, null));
            if (this.f25435n.size() == 2) {
                this.f25435n.add(View.inflate(getContext(), i, null));
            }
        }
        m4851z(this.f25436o, list);
    }
}
