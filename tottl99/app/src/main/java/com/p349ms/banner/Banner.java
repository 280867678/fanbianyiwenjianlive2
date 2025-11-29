package com.p349ms.banner;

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
import androidx.viewpager.widget.AbstractC0817a;
import androidx.viewpager.widget.ViewPager;
import com.p349ms.banner.view.ArcShapeView;
import com.p349ms.banner.view.BannerViewPager;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ms.banner.Banner */
/* loaded from: classes.dex */
public class Banner extends FrameLayout implements ViewPager.AbstractC0811j {

    /* renamed from: A */
    private int f22480A;

    /* renamed from: B */
    private List<String> f22481B;

    /* renamed from: C */
    private List f22482C;

    /* renamed from: D */
    private List<ImageView> f22483D;

    /* renamed from: G */
    private Context f22484G;

    /* renamed from: H */
    private BannerViewPager f22485H;

    /* renamed from: I */
    private TextView f22486I;

    /* renamed from: J */
    private TextView f22487J;

    /* renamed from: K */
    private TextView f22488K;

    /* renamed from: L */
    private LinearLayout f22489L;

    /* renamed from: M */
    private LinearLayout f22490M;

    /* renamed from: N */
    private LinearLayout f22491N;

    /* renamed from: O */
    private ImageView f22492O;

    /* renamed from: P */
    private C6120b f22493P;

    /* renamed from: Q */
    private ViewPager.AbstractC0811j f22494Q;

    /* renamed from: R */
    private int f22495R;

    /* renamed from: S */
    private int f22496S;

    /* renamed from: T */
    private int f22497T;

    /* renamed from: U */
    private int f22498U;

    /* renamed from: V */
    private int f22499V;

    /* renamed from: W */
    private int f22500W;

    /* renamed from: a */
    private int f22501a;

    /* renamed from: a0 */
    private C6126f f22502a0;

    /* renamed from: b */
    private int f22503b;

    /* renamed from: b0 */
    private final Runnable f22504b0;

    /* renamed from: c */
    private int f22505c;

    /* renamed from: d */
    private int f22506d;

    /* renamed from: e */
    private int f22507e;

    /* renamed from: f */
    private int f22508f;

    /* renamed from: g */
    private int f22509g;

    /* renamed from: h */
    private int f22510h;

    /* renamed from: i */
    private int f22511i;

    /* renamed from: j */
    private boolean f22512j;

    /* renamed from: k */
    private boolean f22513k;

    /* renamed from: l */
    private boolean f22514l;

    /* renamed from: m */
    private boolean f22515m;

    /* renamed from: n */
    private boolean f22516n;

    /* renamed from: o */
    private int f22517o;

    /* renamed from: p */
    private int f22518p;

    /* renamed from: q */
    private Drawable f22519q;

    /* renamed from: r */
    private Drawable f22520r;

    /* renamed from: s */
    private int f22521s;

    /* renamed from: t */
    private int f22522t;

    /* renamed from: u */
    private int f22523u;

    /* renamed from: v */
    private int f22524v;

    /* renamed from: w */
    private int f22525w;

    /* renamed from: x */
    private int f22526x;

    /* renamed from: y */
    private int f22527y;

    /* renamed from: z */
    private int f22528z;

