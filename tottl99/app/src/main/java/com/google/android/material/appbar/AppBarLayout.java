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
import androidx.core.graphics.drawable.C0474a;
import com.google.android.material.internal.C4859n;
import com.google.android.material.theme.p326a.C5011a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p032f.C1018a;
import p006b.p028g.p037k.C1058c;
import p006b.p028g.p038l.AbstractC1120k;
import p006b.p028g.p038l.AbstractC1126q;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1132w;
import p006b.p028g.p038l.p039f0.AbstractC1107f;
import p006b.p028g.p038l.p039f0.C1098c;
import p006b.p042i.p043a.AbstractC1153a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2536g;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p168m.C2542a;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2592i;

/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.AbstractC0410b {

    /* renamed from: a */
    private static final int f17950a = C2540k.f11154h;

    /* renamed from: b */
    private int f17951b;

    /* renamed from: c */
    private int f17952c;

    /* renamed from: d */
    private int f17953d;

    /* renamed from: e */
    private int f17954e;

    /* renamed from: f */
    private boolean f17955f;

    /* renamed from: g */
    private int f17956g;

    /* renamed from: h */
    private C1084e0 f17957h;

    /* renamed from: i */
    private List<AbstractC4641c> f17958i;

    /* renamed from: j */
    private boolean f17959j;

    /* renamed from: k */
    private boolean f17960k;

    /* renamed from: l */
    private boolean f17961l;

    /* renamed from: m */
    private boolean f17962m;

    /* renamed from: n */
    private int f17963n;

    /* renamed from: o */
    private WeakReference<View> f17964o;

    /* renamed from: p */
    private ValueAnimator f17965p;

    /* renamed from: q */
    private int[] f17966q;

    /* renamed from: r */
    private Drawable f17967r;

    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends AppBarLayout> extends AbstractC4648a<T> {

        /* renamed from: k */
        private int f17968k;

        /* renamed from: l */
        private int f17969l;

        /* renamed from: m */
        private ValueAnimator f17970m;

        /* renamed from: n */
        private int f17971n = -1;

        /* renamed from: o */
        private boolean f17972o;

        /* renamed from: p */
        private float f17973p;

        /* renamed from: q */
        private WeakReference<View> f17974q;

        /* renamed from: r */
        private AbstractC4636d f17975r;

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        /* loaded from: classes.dex */
        public class C4633a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            final /* synthetic */ CoordinatorLayout f17976a;

            /* renamed from: b */
            final /* synthetic */ AppBarLayout f17977b;

            C4633a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                BaseBehavior.this = r1;
                this.f17976a = coordinatorLayout;
                this.f17977b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.mo16272P(this.f17976a, this.f17977b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$b */
        /* loaded from: classes.dex */
        public class C4634b implements AbstractC1107f {

            /* renamed from: a */
            final /* synthetic */ CoordinatorLayout f17979a;

            /* renamed from: b */
            final /* synthetic */ AppBarLayout f17980b;

            /* renamed from: c */
            final /* synthetic */ View f17981c;

            /* renamed from: d */
            final /* synthetic */ int f17982d;

            C4634b(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
                BaseBehavior.this = r1;
                this.f17979a = coordinatorLayout;
                this.f17980b = appBarLayout;
                this.f17981c = view;
                this.f17982d = i;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p006b.p028g.p038l.p039f0.AbstractC1107f
            /* renamed from: a */
            public boolean mo5000a(View view, AbstractC1107f.AbstractC1108a abstractC1108a) {
                BaseBehavior.this.mo2563q(this.f17979a, this.f17980b, this.f17981c, 0, this.f17982d, new int[]{0, 0}, 1);
                return true;
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$c */
        /* loaded from: classes.dex */
        public class C4635c implements AbstractC1107f {

            /* renamed from: a */
            final /* synthetic */ AppBarLayout f17984a;

            /* renamed from: b */
            final /* synthetic */ boolean f17985b;

            C4635c(AppBarLayout appBarLayout, boolean z) {
                BaseBehavior.this = r1;
                this.f17984a = appBarLayout;
                this.f17985b = z;
            }

            @Override // p006b.p028g.p038l.p039f0.AbstractC1107f
            /* renamed from: a */
            public boolean mo5000a(View view, AbstractC1107f.AbstractC1108a abstractC1108a) {
                this.f17984a.setExpanded(this.f17985b);
                return true;
            }
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$d */
        /* loaded from: classes.dex */
        public static abstract class AbstractC4636d<T extends AppBarLayout> {
        }

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$e */
        /* loaded from: classes.dex */
        public static class C4637e extends AbstractC1153a {
            public static final Parcelable.Creator<C4637e> CREATOR = new C4638a();

            /* renamed from: c */
            int f17987c;

            /* renamed from: d */
            float f17988d;

            /* renamed from: e */
            boolean f17989e;

            /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$e$a */
            /* loaded from: classes.dex */
            static class C4638a implements Parcelable.ClassLoaderCreator<C4637e> {
                C4638a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a */
                public C4637e createFromParcel(Parcel parcel) {
                    return new C4637e(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b */
                public C4637e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new C4637e(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c */
                public C4637e[] newArray(int i) {
                    return new C4637e[i];
                }
            }

            public C4637e(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f17987c = parcel.readInt();
                this.f17988d = parcel.readFloat();
                this.f17989e = parcel.readByte() != 0;
            }

            public C4637e(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // p006b.p042i.p043a.AbstractC1153a, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.f17987c);
                parcel.writeFloat(this.f17988d);
                parcel.writeByte(this.f17989e ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: S */
        private void m20343S(CoordinatorLayout coordinatorLayout, T t, View view) {
            if (mo16169M() != (-t.getTotalScrollRange()) && view.canScrollVertically(1)) {
                m20344T(coordinatorLayout, t, C1098c.C1099a.f5739m, false);
            }
            if (mo16169M() != 0) {
                if (!view.canScrollVertically(-1)) {
                    m20344T(coordinatorLayout, t, C1098c.C1099a.f5740n, true);
                    return;
                }
                int i = -t.getDownNestedPreScrollRange();
                if (i == 0) {
                    return;
                }
                C1132w.m6311j0(coordinatorLayout, C1098c.C1099a.f5740n, null, new C4634b(coordinatorLayout, t, view, i));
            }
        }

        /* renamed from: T */
        private void m20344T(CoordinatorLayout coordinatorLayout, T t, C1098c.C1099a c1099a, boolean z) {
            C1132w.m6311j0(coordinatorLayout, c1099a, null, new C4635c(t, z));
        }

        /* renamed from: U */
        private void m20345U(CoordinatorLayout coordinatorLayout, T t, int i, float f) {
            int abs = Math.abs(mo16169M() - i);
            float abs2 = Math.abs(f);
            m20346V(coordinatorLayout, t, i, abs2 > 0.0f ? Math.round((abs / abs2) * 1000.0f) * 3 : (int) (((abs / t.getHeight()) + 1.0f) * 150.0f));
        }

        /* renamed from: V */
        private void m20346V(CoordinatorLayout coordinatorLayout, T t, int i, int i2) {
            int mo16169M = mo16169M();
            if (mo16169M == i) {
                ValueAnimator valueAnimator = this.f17970m;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f17970m.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f17970m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f17970m = valueAnimator3;
                valueAnimator3.setInterpolator(C2542a.f11728e);
                this.f17970m.addUpdateListener(new C4633a(coordinatorLayout, t));
            } else {
                valueAnimator2.cancel();
            }
            this.f17970m.setDuration(Math.min(i2, 600));
            this.f17970m.setIntValues(mo16169M, i);
            this.f17970m.start();
        }

        /* renamed from: X */
        private boolean m20347X(CoordinatorLayout coordinatorLayout, T t, View view) {
            return t.mo16140j() && coordinatorLayout.getHeight() - view.getHeight() <= t.getHeight();
        }

        /* renamed from: Y */
        private static boolean m20348Y(int i, int i2) {
            return (i & i2) == i2;
        }

        /* renamed from: Z */
        private View m20349Z(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof AbstractC1120k) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* renamed from: a0 */
        private static View m20350a0(AppBarLayout appBarLayout, int i) {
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
        private int m20351b0(T t, int i) {
            int childCount = t.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t.getChildAt(i2);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C4642d c4642d = (C4642d) childAt.getLayoutParams();
                if (m20348Y(c4642d.mo16200a(), 32)) {
                    top -= ((LinearLayout.LayoutParams) c4642d).topMargin;
                    bottom += ((LinearLayout.LayoutParams) c4642d).bottomMargin;
                }
                int i3 = -i;
                if (top <= i3 && bottom >= i3) {
                    return i2;
                }
            }
            return -1;
        }

        /* renamed from: e0 */
        private int m20352e0(T t, int i) {
            int abs = Math.abs(i);
            int childCount = t.getChildCount();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                }
                View childAt = t.getChildAt(i3);
                C4642d c4642d = (C4642d) childAt.getLayoutParams();
                Interpolator mo16201b = c4642d.mo16201b();
                if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                    i3++;
                } else if (mo16201b != null) {
                    int mo16200a = c4642d.mo16200a();
                    if ((mo16200a & 1) != 0) {
                        i2 = 0 + childAt.getHeight() + ((LinearLayout.LayoutParams) c4642d).topMargin + ((LinearLayout.LayoutParams) c4642d).bottomMargin;
                        if ((mo16200a & 2) != 0) {
                            i2 -= C1132w.m6251C(childAt);
                        }
                    }
                    if (C1132w.m6340y(childAt)) {
                        i2 -= t.getTopInset();
                    }
                    if (i2 > 0) {
                        float f = i2;
                        return Integer.signum(i) * (childAt.getTop() + Math.round(f * mo16201b.getInterpolation((abs - childAt.getTop()) / f)));
                    }
                }
            }
            return i;
        }

        /* renamed from: p0 */
        private boolean m20353p0(CoordinatorLayout coordinatorLayout, T t) {
            List<View> mo2539w = coordinatorLayout.mo2539w(t);
            int size = mo2539w.size();
            for (int i = 0; i < size; i++) {
                CoordinatorLayout.AbstractC0411c mo2581f = ((CoordinatorLayout.C0414f) mo2539w.get(i).getLayoutParams()).mo2581f();
                if (mo2581f instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) mo2581f).mo16276K() != 0;
                }
            }
            return false;
        }

        /* renamed from: q0 */
        private void m20354q0(CoordinatorLayout coordinatorLayout, T t) {
            int mo16169M = mo16169M();
            int m20351b0 = m20351b0(t, mo16169M);
            if (m20351b0 >= 0) {
                View childAt = t.getChildAt(m20351b0);
                C4642d c4642d = (C4642d) childAt.getLayoutParams();
                int mo16200a = c4642d.mo16200a();
                if ((mo16200a & 17) != 17) {
                    return;
                }
                int i = -childAt.getTop();
                int i2 = -childAt.getBottom();
                if (m20351b0 == t.getChildCount() - 1) {
                    i2 += t.getTopInset();
                }
                if (m20348Y(mo16200a, 2)) {
                    i2 += C1132w.m6251C(childAt);
                } else if (m20348Y(mo16200a, 5)) {
                    int m6251C = C1132w.m6251C(childAt) + i2;
                    if (mo16169M < m6251C) {
                        i = m6251C;
                    } else {
                        i2 = m6251C;
                    }
                }
                if (m20348Y(mo16200a, 32)) {
                    i += ((LinearLayout.LayoutParams) c4642d).topMargin;
                    i2 -= ((LinearLayout.LayoutParams) c4642d).bottomMargin;
                }
                if (mo16169M < (i2 + i) / 2) {
                    i = i2;
                }
                m20345U(coordinatorLayout, t, C1018a.m5856b(i, -t.getTotalScrollRange(), 0), 0.0f);
            }
        }

        /* renamed from: r0 */
        private void m20355r0(CoordinatorLayout coordinatorLayout, T t) {
            C1132w.m6307h0(coordinatorLayout, C1098c.C1099a.f5739m.mo6060b());
            C1132w.m6307h0(coordinatorLayout, C1098c.C1099a.f5740n.mo6060b());
            View m20349Z = m20349Z(coordinatorLayout);
            if (m20349Z == null || t.getTotalScrollRange() == 0 || !(((CoordinatorLayout.C0414f) m20349Z.getLayoutParams()).mo2581f() instanceof ScrollingViewBehavior)) {
                return;
            }
            m20343S(coordinatorLayout, t, m20349Z);
        }

        /* renamed from: s0 */
        private void m20356s0(CoordinatorLayout coordinatorLayout, T t, int i, int i2, boolean z) {
            View m20350a0 = m20350a0(t, i);
            if (m20350a0 != null) {
                int mo16200a = ((C4642d) m20350a0.getLayoutParams()).mo16200a();
                boolean z2 = false;
                if ((mo16200a & 1) != 0) {
                    int m6251C = C1132w.m6251C(m20350a0);
                    if (i2 <= 0 || (mo16200a & 12) == 0 ? !((mo16200a & 2) == 0 || (-i) < (m20350a0.getBottom() - m6251C) - t.getTopInset()) : (-i) >= (m20350a0.getBottom() - m6251C) - t.getTopInset()) {
                        z2 = true;
                    }
                }
                if (t.mo16141l()) {
                    z2 = t.mo16165w(m20349Z(coordinatorLayout));
                }
                boolean mo16163u = t.mo16163u(z2);
                if (!z && (!mo16163u || !m20353p0(coordinatorLayout, t))) {
                    return;
                }
                t.jumpDrawablesToCurrentState();
            }
        }

        @Override // com.google.android.material.appbar.AbstractC4648a
        /* renamed from: M */
        int mo16169M() {
            return mo16192E() + this.f17968k;
        }

        @Override // com.google.android.material.appbar.AbstractC4648a
        /* renamed from: W */
        public boolean mo16166H(T t) {
            if (this.f17975r == null) {
                WeakReference<View> weakReference = this.f17974q;
                if (weakReference == null) {
                    return true;
                }
                View view = weakReference.get();
                return view != null && view.isShown() && !view.canScrollVertically(-1);
            }
            throw null;
        }

        @Override // com.google.android.material.appbar.AbstractC4648a
        /* renamed from: c0 */
        public int mo16167K(T t) {
            return -t.getDownNestedScrollRange();
        }

        @Override // com.google.android.material.appbar.AbstractC4648a
        /* renamed from: d0 */
        public int mo16168L(T t) {
            return t.getTotalScrollRange();
        }

        @Override // com.google.android.material.appbar.AbstractC4648a
        /* renamed from: f0 */
        public void mo16170N(CoordinatorLayout coordinatorLayout, T t) {
            m20354q0(coordinatorLayout, t);
            if (t.mo16141l()) {
                t.mo16163u(t.mo16165w(m20349Z(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.C4651c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: g0 */
        public boolean mo2558l(CoordinatorLayout coordinatorLayout, T t, int i) {
            boolean mo2558l = super.mo2558l(coordinatorLayout, t, i);
            int pendingAction = t.getPendingAction();
            int i2 = this.f17971n;
            if (i2 >= 0 && (pendingAction & 8) == 0) {
                View childAt = t.getChildAt(i2);
                mo16272P(coordinatorLayout, t, (-childAt.getBottom()) + (this.f17972o ? C1132w.m6251C(childAt) + t.getTopInset() : Math.round(childAt.getHeight() * this.f17973p)));
            } else if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i3 = -t.getUpNestedPreScrollRange();
                    if (z) {
                        m20345U(coordinatorLayout, t, i3, 0.0f);
                    } else {
                        mo16272P(coordinatorLayout, t, i3);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        m20345U(coordinatorLayout, t, 0, 0.0f);
                    } else {
                        mo16272P(coordinatorLayout, t, 0);
                    }
                }
            }
            t.mo16151q();
            this.f17971n = -1;
            mo16193G(C1018a.m5856b(mo16192E(), -t.getTotalScrollRange(), 0));
            m20356s0(coordinatorLayout, t, mo16192E(), 0, true);
            t.mo16142m(mo16192E());
            m20355r0(coordinatorLayout, t);
            return mo2558l;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: h0 */
        public boolean mo2559m(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3, int i4) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0414f) t.getLayoutParams())).height == -2) {
                coordinatorLayout.mo2497N(t, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
                return true;
            }
            return super.mo2559m(coordinatorLayout, t, i, i2, i3, i4);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: i0 */
        public void mo2563q(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int[] iArr, int i3) {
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
                    iArr[1] = mo16271O(coordinatorLayout, t, i2, i4, i5);
                }
            }
            if (t.mo16141l()) {
                t.mo16163u(t.mo16165w(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: j0 */
        public void mo2566t(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            if (i4 < 0) {
                iArr[1] = mo16271O(coordinatorLayout, t, i4, -t.getDownNestedScrollRange(), 0);
            }
            if (i4 == 0) {
                m20355r0(coordinatorLayout, t);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: k0 */
        public void mo2570x(CoordinatorLayout coordinatorLayout, T t, Parcelable parcelable) {
            if (!(parcelable instanceof C4637e)) {
                super.mo2570x(coordinatorLayout, t, parcelable);
                this.f17971n = -1;
                return;
            }
            C4637e c4637e = (C4637e) parcelable;
            super.mo2570x(coordinatorLayout, t, c4637e.mo6138l());
            this.f17971n = c4637e.f17987c;
            this.f17973p = c4637e.f17988d;
            this.f17972o = c4637e.f17989e;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: l0 */
        public Parcelable mo2571y(CoordinatorLayout coordinatorLayout, T t) {
            Parcelable mo2571y = super.mo2571y(coordinatorLayout, t);
            int mo16192E = mo16192E();
            int childCount = t.getChildCount();
            boolean z = false;
            for (int i = 0; i < childCount; i++) {
                View childAt = t.getChildAt(i);
                int bottom = childAt.getBottom() + mo16192E;
                if (childAt.getTop() + mo16192E <= 0 && bottom >= 0) {
                    C4637e c4637e = new C4637e(mo2571y);
                    c4637e.f17987c = i;
                    if (bottom == C1132w.m6251C(childAt) + t.getTopInset()) {
                        z = true;
                    }
                    c4637e.f17989e = z;
                    c4637e.f17988d = bottom / childAt.getHeight();
                    return c4637e;
                }
            }
            return mo2571y;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: m0 */
        public boolean mo2543A(CoordinatorLayout coordinatorLayout, T t, View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            boolean z = (i & 2) != 0 && (t.mo16141l() || m20347X(coordinatorLayout, t, view));
            if (z && (valueAnimator = this.f17970m) != null) {
                valueAnimator.cancel();
            }
            this.f17974q = null;
            this.f17969l = i2;
            return z;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: n0 */
        public void mo2545C(CoordinatorLayout coordinatorLayout, T t, View view, int i) {
            if (this.f17969l == 0 || i == 1) {
                m20354q0(coordinatorLayout, t);
                if (t.mo16141l()) {
                    t.mo16163u(t.mo16165w(view));
                }
            }
            this.f17974q = new WeakReference<>(view);
        }

        @Override // com.google.android.material.appbar.AbstractC4648a
        /* renamed from: o0 */
        public int mo16171Q(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3) {
            int mo16169M = mo16169M();
            int i4 = 0;
            if (i2 == 0 || mo16169M < i2 || mo16169M > i3) {
                this.f17968k = 0;
            } else {
                int m5856b = C1018a.m5856b(i, i2, i3);
                if (mo16169M != m5856b) {
                    int m20352e0 = t.mo16139h() ? m20352e0(t, m5856b) : m5856b;
                    boolean mo16193G = mo16193G(m20352e0);
                    i4 = mo16169M - m5856b;
                    this.f17968k = m5856b - m20352e0;
                    if (!mo16193G && t.mo16139h()) {
                        coordinatorLayout.mo2523p(t);
                    }
                    t.mo16142m(mo16192E());
                    m20356s0(coordinatorLayout, t, m5856b, m5856b < mo16169M ? -1 : 1, false);
                }
            }
            m20355r0(coordinatorLayout, t);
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

        @Override // com.google.android.material.appbar.C4651c
        /* renamed from: E */
        public /* bridge */ /* synthetic */ int mo16192E() {
            return super.mo16192E();
        }

        @Override // com.google.android.material.appbar.C4651c
        /* renamed from: G */
        public /* bridge */ /* synthetic */ boolean mo16193G(int i) {
            return super.mo16193G(i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: g0 */
        public /* bridge */ /* synthetic */ boolean mo16176g0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            return super.mo2558l(coordinatorLayout, appBarLayout, i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: h0 */
        public /* bridge */ /* synthetic */ boolean mo16177h0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3, int i4) {
            return super.mo2559m(coordinatorLayout, appBarLayout, i, i2, i3, i4);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: i0 */
        public /* bridge */ /* synthetic */ void mo16178i0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            super.mo2563q(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: j0 */
        public /* bridge */ /* synthetic */ void mo16179j0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            super.mo2566t(coordinatorLayout, appBarLayout, view, i, i2, i3, i4, i5, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: k0 */
        public /* bridge */ /* synthetic */ void mo16180k0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo2570x(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: l0 */
        public /* bridge */ /* synthetic */ Parcelable mo16181l0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo2571y(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: m0 */
        public /* bridge */ /* synthetic */ boolean mo16182m0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
            return super.mo2543A(coordinatorLayout, appBarLayout, view, view2, i, i2);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: n0 */
        public /* bridge */ /* synthetic */ void mo16183n0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
            super.mo2545C(coordinatorLayout, appBarLayout, view, i);
        }
    }

    /* loaded from: classes.dex */
    public static class ScrollingViewBehavior extends AbstractC4650b {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2541l.f11384U5);
            mo16278O(obtainStyledAttributes.getDimensionPixelSize(C2541l.f11394V5, 0));
            obtainStyledAttributes.recycle();
        }

        /* renamed from: R */
        private static int m20399R(AppBarLayout appBarLayout) {
            CoordinatorLayout.AbstractC0411c mo2581f = ((CoordinatorLayout.C0414f) appBarLayout.getLayoutParams()).mo2581f();
            if (mo2581f instanceof BaseBehavior) {
                return ((BaseBehavior) mo2581f).mo16169M();
            }
            return 0;
        }

        /* renamed from: S */
        private void m20400S(View view, View view2) {
            CoordinatorLayout.AbstractC0411c mo2581f = ((CoordinatorLayout.C0414f) view2.getLayoutParams()).mo2581f();
            if (mo2581f instanceof BaseBehavior) {
                C1132w.m6290Y(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) mo2581f).f17968k) + mo16277M()) - mo16275I(view2));
            }
        }

        /* renamed from: T */
        private void m20401T(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (!appBarLayout.mo16141l()) {
                    return;
                }
                appBarLayout.mo16163u(appBarLayout.mo16165w(view));
            }
        }

        @Override // com.google.android.material.appbar.AbstractC4650b
        /* renamed from: J */
        float mo16195J(View view) {
            int i;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int m20399R = m20399R(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + m20399R > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (m20399R / i) + 1.0f;
                }
            }
            return 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.AbstractC4650b
        /* renamed from: L */
        public int mo16196L(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.mo16196L(view);
        }

        @Override // com.google.android.material.appbar.AbstractC4650b
        /* renamed from: Q */
        public AppBarLayout mo16194H(List<View> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = list.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: e */
        public boolean mo2551e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: h */
        public boolean mo2554h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m20400S(view, view2);
            m20401T(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: i */
        public void mo2555i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                C1132w.m6307h0(coordinatorLayout, C1098c.C1099a.f5739m.mo6060b());
                C1132w.m6307h0(coordinatorLayout, C1098c.C1099a.f5740n.mo6060b());
            }
        }

        @Override // com.google.android.material.appbar.C4651c, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: l */
        public /* bridge */ /* synthetic */ boolean mo2558l(CoordinatorLayout coordinatorLayout, View view, int i) {
            return super.mo2558l(coordinatorLayout, view, i);
        }

        @Override // com.google.android.material.appbar.AbstractC4650b, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: m */
        public /* bridge */ /* synthetic */ boolean mo2559m(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return super.mo2559m(coordinatorLayout, view, i, i2, i3, i4);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: w */
        public boolean mo2569w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout mo16194H = mo16194H(coordinatorLayout.mo2537v(view));
            if (mo16194H != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f18036d;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    mo16194H.mo16152r(false, !z);
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.appbar.AppBarLayout$a */
    /* loaded from: classes.dex */
    public class C4639a implements AbstractC1126q {
        C4639a() {
            AppBarLayout.this = r1;
        }

        @Override // p006b.p028g.p038l.AbstractC1126q
        /* renamed from: a */
        public C1084e0 mo332a(View view, C1084e0 c1084e0) {
            return AppBarLayout.this.mo16143n(c1084e0);
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$b */
    /* loaded from: classes.dex */
    public class C4640b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ C2588h f17991a;

        C4640b(C2588h c2588h) {
            AppBarLayout.this = r1;
            this.f17991a = c2588h;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f17991a.mo9302Z(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC4641c<T extends AppBarLayout> {
        /* renamed from: a */
        void mo16199a(T t, int i);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$d */
    /* loaded from: classes.dex */
    public static class C4642d extends LinearLayout.LayoutParams {

        /* renamed from: a */
        int f17993a;

        /* renamed from: b */
        Interpolator f17994b;

        public C4642d(int i, int i2) {
            super(i, i2);
            this.f17993a = 1;
        }

        public C4642d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f17993a = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2541l.f11658u);
            this.f17993a = obtainStyledAttributes.getInt(C2541l.f11669v, 0);
            int i = C2541l.f11680w;
            if (obtainStyledAttributes.hasValue(i)) {
                this.f17994b = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(i, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public C4642d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f17993a = 1;
        }

        public C4642d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f17993a = 1;
        }

        public C4642d(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f17993a = 1;
        }

        /* renamed from: a */
        public int mo16200a() {
            return this.f17993a;
        }

        /* renamed from: b */
        public Interpolator mo16201b() {
            return this.f17994b;
        }

        /* renamed from: c */
        boolean mo16202c() {
            int i = this.f17993a;
            return (i & 1) == 1 && (i & 10) != 0;
        }
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$e */
    /* loaded from: classes.dex */
    public interface AbstractC4643e extends AbstractC4641c<AppBarLayout> {
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10888a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AppBarLayout(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r4), attributeSet, i);
        int i2 = f17950a;
        this.f17952c = -1;
        this.f17953d = -1;
        this.f17954e = -1;
        this.f17956g = 0;
        Context context2 = getContext();
        setOrientation(1);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 21) {
            C4653e.m20472a(this);
            C4653e.m20474c(this, attributeSet, i, i2);
        }
        TypedArray m21717h = C4859n.m21717h(context2, attributeSet, C2541l.f11548k, i, i2, new int[0]);
        C1132w.m6327r0(this, m21717h.getDrawable(C2541l.f11559l));
        if (getBackground() instanceof ColorDrawable) {
            C2588h c2588h = new C2588h();
            c2588h.mo9303a0(ColorStateList.valueOf(((ColorDrawable) getBackground()).getColor()));
            c2588h.mo9296P(context2);
            C1132w.m6327r0(this, c2588h);
        }
        int i4 = C2541l.f11603p;
        if (m21717h.hasValue(i4)) {
            m20320s(m21717h.getBoolean(i4, false), false, false);
        }
        if (i3 >= 21) {
            int i5 = C2541l.f11592o;
            if (m21717h.hasValue(i5)) {
                C4653e.m20473b(this, m21717h.getDimensionPixelSize(i5, 0));
            }
        }
        if (i3 >= 26) {
            int i6 = C2541l.f11581n;
            if (m21717h.hasValue(i6)) {
                setKeyboardNavigationCluster(m21717h.getBoolean(i6, false));
            }
            int i7 = C2541l.f11570m;
            if (m21717h.hasValue(i7)) {
                setTouchscreenBlocksFocus(m21717h.getBoolean(i7, false));
            }
        }
        this.f17962m = m21717h.getBoolean(C2541l.f11614q, false);
        this.f17963n = m21717h.getResourceId(C2541l.f11625r, -1);
        setStatusBarForeground(m21717h.getDrawable(C2541l.f11636s));
        m21717h.recycle();
        C1132w.m6250B0(this, new C4639a());
    }

    /* renamed from: c */
    private void m20316c() {
        WeakReference<View> weakReference = this.f17964o;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f17964o = null;
    }

    /* renamed from: d */
    private View m20317d(View view) {
        int i;
        if (this.f17964o == null && (i = this.f17963n) != -1) {
            View findViewById = view != null ? view.findViewById(i) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.f17963n);
            }
            if (findViewById != null) {
                this.f17964o = new WeakReference<>(findViewById);
            }
        }
        WeakReference<View> weakReference = this.f17964o;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* renamed from: i */
    private boolean m20318i() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((C4642d) getChildAt(i).getLayoutParams()).mo16202c()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    private void m20319k() {
        this.f17952c = -1;
        this.f17953d = -1;
        this.f17954e = -1;
    }

    /* renamed from: s */
    private void m20320s(boolean z, boolean z2, boolean z3) {
        int i = 0;
        int i2 = (z ? 1 : 2) | (z2 ? 4 : 0);
        if (z3) {
            i = 8;
        }
        this.f17956g = i2 | i;
        requestLayout();
    }

    /* renamed from: t */
    private boolean m20321t(boolean z) {
        if (this.f17960k != z) {
            this.f17960k = z;
            refreshDrawableState();
            return true;
        }
        return false;
    }

    /* renamed from: v */
    private boolean m20322v() {
        return this.f17967r != null && getTopInset() > 0;
    }

    /* renamed from: x */
    private boolean m20323x() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            return childAt.getVisibility() != 8 && !C1132w.m6340y(childAt);
        }
        return false;
    }

    /* renamed from: y */
    private void m20324y(C2588h c2588h, boolean z) {
        float dimension = getResources().getDimension(C2533d.f10957a);
        float f = z ? 0.0f : dimension;
        if (!z) {
            dimension = 0.0f;
        }
        ValueAnimator valueAnimator = this.f17965p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, dimension);
        this.f17965p = ofFloat;
        ofFloat.setDuration(getResources().getInteger(C2536g.f11071a));
        this.f17965p.setInterpolator(C2542a.f11724a);
        this.f17965p.addUpdateListener(new C4640b(c2588h));
        this.f17965p.start();
    }

    /* renamed from: z */
    private void m20325z() {
        setWillNotDraw(!m20322v());
    }

    /* renamed from: a */
    public void mo16118a(AbstractC4641c abstractC4641c) {
        if (this.f17958i == null) {
            this.f17958i = new ArrayList();
        }
        if (abstractC4641c == null || this.f17958i.contains(abstractC4641c)) {
            return;
        }
        this.f17958i.add(abstractC4641c);
    }

    /* renamed from: b */
    public void mo16119b(AbstractC4643e abstractC4643e) {
        mo16118a(abstractC4643e);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4642d;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (m20322v()) {
            int save = canvas.save();
            canvas.translate(0.0f, -this.f17951b);
            this.f17967r.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f17967r;
        if (drawable == null || !drawable.isStateful() || !drawable.setState(drawableState)) {
            return;
        }
        invalidateDrawable(drawable);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: e */
    public C4642d mo33092generateDefaultLayoutParams() {
        return new C4642d(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: f */
    public C4642d mo33093generateLayoutParams(AttributeSet attributeSet) {
        return new C4642d(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: g */
    public C4642d mo33094generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (Build.VERSION.SDK_INT < 19 || !(layoutParams instanceof LinearLayout.LayoutParams)) ? layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4642d((ViewGroup.MarginLayoutParams) layoutParams) : new C4642d(layoutParams) : new C4642d((LinearLayout.LayoutParams) layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0410b
    /* renamed from: getBehavior */
    public CoordinatorLayout.AbstractC0411c<AppBarLayout> mo33097getBehavior() {
        return new Behavior();
    }

    int getDownNestedPreScrollRange() {
        int i;
        int m6251C;
        int i2 = this.f17953d;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            C4642d c4642d = (C4642d) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = c4642d.f17993a;
            if ((i4 & 5) == 5) {
                int i5 = ((LinearLayout.LayoutParams) c4642d).topMargin + ((LinearLayout.LayoutParams) c4642d).bottomMargin;
                if ((i4 & 8) != 0) {
                    m6251C = C1132w.m6251C(childAt);
                } else if ((i4 & 2) != 0) {
                    m6251C = measuredHeight - C1132w.m6251C(childAt);
                } else {
                    i = i5 + measuredHeight;
                    if (childCount == 0 && C1132w.m6340y(childAt)) {
                        i = Math.min(i, measuredHeight - getTopInset());
                    }
                    i3 += i;
                }
                i = i5 + m6251C;
                if (childCount == 0) {
                    i = Math.min(i, measuredHeight - getTopInset());
                }
                i3 += i;
            } else if (i3 > 0) {
                break;
            }
        }
        int max = Math.max(0, i3);
        this.f17953d = max;
        return max;
    }

    int getDownNestedScrollRange() {
        int i = this.f17954e;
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
            C4642d c4642d = (C4642d) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) c4642d).topMargin + ((LinearLayout.LayoutParams) c4642d).bottomMargin;
            int i4 = c4642d.f17993a;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight;
            if ((i4 & 2) != 0) {
                i3 -= C1132w.m6251C(childAt);
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f17954e = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f17963n;
    }

    /* renamed from: getMinimumHeightForVisibleOverlappingContent */
    public final int m32977xbdc95208() {
        int topInset = getTopInset();
        int m6251C = C1132w.m6251C(this);
        if (m6251C == 0) {
            int childCount = getChildCount();
            m6251C = childCount >= 1 ? C1132w.m6251C(getChildAt(childCount - 1)) : 0;
            if (m6251C == 0) {
                return getHeight() / 3;
            }
        }
        return (m6251C * 2) + topInset;
    }

    int getPendingAction() {
        return this.f17956g;
    }

    public Drawable getStatusBarForeground() {
        return this.f17967r;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
        C1084e0 c1084e0 = this.f17957h;
        if (c1084e0 != null) {
            return c1084e0.mo5959h();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.f17952c;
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
            C4642d c4642d = (C4642d) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = c4642d.f17993a;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight + ((LinearLayout.LayoutParams) c4642d).topMargin + ((LinearLayout.LayoutParams) c4642d).bottomMargin;
            if (i2 == 0 && C1132w.m6340y(childAt)) {
                i3 -= getTopInset();
            }
            if ((i4 & 2) != 0) {
                i3 -= C1132w.m6251C(childAt);
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f17952c = max;
        return max;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    /* renamed from: h */
    boolean mo16139h() {
        return this.f17955f;
    }

    /* renamed from: j */
    boolean mo16140j() {
        return getTotalScrollRange() != 0;
    }

    /* renamed from: l */
    public boolean mo16141l() {
        return this.f17962m;
    }

    /* renamed from: m */
    void mo16142m(int i) {
        this.f17951b = i;
        if (!willNotDraw()) {
            C1132w.m6299d0(this);
        }
        List<AbstractC4641c> list = this.f17958i;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC4641c abstractC4641c = this.f17958i.get(i2);
                if (abstractC4641c != null) {
                    abstractC4641c.mo16199a(this, i);
                }
            }
        }
    }

    /* renamed from: n */
    C1084e0 mo16143n(C1084e0 c1084e0) {
        C1084e0 c1084e02 = C1132w.m6340y(this) ? c1084e0 : null;
        if (!C1058c.m5954a(this.f17957h, c1084e02)) {
            this.f17957h = c1084e02;
            m20325z();
            requestLayout();
        }
        return c1084e0;
    }

    /* renamed from: o */
    public void mo16144o(AbstractC4641c abstractC4641c) {
        List<AbstractC4641c> list = this.f17958i;
        if (list == null || abstractC4641c == null) {
            return;
        }
        list.remove(abstractC4641c);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2592i.m12898e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        if (this.f17966q == null) {
            this.f17966q = new int[4];
        }
        int[] iArr = this.f17966q;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.f17960k;
        int i2 = C2531b.f10880S;
        if (!z) {
            i2 = -i2;
        }
        iArr[0] = i2;
        iArr[1] = (!z || !this.f17961l) ? -C2531b.f10881T : C2531b.f10881T;
        int i3 = C2531b.f10878Q;
        if (!z) {
            i3 = -i3;
        }
        iArr[2] = i3;
        iArr[3] = (!z || !this.f17961l) ? -C2531b.f10877P : C2531b.f10877P;
        return LinearLayout.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m20316c();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (C1132w.m6340y(this) && m20323x()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                C1132w.m6290Y(getChildAt(childCount), topInset);
            }
        }
        m20319k();
        this.f17955f = false;
        int childCount2 = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount2) {
                break;
            } else if (((C4642d) getChildAt(i5).getLayoutParams()).mo16201b() != null) {
                this.f17955f = true;
                break;
            } else {
                i5++;
            }
        }
        Drawable drawable = this.f17967r;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f17959j) {
            if (!this.f17962m && !m20318i()) {
                z2 = false;
            }
            m20321t(z2);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824 && C1132w.m6340y(this) && m20323x()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = C1018a.m5856b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i2));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        m20319k();
    }

    /* renamed from: p */
    public void mo16150p(AbstractC4643e abstractC4643e) {
        mo16144o(abstractC4643e);
    }

    /* renamed from: q */
    void mo16151q() {
        this.f17956g = 0;
    }

    /* renamed from: r */
    public void mo16152r(boolean z, boolean z2) {
        m20320s(z, z2, true);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        C2592i.m12897d(this, f);
    }

    public void setExpanded(boolean z) {
        mo16152r(z, C1132w.m6283S(this));
    }

    public void setLiftOnScroll(boolean z) {
        this.f17962m = z;
    }

    public void setLiftOnScrollTargetViewId(int i) {
        this.f17963n = i;
        m20316c();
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
        Drawable drawable2 = this.f17967r;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f17967r = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f17967r.setState(getDrawableState());
                }
                C0474a.m2573m(this.f17967r, C1132w.m6249B(this));
                this.f17967r.setVisible(getVisibility() == 0, false);
                this.f17967r.setCallback(this);
            }
            m20325z();
            C1132w.m6299d0(this);
        }
    }

    public void setStatusBarForegroundColor(int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(int i) {
        setStatusBarForeground(C0855a.m4860d(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            C4653e.m20473b(this, f);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f17967r;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    /* renamed from: u */
    boolean mo16163u(boolean z) {
        if (this.f17961l != z) {
            this.f17961l = z;
            refreshDrawableState();
            if (!this.f17962m || !(getBackground() instanceof C2588h)) {
                return true;
            }
            m20324y((C2588h) getBackground(), z);
            return true;
        }
        return false;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f17967r;
    }

    /* renamed from: w */
    boolean mo16165w(View view) {
        View m20317d = m20317d(view);
        if (m20317d != null) {
            view = m20317d;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }
}
