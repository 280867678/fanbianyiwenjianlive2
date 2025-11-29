package com.p353ms.banner;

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
import androidx.viewpager.widget.AbstractC0842a;
import androidx.viewpager.widget.ViewPager;
import com.p353ms.banner.view.ArcShapeView;
import com.p353ms.banner.view.BannerViewPager;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ms.banner.Banner */
/* loaded from: classes.dex */
public class Banner extends FrameLayout implements ViewPager.AbstractC0835j {

    /* renamed from: A */
    private int f25390A;

    /* renamed from: B */
    private List<String> f25391B;

    /* renamed from: C */
    private List f25392C;

    /* renamed from: D */
    private List<ImageView> f25393D;

    /* renamed from: G */
    private Context f25394G;

    /* renamed from: H */
    private BannerViewPager f25395H;

    /* renamed from: I */
    private TextView f25396I;

    /* renamed from: J */
    private TextView f25397J;

    /* renamed from: K */
    private TextView f25398K;

    /* renamed from: L */
    private LinearLayout f25399L;

    /* renamed from: M */
    private LinearLayout f25400M;

    /* renamed from: N */
    private LinearLayout f25401N;

    /* renamed from: O */
    private ImageView f25402O;

    /* renamed from: P */
    private C6489b f25403P;

    /* renamed from: Q */
    private ViewPager.AbstractC0835j f25404Q;

    /* renamed from: R */
    private int f25405R;

    /* renamed from: S */
    private int f25406S;

    /* renamed from: T */
    private int f25407T;

    /* renamed from: U */
    private int f25408U;

    /* renamed from: V */
    private int f25409V;

    /* renamed from: W */
    private int f25410W;

    /* renamed from: a */
    private int f25411a;

    /* renamed from: a0 */
    private C6495f f25412a0;

    /* renamed from: b */
    private int f25413b;

    /* renamed from: b0 */
    private final Runnable f25414b0;

    /* renamed from: c */
    private int f25415c;

    /* renamed from: d */
    private int f25416d;

    /* renamed from: e */
    private int f25417e;

    /* renamed from: f */
    private int f25418f;

    /* renamed from: g */
    private int f25419g;

    /* renamed from: h */
    private int f25420h;

    /* renamed from: i */
    private int f25421i;

    /* renamed from: j */
    private boolean f25422j;

    /* renamed from: k */
    private boolean f25423k;

    /* renamed from: l */
    private boolean f25424l;

    /* renamed from: m */
    private boolean f25425m;

    /* renamed from: n */
    private boolean f25426n;

    /* renamed from: o */
    private int f25427o;

    /* renamed from: p */
    private int f25428p;

    /* renamed from: q */
    private Drawable f25429q;

    /* renamed from: r */
    private Drawable f25430r;

    /* renamed from: s */
    private int f25431s;

    /* renamed from: t */
    private int f25432t;

    /* renamed from: u */
    private int f25433u;

    /* renamed from: v */
    private int f25434v;

    /* renamed from: w */
    private int f25435w;

    /* renamed from: x */
    private int f25436x;

    /* renamed from: y */
    private int f25437y;

    /* renamed from: z */
    private int f25438z;

