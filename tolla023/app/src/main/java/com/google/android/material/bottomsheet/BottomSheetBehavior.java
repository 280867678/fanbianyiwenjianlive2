package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.internal.C4962s;
import com.p385uc.crashsdk.export.LogType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p006b.p028g.p032f.C1044a;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.AbstractC1133f;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p042i.p043a.AbstractC1179a;
import p006b.p042i.p044b.C1190c;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2581j;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2638m;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC0422c<V> {

    /* renamed from: a */
    private static final int f18375a = C2582k.f11190j;

    /* renamed from: A */
    int f18376A;

    /* renamed from: B */
    C1190c f18377B;

    /* renamed from: C */
    private boolean f18378C;

    /* renamed from: D */
    private int f18379D;

    /* renamed from: E */
    private boolean f18380E;

    /* renamed from: F */
    private int f18381F;

    /* renamed from: G */
    int f18382G;

    /* renamed from: H */
    int f18383H;

    /* renamed from: I */
    WeakReference<V> f18384I;

    /* renamed from: J */
    WeakReference<View> f18385J;

    /* renamed from: K */
    private final ArrayList<AbstractC4786f> f18386K;

    /* renamed from: L */
    private VelocityTracker f18387L;

    /* renamed from: M */
    int f18388M;

    /* renamed from: N */
    private int f18389N;

    /* renamed from: O */
    boolean f18390O;

    /* renamed from: P */
    private Map<View, Integer> f18391P;

    /* renamed from: Q */
    private int f18392Q;

    /* renamed from: R */
    private final C1190c.AbstractC1193c f18393R;

    /* renamed from: b */
    private int f18394b;

    /* renamed from: c */
    private boolean f18395c;

    /* renamed from: d */
    private boolean f18396d;

    /* renamed from: e */
    private float f18397e;

    /* renamed from: f */
    private int f18398f;

    /* renamed from: g */
    private boolean f18399g;

    /* renamed from: h */
    private int f18400h;

    /* renamed from: i */
    private int f18401i;

    /* renamed from: j */
    private boolean f18402j;

    /* renamed from: k */
    private C2630h f18403k;

    /* renamed from: l */
    private int f18404l;

    /* renamed from: m */
    private boolean f18405m;

    /* renamed from: n */
    private C2638m f18406n;

    /* renamed from: o */
    private boolean f18407o;

    /* renamed from: p */
    private BottomSheetBehavior<V>.RunnableC4789h f18408p;

    /* renamed from: q */
    private ValueAnimator f18409q;

    /* renamed from: r */
    int f18410r;

    /* renamed from: s */
    int f18411s;

    /* renamed from: t */
    int f18412t;

    /* renamed from: u */
    float f18413u;

    /* renamed from: v */
    int f18414v;

    /* renamed from: w */
    float f18415w;

    /* renamed from: x */
    boolean f18416x;

    /* renamed from: y */
    private boolean f18417y;

    /* renamed from: z */
    private boolean f18418z;

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$a */
    /* loaded from: classes.dex */
    public class RunnableC4781a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f18419a;

        /* renamed from: b */
        final /* synthetic */ int f18420b;

        RunnableC4781a(View view, int i) {
            BottomSheetBehavior.this = r1;
            this.f18419a = view;
            this.f18420b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.m11127t0(this.f18419a, this.f18420b);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$b */
    /* loaded from: classes.dex */
    public class C4782b implements ValueAnimator.AnimatorUpdateListener {
        C4782b() {
            BottomSheetBehavior.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f18403k != null) {
                BottomSheetBehavior.this.f18403k.m17590b0(floatValue);
            }
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$c */
    /* loaded from: classes.dex */
    public class C4783c implements C4962s.AbstractC4966d {
        C4783c() {
            BottomSheetBehavior.this = r1;
        }

        @Override // com.google.android.material.internal.C4962s.AbstractC4966d
        /* renamed from: a */
        public C1110e0 mo10194a(View view, C1110e0 c1110e0, C4962s.C4967e c4967e) {
            BottomSheetBehavior.this.f18404l = c1110e0.m22838d().f5495e;
            BottomSheetBehavior.this.m11174A0(false);
            return c1110e0;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$d */
    /* loaded from: classes.dex */
    class C4784d extends C1190c.AbstractC1193c {
        C4784d() {
            BottomSheetBehavior.this = r1;
        }

        /* renamed from: n */
        private boolean m11111n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f18383H + bottomSheetBehavior.m11153X()) / 2;
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: a */
        public int mo11118a(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: b */
        public int mo11117b(View view, int i, int i2) {
            int m11153X = BottomSheetBehavior.this.m11153X();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return C1044a.m22992b(i, m11153X, bottomSheetBehavior.f18416x ? bottomSheetBehavior.f18383H : bottomSheetBehavior.f18414v);
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: e */
        public int mo11116e(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.f18416x ? bottomSheetBehavior.f18383H : bottomSheetBehavior.f18414v;
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: j */
        public void mo11115j(int i) {
            if (i != 1 || !BottomSheetBehavior.this.f18418z) {
                return;
            }
            BottomSheetBehavior.this.m11130r0(1);
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: k */
        public void mo11114k(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.m11156U(i2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0075, code lost:
            if (java.lang.Math.abs(r7.getTop() - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18410r) < java.lang.Math.abs(r7.getTop() - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18412t)) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
            r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18410r;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00b1, code lost:
            if (java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18412t) < java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18414v)) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d8, code lost:
            if (java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18411s) < java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18414v)) goto L5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00ea, code lost:
            if (r8 < java.lang.Math.abs(r8 - r9.f18414v)) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00fc, code lost:
            if (java.lang.Math.abs(r8 - r0) < java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18414v)) goto L31;
         */
        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo11113l(View view, float f, float f2) {
            int i;
            int i2 = 4;
            if (f2 < 0.0f) {
                if (!BottomSheetBehavior.this.f18395c) {
                    int top = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    int i3 = bottomSheetBehavior.f18412t;
                    if (top > i3) {
                        i = i3;
                        i2 = 6;
                    } else {
                        i = bottomSheetBehavior.f18410r;
                        i2 = 3;
                    }
                }
                i = BottomSheetBehavior.this.f18411s;
                i2 = 3;
            } else {
                BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                if (!bottomSheetBehavior2.f18416x || !bottomSheetBehavior2.m11125v0(view, f2)) {
                    if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                        int top2 = view.getTop();
                        if (!BottomSheetBehavior.this.f18395c) {
                            BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                            int i4 = bottomSheetBehavior3.f18412t;
                            if (top2 < i4) {
                            }
                            i = BottomSheetBehavior.this.f18412t;
                            i2 = 6;
                        }
                        i = BottomSheetBehavior.this.f18414v;
                    } else {
                        if (!BottomSheetBehavior.this.f18395c) {
                            int top3 = view.getTop();
                        }
                        i = BottomSheetBehavior.this.f18414v;
                    }
                } else if ((Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) && !m11111n(view)) {
                    if (!BottomSheetBehavior.this.f18395c) {
                    }
                    i = BottomSheetBehavior.this.f18411s;
                    i2 = 3;
                } else {
                    i = BottomSheetBehavior.this.f18383H;
                    i2 = 5;
                }
            }
            BottomSheetBehavior.this.m11124w0(view, i2, i, true);
        }

        @Override // p006b.p042i.p044b.C1190c.AbstractC1193c
        /* renamed from: m */
        public boolean mo11112m(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.f18376A;
            if (i2 != 1 && !bottomSheetBehavior.f18390O) {
                if (i2 == 3 && bottomSheetBehavior.f18388M == i) {
                    WeakReference<View> weakReference = bottomSheetBehavior.f18385J;
                    View view2 = weakReference != null ? weakReference.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                WeakReference<V> weakReference2 = BottomSheetBehavior.this.f18384I;
                return weakReference2 != null && weakReference2.get() == view;
            }
            return false;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e */
    /* loaded from: classes.dex */
    public class C4785e implements AbstractC1133f {

        /* renamed from: a */
        final /* synthetic */ int f18425a;

        C4785e(int i) {
            BottomSheetBehavior.this = r1;
            this.f18425a = i;
        }

        @Override // p006b.p028g.p038l.p039f0.AbstractC1133f
        /* renamed from: a */
        public boolean mo11110a(View view, AbstractC1133f.AbstractC1134a abstractC1134a) {
            BottomSheetBehavior.this.m11131q0(this.f18425a);
            return true;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4786f {
        /* renamed from: a */
        public abstract void mo11093a(View view, float f);

        /* renamed from: b */
        public abstract void mo11092b(View view, int i);
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g */
    /* loaded from: classes.dex */
    public static class C4787g extends AbstractC1179a {
        public static final Parcelable.Creator<C4787g> CREATOR = new C4788a();

        /* renamed from: c */
        final int f18427c;

        /* renamed from: d */
        int f18428d;

        /* renamed from: e */
        boolean f18429e;

        /* renamed from: f */
        boolean f18430f;

        /* renamed from: g */
        boolean f18431g;

        /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g$a */
        /* loaded from: classes.dex */
        static class C4788a implements Parcelable.ClassLoaderCreator<C4787g> {
            C4788a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4787g createFromParcel(Parcel parcel) {
                return new C4787g(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4787g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4787g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4787g[] newArray(int i) {
                return new C4787g[i];
            }
        }

        public C4787g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f18427c = parcel.readInt();
            this.f18428d = parcel.readInt();
            boolean z = false;
            this.f18429e = parcel.readInt() == 1;
            this.f18430f = parcel.readInt() == 1;
            this.f18431g = parcel.readInt() == 1 ? true : z;
        }

        public C4787g(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f18427c = bottomSheetBehavior.f18376A;
            this.f18428d = ((BottomSheetBehavior) bottomSheetBehavior).f18398f;
            this.f18429e = ((BottomSheetBehavior) bottomSheetBehavior).f18395c;
            this.f18430f = bottomSheetBehavior.f18416x;
            this.f18431g = ((BottomSheetBehavior) bottomSheetBehavior).f18417y;
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f18427c);
            parcel.writeInt(this.f18428d);
            parcel.writeInt(this.f18429e ? 1 : 0);
            parcel.writeInt(this.f18430f ? 1 : 0);
            parcel.writeInt(this.f18431g ? 1 : 0);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$h */
    /* loaded from: classes.dex */
    public class RunnableC4789h implements Runnable {

        /* renamed from: a */
        private final View f18432a;

        /* renamed from: b */
        private boolean f18433b;

        /* renamed from: c */
        int f18434c;

        RunnableC4789h(View view, int i) {
            BottomSheetBehavior.this = r1;
            this.f18432a = view;
            this.f18434c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1190c c1190c = BottomSheetBehavior.this.f18377B;
            if (c1190c == null || !c1190c.m22405n(true)) {
                BottomSheetBehavior.this.m11130r0(this.f18434c);
            } else {
                C1158w.m22590f0(this.f18432a, this);
            }
            this.f18433b = false;
        }
    }

    public BottomSheetBehavior() {
        this.f18394b = 0;
        this.f18395c = true;
        this.f18396d = false;
        this.f18408p = null;
        this.f18413u = 0.5f;
        this.f18415w = -1.0f;
        this.f18418z = true;
        this.f18376A = 4;
        this.f18386K = new ArrayList<>();
        this.f18392Q = -1;
        this.f18393R = new C4784d();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i;
        this.f18394b = 0;
        this.f18395c = true;
        this.f18396d = false;
        this.f18408p = null;
        this.f18413u = 0.5f;
        this.f18415w = -1.0f;
        this.f18418z = true;
        this.f18376A = 4;
        this.f18386K = new ArrayList<>();
        this.f18392Q = -1;
        this.f18393R = new C4784d();
        this.f18401i = context.getResources().getDimensionPixelSize(C2575d.f10996c0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2583l.f11671s0);
        this.f18402j = obtainStyledAttributes.hasValue(C2583l.f11252E0);
        int i2 = C2583l.f11693u0;
        boolean hasValue = obtainStyledAttributes.hasValue(i2);
        if (hasValue) {
            m11158S(context, attributeSet, hasValue, C2611c.m17653a(context, obtainStyledAttributes, i2));
        } else {
            m11159R(context, attributeSet, hasValue);
        }
        m11157T();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f18415w = obtainStyledAttributes.getDimension(C2583l.f11682t0, -1.0f);
        }
        int i3 = C2583l.f11208A0;
        TypedValue peekValue = obtainStyledAttributes.peekValue(i3);
        if (peekValue == null || (i = peekValue.data) != -1) {
            m11137m0(obtainStyledAttributes.getDimensionPixelSize(i3, -1));
        } else {
            m11137m0(i);
        }
        m11138l0(obtainStyledAttributes.getBoolean(C2583l.f11748z0, false));
        m11140j0(obtainStyledAttributes.getBoolean(C2583l.f11241D0, false));
        m11142i0(obtainStyledAttributes.getBoolean(C2583l.f11726x0, true));
        m11133p0(obtainStyledAttributes.getBoolean(C2583l.f11230C0, false));
        m11144g0(obtainStyledAttributes.getBoolean(C2583l.f11704v0, true));
        m11134o0(obtainStyledAttributes.getInt(C2583l.f11219B0, 0));
        m11139k0(obtainStyledAttributes.getFloat(C2583l.f11737y0, 0.5f));
        int i4 = C2583l.f11715w0;
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(i4);
        m11143h0((peekValue2 == null || peekValue2.type != 16) ? obtainStyledAttributes.getDimensionPixelOffset(i4, 0) : peekValue2.data);
        obtainStyledAttributes.recycle();
        this.f18397e = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* renamed from: A0 */
    public void m11174A0(boolean z) {
        V v;
        if (this.f18384I != null) {
            m11163N();
            if (this.f18376A != 4 || (v = this.f18384I.get()) == null) {
                return;
            }
            if (z) {
                m11126u0(this.f18376A);
            } else {
                v.requestLayout();
            }
        }
    }

    /* renamed from: L */
    private int m11165L(V v, int i, int i2) {
        return C1158w.m22599b(v, v.getResources().getString(i), m11160Q(i2));
    }

    /* renamed from: N */
    private void m11163N() {
        int m11161P = m11161P();
        if (this.f18395c) {
            this.f18414v = Math.max(this.f18383H - m11161P, this.f18411s);
        } else {
            this.f18414v = this.f18383H - m11161P;
        }
    }

    /* renamed from: O */
    private void m11162O() {
        this.f18412t = (int) (this.f18383H * (1.0f - this.f18413u));
    }

    /* renamed from: P */
    private int m11161P() {
        int i;
        return this.f18399g ? Math.min(Math.max(this.f18400h, this.f18383H - ((this.f18382G * 9) / 16)), this.f18381F) : (this.f18405m || (i = this.f18404l) <= 0) ? this.f18398f : Math.max(this.f18398f, i + this.f18401i);
    }

    /* renamed from: Q */
    private AbstractC1133f m11160Q(int i) {
        return new C4785e(i);
    }

    /* renamed from: R */
    private void m11159R(Context context, AttributeSet attributeSet, boolean z) {
        m11158S(context, attributeSet, z, null);
    }

    /* renamed from: S */
    private void m11158S(Context context, AttributeSet attributeSet, boolean z, ColorStateList colorStateList) {
        if (this.f18402j) {
            this.f18406n = C2638m.m17538e(context, attributeSet, C2573b.f10929g, f18375a).m17495m();
            C2630h c2630h = new C2630h(this.f18406n);
            this.f18403k = c2630h;
            c2630h.m17603P(context);
            if (z && colorStateList != null) {
                this.f18403k.m17592a0(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(16842801, typedValue, true);
            this.f18403k.setTint(typedValue.data);
        }
    }

    /* renamed from: T */
    private void m11157T() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f18409q = ofFloat;
        ofFloat.setDuration(500L);
        this.f18409q.addUpdateListener(new C4782b());
    }

    /* renamed from: W */
    public static <V extends View> BottomSheetBehavior<V> m11154W(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C0425f) {
            CoordinatorLayout.AbstractC0422c m25802f = ((CoordinatorLayout.C0425f) layoutParams).m25802f();
            if (!(m25802f instanceof BottomSheetBehavior)) {
                throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
            }
            return (BottomSheetBehavior) m25802f;
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    /* renamed from: Z */
    private float m11151Z() {
        VelocityTracker velocityTracker = this.f18387L;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f18397e);
        return this.f18387L.getYVelocity(this.f18388M);
    }

    /* renamed from: d0 */
    private void m11147d0(V v, C1124c.C1125a c1125a, int i) {
        C1158w.m22582j0(v, c1125a, null, m11160Q(i));
    }

    /* renamed from: e0 */
    private void m11146e0() {
        this.f18388M = -1;
        VelocityTracker velocityTracker = this.f18387L;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f18387L = null;
        }
    }

    /* renamed from: f0 */
    private void m11145f0(C4787g c4787g) {
        int i = this.f18394b;
        if (i == 0) {
            return;
        }
        if (i == -1 || (i & 1) == 1) {
            this.f18398f = c4787g.f18428d;
        }
        if (i == -1 || (i & 2) == 2) {
            this.f18395c = c4787g.f18429e;
        }
        if (i == -1 || (i & 4) == 4) {
            this.f18416x = c4787g.f18430f;
        }
        if (i != -1 && (i & 8) != 8) {
            return;
        }
        this.f18417y = c4787g.f18431g;
    }

    /* renamed from: s0 */
    private void m11129s0(View view) {
        if (Build.VERSION.SDK_INT < 29 || m11150a0() || this.f18399g) {
            return;
        }
        C4962s.m10203b(view, new C4783c());
    }

    /* renamed from: u0 */
    private void m11126u0(int i) {
        V v = this.f18384I.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent == null || !parent.isLayoutRequested() || !C1158w.m22612R(v)) {
            m11127t0(v, i);
        } else {
            v.post(new RunnableC4781a(v, i));
        }
    }

    /* renamed from: x0 */
    private void m11122x0() {
        V v;
        C1124c.C1125a c1125a;
        WeakReference<V> weakReference = this.f18384I;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        C1158w.m22586h0(v, 524288);
        C1158w.m22586h0(v, 262144);
        C1158w.m22586h0(v, LogType.ANR);
        int i = this.f18392Q;
        if (i != -1) {
            C1158w.m22586h0(v, i);
        }
        int i2 = 6;
        if (this.f18376A != 6) {
            this.f18392Q = m11165L(v, C2581j.f11143a, 6);
        }
        if (this.f18416x && this.f18376A != 5) {
            m11147d0(v, C1124c.C1125a.f5738u, 5);
        }
        int i3 = this.f18376A;
        if (i3 == 3) {
            if (this.f18395c) {
                i2 = 4;
            }
            c1125a = C1124c.C1125a.f5737t;
        } else if (i3 != 4) {
            if (i3 != 6) {
                return;
            }
            m11147d0(v, C1124c.C1125a.f5737t, 4);
            m11147d0(v, C1124c.C1125a.f5736s, 3);
            return;
        } else {
            if (this.f18395c) {
                i2 = 3;
            }
            c1125a = C1124c.C1125a.f5736s;
        }
        m11147d0(v, c1125a, i2);
    }

    /* renamed from: y0 */
    private void m11120y0(int i) {
        ValueAnimator valueAnimator;
        if (i == 2) {
            return;
        }
        boolean z = i == 3;
        if (this.f18407o == z) {
            return;
        }
        this.f18407o = z;
        if (this.f18403k == null || (valueAnimator = this.f18409q) == null) {
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f18409q.reverse();
            return;
        }
        float f = z ? 0.0f : 1.0f;
        this.f18409q.setFloatValues(1.0f - f, f);
        this.f18409q.start();
    }

    /* renamed from: z0 */
    private void m11119z0(boolean z) {
        Map<View, Integer> map;
        int intValue;
        WeakReference<V> weakReference = this.f18384I;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
        int childCount = coordinatorLayout.getChildCount();
        if (Build.VERSION.SDK_INT >= 16 && z) {
            if (this.f18391P != null) {
                return;
            }
            this.f18391P = new HashMap(childCount);
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = coordinatorLayout.getChildAt(i);
            if (childAt != this.f18384I.get()) {
                if (z) {
                    if (Build.VERSION.SDK_INT >= 16) {
                        this.f18391P.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    }
                    if (this.f18396d) {
                        intValue = 4;
                        C1158w.m22552y0(childAt, intValue);
                    }
                } else if (this.f18396d && (map = this.f18391P) != null && map.containsKey(childAt)) {
                    intValue = this.f18391P.get(childAt).intValue();
                    C1158w.m22552y0(childAt, intValue);
                }
            }
        }
        if (!z) {
            this.f18391P = null;
        } else if (this.f18396d) {
            this.f18384I.get().sendAccessibilityEvent(8);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: A */
    public boolean mo11175A(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.f18379D = 0;
        this.f18380E = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
        if (java.lang.Math.abs(r3 - r2.f18411s) < java.lang.Math.abs(r3 - r2.f18414v)) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
        if (r3 < java.lang.Math.abs(r3 - r2.f18414v)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0088, code lost:
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.f18414v)) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
        if (java.lang.Math.abs(r3 - r2.f18412t) < java.lang.Math.abs(r3 - r2.f18414v)) goto L40;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo11173C(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int i2;
        int i3 = 3;
        if (v.getTop() == m11153X()) {
            m11130r0(3);
            return;
        }
        WeakReference<View> weakReference = this.f18385J;
        if (weakReference == null || view != weakReference.get() || !this.f18380E) {
            return;
        }
        if (this.f18379D > 0) {
            if (!this.f18395c) {
                int top = v.getTop();
                int i4 = this.f18412t;
                if (top > i4) {
                    i2 = i4;
                    i3 = 6;
                }
                i2 = this.f18410r;
            }
            i2 = this.f18411s;
        } else if (this.f18416x && m11125v0(v, m11151Z())) {
            i2 = this.f18383H;
            i3 = 5;
        } else if (this.f18379D == 0) {
            int top2 = v.getTop();
            if (!this.f18395c) {
                int i5 = this.f18412t;
                if (top2 < i5) {
                }
                i2 = this.f18412t;
                i3 = 6;
            }
            i2 = this.f18414v;
            i3 = 4;
        } else {
            if (!this.f18395c) {
                int top3 = v.getTop();
            }
            i2 = this.f18414v;
            i3 = 4;
        }
        m11124w0(v, i3, i2, false);
        this.f18380E = false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: D */
    public boolean mo9400D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f18376A == 1 && actionMasked == 0) {
            return true;
        }
        C1190c c1190c = this.f18377B;
        if (c1190c != null) {
            c1190c.m22430F(motionEvent);
        }
        if (actionMasked == 0) {
            m11146e0();
        }
        if (this.f18387L == null) {
            this.f18387L = VelocityTracker.obtain();
        }
        this.f18387L.addMovement(motionEvent);
        if (this.f18377B != null && actionMasked == 2 && !this.f18378C && Math.abs(this.f18389N - motionEvent.getY()) > this.f18377B.m22393z()) {
            this.f18377B.m22416c(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f18378C;
    }

    /* renamed from: M */
    public void m11164M(AbstractC4786f abstractC4786f) {
        if (!this.f18386K.contains(abstractC4786f)) {
            this.f18386K.add(abstractC4786f);
        }
    }

    /* renamed from: U */
    void m11156U(int i) {
        float f;
        float f2;
        V v = this.f18384I.get();
        if (v == null || this.f18386K.isEmpty()) {
            return;
        }
        int i2 = this.f18414v;
        if (i > i2 || i2 == m11153X()) {
            int i3 = this.f18414v;
            f = i3 - i;
            f2 = this.f18383H - i3;
        } else {
            int i4 = this.f18414v;
            f = i4 - i;
            f2 = i4 - m11153X();
        }
        float f3 = f / f2;
        for (int i5 = 0; i5 < this.f18386K.size(); i5++) {
            this.f18386K.get(i5).mo11093a(v, f3);
        }
    }

    /* renamed from: V */
    View m11155V(View view) {
        if (C1158w.m22608T(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View m11155V = m11155V(viewGroup.getChildAt(i));
            if (m11155V != null) {
                return m11155V;
            }
        }
        return null;
    }

    /* renamed from: X */
    public int m11153X() {
        return this.f18395c ? this.f18411s : this.f18410r;
    }

    /* renamed from: Y */
    public int m11152Y() {
        return this.f18376A;
    }

    /* renamed from: a0 */
    public boolean m11150a0() {
        return this.f18405m;
    }

    /* renamed from: b0 */
    public boolean m11149b0() {
        return this.f18416x;
    }

    /* renamed from: c0 */
    public void m11148c0(AbstractC4786f abstractC4786f) {
        this.f18386K.remove(abstractC4786f);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: g */
    public void mo9401g(CoordinatorLayout.C0425f c0425f) {
        super.mo9401g(c0425f);
        this.f18384I = null;
        this.f18377B = null;
    }

    /* renamed from: g0 */
    public void m11144g0(boolean z) {
        this.f18418z = z;
    }

    /* renamed from: h0 */
    public void m11143h0(int i) {
        if (i >= 0) {
            this.f18410r = i;
            return;
        }
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    }

    /* renamed from: i0 */
    public void m11142i0(boolean z) {
        if (this.f18395c == z) {
            return;
        }
        this.f18395c = z;
        if (this.f18384I != null) {
            m11163N();
        }
        m11130r0((!this.f18395c || this.f18376A != 6) ? this.f18376A : 3);
        m11122x0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: j */
    public void mo11141j() {
        super.mo11141j();
        this.f18384I = null;
        this.f18377B = null;
    }

    /* renamed from: j0 */
    public void m11140j0(boolean z) {
        this.f18405m = z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: k */
    public boolean mo9905k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        C1190c c1190c;
        if (!v.isShown() || !this.f18418z) {
            this.f18378C = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m11146e0();
        }
        if (this.f18387L == null) {
            this.f18387L = VelocityTracker.obtain();
        }
        this.f18387L.addMovement(motionEvent);
        View view = null;
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.f18389N = (int) motionEvent.getY();
            if (this.f18376A != 2) {
                WeakReference<View> weakReference = this.f18385J;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && coordinatorLayout.m25858F(view2, x, this.f18389N)) {
                    this.f18388M = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f18390O = true;
                }
            }
            this.f18378C = this.f18388M == -1 && !coordinatorLayout.m25858F(v, x, this.f18389N);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f18390O = false;
            this.f18388M = -1;
            if (this.f18378C) {
                this.f18378C = false;
                return false;
            }
        }
        if (!this.f18378C && (c1190c = this.f18377B) != null && c1190c.m22421O(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f18385J;
        if (weakReference2 != null) {
            view = weakReference2.get();
        }
        return actionMasked == 2 && view != null && !this.f18378C && this.f18376A != 1 && !coordinatorLayout.m25858F(view, (int) motionEvent.getX(), (int) motionEvent.getY()) && this.f18377B != null && Math.abs(((float) this.f18389N) - motionEvent.getY()) > ((float) this.f18377B.m22393z());
    }

    /* renamed from: k0 */
    public void m11139k0(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f18413u = f;
        if (this.f18384I == null) {
            return;
        }
        m11162O();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: l */
    public boolean mo9424l(CoordinatorLayout coordinatorLayout, V v, int i) {
        int i2;
        C2630h c2630h;
        if (C1158w.m22553y(coordinatorLayout) && !C1158w.m22553y(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.f18384I == null) {
            this.f18400h = coordinatorLayout.getResources().getDimensionPixelSize(C2575d.f11009j);
            m11129s0(v);
            this.f18384I = new WeakReference<>(v);
            if (this.f18402j && (c2630h = this.f18403k) != null) {
                C1158w.m22566r0(v, c2630h);
            }
            C2630h c2630h2 = this.f18403k;
            if (c2630h2 != null) {
                float f = this.f18415w;
                if (f == -1.0f) {
                    f = C1158w.m22557w(v);
                }
                c2630h2.m17593Z(f);
                boolean z = this.f18376A == 3;
                this.f18407o = z;
                this.f18403k.m17590b0(z ? 0.0f : 1.0f);
            }
            m11122x0();
            if (C1158w.m22551z(v) == 0) {
                C1158w.m22552y0(v, 1);
            }
        }
        if (this.f18377B == null) {
            this.f18377B = C1190c.m22403p(coordinatorLayout, this.f18393R);
        }
        int top = v.getTop();
        coordinatorLayout.m25851M(v, i);
        this.f18382G = coordinatorLayout.getWidth();
        this.f18383H = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.f18381F = height;
        this.f18411s = Math.max(0, this.f18383H - height);
        m11162O();
        m11163N();
        int i3 = this.f18376A;
        if (i3 == 3) {
            i2 = m11153X();
        } else if (i3 == 6) {
            i2 = this.f18412t;
        } else if (this.f18416x && i3 == 5) {
            i2 = this.f18383H;
        } else if (i3 != 4) {
            if (i3 == 1 || i3 == 2) {
                C1158w.m22603Y(v, top - v.getTop());
            }
            this.f18385J = new WeakReference<>(m11155V(v));
            return true;
        } else {
            i2 = this.f18414v;
        }
        C1158w.m22603Y(v, i2);
        this.f18385J = new WeakReference<>(m11155V(v));
        return true;
    }

    /* renamed from: l0 */
    public void m11138l0(boolean z) {
        if (this.f18416x != z) {
            this.f18416x = z;
            if (!z && this.f18376A == 5) {
                m11131q0(4);
            }
            m11122x0();
        }
    }

    /* renamed from: m0 */
    public void m11137m0(int i) {
        m11136n0(i, false);
    }

    /* renamed from: n0 */
    public final void m11136n0(int i, boolean z) {
        boolean z2 = true;
        if (i == -1) {
            if (!this.f18399g) {
                this.f18399g = true;
            }
            z2 = false;
        } else {
            if (this.f18399g || this.f18398f != i) {
                this.f18399g = false;
                this.f18398f = Math.max(0, i);
            }
            z2 = false;
        }
        if (z2) {
            m11174A0(z);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: o */
    public boolean mo11135o(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.f18385J;
        if (weakReference == null || view != weakReference.get()) {
            return false;
        }
        return this.f18376A != 3 || super.mo11135o(coordinatorLayout, v, view, f, f2);
    }

    /* renamed from: o0 */
    public void m11134o0(int i) {
        this.f18394b = i;
    }

    /* renamed from: p0 */
    public void m11133p0(boolean z) {
        this.f18417y = z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: q */
    public void mo11132q(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        int i4;
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f18385J;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v.getTop();
        int i5 = top - i2;
        if (i2 > 0) {
            if (i5 < m11153X()) {
                iArr[1] = top - m11153X();
                C1158w.m22603Y(v, -iArr[1]);
                i4 = 3;
                m11130r0(i4);
            } else if (!this.f18418z) {
                return;
            } else {
                iArr[1] = i2;
                C1158w.m22603Y(v, -i2);
                m11130r0(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i6 = this.f18414v;
            if (i5 > i6 && !this.f18416x) {
                iArr[1] = top - i6;
                C1158w.m22603Y(v, -iArr[1]);
                i4 = 4;
                m11130r0(i4);
            } else if (!this.f18418z) {
                return;
            } else {
                iArr[1] = i2;
                C1158w.m22603Y(v, -i2);
                m11130r0(1);
            }
        }
        m11156U(v.getTop());
        this.f18379D = i2;
        this.f18380E = true;
    }

    /* renamed from: q0 */
    public void m11131q0(int i) {
        if (i == this.f18376A) {
            return;
        }
        if (this.f18384I != null) {
            m11126u0(i);
        } else if (i != 4 && i != 3 && i != 6 && (!this.f18416x || i != 5)) {
        } else {
            this.f18376A = i;
        }
    }

    /* renamed from: r0 */
    void m11130r0(int i) {
        V v;
        if (this.f18376A == i) {
            return;
        }
        this.f18376A = i;
        WeakReference<V> weakReference = this.f18384I;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            m11119z0(true);
        } else if (i == 6 || i == 5 || i == 4) {
            m11119z0(false);
        }
        m11120y0(i);
        for (int i2 = 0; i2 < this.f18386K.size(); i2++) {
            this.f18386K.get(i2).mo11092b(v, i);
        }
        m11122x0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: t */
    public void mo11128t(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    /* renamed from: t0 */
    void m11127t0(View view, int i) {
        int i2;
        int i3;
        if (i == 4) {
            i2 = this.f18414v;
        } else if (i == 6) {
            int i4 = this.f18412t;
            if (!this.f18395c || i4 > (i3 = this.f18411s)) {
                i2 = i4;
            } else {
                i2 = i3;
                i = 3;
            }
        } else if (i == 3) {
            i2 = m11153X();
        } else if (!this.f18416x || i != 5) {
            throw new IllegalArgumentException("Illegal state argument: " + i);
        } else {
            i2 = this.f18383H;
        }
        m11124w0(view, i, i2, false);
    }

    /* renamed from: v0 */
    boolean m11125v0(View view, float f) {
        if (this.f18417y) {
            return true;
        }
        if (view.getTop() < this.f18414v) {
            return false;
        }
        return Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.f18414v)) / ((float) m11161P()) > 0.5f;
    }

    /* renamed from: w0 */
    void m11124w0(View view, int i, int i2, boolean z) {
        C1190c c1190c = this.f18377B;
        if (!(c1190c != null && (!z ? c1190c.m22420P(view, view.getLeft(), i2) : c1190c.m22422N(view.getLeft(), i2)))) {
            m11130r0(i);
            return;
        }
        m11130r0(2);
        m11120y0(i);
        if (this.f18408p == null) {
            this.f18408p = new RunnableC4789h(view, i);
        }
        if (((RunnableC4789h) this.f18408p).f18433b) {
            this.f18408p.f18434c = i;
            return;
        }
        BottomSheetBehavior<V>.RunnableC4789h runnableC4789h = this.f18408p;
        runnableC4789h.f18434c = i;
        C1158w.m22590f0(view, runnableC4789h);
        ((RunnableC4789h) this.f18408p).f18433b = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: x */
    public void mo11123x(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        C4787g c4787g = (C4787g) parcelable;
        super.mo11123x(coordinatorLayout, v, c4787g.m22495n());
        m11145f0(c4787g);
        int i = c4787g.f18427c;
        if (i == 1 || i == 2) {
            i = 4;
        }
        this.f18376A = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
    /* renamed from: y */
    public Parcelable mo11121y(CoordinatorLayout coordinatorLayout, V v) {
        return new C4787g(super.mo11121y(coordinatorLayout, v), (BottomSheetBehavior<?>) this);
    }
}
