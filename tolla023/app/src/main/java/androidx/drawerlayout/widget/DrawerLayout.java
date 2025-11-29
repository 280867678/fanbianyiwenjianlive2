package androidx.drawerlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.content.C0464b;
import androidx.core.graphics.drawable.C0485a;
import com.p385uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1091a;
import p006b.p028g.p038l.C1109e;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p042i.p043a.AbstractC1179a;
import p006b.p042i.p044b.C1190c;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {

    /* renamed from: a */
    private static final int[] f2922a = {16843828};

    /* renamed from: b */
    static final int[] f2923b = {16842931};

    /* renamed from: c */
    static final boolean f2924c;

    /* renamed from: d */
    private static final boolean f2925d;

    /* renamed from: A */
    private float f2926A;

    /* renamed from: B */
    private Drawable f2927B;

    /* renamed from: C */
    private Drawable f2928C;

    /* renamed from: D */
    private Drawable f2929D;

    /* renamed from: G */
    private CharSequence f2930G;

    /* renamed from: H */
    private CharSequence f2931H;

    /* renamed from: I */
    private Object f2932I;

    /* renamed from: J */
    private boolean f2933J;

    /* renamed from: K */
    private Drawable f2934K;

    /* renamed from: L */
    private Drawable f2935L;

    /* renamed from: M */
    private Drawable f2936M;

    /* renamed from: N */
    private Drawable f2937N;

    /* renamed from: O */
    private final ArrayList<View> f2938O;

    /* renamed from: P */
    private Rect f2939P;

    /* renamed from: Q */
    private Matrix f2940Q;

    /* renamed from: e */
    private final C0514c f2941e;

    /* renamed from: f */
    private float f2942f;

    /* renamed from: g */
    private int f2943g;

    /* renamed from: h */
    private int f2944h;

    /* renamed from: i */
    private float f2945i;

    /* renamed from: j */
    private Paint f2946j;

    /* renamed from: k */
    private final C1190c f2947k;

    /* renamed from: l */
    private final C1190c f2948l;

    /* renamed from: m */
    private final C0520h f2949m;

    /* renamed from: n */
    private final C0520h f2950n;

    /* renamed from: o */
    private int f2951o;

    /* renamed from: p */
    private boolean f2952p;

    /* renamed from: q */
    private boolean f2953q;

    /* renamed from: r */
    private int f2954r;

    /* renamed from: s */
    private int f2955s;

    /* renamed from: t */
    private int f2956t;

    /* renamed from: u */
    private int f2957u;

    /* renamed from: v */
    private boolean f2958v;

    /* renamed from: w */
    private boolean f2959w;

    /* renamed from: x */
    private AbstractC0515d f2960x;

    /* renamed from: y */
    private List<AbstractC0515d> f2961y;

    /* renamed from: z */
    private float f2962z;

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$a */
    /* loaded from: classes.dex */
    class View$OnApplyWindowInsetsListenerC0512a implements View.OnApplyWindowInsetsListener {
        View$OnApplyWindowInsetsListenerC0512a() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).m25432O(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$b */
    /* loaded from: classes.dex */
    class C0513b extends C1091a {

        /* renamed from: d */
        private final Rect f2964d = new Rect();

        C0513b() {
        }

        /* renamed from: n */
        private void m25401n(C1124c c1124c, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (DrawerLayout.m25403y(childAt)) {
                    c1124c.m22761c(childAt);
                }
            }
        }

        /* renamed from: o */
        private void m25400o(C1124c c1124c, C1124c c1124c2) {
            Rect rect = this.f2964d;
            c1124c2.m22741m(rect);
            c1124c.m22768X(rect);
            c1124c2.m22739n(rect);
            c1124c.m22767Y(rect);
            c1124c.m22788F0(c1124c2.m22778N());
            c1124c.m22730r0(c1124c2.m22723v());
            c1124c.m22760c0(c1124c2.m22735p());
            c1124c.m22752g0(c1124c2.m22731r());
            c1124c.m22748i0(c1124c2.m22789F());
            c1124c.m22758d0(c1124c2.m22791E());
            c1124c.m22744k0(c1124c2.m22787G());
            c1124c.m22742l0(c1124c2.m22785H());
            c1124c.m22770V(c1124c2.m22797B());
            c1124c.m22714z0(c1124c2.m22780L());
            c1124c.m22736o0(c1124c2.m22783I());
            c1124c.m22765a(c1124c2.m22745k());
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: a */
        public boolean mo22888a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 32) {
                List<CharSequence> text = accessibilityEvent.getText();
                View m25414n = DrawerLayout.this.m25414n();
                if (m25414n == null) {
                    return true;
                }
                CharSequence m25411q = DrawerLayout.this.m25411q(DrawerLayout.this.m25410r(m25414n));
                if (m25411q == null) {
                    return true;
                }
                text.add(m25411q);
                return true;
            }
            return super.mo22888a(view, accessibilityEvent);
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: f */
        public void mo10394f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo10394f(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            if (DrawerLayout.f2924c) {
                super.mo9474g(view, c1124c);
            } else {
                C1124c m22775Q = C1124c.m22775Q(c1124c);
                super.mo9474g(view, m22775Q);
                c1124c.m22796B0(view);
                ViewParent m22632H = C1158w.m22632H(view);
                if (m22632H instanceof View) {
                    c1124c.m22726t0((View) m22632H);
                }
                m25400o(c1124c, m22775Q);
                m22775Q.m22773S();
                m25401n(c1124c, (ViewGroup) view);
            }
            c1124c.m22760c0(DrawerLayout.class.getName());
            c1124c.m22744k0(false);
            c1124c.m22742l0(false);
            c1124c.m22772T(C1124c.C1125a.f5718a);
            c1124c.m22772T(C1124c.C1125a.f5719b);
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: i */
        public boolean mo22884i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f2924c || DrawerLayout.m25403y(view)) {
                return super.mo22884i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$c */
    /* loaded from: classes.dex */
    static final class C0514c extends C1091a {
        C0514c() {
        }

        @Override // p006b.p028g.p038l.C1091a
        /* renamed from: g */
        public void mo9474g(View view, C1124c c1124c) {
            super.mo9474g(view, c1124c);
            if (!DrawerLayout.m25403y(view)) {
                c1124c.m22726t0(null);
            }
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC0515d {
        /* renamed from: a */
        void mo25396a(View view);

        /* renamed from: b */
        void mo6290b(View view);

        /* renamed from: c */
        void mo25395c(int i);

        /* renamed from: d */
        void mo25394d(View view, float f);
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$e */
    /* loaded from: classes.dex */
    public static class C0516e extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f2966a;

        /* renamed from: b */
        float f2967b;

        /* renamed from: c */
        boolean f2968c;

        /* renamed from: d */
        int f2969d;

        public C0516e(int i, int i2) {
            super(i, i2);
            this.f2966a = 0;
        }

        public C0516e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2966a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f2923b);
            this.f2966a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public C0516e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2966a = 0;
        }

        public C0516e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2966a = 0;
        }

        public C0516e(C0516e c0516e) {
            super((ViewGroup.MarginLayoutParams) c0516e);
            this.f2966a = 0;
            this.f2966a = c0516e.f2966a;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$f */
    /* loaded from: classes.dex */
    public static class C0517f extends AbstractC1179a {
        public static final Parcelable.Creator<C0517f> CREATOR = new C0518a();

        /* renamed from: c */
        int f2970c;

        /* renamed from: d */
        int f2971d;

        /* renamed from: e */
        int f2972e;

        /* renamed from: f */
        int f2973f;

        /* renamed from: g */
        int f2974g;

        /* renamed from: androidx.drawerlayout.widget.DrawerLayout$f$a */
        /* loaded from: classes.dex */
        static class C0518a implements Parcelable.ClassLoaderCreator<C0517f> {
            C0518a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0517f createFromParcel(Parcel parcel) {
                return new C0517f(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0517f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0517f(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0517f[] newArray(int i) {
                return new C0517f[i];
            }
        }

        public C0517f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2970c = 0;
            this.f2970c = parcel.readInt();
            this.f2971d = parcel.readInt();
            this.f2972e = parcel.readInt();
            this.f2973f = parcel.readInt();
            this.f2974g = parcel.readInt();
        }

        public C0517f(Parcelable parcelable) {
            super(parcelable);
            this.f2970c = 0;
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f2970c);
            parcel.writeInt(this.f2971d);
            parcel.writeInt(this.f2972e);
            parcel.writeInt(this.f2973f);
            parcel.writeInt(this.f2974g);
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$g */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0519g implements AbstractC0515d {
        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0515d
        /* renamed from: a */
        public void mo25396a(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0515d
        /* renamed from: b */
        public void mo6290b(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0515d
        /* renamed from: c */
        public void mo25395c(int i) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0515d
        /* renamed from: d */
        public void mo25394d(View view, float f) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$h */
    /* loaded from: classes.dex */
    public class C0520h extends C1190c.AbstractC1193c {

        /* renamed from: a */
        private final int f2975a;

        /* renamed from: b */
        private C1190c f2976b;

        /* renamed from: c */
        private final Runnable f2977c = new RunnableC0521a();

        /* renamed from: androidx.drawerlayout.widget.DrawerLayout$h$a */
        /* loaded from: classes.dex */
        class RunnableC0521a implements Runnable {
            RunnableC0521a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C0520h.this.m25392o();
            }
        }

        C0520h(int i) {
            this.f2975a = i;
        }

        /* renamed from: n */
        private void m25393n() {
            int i = 3;
            if (this.f2975a == 3) {
                i = 5;
            }
            View m25416l = DrawerLayout.this.m25416l(i);
            if (m25416l != null) {
                DrawerLayout.this.m25424d(m25416l);
            }
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: a */
        public int mo11118a(View view, int i, int i2) {
            int width;
            int width2;
            if (DrawerLayout.this.m25425c(view, 3)) {
                width2 = -view.getWidth();
                width = 0;
            } else {
                width = DrawerLayout.this.getWidth();
                width2 = width - view.getWidth();
            }
            return Math.max(width2, Math.min(i, width));
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: b */
        public int mo11117b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: d */
        public int mo11304d(View view) {
            if (DrawerLayout.this.m25445B(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: f */
        public void mo22391f(int i, int i2) {
            DrawerLayout drawerLayout;
            int i3;
            if ((i & 1) == 1) {
                drawerLayout = DrawerLayout.this;
                i3 = 3;
            } else {
                drawerLayout = DrawerLayout.this;
                i3 = 5;
            }
            View m25416l = drawerLayout.m25416l(i3);
            if (m25416l == null || DrawerLayout.this.m25412p(m25416l) != 0) {
                return;
            }
            this.f2976b.m22416c(m25416l, i2);
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: g */
        public boolean mo22390g(int i) {
            return false;
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: h */
        public void mo22389h(int i, int i2) {
            DrawerLayout.this.postDelayed(this.f2977c, 160L);
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: i */
        public void mo11303i(View view, int i) {
            ((C0516e) view.getLayoutParams()).f2968c = false;
            m25393n();
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: j */
        public void mo11115j(int i) {
            DrawerLayout.this.m25428S(this.f2975a, i, this.f2976b.m22396w());
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: k */
        public void mo11114k(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = (DrawerLayout.this.m25425c(view, 3) ? i + width : DrawerLayout.this.getWidth() - i) / width;
            DrawerLayout.this.m25430Q(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: l */
        public void mo11113l(View view, float f, float f2) {
            int i;
            float m25409s = DrawerLayout.this.m25409s(view);
            int width = view.getWidth();
            if (DrawerLayout.this.m25425c(view, 3)) {
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                i = (i2 > 0 || (i2 == 0 && m25409s > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f < 0.0f || (f == 0.0f && m25409s > 0.5f)) {
                    width2 -= width;
                }
                i = width2;
            }
            this.f2976b.m22422N(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: m */
        public boolean mo11112m(View view, int i) {
            return DrawerLayout.this.m25445B(view) && DrawerLayout.this.m25425c(view, this.f2975a) && DrawerLayout.this.m25412p(view) == 0;
        }

        /* renamed from: o */
        void m25392o() {
            View m25416l;
            int width;
            int m22395x = this.f2976b.m22395x();
            int i = 0;
            boolean z = this.f2975a == 3;
            if (z) {
                m25416l = DrawerLayout.this.m25416l(3);
                if (m25416l != null) {
                    i = -m25416l.getWidth();
                }
                width = i + m22395x;
            } else {
                m25416l = DrawerLayout.this.m25416l(5);
                width = DrawerLayout.this.getWidth() - m22395x;
            }
            if (m25416l != null) {
                if (((!z || m25416l.getLeft() >= width) && (z || m25416l.getLeft() <= width)) || DrawerLayout.this.m25412p(m25416l) != 0) {
                    return;
                }
                this.f2976b.m22420P(m25416l, width, m25416l.getTop());
                ((C0516e) m25416l.getLayoutParams()).f2968c = true;
                DrawerLayout.this.invalidate();
                m25393n();
                DrawerLayout.this.m25426b();
            }
        }

        /* renamed from: p */
        public void m25391p() {
            DrawerLayout.this.removeCallbacks(this.f2977c);
        }

        /* renamed from: q */
        public void m25390q(C1190c c1190c) {
            this.f2976b = c1190c;
        }
    }

    static {
        boolean z = true;
        int i = Build.VERSION.SDK_INT;
        f2924c = i >= 19;
        if (i < 21) {
            z = false;
        }
        f2925d = z;
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2941e = new C0514c();
        this.f2944h = -1728053248;
        this.f2946j = new Paint();
        this.f2953q = true;
        this.f2954r = 3;
        this.f2955s = 3;
        this.f2956t = 3;
        this.f2957u = 3;
        this.f2934K = null;
        this.f2935L = null;
        this.f2936M = null;
        this.f2937N = null;
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.f2943g = (int) ((64.0f * f) + 0.5f);
        float f2 = 400.0f * f;
        C0520h c0520h = new C0520h(3);
        this.f2949m = c0520h;
        C0520h c0520h2 = new C0520h(5);
        this.f2950n = c0520h2;
        C1190c m22404o = C1190c.m22404o(this, 1.0f, c0520h);
        this.f2947k = m22404o;
        m22404o.m22424L(1);
        m22404o.m22423M(f2);
        c0520h.m25390q(m22404o);
        C1190c m22404o2 = C1190c.m22404o(this, 1.0f, c0520h2);
        this.f2948l = m22404o2;
        m22404o2.m22424L(2);
        m22404o2.m22423M(f2);
        c0520h2.m25390q(m22404o2);
        setFocusableInTouchMode(true);
        C1158w.m22552y0(this, 1);
        C1158w.m22574n0(this, new C0513b());
        setMotionEventSplittingEnabled(false);
        if (C1158w.m22553y(this)) {
            if (Build.VERSION.SDK_INT >= 21) {
                setOnApplyWindowInsetsListener(new View$OnApplyWindowInsetsListenerC0512a());
                setSystemUiVisibility(LogType.UNEXP_ANR);
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f2922a);
                try {
                    this.f2927B = obtainStyledAttributes.getDrawable(0);
                } finally {
                    obtainStyledAttributes.recycle();
                }
            } else {
                this.f2927B = null;
            }
        }
        this.f2942f = f * 10.0f;
        this.f2938O = new ArrayList<>();
    }

    /* renamed from: D */
    private boolean m25443D(float f, float f2, View view) {
        if (this.f2939P == null) {
            this.f2939P = new Rect();
        }
        view.getHitRect(this.f2939P);
        return this.f2939P.contains((int) f, (int) f2);
    }

    /* renamed from: E */
    private boolean m25442E(Drawable drawable, int i) {
        if (drawable == null || !C0485a.m25582h(drawable)) {
            return false;
        }
        C0485a.m25577m(drawable, i);
        return true;
    }

    /* renamed from: L */
    private Drawable m25435L() {
        int m22644B = C1158w.m22644B(this);
        if (m22644B == 0) {
            Drawable drawable = this.f2934K;
            if (drawable != null) {
                m25442E(drawable, m22644B);
                return this.f2934K;
            }
        } else {
            Drawable drawable2 = this.f2935L;
            if (drawable2 != null) {
                m25442E(drawable2, m22644B);
                return this.f2935L;
            }
        }
        return this.f2936M;
    }

    /* renamed from: M */
    private Drawable m25434M() {
        int m22644B = C1158w.m22644B(this);
        if (m22644B == 0) {
            Drawable drawable = this.f2935L;
            if (drawable != null) {
                m25442E(drawable, m22644B);
                return this.f2935L;
            }
        } else {
            Drawable drawable2 = this.f2934K;
            if (drawable2 != null) {
                m25442E(drawable2, m22644B);
                return this.f2934K;
            }
        }
        return this.f2937N;
    }

    /* renamed from: N */
    private void m25433N() {
        if (f2925d) {
            return;
        }
        this.f2928C = m25435L();
        this.f2929D = m25434M();
    }

    /* renamed from: R */
    private void m25429R(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C1158w.m22552y0(childAt, ((z || m25445B(childAt)) && (!z || childAt != view)) ? 4 : 1);
        }
    }

    /* renamed from: k */
    private boolean m25417k(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent m25408t = m25408t(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(m25408t);
            m25408t.recycle();
            return dispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean dispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return dispatchGenericMotionEvent2;
    }

    /* renamed from: t */
    private MotionEvent m25408t(MotionEvent motionEvent, View view) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(getScrollX() - view.getLeft(), getScrollY() - view.getTop());
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f2940Q == null) {
                this.f2940Q = new Matrix();
            }
            matrix.invert(this.f2940Q);
            obtain.transform(this.f2940Q);
        }
        return obtain;
    }

    /* renamed from: u */
    static String m25407u(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    /* renamed from: v */
    private static boolean m25406v(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* renamed from: w */
    private boolean m25405w() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((C0516e) getChildAt(i).getLayoutParams()).f2968c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    private boolean m25404x() {
        return m25414n() != null;
    }

    /* renamed from: y */
    static boolean m25403y(View view) {
        return (C1158w.m22551z(view) == 4 || C1158w.m22551z(view) == 2) ? false : true;
    }

    /* renamed from: A */
    public boolean m25446A(View view) {
        if (m25445B(view)) {
            return (((C0516e) view.getLayoutParams()).f2969d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: B */
    boolean m25445B(View view) {
        int m22842b = C1109e.m22842b(((C0516e) view.getLayoutParams()).f2966a, C1158w.m22644B(view));
        return ((m22842b & 3) == 0 && (m22842b & 5) == 0) ? false : true;
    }

    /* renamed from: C */
    public boolean m25444C(View view) {
        if (m25445B(view)) {
            return ((C0516e) view.getLayoutParams()).f2967b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: F */
    void m25441F(View view, float f) {
        float m25409s = m25409s(view);
        float width = view.getWidth();
        int i = ((int) (width * f)) - ((int) (m25409s * width));
        if (!m25425c(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        m25430Q(view, f);
    }

    /* renamed from: G */
    public void m25440G(int i) {
        m25439H(i, true);
    }

    /* renamed from: H */
    public void m25439H(int i, boolean z) {
        View m25416l = m25416l(i);
        if (m25416l != null) {
            m25437J(m25416l, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m25407u(i));
    }

    /* renamed from: I */
    public void m25438I(View view) {
        m25437J(view, true);
    }

    /* renamed from: J */
    public void m25437J(View view, boolean z) {
        if (!m25445B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C0516e c0516e = (C0516e) view.getLayoutParams();
        if (this.f2953q) {
            c0516e.f2967b = 1.0f;
            c0516e.f2969d = 1;
            m25429R(view, true);
        } else if (z) {
            c0516e.f2969d |= 2;
            if (m25425c(view, 3)) {
                this.f2947k.m22420P(view, 0, view.getTop());
            } else {
                this.f2948l.m22420P(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            m25441F(view, 1.0f);
            m25428S(c0516e.f2966a, 0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    /* renamed from: K */
    public void m25436K(AbstractC0515d abstractC0515d) {
        List<AbstractC0515d> list;
        if (abstractC0515d == null || (list = this.f2961y) == null) {
            return;
        }
        list.remove(abstractC0515d);
    }

    /* renamed from: O */
    public void m25432O(Object obj, boolean z) {
        this.f2932I = obj;
        this.f2933J = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    /* renamed from: P */
    public void m25431P(int i, int i2) {
        View m25416l;
        int m22842b = C1109e.m22842b(i2, C1158w.m22644B(this));
        if (i2 == 3) {
            this.f2954r = i;
        } else if (i2 == 5) {
            this.f2955s = i;
        } else if (i2 == 8388611) {
            this.f2956t = i;
        } else if (i2 == 8388613) {
            this.f2957u = i;
        }
        if (i != 0) {
            (m22842b == 3 ? this.f2947k : this.f2948l).m22417b();
        }
        if (i != 1) {
            if (i != 2 || (m25416l = m25416l(m22842b)) == null) {
                return;
            }
            m25438I(m25416l);
            return;
        }
        View m25416l2 = m25416l(m22842b);
        if (m25416l2 == null) {
            return;
        }
        m25424d(m25416l2);
    }

    /* renamed from: Q */
    void m25430Q(View view, float f) {
        C0516e c0516e = (C0516e) view.getLayoutParams();
        if (f == c0516e.f2967b) {
            return;
        }
        c0516e.f2967b = f;
        m25418j(view, f);
    }

    /* renamed from: S */
    void m25428S(int i, int i2, View view) {
        int m22435A = this.f2947k.m22435A();
        int m22435A2 = this.f2948l.m22435A();
        int i3 = 2;
        if (m22435A == 1 || m22435A2 == 1) {
            i3 = 1;
        } else if (m22435A != 2 && m22435A2 != 2) {
            i3 = 0;
        }
        if (view != null && i2 == 0) {
            float f = ((C0516e) view.getLayoutParams()).f2967b;
            if (f == 0.0f) {
                m25420h(view);
            } else if (f == 1.0f) {
                m25419i(view);
            }
        }
        if (i3 != this.f2951o) {
            this.f2951o = i3;
            List<AbstractC0515d> list = this.f2961y;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f2961y.get(size).mo25395c(i3);
            }
        }
    }

    /* renamed from: a */
    public void m25427a(AbstractC0515d abstractC0515d) {
        if (abstractC0515d == null) {
            return;
        }
        if (this.f2961y == null) {
            this.f2961y = new ArrayList();
        }
        this.f2961y.add(abstractC0515d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (!m25445B(childAt)) {
                this.f2938O.add(childAt);
            } else if (m25446A(childAt)) {
                childAt.addFocusables(arrayList, i, i2);
                z = true;
            }
        }
        if (!z) {
            int size = this.f2938O.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = this.f2938O.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        this.f2938O.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        C1158w.m22552y0(view, (m25415m() != null || m25445B(view)) ? 4 : 1);
        if (!f2924c) {
            C1158w.m22574n0(view, this.f2941e);
        }
    }

    /* renamed from: b */
    void m25426b() {
        if (!this.f2959w) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).dispatchTouchEvent(obtain);
            }
            obtain.recycle();
            this.f2959w = true;
        }
    }

    /* renamed from: c */
    boolean m25425c(View view, int i) {
        return (m25410r(view) & i) == i;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0516e) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            f = Math.max(f, ((C0516e) getChildAt(i).getLayoutParams()).f2967b);
        }
        this.f2945i = f;
        boolean m22405n = this.f2947k.m22405n(true);
        boolean m22405n2 = this.f2948l.m22405n(true);
        if (m22405n || m22405n2) {
            C1158w.m22594d0(this);
        }
    }

    /* renamed from: d */
    public void m25424d(View view) {
        m25423e(view, true);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f2945i <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (m25443D(x, y, childAt) && !m25402z(childAt) && m25417k(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        Drawable drawable;
        int height = getHeight();
        boolean m25402z = m25402z(view);
        int width = getWidth();
        int save = canvas.save();
        int i = 0;
        if (m25402z) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && m25406v(childAt) && m25445B(childAt) && childAt.getHeight() >= height) {
                    if (m25425c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        float f = this.f2945i;
        if (f <= 0.0f || !m25402z) {
            if (this.f2928C != null && m25425c(view, 3)) {
                int intrinsicWidth = this.f2928C.getIntrinsicWidth();
                int right2 = view.getRight();
                float max = Math.max(0.0f, Math.min(right2 / this.f2947k.m22395x(), 1.0f));
                this.f2928C.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
                this.f2928C.setAlpha((int) (max * 255.0f));
                drawable = this.f2928C;
            } else if (this.f2929D != null && m25425c(view, 5)) {
                int intrinsicWidth2 = this.f2929D.getIntrinsicWidth();
                int left2 = view.getLeft();
                float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f2948l.m22395x(), 1.0f));
                this.f2929D.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
                this.f2929D.setAlpha((int) (max2 * 255.0f));
                drawable = this.f2929D;
            }
            drawable.draw(canvas);
        } else {
            int i4 = this.f2944h;
            this.f2946j.setColor((i4 & 16777215) | (((int) ((((-16777216) & i4) >>> 24) * f)) << 24));
            canvas.drawRect(i, 0.0f, width, getHeight(), this.f2946j);
        }
        return drawChild;
    }

    /* renamed from: e */
    public void m25423e(View view, boolean z) {
        C1190c c1190c;
        int width;
        if (!m25445B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C0516e c0516e = (C0516e) view.getLayoutParams();
        if (this.f2953q) {
            c0516e.f2967b = 0.0f;
            c0516e.f2969d = 0;
        } else if (z) {
            c0516e.f2969d |= 4;
            if (m25425c(view, 3)) {
                c1190c = this.f2947k;
                width = -view.getWidth();
            } else {
                c1190c = this.f2948l;
                width = getWidth();
            }
            c1190c.m22420P(view, width, view.getTop());
        } else {
            m25441F(view, 0.0f);
            m25428S(c0516e.f2966a, 0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    /* renamed from: f */
    public void m25422f() {
        m25421g(false);
    }

    /* renamed from: g */
    void m25421g(boolean z) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0516e c0516e = (C0516e) childAt.getLayoutParams();
            if (m25445B(childAt) && (!z || c0516e.f2968c)) {
                z2 |= m25425c(childAt, 3) ? this.f2947k.m22420P(childAt, -childAt.getWidth(), childAt.getTop()) : this.f2948l.m22420P(childAt, getWidth(), childAt.getTop());
                c0516e.f2968c = false;
            }
        }
        this.f2949m.m25391p();
        this.f2950n.m25391p();
        if (z2) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0516e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0516e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0516e ? new C0516e((C0516e) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0516e((ViewGroup.MarginLayoutParams) layoutParams) : new C0516e(layoutParams);
    }

    public float getDrawerElevation() {
        if (f2925d) {
            return this.f2942f;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f2927B;
    }

    /* renamed from: h */
    void m25420h(View view) {
        View rootView;
        C0516e c0516e = (C0516e) view.getLayoutParams();
        if ((c0516e.f2969d & 1) == 1) {
            c0516e.f2969d = 0;
            List<AbstractC0515d> list = this.f2961y;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f2961y.get(size).mo6290b(view);
                }
            }
            m25429R(view, false);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    /* renamed from: i */
    void m25419i(View view) {
        C0516e c0516e = (C0516e) view.getLayoutParams();
        if ((c0516e.f2969d & 1) == 0) {
            c0516e.f2969d = 1;
            List<AbstractC0515d> list = this.f2961y;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f2961y.get(size).mo25396a(view);
                }
            }
            m25429R(view, true);
            if (!hasWindowFocus()) {
                return;
            }
            sendAccessibilityEvent(32);
        }
    }

    /* renamed from: j */
    void m25418j(View view, float f) {
        List<AbstractC0515d> list = this.f2961y;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f2961y.get(size).mo25394d(view, f);
            }
        }
    }

    /* renamed from: l */
    View m25416l(int i) {
        int m22842b = C1109e.m22842b(i, C1158w.m22644B(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((m25410r(childAt) & 7) == m22842b) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: m */
    View m25415m() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((C0516e) childAt.getLayoutParams()).f2969d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: n */
    View m25414n() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m25445B(childAt) && m25444C(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: o */
    public int m25413o(int i) {
        int m22644B = C1158w.m22644B(this);
        if (i == 3) {
            int i2 = this.f2954r;
            if (i2 != 3) {
                return i2;
            }
            int i3 = m22644B == 0 ? this.f2956t : this.f2957u;
            if (i3 == 3) {
                return 0;
            }
            return i3;
        } else if (i == 5) {
            int i4 = this.f2955s;
            if (i4 != 3) {
                return i4;
            }
            int i5 = m22644B == 0 ? this.f2957u : this.f2956t;
            if (i5 == 3) {
                return 0;
            }
            return i5;
        } else if (i == 8388611) {
            int i6 = this.f2956t;
            if (i6 != 3) {
                return i6;
            }
            int i7 = m22644B == 0 ? this.f2954r : this.f2955s;
            if (i7 == 3) {
                return 0;
            }
            return i7;
        } else if (i != 8388613) {
            return 0;
        } else {
            int i8 = this.f2957u;
            if (i8 != 3) {
                return i8;
            }
            int i9 = m22644B == 0 ? this.f2955s : this.f2954r;
            if (i9 == 3) {
                return 0;
            }
            return i9;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2953q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f2953q = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Object obj;
        super.onDraw(canvas);
        if (!this.f2933J || this.f2927B == null) {
            return;
        }
        int systemWindowInsetTop = (Build.VERSION.SDK_INT < 21 || (obj = this.f2932I) == null) ? 0 : ((WindowInsets) obj).getSystemWindowInsetTop();
        if (systemWindowInsetTop <= 0) {
            return;
        }
        this.f2927B.setBounds(0, 0, getWidth(), systemWindowInsetTop);
        this.f2927B.draw(canvas);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
        if (r0 != 3) goto L7;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View m22398u;
        int actionMasked = motionEvent.getActionMasked();
        boolean m22421O = this.f2947k.m22421O(motionEvent) | this.f2948l.m22421O(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f2947k.m22414e(3)) {
                        this.f2949m.m25391p();
                        this.f2950n.m25391p();
                    }
                }
                z = false;
            }
            m25421g(true);
            this.f2958v = false;
            this.f2959w = false;
            z = false;
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f2962z = x;
            this.f2926A = y;
            z = this.f2945i > 0.0f && (m22398u = this.f2947k.m22398u((int) x, (int) y)) != null && m25402z(m22398u);
            this.f2958v = false;
            this.f2959w = false;
        }
        return m22421O || z || m25405w() || this.f2959w;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !m25404x()) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
            View m25414n = m25414n();
            if (m25414n != null && m25412p(m25414n) == 0) {
                m25422f();
            }
            return m25414n != null;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        int i6;
        int measuredHeight;
        int i7;
        int i8;
        this.f2952p = true;
        int i9 = i3 - i;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C0516e c0516e = (C0516e) childAt.getLayoutParams();
                if (m25402z(childAt)) {
                    int i11 = ((ViewGroup.MarginLayoutParams) c0516e).leftMargin;
                    childAt.layout(i11, ((ViewGroup.MarginLayoutParams) c0516e).topMargin, childAt.getMeasuredWidth() + i11, ((ViewGroup.MarginLayoutParams) c0516e).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    if (m25425c(childAt, 3)) {
                        float f2 = measuredWidth;
                        i6 = (-measuredWidth) + ((int) (c0516e.f2967b * f2));
                        f = (measuredWidth + i6) / f2;
                    } else {
                        float f3 = measuredWidth;
                        f = (i9 - i5) / f3;
                        i6 = i9 - ((int) (c0516e.f2967b * f3));
                    }
                    boolean z2 = f != c0516e.f2967b;
                    int i12 = c0516e.f2966a & 112;
                    if (i12 != 16) {
                        if (i12 != 80) {
                            measuredHeight = ((ViewGroup.MarginLayoutParams) c0516e).topMargin;
                            i7 = measuredWidth + i6;
                            i8 = measuredHeight2 + measuredHeight;
                        } else {
                            int i13 = i4 - i2;
                            measuredHeight = (i13 - ((ViewGroup.MarginLayoutParams) c0516e).bottomMargin) - childAt.getMeasuredHeight();
                            i7 = measuredWidth + i6;
                            i8 = i13 - ((ViewGroup.MarginLayoutParams) c0516e).bottomMargin;
                        }
                        childAt.layout(i6, measuredHeight, i7, i8);
                    } else {
                        int i14 = i4 - i2;
                        int i15 = (i14 - measuredHeight2) / 2;
                        int i16 = ((ViewGroup.MarginLayoutParams) c0516e).topMargin;
                        if (i15 < i16) {
                            i15 = i16;
                        } else {
                            int i17 = i15 + measuredHeight2;
                            int i18 = ((ViewGroup.MarginLayoutParams) c0516e).bottomMargin;
                            if (i17 > i14 - i18) {
                                i15 = (i14 - i18) - measuredHeight2;
                            }
                        }
                        childAt.layout(i6, i15, measuredWidth + i6, measuredHeight2 + i15);
                    }
                    if (z2) {
                        m25430Q(childAt, f);
                    }
                    int i19 = c0516e.f2967b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i19) {
                        childAt.setVisibility(i19);
                    }
                }
            }
        }
        this.f2952p = false;
        this.f2953q = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                size = IjkMediaCodecInfo.RANK_SECURE;
            }
            if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                size2 = IjkMediaCodecInfo.RANK_SECURE;
            }
        }
        setMeasuredDimension(size, size2);
        int i3 = 0;
        boolean z = this.f2932I != null && C1158w.m22553y(this);
        int m22644B = C1158w.m22644B(this);
        int childCount = getChildCount();
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                C0516e c0516e = (C0516e) childAt.getLayoutParams();
                if (z) {
                    int m22842b = C1109e.m22842b(c0516e.f2966a, m22644B);
                    boolean m22553y = C1158w.m22553y(childAt);
                    int i5 = Build.VERSION.SDK_INT;
                    if (m22553y) {
                        if (i5 >= 21) {
                            WindowInsets windowInsets = (WindowInsets) this.f2932I;
                            if (m22842b == 3) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), i3, windowInsets.getSystemWindowInsetBottom());
                            } else if (m22842b == 5) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(i3, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                            }
                            childAt.dispatchApplyWindowInsets(windowInsets);
                        }
                    } else if (i5 >= 21) {
                        WindowInsets windowInsets2 = (WindowInsets) this.f2932I;
                        if (m22842b == 3) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), i3, windowInsets2.getSystemWindowInsetBottom());
                        } else if (m22842b == 5) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(i3, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) c0516e).leftMargin = windowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) c0516e).topMargin = windowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) c0516e).rightMargin = windowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) c0516e).bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (m25402z(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) c0516e).leftMargin) - ((ViewGroup.MarginLayoutParams) c0516e).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) c0516e).topMargin) - ((ViewGroup.MarginLayoutParams) c0516e).bottomMargin, 1073741824));
                } else if (!m25445B(childAt)) {
                    throw new IllegalStateException("Child " + childAt + " at index " + i4 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                } else {
                    if (f2925d) {
                        float m22557w = C1158w.m22557w(childAt);
                        float f = this.f2942f;
                        if (m22557w != f) {
                            C1158w.m22558v0(childAt, f);
                        }
                    }
                    int m25410r = m25410r(childAt) & 7;
                    boolean z4 = m25410r == 3;
                    if ((z4 && z2) || (!z4 && z3)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m25407u(m25410r) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z3 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i, this.f2943g + ((ViewGroup.MarginLayoutParams) c0516e).leftMargin + ((ViewGroup.MarginLayoutParams) c0516e).rightMargin, ((ViewGroup.MarginLayoutParams) c0516e).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) c0516e).topMargin + ((ViewGroup.MarginLayoutParams) c0516e).bottomMargin, ((ViewGroup.MarginLayoutParams) c0516e).height));
                    i4++;
                    i3 = 0;
                }
            }
            i4++;
            i3 = 0;
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View m25416l;
        if (!(parcelable instanceof C0517f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0517f c0517f = (C0517f) parcelable;
        super.onRestoreInstanceState(c0517f.m22495n());
        int i = c0517f.f2970c;
        if (i != 0 && (m25416l = m25416l(i)) != null) {
            m25438I(m25416l);
        }
        int i2 = c0517f.f2971d;
        if (i2 != 3) {
            m25431P(i2, 3);
        }
        int i3 = c0517f.f2972e;
        if (i3 != 3) {
            m25431P(i3, 5);
        }
        int i4 = c0517f.f2973f;
        if (i4 != 3) {
            m25431P(i4, 8388611);
        }
        int i5 = c0517f.f2974g;
        if (i5 == 3) {
            return;
        }
        m25431P(i5, 8388613);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        m25433N();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0517f c0517f = new C0517f(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            C0516e c0516e = (C0516e) getChildAt(i).getLayoutParams();
            int i2 = c0516e.f2969d;
            boolean z = true;
            boolean z2 = i2 == 1;
            if (i2 != 2) {
                z = false;
            }
            if (z2 || z) {
                c0517f.f2970c = c0516e.f2966a;
                break;
            }
        }
        c0517f.f2971d = this.f2954r;
        c0517f.f2972e = this.f2955s;
        c0517f.f2973f = this.f2956t;
        c0517f.f2974g = this.f2957u;
        return c0517f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View m25415m;
        this.f2947k.m22430F(motionEvent);
        this.f2948l.m22430F(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                View m22398u = this.f2947k.m22398u((int) x, (int) y);
                if (m22398u != null && m25402z(m22398u)) {
                    float f = x - this.f2962z;
                    float f2 = y - this.f2926A;
                    int m22393z = this.f2947k.m22393z();
                    if ((f * f) + (f2 * f2) < m22393z * m22393z && (m25415m = m25415m()) != null && m25412p(m25415m) != 2) {
                        z = false;
                        m25421g(z);
                        this.f2958v = false;
                    }
                }
                z = true;
                m25421g(z);
                this.f2958v = false;
            } else if (action == 3) {
                m25421g(true);
            }
            return true;
        }
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        this.f2962z = x2;
        this.f2926A = y2;
        this.f2958v = false;
        this.f2959w = false;
        return true;
    }

    /* renamed from: p */
    public int m25412p(View view) {
        if (m25445B(view)) {
            return m25413o(((C0516e) view.getLayoutParams()).f2966a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: q */
    public CharSequence m25411q(int i) {
        int m22842b = C1109e.m22842b(i, C1158w.m22644B(this));
        if (m22842b == 3) {
            return this.f2930G;
        }
        if (m22842b != 5) {
            return null;
        }
        return this.f2931H;
    }

    /* renamed from: r */
    int m25410r(View view) {
        return C1109e.m22842b(((C0516e) view.getLayoutParams()).f2966a, C1158w.m22644B(this));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.f2958v = z;
        if (z) {
            m25421g(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f2952p) {
            super.requestLayout();
        }
    }

    /* renamed from: s */
    float m25409s(View view) {
        return ((C0516e) view.getLayoutParams()).f2967b;
    }

    public void setDrawerElevation(float f) {
        this.f2942f = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (m25445B(childAt)) {
                C1158w.m22558v0(childAt, this.f2942f);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(AbstractC0515d abstractC0515d) {
        AbstractC0515d abstractC0515d2 = this.f2960x;
        if (abstractC0515d2 != null) {
            m25436K(abstractC0515d2);
        }
        if (abstractC0515d != null) {
            m25427a(abstractC0515d);
        }
        this.f2960x = abstractC0515d;
    }

    public void setDrawerLockMode(int i) {
        m25431P(i, 3);
        m25431P(i, 5);
    }

    public void setScrimColor(int i) {
        this.f2944h = i;
        invalidate();
    }

    public void setStatusBarBackground(int i) {
        this.f2927B = i != 0 ? C0464b.m25680d(getContext(), i) : null;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f2927B = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.f2927B = new ColorDrawable(i);
        invalidate();
    }

    /* renamed from: z */
    boolean m25402z(View view) {
        return ((C0516e) view.getLayoutParams()).f2966a == 0;
    }
}