    /* renamed from: com.ms.banner.Banner$a */
    /* loaded from: classes.dex */
    class RunnableC6119a implements Runnable {
        RunnableC6119a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Banner.this.f22525w > 1) {
                Banner banner = Banner.this;
                banner.f22526x = banner.f22485H.getCurrentItem() + 1;
                if (Banner.this.f22516n) {
                    int unused = Banner.this.f22526x;
                    C6120b unused2 = Banner.this.f22493P;
                    throw null;
                }
                int unused3 = Banner.this.f22526x;
                C6120b unused4 = Banner.this.f22493P;
                throw null;
            }
        }
    }

    /* renamed from: com.ms.banner.Banner$b */
    /* loaded from: classes.dex */
    private class C6120b extends AbstractC0817a {
    }

    public Banner(Context context) {
        this(context, null);
    }

    public Banner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Banner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22501a = 5;
        this.f22503b = 10;
        this.f22509g = 1;
        this.f22510h = GSYVideoView.CHANGE_DELAY_TIME;
        this.f22511i = 800;
        this.f22512j = true;
        this.f22513k = false;
        this.f22514l = false;
        this.f22515m = true;
        this.f22516n = true;
        this.f22517o = C6122b.f22531a;
        this.f22518p = C6122b.f22533c;
        this.f22525w = 0;
        this.f22526x = -1;
        this.f22527y = 0;
        this.f22528z = -1;
        this.f22502a0 = new C6126f();
        this.f22504b0 = new RunnableC6119a();
        this.f22484G = context;
        this.f22481B = new ArrayList();
        this.f22482C = new ArrayList();
        this.f22483D = new ArrayList();
        this.f22507e = context.getResources().getDisplayMetrics().widthPixels / 80;
        m26778k(context, attributeSet);
    }

    /* renamed from: j */
    private void m26777j(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6125e.f22597p);
        this.f22505c = obtainStyledAttributes.getDimensionPixelSize(C6125e.f22545B, this.f22507e);
        this.f22506d = obtainStyledAttributes.getDimensionPixelSize(C6125e.f22606y, this.f22507e);
        this.f22501a = obtainStyledAttributes.getDimensionPixelSize(C6125e.f22544A, 5);
        this.f22503b = obtainStyledAttributes.getDimensionPixelSize(C6125e.f22607z, 10);
        this.f22517o = obtainStyledAttributes.getResourceId(C6125e.f22604w, C6122b.f22531a);
        this.f22518p = obtainStyledAttributes.getResourceId(C6125e.f22605x, C6122b.f22533c);
        this.f22510h = obtainStyledAttributes.getInt(C6125e.f22603v, GSYVideoView.CHANGE_DELAY_TIME);
        this.f22511i = obtainStyledAttributes.getInt(C6125e.f22550G, 800);
        this.f22512j = obtainStyledAttributes.getBoolean(C6125e.f22546C, true);
        this.f22516n = obtainStyledAttributes.getBoolean(C6125e.f22547D, true);
        this.f22522t = obtainStyledAttributes.getColor(C6125e.f22551H, -1);
        this.f22521s = obtainStyledAttributes.getDimensionPixelSize(C6125e.f22552I, -1);
        this.f22523u = obtainStyledAttributes.getColor(C6125e.f22553J, -1);
        this.f22524v = obtainStyledAttributes.getDimensionPixelSize(C6125e.f22554K, -1);
        this.f22508f = obtainStyledAttributes.getResourceId(C6125e.f22602u, C6122b.f22532b);
        this.f22495R = obtainStyledAttributes.getDimensionPixelSize(C6125e.f22548E, 0);
        this.f22496S = obtainStyledAttributes.getDimensionPixelSize(C6125e.f22549F, 0);
        this.f22497T = obtainStyledAttributes.getDimensionPixelSize(C6125e.f22600s, 0);
        this.f22498U = obtainStyledAttributes.getColor(C6125e.f22601t, -1);
        this.f22499V = obtainStyledAttributes.getColor(C6125e.f22599r, -1);
        this.f22500W = obtainStyledAttributes.getInt(C6125e.f22598q, 0);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: k */
    private void m26778k(Context context, AttributeSet attributeSet) {
        m26777j(context, attributeSet);
        View inflate = LayoutInflater.from(context).inflate(C6124d.f22543a, (ViewGroup) this, true);
        this.f22492O = (ImageView) inflate.findViewById(C6123c.f22535b);
        ArcShapeView arcShapeView = (ArcShapeView) inflate.findViewById(C6123c.f22534a);
        if (this.f22497T <= 0) {
            arcShapeView.setVisibility(8);
        } else {
            arcShapeView.setVisibility(0);
            arcShapeView.setArcHeight(this.f22497T);
            arcShapeView.mo22327a(this.f22498U, this.f22499V);
            arcShapeView.setDirection(this.f22500W);
        }
        BannerViewPager bannerViewPager = (BannerViewPager) inflate.findViewById(C6123c.f22537d);
        this.f22485H = bannerViewPager;
        bannerViewPager.setPadding(this.f22495R, 0, this.f22496S, 0);
        this.f22491N = (LinearLayout) inflate.findViewById(C6123c.f22542i);
        this.f22489L = (LinearLayout) inflate.findViewById(C6123c.f22538e);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = this.f22503b;
        this.f22489L.setLayoutParams(layoutParams);
        this.f22490M = (LinearLayout) inflate.findViewById(C6123c.f22539f);
        this.f22486I = (TextView) inflate.findViewById(C6123c.f22536c);
        this.f22488K = (TextView) inflate.findViewById(C6123c.f22540g);
        this.f22487J = (TextView) inflate.findViewById(C6123c.f22541h);
        this.f22492O.setImageResource(this.f22508f);
        m26779l();
    }

    /* renamed from: l */
    private void m26779l() {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("n");
            declaredField.setAccessible(true);
            C6121a c6121a = new C6121a(this.f22485H.getContext());
            c6121a.mo22317a(this.f22511i);
            declaredField.set(this.f22485H, c6121a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: o */
    private int m26780o(int i) {
        int i2 = this.f22525w;
        if (i2 <= 0) {
            return 0;
        }
        if (this.f22516n) {
            i--;
        }
        int i3 = (i + i2) % i2;
        return i3 < 0 ? i3 + i2 : i3;
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
    /* renamed from: a */
    public void mo4844a(int i, float f, int i2) {
        ViewPager.AbstractC0811j abstractC0811j = this.f22494Q;
        if (abstractC0811j != null) {
            abstractC0811j.mo4844a(m26780o(i), f, i2);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
    /* renamed from: c */
    public void mo4846c(int i) {
        ViewPager.AbstractC0811j abstractC0811j = this.f22494Q;
        if (abstractC0811j != null) {
            abstractC0811j.mo4846c(i);
        }
        boolean z = this.f22516n;
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0811j
    /* renamed from: d */
    public void mo4847d(int i) {
        List<ImageView> list;
        int m26780o;
        List<ImageView> list2;
        int m26780o2;
        TextView textView;
        String str;
        this.f22526x = i;
        ViewPager.AbstractC0811j abstractC0811j = this.f22494Q;
        if (abstractC0811j != null) {
            abstractC0811j.mo4847d(m26780o(i));
        }
        int i2 = this.f22509g;
        if (i2 == 1 || i2 == 4 || i2 == 5 || i2 == 6) {
            if (this.f22516n) {
                if (this.f22519q == null || this.f22520r == null) {
                    List<ImageView> list3 = this.f22483D;
                    int i3 = this.f22525w;
                    list3.get(((this.f22480A - 1) + i3) % i3).setImageResource(this.f22518p);
                    list = this.f22483D;
                    m26780o = i - 1;
                    int i4 = this.f22525w;
                    list.get((m26780o + i4) % i4).setImageResource(this.f22517o);
                } else {
                    List<ImageView> list4 = this.f22483D;
                    int i5 = this.f22525w;
                    list4.get(((this.f22480A - 1) + i5) % i5).setImageDrawable(this.f22520r);
                    list2 = this.f22483D;
                    m26780o2 = i - 1;
                    int i6 = this.f22525w;
                    list2.get((m26780o2 + i6) % i6).setImageDrawable(this.f22519q);
                }
            } else if (this.f22519q == null || this.f22520r == null) {
                List<ImageView> list5 = this.f22483D;
                int i7 = this.f22480A;
                int i8 = this.f22525w;
                list5.get((i7 + i8) % i8).setImageResource(this.f22518p);
                list = this.f22483D;
                m26780o = m26780o(i);
                int i42 = this.f22525w;
                list.get((m26780o + i42) % i42).setImageResource(this.f22517o);
            } else {
                List<ImageView> list6 = this.f22483D;
                int i9 = this.f22480A;
                int i10 = this.f22525w;
                list6.get((i9 + i10) % i10).setImageDrawable(this.f22520r);
                list2 = this.f22483D;
                m26780o2 = m26780o(i);
                int i62 = this.f22525w;
                list2.get((m26780o2 + i62) % i62).setImageDrawable(this.f22519q);
            }
            this.f22480A = i;
        }
        int i11 = this.f22509g;
        if (i11 != 2) {
            if (i11 == 3) {
                this.f22487J.setText((m26780o(i) + 1) + "/" + this.f22525w);
            } else if (i11 != 4 && i11 != 5) {
                return;
            }
            textView = this.f22486I;
            str = this.f22481B.get(m26780o(i));
        } else {
            textView = this.f22488K;
            str = (m26780o(i) + 1) + "/" + this.f22525w;
        }
        textView.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            mo22314n();
        } else if (action == 1 || action == 3 || action == 4) {
            mo22313m();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: m */
    public void mo22313m() {
        if (this.f22512j) {
            this.f22502a0.mo22321b(this.f22504b0);
            this.f22502a0.mo22320a(this.f22504b0, this.f22510h);
            this.f22513k = true;
        }
    }

    /* renamed from: n */
    public void mo22314n() {
        if (this.f22512j) {
            this.f22502a0.mo22321b(this.f22504b0);
            this.f22513k = false;
        }
    }

    public void setOnPageChangeListener(ViewPager.AbstractC0811j abstractC0811j) {
        this.f22494Q = abstractC0811j;
    }
}
