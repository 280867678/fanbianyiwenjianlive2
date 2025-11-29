package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.C0474a;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.C4865s;
import com.google.android.material.theme.p326a.C5011a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p006b.p028g.p038l.C1084e0;
import p006b.p028g.p038l.C1132w;
import p006b.p042i.p043a.AbstractC1153a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p168m.AbstractC2552k;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2592i;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.AbstractC0410b {

    /* renamed from: R */
    private static final int f18073R = C2540k.f11165s;

    /* renamed from: S */
    private final int f18074S;

    /* renamed from: T */
    private final C2588h f18075T;

    /* renamed from: U */
    private Animator f18076U;

    /* renamed from: V */
    private Animator f18077V;

    /* renamed from: W */
    private int f18078W;

    /* renamed from: a0 */
    private int f18079a0;

    /* renamed from: b0 */
    private boolean f18080b0;

    /* renamed from: c0 */
    private final boolean f18081c0;

    /* renamed from: d0 */
    private final boolean f18082d0;

    /* renamed from: e0 */
    private final boolean f18083e0;

    /* renamed from: f0 */
    private int f18084f0;

    /* renamed from: g0 */
    private ArrayList<AbstractC4670j> f18085g0;

    /* renamed from: h0 */
    private int f18086h0;

    /* renamed from: i0 */
    private boolean f18087i0;

    /* renamed from: j0 */
    private boolean f18088j0;

    /* renamed from: k0 */
    private Behavior f18089k0;

    /* renamed from: l0 */
    private int f18090l0;

    /* renamed from: m0 */
    private int f18091m0;

    /* renamed from: n0 */
    private int f18092n0;

    /* renamed from: o0 */
    AnimatorListenerAdapter f18093o0;

    /* renamed from: p0 */
    AbstractC2552k<FloatingActionButton> f18094p0;

    /* loaded from: classes.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: f */
        private WeakReference<BottomAppBar> f18096f;

        /* renamed from: g */
        private int f18097g;

        /* renamed from: h */
        private final View.OnLayoutChangeListener f18098h = new View$OnLayoutChangeListenerC4659a();

        /* renamed from: e */
        private final Rect f18095e = new Rect();

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$a */
        /* loaded from: classes.dex */
        class View$OnLayoutChangeListenerC4659a implements View.OnLayoutChangeListener {
            View$OnLayoutChangeListenerC4659a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f18096f.get();
                if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                floatingActionButton.mo17242i(Behavior.this.f18095e);
                int height = Behavior.this.f18095e.height();
                bottomAppBar.mo16301O0(height);
                CoordinatorLayout.C0414f c0414f = (CoordinatorLayout.C0414f) view.getLayoutParams();
                if (Behavior.this.f18097g != 0) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) c0414f).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(C2533d.f10943M) - ((floatingActionButton.getMeasuredHeight() - height) / 2));
                ((ViewGroup.MarginLayoutParams) c0414f).leftMargin = bottomAppBar.getLeftInset();
                ((ViewGroup.MarginLayoutParams) c0414f).rightMargin = bottomAppBar.getRightInset();
                if (C4865s.m21738h(floatingActionButton)) {
                    ((ViewGroup.MarginLayoutParams) c0414f).leftMargin += bottomAppBar.f18074S;
                } else {
                    ((ViewGroup.MarginLayoutParams) c0414f).rightMargin += bottomAppBar.f18074S;
                }
            }
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: M */
        public boolean mo2558l(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i) {
            this.f18096f = new WeakReference<>(bottomAppBar);
            View m20512E0 = bottomAppBar.m20512E0();
            if (m20512E0 != null && !C1132w.m6283S(m20512E0)) {
                CoordinatorLayout.C0414f c0414f = (CoordinatorLayout.C0414f) m20512E0.getLayoutParams();
                c0414f.f2653d = 49;
                this.f18097g = ((ViewGroup.MarginLayoutParams) c0414f).bottomMargin;
                if (m20512E0 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) m20512E0;
                    floatingActionButton.addOnLayoutChangeListener(this.f18098h);
                    bottomAppBar.m20554w0(floatingActionButton);
                }
                bottomAppBar.m20518M0();
            }
            coordinatorLayout.mo2496M(bottomAppBar, i);
            return super.mo2558l(coordinatorLayout, bottomAppBar, i);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: N */
        public boolean mo2543A(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.mo2543A(coordinatorLayout, bottomAppBar, view, view2, i, i2);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$a */
    /* loaded from: classes.dex */
    class C4660a extends AnimatorListenerAdapter {
        C4660a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!BottomAppBar.this.f18087i0) {
                BottomAppBar bottomAppBar = BottomAppBar.this;
                bottomAppBar.m20515I0(bottomAppBar.f18078W, BottomAppBar.this.f18088j0);
            }
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$b */
    /* loaded from: classes.dex */
    class C4661b implements AbstractC2552k<FloatingActionButton> {
        C4661b() {
        }

        @Override // p063c.p118i.p119a.p166b.p168m.AbstractC2552k
        /* renamed from: c */
        public void mo9201a(FloatingActionButton floatingActionButton) {
            BottomAppBar.this.f18075T.mo9304b0(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // p063c.p118i.p119a.p166b.p168m.AbstractC2552k
        /* renamed from: d */
        public void mo9202b(FloatingActionButton floatingActionButton) {
            float translationX = floatingActionButton.getTranslationX();
            if (BottomAppBar.this.getTopEdgeTreatment().mo16348g() != translationX) {
                BottomAppBar.this.getTopEdgeTreatment().mo16353m(translationX);
                BottomAppBar.this.f18075T.invalidateSelf();
            }
            float f = 0.0f;
            float max = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (BottomAppBar.this.getTopEdgeTreatment().mo16344c() != max) {
                BottomAppBar.this.getTopEdgeTreatment().mo16349h(max);
                BottomAppBar.this.f18075T.invalidateSelf();
            }
            C2588h c2588h = BottomAppBar.this.f18075T;
            if (floatingActionButton.getVisibility() == 0) {
                f = floatingActionButton.getScaleY();
            }
            c2588h.mo9304b0(f);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$c */
    /* loaded from: classes.dex */
    class C4662c implements C4865s.AbstractC4869d {
        C4662c() {
        }

        @Override // com.google.android.material.internal.C4865s.AbstractC4869d
        /* renamed from: a */
        public C1084e0 mo16325a(View view, C1084e0 c1084e0, C4865s.C4870e c4870e) {
            boolean z;
            if (BottomAppBar.this.f18081c0) {
                BottomAppBar.this.f18090l0 = c1084e0.mo5955e();
            }
            boolean z2 = true;
            boolean z3 = false;
            if (BottomAppBar.this.f18082d0) {
                z = BottomAppBar.this.f18092n0 != c1084e0.mo5957f();
                BottomAppBar.this.f18092n0 = c1084e0.mo5957f();
            } else {
                z = false;
            }
            if (BottomAppBar.this.f18083e0) {
                if (BottomAppBar.this.f18091m0 == c1084e0.mo5958g()) {
                    z2 = false;
                }
                BottomAppBar.this.f18091m0 = c1084e0.mo5958g();
                z3 = z2;
            }
            if (z || z3) {
                BottomAppBar.this.m20555x0();
                BottomAppBar.this.m20518M0();
                BottomAppBar.this.m20517L0();
            }
            return c1084e0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$d */
    /* loaded from: classes.dex */
    public class C4663d extends AnimatorListenerAdapter {
        C4663d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m20509B0();
            BottomAppBar.this.f18076U = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m20510C0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$e */
    /* loaded from: classes.dex */
    public class C4664e extends FloatingActionButton.AbstractC4794b {

        /* renamed from: a */
        final /* synthetic */ int f18104a;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$e$a */
        /* loaded from: classes.dex */
        class C4665a extends FloatingActionButton.AbstractC4794b {
            C4665a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC4794b
            /* renamed from: b */
            public void mo16329b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.m20509B0();
            }
        }

        C4664e(int i) {
            this.f18104a = i;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC4794b
        /* renamed from: a */
        public void mo16328a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.m20513G0(this.f18104a));
            floatingActionButton.mo17254r(new C4665a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$f */
    /* loaded from: classes.dex */
    public class C4666f extends AnimatorListenerAdapter {
        C4666f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m20509B0();
            BottomAppBar.this.f18087i0 = false;
            BottomAppBar.this.f18077V = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m20510C0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$g */
    /* loaded from: classes.dex */
    public class C4667g extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f18108a;

        /* renamed from: b */
        final /* synthetic */ ActionMenuView f18109b;

        /* renamed from: c */
        final /* synthetic */ int f18110c;

        /* renamed from: d */
        final /* synthetic */ boolean f18111d;

        C4667g(ActionMenuView actionMenuView, int i, boolean z) {
            this.f18109b = actionMenuView;
            this.f18110c = i;
            this.f18111d = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f18108a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f18108a) {
                boolean z = BottomAppBar.this.f18086h0 != 0;
                BottomAppBar bottomAppBar = BottomAppBar.this;
                bottomAppBar.mo16299K0(bottomAppBar.f18086h0);
                BottomAppBar.this.m20522Q0(this.f18109b, this.f18110c, this.f18111d, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$h */
    /* loaded from: classes.dex */
    public class RunnableC4668h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ActionMenuView f18113a;

        /* renamed from: b */
        final /* synthetic */ int f18114b;

        /* renamed from: c */
        final /* synthetic */ boolean f18115c;

        RunnableC4668h(ActionMenuView actionMenuView, int i, boolean z) {
            this.f18113a = actionMenuView;
            this.f18114b = i;
            this.f18115c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.f18113a;
            actionMenuView.setTranslationX(BottomAppBar.this.mo16298F0(actionMenuView, this.f18114b, this.f18115c));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$i */
    /* loaded from: classes.dex */
    public class C4669i extends AnimatorListenerAdapter {
        C4669i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f18093o0.onAnimationStart(animator);
            FloatingActionButton m20511D0 = BottomAppBar.this.m20511D0();
            if (m20511D0 != null) {
                m20511D0.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$j */
    /* loaded from: classes.dex */
    public interface AbstractC4670j {
        /* renamed from: a */
        void mo16336a(BottomAppBar bottomAppBar);

        /* renamed from: b */
        void mo16337b(BottomAppBar bottomAppBar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$k */
    /* loaded from: classes.dex */
    public static class C4671k extends AbstractC1153a {
        public static final Parcelable.Creator<C4671k> CREATOR = new C4672a();

        /* renamed from: c */
        int f18118c;

        /* renamed from: d */
        boolean f18119d;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$k$a */
        /* loaded from: classes.dex */
        static class C4672a implements Parcelable.ClassLoaderCreator<C4671k> {
            C4672a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4671k createFromParcel(Parcel parcel) {
                return new C4671k(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4671k createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4671k(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4671k[] newArray(int i) {
                return new C4671k[i];
            }
        }

        public C4671k(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f18118c = parcel.readInt();
            this.f18119d = parcel.readInt() != 0;
        }

        public C4671k(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p006b.p042i.p043a.AbstractC1153a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f18118c);
            parcel.writeInt(this.f18119d ? 1 : 0);
        }
    }

    public BottomAppBar(Context context) {
        this(context, null, 0);
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10892d);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BottomAppBar(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r6), attributeSet, i);
        int i2 = f18073R;
        C2588h c2588h = new C2588h();
        this.f18075T = c2588h;
        this.f18084f0 = 0;
        this.f18086h0 = 0;
        this.f18087i0 = false;
        this.f18088j0 = true;
        this.f18093o0 = new C4660a();
        this.f18094p0 = new C4661b();
        Context context2 = getContext();
        TypedArray m21717h = C4859n.m21717h(context2, attributeSet, C2541l.f11368T, i, i2, new int[0]);
        ColorStateList m12773a = C2569c.m12773a(context2, m21717h, C2541l.f11378U);
        int dimensionPixelSize = m21717h.getDimensionPixelSize(C2541l.f11388V, 0);
        this.f18078W = m21717h.getInt(C2541l.f11398W, 0);
        this.f18079a0 = m21717h.getInt(C2541l.f11408X, 0);
        this.f18080b0 = m21717h.getBoolean(C2541l.f11450b0, false);
        this.f18081c0 = m21717h.getBoolean(C2541l.f11461c0, false);
        this.f18082d0 = m21717h.getBoolean(C2541l.f11472d0, false);
        this.f18083e0 = m21717h.getBoolean(C2541l.f11483e0, false);
        m21717h.recycle();
        this.f18074S = getResources().getDimensionPixelOffset(C2533d.f10942L);
        c2588h.setShapeAppearanceModel(C2596m.m12904a().mo9361B(new C4673a(m21717h.getDimensionPixelOffset(C2541l.f11418Y, 0), m21717h.getDimensionPixelOffset(C2541l.f11428Z, 0), m21717h.getDimensionPixelOffset(C2541l.f11439a0, 0))).mo9370m());
        c2588h.mo9317i0(2);
        c2588h.mo9306d0(Paint.Style.FILL);
        c2588h.mo9296P(context2);
        setElevation(dimensionPixelSize);
        C0474a.m2575o(c2588h, m12773a);
        C1132w.m6327r0(this, c2588h);
        C4865s.m21731a(this, attributeSet, i, i2, new C4662c());
    }

    /* renamed from: A0 */
    private void m20508A0(int i, boolean z, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        Animator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        if (Math.abs(actionMenuView.getTranslationX() - mo16298F0(actionMenuView, i, z)) <= 1.0f) {
            if (actionMenuView.getAlpha() >= 1.0f) {
                return;
            }
            list.add(ofFloat);
            return;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
        ofFloat2.addListener(new C4667g(actionMenuView, i, z));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(150L);
        animatorSet.playSequentially(ofFloat2, ofFloat);
        list.add(animatorSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B0 */
    public void m20509B0() {
        ArrayList<AbstractC4670j> arrayList;
        int i = this.f18084f0 - 1;
        this.f18084f0 = i;
        if (i != 0 || (arrayList = this.f18085g0) == null) {
            return;
        }
        Iterator<AbstractC4670j> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().mo16337b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C0 */
    public void m20510C0() {
        ArrayList<AbstractC4670j> arrayList;
        int i = this.f18084f0;
        this.f18084f0 = i + 1;
        if (i != 0 || (arrayList = this.f18085g0) == null) {
            return;
        }
        Iterator<AbstractC4670j> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().mo16336a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D0 */
    public FloatingActionButton m20511D0() {
        View m20512E0 = m20512E0();
        if (m20512E0 instanceof FloatingActionButton) {
            return (FloatingActionButton) m20512E0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View m20512E0() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).mo2539w(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
            while (r0.hasNext()) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G0 */
    public float m20513G0(int i) {
        boolean m21738h = C4865s.m21738h(this);
        int i2 = 1;
        if (i == 1) {
            int measuredWidth = (getMeasuredWidth() / 2) - (this.f18074S + (m21738h ? this.f18092n0 : this.f18091m0));
            if (m21738h) {
                i2 = -1;
            }
            return measuredWidth * i2;
        }
        return 0.0f;
    }

    /* renamed from: H0 */
    private boolean m20514H0() {
        FloatingActionButton m20511D0 = m20511D0();
        return m20511D0 != null && m20511D0.mo17247n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I0 */
    public void m20515I0(int i, boolean z) {
        if (!C1132w.m6283S(this)) {
            this.f18087i0 = false;
            mo16299K0(this.f18086h0);
            return;
        }
        Animator animator = this.f18077V;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m20514H0()) {
            i = 0;
            z = false;
        }
        m20508A0(i, z, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f18077V = animatorSet;
        animatorSet.addListener(new C4666f());
        this.f18077V.start();
    }

    /* renamed from: J0 */
    private void m20516J0(int i) {
        if (this.f18078W == i || !C1132w.m6283S(this)) {
            return;
        }
        Animator animator = this.f18076U;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f18079a0 == 1) {
            m20556z0(i, arrayList);
        } else {
            mo16318y0(i, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f18076U = animatorSet;
        animatorSet.addListener(new C4663d());
        this.f18076U.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public void m20517L0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f18077V != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (!m20514H0()) {
            m20520P0(actionMenuView, 0, false);
        } else {
            m20520P0(actionMenuView, this.f18078W, this.f18088j0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public void m20518M0() {
        getTopEdgeTreatment().mo16353m(getFabTranslationX());
        View m20512E0 = m20512E0();
        this.f18075T.mo9304b0((!this.f18088j0 || !m20514H0()) ? 0.0f : 1.0f);
        if (m20512E0 != null) {
            m20512E0.setTranslationY(getFabTranslationY());
            m20512E0.setTranslationX(getFabTranslationX());
        }
    }

    /* renamed from: P0 */
    private void m20520P0(ActionMenuView actionMenuView, int i, boolean z) {
        m20522Q0(actionMenuView, i, z, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public void m20522Q0(ActionMenuView actionMenuView, int i, boolean z, boolean z2) {
        RunnableC4668h runnableC4668h = new RunnableC4668h(actionMenuView, i, z);
        if (z2) {
            actionMenuView.post(runnableC4668h);
        } else {
            runnableC4668h.run();
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f18090l0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return m20513G0(this.f18078W);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().mo16344c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f18092n0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f18091m0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C4673a getTopEdgeTreatment() {
        return (C4673a) this.f18075T.mo9288D().mo9350p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w0 */
    public void m20554w0(FloatingActionButton floatingActionButton) {
        floatingActionButton.mo17221d(this.f18093o0);
        floatingActionButton.mo17223e(new C4669i());
        floatingActionButton.mo17224f(this.f18094p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x0 */
    public void m20555x0() {
        Animator animator = this.f18077V;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f18076U;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    /* renamed from: z0 */
    private void m20556z0(int i, List<Animator> list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m20511D0(), "translationX", m20513G0(i));
        ofFloat.setDuration(300L);
        list.add(ofFloat);
    }

    /* renamed from: F0 */
    protected int mo16298F0(ActionMenuView actionMenuView, int i, boolean z) {
        if (i != 1 || !z) {
            return 0;
        }
        boolean m21738h = C4865s.m21738h(this);
        int measuredWidth = m21738h ? getMeasuredWidth() : 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if ((childAt.getLayoutParams() instanceof Toolbar.C0201e) && (((Toolbar.C0201e) childAt.getLayoutParams()).f226a & 8388615) == 8388611) {
                measuredWidth = m21738h ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((m21738h ? actionMenuView.getRight() : actionMenuView.getLeft()) + (m21738h ? this.f18091m0 : -this.f18092n0));
    }

    /* renamed from: K0 */
    public void mo16299K0(int i) {
        if (i != 0) {
            this.f18086h0 = 0;
            getMenu().clear();
            mo1596x(i);
        }
    }

    /* renamed from: N0 */
    public void mo16300N0(int i, int i2) {
        this.f18086h0 = i2;
        this.f18087i0 = true;
        m20515I0(i, this.f18088j0);
        m20516J0(i);
        this.f18078W = i;
    }

    /* renamed from: O0 */
    boolean mo16301O0(int i) {
        float f = i;
        if (f != getTopEdgeTreatment().mo16347f()) {
            getTopEdgeTreatment().mo16352k(f);
            this.f18075T.invalidateSelf();
            return true;
        }
        return false;
    }

    public ColorStateList getBackgroundTint() {
        return this.f18075T.mo9291H();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0410b
    /* renamed from: getBehavior  reason: collision with other method in class */
    public Behavior mo33097getBehavior() {
        if (this.f18089k0 == null) {
            this.f18089k0 = new Behavior();
        }
        return this.f18089k0;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().mo16344c();
    }

    public int getFabAlignmentMode() {
        return this.f18078W;
    }

    public int getFabAnimationMode() {
        return this.f18079a0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().mo16345d();
    }

    /* renamed from: getFabCradleRoundedCornerRadius */
    public float m32975x4de8eff8() {
        return getTopEdgeTreatment().mo16346e();
    }

    public boolean getHideOnScroll() {
        return this.f18080b0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2592i.m12899f(this, this.f18075T);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m20555x0();
            m20518M0();
        }
        m20517L0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4671k)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4671k c4671k = (C4671k) parcelable;
        super.onRestoreInstanceState(c4671k.mo6138l());
        this.f18078W = c4671k.f18118c;
        this.f18088j0 = c4671k.f18119d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        C4671k c4671k = new C4671k(super.onSaveInstanceState());
        c4671k.f18118c = this.f18078W;
        c4671k.f18119d = this.f18088j0;
        return c4671k;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        C0474a.m2575o(this.f18075T, colorStateList);
    }

    public void setCradleVerticalOffset(float f) {
        if (f != getCradleVerticalOffset()) {
            getTopEdgeTreatment().mo16349h(f);
            this.f18075T.invalidateSelf();
            m20518M0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        this.f18075T.mo9302Z(f);
        mo33097getBehavior().mo16286G(this, this.f18075T.mo9287C() - this.f18075T.mo9286B());
    }

    public void setFabAlignmentMode(int i) {
        mo16300N0(i, 0);
    }

    public void setFabAnimationMode(int i) {
        this.f18079a0 = i;
    }

    public void setFabCradleMargin(float f) {
        if (f != getFabCradleMargin()) {
            getTopEdgeTreatment().mo16350i(f);
            this.f18075T.invalidateSelf();
        }
    }

    /* renamed from: setFabCradleRoundedCornerRadius */
    public void m32974x48d25304(float f) {
        if (f != m32975x4de8eff8()) {
            getTopEdgeTreatment().mo16351j(f);
            this.f18075T.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.f18080b0 = z;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    /* renamed from: y0 */
    protected void mo16318y0(int i, List<Animator> list) {
        FloatingActionButton m20511D0 = m20511D0();
        if (m20511D0 == null || m20511D0.mo17246m()) {
            return;
        }
        m20510C0();
        m20511D0.mo17244k(new C4664e(i));
    }
}
