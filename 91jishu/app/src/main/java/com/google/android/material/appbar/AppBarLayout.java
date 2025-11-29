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
import com.google.android.material.internal.C4883n;
import com.google.android.material.theme.p325a.C5035a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p032f.C1036a;
import p006b.p028g.p037k.C1076c;
import p006b.p028g.p038l.AbstractC1138k;
import p006b.p028g.p038l.AbstractC1144q;
import p006b.p028g.p038l.C1102e0;
import p006b.p028g.p038l.C1150w;
import p006b.p028g.p038l.p039f0.AbstractC1125f;
import p006b.p028g.p038l.p039f0.C1116c;
import p006b.p042i.p043a.AbstractC1171a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2554g;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p168m.C2560a;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2610i;

/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.AbstractC0421b {

    /* renamed from: a */
    private static final int f17963a = C2558k.f11160h;

    /* renamed from: b */
    private int f17964b;

    /* renamed from: c */
    private int f17965c;

    /* renamed from: d */
    private int f17966d;

    /* renamed from: e */
    private int f17967e;

    /* renamed from: f */
    private boolean f17968f;

    /* renamed from: g */
    private int f17969g;

    /* renamed from: h */
    private C1102e0 f17970h;

    /* renamed from: i */
    private List<AbstractC4663c> f17971i;

    /* renamed from: j */
    private boolean f17972j;

    /* renamed from: k */
    private boolean f17973k;

    /* renamed from: l */
    private boolean f17974l;

    /* renamed from: m */
    private boolean f17975m;

    /* renamed from: n */
    private int f17976n;

    /* renamed from: o */
    private WeakReference<View> f17977o;

    /* renamed from: p */
    private ValueAnimator f17978p;

    /* renamed from: q */
    private int[] f17979q;

    /* renamed from: r */
    private Drawable f17980r;

    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends AppBarLayout> extends AbstractC4670a<T> {

        /* renamed from: k */
        private int f17981k;

        /* renamed from: l */
        private int f17982l;

        /* renamed from: m */
        private ValueAnimator f17983m;

        /* renamed from: n */
        private int f17984n = -1;

        /* renamed from: o */
        private boolean f17985o;

        /* renamed from: p */
        private float f17986p;

        /* renamed from: q */
        private WeakReference<View> f17987q;

        /* renamed from: r */
        private AbstractC4658d f17988r;

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        /* loaded from: classes.dex */
        public class C4655a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            final /* synthetic */ CoordinatorLayout f17989a;

            /* renamed from: b */
            final /* synthetic */ AppBarLayout f17990b;

            C4655a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                BaseBehavior.this = r1;
                this.f17989a = coordinatorLayout;
                this.f17990b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.m10432P(this.f17989a, this.f17990b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$b */
        /* loaded from: classes.dex */
        public class C4656b implements AbstractC1125f {

            /* renamed from: a */
            final /* synthetic */ CoordinatorLayout f17992a;

            /* renamed from: b */
            final /* synthetic */ AppBarLayout f17993b;

            /* renamed from: c */
            final /* synthetic */ View f17994c;

            /* renamed from: d */
            final /* synthetic */ int f17995d;

            C4656b(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
                BaseBehavior.this = r1;
                this.f17992a = coordinatorLayout;
                this.f17993b = appBarLayout;
                this.f17994c = view;
                this.f17995d = i;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p006b.p028g.p038l.p039f0.AbstractC1125f
            /* renamed from: a */
            public boolean mo10200a(View view, AbstractC1125f.AbstractC1126a abstractC1126a) {
                BaseBehavior.this.mo10222q(this.f17992a, this.f17993b, this.f17994c, 0, this.f17995d, new int[]{0, 0}, 1);
                return true;
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$c */
        /* loaded from: classes.dex */
        public class C4657c implements AbstractC1125f {

            /* renamed from: a */
            final /* synthetic */ AppBarLayout f17997a;

            /* renamed from: b */
            final /* synthetic */ boolean f17998b;

            C4657c(AppBarLayout appBarLayout, boolean z) {
                BaseBehavior.this = r1;
                this.f17997a = appBarLayout;
                this.f17998b = z;
            }

            @Override // p006b.p028g.p038l.p039f0.AbstractC1125f
            /* renamed from: a */
            public boolean mo10200a(View view, AbstractC1125f.AbstractC1126a abstractC1126a) {
                this.f17997a.setExpanded(this.f17998b);
                return true;
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$d */
        /* loaded from: classes.dex */
        public static abstract class AbstractC4658d<T extends AppBarLayout> {
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$e */
        /* loaded from: classes.dex */
        public static class C4659e extends AbstractC1171a {
            public static final Parcelable.Creator<C4659e> CREATOR = new C4660a();

            /* renamed from: c */
            int f18000c;

            /* renamed from: d */
            float f18001d;

            /* renamed from: e */
            boolean f18002e;

            /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$e$a */
            /* loaded from: classes.dex */
            static class C4660a implements Parcelable.ClassLoaderCreator<C4659e> {
                C4660a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a */
                public C4659e createFromParcel(Parcel parcel) {
                    return new C4659e(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b */
                public C4659e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new C4659e(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c */
                public C4659e[] newArray(int i) {
                    return new C4659e[i];
                }
            }

            public C4659e(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f18000c = parcel.readInt();
                this.f18001d = parcel.readFloat();
                this.f18002e = parcel.readByte() != 0;
            }

            public C4659e(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // p006b.p042i.p043a.AbstractC1171a, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.f18000c);
                parcel.writeFloat(this.f18001d);
                parcel.writeByte(this.f18002e ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: S */
        private void m10500S(CoordinatorLayout coordinatorLayout, T t, View view) {
            if (mo10435M() != (-t.getTotalScrollRange()) && view.canScrollVertically(1)) {
                m10499T(coordinatorLayout, t, C1116c.C1117a.f5745m, false);
            }
            if (mo10435M() != 0) {
                if (!view.canScrollVertically(-1)) {
                    m10499T(coordinatorLayout, t, C1116c.C1117a.f5746n, true);
                    return;
                }
                int i = -t.getDownNestedPreScrollRange();
                if (i == 0) {
                    return;
                }
                C1150w.m21537j0(coordinatorLayout, C1116c.C1117a.f5746n, null, new C4656b(coordinatorLayout, t, view, i));
            }
        }

        /* renamed from: T */
        private void m10499T(CoordinatorLayout coordinatorLayout, T t, C1116c.C1117a c1117a, boolean z) {
            C1150w.m21537j0(coordinatorLayout, c1117a, null, new C4657c(t, z));
        }

        /* renamed from: U */
        private void m10498U(CoordinatorLayout coordinatorLayout, T t, int i, float f) {
            int abs = Math.abs(mo10435M() - i);
            float abs2 = Math.abs(f);
            m10497V(coordinatorLayout, t, i, abs2 > 0.0f ? Math.round((abs / abs2) * 1000.0f) * 3 : (int) (((abs / t.getHeight()) + 1.0f) * 150.0f));
        }

        /* renamed from: V */
        private void m10497V(CoordinatorLayout coordinatorLayout, T t, int i, int i2) {
            int mo10435M = mo10435M();
            if (mo10435M == i) {
                ValueAnimator valueAnimator = this.f17983m;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f17983m.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f17983m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f17983m = valueAnimator3;
                valueAnimator3.setInterpolator(C2560a.f11734e);
                this.f17983m.addUpdateListener(new C4655a(coordinatorLayout, t));
            } else {
                valueAnimator2.cancel();
            }
            this.f17983m.setDuration(Math.min(i2, 600));
            this.f17983m.setIntValues(mo10435M, i);
            this.f17983m.start();
        }

        /* renamed from: X */
        private boolean m10495X(CoordinatorLayout coordinatorLayout, T t, View view) {
            return t.m10518j() && coordinatorLayout.getHeight() - view.getHeight() <= t.getHeight();
        }

        /* renamed from: Y */
        private static boolean m10494Y(int i, int i2) {
            return (i & i2) == i2;
        }

        /* renamed from: Z */
        private View m10493Z(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof AbstractC1138k) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* renamed from: a0 */
        private static View m10492a0(AppBarLayout appBarLayout, int i) {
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
        private int m10491b0(T t, int i) {
            int childCount = t.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t.getChildAt(i2);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C4664d c4664d = (C4664d) childAt.getLayoutParams();
                if (m10494Y(c4664d.m10464a(), 32)) {
                    top -= ((LinearLayout.LayoutParams) c4664d).topMargin;
                    bottom += ((LinearLayout.LayoutParams) c4664d).bottomMargin;
                }
                int i3 = -i;
                if (top <= i3 && bottom >= i3) {
                    return i2;
                }
            }
            return -1;
        }

        /* renamed from: e0 */
        private int m10488e0(T t, int i) {
            int abs = Math.abs(i);
            int childCount = t.getChildCount();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                }
                View childAt = t.getChildAt(i3);
                C4664d c4664d = (C4664d) childAt.getLayoutParams();
                Interpolator m10463b = c4664d.m10463b();
                if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                    i3++;
                } else if (m10463b != null) {
                    int m10464a = c4664d.m10464a();
                    if ((m10464a & 1) != 0) {
                        i2 = 0 + childAt.getHeight() + ((LinearLayout.LayoutParams) c4664d).topMargin + ((LinearLayout.LayoutParams) c4664d).bottomMargin;
                        if ((m10464a & 2) != 0) {
                            i2 -= C1150w.m21597C(childAt);
                        }
                    }
                    if (C1150w.m21508y(childAt)) {
                        i2 -= t.getTopInset();
                    }
                    if (i2 > 0) {
                        float f = i2;
                        return Integer.signum(i) * (childAt.getTop() + Math.round(f * m10463b.getInterpolation((abs - childAt.getTop()) / f)));
                    }
                }
            }
            return i;
        }

        /* renamed from: p0 */
        private boolean m10485p0(CoordinatorLayout coordinatorLayout, T t) {
            List<View> m24788w = coordinatorLayout.m24788w(t);
            int size = m24788w.size();
            for (int i = 0; i < size; i++) {
                CoordinatorLayout.AbstractC0422c m24767f = ((CoordinatorLayout.C0425f) m24788w.get(i).getLayoutParams()).m24767f();
                if (m24767f instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) m24767f).m10427K() != 0;
                }
            }
            return false;
        }

        /* renamed from: q0 */
        private void m10484q0(CoordinatorLayout coordinatorLayout, T t) {
            int mo10435M = mo10435M();
            int m10491b0 = m10491b0(t, mo10435M);
            if (m10491b0 >= 0) {
                View childAt = t.getChildAt(m10491b0);
                C4664d c4664d = (C4664d) childAt.getLayoutParams();
                int m10464a = c4664d.m10464a();
                if ((m10464a & 17) != 17) {
                    return;
                }
                int i = -childAt.getTop();
                int i2 = -childAt.getBottom();
                if (m10491b0 == t.getChildCount() - 1) {
                    i2 += t.getTopInset();
                }
                if (m10494Y(m10464a, 2)) {
                    i2 += C1150w.m21597C(childAt);
                } else if (m10494Y(m10464a, 5)) {
                    int m21597C = C1150w.m21597C(childAt) + i2;
                    if (mo10435M < m21597C) {
                        i = m21597C;
                    } else {
                        i2 = m21597C;
                    }
                }
                if (m10494Y(m10464a, 32)) {
                    i += ((LinearLayout.LayoutParams) c4664d).topMargin;
                    i2 -= ((LinearLayout.LayoutParams) c4664d).bottomMargin;
                }
                if (mo10435M < (i2 + i) / 2) {
                    i = i2;
                }
                m10498U(coordinatorLayout, t, C1036a.m21947b(i, -t.getTotalScrollRange(), 0), 0.0f);
            }
        }

        /* renamed from: r0 */
        private void m10483r0(CoordinatorLayout coordinatorLayout, T t) {
            C1150w.m21541h0(coordinatorLayout, C1116c.C1117a.f5745m.m21667b());
            C1150w.m21541h0(coordinatorLayout, C1116c.C1117a.f5746n.m21667b());
            View m10493Z = m10493Z(coordinatorLayout);
            if (m10493Z == null || t.getTotalScrollRange() == 0 || !(((CoordinatorLayout.C0425f) m10493Z.getLayoutParams()).m24767f() instanceof ScrollingViewBehavior)) {
                return;
            }
            m10500S(coordinatorLayout, t, m10493Z);
        }

        /* renamed from: s0 */
        private void m10482s0(CoordinatorLayout coordinatorLayout, T t, int i, int i2, boolean z) {
            View m10492a0 = m10492a0(t, i);
            if (m10492a0 != null) {
                int m10464a = ((C4664d) m10492a0.getLayoutParams()).m10464a();
                boolean z2 = false;
                if ((m10464a & 1) != 0) {
                    int m21597C = C1150w.m21597C(m10492a0);
                    if (i2 <= 0 || (m10464a & 12) == 0 ? !((m10464a & 2) == 0 || (-i) < (m10492a0.getBottom() - m21597C) - t.getTopInset()) : (-i) >= (m10492a0.getBottom() - m21597C) - t.getTopInset()) {
                        z2 = true;
                    }
                }
                if (t.m10516l()) {
                    z2 = t.m10505w(m10493Z(coordinatorLayout));
                }
                boolean m10507u = t.m10507u(z2);
                if (!z && (!m10507u || !m10485p0(coordinatorLayout, t))) {
                    return;
                }
                t.jumpDrawablesToCurrentState();
            }
        }

        @Override // com.google.android.material.appbar.AbstractC4670a
        /* renamed from: M */
        int mo10435M() {
            return mo10420E() + this.f17981k;
        }

        @Override // com.google.android.material.appbar.AbstractC4670a
        /* renamed from: W */
        public boolean mo10440H(T t) {
            if (this.f17988r == null) {
                WeakReference<View> weakReference = this.f17987q;
                if (weakReference == null) {
                    return true;
                }
                View view = weakReference.get();
                return view != null && view.isShown() && !view.canScrollVertically(-1);
            }
            throw null;
        }

        @Override // com.google.android.material.appbar.AbstractC4670a
        /* renamed from: c0 */
        public int mo10437K(T t) {
            return -t.getDownNestedScrollRange();
        }

        @Override // com.google.android.material.appbar.AbstractC4670a
        /* renamed from: d0 */
        public int mo10436L(T t) {
            return t.getTotalScrollRange();
        }

        @Override // com.google.android.material.appbar.AbstractC4670a
        /* renamed from: f0 */
        public void mo10434N(CoordinatorLayout coordinatorLayout, T t) {
            m10484q0(coordinatorLayout, t);
            if (t.m10516l()) {
                t.m10507u(t.m10505w(m10493Z(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.C4673c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: g0 */
        public boolean mo8514l(CoordinatorLayout coordinatorLayout, T t, int i) {
            boolean mo8514l = super.mo8514l(coordinatorLayout, t, i);
            int pendingAction = t.getPendingAction();
            int i2 = this.f17984n;
            if (i2 >= 0 && (pendingAction & 8) == 0) {
                View childAt = t.getChildAt(i2);
                m10432P(coordinatorLayout, t, (-childAt.getBottom()) + (this.f17985o ? C1150w.m21597C(childAt) + t.getTopInset() : Math.round(childAt.getHeight() * this.f17986p)));
            } else if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i3 = -t.getUpNestedPreScrollRange();
                    if (z) {
                        m10498U(coordinatorLayout, t, i3, 0.0f);
                    } else {
                        m10432P(coordinatorLayout, t, i3);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        m10498U(coordinatorLayout, t, 0, 0.0f);
                    } else {
                        m10432P(coordinatorLayout, t, 0);
                    }
                }
            }
            t.m10511q();
            this.f17984n = -1;
            mo10418G(C1036a.m21947b(mo10420E(), -t.getTotalScrollRange(), 0));
            m10482s0(coordinatorLayout, t, mo10420E(), 0, true);
            t.m10515m(mo10420E());
            m10483r0(coordinatorLayout, t);
            return mo8514l;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: h0 */
        public boolean mo10421m(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3, int i4) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0425f) t.getLayoutParams())).height == -2) {
                coordinatorLayout.m24815N(t, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
                return true;
            }
            return super.mo10421m(coordinatorLayout, t, i, i2, i3, i4);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: i0 */
        public void mo10222q(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int[] iArr, int i3) {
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
                    iArr[1] = m10433O(coordinatorLayout, t, i2, i4, i5);
                }
            }
            if (t.m10516l()) {
                t.m10507u(t.m10505w(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: j0 */
        public void mo10218t(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            if (i4 < 0) {
                iArr[1] = m10433O(coordinatorLayout, t, i4, -t.getDownNestedScrollRange(), 0);
            }
            if (i4 == 0) {
                m10483r0(coordinatorLayout, t);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: k0 */
        public void mo10213x(CoordinatorLayout coordinatorLayout, T t, Parcelable parcelable) {
            if (!(parcelable instanceof C4659e)) {
                super.mo10213x(coordinatorLayout, t, parcelable);
                this.f17984n = -1;
                return;
            }
            C4659e c4659e = (C4659e) parcelable;
            super.mo10213x(coordinatorLayout, t, c4659e.m21450l());
            this.f17984n = c4659e.f18000c;
            this.f17986p = c4659e.f18001d;
            this.f17985o = c4659e.f18002e;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: l0 */
        public Parcelable mo10211y(CoordinatorLayout coordinatorLayout, T t) {
            Parcelable mo10211y = super.mo10211y(coordinatorLayout, t);
            int mo10420E = mo10420E();
            int childCount = t.getChildCount();
            boolean z = false;
            for (int i = 0; i < childCount; i++) {
                View childAt = t.getChildAt(i);
                int bottom = childAt.getBottom() + mo10420E;
                if (childAt.getTop() + mo10420E <= 0 && bottom >= 0) {
                    C4659e c4659e = new C4659e(mo10211y);
                    c4659e.f18000c = i;
                    if (bottom == C1150w.m21597C(childAt) + t.getTopInset()) {
                        z = true;
                    }
                    c4659e.f18002e = z;
                    c4659e.f18001d = bottom / childAt.getHeight();
                    return c4659e;
                }
            }
            return mo10211y;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: m0 */
        public boolean mo10265A(CoordinatorLayout coordinatorLayout, T t, View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            boolean z = (i & 2) != 0 && (t.m10516l() || m10495X(coordinatorLayout, t, view));
            if (z && (valueAnimator = this.f17983m) != null) {
                valueAnimator.cancel();
            }
            this.f17987q = null;
            this.f17982l = i2;
            return z;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: n0 */
        public void mo10263C(CoordinatorLayout coordinatorLayout, T t, View view, int i) {
            if (this.f17982l == 0 || i == 1) {
                m10484q0(coordinatorLayout, t);
                if (t.m10516l()) {
                    t.m10507u(t.m10505w(view));
                }
            }
            this.f17987q = new WeakReference<>(view);
        }

        @Override // com.google.android.material.appbar.AbstractC4670a
        /* renamed from: o0 */
        public int mo10431Q(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3) {
            int mo10435M = mo10435M();
            int i4 = 0;
            if (i2 == 0 || mo10435M < i2 || mo10435M > i3) {
                this.f17981k = 0;
            } else {
                int m21947b = C1036a.m21947b(i, i2, i3);
                if (mo10435M != m21947b) {
                    int m10488e0 = t.m10520h() ? m10488e0(t, m21947b) : m21947b;
                    boolean mo10418G = mo10418G(m10488e0);
                    i4 = mo10435M - m21947b;
                    this.f17981k = m21947b - m10488e0;
                    if (!mo10418G && t.m10520h()) {
                        coordinatorLayout.m24795p(t);
                    }
                    t.m10515m(mo10420E());
                    m10482s0(coordinatorLayout, t, m21947b, m21947b < mo10435M ? -1 : 1, false);
                }
            }
            m10483r0(coordinatorLayout, t);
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

        @Override // com.google.android.material.appbar.C4673c
        /* renamed from: E */
        public /* bridge */ /* synthetic */ int mo10420E() {
            return super.mo10420E();
        }

        @Override // com.google.android.material.appbar.C4673c
        /* renamed from: G */
        public /* bridge */ /* synthetic */ boolean mo10418G(int i) {
            return super.mo10418G(i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: g0 */
        public /* bridge */ /* synthetic */ boolean mo10478g0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            return super.mo8514l(coordinatorLayout, appBarLayout, i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: h0 */
        public /* bridge */ /* synthetic */ boolean mo10477h0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3, int i4) {
            return super.mo10421m(coordinatorLayout, appBarLayout, i, i2, i3, i4);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: i0 */
        public /* bridge */ /* synthetic */ void mo10476i0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            super.mo10222q(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: j0 */
        public /* bridge */ /* synthetic */ void mo10475j0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            super.mo10218t(coordinatorLayout, appBarLayout, view, i, i2, i3, i4, i5, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: k0 */
        public /* bridge */ /* synthetic */ void mo10474k0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo10213x(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: l0 */
        public /* bridge */ /* synthetic */ Parcelable mo10473l0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo10211y(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: m0 */
        public /* bridge */ /* synthetic */ boolean mo10472m0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
            return super.mo10265A(coordinatorLayout, appBarLayout, view, view2, i, i2);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: n0 */
        public /* bridge */ /* synthetic */ void mo10471n0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
            super.mo10263C(coordinatorLayout, appBarLayout, view, i);
        }
    }

    /* loaded from: classes.dex */
    public static class ScrollingViewBehavior extends AbstractC4672b {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2559l.f11390U5);
            m10423O(obtainStyledAttributes.getDimensionPixelSize(C2559l.f11400V5, 0));
            obtainStyledAttributes.recycle();
        }

        /* renamed from: R */
        private static int m10469R(AppBarLayout appBarLayout) {
            CoordinatorLayout.AbstractC0422c m24767f = ((CoordinatorLayout.C0425f) appBarLayout.getLayoutParams()).m24767f();
            if (m24767f instanceof BaseBehavior) {
                return ((BaseBehavior) m24767f).mo10435M();
            }
            return 0;
        }

        /* renamed from: S */
        private void m10468S(View view, View view2) {
            CoordinatorLayout.AbstractC0422c m24767f = ((CoordinatorLayout.C0425f) view2.getLayoutParams()).m24767f();
            if (m24767f instanceof BaseBehavior) {
                C1150w.m21558Y(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) m24767f).f17981k) + m10425M()) - m10429I(view2));
            }
        }

        /* renamed from: T */
        private void m10467T(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (!appBarLayout.m10516l()) {
                    return;
                }
                appBarLayout.m10507u(appBarLayout.m10505w(view));
            }
        }

        @Override // com.google.android.material.appbar.AbstractC4672b
        /* renamed from: J */
        float mo10428J(View view) {
            int i;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int m10469R = m10469R(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + m10469R > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (m10469R / i) + 1.0f;
                }
            }
            return 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.AbstractC4672b
        /* renamed from: L */
        public int mo10426L(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.mo10426L(view);
        }

        @Override // com.google.android.material.appbar.AbstractC4672b
        /* renamed from: Q */
        public AppBarLayout mo10430H(List<View> list) {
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
        public boolean mo8487e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: h */
        public boolean mo8515h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m10468S(view, view2);
            m10467T(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: i */
        public void mo10466i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                C1150w.m21541h0(coordinatorLayout, C1116c.C1117a.f5745m.m21667b());
                C1150w.m21541h0(coordinatorLayout, C1116c.C1117a.f5746n.m21667b());
            }
        }

        @Override // com.google.android.material.appbar.C4673c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo8514l(CoordinatorLayout coordinatorLayout, View view, int i) {
            return super.mo8514l(coordinatorLayout, view, i);
        }

        @Override // com.google.android.material.appbar.AbstractC4672b, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: m */
        public /* bridge */ /* synthetic */ boolean mo10421m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return super.mo10421m(coordinatorLayout, view, i, i2, i3, i4);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: w */
        public boolean mo10465w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout mo10430H = mo10430H(coordinatorLayout.m24789v(view));
            if (mo10430H != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f18049d;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    mo10430H.m10510r(false, !z);
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.appbar.AppBarLayout$a */
    /* loaded from: classes.dex */
    public class C4661a implements AbstractC1144q {
        C4661a() {
            AppBarLayout.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1144q
        /* renamed from: a */
        public C1102e0 mo8993a(View view, C1102e0 c1102e0) {
            return AppBarLayout.this.m10514n(c1102e0);
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$b */
    /* loaded from: classes.dex */
    public class C4662b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ C2606h f18004a;

        C4662b(C2606h c2606h) {
            AppBarLayout.this = r1;
            this.f18004a = c2606h;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f18004a.m16586Z(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC4663c<T extends AppBarLayout> {
        /* renamed from: a */
        void mo5087a(T t, int i);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$d */
    /* loaded from: classes.dex */
    public static class C4664d extends LinearLayout.LayoutParams {

        /* renamed from: a */
        int f18006a;

        /* renamed from: b */
        Interpolator f18007b;

        public C4664d(int i, int i2) {
            super(i, i2);
            this.f18006a = 1;
        }

        public C4664d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f18006a = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2559l.f11664u);
            this.f18006a = obtainStyledAttributes.getInt(C2559l.f11675v, 0);
            int i = C2559l.f11686w;
            if (obtainStyledAttributes.hasValue(i)) {
                this.f18007b = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(i, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public C4664d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f18006a = 1;
        }

        public C4664d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f18006a = 1;
        }

        public C4664d(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f18006a = 1;
        }

        /* renamed from: a */
        public int m10464a() {
            return this.f18006a;
        }

        /* renamed from: b */
        public Interpolator m10463b() {
            return this.f18007b;
        }

        /* renamed from: c */
        boolean m10462c() {
            int i = this.f18006a;
            return (i & 1) == 1 && (i & 10) != 0;
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$e */
    /* loaded from: classes.dex */
    public interface AbstractC4665e extends AbstractC4663c<AppBarLayout> {
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10894a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AppBarLayout(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f17963a;
        this.f17965c = -1;
        this.f17966d = -1;
        this.f17967e = -1;
        this.f17969g = 0;
        Context context2 = getContext();
        setOrientation(1);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 21) {
            C4675e.m10411a(this);
            C4675e.m10409c(this, attributeSet, i, i2);
        }
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, C2559l.f11554k, i, i2, new int[0]);
        C1150w.m21521r0(this, m9304h.getDrawable(C2559l.f11565l));
        if (getBackground() instanceof ColorDrawable) {
            C2606h c2606h = new C2606h();
            c2606h.m16585a0(ColorStateList.valueOf(((ColorDrawable) getBackground()).getColor()));
            c2606h.m16596P(context2);
            C1150w.m21521r0(this, c2606h);
        }
        int i4 = C2559l.f11609p;
        if (m9304h.hasValue(i4)) {
            m10509s(m9304h.getBoolean(i4, false), false, false);
        }
        if (i3 >= 21) {
            int i5 = C2559l.f11598o;
            if (m9304h.hasValue(i5)) {
                C4675e.m10410b(this, m9304h.getDimensionPixelSize(i5, 0));
            }
        }
        if (i3 >= 26) {
            int i6 = C2559l.f11587n;
            if (m9304h.hasValue(i6)) {
                setKeyboardNavigationCluster(m9304h.getBoolean(i6, false));
            }
            int i7 = C2559l.f11576m;
            if (m9304h.hasValue(i7)) {
                setTouchscreenBlocksFocus(m9304h.getBoolean(i7, false));
            }
        }
        this.f17975m = m9304h.getBoolean(C2559l.f11620q, false);
        this.f17976n = m9304h.getResourceId(C2559l.f11631r, -1);
        setStatusBarForeground(m9304h.getDrawable(C2559l.f11642s));
        m9304h.recycle();
        C1150w.m21598B0(this, new C4661a());
    }

    /* renamed from: c */
    private void m10526c() {
        WeakReference<View> weakReference = this.f17977o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f17977o = null;
    }

    /* renamed from: d */
    private View m10525d(View view) {
        int i;
        if (this.f17977o == null && (i = this.f17976n) != -1) {
            View findViewById = view != null ? view.findViewById(i) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.f17976n);
            }
            if (findViewById != null) {
                this.f17977o = new WeakReference<>(findViewById);
            }
        }
        WeakReference<View> weakReference = this.f17977o;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: i */
    private boolean m10519i() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((C4664d) getChildAt(i).getLayoutParams()).m10462c()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    private void m10517k() {
        this.f17965c = -1;
        this.f17966d = -1;
        this.f17967e = -1;
    }

    /* renamed from: s */
    private void m10509s(boolean z, boolean z2, boolean z3) {
        int i = 0;
        int i2 = (z ? 1 : 2) | (z2 ? 4 : 0);
        if (z3) {
            i = 8;
        }
        this.f17969g = i2 | i;
        requestLayout();
    }

    /* renamed from: t */
    private boolean m10508t(boolean z) {
        if (this.f17973k != z) {
            this.f17973k = z;
            refreshDrawableState();
            return true;
        }
        return false;
    }

    /* renamed from: v */
    private boolean m10506v() {
        return this.f17980r != null && getTopInset() > 0;
    }

    /* renamed from: x */
    private boolean m10504x() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            return childAt.getVisibility() != 8 && !C1150w.m21508y(childAt);
        }
        return false;
    }

    /* renamed from: y */
    private void m10503y(C2606h c2606h, boolean z) {
        float dimension = getResources().getDimension(C2551d.f10963a);
        float f = z ? 0.0f : dimension;
        if (!z) {
            dimension = 0.0f;
        }
        ValueAnimator valueAnimator = this.f17978p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, dimension);
        this.f17978p = ofFloat;
        ofFloat.setDuration(getResources().getInteger(C2554g.f11077a));
        this.f17978p.setInterpolator(C2560a.f11730a);
        this.f17978p.addUpdateListener(new C4662b(c2606h));
        this.f17978p.start();
    }

    /* renamed from: z */
    private void m10502z() {
        setWillNotDraw(!m10506v());
    }

    /* renamed from: a */
    public void m10528a(AbstractC4663c abstractC4663c) {
        if (this.f17971i == null) {
            this.f17971i = new ArrayList();
        }
        if (abstractC4663c == null || this.f17971i.contains(abstractC4663c)) {
            return;
        }
        this.f17971i.add(abstractC4663c);
    }

    /* renamed from: b */
    public void m10527b(AbstractC4665e abstractC4665e) {
        m10528a(abstractC4665e);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4664d;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (m10506v()) {
            int save = canvas.save();
            canvas.translate(0.0f, -this.f17964b);
            this.f17980r.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f17980r;
        if (drawable == null || !drawable.isStateful() || !drawable.setState(drawableState)) {
            return;
        }
        invalidateDrawable(drawable);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: e */
    public C4664d mo26627generateDefaultLayoutParams() {
        return new C4664d(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: f */
    public C4664d mo26628generateLayoutParams(AttributeSet attributeSet) {
        return new C4664d(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: g */
    public C4664d mo26629generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (Build.VERSION.SDK_INT < 19 || !(layoutParams instanceof LinearLayout.LayoutParams)) ? layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4664d((ViewGroup.MarginLayoutParams) layoutParams) : new C4664d(layoutParams) : new C4664d((LinearLayout.LayoutParams) layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0421b
    /* renamed from: getBehavior */
    public CoordinatorLayout.AbstractC0422c<AppBarLayout> mo26632getBehavior() {
        return new Behavior();
    }

    int getDownNestedPreScrollRange() {
        int i;
        int m21597C;
        int i2 = this.f17966d;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            C4664d c4664d = (C4664d) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = c4664d.f18006a;
            if ((i4 & 5) == 5) {
                int i5 = ((LinearLayout.LayoutParams) c4664d).topMargin + ((LinearLayout.LayoutParams) c4664d).bottomMargin;
                if ((i4 & 8) != 0) {
                    m21597C = C1150w.m21597C(childAt);
                } else if ((i4 & 2) != 0) {
                    m21597C = measuredHeight - C1150w.m21597C(childAt);
                } else {
                    i = i5 + measuredHeight;
                    if (childCount == 0 && C1150w.m21508y(childAt)) {
                        i = Math.min(i, measuredHeight - getTopInset());
                    }
                    i3 += i;
                }
                i = i5 + m21597C;
                if (childCount == 0) {
                    i = Math.min(i, measuredHeight - getTopInset());
                }
                i3 += i;
            } else if (i3 > 0) {
                break;
            }
        }
        int max = Math.max(0, i3);
        this.f17966d = max;
        return max;
    }

    int getDownNestedScrollRange() {
        int i = this.f17967e;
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
            C4664d c4664d = (C4664d) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) c4664d).topMargin + ((LinearLayout.LayoutParams) c4664d).bottomMargin;
            int i4 = c4664d.f18006a;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight;
            if ((i4 & 2) != 0) {
                i3 -= C1150w.m21597C(childAt);
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f17967e = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f17976n;
    }

    /* renamed from: getMinimumHeightForVisibleOverlappingContent */
    public final int m10521xbdc95208() {
        int topInset = getTopInset();
        int m21597C = C1150w.m21597C(this);
        if (m21597C == 0) {
            int childCount = getChildCount();
            m21597C = childCount >= 1 ? C1150w.m21597C(getChildAt(childCount - 1)) : 0;
            if (m21597C == 0) {
                return getHeight() / 3;
            }
        }
        return (m21597C * 2) + topInset;
    }

    int getPendingAction() {
        return this.f17969g;
    }

    public Drawable getStatusBarForeground() {
        return this.f17980r;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
        C1102e0 c1102e0 = this.f17970h;
        if (c1102e0 != null) {
            return c1102e0.m21789h();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.f17965c;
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
            C4664d c4664d = (C4664d) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = c4664d.f18006a;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight + ((LinearLayout.LayoutParams) c4664d).topMargin + ((LinearLayout.LayoutParams) c4664d).bottomMargin;
            if (i2 == 0 && C1150w.m21508y(childAt)) {
                i3 -= getTopInset();
            }
            if ((i4 & 2) != 0) {
                i3 -= C1150w.m21597C(childAt);
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f17965c = max;
        return max;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    /* renamed from: h */
    boolean m10520h() {
        return this.f17968f;
    }

    /* renamed from: j */
    boolean m10518j() {
        return getTotalScrollRange() != 0;
    }

    /* renamed from: l */
    public boolean m10516l() {
        return this.f17975m;
    }

    /* renamed from: m */
    void m10515m(int i) {
        this.f17964b = i;
        if (!willNotDraw()) {
            C1150w.m21549d0(this);
        }
        List<AbstractC4663c> list = this.f17971i;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC4663c abstractC4663c = this.f17971i.get(i2);
                if (abstractC4663c != null) {
                    abstractC4663c.mo5087a(this, i);
                }
            }
        }
    }

    /* renamed from: n */
    C1102e0 m10514n(C1102e0 c1102e0) {
        C1102e0 c1102e02 = C1150w.m21508y(this) ? c1102e0 : null;
        if (!C1076c.m21856a(this.f17970h, c1102e02)) {
            this.f17970h = c1102e02;
            m10502z();
            requestLayout();
        }
        return c1102e0;
    }

    /* renamed from: o */
    public void m10513o(AbstractC4663c abstractC4663c) {
        List<AbstractC4663c> list = this.f17971i;
        if (list == null || abstractC4663c == null) {
            return;
        }
        list.remove(abstractC4663c);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2610i.m16540e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        if (this.f17979q == null) {
            this.f17979q = new int[4];
        }
        int[] iArr = this.f17979q;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.f17973k;
        int i2 = C2549b.f10886S;
        if (!z) {
            i2 = -i2;
        }
        iArr[0] = i2;
        iArr[1] = (!z || !this.f17974l) ? -C2549b.f10887T : C2549b.f10887T;
        int i3 = C2549b.f10884Q;
        if (!z) {
            i3 = -i3;
        }
        iArr[2] = i3;
        iArr[3] = (!z || !this.f17974l) ? -C2549b.f10883P : C2549b.f10883P;
        return LinearLayout.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m10526c();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (C1150w.m21508y(this) && m10504x()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                C1150w.m21558Y(getChildAt(childCount), topInset);
            }
        }
        m10517k();
        this.f17968f = false;
        int childCount2 = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount2) {
                break;
            } else if (((C4664d) getChildAt(i5).getLayoutParams()).m10463b() != null) {
                this.f17968f = true;
                break;
            } else {
                i5++;
            }
        }
        Drawable drawable = this.f17980r;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f17972j) {
            if (!this.f17975m && !m10519i()) {
                z2 = false;
            }
            m10508t(z2);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824 && C1150w.m21508y(this) && m10504x()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = C1036a.m21947b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i2));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        m10517k();
    }

    /* renamed from: p */
    public void m10512p(AbstractC4665e abstractC4665e) {
        m10513o(abstractC4665e);
    }

    /* renamed from: q */
    void m10511q() {
        this.f17969g = 0;
    }

    /* renamed from: r */
    public void m10510r(boolean z, boolean z2) {
        m10509s(z, z2, true);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C2610i.m16541d(this, f);
    }

    public void setExpanded(boolean z) {
        m10510r(z, C1150w.m21565S(this));
    }

    public void setLiftOnScroll(boolean z) {
        this.f17975m = z;
    }

    public void setLiftOnScrollTargetViewId(int i) {
        this.f17976n = i;
        m10526c();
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
        Drawable drawable2 = this.f17980r;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f17980r = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f17980r.setState(getDrawableState());
                }
                C0485a.m24542m(this.f17980r, C1150w.m21599B(this));
                this.f17980r.setVisible(getVisibility() == 0, false);
                this.f17980r.setCallback(this);
            }
            m10502z();
            C1150w.m21549d0(this);
        }
    }

    public void setStatusBarForegroundColor(int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(int i) {
        setStatusBarForeground(C0873a.m22740d(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            C4675e.m10410b(this, f);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f17980r;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    /* renamed from: u */
    boolean m10507u(boolean z) {
        if (this.f17974l != z) {
            this.f17974l = z;
            refreshDrawableState();
            if (!this.f17975m || !(getBackground() instanceof C2606h)) {
                return true;
            }
            m10503y((C2606h) getBackground(), z);
            return true;
        }
        return false;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f17980r;
    }

    /* renamed from: w */
    boolean m10505w(View view) {
        View m10525d = m10525d(view);
        if (m10525d != null) {
            view = m10525d;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }
}
