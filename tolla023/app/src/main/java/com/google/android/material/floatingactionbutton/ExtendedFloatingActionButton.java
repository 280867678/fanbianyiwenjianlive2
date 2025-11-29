package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.C4926c;
import com.google.android.material.internal.C4956n;
import com.google.android.material.theme.p330a.C5108a;
import java.util.List;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2570a;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p170m.C2591h;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.AbstractC0421b {

    /* renamed from: s */
    private static final int f18792s = C2582k.f11170B;

    /* renamed from: t */
    static final Property<View, Float> f18793t = new C4881d(Float.class, "width");

    /* renamed from: u */
    static final Property<View, Float> f18794u = new C4882e(Float.class, "height");

    /* renamed from: v */
    static final Property<View, Float> f18795v = new C4883f(Float.class, "paddingStart");

    /* renamed from: w */
    static final Property<View, Float> f18796w = new C4884g(Float.class, "paddingEnd");

    /* renamed from: A */
    private final AbstractC4915f f18797A;

    /* renamed from: B */
    private final AbstractC4915f f18798B;

    /* renamed from: C */
    private final AbstractC4915f f18799C;

    /* renamed from: D */
    private final int f18800D;

    /* renamed from: G */
    private int f18801G;

    /* renamed from: H */
    private int f18802H;

    /* renamed from: I */
    private final CoordinatorLayout.AbstractC0422c<ExtendedFloatingActionButton> f18803I;

    /* renamed from: J */
    private boolean f18804J;

    /* renamed from: K */
    private boolean f18805K;

    /* renamed from: L */
    private boolean f18806L;

    /* renamed from: M */
    protected ColorStateList f18807M;

    /* renamed from: x */
    private int f18808x;

    /* renamed from: y */
    private final C4894a f18809y;

    /* renamed from: z */
    private final AbstractC4915f f18810z;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior */
    /* loaded from: classes.dex */
    public static class C4877x7eb6f299<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.AbstractC0422c<T> {

        /* renamed from: a */
        private Rect f18811a;

        /* renamed from: b */
        private AbstractC4887j f18812b;

        /* renamed from: c */
        private AbstractC4887j f18813c;

        /* renamed from: d */
        private boolean f18814d;

        /* renamed from: e */
        private boolean f18815e;

        public C4877x7eb6f299() {
            this.f18814d = false;
            this.f18815e = true;
        }

        public C4877x7eb6f299(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2583l.f11232C2);
            this.f18814d = obtainStyledAttributes.getBoolean(C2583l.f11243D2, false);
            this.f18815e = obtainStyledAttributes.getBoolean(C2583l.f11254E2, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: G */
        private static boolean m10550G(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0425f) {
                return ((CoordinatorLayout.C0425f) layoutParams).m25802f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* renamed from: J */
        private boolean m10547J(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f18814d || this.f18815e) && ((CoordinatorLayout.C0425f) extendedFloatingActionButton.getLayoutParams()).m25803e() == view.getId();
        }

        /* renamed from: L */
        private boolean m10545L(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m10547J(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f18811a == null) {
                this.f18811a = new Rect();
            }
            Rect rect = this.f18811a;
            C4926c.m10311a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.m11431xbdc95208()) {
                m10546K(extendedFloatingActionButton);
                return true;
            }
            m10552E(extendedFloatingActionButton);
            return true;
        }

        /* renamed from: M */
        private boolean m10544M(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m10547J(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0425f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                m10546K(extendedFloatingActionButton);
                return true;
            }
            m10552E(extendedFloatingActionButton);
            return true;
        }

        /* renamed from: E */
        protected void m10552E(ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z = this.f18815e;
            extendedFloatingActionButton.m10571A(z ? extendedFloatingActionButton.f18797A : extendedFloatingActionButton.f18798B, z ? this.f18813c : this.f18812b);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: F */
        public boolean mo10505b(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, Rect rect) {
            return super.mo10505b(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: H */
        public boolean mo9425h(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m10545L(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            } else if (!m10550G(view)) {
                return false;
            } else {
                m10544M(view, extendedFloatingActionButton);
                return false;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: I */
        public boolean mo9424l(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, int i) {
            List<View> m25824v = coordinatorLayout.m25824v(extendedFloatingActionButton);
            int size = m25824v.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = m25824v.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m10550G(view) && m10544M(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else if (m10545L(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m25851M(extendedFloatingActionButton, i);
            return true;
        }

        /* renamed from: K */
        protected void m10546K(ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z = this.f18815e;
            extendedFloatingActionButton.m10571A(z ? extendedFloatingActionButton.f18810z : extendedFloatingActionButton.f18799C, z ? this.f18813c : this.f18812b);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: g */
        public void mo9401g(CoordinatorLayout.C0425f c0425f) {
            if (c0425f.f2657h == 0) {
                c0425f.f2657h = 80;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a */
    /* loaded from: classes.dex */
    public class C4878a implements AbstractC4889l {
        C4878a() {
            ExtendedFloatingActionButton.this = r1;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4889l
        /* renamed from: a */
        public int mo10535a() {
            return (ExtendedFloatingActionButton.this.getMeasuredWidth() - (ExtendedFloatingActionButton.this.getCollapsedPadding() * 2)) + ExtendedFloatingActionButton.this.f18801G + ExtendedFloatingActionButton.this.f18802H;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4889l
        /* renamed from: b */
        public ViewGroup.LayoutParams mo10534b() {
            return new ViewGroup.LayoutParams(-2, -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4889l
        public int getHeight() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4889l
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.f18802H;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4889l
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.f18801G;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b */
    /* loaded from: classes.dex */
    public class C4879b implements AbstractC4889l {
        C4879b() {
            ExtendedFloatingActionButton.this = r1;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4889l
        /* renamed from: a */
        public int mo10535a() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4889l
        /* renamed from: b */
        public ViewGroup.LayoutParams mo10534b() {
            return new ViewGroup.LayoutParams(mo10535a(), getHeight());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4889l
        public int getHeight() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4889l
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4889l
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c */
    /* loaded from: classes.dex */
    public class C4880c extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f18818a;

        /* renamed from: b */
        final /* synthetic */ AbstractC4915f f18819b;

        /* renamed from: c */
        final /* synthetic */ AbstractC4887j f18820c;

        C4880c(AbstractC4915f abstractC4915f, AbstractC4887j abstractC4887j) {
            ExtendedFloatingActionButton.this = r1;
            this.f18819b = abstractC4915f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f18818a = true;
            this.f18819b.mo10413a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f18819b.mo10408f();
            if (!this.f18818a) {
                this.f18819b.mo10404j(this.f18820c);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f18819b.onAnimationStart(animator);
            this.f18818a = false;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$d */
    /* loaded from: classes.dex */
    static class C4881d extends Property<View, Float> {
        C4881d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Float f) {
            view.getLayoutParams().width = f.intValue();
            view.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$e */
    /* loaded from: classes.dex */
    static class C4882e extends Property<View, Float> {
        C4882e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Float f) {
            view.getLayoutParams().height = f.intValue();
            view.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$f */
    /* loaded from: classes.dex */
    static class C4883f extends Property<View, Float> {
        C4883f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(C1158w.m22634G(view));
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Float f) {
            C1158w.m22641C0(view, f.intValue(), view.getPaddingTop(), C1158w.m22636F(view), view.getPaddingBottom());
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$g */
    /* loaded from: classes.dex */
    static class C4884g extends Property<View, Float> {
        C4884g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(C1158w.m22636F(view));
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Float f) {
            C1158w.m22641C0(view, C1158w.m22634G(view), view.getPaddingTop(), f.intValue(), view.getPaddingBottom());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$h */
    /* loaded from: classes.dex */
    public class C4885h extends AbstractC4895b {

        /* renamed from: g */
        private final AbstractC4889l f18822g;

        /* renamed from: h */
        private final boolean f18823h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4885h(C4894a c4894a, AbstractC4889l abstractC4889l, boolean z) {
            super(r1, c4894a);
            ExtendedFloatingActionButton.this = r1;
            this.f18822g = abstractC4889l;
            this.f18823h = z;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: b */
        public int mo10412b() {
            return this.f18823h ? C2570a.f10871h : C2570a.f10870g;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: c */
        public void mo10411c() {
            ExtendedFloatingActionButton.this.f18804J = this.f18823h;
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.f18822g.mo10534b().width;
            layoutParams.height = this.f18822g.mo10534b().height;
            C1158w.m22641C0(ExtendedFloatingActionButton.this, this.f18822g.getPaddingStart(), ExtendedFloatingActionButton.this.getPaddingTop(), this.f18822g.getPaddingEnd(), ExtendedFloatingActionButton.this.getPaddingBottom());
            ExtendedFloatingActionButton.this.requestLayout();
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: e */
        public boolean mo10409e() {
            return this.f18823h == ExtendedFloatingActionButton.this.f18804J || ExtendedFloatingActionButton.this.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4895b, com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: f */
        public void mo10408f() {
            super.mo10408f();
            ExtendedFloatingActionButton.this.f18805K = false;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.f18822g.mo10534b().width;
            layoutParams.height = this.f18822g.mo10534b().height;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4895b, com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: h */
        public AnimatorSet mo10406h() {
            C2591h m10491m = m10491m();
            if (m10491m.m17757j("width")) {
                PropertyValuesHolder[] m17760g = m10491m.m17760g("width");
                m17760g[0].setFloatValues(ExtendedFloatingActionButton.this.getWidth(), this.f18822g.mo10535a());
                m10491m.m17755l("width", m17760g);
            }
            if (m10491m.m17757j("height")) {
                PropertyValuesHolder[] m17760g2 = m10491m.m17760g("height");
                m17760g2[0].setFloatValues(ExtendedFloatingActionButton.this.getHeight(), this.f18822g.getHeight());
                m10491m.m17755l("height", m17760g2);
            }
            if (m10491m.m17757j("paddingStart")) {
                PropertyValuesHolder[] m17760g3 = m10491m.m17760g("paddingStart");
                m17760g3[0].setFloatValues(C1158w.m22634G(ExtendedFloatingActionButton.this), this.f18822g.getPaddingStart());
                m10491m.m17755l("paddingStart", m17760g3);
            }
            if (m10491m.m17757j("paddingEnd")) {
                PropertyValuesHolder[] m17760g4 = m10491m.m17760g("paddingEnd");
                m17760g4[0].setFloatValues(C1158w.m22636F(ExtendedFloatingActionButton.this), this.f18822g.getPaddingEnd());
                m10491m.m17755l("paddingEnd", m17760g4);
            }
            if (m10491m.m17757j("labelOpacity")) {
                PropertyValuesHolder[] m17760g5 = m10491m.m17760g("labelOpacity");
                boolean z = this.f18823h;
                float f = 0.0f;
                float f2 = z ? 0.0f : 1.0f;
                if (z) {
                    f = 1.0f;
                }
                m17760g5[0].setFloatValues(f2, f);
                m10491m.m17755l("labelOpacity", m17760g5);
            }
            return super.m10492l(m10491m);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: j */
        public void mo10404j(AbstractC4887j abstractC4887j) {
            if (abstractC4887j == null) {
                return;
            }
            boolean z = this.f18823h;
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4895b, com.google.android.material.floatingactionbutton.AbstractC4915f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.f18804J = this.f18823h;
            ExtendedFloatingActionButton.this.f18805K = true;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$i */
    /* loaded from: classes.dex */
    public class C4886i extends AbstractC4895b {

        /* renamed from: g */
        private boolean f18825g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4886i(C4894a c4894a) {
            super(r1, c4894a);
            ExtendedFloatingActionButton.this = r1;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4895b, com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: a */
        public void mo10413a() {
            super.mo10413a();
            this.f18825g = true;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: b */
        public int mo10412b() {
            return C2570a.f10872i;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: c */
        public void mo10411c() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: e */
        public boolean mo10409e() {
            return ExtendedFloatingActionButton.this.m10554y();
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4895b, com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: f */
        public void mo10408f() {
            super.mo10408f();
            ExtendedFloatingActionButton.this.f18808x = 0;
            if (!this.f18825g) {
                ExtendedFloatingActionButton.this.setVisibility(8);
            }
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: j */
        public void mo10404j(AbstractC4887j abstractC4887j) {
            if (abstractC4887j == null) {
                return;
            }
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4895b, com.google.android.material.floatingactionbutton.AbstractC4915f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f18825g = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f18808x = 1;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4887j {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$k */
    /* loaded from: classes.dex */
    public class C4888k extends AbstractC4895b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4888k(C4894a c4894a) {
            super(r1, c4894a);
            ExtendedFloatingActionButton.this = r1;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: b */
        public int mo10412b() {
            return C2570a.f10873j;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: c */
        public void mo10411c() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: e */
        public boolean mo10409e() {
            return ExtendedFloatingActionButton.this.m10553z();
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4895b, com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: f */
        public void mo10408f() {
            super.mo10408f();
            ExtendedFloatingActionButton.this.f18808x = 0;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4915f
        /* renamed from: j */
        public void mo10404j(AbstractC4887j abstractC4887j) {
            if (abstractC4887j == null) {
                return;
            }
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4895b, com.google.android.material.floatingactionbutton.AbstractC4915f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f18808x = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$l */
    /* loaded from: classes.dex */
    public interface AbstractC4889l {
        /* renamed from: a */
        int mo10535a();

        /* renamed from: b */
        ViewGroup.LayoutParams mo10534b();

        int getHeight();

        int getPaddingEnd();

        int getPaddingStart();
    }

    public ExtendedFloatingActionButton(Context context) {
        this(context, null);
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10945w);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r9), attributeSet, i);
        int i2 = f18792s;
        this.f18808x = 0;
        C4894a c4894a = new C4894a();
        this.f18809y = c4894a;
        C4888k c4888k = new C4888k(c4894a);
        this.f18798B = c4888k;
        C4886i c4886i = new C4886i(c4894a);
        this.f18799C = c4886i;
        this.f18804J = true;
        this.f18805K = false;
        this.f18806L = false;
        Context context2 = getContext();
        this.f18803I = new C4877x7eb6f299(context2, attributeSet);
        TypedArray m10214h = C4956n.m10214h(context2, attributeSet, C2583l.f11717w2, i, i2, new int[0]);
        C2591h m17764c = C2591h.m17764c(context2, m10214h, C2583l.f11210A2);
        C2591h m17764c2 = C2591h.m17764c(context2, m10214h, C2583l.f11750z2);
        C2591h m17764c3 = C2591h.m17764c(context2, m10214h, C2583l.f11739y2);
        C2591h m17764c4 = C2591h.m17764c(context2, m10214h, C2583l.f11221B2);
        this.f18800D = m10214h.getDimensionPixelSize(C2583l.f11728x2, -1);
        this.f18801G = C1158w.m22634G(this);
        this.f18802H = C1158w.m22636F(this);
        C4894a c4894a2 = new C4894a();
        C4885h c4885h = new C4885h(c4894a2, new C4878a(), true);
        this.f18797A = c4885h;
        C4885h c4885h2 = new C4885h(c4894a2, new C4879b(), false);
        this.f18810z = c4885h2;
        c4888k.mo10407g(m17764c);
        c4886i.mo10407g(m17764c2);
        c4885h.mo10407g(m17764c3);
        c4885h2.mo10407g(m17764c4);
        m10214h.recycle();
        setShapeAppearanceModel(C2638m.m17536g(context2, attributeSet, i, i2, C2638m.f11937a).m17495m());
        m10570B();
    }

    /* renamed from: A */
    public void m10571A(AbstractC4915f abstractC4915f, AbstractC4887j abstractC4887j) {
        if (abstractC4915f.mo10409e()) {
            return;
        }
        if (!m10569C()) {
            abstractC4915f.mo10411c();
            abstractC4915f.mo10404j(abstractC4887j);
            return;
        }
        measure(0, 0);
        AnimatorSet mo10406h = abstractC4915f.mo10406h();
        mo10406h.addListener(new C4880c(abstractC4915f, abstractC4887j));
        for (Animator.AnimatorListener animatorListener : abstractC4915f.mo10405i()) {
            mo10406h.addListener(animatorListener);
        }
        mo10406h.start();
    }

    /* renamed from: B */
    private void m10570B() {
        this.f18807M = getTextColors();
    }

    /* renamed from: C */
    private boolean m10569C() {
        return (C1158w.m22610S(this) || (!m10553z() && this.f18806L)) && !isInEditMode();
    }

    /* renamed from: y */
    public boolean m10554y() {
        return getVisibility() == 0 ? this.f18808x == 1 : this.f18808x != 2;
    }

    /* renamed from: z */
    public boolean m10553z() {
        return getVisibility() != 0 ? this.f18808x == 2 : this.f18808x != 1;
    }

    /* renamed from: D */
    public void m10568D(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0421b
    /* renamed from: getBehavior */
    public CoordinatorLayout.AbstractC0422c<ExtendedFloatingActionButton> mo27667getBehavior() {
        return this.f18803I;
    }

    int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    int getCollapsedSize() {
        int i = this.f18800D;
        return i < 0 ? (Math.min(C1158w.m22634G(this), C1158w.m22636F(this)) * 2) + getIconSize() : i;
    }

    public C2591h getExtendMotionSpec() {
        return this.f18797A.mo10410d();
    }

    public C2591h getHideMotionSpec() {
        return this.f18799C.mo10410d();
    }

    public C2591h getShowMotionSpec() {
        return this.f18798B.mo10410d();
    }

    public C2591h getShrinkMotionSpec() {
        return this.f18810z.mo10410d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f18804J || !TextUtils.isEmpty(getText()) || getIcon() == null) {
            return;
        }
        this.f18804J = false;
        this.f18810z.mo10411c();
    }

    public void setAnimateShowBeforeLayout(boolean z) {
        this.f18806L = z;
    }

    public void setExtendMotionSpec(C2591h c2591h) {
        this.f18797A.mo10407g(c2591h);
    }

    public void setExtendMotionSpecResource(int i) {
        setExtendMotionSpec(C2591h.m17763d(getContext(), i));
    }

    public void setExtended(boolean z) {
        if (this.f18804J == z) {
            return;
        }
        AbstractC4915f abstractC4915f = z ? this.f18797A : this.f18810z;
        if (abstractC4915f.mo10409e()) {
            return;
        }
        abstractC4915f.mo10411c();
    }

    public void setHideMotionSpec(C2591h c2591h) {
        this.f18799C.mo10407g(c2591h);
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(C2591h.m17763d(getContext(), i));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        if (!this.f18804J || this.f18805K) {
            return;
        }
        this.f18801G = C1158w.m22634G(this);
        this.f18802H = C1158w.m22636F(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        if (!this.f18804J || this.f18805K) {
            return;
        }
        this.f18801G = i;
        this.f18802H = i3;
    }

    public void setShowMotionSpec(C2591h c2591h) {
        this.f18798B.mo10407g(c2591h);
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(C2591h.m17763d(getContext(), i));
    }

    public void setShrinkMotionSpec(C2591h c2591h) {
        this.f18810z.mo10407g(c2591h);
    }

    public void setShrinkMotionSpecResource(int i) {
        setShrinkMotionSpec(C2591h.m17763d(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        m10570B();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        m10570B();
    }
}