    /* renamed from: com.ms.banner.Banner$a */
    /* loaded from: classes.dex */
    class RunnableC6488a implements Runnable {
        RunnableC6488a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Banner.this.f25435w > 1) {
                Banner banner = Banner.this;
                banner.f25436x = banner.f25395H.getCurrentItem() + 1;
                if (Banner.this.f25426n) {
                    int unused = Banner.this.f25436x;
                    C6489b unused2 = Banner.this.f25403P;
                    throw null;
                }
                int unused3 = Banner.this.f25436x;
                C6489b unused4 = Banner.this.f25403P;
                throw null;
            }
        }
    }

    /* renamed from: com.ms.banner.Banner$b */
    /* loaded from: classes.dex */
    private class C6489b extends AbstractC0842a {
    }

    public Banner(Context context) {
        this(context, null);
    }

    public Banner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Banner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25411a = 5;
        this.f25413b = 10;
        this.f25419g = 1;
        this.f25420h = GSYVideoView.CHANGE_DELAY_TIME;
        this.f25421i = 800;
        this.f25422j = true;
        this.f25423k = false;
        this.f25424l = false;
        this.f25425m = true;
        this.f25426n = true;
        this.f25427o = C6491b.f25441a;
        this.f25428p = C6491b.f25443c;
        this.f25435w = 0;
        this.f25436x = -1;
        this.f25437y = 0;
        this.f25438z = -1;
        this.f25412a0 = new C6495f();
        this.f25414b0 = new RunnableC6488a();
        this.f25394G = context;
        this.f25391B = new ArrayList();
        this.f25392C = new ArrayList();
        this.f25393D = new ArrayList();
        this.f25417e = context.getResources().getDisplayMetrics().widthPixels / 80;
        m5295k(context, attributeSet);
    }

    /* renamed from: j */
    private void m5296j(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6494e.f25507p);
        this.f25415c = obtainStyledAttributes.getDimensionPixelSize(C6494e.f25455B, this.f25417e);
        this.f25416d = obtainStyledAttributes.getDimensionPixelSize(C6494e.f25516y, this.f25417e);
        this.f25411a = obtainStyledAttributes.getDimensionPixelSize(C6494e.f25454A, 5);
        this.f25413b = obtainStyledAttributes.getDimensionPixelSize(C6494e.f25517z, 10);
        this.f25427o = obtainStyledAttributes.getResourceId(C6494e.f25514w, C6491b.f25441a);
        this.f25428p = obtainStyledAttributes.getResourceId(C6494e.f25515x, C6491b.f25443c);
        this.f25420h = obtainStyledAttributes.getInt(C6494e.f25513v, GSYVideoView.CHANGE_DELAY_TIME);
        this.f25421i = obtainStyledAttributes.getInt(C6494e.f25460G, 800);
        this.f25422j = obtainStyledAttributes.getBoolean(C6494e.f25456C, true);
        this.f25426n = obtainStyledAttributes.getBoolean(C6494e.f25457D, true);
        this.f25432t = obtainStyledAttributes.getColor(C6494e.f25461H, -1);
        this.f25431s = obtainStyledAttributes.getDimensionPixelSize(C6494e.f25462I, -1);
        this.f25433u = obtainStyledAttributes.getColor(C6494e.f25463J, -1);
        this.f25434v = obtainStyledAttributes.getDimensionPixelSize(C6494e.f25464K, -1);
        this.f25418f = obtainStyledAttributes.getResourceId(C6494e.f25512u, C6491b.f25442b);
        this.f25405R = obtainStyledAttributes.getDimensionPixelSize(C6494e.f25458E, 0);
        this.f25406S = obtainStyledAttributes.getDimensionPixelSize(C6494e.f25459F, 0);
        this.f25407T = obtainStyledAttributes.getDimensionPixelSize(C6494e.f25510s, 0);
        this.f25408U = obtainStyledAttributes.getColor(C6494e.f25511t, -1);
        this.f25409V = obtainStyledAttributes.getColor(C6494e.f25509r, -1);
        this.f25410W = obtainStyledAttributes.getInt(C6494e.f25508q, 0);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: k */
    private void m5295k(Context context, AttributeSet attributeSet) {
        m5296j(context, attributeSet);
        View inflate = LayoutInflater.from(context).inflate(C6493d.f25453a, (ViewGroup) this, true);
        this.f25402O = (ImageView) inflate.findViewById(C6492c.f25445b);
        ArcShapeView arcShapeView = (ArcShapeView) inflate.findViewById(C6492c.f25444a);
        if (this.f25407T <= 0) {
            arcShapeView.setVisibility(8);
        } else {
            arcShapeView.setVisibility(0);
            arcShapeView.setArcHeight(this.f25407T);
            arcShapeView.m5283a(this.f25408U, this.f25409V);
            arcShapeView.setDirection(this.f25410W);
        }
        BannerViewPager bannerViewPager = (BannerViewPager) inflate.findViewById(C6492c.f25447d);
        this.f25395H = bannerViewPager;
        bannerViewPager.setPadding(this.f25405R, 0, this.f25406S, 0);
        this.f25401N = (LinearLayout) inflate.findViewById(C6492c.f25452i);
        this.f25399L = (LinearLayout) inflate.findViewById(C6492c.f25448e);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = this.f25413b;
        this.f25399L.setLayoutParams(layoutParams);
        this.f25400M = (LinearLayout) inflate.findViewById(C6492c.f25449f);
        this.f25396I = (TextView) inflate.findViewById(C6492c.f25446c);
        this.f25398K = (TextView) inflate.findViewById(C6492c.f25450g);
        this.f25397J = (TextView) inflate.findViewById(C6492c.f25451h);
        this.f25402O.setImageResource(this.f25418f);
        m5294l();
    }

    /* renamed from: l */
    private void m5294l() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            C6490a c6490a = new C6490a(this.f25395H.getContext());
            c6490a.m5290a(this.f25421i);
            declaredField.set(this.f25395H, c6490a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: o */
    private int m5291o(int i) {
        int i2 = this.f25435w;
        if (i2 <= 0) {
            return 0;
        }
        if (this.f25426n) {
            i--;
        }
        int i3 = (i + i2) % i2;
        return i3 < 0 ? i3 + i2 : i3;
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: b */
    public void mo5002b(int i, float f, int i2) {
        ViewPager.AbstractC0835j abstractC0835j = this.f25404Q;
        if (abstractC0835j != null) {
            abstractC0835j.mo5002b(m5291o(i), f, i2);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: c */
    public void mo5001c(int i) {
        ViewPager.AbstractC0835j abstractC0835j = this.f25404Q;
        if (abstractC0835j != null) {
            abstractC0835j.mo5001c(i);
        }
        boolean z = this.f25426n;
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: d */
    public void mo5000d(int i) {
        List<ImageView> list;
        int m5291o;
        List<ImageView> list2;
        int m5291o2;
        TextView textView;
        String str;
        this.f25436x = i;
        ViewPager.AbstractC0835j abstractC0835j = this.f25404Q;
        if (abstractC0835j != null) {
            abstractC0835j.mo5000d(m5291o(i));
        }
        int i2 = this.f25419g;
        if (i2 == 1 || i2 == 4 || i2 == 5 || i2 == 6) {
            if (this.f25426n) {
                if (this.f25429q == null || this.f25430r == null) {
                    List<ImageView> list3 = this.f25393D;
                    int i3 = this.f25435w;
                    list3.get(((this.f25390A - 1) + i3) % i3).setImageResource(this.f25428p);
                    list = this.f25393D;
                    m5291o = i - 1;
                    int i4 = this.f25435w;
                    list.get((m5291o + i4) % i4).setImageResource(this.f25427o);
                } else {
                    List<ImageView> list4 = this.f25393D;
                    int i5 = this.f25435w;
                    list4.get(((this.f25390A - 1) + i5) % i5).setImageDrawable(this.f25430r);
                    list2 = this.f25393D;
                    m5291o2 = i - 1;
                    int i6 = this.f25435w;
                    list2.get((m5291o2 + i6) % i6).setImageDrawable(this.f25429q);
                }
            } else if (this.f25429q == null || this.f25430r == null) {
                List<ImageView> list5 = this.f25393D;
                int i7 = this.f25390A;
                int i8 = this.f25435w;
                list5.get((i7 + i8) % i8).setImageResource(this.f25428p);
                list = this.f25393D;
                m5291o = m5291o(i);
                int i42 = this.f25435w;
                list.get((m5291o + i42) % i42).setImageResource(this.f25427o);
            } else {
                List<ImageView> list6 = this.f25393D;
                int i9 = this.f25390A;
                int i10 = this.f25435w;
                list6.get((i9 + i10) % i10).setImageDrawable(this.f25430r);
                list2 = this.f25393D;
                m5291o2 = m5291o(i);
                int i62 = this.f25435w;
                list2.get((m5291o2 + i62) % i62).setImageDrawable(this.f25429q);
            }
            this.f25390A = i;
        }
        int i11 = this.f25419g;
        if (i11 != 2) {
            if (i11 == 3) {
                this.f25397J.setText((m5291o(i) + 1) + "/" + this.f25435w);
            } else if (i11 != 4 && i11 != 5) {
                return;
            }
            textView = this.f25396I;
            str = this.f25391B.get(m5291o(i));
        } else {
            textView = this.f25398K;
            str = (m5291o(i) + 1) + "/" + this.f25435w;
        }
        textView.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            m5292n();
        } else if (action == 1 || action == 3 || action == 4) {
            m5293m();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: m */
    public void m5293m() {
        if (this.f25422j) {
            this.f25412a0.m5288b(this.f25414b0);
            this.f25412a0.m5289a(this.f25414b0, this.f25420h);
            this.f25423k = true;
        }
    }

    /* renamed from: n */
    public void m5292n() {
        if (this.f25422j) {
            this.f25412a0.m5288b(this.f25414b0);
            this.f25423k = false;
        }
    }

    public void setOnPageChangeListener(ViewPager.AbstractC0835j abstractC0835j) {
        this.f25404Q = abstractC0835j;
    }
}
