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
import androidx.core.graphics.drawable.C0485a;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.C4962s;
import com.google.android.material.theme.p330a.C5108a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p006b.p028g.p038l.C1110e0;
import p006b.p028g.p038l.C1158w;
import p006b.p042i.p043a.AbstractC1179a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p170m.AbstractC2594k;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2634i;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.AbstractC0421b {

    /* renamed from: R */
    private static final int f18259R = C2582k.f11199s;

    /* renamed from: S */
    private final int f18260S;

    /* renamed from: T */
    private final C2630h f18261T;

    /* renamed from: U */
    private Animator f18262U;

    /* renamed from: V */
    private Animator f18263V;

    /* renamed from: W */
    private int f18264W;

    /* renamed from: a0 */
    private int f18265a0;

    /* renamed from: b0 */
    private boolean f18266b0;

    /* renamed from: c0 */
    private final boolean f18267c0;

    /* renamed from: d0 */
    private final boolean f18268d0;

    /* renamed from: e0 */
    private final boolean f18269e0;

    /* renamed from: f0 */
    private int f18270f0;

    /* renamed from: g0 */
    private ArrayList<AbstractC4765j> f18271g0;

    /* renamed from: h0 */
    private int f18272h0;

    /* renamed from: i0 */
    private boolean f18273i0;

    /* renamed from: j0 */
    private boolean f18274j0;

    /* renamed from: k0 */
    private Behavior f18275k0;

    /* renamed from: l0 */
    private int f18276l0;

    /* renamed from: m0 */
    private int f18277m0;

    /* renamed from: n0 */
    private int f18278n0;

    /* renamed from: o0 */
    AnimatorListenerAdapter f18279o0;

    /* renamed from: p0 */
    AbstractC2594k<FloatingActionButton> f18280p0;

    /* loaded from: classes.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: f */
        private WeakReference<BottomAppBar> f18282f;

        /* renamed from: g */
        private int f18283g;

        /* renamed from: h */
        private final View.OnLayoutChangeListener f18284h = new View$OnLayoutChangeListenerC4754a();

        /* renamed from: e */
        private final Rect f18281e = new Rect();

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$a */
        /* loaded from: classes.dex */
        class View$OnLayoutChangeListenerC4754a implements View.OnLayoutChangeListener {
            View$OnLayoutChangeListenerC4754a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f18282f.get();
                if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                floatingActionButton.m10525i(Behavior.this.f18281e);
                int height = Behavior.this.f18281e.height();
                bottomAppBar.m11287O0(height);
                CoordinatorLayout.C0425f c0425f = (CoordinatorLayout.C0425f) view.getLayoutParams();
                if (Behavior.this.f18283g != 0) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) c0425f).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(C2575d.f10977M) - ((floatingActionButton.getMeasuredHeight() - height) / 2));
                ((ViewGroup.MarginLayoutParams) c0425f).leftMargin = bottomAppBar.getLeftInset();
                ((ViewGroup.MarginLayoutParams) c0425f).rightMargin = bottomAppBar.getRightInset();
                if (C4962s.m10197h(floatingActionButton)) {
                    ((ViewGroup.MarginLayoutParams) c0425f).leftMargin += bottomAppBar.f18260S;
                } else {
                    ((ViewGroup.MarginLayoutParams) c0425f).rightMargin += bottomAppBar.f18260S;
                }
            }
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: M */
        public boolean mo9424l(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i) {
            this.f18282f = new WeakReference<>(bottomAppBar);
            View m11297E0 = bottomAppBar.m11297E0();
            if (m11297E0 != null && !C1158w.m22610S(m11297E0)) {
                CoordinatorLayout.C0425f c0425f = (CoordinatorLayout.C0425f) m11297E0.getLayoutParams();
                c0425f.f2653d = 49;
                this.f18283g = ((ViewGroup.MarginLayoutParams) c0425f).bottomMargin;
                if (m11297E0 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) m11297E0;
                    floatingActionButton.addOnLayoutChangeListener(this.f18284h);
                    bottomAppBar.m11249w0(floatingActionButton);
                }
                bottomAppBar.m11289M0();
            }
            coordinatorLayout.m25851M(bottomAppBar, i);
            return super.mo9424l(coordinatorLayout, bottomAppBar, i);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: N */
        public boolean mo11175A(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.mo11175A(coordinatorLayout, bottomAppBar, view, view2, i, i2);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$a */
    /* loaded from: classes.dex */
    class C4755a extends AnimatorListenerAdapter {
        C4755a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!BottomAppBar.this.f18273i0) {
                BottomAppBar bottomAppBar = BottomAppBar.this;
                bottomAppBar.m11293I0(bottomAppBar.f18264W, BottomAppBar.this.f18274j0);
            }
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$b */
    /* loaded from: classes.dex */
    class C4756b implements AbstractC2594k<FloatingActionButton> {
        C4756b() {
        }

        @Override // p063c.p120j.p121a.p168b.p170m.AbstractC2594k
        /* renamed from: c */
        public void mo11240a(FloatingActionButton floatingActionButton) {
            BottomAppBar.this.f18261T.m17590b0(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // p063c.p120j.p121a.p168b.p170m.AbstractC2594k
        /* renamed from: d */
        public void mo11239b(FloatingActionButton floatingActionButton) {
            float translationX = floatingActionButton.getTranslationX();
            if (BottomAppBar.this.getTopEdgeTreatment().m11226g() != translationX) {
                BottomAppBar.this.getTopEdgeTreatment().m11221l(translationX);
                BottomAppBar.this.f18261T.invalidateSelf();
            }
            float f = 0.0f;
            float max = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (BottomAppBar.this.getTopEdgeTreatment().m11230c() != max) {
                BottomAppBar.this.getTopEdgeTreatment().m11225h(max);
                BottomAppBar.this.f18261T.invalidateSelf();
            }
            C2630h c2630h = BottomAppBar.this.f18261T;
            if (floatingActionButton.getVisibility() == 0) {
                f = floatingActionButton.getScaleY();
            }
            c2630h.m17590b0(f);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$c */
    /* loaded from: classes.dex */
    class C4757c implements C4962s.AbstractC4966d {
        C4757c() {
        }

        @Override // com.google.android.material.internal.C4962s.AbstractC4966d
        /* renamed from: a */
        public C1110e0 mo10194a(View view, C1110e0 c1110e0, C4962s.C4967e c4967e) {
            boolean z;
            if (BottomAppBar.this.f18267c0) {
                BottomAppBar.this.f18276l0 = c1110e0.m22837e();
            }
            boolean z2 = true;
            boolean z3 = false;
            if (BottomAppBar.this.f18268d0) {
                z = BottomAppBar.this.f18278n0 != c1110e0.m22836f();
                BottomAppBar.this.f18278n0 = c1110e0.m22836f();
            } else {
                z = false;
            }
            if (BottomAppBar.this.f18269e0) {
                if (BottomAppBar.this.f18277m0 == c1110e0.m22835g()) {
                    z2 = false;
                }
                BottomAppBar.this.f18277m0 = c1110e0.m22835g();
                z3 = z2;
            }
            if (z || z3) {
                BottomAppBar.this.m11248x0();
                BottomAppBar.this.m11289M0();
                BottomAppBar.this.m11290L0();
            }
            return c1110e0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$d */
    /* loaded from: classes.dex */
    public class C4758d extends AnimatorListenerAdapter {
        C4758d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m11300B0();
            BottomAppBar.this.f18262U = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m11299C0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$e */
    /* loaded from: classes.dex */
    public class C4759e extends FloatingActionButton.AbstractC4891b {

        /* renamed from: a */
        final /* synthetic */ int f18290a;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$e$a */
        /* loaded from: classes.dex */
        class C4760a extends FloatingActionButton.AbstractC4891b {
            C4760a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC4891b
            /* renamed from: b */
            public void mo10500b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.m11300B0();
            }
        }

        C4759e(int i) {
            this.f18290a = i;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC4891b
        /* renamed from: a */
        public void mo10501a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.m11295G0(this.f18290a));
            floatingActionButton.m10516r(new C4760a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$f */
    /* loaded from: classes.dex */
    public class C4761f extends AnimatorListenerAdapter {
        C4761f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m11300B0();
            BottomAppBar.this.f18273i0 = false;
            BottomAppBar.this.f18263V = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m11299C0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$g */
    /* loaded from: classes.dex */
    public class C4762g extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f18294a;

        /* renamed from: b */
        final /* synthetic */ ActionMenuView f18295b;

        /* renamed from: c */
        final /* synthetic */ int f18296c;

        /* renamed from: d */
        final /* synthetic */ boolean f18297d;

        C4762g(ActionMenuView actionMenuView, int i, boolean z) {
            this.f18295b = actionMenuView;
            this.f18296c = i;
            this.f18297d = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f18294a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f18294a) {
                boolean z = BottomAppBar.this.f18272h0 != 0;
                BottomAppBar bottomAppBar = BottomAppBar.this;
                bottomAppBar.m11291K0(bottomAppBar.f18272h0);
                BottomAppBar.this.m11283Q0(this.f18295b, this.f18296c, this.f18297d, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$h */
    /* loaded from: classes.dex */
    public class RunnableC4763h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ActionMenuView f18299a;

        /* renamed from: b */
        final /* synthetic */ int f18300b;

        /* renamed from: c */
        final /* synthetic */ boolean f18301c;

        RunnableC4763h(ActionMenuView actionMenuView, int i, boolean z) {
            this.f18299a = actionMenuView;
            this.f18300b = i;
            this.f18301c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.f18299a;
            actionMenuView.setTranslationX(BottomAppBar.this.m11296F0(actionMenuView, this.f18300b, this.f18301c));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$i */
    /* loaded from: classes.dex */
    public class C4764i extends AnimatorListenerAdapter {
        C4764i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f18279o0.onAnimationStart(animator);
            FloatingActionButton m11298D0 = BottomAppBar.this.m11298D0();
            if (m11298D0 != null) {
                m11298D0.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$j */
    /* loaded from: classes.dex */
    public interface AbstractC4765j {
        /* renamed from: a */
        void m11236a(BottomAppBar bottomAppBar);

        /* renamed from: b */
        void m11235b(BottomAppBar bottomAppBar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$k */
    /* loaded from: classes.dex */
    public static class C4766k extends AbstractC1179a {
        public static final Parcelable.Creator<C4766k> CREATOR = new C4767a();

        /* renamed from: c */
        int f18304c;

        /* renamed from: d */
        boolean f18305d;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$k$a */
        /* loaded from: classes.dex */
        static class C4767a implements Parcelable.ClassLoaderCreator<C4766k> {
            C4767a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4766k createFromParcel(Parcel parcel) {
                return new C4766k(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4766k createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4766k(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4766k[] newArray(int i) {
                return new C4766k[i];
            }
        }

        public C4766k(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f18304c = parcel.readInt();
            this.f18305d = parcel.readInt() != 0;
        }

        public C4766k(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p006b.p042i.p043a.AbstractC1179a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f18304c);
            parcel.writeInt(this.f18305d ? 1 : 0);
        }
    }

    public BottomAppBar(Context context) {
        this(context, null, 0);
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10926d);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BottomAppBar(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r6), attributeSet, i);
        int i2 = f18259R;
        C2630h c2630h = new C2630h();
        this.f18261T = c2630h;
        this.f18270f0 = 0;
        this.f18272h0 = 0;
        this.f18273i0 = false;
        this.f18274j0 = true;
        this.f18279o0 = new C4755a();
        this.f18280p0 = new C4756b();
        Context context2 = getContext();
        TypedArray m10214h = C4956n.m10214h(context2, attributeSet, C2583l.f11402T, i, i2, new int[0]);
        ColorStateList m17653a = C2611c.m17653a(context2, m10214h, C2583l.f11412U);
        int dimensionPixelSize = m10214h.getDimensionPixelSize(C2583l.f11422V, 0);
        this.f18264W = m10214h.getInt(C2583l.f11432W, 0);
        this.f18265a0 = m10214h.getInt(C2583l.f11442X, 0);
        this.f18266b0 = m10214h.getBoolean(C2583l.f11484b0, false);
        this.f18267c0 = m10214h.getBoolean(C2583l.f11495c0, false);
        this.f18268d0 = m10214h.getBoolean(C2583l.f11506d0, false);
        this.f18269e0 = m10214h.getBoolean(C2583l.f11517e0, false);
        m10214h.recycle();
        this.f18260S = getResources().getDimensionPixelOffset(C2575d.f10976L);
        c2630h.setShapeAppearanceModel(C2638m.m17542a().m17516B(new C4768a(m10214h.getDimensionPixelOffset(C2583l.f11452Y, 0), m10214h.getDimensionPixelOffset(C2583l.f11462Z, 0), m10214h.getDimensionPixelOffset(C2583l.f11473a0, 0))).m17495m());
        c2630h.m17576i0(2);
        c2630h.m17586d0(Paint.Style.FILL);
        c2630h.m17603P(context2);
        setElevation(dimensionPixelSize);
        C0485a.m25575o(c2630h, m17653a);
        C1158w.m22566r0(this, c2630h);
        C4962s.m10204a(this, attributeSet, i, i2, new C4757c());
    }

    /* renamed from: A0 */
    private void m11301A0(int i, boolean z, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        Animator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        if (Math.abs(actionMenuView.getTranslationX() - m11296F0(actionMenuView, i, z)) <= 1.0f) {
            if (actionMenuView.getAlpha() >= 1.0f) {
                return;
            }
            list.add(ofFloat);
            return;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
        ofFloat2.addListener(new C4762g(actionMenuView, i, z));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(150L);
        animatorSet.playSequentially(ofFloat2, ofFloat);
        list.add(animatorSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B0 */
    public void m11300B0() {
        ArrayList<AbstractC4765j> arrayList;
        int i = this.f18270f0 - 1;
        this.f18270f0 = i;
        if (i != 0 || (arrayList = this.f18271g0) == null) {
            return;
        }
        Iterator<AbstractC4765j> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m11235b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C0 */
    public void m11299C0() {
        ArrayList<AbstractC4765j> arrayList;
        int i = this.f18270f0;
        this.f18270f0 = i + 1;
        if (i != 0 || (arrayList = this.f18271g0) == null) {
            return;
        }
        Iterator<AbstractC4765j> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m11236a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D0 */
    public FloatingActionButton m11298D0() {
        View m11297E0 = m11297E0();
        if (m11297E0 instanceof FloatingActionButton) {
            return (FloatingActionButton) m11297E0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View m11297E0() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).m25823w(this)) {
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
    public float m11295G0(int i) {
        boolean m10197h = C4962s.m10197h(this);
        int i2 = 1;
        if (i == 1) {
            int measuredWidth = (getMeasuredWidth() / 2) - (this.f18260S + (m10197h ? this.f18278n0 : this.f18277m0));
            if (m10197h) {
                i2 = -1;
            }
            return measuredWidth * i2;
        }
        return 0.0f;
    }

    /* renamed from: H0 */
    private boolean m11294H0() {
        FloatingActionButton m11298D0 = m11298D0();
        return m11298D0 != null && m11298D0.m10520n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I0 */
    public void m11293I0(int i, boolean z) {
        if (!C1158w.m22610S(this)) {
            this.f18273i0 = false;
            m11291K0(this.f18272h0);
            return;
        }
        Animator animator = this.f18263V;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m11294H0()) {
            i = 0;
            z = false;
        }
        m11301A0(i, z, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f18263V = animatorSet;
        animatorSet.addListener(new C4761f());
        this.f18263V.start();
    }

    /* renamed from: J0 */
    private void m11292J0(int i) {
        if (this.f18264W == i || !C1158w.m22610S(this)) {
            return;
        }
        Animator animator = this.f18262U;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f18265a0 == 1) {
            m11246z0(i, arrayList);
        } else {
            m11247y0(i, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f18262U = animatorSet;
        animatorSet.addListener(new C4758d());
        this.f18262U.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public void m11290L0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f18263V != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (!m11294H0()) {
            m11285P0(actionMenuView, 0, false);
        } else {
            m11285P0(actionMenuView, this.f18264W, this.f18274j0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public void m11289M0() {
        getTopEdgeTreatment().m11221l(getFabTranslationX());
        View m11297E0 = m11297E0();
        this.f18261T.m17590b0((!this.f18274j0 || !m11294H0()) ? 0.0f : 1.0f);
        if (m11297E0 != null) {
            m11297E0.setTranslationY(getFabTranslationY());
            m11297E0.setTranslationX(getFabTranslationX());
        }
    }

    /* renamed from: P0 */
    private void m11285P0(ActionMenuView actionMenuView, int i, boolean z) {
        m11283Q0(actionMenuView, i, z, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public void m11283Q0(ActionMenuView actionMenuView, int i, boolean z, boolean z2) {
        RunnableC4763h runnableC4763h = new RunnableC4763h(actionMenuView, i, z);
        if (z2) {
            actionMenuView.post(runnableC4763h);
        } else {
            runnableC4763h.run();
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
        return this.f18276l0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return m11295G0(this.f18264W);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().m11230c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f18278n0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f18277m0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C4768a getTopEdgeTreatment() {
        return (C4768a) this.f18261T.m17615D().m17527p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w0 */
    public void m11249w0(FloatingActionButton floatingActionButton) {
        floatingActionButton.m10531d(this.f18279o0);
        floatingActionButton.m10530e(new C4764i());
        floatingActionButton.m10529f(this.f18280p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x0 */
    public void m11248x0() {
        Animator animator = this.f18263V;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f18262U;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    /* renamed from: z0 */
    private void m11246z0(int i, List<Animator> list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m11298D0(), "translationX", m11295G0(i));
        ofFloat.setDuration(300L);
        list.add(ofFloat);
    }

    /* renamed from: F0 */
    protected int m11296F0(ActionMenuView actionMenuView, int i, boolean z) {
        if (i != 1 || !z) {
            return 0;
        }
        boolean m10197h = C4962s.m10197h(this);
        int measuredWidth = m10197h ? getMeasuredWidth() : 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if ((childAt.getLayoutParams() instanceof Toolbar.C0212e) && (((Toolbar.C0212e) childAt.getLayoutParams()).f226a & 8388615) == 8388611) {
                measuredWidth = m10197h ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((m10197h ? actionMenuView.getRight() : actionMenuView.getLeft()) + (m10197h ? this.f18277m0 : -this.f18278n0));
    }

    /* renamed from: K0 */
    public void m11291K0(int i) {
        if (i != 0) {
            this.f18272h0 = 0;
            getMenu().clear();
            m26867x(i);
        }
    }

    /* renamed from: N0 */
    public void m11288N0(int i, int i2) {
        this.f18272h0 = i2;
        this.f18273i0 = true;
        m11293I0(i, this.f18274j0);
        m11292J0(i);
        this.f18264W = i;
    }

    /* renamed from: O0 */
    boolean m11287O0(int i) {
        float f = i;
        if (f != getTopEdgeTreatment().m11227f()) {
            getTopEdgeTreatment().m11222k(f);
            this.f18261T.invalidateSelf();
            return true;
        }
        return false;
    }

    public ColorStateList getBackgroundTint() {
        return this.f18261T.m17611H();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0421b
    /* renamed from: getBehavior  reason: collision with other method in class */
    public Behavior mo27667getBehavior() {
        if (this.f18275k0 == null) {
            this.f18275k0 = new Behavior();
        }
        return this.f18275k0;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().m11230c();
    }

    public int getFabAlignmentMode() {
        return this.f18264W;
    }

    public int getFabAnimationMode() {
        return this.f18265a0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().m11229d();
    }

    /* renamed from: getFabCradleRoundedCornerRadius */
    public float m11266x4de8eff8() {
        return getTopEdgeTreatment().m11228e();
    }

    public boolean getHideOnScroll() {
        return this.f18266b0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2634i.m17546f(this, this.f18261T);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m11248x0();
            m11289M0();
        }
        m11290L0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4766k)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4766k c4766k = (C4766k) parcelable;
        super.onRestoreInstanceState(c4766k.m22495n());
        this.f18264W = c4766k.f18304c;
        this.f18274j0 = c4766k.f18305d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        C4766k c4766k = new C4766k(super.onSaveInstanceState());
        c4766k.f18304c = this.f18264W;
        c4766k.f18305d = this.f18274j0;
        return c4766k;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        C0485a.m25575o(this.f18261T, colorStateList);
    }

    public void setCradleVerticalOffset(float f) {
        if (f != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m11225h(f);
            this.f18261T.invalidateSelf();
            m11289M0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        this.f18261T.m17593Z(f);
        mo27667getBehavior().m11316G(this, this.f18261T.m17616C() - this.f18261T.m17617B());
    }

    public void setFabAlignmentMode(int i) {
        m11288N0(i, 0);
    }

    public void setFabAnimationMode(int i) {
        this.f18265a0 = i;
    }

    public void setFabCradleMargin(float f) {
        if (f != getFabCradleMargin()) {
            getTopEdgeTreatment().m11224i(f);
            this.f18261T.invalidateSelf();
        }
    }

    /* renamed from: setFabCradleRoundedCornerRadius */
    public void m11253x48d25304(float f) {
        if (f != m11266x4de8eff8()) {
            getTopEdgeTreatment().m11223j(f);
            this.f18261T.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.f18266b0 = z;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    /* renamed from: y0 */
    protected void m11247y0(int i, List<Animator> list) {
        FloatingActionButton m11298D0 = m11298D0();
        if (m11298D0 == null || m11298D0.m10521m()) {
            return;
        }
        m11299C0();
        m11298D0.m10523k(new C4759e(i));
    }
}
