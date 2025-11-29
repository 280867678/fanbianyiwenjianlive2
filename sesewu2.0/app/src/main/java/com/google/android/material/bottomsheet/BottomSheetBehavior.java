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
import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p028a8.C0856b;
import tencent.p028a8.C0857c;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p249h8.ElevationOverlayProvider;
import tencent.p458o0.ViewCompat;
import tencent.p489p0.AccessibilityNodeInfoCompat;
import tencent.p559r8.AbsoluteCornerSize;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p583s1.outline;
import tencent.p613t0.AbsSavedState;
import tencent.p644u0.C5549e;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC0108c<V> {

    /* renamed from: A */
    public int f2048A;

    /* renamed from: B */
    public float f2049B;

    /* renamed from: C */
    public boolean f2050C;

    /* renamed from: D */
    public boolean f2051D;

    /* renamed from: E */
    public boolean f2052E;

    /* renamed from: F */
    public int f2053F;

    /* renamed from: G */
    public C5549e f2054G;

    /* renamed from: H */
    public boolean f2055H;

    /* renamed from: I */
    public int f2056I;

    /* renamed from: J */
    public boolean f2057J;

    /* renamed from: K */
    public int f2058K;

    /* renamed from: L */
    public int f2059L;

    /* renamed from: M */
    public int f2060M;

    /* renamed from: N */
    public WeakReference<V> f2061N;

    /* renamed from: O */
    public WeakReference<View> f2062O;

    /* renamed from: P */
    public final ArrayList<AbstractC0362d> f2063P;

    /* renamed from: Q */
    public VelocityTracker f2064Q;

    /* renamed from: R */
    public int f2065R;

    /* renamed from: S */
    public int f2066S;

    /* renamed from: T */
    public boolean f2067T;

    /* renamed from: U */
    public Map<View, Integer> f2068U;

    /* renamed from: V */
    public int f2069V;

    /* renamed from: W */
    public final C5549e.AbstractC5552c f2070W;

    /* renamed from: a */
    public int f2071a;

    /* renamed from: b */
    public boolean f2072b;

    /* renamed from: c */
    public float f2073c;

    /* renamed from: d */
    public int f2074d;

    /* renamed from: e */
    public boolean f2075e;

    /* renamed from: f */
    public int f2076f;

    /* renamed from: g */
    public int f2077g;

    /* renamed from: h */
    public boolean f2078h;

    /* renamed from: i */
    public MaterialShapeDrawable f2079i;

    /* renamed from: j */
    public int f2080j;

    /* renamed from: k */
    public int f2081k;

    /* renamed from: l */
    public boolean f2082l;

    /* renamed from: m */
    public boolean f2083m;

    /* renamed from: n */
    public boolean f2084n;

    /* renamed from: o */
    public boolean f2085o;

    /* renamed from: p */
    public boolean f2086p;

    /* renamed from: q */
    public int f2087q;

    /* renamed from: r */
    public int f2088r;

    /* renamed from: s */
    public ShapeAppearanceModel f2089s;

    /* renamed from: t */
    public boolean f2090t;

    /* renamed from: u */
    public BottomSheetBehavior<V>.RunnableC0365f f2091u;

    /* renamed from: v */
    public ValueAnimator f2092v;

    /* renamed from: w */
    public int f2093w;

    /* renamed from: x */
    public int f2094x;

    /* renamed from: y */
    public int f2095y;

    /* renamed from: z */
    public float f2096z;

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$a */
    /* loaded from: classes.dex */
    public class RunnableC0359a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f2097a;

        /* renamed from: b */
        public final /* synthetic */ ViewGroup.LayoutParams f2098b;

        public RunnableC0359a(BottomSheetBehavior bottomSheetBehavior, View view, ViewGroup.LayoutParams layoutParams) {
            this.f2097a = view;
            this.f2098b = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2097a.setLayoutParams(this.f2098b);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$b */
    /* loaded from: classes.dex */
    public class RunnableC0360b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f2099a;

        /* renamed from: b */
        public final /* synthetic */ int f2100b;

        public RunnableC0360b(View view, int i) {
            this.f2099a = view;
            this.f2100b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.m11837O(this.f2099a, this.f2100b);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$c */
    /* loaded from: classes.dex */
    public class C0361c extends C5549e.AbstractC5552c {
        public C0361c() {
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: a */
        public int mo3167a(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: b */
        public int mo3166b(View view, int i, int i2) {
            int I = BottomSheetBehavior.this.m11843I();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return AppOpsManagerCompat.m9000h(i, I, bottomSheetBehavior.f2050C ? bottomSheetBehavior.f2060M : bottomSheetBehavior.f2048A);
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: d */
        public int mo3164d(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (bottomSheetBehavior.f2050C) {
                return bottomSheetBehavior.f2060M;
            }
            return bottomSheetBehavior.f2048A;
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: i */
        public void mo3159i(int i) {
            if (i == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f2052E) {
                    bottomSheetBehavior.m11838N(1);
                }
            }
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: j */
        public void mo3158j(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.m11846F(i2);
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: k */
        public void mo3157k(View view, float f, float f2) {
            int i;
            int i2 = 4;
            i2 = 6;
            i2 = 3;
            if (f2 < 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f2072b) {
                    i = bottomSheetBehavior.f2094x;
                } else {
                    int top = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                    int i3 = bottomSheetBehavior2.f2095y;
                    if (top > i3) {
                        i = i3;
                    } else {
                        i = bottomSheetBehavior2.m11843I();
                    }
                }
            } else {
                BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                if (bottomSheetBehavior3.f2050C && bottomSheetBehavior3.m11835Q(view, f2)) {
                    if (Math.abs(f) >= Math.abs(f2) || f2 <= 500.0f) {
                        int top2 = view.getTop();
                        BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
                        if (!(top2 > (bottomSheetBehavior4.m11843I() + bottomSheetBehavior4.f2060M) / 2)) {
                            BottomSheetBehavior bottomSheetBehavior5 = BottomSheetBehavior.this;
                            if (bottomSheetBehavior5.f2072b) {
                                i = bottomSheetBehavior5.f2094x;
                            } else if (Math.abs(view.getTop() - BottomSheetBehavior.this.m11843I()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f2095y)) {
                                i = BottomSheetBehavior.this.m11843I();
                            } else {
                                i = BottomSheetBehavior.this.f2095y;
                            }
                        }
                    }
                    i = BottomSheetBehavior.this.f2060M;
                    i2 = 5;
                } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                    int top3 = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior6 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior6.f2072b) {
                        int i4 = bottomSheetBehavior6.f2095y;
                        if (top3 < i4) {
                            if (top3 < Math.abs(top3 - bottomSheetBehavior6.f2048A)) {
                                i = BottomSheetBehavior.this.m11843I();
                            } else {
                                i = BottomSheetBehavior.this.f2095y;
                            }
                        } else if (Math.abs(top3 - i4) < Math.abs(top3 - BottomSheetBehavior.this.f2048A)) {
                            i = BottomSheetBehavior.this.f2095y;
                        } else {
                            i = BottomSheetBehavior.this.f2048A;
                        }
                    } else if (Math.abs(top3 - bottomSheetBehavior6.f2094x) < Math.abs(top3 - BottomSheetBehavior.this.f2048A)) {
                        i = BottomSheetBehavior.this.f2094x;
                    } else {
                        i = BottomSheetBehavior.this.f2048A;
                    }
                } else {
                    BottomSheetBehavior bottomSheetBehavior7 = BottomSheetBehavior.this;
                    if (bottomSheetBehavior7.f2072b) {
                        i = bottomSheetBehavior7.f2048A;
                    } else {
                        int top4 = view.getTop();
                        if (Math.abs(top4 - BottomSheetBehavior.this.f2095y) < Math.abs(top4 - BottomSheetBehavior.this.f2048A)) {
                            i = BottomSheetBehavior.this.f2095y;
                        } else {
                            i = BottomSheetBehavior.this.f2048A;
                        }
                    }
                }
            }
            BottomSheetBehavior.this.m11834R(view, i2, i, true);
        }

        @Override // tencent.p644u0.C5549e.AbstractC5552c
        /* renamed from: l */
        public boolean mo3156l(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.f2053F;
            if (i2 == 1 || bottomSheetBehavior.f2067T) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.f2065R == i) {
                WeakReference<View> weakReference = bottomSheetBehavior.f2062O;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.f2061N;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0362d {
        /* renamed from: a */
        public abstract void mo9904a(View view, float f);

        /* renamed from: b */
        public abstract void mo9903b(View view, int i);
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$f */
    /* loaded from: classes.dex */
    public class RunnableC0365f implements Runnable {

        /* renamed from: a */
        public final View f2106a;

        /* renamed from: b */
        public boolean f2107b;

        /* renamed from: c */
        public int f2108c;

        public RunnableC0365f(View view, int i) {
            this.f2106a = view;
            this.f2108c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5549e eVar = BottomSheetBehavior.this.f2054G;
            if (eVar == null || !eVar.m3184j(true)) {
                BottomSheetBehavior.this.m11838N(this.f2108c);
            } else {
                View view = this.f2106a;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                view.postOnAnimation(this);
            }
            this.f2107b = false;
        }
    }

    public BottomSheetBehavior() {
        this.f2071a = 0;
        this.f2072b = true;
        this.f2080j = -1;
        this.f2091u = null;
        this.f2096z = 0.5f;
        this.f2049B = -1.0f;
        this.f2052E = true;
        this.f2053F = 4;
        this.f2063P = new ArrayList<>();
        this.f2069V = -1;
        this.f2070W = new C0361c();
    }

    /* renamed from: H */
    public static <V extends View> BottomSheetBehavior<V> m11844H(V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.C0111f) {
            CoordinatorLayout.AbstractC0108c cVar = ((CoordinatorLayout.C0111f) layoutParams).f819a;
            if (cVar instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) cVar;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: A */
    public boolean mo1842A(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f2053F == 1 && actionMasked == 0) {
            return true;
        }
        C5549e eVar = this.f2054G;
        if (eVar != null) {
            eVar.m3176r(motionEvent);
        }
        if (actionMasked == 0) {
            this.f2065R = -1;
            VelocityTracker velocityTracker = this.f2064Q;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f2064Q = null;
            }
        }
        if (this.f2064Q == null) {
            this.f2064Q = VelocityTracker.obtain();
        }
        this.f2064Q.addMovement(motionEvent);
        if (this.f2054G != null && actionMasked == 2 && !this.f2055H) {
            float abs = Math.abs(this.f2066S - motionEvent.getY());
            C5549e eVar2 = this.f2054G;
            if (abs > eVar2.f20957b) {
                eVar2.m3191c(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f2055H;
    }

    /* renamed from: B */
    public void m11850B(AbstractC0362d dVar) {
        if (!this.f2063P.contains(dVar)) {
            this.f2063P.add(dVar);
        }
    }

    /* renamed from: C */
    public final void m11849C() {
        int D = m11848D();
        if (this.f2072b) {
            this.f2048A = Math.max(this.f2060M - D, this.f2094x);
        } else {
            this.f2048A = this.f2060M - D;
        }
    }

    /* renamed from: D */
    public final int m11848D() {
        int i;
        if (this.f2075e) {
            return Math.min(Math.max(this.f2076f, this.f2060M - ((this.f2059L * 9) / 16)), this.f2058K) + this.f2087q;
        }
        if (this.f2082l || this.f2083m || (i = this.f2081k) <= 0) {
            return this.f2074d + this.f2087q;
        }
        return Math.max(this.f2074d, i + this.f2077g);
    }

    /* renamed from: E */
    public final void m11847E(Context context, AttributeSet attributeSet, boolean z, ColorStateList colorStateList) {
        if (this.f2078h) {
            this.f2089s = ShapeAppearanceModel.m3848b(context, attributeSet, R.attr.bottomSheetStyle, 2131755716, new AbsoluteCornerSize(0)).m3844a();
            MaterialShapeDrawable hVar = new MaterialShapeDrawable(this.f2089s);
            this.f2079i = hVar;
            hVar.f19615a.f19638b = new ElevationOverlayProvider(context);
            hVar.m3878B();
            if (!z || colorStateList == null) {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(16842801, typedValue, true);
                this.f2079i.setTint(typedValue.data);
                return;
            }
            this.f2079i.m3862q(colorStateList);
        }
    }

    /* renamed from: F */
    public void m11846F(int i) {
        float f;
        float f2;
        V v = this.f2061N.get();
        if (!(v == null || this.f2063P.isEmpty())) {
            int i2 = this.f2048A;
            if (i > i2 || i2 == m11843I()) {
                int i3 = this.f2048A;
                f = i3 - i;
                f2 = this.f2060M - i3;
            } else {
                int i4 = this.f2048A;
                f = i4 - i;
                f2 = i4 - m11843I();
            }
            float f3 = f / f2;
            for (int i5 = 0; i5 < this.f2063P.size(); i5++) {
                this.f2063P.get(i5).mo9904a(v, f3);
            }
        }
    }

    /* renamed from: G */
    public View m11845G(View view) {
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View G = m11845G(viewGroup.getChildAt(i));
            if (G != null) {
                return G;
            }
        }
        return null;
    }

    /* renamed from: I */
    public int m11843I() {
        if (this.f2072b) {
            return this.f2094x;
        }
        return Math.max(this.f2093w, this.f2086p ? 0 : this.f2088r);
    }

    /* renamed from: J */
    public final void m11842J(V v, AccessibilityNodeInfoCompat.C4257a aVar, int i) {
        ViewCompat.m6524o(v, aVar, null, new C0857c(this, i));
    }

    /* renamed from: K */
    public void m11841K(boolean z) {
        if (this.f2050C != z) {
            this.f2050C = z;
            if (!z && this.f2053F == 5) {
                m11839M(4);
            }
            m11833S();
        }
    }

    /* renamed from: L */
    public void m11840L(int i) {
        boolean z = true;
        if (i == -1) {
            if (!this.f2075e) {
                this.f2075e = true;
            }
            z = false;
        } else {
            if (this.f2075e || this.f2074d != i) {
                this.f2075e = false;
                this.f2074d = Math.max(0, i);
            }
            z = false;
        }
        if (z) {
            m11830V(false);
        }
    }

    /* renamed from: M */
    public void m11839M(int i) {
        if (i != this.f2053F) {
            if (this.f2061N != null) {
                m11836P(i);
            } else if (i == 4 || i == 3 || i == 6 || (this.f2050C && i == 5)) {
                this.f2053F = i;
            }
        }
    }

    /* renamed from: N */
    public void m11838N(int i) {
        V v;
        if (this.f2053F != i) {
            this.f2053F = i;
            WeakReference<V> weakReference = this.f2061N;
            if (!(weakReference == null || (v = weakReference.get()) == null)) {
                if (i == 3) {
                    m11831U(true);
                } else if (i == 6 || i == 5 || i == 4) {
                    m11831U(false);
                }
                m11832T(i);
                for (int i2 = 0; i2 < this.f2063P.size(); i2++) {
                    this.f2063P.get(i2).mo9903b(v, i);
                }
                m11833S();
            }
        }
    }

    /* renamed from: O */
    public void m11837O(View view, int i) {
        int i2;
        int i3;
        if (i == 4) {
            i2 = this.f2048A;
        } else if (i == 6) {
            int i4 = this.f2095y;
            if (!this.f2072b || i4 > (i3 = this.f2094x)) {
                i2 = i4;
            } else {
                i = 3;
                i2 = i3;
            }
        } else if (i == 3) {
            i2 = m11843I();
        } else if (!this.f2050C || i != 5) {
            throw new IllegalArgumentException(outline.m3595w("Illegal state argument: ", i));
        } else {
            i2 = this.f2060M;
        }
        m11834R(view, i, i2, false);
    }

    /* renamed from: P */
    public final void m11836P(int i) {
        V v = this.f2061N.get();
        if (v != null) {
            ViewParent parent = v.getParent();
            if (parent != null && parent.isLayoutRequested()) {
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                if (v.isAttachedToWindow()) {
                    v.post(new RunnableC0360b(v, i));
                    return;
                }
            }
            m11837O(v, i);
        }
    }

    /* renamed from: Q */
    public boolean m11835Q(View view, float f) {
        if (this.f2051D) {
            return true;
        }
        if (view.getTop() < this.f2048A) {
            return false;
        }
        return Math.abs(((f * 0.1f) + ((float) view.getTop())) - ((float) this.f2048A)) / ((float) m11848D()) > 0.5f;
    }

    /* renamed from: R */
    public void m11834R(View view, int i, int i2, boolean z) {
        C5549e eVar = this.f2054G;
        if (eVar != null && (!z ? eVar.m3168z(view, view.getLeft(), i2) : eVar.m3170x(view.getLeft(), i2))) {
            m11838N(2);
            m11832T(i);
            if (this.f2091u == null) {
                this.f2091u = new RunnableC0365f(view, i);
            }
            BottomSheetBehavior<V>.RunnableC0365f fVar = this.f2091u;
            if (!fVar.f2107b) {
                fVar.f2108c = i;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                view.postOnAnimation(fVar);
                this.f2091u.f2107b = true;
                return;
            }
            fVar.f2108c = i;
            return;
        }
        m11838N(i);
    }

    /* renamed from: S */
    public final void m11833S() {
        V v;
        WeakReference<V> weakReference = this.f2061N;
        if (weakReference != null && (v = weakReference.get()) != null) {
            ViewCompat.m6525n(524288, v);
            ViewCompat.m6529j(v, 0);
            ViewCompat.m6525n(NeuQuant.alpharadbias, v);
            ViewCompat.m6529j(v, 0);
            ViewCompat.m6525n(1048576, v);
            ViewCompat.m6529j(v, 0);
            int i = this.f2069V;
            if (i != -1) {
                ViewCompat.m6525n(i, v);
                ViewCompat.m6529j(v, 0);
            }
            int i2 = 6;
            if (!this.f2072b && this.f2053F != 6) {
                String string = v.getResources().getString(R.string.bottomsheet_action_expand_halfway);
                C0857c cVar = new C0857c(this, 6);
                List<AccessibilityNodeInfoCompat.C4257a> h = ViewCompat.m6531h(v);
                int i3 = 0;
                int i4 = -1;
                while (true) {
                    int[] iArr = ViewCompat.f15287e;
                    if (i3 >= iArr.length || i4 != -1) {
                        break;
                    }
                    int i5 = iArr[i3];
                    boolean z = true;
                    for (int i6 = 0; i6 < h.size(); i6++) {
                        z &= h.get(i6).m5037a() != i5;
                    }
                    if (z) {
                        i4 = i5;
                    }
                    i3++;
                }
                if (i4 != -1) {
                    ViewCompat.m6538a(v, new AccessibilityNodeInfoCompat.C4257a(null, i4, string, cVar, null));
                }
                this.f2069V = i4;
            }
            if (this.f2050C && this.f2053F != 5) {
                m11842J(v, AccessibilityNodeInfoCompat.C4257a.f16864l, 5);
            }
            int i7 = this.f2053F;
            if (i7 == 3) {
                if (this.f2072b) {
                    i2 = 4;
                }
                m11842J(v, AccessibilityNodeInfoCompat.C4257a.f16863k, i2);
            } else if (i7 == 4) {
                if (this.f2072b) {
                    i2 = 3;
                }
                m11842J(v, AccessibilityNodeInfoCompat.C4257a.f16862j, i2);
            } else if (i7 == 6) {
                m11842J(v, AccessibilityNodeInfoCompat.C4257a.f16863k, 4);
                m11842J(v, AccessibilityNodeInfoCompat.C4257a.f16862j, 3);
            }
        }
    }

    /* renamed from: T */
    public final void m11832T(int i) {
        ValueAnimator valueAnimator;
        if (i != 2) {
            boolean z = i == 3;
            if (this.f2090t != z) {
                this.f2090t = z;
                if (this.f2079i != null && (valueAnimator = this.f2092v) != null) {
                    if (valueAnimator.isRunning()) {
                        this.f2092v.reverse();
                        return;
                    }
                    float f = z ? 0.0f : 1.0f;
                    this.f2092v.setFloatValues(1.0f - f, f);
                    this.f2092v.start();
                }
            }
        }
    }

    /* renamed from: U */
    public final void m11831U(boolean z) {
        WeakReference<V> weakReference = this.f2061N;
        if (weakReference != null) {
            ViewParent parent = weakReference.get().getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (z) {
                    if (this.f2068U == null) {
                        this.f2068U = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    if (childAt != this.f2061N.get() && z) {
                        this.f2068U.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    }
                }
                if (!z) {
                    this.f2068U = null;
                }
            }
        }
    }

    /* renamed from: V */
    public final void m11830V(boolean z) {
        V v;
        if (this.f2061N != null) {
            m11849C();
            if (this.f2053F == 4 && (v = this.f2061N.get()) != null) {
                if (z) {
                    m11836P(this.f2053F);
                } else {
                    v.requestLayout();
                }
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: f */
    public void mo11640f(CoordinatorLayout.C0111f fVar) {
        this.f2061N = null;
        this.f2054G = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: i */
    public void mo11829i() {
        this.f2061N = null;
        this.f2054G = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: j */
    public boolean mo1837j(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        C5549e eVar;
        if (!v.isShown() || !this.f2052E) {
            this.f2055H = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        View view = null;
        if (actionMasked == 0) {
            this.f2065R = -1;
            VelocityTracker velocityTracker = this.f2064Q;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f2064Q = null;
            }
        }
        if (this.f2064Q == null) {
            this.f2064Q = VelocityTracker.obtain();
        }
        this.f2064Q.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.f2066S = (int) motionEvent.getY();
            if (this.f2053F != 2) {
                WeakReference<View> weakReference = this.f2062O;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && coordinatorLayout.m12345u(view2, x, this.f2066S)) {
                    this.f2065R = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f2067T = true;
                }
            }
            this.f2055H = this.f2065R == -1 && !coordinatorLayout.m12345u(v, x, this.f2066S);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f2067T = false;
            this.f2065R = -1;
            if (this.f2055H) {
                this.f2055H = false;
                return false;
            }
        }
        if (!this.f2055H && (eVar = this.f2054G) != null && eVar.m3169y(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.f2062O;
        if (weakReference2 != null) {
            view = weakReference2.get();
        }
        return actionMasked == 2 && view != null && !this.f2055H && this.f2053F != 1 && !coordinatorLayout.m12345u(view, (int) motionEvent.getX(), (int) motionEvent.getY()) && this.f2054G != null && Math.abs(((float) this.f2066S) - motionEvent.getY()) > ((float) this.f2054G.f20957b);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: k */
    public boolean mo1832k(CoordinatorLayout coordinatorLayout, V v, int i) {
        MaterialShapeDrawable hVar;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (coordinatorLayout.getFitsSystemWindows() && !v.getFitsSystemWindows()) {
            v.setFitsSystemWindows(true);
        }
        if (this.f2061N == null) {
            this.f2076f = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z = Build.VERSION.SDK_INT >= 29 && !this.f2082l && !this.f2075e;
            if (this.f2083m || this.f2084n || this.f2085o || z) {
                AnimatorSetCompat.m2304z(v, new C0856b(this, z));
            }
            this.f2061N = new WeakReference<>(v);
            if (this.f2078h && (hVar = this.f2079i) != null) {
                v.setBackground(hVar);
            }
            MaterialShapeDrawable hVar2 = this.f2079i;
            if (hVar2 != null) {
                float f = this.f2049B;
                if (f == -1.0f) {
                    f = v.getElevation();
                }
                hVar2.m3863p(f);
                boolean z2 = this.f2053F == 3;
                this.f2090t = z2;
                this.f2079i.m3861r(z2 ? 0.0f : 1.0f);
            }
            m11833S();
            if (v.getImportantForAccessibility() == 0) {
                v.setImportantForAccessibility(1);
            }
            int measuredWidth = v.getMeasuredWidth();
            int i2 = this.f2080j;
            if (measuredWidth > i2 && i2 != -1) {
                ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
                layoutParams.width = this.f2080j;
                v.post(new RunnableC0359a(this, v, layoutParams));
            }
        }
        if (this.f2054G == null) {
            this.f2054G = new C5549e(coordinatorLayout.getContext(), coordinatorLayout, this.f2070W);
        }
        int top = v.getTop();
        coordinatorLayout.m12343w(v, i);
        this.f2059L = coordinatorLayout.getWidth();
        this.f2060M = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.f2058K = height;
        int i3 = this.f2060M;
        int i4 = i3 - height;
        int i5 = this.f2088r;
        if (i4 < i5) {
            if (this.f2086p) {
                this.f2058K = i3;
            } else {
                this.f2058K = i3 - i5;
            }
        }
        this.f2094x = Math.max(0, i3 - this.f2058K);
        this.f2095y = (int) ((1.0f - this.f2096z) * this.f2060M);
        m11849C();
        int i6 = this.f2053F;
        if (i6 == 3) {
            v.offsetTopAndBottom(m11843I());
        } else if (i6 == 6) {
            v.offsetTopAndBottom(this.f2095y);
        } else if (this.f2050C && i6 == 5) {
            v.offsetTopAndBottom(this.f2060M);
        } else if (i6 == 4) {
            v.offsetTopAndBottom(this.f2048A);
        } else if (i6 == 1 || i6 == 2) {
            v.offsetTopAndBottom(top - v.getTop());
        }
        this.f2062O = new WeakReference<>(m11845G(v));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: n */
    public boolean mo11828n(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.f2062O;
        return (weakReference == null || view != weakReference.get() || this.f2053F == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: p */
    public void mo11827p(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 != 1) {
            WeakReference<View> weakReference = this.f2062O;
            if (view == (weakReference != null ? weakReference.get() : null)) {
                int top = v.getTop();
                int i4 = top - i2;
                if (i2 > 0) {
                    if (i4 < m11843I()) {
                        iArr[1] = top - m11843I();
                        AtomicInteger atomicInteger = ViewCompat.f15283a;
                        v.offsetTopAndBottom(-iArr[1]);
                        m11838N(3);
                    } else if (this.f2052E) {
                        iArr[1] = i2;
                        AtomicInteger atomicInteger2 = ViewCompat.f15283a;
                        v.offsetTopAndBottom(-i2);
                        m11838N(1);
                    } else {
                        return;
                    }
                } else if (i2 < 0 && !view.canScrollVertically(-1)) {
                    int i5 = this.f2048A;
                    if (i4 > i5 && !this.f2050C) {
                        iArr[1] = top - i5;
                        AtomicInteger atomicInteger3 = ViewCompat.f15283a;
                        v.offsetTopAndBottom(-iArr[1]);
                        m11838N(4);
                    } else if (this.f2052E) {
                        iArr[1] = i2;
                        AtomicInteger atomicInteger4 = ViewCompat.f15283a;
                        v.offsetTopAndBottom(-i2);
                        m11838N(1);
                    } else {
                        return;
                    }
                }
                m11846F(v.getTop());
                this.f2056I = i2;
                this.f2057J = true;
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: r */
    public void mo11826r(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: u */
    public void mo11825u(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        C0363e eVar = (C0363e) parcelable;
        int i = this.f2071a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.f2074d = eVar.f2102d;
            }
            if (i == -1 || (i & 2) == 2) {
                this.f2072b = eVar.f2103e;
            }
            if (i == -1 || (i & 4) == 4) {
                this.f2050C = eVar.f2104f;
            }
            if (i == -1 || (i & 8) == 8) {
                this.f2051D = eVar.f2105g;
            }
        }
        int i2 = eVar.f2101c;
        if (i2 == 1 || i2 == 2) {
            this.f2053F = 4;
        } else {
            this.f2053F = i2;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: v */
    public Parcelable mo11824v(CoordinatorLayout coordinatorLayout, V v) {
        return new C0363e((Parcelable) View.BaseSavedState.EMPTY_STATE, (BottomSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: x */
    public boolean mo11823x(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.f2056I = 0;
        this.f2057J = false;
        return (i & 2) != 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0108c
    /* renamed from: z */
    public void mo11822z(CoordinatorLayout coordinatorLayout, V v, View view, int i) {
        int i2;
        float f;
        int i3 = 3;
        if (v.getTop() == m11843I()) {
            m11838N(3);
            return;
        }
        WeakReference<View> weakReference = this.f2062O;
        if (weakReference != null && view == weakReference.get() && this.f2057J) {
            i3 = 4;
            i3 = 6;
            if (this.f2056I > 0) {
                if (this.f2072b) {
                    i2 = this.f2094x;
                } else {
                    int top = v.getTop();
                    int i4 = this.f2095y;
                    if (top > i4) {
                        i2 = i4;
                    } else {
                        i2 = m11843I();
                    }
                }
                m11834R(v, i3, i2, false);
                this.f2057J = false;
            }
            if (this.f2050C) {
                VelocityTracker velocityTracker = this.f2064Q;
                if (velocityTracker == null) {
                    f = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX, this.f2073c);
                    f = this.f2064Q.getYVelocity(this.f2065R);
                }
                if (m11835Q(v, f)) {
                    i2 = this.f2060M;
                    i3 = 5;
                    m11834R(v, i3, i2, false);
                    this.f2057J = false;
                }
            }
            if (this.f2056I == 0) {
                int top2 = v.getTop();
                if (!this.f2072b) {
                    int i5 = this.f2095y;
                    if (top2 < i5) {
                        if (top2 < Math.abs(top2 - this.f2048A)) {
                            i2 = m11843I();
                        } else {
                            i2 = this.f2095y;
                        }
                    } else if (Math.abs(top2 - i5) < Math.abs(top2 - this.f2048A)) {
                        i2 = this.f2095y;
                    } else {
                        i2 = this.f2048A;
                    }
                } else if (Math.abs(top2 - this.f2094x) < Math.abs(top2 - this.f2048A)) {
                    i2 = this.f2094x;
                } else {
                    i2 = this.f2048A;
                }
            } else if (this.f2072b) {
                i2 = this.f2048A;
            } else {
                int top3 = v.getTop();
                if (Math.abs(top3 - this.f2095y) < Math.abs(top3 - this.f2048A)) {
                    i2 = this.f2095y;
                } else {
                    i2 = this.f2048A;
                }
            }
            m11834R(v, i3, i2, false);
            this.f2057J = false;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e */
    /* loaded from: classes.dex */
    public static class C0363e extends AbsSavedState {
        public static final Parcelable.Creator<C0363e> CREATOR = new C0364a();

        /* renamed from: c */
        public final int f2101c;

        /* renamed from: d */
        public int f2102d;

        /* renamed from: e */
        public boolean f2103e;

        /* renamed from: f */
        public boolean f2104f;

        /* renamed from: g */
        public boolean f2105g;

        /* renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e$a */
        /* loaded from: classes.dex */
        public static class C0364a implements Parcelable.ClassLoaderCreator<C0363e> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public C0363e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0363e(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new C0363e[i];
            }

            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new C0363e(parcel, (ClassLoader) null);
            }
        }

        public C0363e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2101c = parcel.readInt();
            this.f2102d = parcel.readInt();
            boolean z = false;
            this.f2103e = parcel.readInt() == 1;
            this.f2104f = parcel.readInt() == 1;
            this.f2105g = parcel.readInt() == 1 ? true : z;
        }

        @Override // tencent.p613t0.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f20428a, i);
            parcel.writeInt(this.f2101c);
            parcel.writeInt(this.f2102d);
            parcel.writeInt(this.f2103e ? 1 : 0);
            parcel.writeInt(this.f2104f ? 1 : 0);
            parcel.writeInt(this.f2105g ? 1 : 0);
        }

        public C0363e(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f2101c = bottomSheetBehavior.f2053F;
            this.f2102d = bottomSheetBehavior.f2074d;
            this.f2103e = bottomSheetBehavior.f2072b;
            this.f2104f = bottomSheetBehavior.f2050C;
            this.f2105g = bottomSheetBehavior.f2051D;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i;
        this.f2071a = 0;
        this.f2072b = true;
        this.f2080j = -1;
        this.f2091u = null;
        this.f2096z = 0.5f;
        this.f2049B = -1.0f;
        this.f2052E = true;
        this.f2053F = 4;
        this.f2063P = new ArrayList<>();
        this.f2069V = -1;
        this.f2070W = new C0361c();
        this.f2077g = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5582a.f21245g);
        this.f2078h = obtainStyledAttributes.hasValue(16);
        boolean hasValue = obtainStyledAttributes.hasValue(2);
        if (hasValue) {
            m11847E(context, attributeSet, hasValue, AnimatorSetCompat.m2368M(context, obtainStyledAttributes, 2));
        } else {
            m11847E(context, attributeSet, hasValue, null);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f2092v = ofFloat;
        ofFloat.setDuration(500L);
        this.f2092v.addUpdateListener(new tencent.p028a8.BottomSheetBehavior(this));
        this.f2049B = obtainStyledAttributes.getDimension(1, -1.0f);
        if (obtainStyledAttributes.hasValue(0)) {
            this.f2080j = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(8);
        if (peekValue == null || (i = peekValue.data) != -1) {
            m11840L(obtainStyledAttributes.getDimensionPixelSize(8, -1));
        } else {
            m11840L(i);
        }
        m11841K(obtainStyledAttributes.getBoolean(7, false));
        this.f2082l = obtainStyledAttributes.getBoolean(11, false);
        boolean z = obtainStyledAttributes.getBoolean(5, true);
        if (this.f2072b != z) {
            this.f2072b = z;
            if (this.f2061N != null) {
                m11849C();
            }
            m11838N((!this.f2072b || this.f2053F != 6) ? this.f2053F : 3);
            m11833S();
        }
        this.f2051D = obtainStyledAttributes.getBoolean(10, false);
        this.f2052E = obtainStyledAttributes.getBoolean(3, true);
        this.f2071a = obtainStyledAttributes.getInt(9, 0);
        float f = obtainStyledAttributes.getFloat(6, 0.5f);
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f2096z = f;
        if (this.f2061N != null) {
            this.f2095y = (int) ((1.0f - f) * this.f2060M);
        }
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(4);
        if (peekValue2 == null || peekValue2.type != 16) {
            int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(4, 0);
            if (dimensionPixelOffset >= 0) {
                this.f2093w = dimensionPixelOffset;
            } else {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        } else {
            int i2 = peekValue2.data;
            if (i2 >= 0) {
                this.f2093w = i2;
            } else {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        }
        this.f2083m = obtainStyledAttributes.getBoolean(12, false);
        this.f2084n = obtainStyledAttributes.getBoolean(13, false);
        this.f2085o = obtainStyledAttributes.getBoolean(14, false);
        this.f2086p = obtainStyledAttributes.getBoolean(15, true);
        obtainStyledAttributes.recycle();
        this.f2073c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
