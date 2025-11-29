package com.p348ms.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.AbstractC0834a;
import androidx.viewpager.widget.ViewPager;
import com.p348ms.banner.view.ArcShapeView;
import com.p348ms.banner.view.BannerViewPager;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ms.banner.Banner */
/* loaded from: classes.dex */
public class Banner extends FrameLayout implements ViewPager.AbstractC0828j {

    /* renamed from: A */
    private int f24632A;

    /* renamed from: B */
    private List<String> f24633B;

    /* renamed from: C */
    private List f24634C;

    /* renamed from: D */
    private List<ImageView> f24635D;

    /* renamed from: G */
    private Context f24636G;

    /* renamed from: H */
    private BannerViewPager f24637H;

    /* renamed from: I */
    private TextView f24638I;

    /* renamed from: J */
    private TextView f24639J;

    /* renamed from: K */
    private TextView f24640K;

    /* renamed from: L */
    private LinearLayout f24641L;

    /* renamed from: M */
    private LinearLayout f24642M;

    /* renamed from: N */
    private LinearLayout f24643N;

    /* renamed from: O */
    private ImageView f24644O;

    /* renamed from: P */
    private C6147b f24645P;

    /* renamed from: Q */
    private ViewPager.AbstractC0828j f24646Q;

    /* renamed from: R */
    private int f24647R;

    /* renamed from: S */
    private int f24648S;

    /* renamed from: T */
    private int f24649T;

    /* renamed from: U */
    private int f24650U;

    /* renamed from: V */
    private int f24651V;

    /* renamed from: W */
    private int f24652W;

    /* renamed from: a */
    private int f24653a;

    /* renamed from: a0 */
    private C6153f f24654a0;

    /* renamed from: b */
    private int f24655b;

    /* renamed from: b0 */
    private final Runnable f24656b0;

    /* renamed from: c */
    private int f24657c;

    /* renamed from: d */
    private int f24658d;

    /* renamed from: e */
    private int f24659e;

    /* renamed from: f */
    private int f24660f;

    /* renamed from: g */
    private int f24661g;

    /* renamed from: h */
    private int f24662h;

    /* renamed from: i */
    private int f24663i;

    /* renamed from: j */
    private boolean f24664j;

    /* renamed from: k */
    private boolean f24665k;

    /* renamed from: l */
    private boolean f24666l;

    /* renamed from: m */
    private boolean f24667m;

    /* renamed from: n */
    private boolean f24668n;

    /* renamed from: o */
    private int f24669o;

    /* renamed from: p */
    private int f24670p;

    /* renamed from: q */
    private Drawable f24671q;

    /* renamed from: r */
    private Drawable f24672r;

    /* renamed from: s */
    private int f24673s;

    /* renamed from: t */
    private int f24674t;

    /* renamed from: u */
    private int f24675u;

    /* renamed from: v */
    private int f24676v;

    /* renamed from: w */
    private int f24677w;

    /* renamed from: x */
    private int f24678x;

    /* renamed from: y */
    private int f24679y;

    /* renamed from: z */
    private int f24680z;

