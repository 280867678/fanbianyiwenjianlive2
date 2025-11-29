package com.google.android.material.bottomsheet;

import a.h.j.m;
import a.h.j.w.b;
import a.h.j.w.d;
import a.j.b.e;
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
import b.b.a.a.r.p;
import b.b.a.a.r.q;
import b.b.a.a.r.s;
import b.b.a.a.x.g;
import b.b.a.a.x.j;
import com.junge.algorithmAide.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public boolean A;
    public int B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public WeakReference<V> G;
    public WeakReference<View> H;
    public final ArrayList<d> I;
    public VelocityTracker J;
    public int K;
    public int L;
    public boolean M;
    public Map<View, Integer> N;
    public final e.c O;

    /* renamed from: a  reason: collision with root package name */
    public int f2724a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2725b;

    /* renamed from: c  reason: collision with root package name */
    public float f2726c;

    /* renamed from: d  reason: collision with root package name */
    public int f2727d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2728e;

    /* renamed from: f  reason: collision with root package name */
    public int f2729f;

    /* renamed from: g  reason: collision with root package name */
    public int f2730g;
    public boolean h;
    public g i;
    public int j;
    public boolean k;
    public j l;
    public boolean m;
    public BottomSheetBehavior<V>.f n;
    public ValueAnimator o;
    public int p;
    public int q;
    public int r;
    public float s;
    public int t;
    public float u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public a.j.b.e z;

    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ View f2731b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f2732c;

        public a(View view, int i) {
            this.f2731b = view;
            this.f2732c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.L(this.f2731b, this.f2732c);
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c {
        public b() {
        }

        @Override // a.j.b.e.c
        public int a(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // a.j.b.e.c
        public int b(View view, int i, int i2) {
            int H = BottomSheetBehavior.this.H();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return a.h.b.g.h(i, H, bottomSheetBehavior.v ? bottomSheetBehavior.F : bottomSheetBehavior.t);
        }

        @Override // a.j.b.e.c
        public int d(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.v ? bottomSheetBehavior.F : bottomSheetBehavior.t;
        }

        @Override // a.j.b.e.c
        public void i(int i) {
            if (i == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.x) {
                    bottomSheetBehavior.K(1);
                }
            }
        }

        @Override // a.j.b.e.c
        public void j(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.F(i2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0080, code lost:
            if (java.lang.Math.abs(r8.getTop() - r7.f2734a.p) < java.lang.Math.abs(r8.getTop() - r7.f2734a.r)) goto L_0x0082;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
            r9 = r7.f2734a.p;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b8, code lost:
            if (java.lang.Math.abs(r9 - r7.f2734a.r) < java.lang.Math.abs(r9 - r7.f2734a.t)) goto L_0x00ba;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00f0, code lost:
            if (r9 < java.lang.Math.abs(r9 - r10.t)) goto L_0x0082;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x0102, code lost:
            if (java.lang.Math.abs(r9 - r1) < java.lang.Math.abs(r9 - r7.f2734a.t)) goto L_0x00ba;
         */
        @Override // a.j.b.e.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void k(android.view.View r8, float r9, float r10) {
            /*
                Method dump skipped, instructions count: 267
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.b.k(android.view.View, float, float):void");
        }

        @Override // a.j.b.e.c
        public boolean l(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.y;
            if (i2 == 1 || bottomSheetBehavior.M) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.K == i) {
                WeakReference<View> weakReference = bottomSheetBehavior.H;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.G;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* loaded from: classes.dex */
    public class c implements a.h.j.w.d {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f2735a;

        public c(int i) {
            this.f2735a = i;
        }

        @Override // a.h.j.w.d
        public boolean a(View view, d.a aVar) {
            BottomSheetBehavior.this.J(this.f2735a);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class d {
        public abstract void a(View view, float f2);

        public abstract void b(View view, int i);
    }

    /* loaded from: classes.dex */
    public static class e extends a.j.a.a {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        public final int f2737d;

        /* renamed from: e  reason: collision with root package name */
        public int f2738e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f2739f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f2740g;
        public boolean h;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.ClassLoaderCreator<e> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new e(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new e[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new e(parcel, classLoader);
            }
        }

        public e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2737d = parcel.readInt();
            this.f2738e = parcel.readInt();
            boolean z = false;
            this.f2739f = parcel.readInt() == 1;
            this.f2740g = parcel.readInt() == 1;
            this.h = parcel.readInt() == 1 ? true : z;
        }

        public e(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f2737d = bottomSheetBehavior.y;
            this.f2738e = bottomSheetBehavior.f2727d;
            this.f2739f = bottomSheetBehavior.f2725b;
            this.f2740g = bottomSheetBehavior.v;
            this.h = bottomSheetBehavior.w;
        }

        @Override // a.j.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.f980b, i);
            parcel.writeInt(this.f2737d);
            parcel.writeInt(this.f2738e);
            parcel.writeInt(this.f2739f ? 1 : 0);
            parcel.writeInt(this.f2740g ? 1 : 0);
            parcel.writeInt(this.h ? 1 : 0);
        }
    }

    /* loaded from: classes.dex */
    public class f implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final View f2741b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f2742c;

        /* renamed from: d  reason: collision with root package name */
        public int f2743d;

        public f(View view, int i) {
            this.f2741b = view;
            this.f2743d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.j.b.e eVar = BottomSheetBehavior.this.z;
            if (eVar == null || !eVar.i(true)) {
                BottomSheetBehavior.this.K(this.f2743d);
            } else {
                View view = this.f2741b;
                WeakHashMap<View, String> weakHashMap = m.f910a;
                view.postOnAnimation(this);
            }
            this.f2742c = false;
        }
    }

    public BottomSheetBehavior() {
        this.f2724a = 0;
        this.f2725b = true;
        this.n = null;
        this.s = 0.5f;
        this.u = -1.0f;
        this.x = true;
        this.y = 4;
        this.I = new ArrayList<>();
        this.O = new b();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i;
        int i2;
        this.f2724a = 0;
        this.f2725b = true;
        this.n = null;
        this.s = 0.5f;
        this.u = -1.0f;
        this.x = true;
        this.y = 4;
        this.I = new ArrayList<>();
        this.O = new b();
        this.f2730g = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.b.a.a.b.f1969d);
        this.h = obtainStyledAttributes.hasValue(11);
        boolean hasValue = obtainStyledAttributes.hasValue(1);
        if (hasValue) {
            E(context, attributeSet, hasValue, b.b.a.a.a.w(context, obtainStyledAttributes, 1));
        } else {
            E(context, attributeSet, hasValue, null);
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o = ofFloat;
        ofFloat.setDuration(500L);
        this.o.addUpdateListener(new b.b.a.a.h.a(this));
        if (Build.VERSION.SDK_INT >= 21) {
            this.u = obtainStyledAttributes.getDimension(0, -1.0f);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(7);
        if (peekValue == null || (i2 = peekValue.data) != -1) {
            I(obtainStyledAttributes.getDimensionPixelSize(7, -1));
        } else {
            I(i2);
        }
        boolean z = obtainStyledAttributes.getBoolean(6, false);
        if (this.v != z) {
            this.v = z;
            if (!z && this.y == 5) {
                J(4);
            }
            P();
        }
        this.k = obtainStyledAttributes.getBoolean(10, false);
        boolean z2 = obtainStyledAttributes.getBoolean(4, true);
        if (this.f2725b != z2) {
            this.f2725b = z2;
            if (this.G != null) {
                C();
            }
            K((!this.f2725b || this.y != 6) ? this.y : 3);
            P();
        }
        this.w = obtainStyledAttributes.getBoolean(9, false);
        this.x = obtainStyledAttributes.getBoolean(2, true);
        this.f2724a = obtainStyledAttributes.getInt(8, 0);
        float f2 = obtainStyledAttributes.getFloat(5, 0.5f);
        if (f2 <= 0.0f || f2 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.s = f2;
        if (this.G != null) {
            this.r = (int) ((1.0f - f2) * this.F);
        }
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(3);
        if (peekValue2 == null || peekValue2.type != 16) {
            i = obtainStyledAttributes.getDimensionPixelOffset(3, 0);
            if (i < 0) {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        } else {
            i = peekValue2.data;
            if (i < 0) {
                throw new IllegalArgumentException("offset must be greater than or equal to 0");
            }
        }
        this.p = i;
        obtainStyledAttributes.recycle();
        this.f2726c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.y == 1 && actionMasked == 0) {
            return true;
        }
        a.j.b.e eVar = this.z;
        if (eVar != null) {
            eVar.p(motionEvent);
        }
        if (actionMasked == 0) {
            this.K = -1;
            VelocityTracker velocityTracker = this.J;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.J = null;
            }
        }
        if (this.J == null) {
            this.J = VelocityTracker.obtain();
        }
        this.J.addMovement(motionEvent);
        if (this.z != null && actionMasked == 2 && !this.A) {
            float abs = Math.abs(this.L - motionEvent.getY());
            a.j.b.e eVar2 = this.z;
            if (abs > eVar2.f991b) {
                eVar2.b(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.A;
    }

    public final void B(V v, b.a aVar, int i) {
        m.t(v, aVar, null, new c(i));
    }

    public final void C() {
        int D = D();
        if (this.f2725b) {
            this.t = Math.max(this.F - D, this.q);
        } else {
            this.t = this.F - D;
        }
    }

    public final int D() {
        int i;
        return this.f2728e ? Math.min(Math.max(this.f2729f, this.F - ((this.E * 9) / 16)), this.D) : (this.k || (i = this.j) <= 0) ? this.f2727d : Math.max(this.f2727d, i + this.f2730g);
    }

    public final void E(Context context, AttributeSet attributeSet, boolean z, ColorStateList colorStateList) {
        if (this.h) {
            this.l = j.b(context, attributeSet, R.attr.bottomSheetStyle, 2131821167).a();
            g gVar = new g(this.l);
            this.i = gVar;
            gVar.f2342b.f2350b = new b.b.a.a.o.a(context);
            gVar.w();
            if (!z || colorStateList == null) {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(16842801, typedValue, true);
                this.i.setTint(typedValue.data);
                return;
            }
            this.i.p(colorStateList);
        }
    }

    public void F(int i) {
        float f2;
        float f3;
        V v = this.G.get();
        if (!(v == null || this.I.isEmpty())) {
            int i2 = this.t;
            if (i > i2 || i2 == H()) {
                int i3 = this.t;
                f2 = i3 - i;
                f3 = this.F - i3;
            } else {
                int i4 = this.t;
                f2 = i4 - i;
                f3 = i4 - H();
            }
            float f4 = f2 / f3;
            for (int i5 = 0; i5 < this.I.size(); i5++) {
                this.I.get(i5).a(v, f4);
            }
        }
    }

    public View G(View view) {
        WeakHashMap<View, String> weakHashMap = m.f910a;
        if (Build.VERSION.SDK_INT >= 21 ? view.isNestedScrollingEnabled() : view instanceof a.h.j.d ? ((a.h.j.d) view).isNestedScrollingEnabled() : false) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View G = G(viewGroup.getChildAt(i));
            if (G != null) {
                return G;
            }
        }
        return null;
    }

    public int H() {
        return this.f2725b ? this.q : this.p;
    }

    public void I(int i) {
        boolean z = true;
        if (i == -1) {
            if (!this.f2728e) {
                this.f2728e = true;
            }
            z = false;
        } else {
            if (this.f2728e || this.f2727d != i) {
                this.f2728e = false;
                this.f2727d = Math.max(0, i);
            }
            z = false;
        }
        if (z) {
            S(false);
        }
    }

    public void J(int i) {
        if (i != this.y) {
            if (this.G != null) {
                M(i);
            } else if (i == 4 || i == 3 || i == 6 || (this.v && i == 5)) {
                this.y = i;
            }
        }
    }

    public void K(int i) {
        V v;
        if (this.y != i) {
            this.y = i;
            WeakReference<V> weakReference = this.G;
            if (!(weakReference == null || (v = weakReference.get()) == null)) {
                if (i == 3) {
                    R(true);
                } else if (i == 6 || i == 5 || i == 4) {
                    R(false);
                }
                Q(i);
                for (int i2 = 0; i2 < this.I.size(); i2++) {
                    this.I.get(i2).b(v, i);
                }
                P();
            }
        }
    }

    public void L(View view, int i) {
        int i2;
        int i3;
        if (i == 4) {
            i2 = this.t;
        } else if (i == 6) {
            i2 = this.r;
            if (this.f2725b && i2 <= (i3 = this.q)) {
                i = 3;
                i2 = i3;
            }
        } else if (i == 3) {
            i2 = H();
        } else if (!this.v || i != 5) {
            throw new IllegalArgumentException(b.a.a.a.a.b("Illegal state argument: ", i));
        } else {
            i2 = this.F;
        }
        O(view, i, i2, false);
    }

    public final void M(int i) {
        V v = this.G.get();
        if (v != null) {
            ViewParent parent = v.getParent();
            if (parent == null || !parent.isLayoutRequested() || !m.l(v)) {
                L(v, i);
            } else {
                v.post(new a(v, i));
            }
        }
    }

    public boolean N(View view, float f2) {
        if (this.w) {
            return true;
        }
        if (view.getTop() < this.t) {
            return false;
        }
        return Math.abs(((f2 * 0.1f) + ((float) view.getTop())) - ((float) this.t)) / ((float) D()) > 0.5f;
    }

    public void O(View view, int i, int i2, boolean z) {
        a.j.b.e eVar = this.z;
        if (eVar != null && (!z ? eVar.x(view, view.getLeft(), i2) : eVar.v(view.getLeft(), i2))) {
            K(2);
            Q(i);
            if (this.n == null) {
                this.n = new f(view, i);
            }
            BottomSheetBehavior<V>.f fVar = this.n;
            boolean z2 = fVar.f2742c;
            fVar.f2743d = i;
            if (!z2) {
                WeakHashMap<View, String> weakHashMap = m.f910a;
                view.postOnAnimation(fVar);
                this.n.f2742c = true;
                return;
            }
            return;
        }
        K(i);
    }

    public final void P() {
        V v;
        b.a aVar;
        WeakReference<V> weakReference = this.G;
        if (weakReference != null && (v = weakReference.get()) != null) {
            m.r(v, 524288);
            m.r(v, 262144);
            m.r(v, 1048576);
            if (this.v && this.y != 5) {
                B(v, b.a.l, 5);
            }
            int i = this.y;
            int i2 = 6;
            if (i == 3) {
                if (this.f2725b) {
                    i2 = 4;
                }
                aVar = b.a.k;
            } else if (i == 4) {
                if (this.f2725b) {
                    i2 = 3;
                }
                aVar = b.a.j;
            } else if (i == 6) {
                B(v, b.a.k, 4);
                B(v, b.a.j, 3);
                return;
            } else {
                return;
            }
            B(v, aVar, i2);
        }
    }

    public final void Q(int i) {
        ValueAnimator valueAnimator;
        if (i != 2) {
            boolean z = i == 3;
            if (this.m != z) {
                this.m = z;
                if (this.i != null && (valueAnimator = this.o) != null) {
                    if (valueAnimator.isRunning()) {
                        this.o.reverse();
                        return;
                    }
                    float f2 = z ? 0.0f : 1.0f;
                    this.o.setFloatValues(1.0f - f2, f2);
                    this.o.start();
                }
            }
        }
    }

    public final void R(boolean z) {
        WeakReference<V> weakReference = this.G;
        if (weakReference != null) {
            ViewParent parent = weakReference.get().getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (z) {
                    if (this.N == null) {
                        this.N = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    if (childAt != this.G.get() && z) {
                        this.N.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    }
                }
                if (!z) {
                    this.N = null;
                }
            }
        }
    }

    public final void S(boolean z) {
        V v;
        if (this.G != null) {
            C();
            if (this.y == 4 && (v = this.G.get()) != null) {
                if (z) {
                    M(this.y);
                } else {
                    v.requestLayout();
                }
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void f(CoordinatorLayout.f fVar) {
        this.G = null;
        this.z = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void i() {
        this.G = null;
        this.z = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean j(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        a.j.b.e eVar;
        if (!v.isShown() || !this.x) {
            this.A = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        View view = null;
        if (actionMasked == 0) {
            this.K = -1;
            VelocityTracker velocityTracker = this.J;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.J = null;
            }
        }
        if (this.J == null) {
            this.J = VelocityTracker.obtain();
        }
        this.J.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.L = (int) motionEvent.getY();
            if (this.y != 2) {
                WeakReference<View> weakReference = this.H;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && coordinatorLayout.p(view2, x, this.L)) {
                    this.K = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.M = true;
                }
            }
            this.A = this.K == -1 && !coordinatorLayout.p(v, x, this.L);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.M = false;
            this.K = -1;
            if (this.A) {
                this.A = false;
                return false;
            }
        }
        if (!this.A && (eVar = this.z) != null && eVar.w(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.H;
        if (weakReference2 != null) {
            view = weakReference2.get();
        }
        return actionMasked == 2 && view != null && !this.A && this.y != 1 && !coordinatorLayout.p(view, (int) motionEvent.getX(), (int) motionEvent.getY()) && this.z != null && Math.abs(((float) this.L) - motionEvent.getY()) > ((float) this.z.f991b);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v, int i) {
        int i2;
        g gVar;
        WeakHashMap<View, String> weakHashMap = m.f910a;
        if (coordinatorLayout.getFitsSystemWindows() && !v.getFitsSystemWindows()) {
            v.setFitsSystemWindows(true);
        }
        if (this.G == null) {
            this.f2729f = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29 && !this.k && !this.f2728e) {
                m.A(v, new p(new b.b.a.a.h.b(this), new s(v.getPaddingStart(), v.getPaddingTop(), v.getPaddingEnd(), v.getPaddingBottom())));
                if (!m.l(v)) {
                    v.addOnAttachStateChangeListener(new q());
                } else if (i3 >= 20) {
                    v.requestApplyInsets();
                } else {
                    v.requestFitSystemWindows();
                }
            }
            this.G = new WeakReference<>(v);
            if (this.h && (gVar = this.i) != null) {
                v.setBackground(gVar);
            }
            g gVar2 = this.i;
            if (gVar2 != null) {
                float f2 = this.u;
                if (f2 == -1.0f) {
                    f2 = m.i(v);
                }
                gVar2.o(f2);
                boolean z = this.y == 3;
                this.m = z;
                this.i.q(z ? 0.0f : 1.0f);
            }
            P();
            if (v.getImportantForAccessibility() == 0) {
                m.z(v, 1);
            }
        }
        if (this.z == null) {
            this.z = new a.j.b.e(coordinatorLayout.getContext(), coordinatorLayout, this.O);
        }
        int top = v.getTop();
        coordinatorLayout.r(v, i);
        this.E = coordinatorLayout.getWidth();
        this.F = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.D = height;
        this.q = Math.max(0, this.F - height);
        this.r = (int) ((1.0f - this.s) * this.F);
        C();
        int i4 = this.y;
        if (i4 == 3) {
            i2 = H();
        } else if (i4 == 6) {
            i2 = this.r;
        } else if (this.v && i4 == 5) {
            i2 = this.F;
        } else if (i4 == 4) {
            i2 = this.t;
        } else {
            if (i4 == 1 || i4 == 2) {
                m.p(v, top - v.getTop());
            }
            this.H = new WeakReference<>(G(v));
            return true;
        }
        m.p(v, i2);
        this.H = new WeakReference<>(G(v));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean n(CoordinatorLayout coordinatorLayout, V v, View view, float f2, float f3) {
        WeakReference<View> weakReference = this.H;
        return (weakReference == null || view != weakReference.get() || this.y == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void p(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        int i4;
        if (i3 != 1) {
            WeakReference<View> weakReference = this.H;
            if (view == (weakReference != null ? weakReference.get() : null)) {
                int top = v.getTop();
                int i5 = top - i2;
                if (i2 > 0) {
                    if (i5 < H()) {
                        iArr[1] = top - H();
                        m.p(v, -iArr[1]);
                        i4 = 3;
                        K(i4);
                    } else if (this.x) {
                        iArr[1] = i2;
                        m.p(v, -i2);
                        K(1);
                    } else {
                        return;
                    }
                } else if (i2 < 0 && !view.canScrollVertically(-1)) {
                    int i6 = this.t;
                    if (i5 > i6 && !this.v) {
                        iArr[1] = top - i6;
                        m.p(v, -iArr[1]);
                        i4 = 4;
                        K(i4);
                    } else if (this.x) {
                        iArr[1] = i2;
                        m.p(v, -i2);
                        K(1);
                    } else {
                        return;
                    }
                }
                F(v.getTop());
                this.B = i2;
                this.C = true;
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void r(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void u(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        e eVar = (e) parcelable;
        int i = this.f2724a;
        if (i != 0) {
            if (i == -1 || (i & 1) == 1) {
                this.f2727d = eVar.f2738e;
            }
            if (i == -1 || (i & 2) == 2) {
                this.f2725b = eVar.f2739f;
            }
            if (i == -1 || (i & 4) == 4) {
                this.v = eVar.f2740g;
            }
            if (i == -1 || (i & 8) == 8) {
                this.w = eVar.h;
            }
        }
        int i2 = eVar.f2737d;
        if (i2 == 1 || i2 == 2) {
            this.y = 4;
        } else {
            this.y = i2;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable v(CoordinatorLayout coordinatorLayout, V v) {
        return new e((Parcelable) View.BaseSavedState.EMPTY_STATE, (BottomSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean x(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.B = 0;
        this.C = false;
        return (i & 2) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
        if (r2 > r4) goto L_0x00b2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
        if (java.lang.Math.abs(r2 - r1.q) < java.lang.Math.abs(r2 - r1.t)) goto L_0x0072;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0081, code lost:
        if (r2 < java.lang.Math.abs(r2 - r1.t)) goto L_0x0083;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
        r2 = r1.p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0093, code lost:
        if (java.lang.Math.abs(r2 - r4) < java.lang.Math.abs(r2 - r1.t)) goto L_0x00b0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ae, code lost:
        if (java.lang.Math.abs(r2 - r1.r) < java.lang.Math.abs(r2 - r1.t)) goto L_0x00b0;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(androidx.coordinatorlayout.widget.CoordinatorLayout r2, V r3, android.view.View r4, int r5) {
        /*
            r1 = this;
            int r2 = r3.getTop()
            int r5 = r1.H()
            r0 = 3
            if (r2 != r5) goto L_0x000f
            r1.K(r0)
            return
        L_0x000f:
            java.lang.ref.WeakReference<android.view.View> r2 = r1.H
            if (r2 == 0) goto L_0x00be
            java.lang.Object r2 = r2.get()
            if (r4 != r2) goto L_0x00be
            boolean r2 = r1.C
            if (r2 != 0) goto L_0x001f
            goto L_0x00be
        L_0x001f:
            int r2 = r1.B
            if (r2 <= 0) goto L_0x0032
            boolean r2 = r1.f2725b
            if (r2 == 0) goto L_0x0028
            goto L_0x0072
        L_0x0028:
            int r2 = r3.getTop()
            int r4 = r1.r
            if (r2 <= r4) goto L_0x0083
            goto L_0x00b2
        L_0x0032:
            boolean r2 = r1.v
            if (r2 == 0) goto L_0x0055
            android.view.VelocityTracker r2 = r1.J
            if (r2 != 0) goto L_0x003c
            r2 = 0
            goto L_0x004b
        L_0x003c:
            r4 = 1000(0x3e8, float:1.401E-42)
            float r5 = r1.f2726c
            r2.computeCurrentVelocity(r4, r5)
            android.view.VelocityTracker r2 = r1.J
            int r4 = r1.K
            float r2 = r2.getYVelocity(r4)
        L_0x004b:
            boolean r2 = r1.N(r3, r2)
            if (r2 == 0) goto L_0x0055
            int r2 = r1.F
            r0 = 5
            goto L_0x00b8
        L_0x0055:
            int r2 = r1.B
            if (r2 != 0) goto L_0x0096
            int r2 = r3.getTop()
            boolean r4 = r1.f2725b
            if (r4 == 0) goto L_0x0075
            int r4 = r1.q
            int r4 = r2 - r4
            int r4 = java.lang.Math.abs(r4)
            int r5 = r1.t
            int r2 = r2 - r5
            int r2 = java.lang.Math.abs(r2)
            if (r4 >= r2) goto L_0x00b5
        L_0x0072:
            int r2 = r1.q
            goto L_0x00b8
        L_0x0075:
            int r4 = r1.r
            if (r2 >= r4) goto L_0x0086
            int r4 = r1.t
            int r4 = r2 - r4
            int r4 = java.lang.Math.abs(r4)
            if (r2 >= r4) goto L_0x00b0
        L_0x0083:
            int r2 = r1.p
            goto L_0x00b8
        L_0x0086:
            int r4 = r2 - r4
            int r4 = java.lang.Math.abs(r4)
            int r5 = r1.t
            int r2 = r2 - r5
            int r2 = java.lang.Math.abs(r2)
            if (r4 >= r2) goto L_0x00b5
            goto L_0x00b0
        L_0x0096:
            boolean r2 = r1.f2725b
            if (r2 == 0) goto L_0x009b
            goto L_0x00b5
        L_0x009b:
            int r2 = r3.getTop()
            int r4 = r1.r
            int r4 = r2 - r4
            int r4 = java.lang.Math.abs(r4)
            int r5 = r1.t
            int r2 = r2 - r5
            int r2 = java.lang.Math.abs(r2)
            if (r4 >= r2) goto L_0x00b5
        L_0x00b0:
            int r4 = r1.r
        L_0x00b2:
            r0 = 6
            r2 = r4
            goto L_0x00b8
        L_0x00b5:
            int r2 = r1.t
            r0 = 4
        L_0x00b8:
            r4 = 0
            r1.O(r3, r0, r2, r4)
            r1.C = r4
        L_0x00be:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.z(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }
}
