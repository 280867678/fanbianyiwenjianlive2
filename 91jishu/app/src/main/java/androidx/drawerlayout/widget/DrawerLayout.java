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
import com.p380uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1083a;
import p006b.p028g.p038l.C1101e;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p042i.p043a.AbstractC1171a;
import p006b.p042i.p044b.C1182c;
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
    private final C1182c f2947k;

    /* renamed from: l */
    private final C1182c f2948l;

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
            ((DrawerLayout) view).m24397O(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$b */
    /* loaded from: classes.dex */
    class C0513b extends C1083a {

        /* renamed from: d */
        private final Rect f2964d = new Rect();

        C0513b() {
        }

        /* renamed from: n */
        private void m24366n(C1116c c1116c, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (DrawerLayout.m24368y(childAt)) {
                    c1116c.m21716c(childAt);
                }
            }
        }

        /* renamed from: o */
        private void m24365o(C1116c c1116c, C1116c c1116c2) {
            Rect rect = this.f2964d;
            c1116c2.m21696m(rect);
            c1116c.m21723X(rect);
            c1116c2.m21694n(rect);
            c1116c.m21722Y(rect);
            c1116c.m21743F0(c1116c2.m21733N());
            c1116c.m21685r0(c1116c2.m21678v());
            c1116c.m21715c0(c1116c2.m21690p());
            c1116c.m21707g0(c1116c2.m21686r());
            c1116c.m21703i0(c1116c2.m21744F());
            c1116c.m21713d0(c1116c2.m21746E());
            c1116c.m21699k0(c1116c2.m21742G());
            c1116c.m21697l0(c1116c2.m21740H());
            c1116c.m21725V(c1116c2.m21752B());
            c1116c.m21669z0(c1116c2.m21735L());
            c1116c.m21691o0(c1116c2.m21738I());
            c1116c.m21720a(c1116c2.m21700k());
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: a */
        public boolean mo21843a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 32) {
                List<CharSequence> text = accessibilityEvent.getText();
                View m24379n = DrawerLayout.this.m24379n();
                if (m24379n == null) {
                    return true;
                }
                CharSequence m24376q = DrawerLayout.this.m24376q(DrawerLayout.this.m24375r(m24379n));
                if (m24376q == null) {
                    return true;
                }
                text.add(m24376q);
                return true;
            }
            return super.mo21843a(view, accessibilityEvent);
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: f */
        public void mo9484f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo9484f(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            if (DrawerLayout.f2924c) {
                super.mo8564g(view, c1116c);
            } else {
                C1116c m21730Q = C1116c.m21730Q(c1116c);
                super.mo8564g(view, m21730Q);
                c1116c.m21751B0(view);
                ViewParent m21587H = C1150w.m21587H(view);
                if (m21587H instanceof View) {
                    c1116c.m21681t0((View) m21587H);
                }
                m24365o(c1116c, m21730Q);
                m21730Q.m21728S();
                m24366n(c1116c, (ViewGroup) view);
            }
            c1116c.m21715c0(DrawerLayout.class.getName());
            c1116c.m21699k0(false);
            c1116c.m21697l0(false);
            c1116c.m21727T(C1116c.C1117a.f5733a);
            c1116c.m21727T(C1116c.C1117a.f5734b);
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: i */
        public boolean mo21839i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f2924c || DrawerLayout.m24368y(view)) {
                return super.mo21839i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$c */
    /* loaded from: classes.dex */
    static final class C0514c extends C1083a {
        C0514c() {
        }

        @Override // p006b.p028g.p038l.C1083a
        /* renamed from: g */
        public void mo8564g(View view, C1116c c1116c) {
            super.mo8564g(view, c1116c);
            if (!DrawerLayout.m24368y(view)) {
                c1116c.m21681t0(null);
            }
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC0515d {
        /* renamed from: a */
        void mo24361a(View view);

        /* renamed from: b */
        void mo6016b(View view);

        /* renamed from: c */
        void mo24360c(int i);

        /* renamed from: d */
        void mo24359d(View view, float f);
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
    public static class C0517f extends AbstractC1171a {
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

        @Override // p006b.p042i.p043a.AbstractC1171a, android.os.Parcelable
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
        public void mo24361a(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0515d
        /* renamed from: b */
        public void mo6016b(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0515d
        /* renamed from: c */
        public void mo24360c(int i) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0515d
        /* renamed from: d */
        public void mo24359d(View view, float f) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$h */
    /* loaded from: classes.dex */
    public class C0520h extends C1182c.AbstractC1185c {

        /* renamed from: a */
        private final int f2975a;

        /* renamed from: b */
        private C1182c f2976b;

        /* renamed from: c */
        private final Runnable f2977c = new RunnableC0521a();

        /* renamed from: androidx.drawerlayout.widget.DrawerLayout$h$a */
        /* loaded from: classes.dex */
        class RunnableC0521a implements Runnable {
            RunnableC0521a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C0520h.this.m24357o();
            }
        }

        C0520h(int i) {
            this.f2975a = i;
        }

        /* renamed from: n */
        private void m24358n() {
            int i = 3;
            if (this.f2975a == 3) {
                i = 5;
            }
            View m24381l = DrawerLayout.this.m24381l(i);
            if (m24381l != null) {
                DrawerLayout.this.m24389d(m24381l);
            }
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: a */
        public int mo10208a(View view, int i, int i2) {
            int width;
            int width2;
            if (DrawerLayout.this.m24390c(view, 3)) {
                width2 = -view.getWidth();
                width = 0;
            } else {
                width = DrawerLayout.this.getWidth();
                width2 = width - view.getWidth();
            }
            return Math.max(width2, Math.min(i, width));
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: b */
        public int mo10207b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: d */
        public int mo10394d(View view) {
            if (DrawerLayout.this.m24410B(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: f */
        public void mo21346f(int i, int i2) {
            DrawerLayout drawerLayout;
            int i3;
            if ((i & 1) == 1) {
                drawerLayout = DrawerLayout.this;
                i3 = 3;
            } else {
                drawerLayout = DrawerLayout.this;
                i3 = 5;
            }
            View m24381l = drawerLayout.m24381l(i3);
            if (m24381l == null || DrawerLayout.this.m24377p(m24381l) != 0) {
                return;
            }
            this.f2976b.m21371c(m24381l, i2);
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: g */
        public boolean mo21345g(int i) {
            return false;
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: h */
        public void mo21344h(int i, int i2) {
            DrawerLayout.this.postDelayed(this.f2977c, 160L);
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: i */
        public void mo10393i(View view, int i) {
            ((C0516e) view.getLayoutParams()).f2968c = false;
            m24358n();
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: j */
        public void mo10205j(int i) {
            DrawerLayout.this.m24393S(this.f2975a, i, this.f2976b.m21351w());
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: k */
        public void mo10204k(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = (DrawerLayout.this.m24390c(view, 3) ? i + width : DrawerLayout.this.getWidth() - i) / width;
            DrawerLayout.this.m24395Q(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: l */
        public void mo10203l(View view, float f, float f2) {
            int i;
            float m24374s = DrawerLayout.this.m24374s(view);
            int width = view.getWidth();
            if (DrawerLayout.this.m24390c(view, 3)) {
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                i = (i2 > 0 || (i2 == 0 && m24374s > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f < 0.0f || (f == 0.0f && m24374s > 0.5f)) {
                    width2 -= width;
                }
                i = width2;
            }
            this.f2976b.m21377N(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // p006b.p042i.p044b.C1182c.AbstractC1185c
        /* renamed from: m */
        public boolean mo10202m(View view, int i) {
            return DrawerLayout.this.m24410B(view) && DrawerLayout.this.m24390c(view, this.f2975a) && DrawerLayout.this.m24377p(view) == 0;
        }

        /* renamed from: o */
        void m24357o() {
            View m24381l;
            int width;
            int m21350x = this.f2976b.m21350x();
            int i = 0;
            boolean z = this.f2975a == 3;
            if (z) {
                m24381l = DrawerLayout.this.m24381l(3);
                if (m24381l != null) {
                    i = -m24381l.getWidth();
                }
                width = i + m21350x;
            } else {
                m24381l = DrawerLayout.this.m24381l(5);
                width = DrawerLayout.this.getWidth() - m21350x;
            }
            if (m24381l != null) {
                if (((!z || m24381l.getLeft() >= width) && (z || m24381l.getLeft() <= width)) || DrawerLayout.this.m24377p(m24381l) != 0) {
                    return;
                }
                this.f2976b.m21375P(m24381l, width, m24381l.getTop());
                ((C0516e) m24381l.getLayoutParams()).f2968c = true;
                DrawerLayout.this.invalidate();
                m24358n();
                DrawerLayout.this.m24391b();
            }
        }

        /* renamed from: p */
        public void m24356p() {
            DrawerLayout.this.removeCallbacks(this.f2977c);
        }

        /* renamed from: q */
        public void m24355q(C1182c c1182c) {
            this.f2976b = c1182c;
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
        C1182c m21359o = C1182c.m21359o(this, 1.0f, c0520h);
        this.f2947k = m21359o;
        m21359o.m21379L(1);
        m21359o.m21378M(f2);
        c0520h.m24355q(m21359o);
        C1182c m21359o2 = C1182c.m21359o(this, 1.0f, c0520h2);
        this.f2948l = m21359o2;
        m21359o2.m21379L(2);
        m21359o2.m21378M(f2);
        c0520h2.m24355q(m21359o2);
        setFocusableInTouchMode(true);
        C1150w.m21507y0(this, 1);
        C1150w.m21529n0(this, new C0513b());
        setMotionEventSplittingEnabled(false);
        if (C1150w.m21508y(this)) {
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
    private boolean m24408D(float f, float f2, View view) {
        if (this.f2939P == null) {
            this.f2939P = new Rect();
        }
        view.getHitRect(this.f2939P);
        return this.f2939P.contains((int) f, (int) f2);
    }

    /* renamed from: E */
    private boolean m24407E(Drawable drawable, int i) {
        if (drawable == null || !C0485a.m24547h(drawable)) {
            return false;
        }
        C0485a.m24542m(drawable, i);
        return true;
    }

    /* renamed from: L */
    private Drawable m24400L() {
        int m21599B = C1150w.m21599B(this);
        if (m21599B == 0) {
            Drawable drawable = this.f2934K;
            if (drawable != null) {
                m24407E(drawable, m21599B);
                return this.f2934K;
            }
        } else {
            Drawable drawable2 = this.f2935L;
            if (drawable2 != null) {
                m24407E(drawable2, m21599B);
                return this.f2935L;
            }
        }
        return this.f2936M;
    }

    /* renamed from: M */
    private Drawable m24399M() {
        int m21599B = C1150w.m21599B(this);
        if (m21599B == 0) {
            Drawable drawable = this.f2935L;
            if (drawable != null) {
                m24407E(drawable, m21599B);
                return this.f2935L;
            }
        } else {
            Drawable drawable2 = this.f2934K;
            if (drawable2 != null) {
                m24407E(drawable2, m21599B);
                return this.f2934K;
            }
        }
        return this.f2937N;
    }

    /* renamed from: N */
    private void m24398N() {
        if (f2925d) {
            return;
        }
        this.f2928C = m24400L();
        this.f2929D = m24399M();
    }

    /* renamed from: R */
    private void m24394R(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C1150w.m21507y0(childAt, ((z || m24410B(childAt)) && (!z || childAt != view)) ? 4 : 1);
        }
    }

    /* renamed from: k */
    private boolean m24382k(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent m24373t = m24373t(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(m24373t);
            m24373t.recycle();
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
    private MotionEvent m24373t(MotionEvent motionEvent, View view) {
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
    static String m24372u(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    /* renamed from: v */
    private static boolean m24371v(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* renamed from: w */
    private boolean m24370w() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((C0516e) getChildAt(i).getLayoutParams()).f2968c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    private boolean m24369x() {
        return m24379n() != null;
    }

    /* renamed from: y */
    static boolean m24368y(View view) {
        return (C1150w.m21506z(view) == 4 || C1150w.m21506z(view) == 2) ? false : true;
    }

    /* renamed from: A */
    public boolean m24411A(View view) {
        if (m24410B(view)) {
            return (((C0516e) view.getLayoutParams()).f2969d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: B */
    boolean m24410B(View view) {
        int m21797b = C1101e.m21797b(((C0516e) view.getLayoutParams()).f2966a, C1150w.m21599B(view));
        return ((m21797b & 3) == 0 && (m21797b & 5) == 0) ? false : true;
    }

    /* renamed from: C */
    public boolean m24409C(View view) {
        if (m24410B(view)) {
            return ((C0516e) view.getLayoutParams()).f2967b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: F */
    void m24406F(View view, float f) {
        float m24374s = m24374s(view);
        float width = view.getWidth();
        int i = ((int) (width * f)) - ((int) (m24374s * width));
        if (!m24390c(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        m24395Q(view, f);
    }

    /* renamed from: G */
    public void m24405G(int i) {
        m24404H(i, true);
    }

    /* renamed from: H */
    public void m24404H(int i, boolean z) {
        View m24381l = m24381l(i);
        if (m24381l != null) {
            m24402J(m24381l, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m24372u(i));
    }

    /* renamed from: I */
    public void m24403I(View view) {
        m24402J(view, true);
    }

    /* renamed from: J */
    public void m24402J(View view, boolean z) {
        if (!m24410B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C0516e c0516e = (C0516e) view.getLayoutParams();
        if (this.f2953q) {
            c0516e.f2967b = 1.0f;
            c0516e.f2969d = 1;
            m24394R(view, true);
        } else if (z) {
            c0516e.f2969d |= 2;
            if (m24390c(view, 3)) {
                this.f2947k.m21375P(view, 0, view.getTop());
            } else {
                this.f2948l.m21375P(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            m24406F(view, 1.0f);
            m24393S(c0516e.f2966a, 0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    /* renamed from: K */
    public void m24401K(AbstractC0515d abstractC0515d) {
        List<AbstractC0515d> list;
        if (abstractC0515d == null || (list = this.f2961y) == null) {
            return;
        }
        list.remove(abstractC0515d);
    }

    /* renamed from: O */
    public void m24397O(Object obj, boolean z) {
        this.f2932I = obj;
        this.f2933J = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    /* renamed from: P */
    public void m24396P(int i, int i2) {
        View m24381l;
        int m21797b = C1101e.m21797b(i2, C1150w.m21599B(this));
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
            (m21797b == 3 ? this.f2947k : this.f2948l).m21372b();
        }
        if (i != 1) {
            if (i != 2 || (m24381l = m24381l(m21797b)) == null) {
                return;
            }
            m24403I(m24381l);
            return;
        }
        View m24381l2 = m24381l(m21797b);
        if (m24381l2 == null) {
            return;
        }
        m24389d(m24381l2);
    }

    /* renamed from: Q */
    void m24395Q(View view, float f) {
        C0516e c0516e = (C0516e) view.getLayoutParams();
        if (f == c0516e.f2967b) {
            return;
        }
        c0516e.f2967b = f;
        m24383j(view, f);
    }

    /* renamed from: S */
    void m24393S(int i, int i2, View view) {
        int m21390A = this.f2947k.m21390A();
        int m21390A2 = this.f2948l.m21390A();
        int i3 = 2;
        if (m21390A == 1 || m21390A2 == 1) {
            i3 = 1;
        } else if (m21390A != 2 && m21390A2 != 2) {
            i3 = 0;
        }
        if (view != null && i2 == 0) {
            float f = ((C0516e) view.getLayoutParams()).f2967b;
            if (f == 0.0f) {
                m24385h(view);
            } else if (f == 1.0f) {
                m24384i(view);
            }
        }
        if (i3 != this.f2951o) {
            this.f2951o = i3;
            List<AbstractC0515d> list = this.f2961y;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f2961y.get(size).mo24360c(i3);
            }
        }
    }

    /* renamed from: a */
    public void m24392a(AbstractC0515d abstractC0515d) {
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
            if (!m24410B(childAt)) {
                this.f2938O.add(childAt);
            } else if (m24411A(childAt)) {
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
        C1150w.m21507y0(view, (m24380m() != null || m24410B(view)) ? 4 : 1);
        if (!f2924c) {
            C1150w.m21529n0(view, this.f2941e);
        }
    }

    /* renamed from: b */
    void m24391b() {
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
    boolean m24390c(View view, int i) {
        return (m24375r(view) & i) == i;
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
        boolean m21360n = this.f2947k.m21360n(true);
        boolean m21360n2 = this.f2948l.m21360n(true);
        if (m21360n || m21360n2) {
            C1150w.m21549d0(this);
        }
    }

    /* renamed from: d */
    public void m24389d(View view) {
        m24388e(view, true);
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
            if (m24408D(x, y, childAt) && !m24367z(childAt) && m24382k(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        Drawable drawable;
        int height = getHeight();
        boolean m24367z = m24367z(view);
        int width = getWidth();
        int save = canvas.save();
        int i = 0;
        if (m24367z) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && m24371v(childAt) && m24410B(childAt) && childAt.getHeight() >= height) {
                    if (m24390c(childAt, 3)) {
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
        if (f <= 0.0f || !m24367z) {
            if (this.f2928C != null && m24390c(view, 3)) {
                int intrinsicWidth = this.f2928C.getIntrinsicWidth();
                int right2 = view.getRight();
                float max = Math.max(0.0f, Math.min(right2 / this.f2947k.m21350x(), 1.0f));
                this.f2928C.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
                this.f2928C.setAlpha((int) (max * 255.0f));
                drawable = this.f2928C;
            } else if (this.f2929D != null && m24390c(view, 5)) {
                int intrinsicWidth2 = this.f2929D.getIntrinsicWidth();
                int left2 = view.getLeft();
                float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f2948l.m21350x(), 1.0f));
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
    public void m24388e(View view, boolean z) {
        C1182c c1182c;
        int width;
        if (!m24410B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C0516e c0516e = (C0516e) view.getLayoutParams();
        if (this.f2953q) {
            c0516e.f2967b = 0.0f;
            c0516e.f2969d = 0;
        } else if (z) {
            c0516e.f2969d |= 4;
            if (m24390c(view, 3)) {
                c1182c = this.f2947k;
                width = -view.getWidth();
            } else {
                c1182c = this.f2948l;
                width = getWidth();
            }
            c1182c.m21375P(view, width, view.getTop());
        } else {
            m24406F(view, 0.0f);
            m24393S(c0516e.f2966a, 0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    /* renamed from: f */
    public void m24387f() {
        m24386g(false);
    }

    /* renamed from: g */
    void m24386g(boolean z) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0516e c0516e = (C0516e) childAt.getLayoutParams();
            if (m24410B(childAt) && (!z || c0516e.f2968c)) {
                z2 |= m24390c(childAt, 3) ? this.f2947k.m21375P(childAt, -childAt.getWidth(), childAt.getTop()) : this.f2948l.m21375P(childAt, getWidth(), childAt.getTop());
                c0516e.f2968c = false;
            }
        }
        this.f2949m.m24356p();
        this.f2950n.m24356p();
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
    void m24385h(View view) {
        View rootView;
        C0516e c0516e = (C0516e) view.getLayoutParams();
        if ((c0516e.f2969d & 1) == 1) {
            c0516e.f2969d = 0;
            List<AbstractC0515d> list = this.f2961y;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f2961y.get(size).mo6016b(view);
                }
            }
            m24394R(view, false);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    /* renamed from: i */
    void m24384i(View view) {
        C0516e c0516e = (C0516e) view.getLayoutParams();
        if ((c0516e.f2969d & 1) == 0) {
            c0516e.f2969d = 1;
            List<AbstractC0515d> list = this.f2961y;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f2961y.get(size).mo24361a(view);
                }
            }
            m24394R(view, true);
            if (!hasWindowFocus()) {
                return;
            }
            sendAccessibilityEvent(32);
        }
    }

    /* renamed from: j */
    void m24383j(View view, float f) {
        List<AbstractC0515d> list = this.f2961y;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f2961y.get(size).mo24359d(view, f);
            }
        }
    }

    /* renamed from: l */
    View m24381l(int i) {
        int m21797b = C1101e.m21797b(i, C1150w.m21599B(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((m24375r(childAt) & 7) == m21797b) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: m */
    View m24380m() {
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
    View m24379n() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m24410B(childAt) && m24409C(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: o */
    public int m24378o(int i) {
        int m21599B = C1150w.m21599B(this);
        if (i == 3) {
            int i2 = this.f2954r;
            if (i2 != 3) {
                return i2;
            }
            int i3 = m21599B == 0 ? this.f2956t : this.f2957u;
            if (i3 == 3) {
                return 0;
            }
            return i3;
        } else if (i == 5) {
            int i4 = this.f2955s;
            if (i4 != 3) {
                return i4;
            }
            int i5 = m21599B == 0 ? this.f2957u : this.f2956t;
            if (i5 == 3) {
                return 0;
            }
            return i5;
        } else if (i == 8388611) {
            int i6 = this.f2956t;
            if (i6 != 3) {
                return i6;
            }
            int i7 = m21599B == 0 ? this.f2954r : this.f2955s;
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
            int i9 = m21599B == 0 ? this.f2955s : this.f2954r;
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
        View m21353u;
        int actionMasked = motionEvent.getActionMasked();
        boolean m21376O = this.f2947k.m21376O(motionEvent) | this.f2948l.m21376O(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f2947k.m21369e(3)) {
                        this.f2949m.m24356p();
                        this.f2950n.m24356p();
                    }
                }
                z = false;
            }
            m24386g(true);
            this.f2958v = false;
            this.f2959w = false;
            z = false;
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f2962z = x;
            this.f2926A = y;
            z = this.f2945i > 0.0f && (m21353u = this.f2947k.m21353u((int) x, (int) y)) != null && m24367z(m21353u);
            this.f2958v = false;
            this.f2959w = false;
        }
        return m21376O || z || m24370w() || this.f2959w;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !m24369x()) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
            View m24379n = m24379n();
            if (m24379n != null && m24377p(m24379n) == 0) {
                m24387f();
            }
            return m24379n != null;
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
                if (m24367z(childAt)) {
                    int i11 = ((ViewGroup.MarginLayoutParams) c0516e).leftMargin;
                    childAt.layout(i11, ((ViewGroup.MarginLayoutParams) c0516e).topMargin, childAt.getMeasuredWidth() + i11, ((ViewGroup.MarginLayoutParams) c0516e).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    if (m24390c(childAt, 3)) {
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
                        m24395Q(childAt, f);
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
        boolean z = this.f2932I != null && C1150w.m21508y(this);
        int m21599B = C1150w.m21599B(this);
        int childCount = getChildCount();
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                C0516e c0516e = (C0516e) childAt.getLayoutParams();
                if (z) {
                    int m21797b = C1101e.m21797b(c0516e.f2966a, m21599B);
                    boolean m21508y = C1150w.m21508y(childAt);
                    int i5 = Build.VERSION.SDK_INT;
                    if (m21508y) {
                        if (i5 >= 21) {
                            WindowInsets windowInsets = (WindowInsets) this.f2932I;
                            if (m21797b == 3) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), i3, windowInsets.getSystemWindowInsetBottom());
                            } else if (m21797b == 5) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(i3, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                            }
                            childAt.dispatchApplyWindowInsets(windowInsets);
                        }
                    } else if (i5 >= 21) {
                        WindowInsets windowInsets2 = (WindowInsets) this.f2932I;
                        if (m21797b == 3) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), i3, windowInsets2.getSystemWindowInsetBottom());
                        } else if (m21797b == 5) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(i3, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) c0516e).leftMargin = windowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) c0516e).topMargin = windowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) c0516e).rightMargin = windowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) c0516e).bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (m24367z(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) c0516e).leftMargin) - ((ViewGroup.MarginLayoutParams) c0516e).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) c0516e).topMargin) - ((ViewGroup.MarginLayoutParams) c0516e).bottomMargin, 1073741824));
                } else if (!m24410B(childAt)) {
                    throw new IllegalStateException("Child " + childAt + " at index " + i4 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                } else {
                    if (f2925d) {
                        float m21512w = C1150w.m21512w(childAt);
                        float f = this.f2942f;
                        if (m21512w != f) {
                            C1150w.m21513v0(childAt, f);
                        }
                    }
                    int m24375r = m24375r(childAt) & 7;
                    boolean z4 = m24375r == 3;
                    if ((z4 && z2) || (!z4 && z3)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m24372u(m24375r) + " but this DrawerLayout already has a drawer view along that edge");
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
        View m24381l;
        if (!(parcelable instanceof C0517f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0517f c0517f = (C0517f) parcelable;
        super.onRestoreInstanceState(c0517f.m21450l());
        int i = c0517f.f2970c;
        if (i != 0 && (m24381l = m24381l(i)) != null) {
            m24403I(m24381l);
        }
        int i2 = c0517f.f2971d;
        if (i2 != 3) {
            m24396P(i2, 3);
        }
        int i3 = c0517f.f2972e;
        if (i3 != 3) {
            m24396P(i3, 5);
        }
        int i4 = c0517f.f2973f;
        if (i4 != 3) {
            m24396P(i4, 8388611);
        }
        int i5 = c0517f.f2974g;
        if (i5 == 3) {
            return;
        }
        m24396P(i5, 8388613);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        m24398N();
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
        View m24380m;
        this.f2947k.m21385F(motionEvent);
        this.f2948l.m21385F(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                View m21353u = this.f2947k.m21353u((int) x, (int) y);
                if (m21353u != null && m24367z(m21353u)) {
                    float f = x - this.f2962z;
                    float f2 = y - this.f2926A;
                    int m21348z = this.f2947k.m21348z();
                    if ((f * f) + (f2 * f2) < m21348z * m21348z && (m24380m = m24380m()) != null && m24377p(m24380m) != 2) {
                        z = false;
                        m24386g(z);
                        this.f2958v = false;
                    }
                }
                z = true;
                m24386g(z);
                this.f2958v = false;
            } else if (action == 3) {
                m24386g(true);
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
    public int m24377p(View view) {
        if (m24410B(view)) {
            return m24378o(((C0516e) view.getLayoutParams()).f2966a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: q */
    public CharSequence m24376q(int i) {
        int m21797b = C1101e.m21797b(i, C1150w.m21599B(this));
        if (m21797b == 3) {
            return this.f2930G;
        }
        if (m21797b != 5) {
            return null;
        }
        return this.f2931H;
    }

    /* renamed from: r */
    int m24375r(View view) {
        return C1101e.m21797b(((C0516e) view.getLayoutParams()).f2966a, C1150w.m21599B(this));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.f2958v = z;
        if (z) {
            m24386g(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f2952p) {
            super.requestLayout();
        }
    }

    /* renamed from: s */
    float m24374s(View view) {
        return ((C0516e) view.getLayoutParams()).f2967b;
    }

    public void setDrawerElevation(float f) {
        this.f2942f = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (m24410B(childAt)) {
                C1150w.m21513v0(childAt, this.f2942f);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(AbstractC0515d abstractC0515d) {
        AbstractC0515d abstractC0515d2 = this.f2960x;
        if (abstractC0515d2 != null) {
            m24401K(abstractC0515d2);
        }
        if (abstractC0515d != null) {
            m24392a(abstractC0515d);
        }
        this.f2960x = abstractC0515d;
    }

    public void setDrawerLockMode(int i) {
        m24396P(i, 3);
        m24396P(i, 5);
    }

    public void setScrimColor(int i) {
        this.f2944h = i;
        invalidate();
    }

    public void setStatusBarBackground(int i) {
        this.f2927B = i != 0 ? C0464b.m24645d(getContext(), i) : null;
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
    boolean m24367z(View view) {
        return ((C0516e) view.getLayoutParams()).f2966a == 0;
    }
}