    /* renamed from: com.ms.banner.Banner$a */
    /* loaded from: classes.dex */
    class RunnableC6146a implements Runnable {
        RunnableC6146a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Banner.this.f24677w > 1) {
                Banner banner = Banner.this;
                banner.f24678x = banner.f24637H.getCurrentItem() + 1;
                if (Banner.this.f24668n) {
                    int unused = Banner.this.f24678x;
                    C6147b unused2 = Banner.this.f24645P;
                    throw null;
                }
                int unused3 = Banner.this.f24678x;
                C6147b unused4 = Banner.this.f24645P;
                throw null;
            }
        }
    }

    /* renamed from: com.ms.banner.Banner$b */
    /* loaded from: classes.dex */
    private class C6147b extends AbstractC0834a {
    }

    public Banner(Context context) {
        this(context, null);
    }

    public Banner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Banner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24653a = 5;
        this.f24655b = 10;
        this.f24661g = 1;
        this.f24662h = GSYVideoView.CHANGE_DELAY_TIME;
        this.f24663i = 800;
        this.f24664j = true;
        this.f24665k = false;
        this.f24666l = false;
        this.f24667m = true;
        this.f24668n = true;
        this.f24669o = C6149b.f24683a;
        this.f24670p = C6149b.f24685c;
        this.f24677w = 0;
        this.f24678x = -1;
        this.f24679y = 0;
        this.f24680z = -1;
        this.f24654a0 = new C6153f();
        this.f24656b0 = new RunnableC6146a();
        this.f24636G = context;
        this.f24633B = new ArrayList();
        this.f24634C = new ArrayList();
        this.f24635D = new ArrayList();
        this.f24659e = context.getResources().getDisplayMetrics().widthPixels / 80;
        m5168k(context, attributeSet);
    }

    /* renamed from: j */
    private void m5169j(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6152e.f24749p);
        this.f24657c = obtainStyledAttributes.getDimensionPixelSize(C6152e.f24697B, this.f24659e);
        this.f24658d = obtainStyledAttributes.getDimensionPixelSize(C6152e.f24758y, this.f24659e);
        this.f24653a = obtainStyledAttributes.getDimensionPixelSize(C6152e.f24696A, 5);
        this.f24655b = obtainStyledAttributes.getDimensionPixelSize(C6152e.f24759z, 10);
        this.f24669o = obtainStyledAttributes.getResourceId(C6152e.f24756w, C6149b.f24683a);
        this.f24670p = obtainStyledAttributes.getResourceId(C6152e.f24757x, C6149b.f24685c);
        this.f24662h = obtainStyledAttributes.getInt(C6152e.f24755v, GSYVideoView.CHANGE_DELAY_TIME);
        this.f24663i = obtainStyledAttributes.getInt(C6152e.f24702G, 800);
        this.f24664j = obtainStyledAttributes.getBoolean(C6152e.f24698C, true);
        this.f24668n = obtainStyledAttributes.getBoolean(C6152e.f24699D, true);
        this.f24674t = obtainStyledAttributes.getColor(C6152e.f24703H, -1);
        this.f24673s = obtainStyledAttributes.getDimensionPixelSize(C6152e.f24704I, -1);
        this.f24675u = obtainStyledAttributes.getColor(C6152e.f24705J, -1);
        this.f24676v = obtainStyledAttributes.getDimensionPixelSize(C6152e.f24706K, -1);
        this.f24660f = obtainStyledAttributes.getResourceId(C6152e.f24754u, C6149b.f24684b);
        this.f24647R = obtainStyledAttributes.getDimensionPixelSize(C6152e.f24700E, 0);
        this.f24648S = obtainStyledAttributes.getDimensionPixelSize(C6152e.f24701F, 0);
        this.f24649T = obtainStyledAttributes.getDimensionPixelSize(C6152e.f24752s, 0);
        this.f24650U = obtainStyledAttributes.getColor(C6152e.f24753t, -1);
        this.f24651V = obtainStyledAttributes.getColor(C6152e.f24751r, -1);
        this.f24652W = obtainStyledAttributes.getInt(C6152e.f24750q, 0);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: k */
    private void m5168k(Context context, AttributeSet attributeSet) {
        m5169j(context, attributeSet);
        View inflate = LayoutInflater.from(context).inflate(C6151d.f24695a, (ViewGroup) this, true);
        this.f24644O = (ImageView) inflate.findViewById(C6150c.f24687b);
        ArcShapeView arcShapeView = (ArcShapeView) inflate.findViewById(C6150c.f24686a);
        if (this.f24649T <= 0) {
            arcShapeView.setVisibility(8);
        } else {
            arcShapeView.setVisibility(0);
            arcShapeView.setArcHeight(this.f24649T);
            arcShapeView.m5156a(this.f24650U, this.f24651V);
            arcShapeView.setDirection(this.f24652W);
        }
        BannerViewPager bannerViewPager = (BannerViewPager) inflate.findViewById(C6150c.f24689d);
        this.f24637H = bannerViewPager;
        bannerViewPager.setPadding(this.f24647R, 0, this.f24648S, 0);
        this.f24643N = (LinearLayout) inflate.findViewById(C6150c.f24694i);
        this.f24641L = (LinearLayout) inflate.findViewById(C6150c.f24690e);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = this.f24655b;
        this.f24641L.setLayoutParams(layoutParams);
        this.f24642M = (LinearLayout) inflate.findViewById(C6150c.f24691f);
        this.f24638I = (TextView) inflate.findViewById(C6150c.f24688c);
        this.f24640K = (TextView) inflate.findViewById(C6150c.f24692g);
        this.f24639J = (TextView) inflate.findViewById(C6150c.f24693h);
        this.f24644O.setImageResource(this.f24660f);
        m5167l();
    }

    /* renamed from: l */
    private void m5167l() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("n");
            declaredField.setAccessible(true);
            C6148a c6148a = new C6148a(this.f24637H.getContext());
            c6148a.m5163a(this.f24663i);
            declaredField.set(this.f24637H, c6148a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: o */
    private int m5164o(int i) {
        int i2 = this.f24677w;
        if (i2 <= 0) {
            return 0;
        }
        if (this.f24668n) {
            i--;
        }
        int i3 = (i + i2) % i2;
        return i3 < 0 ? i3 + i2 : i3;
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
    /* renamed from: a */
    public void mo4875a(int i, float f, int i2) {
        ViewPager.AbstractC0828j abstractC0828j = this.f24646Q;
        if (abstractC0828j != null) {
            abstractC0828j.mo4875a(m5164o(i), f, i2);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
    /* renamed from: c */
    public void mo4874c(int i) {
        ViewPager.AbstractC0828j abstractC0828j = this.f24646Q;
        if (abstractC0828j != null) {
            abstractC0828j.mo4874c(i);
        }
        boolean z = this.f24668n;
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0828j
    /* renamed from: d */
    public void mo4873d(int i) {
        List<ImageView> list;
        int m5164o;
        List<ImageView> list2;
        int m5164o2;
        TextView textView;
        String str;
        this.f24678x = i;
        ViewPager.AbstractC0828j abstractC0828j = this.f24646Q;
        if (abstractC0828j != null) {
            abstractC0828j.mo4873d(m5164o(i));
        }
        int i2 = this.f24661g;
        if (i2 == 1 || i2 == 4 || i2 == 5 || i2 == 6) {
            if (this.f24668n) {
                if (this.f24671q == null || this.f24672r == null) {
                    List<ImageView> list3 = this.f24635D;
                    int i3 = this.f24677w;
                    list3.get(((this.f24632A - 1) + i3) % i3).setImageResource(this.f24670p);
                    list = this.f24635D;
                    m5164o = i - 1;
                    int i4 = this.f24677w;
                    list.get((m5164o + i4) % i4).setImageResource(this.f24669o);
                } else {
                    List<ImageView> list4 = this.f24635D;
                    int i5 = this.f24677w;
                    list4.get(((this.f24632A - 1) + i5) % i5).setImageDrawable(this.f24672r);
                    list2 = this.f24635D;
                    m5164o2 = i - 1;
                    int i6 = this.f24677w;
                    list2.get((m5164o2 + i6) % i6).setImageDrawable(this.f24671q);
                }
            } else if (this.f24671q == null || this.f24672r == null) {
                List<ImageView> list5 = this.f24635D;
                int i7 = this.f24632A;
                int i8 = this.f24677w;
                list5.get((i7 + i8) % i8).setImageResource(this.f24670p);
                list = this.f24635D;
                m5164o = m5164o(i);
                int i42 = this.f24677w;
                list.get((m5164o + i42) % i42).setImageResource(this.f24669o);
            } else {
                List<ImageView> list6 = this.f24635D;
                int i9 = this.f24632A;
                int i10 = this.f24677w;
                list6.get((i9 + i10) % i10).setImageDrawable(this.f24672r);
                list2 = this.f24635D;
                m5164o2 = m5164o(i);
                int i62 = this.f24677w;
                list2.get((m5164o2 + i62) % i62).setImageDrawable(this.f24671q);
            }
            this.f24632A = i;
        }
        int i11 = this.f24661g;
        if (i11 != 2) {
            if (i11 == 3) {
                this.f24639J.setText((m5164o(i) + 1) + "/" + this.f24677w);
            } else if (i11 != 4 && i11 != 5) {
                return;
            }
            textView = this.f24638I;
            str = this.f24633B.get(m5164o(i));
        } else {
            textView = this.f24640K;
            str = (m5164o(i) + 1) + "/" + this.f24677w;
        }
        textView.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            m5165n();
        } else if (action == 1 || action == 3 || action == 4) {
            m5166m();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: m */
    public void m5166m() {
        if (this.f24664j) {
            this.f24654a0.m5161b(this.f24656b0);
            this.f24654a0.m5162a(this.f24656b0, this.f24662h);
            this.f24665k = true;
        }
    }

    /* renamed from: n */
    public void m5165n() {
        if (this.f24664j) {
            this.f24654a0.m5161b(this.f24656b0);
            this.f24665k = false;
        }
    }

    public void setOnPageChangeListener(ViewPager.AbstractC0828j abstractC0828j) {
        this.f24646Q = abstractC0828j;
    }
}
