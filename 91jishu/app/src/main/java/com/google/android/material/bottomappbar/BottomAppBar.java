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
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.C4889s;
import com.google.android.material.theme.p325a.C5035a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p006b.p028g.p038l.C1102e0;
import p006b.p028g.p038l.C1150w;
import p006b.p042i.p043a.AbstractC1171a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p168m.AbstractC2570k;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2610i;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.AbstractC0421b {

    /* renamed from: R */
    private static final int f18086R = C2558k.f11171s;

    /* renamed from: S */
    private final int f18087S;

    /* renamed from: T */
    private final C2606h f18088T;

    /* renamed from: U */
    private Animator f18089U;

    /* renamed from: V */
    private Animator f18090V;

    /* renamed from: W */
    private int f18091W;

    /* renamed from: a0 */
    private int f18092a0;

    /* renamed from: b0 */
    private boolean f18093b0;

    /* renamed from: c0 */
    private final boolean f18094c0;

    /* renamed from: d0 */
    private final boolean f18095d0;

    /* renamed from: e0 */
    private final boolean f18096e0;

    /* renamed from: f0 */
    private int f18097f0;

    /* renamed from: g0 */
    private ArrayList<AbstractC4692j> f18098g0;

    /* renamed from: h0 */
    private int f18099h0;

    /* renamed from: i0 */
    private boolean f18100i0;

    /* renamed from: j0 */
    private boolean f18101j0;

    /* renamed from: k0 */
    private Behavior f18102k0;

    /* renamed from: l0 */
    private int f18103l0;

    /* renamed from: m0 */
    private int f18104m0;

    /* renamed from: n0 */
    private int f18105n0;

    /* renamed from: o0 */
    AnimatorListenerAdapter f18106o0;

    /* renamed from: p0 */
    AbstractC2570k<FloatingActionButton> f18107p0;

    /* loaded from: classes.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: f */
        private WeakReference<BottomAppBar> f18109f;

        /* renamed from: g */
        private int f18110g;

        /* renamed from: h */
        private final View.OnLayoutChangeListener f18111h = new View$OnLayoutChangeListenerC4681a();

        /* renamed from: e */
        private final Rect f18108e = new Rect();

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$a */
        /* loaded from: classes.dex */
        class View$OnLayoutChangeListenerC4681a implements View.OnLayoutChangeListener {
            View$OnLayoutChangeListenerC4681a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f18109f.get();
                if (bottomAppBar == null || !(view instanceof FloatingActionButton)) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                floatingActionButton.m9615i(Behavior.this.f18108e);
                int height = Behavior.this.f18108e.height();
                bottomAppBar.m10377O0(height);
                CoordinatorLayout.C0425f c0425f = (CoordinatorLayout.C0425f) view.getLayoutParams();
                if (Behavior.this.f18110g != 0) {
                    return;
                }
                ((ViewGroup.MarginLayoutParams) c0425f).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(C2551d.f10949M) - ((floatingActionButton.getMeasuredHeight() - height) / 2));
                ((ViewGroup.MarginLayoutParams) c0425f).leftMargin = bottomAppBar.getLeftInset();
                ((ViewGroup.MarginLayoutParams) c0425f).rightMargin = bottomAppBar.getRightInset();
                if (C4889s.m9287h(floatingActionButton)) {
                    ((ViewGroup.MarginLayoutParams) c0425f).leftMargin += bottomAppBar.f18087S;
                } else {
                    ((ViewGroup.MarginLayoutParams) c0425f).rightMargin += bottomAppBar.f18087S;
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
        public boolean mo8514l(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i) {
            this.f18109f = new WeakReference<>(bottomAppBar);
            View m10387E0 = bottomAppBar.m10387E0();
            if (m10387E0 != null && !C1150w.m21565S(m10387E0)) {
                CoordinatorLayout.C0425f c0425f = (CoordinatorLayout.C0425f) m10387E0.getLayoutParams();
                c0425f.f2653d = 49;
                this.f18110g = ((ViewGroup.MarginLayoutParams) c0425f).bottomMargin;
                if (m10387E0 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) m10387E0;
                    floatingActionButton.addOnLayoutChangeListener(this.f18111h);
                    bottomAppBar.m10339w0(floatingActionButton);
                }
                bottomAppBar.m10379M0();
            }
            coordinatorLayout.m24816M(bottomAppBar, i);
            return super.mo8514l(coordinatorLayout, bottomAppBar, i);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: N */
        public boolean mo10265A(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.mo10265A(coordinatorLayout, bottomAppBar, view, view2, i, i2);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$a */
    /* loaded from: classes.dex */
    class C4682a extends AnimatorListenerAdapter {
        C4682a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!BottomAppBar.this.f18100i0) {
                BottomAppBar bottomAppBar = BottomAppBar.this;
                bottomAppBar.m10383I0(bottomAppBar.f18091W, BottomAppBar.this.f18101j0);
            }
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$b */
    /* loaded from: classes.dex */
    class C4683b implements AbstractC2570k<FloatingActionButton> {
        C4683b() {
        }

        @Override // p063c.p118i.p119a.p166b.p168m.AbstractC2570k
        /* renamed from: c */
        public void mo10330a(FloatingActionButton floatingActionButton) {
            BottomAppBar.this.f18088T.m16583b0(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // p063c.p118i.p119a.p166b.p168m.AbstractC2570k
        /* renamed from: d */
        public void mo10329b(FloatingActionButton floatingActionButton) {
            float translationX = floatingActionButton.getTranslationX();
            if (BottomAppBar.this.getTopEdgeTreatment().m10316g() != translationX) {
                BottomAppBar.this.getTopEdgeTreatment().m10311m(translationX);
                BottomAppBar.this.f18088T.invalidateSelf();
            }
            float f = 0.0f;
            float max = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (BottomAppBar.this.getTopEdgeTreatment().m10320c() != max) {
                BottomAppBar.this.getTopEdgeTreatment().m10315h(max);
                BottomAppBar.this.f18088T.invalidateSelf();
            }
            C2606h c2606h = BottomAppBar.this.f18088T;
            if (floatingActionButton.getVisibility() == 0) {
                f = floatingActionButton.getScaleY();
            }
            c2606h.m16583b0(f);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$c */
    /* loaded from: classes.dex */
    class C4684c implements C4889s.AbstractC4893d {
        C4684c() {
        }

        @Override // com.google.android.material.internal.C4889s.AbstractC4893d
        /* renamed from: a */
        public C1102e0 mo9284a(View view, C1102e0 c1102e0, C4889s.C4894e c4894e) {
            boolean z;
            if (BottomAppBar.this.f18094c0) {
                BottomAppBar.this.f18103l0 = c1102e0.m21792e();
            }
            boolean z2 = true;
            boolean z3 = false;
            if (BottomAppBar.this.f18095d0) {
                z = BottomAppBar.this.f18105n0 != c1102e0.m21791f();
                BottomAppBar.this.f18105n0 = c1102e0.m21791f();
            } else {
                z = false;
            }
            if (BottomAppBar.this.f18096e0) {
                if (BottomAppBar.this.f18104m0 == c1102e0.m21790g()) {
                    z2 = false;
                }
                BottomAppBar.this.f18104m0 = c1102e0.m21790g();
                z3 = z2;
            }
            if (z || z3) {
                BottomAppBar.this.m10338x0();
                BottomAppBar.this.m10379M0();
                BottomAppBar.this.m10380L0();
            }
            return c1102e0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$d */
    /* loaded from: classes.dex */
    public class C4685d extends AnimatorListenerAdapter {
        C4685d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m10390B0();
            BottomAppBar.this.f18089U = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m10389C0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$e */
    /* loaded from: classes.dex */
    public class C4686e extends FloatingActionButton.AbstractC4818b {

        /* renamed from: a */
        final /* synthetic */ int f18117a;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$e$a */
        /* loaded from: classes.dex */
        class C4687a extends FloatingActionButton.AbstractC4818b {
            C4687a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC4818b
            /* renamed from: b */
            public void mo9590b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.m10390B0();
            }
        }

        C4686e(int i) {
            this.f18117a = i;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC4818b
        /* renamed from: a */
        public void mo9591a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.m10385G0(this.f18117a));
            floatingActionButton.m9606r(new C4687a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$f */
    /* loaded from: classes.dex */
    public class C4688f extends AnimatorListenerAdapter {
        C4688f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m10390B0();
            BottomAppBar.this.f18100i0 = false;
            BottomAppBar.this.f18090V = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m10389C0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$g */
    /* loaded from: classes.dex */
    public class C4689g extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f18121a;

        /* renamed from: b */
        final /* synthetic */ ActionMenuView f18122b;

        /* renamed from: c */
        final /* synthetic */ int f18123c;

        /* renamed from: d */
        final /* synthetic */ boolean f18124d;

        C4689g(ActionMenuView actionMenuView, int i, boolean z) {
            this.f18122b = actionMenuView;
            this.f18123c = i;
            this.f18124d = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f18121a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f18121a) {
                boolean z = BottomAppBar.this.f18099h0 != 0;
                BottomAppBar bottomAppBar = BottomAppBar.this;
                bottomAppBar.m10381K0(bottomAppBar.f18099h0);
                BottomAppBar.this.m10373Q0(this.f18122b, this.f18123c, this.f18124d, z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$h */
    /* loaded from: classes.dex */
    public class RunnableC4690h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ActionMenuView f18126a;

        /* renamed from: b */
        final /* synthetic */ int f18127b;

        /* renamed from: c */
        final /* synthetic */ boolean f18128c;

        RunnableC4690h(ActionMenuView actionMenuView, int i, boolean z) {
            this.f18126a = actionMenuView;
            this.f18127b = i;
            this.f18128c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.f18126a;
            actionMenuView.setTranslationX(BottomAppBar.this.m10386F0(actionMenuView, this.f18127b, this.f18128c));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$i */
    /* loaded from: classes.dex */
    public class C4691i extends AnimatorListenerAdapter {
        C4691i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f18106o0.onAnimationStart(animator);
            FloatingActionButton m10388D0 = BottomAppBar.this.m10388D0();
            if (m10388D0 != null) {
                m10388D0.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$j */
    /* loaded from: classes.dex */
    public interface AbstractC4692j {
        /* renamed from: a */
        void m10326a(BottomAppBar bottomAppBar);

        /* renamed from: b */
        void m10325b(BottomAppBar bottomAppBar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$k */
    /* loaded from: classes.dex */
    public static class C4693k extends AbstractC1171a {
        public static final Parcelable.Creator<C4693k> CREATOR = new C4694a();

        /* renamed from: c */
        int f18131c;

        /* renamed from: d */
        boolean f18132d;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$k$a */
        /* loaded from: classes.dex */
        static class C4694a implements Parcelable.ClassLoaderCreator<C4693k> {
            C4694a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public C4693k createFromParcel(Parcel parcel) {
                return new C4693k(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public C4693k createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C4693k(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public C4693k[] newArray(int i) {
                return new C4693k[i];
            }
        }

        public C4693k(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f18131c = parcel.readInt();
            this.f18132d = parcel.readInt() != 0;
        }

        public C4693k(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // p006b.p042i.p043a.AbstractC1171a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f18131c);
            parcel.writeInt(this.f18132d ? 1 : 0);
        }
    }

    public BottomAppBar(Context context) {
        this(context, null, 0);
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10898d);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BottomAppBar(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r6), attributeSet, i);
        int i2 = f18086R;
        C2606h c2606h = new C2606h();
        this.f18088T = c2606h;
        this.f18097f0 = 0;
        this.f18099h0 = 0;
        this.f18100i0 = false;
        this.f18101j0 = true;
        this.f18106o0 = new C4682a();
        this.f18107p0 = new C4683b();
        Context context2 = getContext();
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, C2559l.f11374T, i, i2, new int[0]);
        ColorStateList m16646a = C2587c.m16646a(context2, m9304h, C2559l.f11384U);
        int dimensionPixelSize = m9304h.getDimensionPixelSize(C2559l.f11394V, 0);
        this.f18091W = m9304h.getInt(C2559l.f11404W, 0);
        this.f18092a0 = m9304h.getInt(C2559l.f11414X, 0);
        this.f18093b0 = m9304h.getBoolean(C2559l.f11456b0, false);
        this.f18094c0 = m9304h.getBoolean(C2559l.f11467c0, false);
        this.f18095d0 = m9304h.getBoolean(C2559l.f11478d0, false);
        this.f18096e0 = m9304h.getBoolean(C2559l.f11489e0, false);
        m9304h.recycle();
        this.f18087S = getResources().getDimensionPixelOffset(C2551d.f10948L);
        c2606h.setShapeAppearanceModel(C2614m.m16535a().m16509B(new C4695a(m9304h.getDimensionPixelOffset(C2559l.f11424Y, 0), m9304h.getDimensionPixelOffset(C2559l.f11434Z, 0), m9304h.getDimensionPixelOffset(C2559l.f11445a0, 0))).m16488m());
        c2606h.m16569i0(2);
        c2606h.m16579d0(Paint.Style.FILL);
        c2606h.m16596P(context2);
        setElevation(dimensionPixelSize);
        C0485a.m24540o(c2606h, m16646a);
        C1150w.m21521r0(this, c2606h);
        C4889s.m9294a(this, attributeSet, i, i2, new C4684c());
    }

    /* renamed from: A0 */
    private void m10391A0(int i, boolean z, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        Animator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        if (Math.abs(actionMenuView.getTranslationX() - m10386F0(actionMenuView, i, z)) <= 1.0f) {
            if (actionMenuView.getAlpha() >= 1.0f) {
                return;
            }
            list.add(ofFloat);
            return;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
        ofFloat2.addListener(new C4689g(actionMenuView, i, z));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(150L);
        animatorSet.playSequentially(ofFloat2, ofFloat);
        list.add(animatorSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B0 */
    public void m10390B0() {
        ArrayList<AbstractC4692j> arrayList;
        int i = this.f18097f0 - 1;
        this.f18097f0 = i;
        if (i != 0 || (arrayList = this.f18098g0) == null) {
            return;
        }
        Iterator<AbstractC4692j> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m10325b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C0 */
    public void m10389C0() {
        ArrayList<AbstractC4692j> arrayList;
        int i = this.f18097f0;
        this.f18097f0 = i + 1;
        if (i != 0 || (arrayList = this.f18098g0) == null) {
            return;
        }
        Iterator<AbstractC4692j> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m10326a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D0 */
    public FloatingActionButton m10388D0() {
        View m10387E0 = m10387E0();
        if (m10387E0 instanceof FloatingActionButton) {
            return (FloatingActionButton) m10387E0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View m10387E0() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).m24788w(this)) {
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
    public float m10385G0(int i) {
        boolean m9287h = C4889s.m9287h(this);
        int i2 = 1;
        if (i == 1) {
            int measuredWidth = (getMeasuredWidth() / 2) - (this.f18087S + (m9287h ? this.f18105n0 : this.f18104m0));
            if (m9287h) {
                i2 = -1;
            }
            return measuredWidth * i2;
        }
        return 0.0f;
    }

    /* renamed from: H0 */
    private boolean m10384H0() {
        FloatingActionButton m10388D0 = m10388D0();
        return m10388D0 != null && m10388D0.m9610n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I0 */
    public void m10383I0(int i, boolean z) {
        if (!C1150w.m21565S(this)) {
            this.f18100i0 = false;
            m10381K0(this.f18099h0);
            return;
        }
        Animator animator = this.f18090V;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m10384H0()) {
            i = 0;
            z = false;
        }
        m10391A0(i, z, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f18090V = animatorSet;
        animatorSet.addListener(new C4688f());
        this.f18090V.start();
    }

    /* renamed from: J0 */
    private void m10382J0(int i) {
        if (this.f18091W == i || !C1150w.m21565S(this)) {
            return;
        }
        Animator animator = this.f18089U;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f18092a0 == 1) {
            m10336z0(i, arrayList);
        } else {
            m10337y0(i, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f18089U = animatorSet;
        animatorSet.addListener(new C4685d());
        this.f18089U.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public void m10380L0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f18090V != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (!m10384H0()) {
            m10375P0(actionMenuView, 0, false);
        } else {
            m10375P0(actionMenuView, this.f18091W, this.f18101j0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public void m10379M0() {
        getTopEdgeTreatment().m10311m(getFabTranslationX());
        View m10387E0 = m10387E0();
        this.f18088T.m16583b0((!this.f18101j0 || !m10384H0()) ? 0.0f : 1.0f);
        if (m10387E0 != null) {
            m10387E0.setTranslationY(getFabTranslationY());
            m10387E0.setTranslationX(getFabTranslationX());
        }
    }

    /* renamed from: P0 */
    private void m10375P0(ActionMenuView actionMenuView, int i, boolean z) {
        m10373Q0(actionMenuView, i, z, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public void m10373Q0(ActionMenuView actionMenuView, int i, boolean z, boolean z2) {
        RunnableC4690h runnableC4690h = new RunnableC4690h(actionMenuView, i, z);
        if (z2) {
            actionMenuView.post(runnableC4690h);
        } else {
            runnableC4690h.run();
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
        return this.f18103l0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return m10385G0(this.f18091W);
    }

    private float getFabTranslationY() {
        return -getTopEdgeTreatment().m10320c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f18105n0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f18104m0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C4695a getTopEdgeTreatment() {
        return (C4695a) this.f18088T.m16608D().m16520p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w0 */
    public void m10339w0(FloatingActionButton floatingActionButton) {
        floatingActionButton.m9621d(this.f18106o0);
        floatingActionButton.m9620e(new C4691i());
        floatingActionButton.m9619f(this.f18107p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x0 */
    public void m10338x0() {
        Animator animator = this.f18090V;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f18089U;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    /* renamed from: z0 */
    private void m10336z0(int i, List<Animator> list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(m10388D0(), "translationX", m10385G0(i));
        ofFloat.setDuration(300L);
        list.add(ofFloat);
    }

    /* renamed from: F0 */
    protected int m10386F0(ActionMenuView actionMenuView, int i, boolean z) {
        if (i != 1 || !z) {
            return 0;
        }
        boolean m9287h = C4889s.m9287h(this);
        int measuredWidth = m9287h ? getMeasuredWidth() : 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if ((childAt.getLayoutParams() instanceof Toolbar.C0212e) && (((Toolbar.C0212e) childAt.getLayoutParams()).f226a & 8388615) == 8388611) {
                measuredWidth = m9287h ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        return measuredWidth - ((m9287h ? actionMenuView.getRight() : actionMenuView.getLeft()) + (m9287h ? this.f18104m0 : -this.f18105n0));
    }

    /* renamed from: K0 */
    public void m10381K0(int i) {
        if (i != 0) {
            this.f18099h0 = 0;
            getMenu().clear();
            m25832x(i);
        }
    }

    /* renamed from: N0 */
    public void m10378N0(int i, int i2) {
        this.f18099h0 = i2;
        this.f18100i0 = true;
        m10383I0(i, this.f18101j0);
        m10382J0(i);
        this.f18091W = i;
    }

    /* renamed from: O0 */
    boolean m10377O0(int i) {
        float f = i;
        if (f != getTopEdgeTreatment().m10317f()) {
            getTopEdgeTreatment().m10312k(f);
            this.f18088T.invalidateSelf();
            return true;
        }
        return false;
    }

    public ColorStateList getBackgroundTint() {
        return this.f18088T.m16604H();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0421b
    /* renamed from: getBehavior  reason: collision with other method in class */
    public Behavior mo26632getBehavior() {
        if (this.f18102k0 == null) {
            this.f18102k0 = new Behavior();
        }
        return this.f18102k0;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().m10320c();
    }

    public int getFabAlignmentMode() {
        return this.f18091W;
    }

    public int getFabAnimationMode() {
        return this.f18092a0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().m10319d();
    }

    /* renamed from: getFabCradleRoundedCornerRadius */
    public float m10356x4de8eff8() {
        return getTopEdgeTreatment().m10318e();
    }

    public boolean getHideOnScroll() {
        return this.f18093b0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2610i.m16539f(this, this.f18088T);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m10338x0();
            m10379M0();
        }
        m10380L0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C4693k)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C4693k c4693k = (C4693k) parcelable;
        super.onRestoreInstanceState(c4693k.m21450l());
        this.f18091W = c4693k.f18131c;
        this.f18101j0 = c4693k.f18132d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        C4693k c4693k = new C4693k(super.onSaveInstanceState());
        c4693k.f18131c = this.f18091W;
        c4693k.f18132d = this.f18101j0;
        return c4693k;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        C0485a.m24540o(this.f18088T, colorStateList);
    }

    public void setCradleVerticalOffset(float f) {
        if (f != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m10315h(f);
            this.f18088T.invalidateSelf();
            m10379M0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        this.f18088T.m16586Z(f);
        mo26632getBehavior().m10406G(this, this.f18088T.m16609C() - this.f18088T.m16610B());
    }

    public void setFabAlignmentMode(int i) {
        m10378N0(i, 0);
    }

    public void setFabAnimationMode(int i) {
        this.f18092a0 = i;
    }

    public void setFabCradleMargin(float f) {
        if (f != getFabCradleMargin()) {
            getTopEdgeTreatment().m10314i(f);
            this.f18088T.invalidateSelf();
        }
    }

    /* renamed from: setFabCradleRoundedCornerRadius */
    public void m10343x48d25304(float f) {
        if (f != m10356x4de8eff8()) {
            getTopEdgeTreatment().m10313j(f);
            this.f18088T.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.f18093b0 = z;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    /* renamed from: y0 */
    protected void m10337y0(int i, List<Animator> list) {
        FloatingActionButton m10388D0 = m10388D0();
        if (m10388D0 == null || m10388D0.m9611m()) {
            return;
        }
        m10389C0();
        m10388D0.m9613k(new C4686e(i));
    }
}
