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
import androidx.core.content.C0453b;
import androidx.core.graphics.drawable.C0474a;
import com.p381uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.List;
import p006b.p028g.p038l.C1065a;
import p006b.p028g.p038l.C1083e;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p042i.p043a.AbstractC1153a;
import p006b.p042i.p044b.C1164c;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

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
    private final C0503c f2941e;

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
    private final C1164c f2947k;

    /* renamed from: l */
    private final C1164c f2948l;

    /* renamed from: m */
    private final C0509h f2949m;

    /* renamed from: n */
    private final C0509h f2950n;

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
    private AbstractC0504d f2960x;

    /* renamed from: y */
    private List<AbstractC0504d> f2961y;

    /* renamed from: z */
    private float f2962z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$a */
    /* loaded from: classes.dex */
    public class View$OnApplyWindowInsetsListenerC0501a implements View.OnApplyWindowInsetsListener {
        View$OnApplyWindowInsetsListenerC0501a() {
            DrawerLayout.this = r1;
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).mo2872O(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$b */
    /* loaded from: classes.dex */
    public class C0502b extends C1065a {

        /* renamed from: d */
        private final Rect f2964d = new Rect();

        C0502b() {
            DrawerLayout.this = r1;
        }

        /* renamed from: n */
        private void m2762n(C1098c c1098c, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (DrawerLayout.m2729y(childAt)) {
                    c1098c.mo6017c(childAt);
                }
            }
        }

        /* renamed from: o */
        private void m2763o(C1098c c1098c, C1098c c1098c2) {
            Rect rect = this.f2964d;
            c1098c2.mo6034m(rect);
            c1098c.mo6010X(rect);
            c1098c2.mo6036n(rect);
            c1098c.mo6011Y(rect);
            c1098c.mo5996F0(c1098c2.mo6005N());
            c1098c.mo6044r0(c1098c2.mo6051v());
            c1098c.mo6018c0(c1098c2.mo6040p());
            c1098c.mo6025g0(c1098c2.mo6043r());
            c1098c.mo6029i0(c1098c2.mo5995F());
            c1098c.mo6020d0(c1098c2.mo5993E());
            c1098c.mo6032k0(c1098c2.mo5997G());
            c1098c.mo6033l0(c1098c2.mo5999H());
            c1098c.mo6009V(c1098c2.mo5987B());
            c1098c.mo6058z0(c1098c2.mo6003L());
            c1098c.mo6039o0(c1098c2.mo6000I());
            c1098c.mo6013a(c1098c2.mo6031k());
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: a */
        public boolean mo2928a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 32) {
                List<CharSequence> text = accessibilityEvent.getText();
                View mo2899n = DrawerLayout.this.mo2899n();
                if (mo2899n == null) {
                    return true;
                }
                CharSequence mo2914q = DrawerLayout.this.mo2914q(DrawerLayout.this.mo2915r(mo2899n));
                if (mo2914q == null) {
                    return true;
                }
                text.add(mo2914q);
                return true;
            }
            return super.mo2928a(view, accessibilityEvent);
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: f */
        public void mo2822f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo2822f(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            if (DrawerLayout.f2924c) {
                super.mo2823g(view, c1098c);
            } else {
                C1098c m6093Q = C1098c.m6093Q(c1098c);
                super.mo2823g(view, m6093Q);
                c1098c.mo5988B0(view);
                ViewParent m6261H = C1132w.m6261H(view);
                if (m6261H instanceof View) {
                    c1098c.mo6048t0((View) m6261H);
                }
                m2763o(c1098c, m6093Q);
                m6093Q.mo6007S();
                m2762n(c1098c, (ViewGroup) view);
            }
            c1098c.mo6018c0(DrawerLayout.class.getName());
            c1098c.mo6032k0(false);
            c1098c.mo6033l0(false);
            c1098c.mo6008T(C1098c.C1099a.f5727a);
            c1098c.mo6008T(C1098c.C1099a.f5728b);
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: i */
        public boolean mo2929i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.f2924c || DrawerLayout.m2729y(view)) {
                return super.mo2929i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$c */
    /* loaded from: classes.dex */
    public static final class C0503c extends C1065a {
        C0503c() {
        }

        @Override // p006b.p028g.p038l.C1065a
        /* renamed from: g */
        public void mo2823g(View view, C1098c c1098c) {
            super.mo2823g(view, c1098c);
            if (!DrawerLayout.m2729y(view)) {
                c1098c.mo6048t0(null);
            }
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC0504d {
        /* renamed from: a */
        void mo2930a(View view);

        /* renamed from: b */
        void mo2931b(View view);

        /* renamed from: c */
        void mo2932c(int i);

        /* renamed from: d */
        void mo2933d(View view, float f);
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$e */
    /* loaded from: classes.dex */
    public static class C0505e extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f2966a;

        /* renamed from: b */
        float f2967b;

        /* renamed from: c */
        boolean f2968c;

        /* renamed from: d */
        int f2969d;

        public C0505e(int i, int i2) {
            super(i, i2);
            this.f2966a = 0;
        }

        public C0505e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2966a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.f2923b);
            this.f2966a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public C0505e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2966a = 0;
        }

        public C0505e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2966a = 0;
        }

        public C0505e(C0505e c0505e) {
            super((ViewGroup.MarginLayoutParams) c0505e);
            this.f2966a = 0;
            this.f2966a = c0505e.f2966a;
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$f */
    /* loaded from: classes.dex */
    public static class C0506f extends AbstractC1153a {
        public static final Parcelable.Creator<C0506f> CREATOR = new C0507a();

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
        static class C0507a implements Parcelable.ClassLoaderCreator<C0506f> {
            C0507a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C0506f createFromParcel(Parcel parcel) {
                return new C0506f(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C0506f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0506f(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C0506f[] newArray(int i) {
                return new C0506f[i];
            }
        }

        public C0506f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2970c = 0;
            this.f2970c = parcel.readInt();
            this.f2971d = parcel.readInt();
            this.f2972e = parcel.readInt();
            this.f2973f = parcel.readInt();
            this.f2974g = parcel.readInt();
        }

        public C0506f(Parcelable parcelable) {
            super(parcelable);
            this.f2970c = 0;
        }

        @Override // p006b.p042i.p043a.AbstractC1153a, android.os.Parcelable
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
    public static abstract class AbstractC0508g implements AbstractC0504d {
        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0504d
        /* renamed from: a */
        public void mo2930a(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0504d
        /* renamed from: b */
        public void mo2931b(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0504d
        /* renamed from: c */
        public void mo2932c(int i) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.AbstractC0504d
        /* renamed from: d */
        public void mo2933d(View view, float f) {
        }
    }

    /* renamed from: androidx.drawerlayout.widget.DrawerLayout$h */
    /* loaded from: classes.dex */
    public class C0509h extends C1164c.AbstractC1167c {

        /* renamed from: a */
        private final int f2975a;

        /* renamed from: b */
        private C1164c f2976b;

        /* renamed from: c */
        private final Runnable f2977c = new RunnableC0510a();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: androidx.drawerlayout.widget.DrawerLayout$h$a */
        /* loaded from: classes.dex */
        public class RunnableC0510a implements Runnable {
            RunnableC0510a() {
                C0509h.this = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0509h.this.mo2951o();
            }
        }

        C0509h(int i) {
            DrawerLayout.this = r1;
            this.f2975a = i;
        }

        /* renamed from: n */
        private void m2780n() {
            int i = 3;
            if (this.f2975a == 3) {
                i = 5;
            }
            View mo2897l = DrawerLayout.this.mo2897l(i);
            if (mo2897l != null) {
                DrawerLayout.this.mo2883d(mo2897l);
            }
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: a */
        public int mo2940a(View view, int i, int i2) {
            int width;
            int width2;
            if (DrawerLayout.this.mo2880c(view, 3)) {
                width2 = -view.getWidth();
                width = 0;
            } else {
                width = DrawerLayout.this.getWidth();
                width2 = width - view.getWidth();
            }
            return Math.max(width2, Math.min(i, width));
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: b */
        public int mo2941b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: d */
        public int mo2942d(View view) {
            if (DrawerLayout.this.mo2864B(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: f */
        public void mo2943f(int i, int i2) {
            DrawerLayout drawerLayout;
            int i3;
            if ((i & 1) == 1) {
                drawerLayout = DrawerLayout.this;
                i3 = 3;
            } else {
                drawerLayout = DrawerLayout.this;
                i3 = 5;
            }
            View mo2897l = drawerLayout.mo2897l(i3);
            if (mo2897l == null || DrawerLayout.this.mo2913p(mo2897l) != 0) {
                return;
            }
            this.f2976b.mo6186c(mo2897l, i2);
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: g */
        public boolean mo2944g(int i) {
            return false;
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: h */
        public void mo2945h(int i, int i2) {
            DrawerLayout.this.postDelayed(this.f2977c, 160L);
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: i */
        public void mo2946i(View view, int i) {
            ((C0505e) view.getLayoutParams()).f2968c = false;
            m2780n();
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: j */
        public void mo2947j(int i) {
            DrawerLayout.this.mo2875S(this.f2975a, i, this.f2976b.mo6191w());
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: k */
        public void mo2948k(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = (DrawerLayout.this.mo2880c(view, 3) ? i + width : DrawerLayout.this.getWidth() - i) / width;
            DrawerLayout.this.mo2874Q(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: l */
        public void mo2949l(View view, float f, float f2) {
            int i;
            float mo2918s = DrawerLayout.this.mo2918s(view);
            int width = view.getWidth();
            if (DrawerLayout.this.mo2880c(view, 3)) {
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                i = (i2 > 0 || (i2 == 0 && mo2918s > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f < 0.0f || (f == 0.0f && mo2918s > 0.5f)) {
                    width2 -= width;
                }
                i = width2;
            }
            this.f2976b.mo6180N(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: m */
        public boolean mo2950m(View view, int i) {
            return DrawerLayout.this.mo2864B(view) && DrawerLayout.this.mo2880c(view, this.f2975a) && DrawerLayout.this.mo2913p(view) == 0;
        }

        /* renamed from: o */
        void mo2951o() {
            View mo2897l;
            int width;
            int mo6192x = this.f2976b.mo6192x();
            int i = 0;
            boolean z = this.f2975a == 3;
            if (z) {
                mo2897l = DrawerLayout.this.mo2897l(3);
                if (mo2897l != null) {
                    i = -mo2897l.getWidth();
                }
                width = i + mo6192x;
            } else {
                mo2897l = DrawerLayout.this.mo2897l(5);
                width = DrawerLayout.this.getWidth() - mo6192x;
            }
            if (mo2897l != null) {
                if (((!z || mo2897l.getLeft() >= width) && (z || mo2897l.getLeft() <= width)) || DrawerLayout.this.mo2913p(mo2897l) != 0) {
                    return;
                }
                this.f2976b.mo6182P(mo2897l, width, mo2897l.getTop());
                ((C0505e) mo2897l.getLayoutParams()).f2968c = true;
                DrawerLayout.this.invalidate();
                m2780n();
                DrawerLayout.this.mo2879b();
            }
        }

        /* renamed from: p */
        public void mo2952p() {
            DrawerLayout.this.removeCallbacks(this.f2977c);
        }

        /* renamed from: q */
        public void mo2953q(C1164c c1164c) {
            this.f2976b = c1164c;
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
        this.f2941e = new C0503c();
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
        C0509h c0509h = new C0509h(3);
        this.f2949m = c0509h;
        C0509h c0509h2 = new C0509h(5);
        this.f2950n = c0509h2;
        C1164c m6496o = C1164c.m6496o(this, 1.0f, c0509h);
        this.f2947k = m6496o;
        m6496o.mo6178L(1);
        m6496o.mo6179M(f2);
        c0509h.mo2953q(m6496o);
        C1164c m6496o2 = C1164c.m6496o(this, 1.0f, c0509h2);
        this.f2948l = m6496o2;
        m6496o2.mo6178L(2);
        m6496o2.mo6179M(f2);
        c0509h2.mo2953q(m6496o2);
        setFocusableInTouchMode(true);
        C1132w.m6341y0(this, 1);
        C1132w.m6319n0(this, new C0502b());
        setMotionEventSplittingEnabled(false);
        if (C1132w.m6340y(this)) {
            if (Build.VERSION.SDK_INT >= 21) {
                setOnApplyWindowInsetsListener(new View$OnApplyWindowInsetsListenerC0501a());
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
    private boolean m2717D(float f, float f2, View view) {
        if (this.f2939P == null) {
            this.f2939P = new Rect();
        }
        view.getHitRect(this.f2939P);
        return this.f2939P.contains((int) f, (int) f2);
    }

    /* renamed from: E */
    private boolean m2718E(Drawable drawable, int i) {
        if (drawable == null || !C0474a.m2568h(drawable)) {
            return false;
        }
        C0474a.m2573m(drawable, i);
        return true;
    }

    /* renamed from: L */
    private Drawable m2719L() {
        int m6249B = C1132w.m6249B(this);
        if (m6249B == 0) {
            Drawable drawable = this.f2934K;
            if (drawable != null) {
                m2718E(drawable, m6249B);
                return this.f2934K;
            }
        } else {
            Drawable drawable2 = this.f2935L;
            if (drawable2 != null) {
                m2718E(drawable2, m6249B);
                return this.f2935L;
            }
        }
        return this.f2936M;
    }

    /* renamed from: M */
    private Drawable m2720M() {
        int m6249B = C1132w.m6249B(this);
        if (m6249B == 0) {
            Drawable drawable = this.f2935L;
            if (drawable != null) {
                m2718E(drawable, m6249B);
                return this.f2935L;
            }
        } else {
            Drawable drawable2 = this.f2934K;
            if (drawable2 != null) {
                m2718E(drawable2, m6249B);
                return this.f2934K;
            }
        }
        return this.f2937N;
    }

    /* renamed from: N */
    private void m2721N() {
        if (f2925d) {
            return;
        }
        this.f2928C = m2719L();
        this.f2929D = m2720M();
    }

    /* renamed from: R */
    private void m2722R(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C1132w.m6341y0(childAt, ((z || mo2864B(childAt)) && (!z || childAt != view)) ? 4 : 1);
        }
    }

    /* renamed from: k */
    private boolean m2723k(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent m2724t = m2724t(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(m2724t);
            m2724t.recycle();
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
    private MotionEvent m2724t(MotionEvent motionEvent, View view) {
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
    static String m2725u(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    /* renamed from: v */
    private static boolean m2726v(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* renamed from: w */
    private boolean m2727w() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((C0505e) getChildAt(i).getLayoutParams()).f2968c) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: x */
    private boolean m2728x() {
        return mo2899n() != null;
    }

    /* renamed from: y */
    static boolean m2729y(View view) {
        return (C1132w.m6342z(view) == 4 || C1132w.m6342z(view) == 2) ? false : true;
    }

    /* renamed from: A */
    public boolean mo2863A(View view) {
        if (mo2864B(view)) {
            return (((C0505e) view.getLayoutParams()).f2969d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: B */
    boolean mo2864B(View view) {
        int m6030b = C1083e.m6030b(((C0505e) view.getLayoutParams()).f2966a, C1132w.m6249B(view));
        return ((m6030b & 3) == 0 && (m6030b & 5) == 0) ? false : true;
    }

    /* renamed from: C */
    public boolean mo2865C(View view) {
        if (mo2864B(view)) {
            return ((C0505e) view.getLayoutParams()).f2967b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: F */
    void mo2866F(View view, float f) {
        float mo2918s = mo2918s(view);
        float width = view.getWidth();
        int i = ((int) (width * f)) - ((int) (mo2918s * width));
        if (!mo2880c(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        mo2874Q(view, f);
    }

    /* renamed from: G */
    public void mo2867G(int i) {
        mo2868H(i, true);
    }

    /* renamed from: H */
    public void mo2868H(int i, boolean z) {
        View mo2897l = mo2897l(i);
        if (mo2897l != null) {
            mo2870J(mo2897l, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m2725u(i));
    }

    /* renamed from: I */
    public void mo2869I(View view) {
        mo2870J(view, true);
    }

    /* renamed from: J */
    public void mo2870J(View view, boolean z) {
        if (!mo2864B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C0505e c0505e = (C0505e) view.getLayoutParams();
        if (this.f2953q) {
            c0505e.f2967b = 1.0f;
            c0505e.f2969d = 1;
            m2722R(view, true);
        } else if (z) {
            c0505e.f2969d |= 2;
            if (mo2880c(view, 3)) {
                this.f2947k.mo6182P(view, 0, view.getTop());
            } else {
                this.f2948l.mo6182P(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            mo2866F(view, 1.0f);
            mo2875S(c0505e.f2966a, 0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    /* renamed from: K */
    public void mo2871K(AbstractC0504d abstractC0504d) {
        List<AbstractC0504d> list;
        if (abstractC0504d == null || (list = this.f2961y) == null) {
            return;
        }
        list.remove(abstractC0504d);
    }

    /* renamed from: O */
    public void mo2872O(Object obj, boolean z) {
        this.f2932I = obj;
        this.f2933J = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    /* renamed from: P */
    public void mo2873P(int i, int i2) {
        View mo2897l;
        int m6030b = C1083e.m6030b(i2, C1132w.m6249B(this));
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
            (m6030b == 3 ? this.f2947k : this.f2948l).mo6185b();
        }
        if (i != 1) {
            if (i != 2 || (mo2897l = mo2897l(m6030b)) == null) {
                return;
            }
            mo2869I(mo2897l);
            return;
        }
        View mo2897l2 = mo2897l(m6030b);
        if (mo2897l2 == null) {
            return;
        }
        mo2883d(mo2897l2);
    }

    /* renamed from: Q */
    void mo2874Q(View view, float f) {
        C0505e c0505e = (C0505e) view.getLayoutParams();
        if (f == c0505e.f2967b) {
            return;
        }
        c0505e.f2967b = f;
        mo2896j(view, f);
    }

    /* renamed from: S */
    void mo2875S(int i, int i2, View view) {
        int mo6172A = this.f2947k.mo6172A();
        int mo6172A2 = this.f2948l.mo6172A();
        int i3 = 2;
        if (mo6172A == 1 || mo6172A2 == 1) {
            i3 = 1;
        } else if (mo6172A != 2 && mo6172A2 != 2) {
            i3 = 0;
        }
        if (view != null && i2 == 0) {
            float f = ((C0505e) view.getLayoutParams()).f2967b;
            if (f == 0.0f) {
                mo2894h(view);
            } else if (f == 1.0f) {
                mo2895i(view);
            }
        }
        if (i3 != this.f2951o) {
            this.f2951o = i3;
            List<AbstractC0504d> list = this.f2961y;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f2961y.get(size).mo2932c(i3);
            }
        }
    }

    /* renamed from: a */
    public void mo2876a(AbstractC0504d abstractC0504d) {
        if (abstractC0504d == null) {
            return;
        }
        if (this.f2961y == null) {
            this.f2961y = new ArrayList();
        }
        this.f2961y.add(abstractC0504d);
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
            if (!mo2864B(childAt)) {
                this.f2938O.add(childAt);
            } else if (mo2863A(childAt)) {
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
        C1132w.m6341y0(view, (mo2898m() != null || mo2864B(view)) ? 4 : 1);
        if (!f2924c) {
            C1132w.m6319n0(view, this.f2941e);
        }
    }

    /* renamed from: b */
    void mo2879b() {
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
    boolean mo2880c(View view, int i) {
        return (mo2915r(view) & i) == i;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0505e) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            f = Math.max(f, ((C0505e) getChildAt(i).getLayoutParams()).f2967b);
        }
        this.f2945i = f;
        boolean mo6189n = this.f2947k.mo6189n(true);
        boolean mo6189n2 = this.f2948l.mo6189n(true);
        if (mo6189n || mo6189n2) {
            C1132w.m6299d0(this);
        }
    }

    /* renamed from: d */
    public void mo2883d(View view) {
        mo2886e(view, true);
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
            if (m2717D(x, y, childAt) && !mo2926z(childAt) && m2723k(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        Drawable drawable;
        int height = getHeight();
        boolean mo2926z = mo2926z(view);
        int width = getWidth();
        int save = canvas.save();
        int i = 0;
        if (mo2926z) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && m2726v(childAt) && mo2864B(childAt) && childAt.getHeight() >= height) {
                    if (mo2880c(childAt, 3)) {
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
        if (f <= 0.0f || !mo2926z) {
            if (this.f2928C != null && mo2880c(view, 3)) {
                int intrinsicWidth = this.f2928C.getIntrinsicWidth();
                int right2 = view.getRight();
                float max = Math.max(0.0f, Math.min(right2 / this.f2947k.mo6192x(), 1.0f));
                this.f2928C.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
                this.f2928C.setAlpha((int) (max * 255.0f));
                drawable = this.f2928C;
            } else if (this.f2929D != null && mo2880c(view, 5)) {
                int intrinsicWidth2 = this.f2929D.getIntrinsicWidth();
                int left2 = view.getLeft();
                float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f2948l.mo6192x(), 1.0f));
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
    public void mo2886e(View view, boolean z) {
        C1164c c1164c;
        int width;
        if (!mo2864B(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C0505e c0505e = (C0505e) view.getLayoutParams();
        if (this.f2953q) {
            c0505e.f2967b = 0.0f;
            c0505e.f2969d = 0;
        } else if (z) {
            c0505e.f2969d |= 4;
            if (mo2880c(view, 3)) {
                c1164c = this.f2947k;
                width = -view.getWidth();
            } else {
                c1164c = this.f2948l;
                width = getWidth();
            }
            c1164c.mo6182P(view, width, view.getTop());
        } else {
            mo2866F(view, 0.0f);
            mo2875S(c0505e.f2966a, 0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    /* renamed from: f */
    public void mo2887f() {
        mo2888g(false);
    }

    /* renamed from: g */
    void mo2888g(boolean z) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0505e c0505e = (C0505e) childAt.getLayoutParams();
            if (mo2864B(childAt) && (!z || c0505e.f2968c)) {
                z2 |= mo2880c(childAt, 3) ? this.f2947k.mo6182P(childAt, -childAt.getWidth(), childAt.getTop()) : this.f2948l.mo6182P(childAt, getWidth(), childAt.getTop());
                c0505e.f2968c = false;
            }
        }
        this.f2949m.mo2952p();
        this.f2950n.mo2952p();
        if (z2) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0505e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0505e(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0505e ? new C0505e((C0505e) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0505e((ViewGroup.MarginLayoutParams) layoutParams) : new C0505e(layoutParams);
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
    void mo2894h(View view) {
        View rootView;
        C0505e c0505e = (C0505e) view.getLayoutParams();
        if ((c0505e.f2969d & 1) == 1) {
            c0505e.f2969d = 0;
            List<AbstractC0504d> list = this.f2961y;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f2961y.get(size).mo2931b(view);
                }
            }
            m2722R(view, false);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    /* renamed from: i */
    void mo2895i(View view) {
        C0505e c0505e = (C0505e) view.getLayoutParams();
        if ((c0505e.f2969d & 1) == 0) {
            c0505e.f2969d = 1;
            List<AbstractC0504d> list = this.f2961y;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f2961y.get(size).mo2930a(view);
                }
            }
            m2722R(view, true);
            if (!hasWindowFocus()) {
                return;
            }
            sendAccessibilityEvent(32);
        }
    }

    /* renamed from: j */
    void mo2896j(View view, float f) {
        List<AbstractC0504d> list = this.f2961y;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f2961y.get(size).mo2933d(view, f);
            }
        }
    }

    /* renamed from: l */
    View mo2897l(int i) {
        int m6030b = C1083e.m6030b(i, C1132w.m6249B(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((mo2915r(childAt) & 7) == m6030b) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: m */
    View mo2898m() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((C0505e) childAt.getLayoutParams()).f2969d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: n */
    View mo2899n() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (mo2864B(childAt) && mo2865C(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: o */
    public int mo2900o(int i) {
        int m6249B = C1132w.m6249B(this);
        if (i == 3) {
            int i2 = this.f2954r;
            if (i2 != 3) {
                return i2;
            }
            int i3 = m6249B == 0 ? this.f2956t : this.f2957u;
            if (i3 == 3) {
                return 0;
            }
            return i3;
        } else if (i == 5) {
            int i4 = this.f2955s;
            if (i4 != 3) {
                return i4;
            }
            int i5 = m6249B == 0 ? this.f2957u : this.f2956t;
            if (i5 == 3) {
                return 0;
            }
            return i5;
        } else if (i == 8388611) {
            int i6 = this.f2956t;
            if (i6 != 3) {
                return i6;
            }
            int i7 = m6249B == 0 ? this.f2954r : this.f2955s;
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
            int i9 = m6249B == 0 ? this.f2955s : this.f2954r;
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
        View mo6190u;
        int actionMasked = motionEvent.getActionMasked();
        boolean mo6181O = this.f2947k.mo6181O(motionEvent) | this.f2948l.mo6181O(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f2947k.mo6187e(3)) {
                        this.f2949m.mo2952p();
                        this.f2950n.mo2952p();
                    }
                }
                z = false;
            }
            mo2888g(true);
            this.f2958v = false;
            this.f2959w = false;
            z = false;
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f2962z = x;
            this.f2926A = y;
            z = this.f2945i > 0.0f && (mo6190u = this.f2947k.mo6190u((int) x, (int) y)) != null && mo2926z(mo6190u);
            this.f2958v = false;
            this.f2959w = false;
        }
        return mo6181O || z || m2727w() || this.f2959w;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !m2728x()) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
            View mo2899n = mo2899n();
            if (mo2899n != null && mo2913p(mo2899n) == 0) {
                mo2887f();
            }
            return mo2899n != null;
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
                C0505e c0505e = (C0505e) childAt.getLayoutParams();
                if (mo2926z(childAt)) {
                    int i11 = ((ViewGroup.MarginLayoutParams) c0505e).leftMargin;
                    childAt.layout(i11, ((ViewGroup.MarginLayoutParams) c0505e).topMargin, childAt.getMeasuredWidth() + i11, ((ViewGroup.MarginLayoutParams) c0505e).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    if (mo2880c(childAt, 3)) {
                        float f2 = measuredWidth;
                        i6 = (-measuredWidth) + ((int) (c0505e.f2967b * f2));
                        f = (measuredWidth + i6) / f2;
                    } else {
                        float f3 = measuredWidth;
                        f = (i9 - i5) / f3;
                        i6 = i9 - ((int) (c0505e.f2967b * f3));
                    }
                    boolean z2 = f != c0505e.f2967b;
                    int i12 = c0505e.f2966a & 112;
                    if (i12 != 16) {
                        if (i12 != 80) {
                            measuredHeight = ((ViewGroup.MarginLayoutParams) c0505e).topMargin;
                            i7 = measuredWidth + i6;
                            i8 = measuredHeight2 + measuredHeight;
                        } else {
                            int i13 = i4 - i2;
                            measuredHeight = (i13 - ((ViewGroup.MarginLayoutParams) c0505e).bottomMargin) - childAt.getMeasuredHeight();
                            i7 = measuredWidth + i6;
                            i8 = i13 - ((ViewGroup.MarginLayoutParams) c0505e).bottomMargin;
                        }
                        childAt.layout(i6, measuredHeight, i7, i8);
                    } else {
                        int i14 = i4 - i2;
                        int i15 = (i14 - measuredHeight2) / 2;
                        int i16 = ((ViewGroup.MarginLayoutParams) c0505e).topMargin;
                        if (i15 < i16) {
                            i15 = i16;
                        } else {
                            int i17 = i15 + measuredHeight2;
                            int i18 = ((ViewGroup.MarginLayoutParams) c0505e).bottomMargin;
                            if (i17 > i14 - i18) {
                                i15 = (i14 - i18) - measuredHeight2;
                            }
                        }
                        childAt.layout(i6, i15, measuredWidth + i6, measuredHeight2 + i15);
                    }
                    if (z2) {
                        mo2874Q(childAt, f);
                    }
                    int i19 = c0505e.f2967b > 0.0f ? 0 : 4;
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
        boolean z = this.f2932I != null && C1132w.m6340y(this);
        int m6249B = C1132w.m6249B(this);
        int childCount = getChildCount();
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                C0505e c0505e = (C0505e) childAt.getLayoutParams();
                if (z) {
                    int m6030b = C1083e.m6030b(c0505e.f2966a, m6249B);
                    boolean m6340y = C1132w.m6340y(childAt);
                    int i5 = Build.VERSION.SDK_INT;
                    if (m6340y) {
                        if (i5 >= 21) {
                            WindowInsets windowInsets = (WindowInsets) this.f2932I;
                            if (m6030b == 3) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), i3, windowInsets.getSystemWindowInsetBottom());
                            } else if (m6030b == 5) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(i3, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                            }
                            childAt.dispatchApplyWindowInsets(windowInsets);
                        }
                    } else if (i5 >= 21) {
                        WindowInsets windowInsets2 = (WindowInsets) this.f2932I;
                        if (m6030b == 3) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), i3, windowInsets2.getSystemWindowInsetBottom());
                        } else if (m6030b == 5) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(i3, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) c0505e).leftMargin = windowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) c0505e).topMargin = windowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) c0505e).rightMargin = windowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) c0505e).bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (mo2926z(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) c0505e).leftMargin) - ((ViewGroup.MarginLayoutParams) c0505e).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) c0505e).topMargin) - ((ViewGroup.MarginLayoutParams) c0505e).bottomMargin, 1073741824));
                } else if (!mo2864B(childAt)) {
                    throw new IllegalStateException("Child " + childAt + " at index " + i4 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                } else {
                    if (f2925d) {
                        float m6336w = C1132w.m6336w(childAt);
                        float f = this.f2942f;
                        if (m6336w != f) {
                            C1132w.m6335v0(childAt, f);
                        }
                    }
                    int mo2915r = mo2915r(childAt) & 7;
                    boolean z4 = mo2915r == 3;
                    if ((z4 && z2) || (!z4 && z3)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m2725u(mo2915r) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z3 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i, this.f2943g + ((ViewGroup.MarginLayoutParams) c0505e).leftMargin + ((ViewGroup.MarginLayoutParams) c0505e).rightMargin, ((ViewGroup.MarginLayoutParams) c0505e).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) c0505e).topMargin + ((ViewGroup.MarginLayoutParams) c0505e).bottomMargin, ((ViewGroup.MarginLayoutParams) c0505e).height));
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
        View mo2897l;
        if (!(parcelable instanceof C0506f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0506f c0506f = (C0506f) parcelable;
        super.onRestoreInstanceState(c0506f.mo6138l());
        int i = c0506f.f2970c;
        if (i != 0 && (mo2897l = mo2897l(i)) != null) {
            mo2869I(mo2897l);
        }
        int i2 = c0506f.f2971d;
        if (i2 != 3) {
            mo2873P(i2, 3);
        }
        int i3 = c0506f.f2972e;
        if (i3 != 3) {
            mo2873P(i3, 5);
        }
        int i4 = c0506f.f2973f;
        if (i4 != 3) {
            mo2873P(i4, 8388611);
        }
        int i5 = c0506f.f2974g;
        if (i5 == 3) {
            return;
        }
        mo2873P(i5, 8388613);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        m2721N();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C0506f c0506f = new C0506f(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            C0505e c0505e = (C0505e) getChildAt(i).getLayoutParams();
            int i2 = c0505e.f2969d;
            boolean z = true;
            boolean z2 = i2 == 1;
            if (i2 != 2) {
                z = false;
            }
            if (z2 || z) {
                c0506f.f2970c = c0505e.f2966a;
                break;
            }
        }
        c0506f.f2971d = this.f2954r;
        c0506f.f2972e = this.f2955s;
        c0506f.f2973f = this.f2956t;
        c0506f.f2974g = this.f2957u;
        return c0506f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View mo2898m;
        this.f2947k.mo6176F(motionEvent);
        this.f2948l.mo6176F(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                View mo6190u = this.f2947k.mo6190u((int) x, (int) y);
                if (mo6190u != null && mo2926z(mo6190u)) {
                    float f = x - this.f2962z;
                    float f2 = y - this.f2926A;
                    int mo6193z = this.f2947k.mo6193z();
                    if ((f * f) + (f2 * f2) < mo6193z * mo6193z && (mo2898m = mo2898m()) != null && mo2913p(mo2898m) != 2) {
                        z = false;
                        mo2888g(z);
                        this.f2958v = false;
                    }
                }
                z = true;
                mo2888g(z);
                this.f2958v = false;
            } else if (action == 3) {
                mo2888g(true);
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
    public int mo2913p(View view) {
        if (mo2864B(view)) {
            return mo2900o(((C0505e) view.getLayoutParams()).f2966a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: q */
    public CharSequence mo2914q(int i) {
        int m6030b = C1083e.m6030b(i, C1132w.m6249B(this));
        if (m6030b == 3) {
            return this.f2930G;
        }
        if (m6030b != 5) {
            return null;
        }
        return this.f2931H;
    }

    /* renamed from: r */
    int mo2915r(View view) {
        return C1083e.m6030b(((C0505e) view.getLayoutParams()).f2966a, C1132w.m6249B(this));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.f2958v = z;
        if (z) {
            mo2888g(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f2952p) {
            super.requestLayout();
        }
    }

    /* renamed from: s */
    float mo2918s(View view) {
        return ((C0505e) view.getLayoutParams()).f2967b;
    }

    public void setDrawerElevation(float f) {
        this.f2942f = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (mo2864B(childAt)) {
                C1132w.m6335v0(childAt, this.f2942f);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(AbstractC0504d abstractC0504d) {
        AbstractC0504d abstractC0504d2 = this.f2960x;
        if (abstractC0504d2 != null) {
            mo2871K(abstractC0504d2);
        }
        if (abstractC0504d != null) {
            mo2876a(abstractC0504d);
        }
        this.f2960x = abstractC0504d;
    }

    public void setDrawerLockMode(int i) {
        mo2873P(i, 3);
        mo2873P(i, 5);
    }

    public void setScrimColor(int i) {
        this.f2944h = i;
        invalidate();
    }

    public void setStatusBarBackground(int i) {
        this.f2927B = i != 0 ? C0453b.m2468d(getContext(), i) : null;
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
    boolean mo2926z(View view) {
        return ((C0505e) view.getLayoutParams()).f2966a == 0;
    }
}
