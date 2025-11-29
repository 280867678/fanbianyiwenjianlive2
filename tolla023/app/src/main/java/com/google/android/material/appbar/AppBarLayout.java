package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.C0485a;
import com.google.android.material.internal.C4956n;
import com.google.android.material.theme.p330a.C5108a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p032f.C1044a;
import p006b.p028g.p037k.C1084c;
import p006b.p028g.p038l.AbstractC1146k;
import p006b.p028g.p038l.AbstractC1152q;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1158w;
import p006b.p028g.p038l.p039f0.AbstractC1133f;
import p006b.p028g.p038l.p039f0.C1124c;
import p006b.p042i.p043a.AbstractC1179a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2578g;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p170m.C2584a;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2634i;

/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.AbstractC0421b {

    /* renamed from: a */
    private static final int f18136a = C2582k.f11188h;

    /* renamed from: b */
    private int f18137b;

    /* renamed from: c */
    private int f18138c;

    /* renamed from: d */
    private int f18139d;

    /* renamed from: e */
    private int f18140e;

    /* renamed from: f */
    private boolean f18141f;

    /* renamed from: g */
    private int f18142g;

    /* renamed from: h */
    private C1110e0 f18143h;

    /* renamed from: i */
    private List<AbstractC4736c> f18144i;

    /* renamed from: j */
    private boolean f18145j;

    /* renamed from: k */
    private boolean f18146k;

    /* renamed from: l */
    private boolean f18147l;

    /* renamed from: m */
    private boolean f18148m;

    /* renamed from: n */
    private int f18149n;

    /* renamed from: o */
    private WeakReference<View> f18150o;

    /* renamed from: p */
    private ValueAnimator f18151p;

    /* renamed from: q */
    private int[] f18152q;

    /* renamed from: r */
    private Drawable f18153r;

    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends AppBarLayout> extends AbstractC4743a<T> {

        /* renamed from: k */
        private int f18154k;

        /* renamed from: l */
        private int f18155l;

        /* renamed from: m */
        private ValueAnimator f18156m;

        /* renamed from: n */
        private int f18157n = -1;

        /* renamed from: o */
        private boolean f18158o;

        /* renamed from: p */
        private float f18159p;

        /* renamed from: q */
        private WeakReference<View> f18160q;

        /* renamed from: r */
        private AbstractC4731d f18161r;

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        /* loaded from: classes.dex */
        public class C4728a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            final /* synthetic */ CoordinatorLayout f18162a;

            /* renamed from: b */
            final /* synthetic */ AppBarLayout f18163b;

            C4728a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                BaseBehavior.this = r1;
                this.f18162a = coordinatorLayout;
                this.f18163b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.m11342P(this.f18162a, this.f18163b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$b */
        /* loaded from: classes.dex */
        public class C4729b implements AbstractC1133f {

            /* renamed from: a */
            final /* synthetic */ CoordinatorLayout f18165a;

            /* renamed from: b */
            final /* synthetic */ AppBarLayout f18166b;

            /* renamed from: c */
            final /* synthetic */ View f18167c;

            /* renamed from: d */
            final /* synthetic */ int f18168d;

            C4729b(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
                BaseBehavior.this = r1;
                this.f18165a = coordinatorLayout;
                this.f18166b = appBarLayout;
                this.f18167c = view;
                this.f18168d = i;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p006b.p028g.p038l.p039f0.AbstractC1133f
            /* renamed from: a */
            public boolean mo11110a(View view, AbstractC1133f.AbstractC1134a abstractC1134a) {
                BaseBehavior.this.mo11132q(this.f18165a, this.f18166b, this.f18167c, 0, this.f18168d, new int[]{0, 0}, 1);
                return true;
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$c */
        /* loaded from: classes.dex */
        public class C4730c implements AbstractC1133f {

            /* renamed from: a */
            final /* synthetic */ AppBarLayout f18170a;

            /* renamed from: b */
            final /* synthetic */ boolean f18171b;

            C4730c(AppBarLayout appBarLayout, boolean z) {
                BaseBehavior.this = r1;
                this.f18170a = appBarLayout;
                this.f18171b = z;
            }

            @Override // p006b.p028g.p038l.p039f0.AbstractC1133f
            /* renamed from: a */
            public boolean mo11110a(View view, AbstractC1133f.AbstractC1134a abstractC1134a) {
                this.f18170a.setExpanded(this.f18171b);
                return true;
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$d */
        /* loaded from: classes.dex */
        public static abstract class AbstractC4731d<T extends AppBarLayout> {
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$e */
        /* loaded from: classes.dex */
        public static class C4732e extends AbstractC1179a {
            public static final Parcelable.Creator<C4732e> CREATOR = new C4733a();

            /* renamed from: c */
            int f18173c;

            /* renamed from: d */
            float f18174d;

            /* renamed from: e */
            boolean f18175e;

            /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$e$a */
            /* loaded from: classes.dex */
            static class C4733a implements Parcelable.ClassLoaderCreator<C4732e> {
                C4733a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a */
                public C4732e createFromParcel(Parcel parcel) {
                    return new C4732e(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b */
                public C4732e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new C4732e(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c */
                public C4732e[] newArray(int i) {
                    return new C4732e[i];
                }
            }

            public C4732e(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f18173c = parcel.readInt();
                this.f18174d = parcel.readFloat();
                this.f18175e = parcel.readByte() != 0;
            }

            public C4732e(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.f18173c);
                parcel.writeFloat(this.f18174d);
                parcel.writeByte(this.f18175e ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: S */
        private void m11410S(CoordinatorLayout coordinatorLayout, T t, View view) {
            if (mo11345M() != (-t.getTotalScrollRange()) && view.canScrollVertically(1)) {
                m11409T(coordinatorLayout, t, C1124c.C1125a.f5730m, false);
            }
            if (mo11345M() != 0) {
                if (!view.canScrollVertically(-1)) {
                    m11409T(coordinatorLayout, t, C1124c.C1125a.f5731n, true);
                    return;
                }
                int i = -t.getDownNestedPreScrollRange();
                if (i == 0) {
                    return;
                }
                C1158w.m22582j0(coordinatorLayout, C1124c.C1125a.f5731n, null, new C4729b(coordinatorLayout, t, view, i));
            }
        }

        /* renamed from: T */
        private void m11409T(CoordinatorLayout coordinatorLayout, T t, C1124c.C1125a c1125a, boolean z) {
            C1158w.m22582j0(coordinatorLayout, c1125a, null, new C4730c(t, z));
        }

        /* renamed from: U */
        private void m11408U(CoordinatorLayout coordinatorLayout, T t, int i, float f) {
            int abs = Math.abs(mo11345M() - i);
            float abs2 = Math.abs(f);
            m11407V(coordinatorLayout, t, i, abs2 > 0.0f ? Math.round((abs / abs2) * 1000.0f) * 3 : (int) (((abs / t.getHeight()) + 1.0f) * 150.0f));
        }

        /* renamed from: V */
        private void m11407V(CoordinatorLayout coordinatorLayout, T t, int i, int i2) {
            int mo11345M = mo11345M();
            if (mo11345M == i) {
                ValueAnimator valueAnimator = this.f18156m;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f18156m.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f18156m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f18156m = valueAnimator3;
                valueAnimator3.setInterpolator(C2584a.f11762e);
                this.f18156m.addUpdateListener(new C4728a(coordinatorLayout, t));
            } else {
                valueAnimator2.cancel();
            }
            this.f18156m.setDuration(Math.min(i2, 600));
            this.f18156m.setIntValues(mo11345M, i);
            this.f18156m.start();
        }

        /* renamed from: X */
        private boolean m11405X(CoordinatorLayout coordinatorLayout, T t, View view) {
            return t.m11428j() && coordinatorLayout.getHeight() - view.getHeight() <= t.getHeight();
        }

        /* renamed from: Y */
        private static boolean m11404Y(int i, int i2) {
            return (i & i2) == i2;
        }

        /* renamed from: Z */
        private View m11403Z(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof AbstractC1146k) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* renamed from: a0 */
        private static View m11402a0(AppBarLayout appBarLayout, int i) {
            int abs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = appBarLayout.getChildAt(i2);
                if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        /* renamed from: b0 */
        private int m11401b0(T t, int i) {
            int childCount = t.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t.getChildAt(i2);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C4737d c4737d = (C4737d) childAt.getLayoutParams();
                if (m11404Y(c4737d.m11374a(), 32)) {
                    top -= ((LinearLayout.LayoutParams) c4737d).topMargin;
                    bottom += ((LinearLayout.LayoutParams) c4737d).bottomMargin;
                }
                int i3 = -i;
                if (top <= i3 && bottom >= i3) {
                    return i2;
                }
            }
            return -1;
        }

        /* renamed from: e0 */
        private int m11398e0(T t, int i) {
            int abs = Math.abs(i);
            int childCount = t.getChildCount();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                }
                View childAt = t.getChildAt(i3);
                C4737d c4737d = (C4737d) childAt.getLayoutParams();
                Interpolator m11373b = c4737d.m11373b();
                if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                    i3++;
                } else if (m11373b != null) {
                    int m11374a = c4737d.m11374a();
                    if ((m11374a & 1) != 0) {
                        i2 = 0 + childAt.getHeight() + ((LinearLayout.LayoutParams) c4737d).topMargin + ((LinearLayout.LayoutParams) c4737d).bottomMargin;
                        if ((m11374a & 2) != 0) {
                            i2 -= C1158w.m22642C(childAt);
                        }
                    }
                    if (C1158w.m22553y(childAt)) {
                        i2 -= t.getTopInset();
                    }
                    if (i2 > 0) {
                        float f = i2;
                        return Integer.signum(i) * (childAt.getTop() + Math.round(f * m11373b.getInterpolation((abs - childAt.getTop()) / f)));
                    }
                }
            }
            return i;
        }

        /* renamed from: p0 */
        private boolean m11395p0(CoordinatorLayout coordinatorLayout, T t) {
            List<View> m25823w = coordinatorLayout.m25823w(t);
            int size = m25823w.size();
            for (int i = 0; i < size; i++) {
                CoordinatorLayout.AbstractC0422c m25802f = ((CoordinatorLayout.C0425f) m25823w.get(i).getLayoutParams()).m25802f();
                if (m25802f instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) m25802f).m11337K() != 0;
                }
            }
            return false;
        }

        /* renamed from: q0 */
        private void m11394q0(CoordinatorLayout coordinatorLayout, T t) {
            int mo11345M = mo11345M();
            int m11401b0 = m11401b0(t, mo11345M);
            if (m11401b0 >= 0) {
                View childAt = t.getChildAt(m11401b0);
                C4737d c4737d = (C4737d) childAt.getLayoutParams();
                int m11374a = c4737d.m11374a();
                if ((m11374a & 17) != 17) {
                    return;
                }
                int i = -childAt.getTop();
                int i2 = -childAt.getBottom();
                if (m11401b0 == t.getChildCount() - 1) {
                    i2 += t.getTopInset();
                }
                if (m11404Y(m11374a, 2)) {
                    i2 += C1158w.m22642C(childAt);
                } else if (m11404Y(m11374a, 5)) {
                    int m22642C = C1158w.m22642C(childAt) + i2;
                    if (mo11345M < m22642C) {
                        i = m22642C;
                    } else {
                        i2 = m22642C;
                    }
                }
                if (m11404Y(m11374a, 32)) {
                    i += ((LinearLayout.LayoutParams) c4737d).topMargin;
                    i2 -= ((LinearLayout.LayoutParams) c4737d).bottomMargin;
                }
                if (mo11345M < (i2 + i) / 2) {
                    i = i2;
                }
                m11408U(coordinatorLayout, t, C1044a.m22992b(i, -t.getTotalScrollRange(), 0), 0.0f);
            }
        }

        /* renamed from: r0 */
        private void m11393r0(CoordinatorLayout coordinatorLayout, T t) {
            C1158w.m22586h0(coordinatorLayout, C1124c.C1125a.f5730m.m22712b());
            C1158w.m22586h0(coordinatorLayout, C1124c.C1125a.f5731n.m22712b());
            View m11403Z = m11403Z(coordinatorLayout);
            if (m11403Z == null || t.getTotalScrollRange() == 0 || !(((CoordinatorLayout.C0425f) m11403Z.getLayoutParams()).m25802f() instanceof ScrollingViewBehavior)) {
                return;
            }
            m11410S(coordinatorLayout, t, m11403Z);
        }

        /* renamed from: s0 */
        private void m11392s0(CoordinatorLayout coordinatorLayout, T t, int i, int i2, boolean z) {
            View m11402a0 = m11402a0(t, i);
            if (m11402a0 != null) {
                int m11374a = ((C4737d) m11402a0.getLayoutParams()).m11374a();
                boolean z2 = false;
                if ((m11374a & 1) != 0) {
                    int m22642C = C1158w.m22642C(m11402a0);
                    if (i2 <= 0 || (m11374a & 12) == 0 ? !((m11374a & 2) == 0 || (-i) < (m11402a0.getBottom() - m22642C) - t.getTopInset()) : (-i) >= (m11402a0.getBottom() - m22642C) - t.getTopInset()) {
                        z2 = true;
                    }
                }
                if (t.m11426l()) {
                    z2 = t.m11415w(m11403Z(coordinatorLayout));
                }
                boolean m11417u = t.m11417u(z2);
                if (!z && (!m11417u || !m11395p0(coordinatorLayout, t))) {
                    return;
                }
                t.jumpDrawablesToCurrentState();
            }
        }

        @Override // com.google.android.material.appbar.AbstractC4743a
        /* renamed from: M */
        int mo11345M() {
            return mo11330E() + this.f18154k;
        }

        @Override // com.google.android.material.appbar.AbstractC4743a
        /* renamed from: W */
        public boolean mo11350H(T t) {
            if (this.f18161r == null) {
                WeakReference<View> weakReference = this.f18160q;
                if (weakReference == null) {
                    return true;
                }
                View view = weakReference.get();
                return view != null && view.isShown() && !view.canScrollVertically(-1);
            }
            throw null;
        }

        @Override // com.google.android.material.appbar.AbstractC4743a
        /* renamed from: c0 */
        public int mo11347K(T t) {
            return -t.getDownNestedScrollRange();
        }

        @Override // com.google.android.material.appbar.AbstractC4743a
        /* renamed from: d0 */
        public int mo11346L(T t) {
            return t.getTotalScrollRange();
        }

        @Override // com.google.android.material.appbar.AbstractC4743a
        /* renamed from: f0 */
        public void mo11344N(CoordinatorLayout coordinatorLayout, T t) {
            m11394q0(coordinatorLayout, t);
            if (t.m11426l()) {
                t.m11417u(t.m11415w(m11403Z(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.C4746c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: g0 */
        public boolean mo9424l(CoordinatorLayout coordinatorLayout, T t, int i) {
            boolean mo9424l = super.mo9424l(coordinatorLayout, t, i);
            int pendingAction = t.getPendingAction();
            int i2 = this.f18157n;
            if (i2 >= 0 && (pendingAction & 8) == 0) {
                View childAt = t.getChildAt(i2);
                m11342P(coordinatorLayout, t, (-childAt.getBottom()) + (this.f18158o ? C1158w.m22642C(childAt) + t.getTopInset() : Math.round(childAt.getHeight() * this.f18159p)));
            } else if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i3 = -t.getUpNestedPreScrollRange();
                    if (z) {
                        m11408U(coordinatorLayout, t, i3, 0.0f);
                    } else {
                        m11342P(coordinatorLayout, t, i3);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        m11408U(coordinatorLayout, t, 0, 0.0f);
                    } else {
                        m11342P(coordinatorLayout, t, 0);
                    }
                }
            }
            t.m11421q();
            this.f18157n = -1;
            mo11328G(C1044a.m22992b(mo11330E(), -t.getTotalScrollRange(), 0));
            m11392s0(coordinatorLayout, t, mo11330E(), 0, true);
            t.m11425m(mo11330E());
            m11393r0(coordinatorLayout, t);
            return mo9424l;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: h0 */
        public boolean mo11331m(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3, int i4) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0425f) t.getLayoutParams())).height == -2) {
                coordinatorLayout.m25850N(t, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
                return true;
            }
            return super.mo11331m(coordinatorLayout, t, i, i2, i3, i4);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: i0 */
        public void mo11132q(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int[] iArr, int i3) {
            int i4;
            int i5;
            if (i2 != 0) {
                if (i2 < 0) {
                    int i6 = -t.getTotalScrollRange();
                    i4 = i6;
                    i5 = t.getDownNestedPreScrollRange() + i6;
                } else {
                    i4 = -t.getUpNestedPreScrollRange();
                    i5 = 0;
                }
                if (i4 != i5) {
                    iArr[1] = m11343O(coordinatorLayout, t, i2, i4, i5);
                }
            }
            if (t.m11426l()) {
                t.m11417u(t.m11415w(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: j0 */
        public void mo11128t(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            if (i4 < 0) {
                iArr[1] = m11343O(coordinatorLayout, t, i4, -t.getDownNestedScrollRange(), 0);
            }
            if (i4 == 0) {
                m11393r0(coordinatorLayout, t);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: k0 */
        public void mo11123x(CoordinatorLayout coordinatorLayout, T t, Parcelable parcelable) {
            if (!(parcelable instanceof C4732e)) {
                super.mo11123x(coordinatorLayout, t, parcelable);
                this.f18157n = -1;
                return;
            }
            C4732e c4732e = (C4732e) parcelable;
            super.mo11123x(coordinatorLayout, t, c4732e.m22495n());
            this.f18157n = c4732e.f18173c;
            this.f18159p = c4732e.f18174d;
            this.f18158o = c4732e.f18175e;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: l0 */
        public Parcelable mo11121y(CoordinatorLayout coordinatorLayout, T t) {
            Parcelable mo11121y = super.mo11121y(coordinatorLayout, t);
            int mo11330E = mo11330E();
            int childCount = t.getChildCount();
            boolean z = false;
            for (int i = 0; i < childCount; i++) {
                View childAt = t.getChildAt(i);
                int bottom = childAt.getBottom() + mo11330E;
                if (childAt.getTop() + mo11330E <= 0 && bottom >= 0) {
                    C4732e c4732e = new C4732e(mo11121y);
                    c4732e.f18173c = i;
                    if (bottom == C1158w.m22642C(childAt) + t.getTopInset()) {
                        z = true;
                    }
                    c4732e.f18175e = z;
                    c4732e.f18174d = bottom / childAt.getHeight();
                    return c4732e;
                }
            }
            return mo11121y;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: m0 */
        public boolean mo11175A(CoordinatorLayout coordinatorLayout, T t, View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            boolean z = (i & 2) != 0 && (t.m11426l() || m11405X(coordinatorLayout, t, view));
            if (z && (valueAnimator = this.f18156m) != null) {
                valueAnimator.cancel();
            }
            this.f18160q = null;
            this.f18155l = i2;
            return z;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: n0 */
        public void mo11173C(CoordinatorLayout coordinatorLayout, T t, View view, int i) {
            if (this.f18155l == 0 || i == 1) {
                m11394q0(coordinatorLayout, t);
                if (t.m11426l()) {
                    t.m11417u(t.m11415w(view));
                }
            }
            this.f18160q = new WeakReference<>(view);
        }

        @Override // com.google.android.material.appbar.AbstractC4743a
        /* renamed from: o0 */
        public int mo11341Q(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3) {
            int mo11345M = mo11345M();
            int i4 = 0;
            if (i2 == 0 || mo11345M < i2 || mo11345M > i3) {
                this.f18154k = 0;
            } else {
                int m22992b = C1044a.m22992b(i, i2, i3);
                if (mo11345M != m22992b) {
                    int m11398e0 = t.m11430h() ? m11398e0(t, m22992b) : m22992b;
                    boolean mo11328G = mo11328G(m11398e0);
                    i4 = mo11345M - m22992b;
                    this.f18154k = m22992b - m11398e0;
                    if (!mo11328G && t.m11430h()) {
                        coordinatorLayout.m25830p(t);
                    }
                    t.m11425m(mo11330E());
                    m11392s0(coordinatorLayout, t, m22992b, m22992b < mo11345M ? -1 : 1, false);
                }
            }
            m11393r0(coordinatorLayout, t);
            return i4;
        }
    }

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.appbar.C4746c
        /* renamed from: E */
        public /* bridge */ /* synthetic */ int mo11330E() {
            return super.mo11330E();
        }

        @Override // com.google.android.material.appbar.C4746c
        /* renamed from: G */
        public /* bridge */ /* synthetic */ boolean mo11328G(int i) {
            return super.mo11328G(i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: g0 */
        public /* bridge */ /* synthetic */ boolean mo11388g0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            return super.mo9424l(coordinatorLayout, appBarLayout, i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: h0 */
        public /* bridge */ /* synthetic */ boolean mo11387h0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3, int i4) {
            return super.mo11331m(coordinatorLayout, appBarLayout, i, i2, i3, i4);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: i0 */
        public /* bridge */ /* synthetic */ void mo11386i0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            super.mo11132q(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: j0 */
        public /* bridge */ /* synthetic */ void mo11385j0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            super.mo11128t(coordinatorLayout, appBarLayout, view, i, i2, i3, i4, i5, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: k0 */
        public /* bridge */ /* synthetic */ void mo11384k0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo11123x(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: l0 */
        public /* bridge */ /* synthetic */ Parcelable mo11383l0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo11121y(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: m0 */
        public /* bridge */ /* synthetic */ boolean mo11382m0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
            return super.mo11175A(coordinatorLayout, appBarLayout, view, view2, i, i2);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: n0 */
        public /* bridge */ /* synthetic */ void mo11381n0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
            super.mo11173C(coordinatorLayout, appBarLayout, view, i);
        }
    }

    /* loaded from: classes.dex */
    public static class ScrollingViewBehavior extends AbstractC4745b {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2583l.f11418U5);
            m11333O(obtainStyledAttributes.getDimensionPixelSize(C2583l.f11428V5, 0));
            obtainStyledAttributes.recycle();
        }

        /* renamed from: R */
        private static int m11379R(AppBarLayout appBarLayout) {
            CoordinatorLayout.AbstractC0422c m25802f = ((CoordinatorLayout.C0425f) appBarLayout.getLayoutParams()).m25802f();
            if (m25802f instanceof BaseBehavior) {
                return ((BaseBehavior) m25802f).mo11345M();
            }
            return 0;
        }

        /* renamed from: S */
        private void m11378S(View view, View view2) {
            CoordinatorLayout.AbstractC0422c m25802f = ((CoordinatorLayout.C0425f) view2.getLayoutParams()).m25802f();
            if (m25802f instanceof BaseBehavior) {
                C1158w.m22603Y(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) m25802f).f18154k) + m11335M()) - m11339I(view2));
            }
        }

        /* renamed from: T */
        private void m11377T(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (!appBarLayout.m11426l()) {
                    return;
                }
                appBarLayout.m11417u(appBarLayout.m11415w(view));
            }
        }

        @Override // com.google.android.material.appbar.AbstractC4745b
        /* renamed from: J */
        float mo11338J(View view) {
            int i;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int m11379R = m11379R(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + m11379R > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (m11379R / i) + 1.0f;
                }
            }
            return 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.AbstractC4745b
        /* renamed from: L */
        public int mo11336L(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.mo11336L(view);
        }

        @Override // com.google.android.material.appbar.AbstractC4745b
        /* renamed from: Q */
        public AppBarLayout mo11340H(List<View> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = list.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: e */
        public boolean mo9397e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: h */
        public boolean mo9425h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m11378S(view, view2);
            m11377T(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: i */
        public void mo11376i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                C1158w.m22586h0(coordinatorLayout, C1124c.C1125a.f5730m.m22712b());
                C1158w.m22586h0(coordinatorLayout, C1124c.C1125a.f5731n.m22712b());
            }
        }

        @Override // com.google.android.material.appbar.C4746c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo9424l(CoordinatorLayout coordinatorLayout, View view, int i) {
            return super.mo9424l(coordinatorLayout, view, i);
        }

        @Override // com.google.android.material.appbar.AbstractC4745b, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: m */
        public /* bridge */ /* synthetic */ boolean mo11331m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return super.mo11331m(coordinatorLayout, view, i, i2, i3, i4);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: w */
        public boolean mo11375w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout mo11340H = mo11340H(coordinatorLayout.m25824v(view));
            if (mo11340H != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f18222d;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    mo11340H.m11420r(false, !z);
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.appbar.AppBarLayout$a */
    /* loaded from: classes.dex */
    public class C4734a implements AbstractC1152q {
        C4734a() {
            AppBarLayout.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1152q
        /* renamed from: a */
        public C1110e0 mo9903a(View view, C1110e0 c1110e0) {
            return AppBarLayout.this.m11424n(c1110e0);
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$b */
    /* loaded from: classes.dex */
    public class C4735b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ C2630h f18177a;

        C4735b(C2630h c2630h) {
            AppBarLayout.this = r1;
            this.f18177a = c2630h;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f18177a.m17593Z(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC4736c<T extends AppBarLayout> {
        /* renamed from: a */
        void mo5214a(T t, int i);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$d */
    /* loaded from: classes.dex */
    public static class C4737d extends LinearLayout.LayoutParams {

        /* renamed from: a */
        int f18179a;

        /* renamed from: b */
        Interpolator f18180b;

        public C4737d(int i, int i2) {
            super(i, i2);
            this.f18179a = 1;
        }

        public C4737d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f18179a = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2583l.f11692u);
            this.f18179a = obtainStyledAttributes.getInt(C2583l.f11703v, 0);
            int i = C2583l.f11714w;
            if (obtainStyledAttributes.hasValue(i)) {
                this.f18180b = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(i, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public C4737d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f18179a = 1;
        }

        public C4737d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f18179a = 1;
        }

        public C4737d(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f18179a = 1;
        }

        /* renamed from: a */
        public int m11374a() {
            return this.f18179a;
        }

        /* renamed from: b */
        public Interpolator m11373b() {
            return this.f18180b;
        }

        /* renamed from: c */
        boolean m11372c() {
            int i = this.f18179a;
            return (i & 1) == 1 && (i & 10) != 0;
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$e */
    /* loaded from: classes.dex */
    public interface AbstractC4738e extends AbstractC4736c<AppBarLayout> {
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10922a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AppBarLayout(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f18136a;
        this.f18138c = -1;
        this.f18139d = -1;
        this.f18140e = -1;
        this.f18142g = 0;
        Context context2 = getContext();
        setOrientation(1);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 21) {
            C4748e.m11321a(this);
            C4748e.m11319c(this, attributeSet, i, i2);
        }
        TypedArray m10214h = C4956n.m10214h(context2, attributeSet, C2583l.f11582k, i, i2, new int[0]);
        C1158w.m22566r0(this, m10214h.getDrawable(C2583l.f11593l));
        if (getBackground() instanceof ColorDrawable) {
            C2630h c2630h = new C2630h();
            c2630h.m17592a0(ColorStateList.valueOf(((ColorDrawable) getBackground()).getColor()));
            c2630h.m17603P(context2);
            C1158w.m22566r0(this, c2630h);
        }
        int i4 = C2583l.f11637p;
        if (m10214h.hasValue(i4)) {
            m11419s(m10214h.getBoolean(i4, false), false, false);
        }
        if (i3 >= 21) {
            int i5 = C2583l.f11626o;
            if (m10214h.hasValue(i5)) {
                C4748e.m11320b(this, m10214h.getDimensionPixelSize(i5, 0));
            }
        }
        if (i3 >= 26) {
            int i6 = C2583l.f11615n;
            if (m10214h.hasValue(i6)) {
                setKeyboardNavigationCluster(m10214h.getBoolean(i6, false));
            }
            int i7 = C2583l.f11604m;
            if (m10214h.hasValue(i7)) {
                setTouchscreenBlocksFocus(m10214h.getBoolean(i7, false));
            }
        }
        this.f18148m = m10214h.getBoolean(C2583l.f11648q, false);
        this.f18149n = m10214h.getResourceId(C2583l.f11659r, -1);
        setStatusBarForeground(m10214h.getDrawable(C2583l.f11670s));
        m10214h.recycle();
        C1158w.m22643B0(this, new C4734a());
    }

    /* renamed from: c */
    private void m11436c() {
        WeakReference<View> weakReference = this.f18150o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f18150o = null;
    }

    /* renamed from: d */
    private View m11435d(View view) {
        int i;
        if (this.f18150o == null && (i = this.f18149n) != -1) {
            View findViewById = view != null ? view.findViewById(i) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.f18149n);
            }
            if (findViewById != null) {
                this.f18150o = new WeakReference<>(findViewById);
            }
        }
        WeakReference<View> weakReference = this.f18150o;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: i */
    private boolean m11429i() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((C4737d) getChildAt(i).getLayoutParams()).m11372c()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    private void m11427k() {
        this.f18138c = -1;
        this.f18139d = -1;
        this.f18140e = -1;
    }

    /* renamed from: s */
    private void m11419s(boolean z, boolean z2, boolean z3) {
        int i = 0;
        int i2 = (z ? 1 : 2) | (z2 ? 4 : 0);
        if (z3) {
            i = 8;
        }
        this.f18142g = i2 | i;
        requestLayout();
    }

    /* renamed from: t */
    private boolean m11418t(boolean z) {
        if (this.f18146k != z) {
            this.f18146k = z;
            refreshDrawableState();
            return true;
        }
        return false;
    }

    /* renamed from: v */
    private boolean m11416v() {
        return this.f18153r != null && getTopInset() > 0;
    }

    /* renamed from: x */
    private boolean m11414x() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            return childAt.getVisibility() != 8 && !C1158w.m22553y(childAt);
        }
        return false;
    }

    /* renamed from: y */
    private void m11413y(C2630h c2630h, boolean z) {
        float dimension = getResources().getDimension(C2575d.f10991a);
        float f = z ? 0.0f : dimension;
        if (!z) {
            dimension = 0.0f;
        }
        ValueAnimator valueAnimator = this.f18151p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, dimension);
        this.f18151p = ofFloat;
        ofFloat.setDuration(getResources().getInteger(C2578g.f11105a));
        this.f18151p.setInterpolator(C2584a.f11758a);
        this.f18151p.addUpdateListener(new C4735b(c2630h));
        this.f18151p.start();
    }

    /* renamed from: z */
    private void m11412z() {
        setWillNotDraw(!m11416v());
    }

    /* renamed from: a */
    public void m11438a(AbstractC4736c abstractC4736c) {
        if (this.f18144i == null) {
            this.f18144i = new ArrayList();
        }
        if (abstractC4736c == null || this.f18144i.contains(abstractC4736c)) {
            return;
        }
        this.f18144i.add(abstractC4736c);
    }

    /* renamed from: b */
    public void m11437b(AbstractC4738e abstractC4738e) {
        m11438a(abstractC4738e);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4737d;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (m11416v()) {
            int save = canvas.save();
            canvas.translate(0.0f, -this.f18137b);
            this.f18153r.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f18153r;
        if (drawable == null || !drawable.isStateful() || !drawable.setState(drawableState)) {
            return;
        }
        invalidateDrawable(drawable);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: e */
    public C4737d mo27662generateDefaultLayoutParams() {
        return new C4737d(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: f */
    public C4737d mo27663generateLayoutParams(AttributeSet attributeSet) {
        return new C4737d(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: g */
    public C4737d mo27664generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (Build.VERSION.SDK_INT < 19 || !(layoutParams instanceof LinearLayout.LayoutParams)) ? layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4737d((ViewGroup.MarginLayoutParams) layoutParams) : new C4737d(layoutParams) : new C4737d((LinearLayout.LayoutParams) layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0421b
    /* renamed from: getBehavior */
    public CoordinatorLayout.AbstractC0422c<AppBarLayout> mo27667getBehavior() {
        return new Behavior();
    }

    int getDownNestedPreScrollRange() {
        int i;
        int m22642C;
        int i2 = this.f18139d;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            C4737d c4737d = (C4737d) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = c4737d.f18179a;
            if ((i4 & 5) == 5) {
                int i5 = ((LinearLayout.LayoutParams) c4737d).topMargin + ((LinearLayout.LayoutParams) c4737d).bottomMargin;
                if ((i4 & 8) != 0) {
                    m22642C = C1158w.m22642C(childAt);
                } else if ((i4 & 2) != 0) {
                    m22642C = measuredHeight - C1158w.m22642C(childAt);
                } else {
                    i = i5 + measuredHeight;
                    if (childCount == 0 && C1158w.m22553y(childAt)) {
                        i = Math.min(i, measuredHeight - getTopInset());
                    }
                    i3 += i;
                }
                i = i5 + m22642C;
                if (childCount == 0) {
                    i = Math.min(i, measuredHeight - getTopInset());
                }
                i3 += i;
            } else if (i3 > 0) {
                break;
            }
        }
        int max = Math.max(0, i3);
        this.f18139d = max;
        return max;
    }

    int getDownNestedScrollRange() {
        int i = this.f18140e;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            C4737d c4737d = (C4737d) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) c4737d).topMargin + ((LinearLayout.LayoutParams) c4737d).bottomMargin;
            int i4 = c4737d.f18179a;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight;
            if ((i4 & 2) != 0) {
                i3 -= C1158w.m22642C(childAt);
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f18140e = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f18149n;
    }

    /* renamed from: getMinimumHeightForVisibleOverlappingContent */
    public final int m11431xbdc95208() {
        int topInset = getTopInset();
        int m22642C = C1158w.m22642C(this);
        if (m22642C == 0) {
            int childCount = getChildCount();
            m22642C = childCount >= 1 ? C1158w.m22642C(getChildAt(childCount - 1)) : 0;
            if (m22642C == 0) {
                return getHeight() / 3;
            }
        }
        return (m22642C * 2) + topInset;
    }

    int getPendingAction() {
        return this.f18142g;
    }

    public Drawable getStatusBarForeground() {
        return this.f18153r;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
        C1110e0 c1110e0 = this.f18143h;
        if (c1110e0 != null) {
            return c1110e0.m22834h();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.f18138c;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            C4737d c4737d = (C4737d) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = c4737d.f18179a;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight + ((LinearLayout.LayoutParams) c4737d).topMargin + ((LinearLayout.LayoutParams) c4737d).bottomMargin;
            if (i2 == 0 && C1158w.m22553y(childAt)) {
                i3 -= getTopInset();
            }
            if ((i4 & 2) != 0) {
                i3 -= C1158w.m22642C(childAt);
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f18138c = max;
        return max;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    /* renamed from: h */
    boolean m11430h() {
        return this.f18141f;
    }

    /* renamed from: j */
    boolean m11428j() {
        return getTotalScrollRange() != 0;
    }

    /* renamed from: l */
    public boolean m11426l() {
        return this.f18148m;
    }

    /* renamed from: m */
    void m11425m(int i) {
        this.f18137b = i;
        if (!willNotDraw()) {
            C1158w.m22594d0(this);
        }
        List<AbstractC4736c> list = this.f18144i;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC4736c abstractC4736c = this.f18144i.get(i2);
                if (abstractC4736c != null) {
                    abstractC4736c.mo5214a(this, i);
                }
            }
        }
    }

    /* renamed from: n */
    C1110e0 m11424n(C1110e0 c1110e0) {
        C1110e0 c1110e02 = C1158w.m22553y(this) ? c1110e0 : null;
        if (!C1084c.m22901a(this.f18143h, c1110e02)) {
            this.f18143h = c1110e02;
            m11412z();
            requestLayout();
        }
        return c1110e0;
    }

    /* renamed from: o */
    public void m11423o(AbstractC4736c abstractC4736c) {
        List<AbstractC4736c> list = this.f18144i;
        if (list == null || abstractC4736c == null) {
            return;
        }
        list.remove(abstractC4736c);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2634i.m17547e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        if (this.f18152q == null) {
            this.f18152q = new int[4];
        }
        int[] iArr = this.f18152q;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.f18146k;
        int i2 = C2573b.f10914S;
        if (!z) {
            i2 = -i2;
        }
        iArr[0] = i2;
        iArr[1] = (!z || !this.f18147l) ? -C2573b.f10915T : C2573b.f10915T;
        int i3 = C2573b.f10912Q;
        if (!z) {
            i3 = -i3;
        }
        iArr[2] = i3;
        iArr[3] = (!z || !this.f18147l) ? -C2573b.f10911P : C2573b.f10911P;
        return LinearLayout.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m11436c();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (C1158w.m22553y(this) && m11414x()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                C1158w.m22603Y(getChildAt(childCount), topInset);
            }
        }
        m11427k();
        this.f18141f = false;
        int childCount2 = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount2) {
                break;
            } else if (((C4737d) getChildAt(i5).getLayoutParams()).m11373b() != null) {
                this.f18141f = true;
                break;
            } else {
                i5++;
            }
        }
        Drawable drawable = this.f18153r;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f18145j) {
            if (!this.f18148m && !m11429i()) {
                z2 = false;
            }
            m11418t(z2);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824 && C1158w.m22553y(this) && m11414x()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = C1044a.m22992b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i2));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        m11427k();
    }

    /* renamed from: p */
    public void m11422p(AbstractC4738e abstractC4738e) {
        m11423o(abstractC4738e);
    }

    /* renamed from: q */
    void m11421q() {
        this.f18142g = 0;
    }

    /* renamed from: r */
    public void m11420r(boolean z, boolean z2) {
        m11419s(z, z2, true);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C2634i.m17548d(this, f);
    }

    public void setExpanded(boolean z) {
        m11420r(z, C1158w.m22610S(this));
    }

    public void setLiftOnScroll(boolean z) {
        this.f18148m = z;
    }

    public void setLiftOnScrollTargetViewId(int i) {
        this.f18149n = i;
        m11436c();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i == 1) {
            super.setOrientation(i);
            return;
        }
        throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f18153r;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f18153r = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f18153r.setState(getDrawableState());
                }
                C0485a.m25577m(this.f18153r, C1158w.m22644B(this));
                this.f18153r.setVisible(getVisibility() == 0, false);
                this.f18153r.setCallback(this);
            }
            m11412z();
            C1158w.m22594d0(this);
        }
    }

    public void setStatusBarForegroundColor(int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(int i) {
        setStatusBarForeground(C0881a.m23785d(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            C4748e.m11320b(this, f);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f18153r;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    /* renamed from: u */
    boolean m11417u(boolean z) {
        if (this.f18147l != z) {
            this.f18147l = z;
            refreshDrawableState();
            if (!this.f18148m || !(getBackground() instanceof C2630h)) {
                return true;
            }
            m11413y((C2630h) getBackground(), z);
            return true;
        }
        return false;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f18153r;
    }

    /* renamed from: w */
    boolean m11415w(View view) {
        View m11435d = m11435d(view);
        if (m11435d != null) {
            view = m11435d;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }
}
