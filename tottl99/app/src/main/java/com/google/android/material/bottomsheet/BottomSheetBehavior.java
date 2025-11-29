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
import com.google.android.material.internal.C4865s;
import com.p381uc.crashsdk.export.LogType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p006b.p028g.p032f.C1018a;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.AbstractC1107f;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p042i.p043a.AbstractC1153a;
import p006b.p042i.p044b.C1164c;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2539j;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2596m;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC0411c<V> {

    /* renamed from: a */
    private static final int f18189a = C2540k.f11156j;

    /* renamed from: A */
    int f18190A;

    /* renamed from: B */
    C1164c f18191B;

    /* renamed from: C */
    private boolean f18192C;

    /* renamed from: D */
    private int f18193D;

    /* renamed from: E */
    private boolean f18194E;

    /* renamed from: F */
    private int f18195F;

    /* renamed from: G */
    int f18196G;

    /* renamed from: H */
    int f18197H;

    /* renamed from: I */
    WeakReference<V> f18198I;

    /* renamed from: J */
    WeakReference<View> f18199J;

    /* renamed from: K */
    private final ArrayList<AbstractC4691f> f18200K;

    /* renamed from: L */
    private VelocityTracker f18201L;

    /* renamed from: M */
    int f18202M;

    /* renamed from: N */
    private int f18203N;

    /* renamed from: O */
    boolean f18204O;

    /* renamed from: P */
    private Map<View, Integer> f18205P;

    /* renamed from: Q */
    private int f18206Q;

    /* renamed from: R */
    private final C1164c.AbstractC1167c f18207R;

    /* renamed from: b */
    private int f18208b;

    /* renamed from: c */
    private boolean f18209c;

    /* renamed from: d */
    private boolean f18210d;

    /* renamed from: e */
    private float f18211e;

    /* renamed from: f */
    private int f18212f;

    /* renamed from: g */
    private boolean f18213g;

    /* renamed from: h */
    private int f18214h;

    /* renamed from: i */
    private int f18215i;

    /* renamed from: j */
    private boolean f18216j;

    /* renamed from: k */
    private C2588h f18217k;

    /* renamed from: l */
    private int f18218l;

    /* renamed from: m */
    private boolean f18219m;

    /* renamed from: n */
    private C2596m f18220n;

    /* renamed from: o */
    private boolean f18221o;

    /* renamed from: p */
    private BottomSheetBehavior<V>.RunnableC4694h f18222p;

    /* renamed from: q */
    private ValueAnimator f18223q;

    /* renamed from: r */
    int f18224r;

    /* renamed from: s */
    int f18225s;

    /* renamed from: t */
    int f18226t;

    /* renamed from: u */
    float f18227u;

    /* renamed from: v */
    int f18228v;

    /* renamed from: w */
    float f18229w;

    /* renamed from: x */
    boolean f18230x;

    /* renamed from: y */
    private boolean f18231y;

    /* renamed from: z */
    private boolean f18232z;

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$a */
    /* loaded from: classes.dex */
    public class RunnableC4686a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f18233a;

        /* renamed from: b */
        final /* synthetic */ int f18234b;

        RunnableC4686a(View view, int i) {
            BottomSheetBehavior.this = r1;
            this.f18233a = view;
            this.f18234b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.mo16475t0(this.f18233a, this.f18234b);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$b */
    /* loaded from: classes.dex */
    public class C4687b implements ValueAnimator.AnimatorUpdateListener {
        C4687b() {
            BottomSheetBehavior.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f18217k != null) {
                BottomSheetBehavior.this.f18217k.mo9304b0(floatValue);
            }
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$c */
    /* loaded from: classes.dex */
    public class C4688c implements C4865s.AbstractC4869d {
        C4688c() {
            BottomSheetBehavior.this = r1;
        }

        @Override // com.google.android.material.internal.C4865s.AbstractC4869d
        /* renamed from: a */
        public C1084e0 mo16325a(View view, C1084e0 c1084e0, C4865s.C4870e c4870e) {
            BottomSheetBehavior.this.f18218l = c1084e0.mo5954d().f5504e;
            BottomSheetBehavior.this.m20649A0(false);
            return c1084e0;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$d */
    /* loaded from: classes.dex */
    class C4689d extends C1164c.AbstractC1167c {
        C4689d() {
            BottomSheetBehavior.this = r1;
        }

        /* renamed from: n */
        private boolean m20711n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f18197H + bottomSheetBehavior.mo16458X()) / 2;
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: a */
        public int mo2940a(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: b */
        public int mo2941b(View view, int i, int i2) {
            int mo16458X = BottomSheetBehavior.this.mo16458X();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return C1018a.m5856b(i, mo16458X, bottomSheetBehavior.f18230x ? bottomSheetBehavior.f18197H : bottomSheetBehavior.f18228v);
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: e */
        public int mo6197e(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.f18230x ? bottomSheetBehavior.f18197H : bottomSheetBehavior.f18228v;
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: j */
        public void mo2947j(int i) {
            if (i != 1 || !BottomSheetBehavior.this.f18232z) {
                return;
            }
            BottomSheetBehavior.this.mo16474r0(1);
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: k */
        public void mo2948k(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.mo16456U(i2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0075, code lost:
            if (java.lang.Math.abs(r7.getTop() - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18224r) < java.lang.Math.abs(r7.getTop() - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18226t)) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
            r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18224r;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00b1, code lost:
            if (java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18226t) < java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18228v)) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d8, code lost:
            if (java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18225s) < java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18228v)) goto L5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00ea, code lost:
            if (r8 < java.lang.Math.abs(r8 - r9.f18228v)) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00fc, code lost:
            if (java.lang.Math.abs(r8 - r0) < java.lang.Math.abs(r8 - com.google.android.material.bottomsheet.BottomSheetBehavior.this.f18228v)) goto L31;
         */
        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo2949l(View view, float f, float f2) {
            int i;
            int i2 = 4;
            if (f2 < 0.0f) {
                if (!BottomSheetBehavior.this.f18209c) {
                    int top = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    int i3 = bottomSheetBehavior.f18226t;
                    if (top > i3) {
                        i = i3;
                        i2 = 6;
                    } else {
                        i = bottomSheetBehavior.f18224r;
                        i2 = 3;
                    }
                }
                i = BottomSheetBehavior.this.f18225s;
                i2 = 3;
            } else {
                BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                if (!bottomSheetBehavior2.f18230x || !bottomSheetBehavior2.mo16476v0(view, f2)) {
                    if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                        int top2 = view.getTop();
                        if (!BottomSheetBehavior.this.f18209c) {
                            BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                            int i4 = bottomSheetBehavior3.f18226t;
                            if (top2 < i4) {
                            }
                            i = BottomSheetBehavior.this.f18226t;
                            i2 = 6;
                        }
                        i = BottomSheetBehavior.this.f18228v;
                    } else {
                        if (!BottomSheetBehavior.this.f18209c) {
                            int top3 = view.getTop();
                        }
                        i = BottomSheetBehavior.this.f18228v;
                    }
                } else if ((Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) && !m20711n(view)) {
                    if (!BottomSheetBehavior.this.f18209c) {
                    }
                    i = BottomSheetBehavior.this.f18225s;
                    i2 = 3;
                } else {
                    i = BottomSheetBehavior.this.f18197H;
                    i2 = 5;
                }
            }
            BottomSheetBehavior.this.mo16477w0(view, i2, i, true);
        }

        @Override // p006b.p042i.p044b.C1164c.AbstractC1167c
        /* renamed from: m */
        public boolean mo2950m(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.f18190A;
            if (i2 != 1 && !bottomSheetBehavior.f18204O) {
                if (i2 == 3 && bottomSheetBehavior.f18202M == i) {
                    WeakReference<View> weakReference = bottomSheetBehavior.f18199J;
                    View view2 = weakReference != null ? weakReference.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                WeakReference<V> weakReference2 = BottomSheetBehavior.this.f18198I;
                return weakReference2 != null && weakReference2.get() == view;
            }
            return false;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e */
    /* loaded from: classes.dex */
    public class C4690e implements AbstractC1107f {

        /* renamed from: a */
        final /* synthetic */ int f18239a;

        C4690e(int i) {
            BottomSheetBehavior.this = r1;
            this.f18239a = i;
        }

        @Override // p006b.p028g.p038l.p039f0.AbstractC1107f
        /* renamed from: a */
        public boolean mo5000a(View view, AbstractC1107f.AbstractC1108a abstractC1108a) {
            BottomSheetBehavior.this.mo16473q0(this.f18239a);
            return true;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4691f {
        /* renamed from: a */
        public abstract void mo12497a(View view, float f);

        /* renamed from: b */
        public abstract void mo12498b(View view, int i);
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g */
    /* loaded from: classes.dex */
    public static class C4692g extends AbstractC1153a {
        public static final Parcelable.Creator<C4692g> CREATOR = new C4693a();

        /* renamed from: c */
        final int f18241c;

        /* renamed from: d */
        int f18242d;

        /* renamed from: e */
        boolean f18243e;

        /* renamed from: f */
        boolean f18244f;

        /* renamed from: g */
        boolean f18245g;

        /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g$a */
        /* loaded from: classes.dex */
        static class C4693a implements Parcelable.ClassLoaderCreator<C4692g> {
            C4693a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4692g createFromParcel(Parcel parcel) {
                return new C4692g(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4692g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4692g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4692g[] newArray(int i) {
                return new C4692g[i];
            }
        }

        public C4692g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f18241c = parcel.readInt();
            this.f18242d = parcel.readInt();
            boolean z = false;
            this.f18243e = parcel.readInt() == 1;
            this.f18244f = parcel.readInt() == 1;
            this.f18245g = parcel.readInt() == 1 ? true : z;
        }

        public C4692g(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f18241c = bottomSheetBehavior.f18190A;
            this.f18242d = ((BottomSheetBehavior) bottomSheetBehavior).f18212f;
            this.f18243e = ((BottomSheetBehavior) bottomSheetBehavior).f18209c;
            this.f18244f = bottomSheetBehavior.f18230x;
            this.f18245g = ((BottomSheetBehavior) bottomSheetBehavior).f18231y;
        }

        @Override // p006b.p042i.p043a.AbstractC1153a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f18241c);
            parcel.writeInt(this.f18242d);
            parcel.writeInt(this.f18243e ? 1 : 0);
            parcel.writeInt(this.f18244f ? 1 : 0);
            parcel.writeInt(this.f18245g ? 1 : 0);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$h */
    /* loaded from: classes.dex */
    public class RunnableC4694h implements Runnable {

        /* renamed from: a */
        private final View f18246a;

        /* renamed from: b */
        private boolean f18247b;

        /* renamed from: c */
        int f18248c;

        RunnableC4694h(View view, int i) {
            BottomSheetBehavior.this = r1;
            this.f18246a = view;
            this.f18248c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1164c c1164c = BottomSheetBehavior.this.f18191B;
            if (c1164c == null || !c1164c.mo6189n(true)) {
                BottomSheetBehavior.this.mo16474r0(this.f18248c);
            } else {
                C1132w.m6303f0(this.f18246a, this);
            }
            this.f18247b = false;
        }
    }

    public BottomSheetBehavior() {
        this.f18208b = 0;
        this.f18209c = true;
        this.f18210d = false;
        this.f18222p = null;
        this.f18227u = 0.5f;
        this.f18229w = -1.0f;
        this.f18232z = true;
        this.f18190A = 4;
        this.f18200K = new ArrayList<>();
        this.f18206Q = -1;
        this.f18207R = new C4689d();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i;
        this.f18208b = 0;
        this.f18209c = true;
        this.f18210d = false;
        this.f18222p = null;
        this.f18227u = 0.5f;
        this.f18229w = -1.0f;
        this.f18232z = true;
        this.f18190A = 4;
        this.f18200K = new ArrayList<>();
        this.f18206Q = -1;
        this.f18207R = new C4689d();
        this.f18215i = context.getResources().getDimensionPixelSize(C2533d.f10962c0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2541l.f11637s0);
        this.f18216j = obtainStyledAttributes.hasValue(C2541l.f11218E0);
        int i2 = C2541l.f11659u0;
        boolean hasValue = obtainStyledAttributes.hasValue(i2);
        if (hasValue) {
            m20663S(context, attributeSet, hasValue, C2569c.m12773a(context, obtainStyledAttributes, i2));
        } else {
            m20662R(context, attributeSet, hasValue);
        }
        m20664T();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f18229w = obtainStyledAttributes.getDimension(C2541l.f11648t0, -1.0f);
        }
        int i3 = C2541l.f11174A0;
        TypedValue peekValue = obtainStyledAttributes.peekValue(i3);
        if (peekValue == null || (i = peekValue.data) != -1) {
            mo16469m0(obtainStyledAttributes.getDimensionPixelSize(i3, -1));
        } else {
            mo16469m0(i);
        }
        mo16468l0(obtainStyledAttributes.getBoolean(C2541l.f11714z0, false));
        mo16466j0(obtainStyledAttributes.getBoolean(C2541l.f11207D0, false));
        mo16465i0(obtainStyledAttributes.getBoolean(C2541l.f11692x0, true));
        mo16472p0(obtainStyledAttributes.getBoolean(C2541l.f11196C0, false));
        mo16463g0(obtainStyledAttributes.getBoolean(C2541l.f11670v0, true));
        mo16471o0(obtainStyledAttributes.getInt(C2541l.f11185B0, 0));
        mo16467k0(obtainStyledAttributes.getFloat(C2541l.f11703y0, 0.5f));
        int i4 = C2541l.f11681w0;
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(i4);
        mo16464h0((peekValue2 == null || peekValue2.type != 16) ? obtainStyledAttributes.getDimensionPixelOffset(i4, 0) : peekValue2.data);
        obtainStyledAttributes.recycle();
        this.f18211e = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* renamed from: A0 */
    public void m20649A0(boolean z) {
        V v;
        if (this.f18198I != null) {
            m20658N();
            if (this.f18190A != 4 || (v = this.f18198I.get()) == null) {
                return;
            }
            if (z) {
                m20671u0(this.f18190A);
            } else {
                v.requestLayout();
            }
        }
    }

    /* renamed from: L */
    private int m20657L(V v, int i, int i2) {
        return C1132w.m6294b(v, v.getResources().getString(i), m20661Q(i2));
    }

    /* renamed from: N */
    private void m20658N() {
        int m20660P = m20660P();
        if (this.f18209c) {
            this.f18228v = Math.max(this.f18197H - m20660P, this.f18225s);
        } else {
            this.f18228v = this.f18197H - m20660P;
        }
    }

    /* renamed from: O */
    private void m20659O() {
        this.f18226t = (int) (this.f18197H * (1.0f - this.f18227u));
    }

    /* renamed from: P */
    private int m20660P() {
        int i;
        return this.f18213g ? Math.min(Math.max(this.f18214h, this.f18197H - ((this.f18196G * 9) / 16)), this.f18195F) : (this.f18219m || (i = this.f18218l) <= 0) ? this.f18212f : Math.max(this.f18212f, i + this.f18215i);
    }

    /* renamed from: Q */
    private AbstractC1107f m20661Q(int i) {
        return new C4690e(i);
    }

    /* renamed from: R */
    private void m20662R(Context context, AttributeSet attributeSet, boolean z) {
        m20663S(context, attributeSet, z, null);
    }

    /* renamed from: S */
    private void m20663S(Context context, AttributeSet attributeSet, boolean z, ColorStateList colorStateList) {
        if (this.f18216j) {
            this.f18220n = C2596m.m12908e(context, attributeSet, C2531b.f10895g, f18189a).mo9370m();
            C2588h c2588h = new C2588h(this.f18220n);
            this.f18217k = c2588h;
            c2588h.mo9296P(context);
            if (z && colorStateList != null) {
                this.f18217k.mo9303a0(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(16842801, typedValue, true);
            this.f18217k.setTint(typedValue.data);
        }
    }

    /* renamed from: T */
    private void m20664T() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f18223q = ofFloat;
        ofFloat.setDuration(500L);
        this.f18223q.addUpdateListener(new C4687b());
    }

    /* renamed from: W */
    public static <V extends View> BottomSheetBehavior<V> m20665W(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C0414f) {
            CoordinatorLayout.AbstractC0411c mo2581f = ((CoordinatorLayout.C0414f) layoutParams).mo2581f();
            if (!(mo2581f instanceof BottomSheetBehavior)) {
                throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
            }
            return (BottomSheetBehavior) mo2581f;
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    /* renamed from: Z */
    private float m20666Z() {
        VelocityTracker velocityTracker = this.f18201L;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f18211e);
        return this.f18201L.getYVelocity(this.f18202M);
    }

    /* renamed from: d0 */
    private void m20667d0(V v, C1098c.C1099a c1099a, int i) {
        C1132w.m6311j0(v, c1099a, null, m20661Q(i));
    }

    /* renamed from: e0 */
    private void m20668e0() {
        this.f18202M = -1;
        VelocityTracker velocityTracker = this.f18201L;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f18201L = null;
        }
    }

    /* renamed from: f0 */
    private void m20669f0(C4692g c4692g) {
        int i = this.f18208b;
        if (i == 0) {
            return;
        }
        if (i == -1 || (i & 1) == 1) {
            this.f18212f = c4692g.f18242d;
        }
        if (i == -1 || (i & 2) == 2) {
            this.f18209c = c4692g.f18243e;
        }
        if (i == -1 || (i & 4) == 4) {
            this.f18230x = c4692g.f18244f;
        }
        if (i != -1 && (i & 8) != 8) {
            return;
        }
        this.f18231y = c4692g.f18245g;
    }

    /* renamed from: s0 */
    private void m20670s0(View view) {
        if (Build.VERSION.SDK_INT < 29 || mo16460a0() || this.f18213g) {
            return;
        }
        C4865s.m21732b(view, new C4688c());
    }

    /* renamed from: u0 */
    private void m20671u0(int i) {
        V v = this.f18198I.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent == null || !parent.isLayoutRequested() || !C1132w.m6281R(v)) {
            mo16475t0(v, i);
        } else {
            v.post(new RunnableC4686a(v, i));
        }
    }

    /* renamed from: x0 */
    private void m20672x0() {
        V v;
        C1098c.C1099a c1099a;
        WeakReference<V> weakReference = this.f18198I;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        C1132w.m6307h0(v, 524288);
        C1132w.m6307h0(v, 262144);
        C1132w.m6307h0(v, LogType.ANR);
        int i = this.f18206Q;
        if (i != -1) {
            C1132w.m6307h0(v, i);
        }
        int i2 = 6;
        if (this.f18190A != 6) {
            this.f18206Q = m20657L(v, C2539j.f11109a, 6);
        }
        if (this.f18230x && this.f18190A != 5) {
            m20667d0(v, C1098c.C1099a.f5747u, 5);
        }
        int i3 = this.f18190A;
        if (i3 == 3) {
            if (this.f18209c) {
                i2 = 4;
            }
            c1099a = C1098c.C1099a.f5746t;
        } else if (i3 != 4) {
            if (i3 != 6) {
                return;
            }
            m20667d0(v, C1098c.C1099a.f5746t, 4);
            m20667d0(v, C1098c.C1099a.f5745s, 3);
            return;
        } else {
            if (this.f18209c) {
                i2 = 3;
            }
            c1099a = C1098c.C1099a.f5745s;
        }
        m20667d0(v, c1099a, i2);
    }

    /* renamed from: y0 */
    private void m20673y0(int i) {
        ValueAnimator valueAnimator;
        if (i == 2) {
            return;
        }
        boolean z = i == 3;
        if (this.f18221o == z) {
            return;
        }
        this.f18221o = z;
        if (this.f18217k == null || (valueAnimator = this.f18223q) == null) {
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f18223q.reverse();
            return;
        }
        float f = z ? 0.0f : 1.0f;
        this.f18223q.setFloatValues(1.0f - f, f);
        this.f18223q.start();
    }

    /* renamed from: z0 */
    private void m20674z0(boolean z) {
        Map<View, Integer> map;
        int intValue;
        WeakReference<V> weakReference = this.f18198I;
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
            if (this.f18205P != null) {
                return;
            }
            this.f18205P = new HashMap(childCount);
        }
        for (int i = 0; i < childCount; i++) {
            View childAt = coordinatorLayout.getChildAt(i);
            if (childAt != this.f18198I.get()) {
                if (z) {
                    if (Build.VERSION.SDK_INT >= 16) {
                        this.f18205P.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    }
                    if (this.f18210d) {
                        intValue = 4;
                        C1132w.m6341y0(childAt, intValue);
                    }
                } else if (this.f18210d && (map = this.f18205P) != null && map.containsKey(childAt)) {
                    intValue = this.f18205P.get(childAt).intValue();
                    C1132w.m6341y0(childAt, intValue);
                }
            }
        }
        if (!z) {
            this.f18205P = null;
        } else if (this.f18210d) {
            this.f18198I.get().sendAccessibilityEvent(8);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: A */
    public boolean mo2543A(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.f18193D = 0;
        this.f18194E = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
        if (java.lang.Math.abs(r3 - r2.f18225s) < java.lang.Math.abs(r3 - r2.f18228v)) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
        if (r3 < java.lang.Math.abs(r3 - r2.f18228v)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0088, code lost:
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.f18228v)) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
        if (java.lang.Math.abs(r3 - r2.f18226t) < java.lang.Math.abs(r3 - r2.f18228v)) goto L40;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo2545C(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int i2;
        int i3 = 3;
        if (v.getTop() == mo16458X()) {
            mo16474r0(3);
            return;
        }
        WeakReference<View> weakReference = this.f18199J;
        if (weakReference == null || view != weakReference.get() || !this.f18194E) {
            return;
        }
        if (this.f18193D > 0) {
            if (!this.f18209c) {
                int top = v.getTop();
                int i4 = this.f18226t;
                if (top > i4) {
                    i2 = i4;
                    i3 = 6;
                }
                i2 = this.f18224r;
            }
            i2 = this.f18225s;
        } else if (this.f18230x && mo16476v0(v, m20666Z())) {
            i2 = this.f18197H;
            i3 = 5;
        } else if (this.f18193D == 0) {
            int top2 = v.getTop();
            if (!this.f18209c) {
                int i5 = this.f18226t;
                if (top2 < i5) {
                }
                i2 = this.f18226t;
                i3 = 6;
            }
            i2 = this.f18228v;
            i3 = 4;
        } else {
            if (!this.f18209c) {
                int top3 = v.getTop();
            }
            i2 = this.f18228v;
            i3 = 4;
        }
        mo16477w0(v, i3, i2, false);
        this.f18194E = false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: D */
    public boolean mo2546D(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f18190A == 1 && actionMasked == 0) {
            return true;
        }
        C1164c c1164c = this.f18191B;
        if (c1164c != null) {
            c1164c.mo6176F(motionEvent);
        }
        if (actionMasked == 0) {
            m20668e0();
        }
        if (this.f18201L == null) {
            this.f18201L = VelocityTracker.obtain();
        }
        this.f18201L.addMovement(motionEvent);
        if (this.f18191B != null && actionMasked == 2 && !this.f18192C && Math.abs(this.f18203N - motionEvent.getY()) > this.f18191B.mo6193z()) {
            this.f18191B.mo6186c(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f18192C;
    }

    /* renamed from: M */
    public void mo16455M(AbstractC4691f abstractC4691f) {
        if (!this.f18200K.contains(abstractC4691f)) {
            this.f18200K.add(abstractC4691f);
        }
    }

    /* renamed from: U */
    void mo16456U(int i) {
        float f;
        float f2;
        V v = this.f18198I.get();
        if (v == null || this.f18200K.isEmpty()) {
            return;
        }
        int i2 = this.f18228v;
        if (i > i2 || i2 == mo16458X()) {
            int i3 = this.f18228v;
            f = i3 - i;
            f2 = this.f18197H - i3;
        } else {
            int i4 = this.f18228v;
            f = i4 - i;
            f2 = i4 - mo16458X();
        }
        float f3 = f / f2;
        for (int i5 = 0; i5 < this.f18200K.size(); i5++) {
            this.f18200K.get(i5).mo12497a(v, f3);
        }
    }

    /* renamed from: V */
    View mo16457V(View view) {
        if (C1132w.m6285T(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View mo16457V = mo16457V(viewGroup.getChildAt(i));
            if (mo16457V != null) {
                return mo16457V;
            }
        }
        return null;
    }

    /* renamed from: X */
    public int mo16458X() {
        return this.f18209c ? this.f18225s : this.f18224r;
    }

    /* renamed from: Y */
    public int mo16459Y() {
        return this.f18190A;
    }

    /* renamed from: a0 */
    public boolean mo16460a0() {
        return this.f18219m;
    }

    /* renamed from: b0 */
    public boolean mo16461b0() {
        return this.f18230x;
    }

    /* renamed from: c0 */
    public void mo16462c0(AbstractC4691f abstractC4691f) {
        this.f18200K.remove(abstractC4691f);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: g */
    public void mo2553g(CoordinatorLayout.C0414f c0414f) {
        super.mo2553g(c0414f);
        this.f18198I = null;
        this.f18191B = null;
    }

    /* renamed from: g0 */
    public void mo16463g0(boolean z) {
        this.f18232z = z;
    }

    /* renamed from: h0 */
    public void mo16464h0(int i) {
        if (i >= 0) {
            this.f18224r = i;
            return;
        }
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    }

    /* renamed from: i0 */
    public void mo16465i0(boolean z) {
        if (this.f18209c == z) {
            return;
        }
        this.f18209c = z;
        if (this.f18198I != null) {
            m20658N();
        }
        mo16474r0((!this.f18209c || this.f18190A != 6) ? this.f18190A : 3);
        m20672x0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: j */
    public void mo2556j() {
        super.mo2556j();
        this.f18198I = null;
        this.f18191B = null;
    }

    /* renamed from: j0 */
    public void mo16466j0(boolean z) {
        this.f18219m = z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: k */
    public boolean mo2557k(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        C1164c c1164c;
        if (!v.isShown() || !this.f18232z) {
            this.f18192C = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m20668e0();
        }
        if (this.f18201L == null) {
            this.f18201L = VelocityTracker.obtain();
        }
        this.f18201L.addMovement(motionEvent);
        View view = null;
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.f18203N = (int) motionEvent.getY();
            if (this.f18190A != 2) {
                WeakReference<View> weakReference = this.f18199J;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && coordinatorLayout.mo2493F(view2, x, this.f18203N)) {
                    this.f18202M = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f18204O = true;
                }
            }
            this.f18192C = this.f18202M == -1 && !coordinatorLayout.mo2493F(v, x, this.f18203N);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f18204O = false;
            this.f18202M = -1;
            if (this.f18192C) {
                this.f18192C = false;
                return false;
            }
        }
        if (!this.f18192C && (c1164c = this.f18191B) != null && c1164c.mo6181O(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f18199J;
        if (weakReference2 != null) {
            view = weakReference2.get();
        }
        return actionMasked == 2 && view != null && !this.f18192C && this.f18190A != 1 && !coordinatorLayout.mo2493F(view, (int) motionEvent.getX(), (int) motionEvent.getY()) && this.f18191B != null && Math.abs(((float) this.f18203N) - motionEvent.getY()) > ((float) this.f18191B.mo6193z());
    }

    /* renamed from: k0 */
    public void mo16467k0(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f18227u = f;
        if (this.f18198I == null) {
            return;
        }
        m20659O();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: l */
    public boolean mo2558l(CoordinatorLayout coordinatorLayout, V v, int i) {
        int i2;
        C2588h c2588h;
        if (C1132w.m6340y(coordinatorLayout) && !C1132w.m6340y(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.f18198I == null) {
            this.f18214h = coordinatorLayout.getResources().getDimensionPixelSize(C2533d.f10975j);
            m20670s0(v);
            this.f18198I = new WeakReference<>(v);
            if (this.f18216j && (c2588h = this.f18217k) != null) {
                C1132w.m6327r0(v, c2588h);
            }
            C2588h c2588h2 = this.f18217k;
            if (c2588h2 != null) {
                float f = this.f18229w;
                if (f == -1.0f) {
                    f = C1132w.m6336w(v);
                }
                c2588h2.mo9302Z(f);
                boolean z = this.f18190A == 3;
                this.f18221o = z;
                this.f18217k.mo9304b0(z ? 0.0f : 1.0f);
            }
            m20672x0();
            if (C1132w.m6342z(v) == 0) {
                C1132w.m6341y0(v, 1);
            }
        }
        if (this.f18191B == null) {
            this.f18191B = C1164c.m6497p(coordinatorLayout, this.f18207R);
        }
        int top = v.getTop();
        coordinatorLayout.mo2496M(v, i);
        this.f18196G = coordinatorLayout.getWidth();
        this.f18197H = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.f18195F = height;
        this.f18225s = Math.max(0, this.f18197H - height);
        m20659O();
        m20658N();
        int i3 = this.f18190A;
        if (i3 == 3) {
            i2 = mo16458X();
        } else if (i3 == 6) {
            i2 = this.f18226t;
        } else if (this.f18230x && i3 == 5) {
            i2 = this.f18197H;
        } else if (i3 != 4) {
            if (i3 == 1 || i3 == 2) {
                C1132w.m6290Y(v, top - v.getTop());
            }
            this.f18199J = new WeakReference<>(mo16457V(v));
            return true;
        } else {
            i2 = this.f18228v;
        }
        C1132w.m6290Y(v, i2);
        this.f18199J = new WeakReference<>(mo16457V(v));
        return true;
    }

    /* renamed from: l0 */
    public void mo16468l0(boolean z) {
        if (this.f18230x != z) {
            this.f18230x = z;
            if (!z && this.f18190A == 5) {
                mo16473q0(4);
            }
            m20672x0();
        }
    }

    /* renamed from: m0 */
    public void mo16469m0(int i) {
        mo16470n0(i, false);
    }

    /* renamed from: n0 */
    public final void mo16470n0(int i, boolean z) {
        boolean z2 = true;
        if (i == -1) {
            if (!this.f18213g) {
                this.f18213g = true;
            }
            z2 = false;
        } else {
            if (this.f18213g || this.f18212f != i) {
                this.f18213g = false;
                this.f18212f = Math.max(0, i);
            }
            z2 = false;
        }
        if (z2) {
            m20649A0(z);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: o */
    public boolean mo2561o(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.f18199J;
        if (weakReference == null || view != weakReference.get()) {
            return false;
        }
        return this.f18190A != 3 || super.mo2561o(coordinatorLayout, v, view, f, f2);
    }

    /* renamed from: o0 */
    public void mo16471o0(int i) {
        this.f18208b = i;
    }

    /* renamed from: p0 */
    public void mo16472p0(boolean z) {
        this.f18231y = z;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: q */
    public void mo2563q(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        int i4;
        if (i3 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f18199J;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v.getTop();
        int i5 = top - i2;
        if (i2 > 0) {
            if (i5 < mo16458X()) {
                iArr[1] = top - mo16458X();
                C1132w.m6290Y(v, -iArr[1]);
                i4 = 3;
                mo16474r0(i4);
            } else if (!this.f18232z) {
                return;
            } else {
                iArr[1] = i2;
                C1132w.m6290Y(v, -i2);
                mo16474r0(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i6 = this.f18228v;
            if (i5 > i6 && !this.f18230x) {
                iArr[1] = top - i6;
                C1132w.m6290Y(v, -iArr[1]);
                i4 = 4;
                mo16474r0(i4);
            } else if (!this.f18232z) {
                return;
            } else {
                iArr[1] = i2;
                C1132w.m6290Y(v, -i2);
                mo16474r0(1);
            }
        }
        mo16456U(v.getTop());
        this.f18193D = i2;
        this.f18194E = true;
    }

    /* renamed from: q0 */
    public void mo16473q0(int i) {
        if (i == this.f18190A) {
            return;
        }
        if (this.f18198I != null) {
            m20671u0(i);
        } else if (i != 4 && i != 3 && i != 6 && (!this.f18230x || i != 5)) {
        } else {
            this.f18190A = i;
        }
    }

    /* renamed from: r0 */
    void mo16474r0(int i) {
        V v;
        if (this.f18190A == i) {
            return;
        }
        this.f18190A = i;
        WeakReference<V> weakReference = this.f18198I;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            m20674z0(true);
        } else if (i == 6 || i == 5 || i == 4) {
            m20674z0(false);
        }
        m20673y0(i);
        for (int i2 = 0; i2 < this.f18200K.size(); i2++) {
            this.f18200K.get(i2).mo12498b(v, i);
        }
        m20672x0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: t */
    public void mo2566t(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    /* renamed from: t0 */
    void mo16475t0(View view, int i) {
        int i2;
        int i3;
        if (i == 4) {
            i2 = this.f18228v;
        } else if (i == 6) {
            int i4 = this.f18226t;
            if (!this.f18209c || i4 > (i3 = this.f18225s)) {
                i2 = i4;
            } else {
                i2 = i3;
                i = 3;
            }
        } else if (i == 3) {
            i2 = mo16458X();
        } else if (!this.f18230x || i != 5) {
            throw new IllegalArgumentException("Illegal state argument: " + i);
        } else {
            i2 = this.f18197H;
        }
        mo16477w0(view, i, i2, false);
    }

    /* renamed from: v0 */
    boolean mo16476v0(View view, float f) {
        if (this.f18231y) {
            return true;
        }
        if (view.getTop() < this.f18228v) {
            return false;
        }
        return Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.f18228v)) / ((float) m20660P()) > 0.5f;
    }

    /* renamed from: w0 */
    void mo16477w0(View view, int i, int i2, boolean z) {
        C1164c c1164c = this.f18191B;
        if (!(c1164c != null && (!z ? c1164c.mo6182P(view, view.getLeft(), i2) : c1164c.mo6180N(view.getLeft(), i2)))) {
            mo16474r0(i);
            return;
        }
        mo16474r0(2);
        m20673y0(i);
        if (this.f18222p == null) {
            this.f18222p = new RunnableC4694h(view, i);
        }
        if (((RunnableC4694h) this.f18222p).f18247b) {
            this.f18222p.f18248c = i;
            return;
        }
        BottomSheetBehavior<V>.RunnableC4694h runnableC4694h = this.f18222p;
        runnableC4694h.f18248c = i;
        C1132w.m6303f0(view, runnableC4694h);
        ((RunnableC4694h) this.f18222p).f18247b = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: x */
    public void mo2570x(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        C4692g c4692g = (C4692g) parcelable;
        super.mo2570x(coordinatorLayout, v, c4692g.mo6138l());
        m20669f0(c4692g);
        int i = c4692g.f18241c;
        if (i == 1 || i == 2) {
            i = 4;
        }
        this.f18190A = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
    /* renamed from: y */
    public Parcelable mo2571y(CoordinatorLayout coordinatorLayout, V v) {
        return new C4692g(super.mo2571y(coordinatorLayout, v), (BottomSheetBehavior<?>) this);
    }
}
