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
import com.google.android.material.internal.C4829c;
import com.google.android.material.internal.C4859n;
import com.google.android.material.theme.p326a.C5011a;
import java.util.List;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2528a;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p168m.C2549h;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.AbstractC0410b {

    /* renamed from: s */
    private static final int f18606s = C2540k.f11136B;

    /* renamed from: t */
    static final Property<View, Float> f18607t = new C4784d(Float.class, "width");

    /* renamed from: u */
    static final Property<View, Float> f18608u = new C4785e(Float.class, "height");

    /* renamed from: v */
    static final Property<View, Float> f18609v = new C4786f(Float.class, "paddingStart");

    /* renamed from: w */
    static final Property<View, Float> f18610w = new C4787g(Float.class, "paddingEnd");

    /* renamed from: A */
    private final AbstractC4818f f18611A;

    /* renamed from: B */
    private final AbstractC4818f f18612B;

    /* renamed from: C */
    private final AbstractC4818f f18613C;

    /* renamed from: D */
    private final int f18614D;

    /* renamed from: G */
    private int f18615G;

    /* renamed from: H */
    private int f18616H;

    /* renamed from: I */
    private final CoordinatorLayout.AbstractC0411c<ExtendedFloatingActionButton> f18617I;

    /* renamed from: J */
    private boolean f18618J;

    /* renamed from: K */
    private boolean f18619K;

    /* renamed from: L */
    private boolean f18620L;

    /* renamed from: M */
    protected ColorStateList f18621M;

    /* renamed from: x */
    private int f18622x;

    /* renamed from: y */
    private final C4797a f18623y;

    /* renamed from: z */
    private final AbstractC4818f f18624z;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior */
    /* loaded from: classes.dex */
    public static class C7857x7eb6f299<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.AbstractC0411c<T> {

        /* renamed from: a */
        private Rect f18625a;

        /* renamed from: b */
        private AbstractC4790j f18626b;

        /* renamed from: c */
        private AbstractC4790j f18627c;

        /* renamed from: d */
        private boolean f18628d;

        /* renamed from: e */
        private boolean f18629e;

        public C7857x7eb6f299() {
            this.f18628d = false;
            this.f18629e = true;
        }

        public C7857x7eb6f299(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2541l.f11198C2);
            this.f18628d = obtainStyledAttributes.getBoolean(C2541l.f11209D2, false);
            this.f18629e = obtainStyledAttributes.getBoolean(C2541l.f11220E2, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: G */
        private static boolean m21319G(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0414f) {
                return ((CoordinatorLayout.C0414f) layoutParams).mo2581f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* renamed from: J */
        private boolean m21320J(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f18628d || this.f18629e) && ((CoordinatorLayout.C0414f) extendedFloatingActionButton.getLayoutParams()).mo2580e() == view.getId();
        }

        /* renamed from: L */
        private boolean m21321L(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m21320J(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f18625a == null) {
                this.f18625a = new Rect();
            }
            Rect rect = this.f18625a;
            C4829c.m21619a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.m32977xbdc95208()) {
                mo17188K(extendedFloatingActionButton);
                return true;
            }
            mo17184E(extendedFloatingActionButton);
            return true;
        }

        /* renamed from: M */
        private boolean m21322M(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m21320J(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0414f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                mo17188K(extendedFloatingActionButton);
                return true;
            }
            mo17184E(extendedFloatingActionButton);
            return true;
        }

        /* renamed from: E */
        protected void mo17184E(ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z = this.f18629e;
            extendedFloatingActionButton.m21300A(z ? extendedFloatingActionButton.f18611A : extendedFloatingActionButton.f18612B, z ? this.f18627c : this.f18626b);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: F */
        public boolean mo2548b(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, Rect rect) {
            return super.mo2548b(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: H */
        public boolean mo2554h(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m21321L(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            } else if (!m21319G(view)) {
                return false;
            } else {
                m21322M(view, extendedFloatingActionButton);
                return false;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: I */
        public boolean mo2558l(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, int i) {
            List<View> mo2537v = coordinatorLayout.mo2537v(extendedFloatingActionButton);
            int size = mo2537v.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = mo2537v.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m21319G(view) && m21322M(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else if (m21321L(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.mo2496M(extendedFloatingActionButton, i);
            return true;
        }

        /* renamed from: K */
        protected void mo17188K(ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z = this.f18629e;
            extendedFloatingActionButton.m21300A(z ? extendedFloatingActionButton.f18624z : extendedFloatingActionButton.f18613C, z ? this.f18627c : this.f18626b);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: g */
        public void mo2553g(CoordinatorLayout.C0414f c0414f) {
            if (c0414f.f2657h == 0) {
                c0414f.f2657h = 80;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a */
    /* loaded from: classes.dex */
    public class C4781a implements AbstractC4792l {
        C4781a() {
            ExtendedFloatingActionButton.this = r1;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4792l
        /* renamed from: a */
        public int mo17189a() {
            return (ExtendedFloatingActionButton.this.getMeasuredWidth() - (ExtendedFloatingActionButton.this.getCollapsedPadding() * 2)) + ExtendedFloatingActionButton.this.f18615G + ExtendedFloatingActionButton.this.f18616H;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4792l
        /* renamed from: b */
        public ViewGroup.LayoutParams mo17190b() {
            return new ViewGroup.LayoutParams(-2, -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4792l
        public int getHeight() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4792l
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.f18616H;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4792l
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.f18615G;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b */
    /* loaded from: classes.dex */
    public class C4782b implements AbstractC4792l {
        C4782b() {
            ExtendedFloatingActionButton.this = r1;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4792l
        /* renamed from: a */
        public int mo17189a() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4792l
        /* renamed from: b */
        public ViewGroup.LayoutParams mo17190b() {
            return new ViewGroup.LayoutParams(mo17189a(), getHeight());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4792l
        public int getHeight() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4792l
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4792l
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c */
    /* loaded from: classes.dex */
    public class C4783c extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f18632a;

        /* renamed from: b */
        final /* synthetic */ AbstractC4818f f18633b;

        /* renamed from: c */
        final /* synthetic */ AbstractC4790j f18634c;

        C4783c(AbstractC4818f abstractC4818f, AbstractC4790j abstractC4790j) {
            ExtendedFloatingActionButton.this = r1;
            this.f18633b = abstractC4818f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f18632a = true;
            this.f18633b.mo17220a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f18633b.mo17216f();
            if (!this.f18632a) {
                this.f18633b.mo17218j(this.f18634c);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f18633b.onAnimationStart(animator);
            this.f18632a = false;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$d */
    /* loaded from: classes.dex */
    static class C4784d extends Property<View, Float> {
        C4784d(Class cls, String str) {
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
    static class C4785e extends Property<View, Float> {
        C4785e(Class cls, String str) {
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
    static class C4786f extends Property<View, Float> {
        C4786f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(C1132w.m6259G(view));
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Float f) {
            C1132w.m6252C0(view, f.intValue(), view.getPaddingTop(), C1132w.m6257F(view), view.getPaddingBottom());
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$g */
    /* loaded from: classes.dex */
    static class C4787g extends Property<View, Float> {
        C4787g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(C1132w.m6257F(view));
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Float f) {
            C1132w.m6252C0(view, C1132w.m6259G(view), view.getPaddingTop(), f.intValue(), view.getPaddingBottom());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$h */
    /* loaded from: classes.dex */
    public class C4788h extends AbstractC4798b {

        /* renamed from: g */
        private final AbstractC4792l f18636g;

        /* renamed from: h */
        private final boolean f18637h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4788h(C4797a c4797a, AbstractC4792l abstractC4792l, boolean z) {
            super(r1, c4797a);
            ExtendedFloatingActionButton.this = r1;
            this.f18636g = abstractC4792l;
            this.f18637h = z;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: b */
        public int mo17213b() {
            return this.f18637h ? C2528a.f10837h : C2528a.f10836g;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: c */
        public void mo17214c() {
            ExtendedFloatingActionButton.this.f18618J = this.f18637h;
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.f18636g.mo17190b().width;
            layoutParams.height = this.f18636g.mo17190b().height;
            C1132w.m6252C0(ExtendedFloatingActionButton.this, this.f18636g.getPaddingStart(), ExtendedFloatingActionButton.this.getPaddingTop(), this.f18636g.getPaddingEnd(), ExtendedFloatingActionButton.this.getPaddingBottom());
            ExtendedFloatingActionButton.this.requestLayout();
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: e */
        public boolean mo17215e() {
            return this.f18637h == ExtendedFloatingActionButton.this.f18618J || ExtendedFloatingActionButton.this.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4798b, com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: f */
        public void mo17216f() {
            super.mo17216f();
            ExtendedFloatingActionButton.this.f18619K = false;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.f18636g.mo17190b().width;
            layoutParams.height = this.f18636g.mo17190b().height;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4798b, com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: h */
        public AnimatorSet mo17217h() {
            C2549h mo17304m = mo17304m();
            if (mo17304m.mo9187j("width")) {
                PropertyValuesHolder[] mo9183g = mo17304m.mo9183g("width");
                mo9183g[0].setFloatValues(ExtendedFloatingActionButton.this.getWidth(), this.f18636g.mo17189a());
                mo17304m.mo9189l("width", mo9183g);
            }
            if (mo17304m.mo9187j("height")) {
                PropertyValuesHolder[] mo9183g2 = mo17304m.mo9183g("height");
                mo9183g2[0].setFloatValues(ExtendedFloatingActionButton.this.getHeight(), this.f18636g.getHeight());
                mo17304m.mo9189l("height", mo9183g2);
            }
            if (mo17304m.mo9187j("paddingStart")) {
                PropertyValuesHolder[] mo9183g3 = mo17304m.mo9183g("paddingStart");
                mo9183g3[0].setFloatValues(C1132w.m6259G(ExtendedFloatingActionButton.this), this.f18636g.getPaddingStart());
                mo17304m.mo9189l("paddingStart", mo9183g3);
            }
            if (mo17304m.mo9187j("paddingEnd")) {
                PropertyValuesHolder[] mo9183g4 = mo17304m.mo9183g("paddingEnd");
                mo9183g4[0].setFloatValues(C1132w.m6257F(ExtendedFloatingActionButton.this), this.f18636g.getPaddingEnd());
                mo17304m.mo9189l("paddingEnd", mo9183g4);
            }
            if (mo17304m.mo9187j("labelOpacity")) {
                PropertyValuesHolder[] mo9183g5 = mo17304m.mo9183g("labelOpacity");
                boolean z = this.f18637h;
                float f = 0.0f;
                float f2 = z ? 0.0f : 1.0f;
                if (z) {
                    f = 1.0f;
                }
                mo9183g5[0].setFloatValues(f2, f);
                mo17304m.mo9189l("labelOpacity", mo9183g5);
            }
            return super.mo17303l(mo17304m);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: j */
        public void mo17218j(AbstractC4790j abstractC4790j) {
            if (abstractC4790j == null) {
                return;
            }
            boolean z = this.f18637h;
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4798b, com.google.android.material.floatingactionbutton.AbstractC4818f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.f18618J = this.f18637h;
            ExtendedFloatingActionButton.this.f18619K = true;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$i */
    /* loaded from: classes.dex */
    public class C4789i extends AbstractC4798b {

        /* renamed from: g */
        private boolean f18639g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4789i(C4797a c4797a) {
            super(r1, c4797a);
            ExtendedFloatingActionButton.this = r1;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4798b, com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: a */
        public void mo17220a() {
            super.mo17220a();
            this.f18639g = true;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: b */
        public int mo17213b() {
            return C2528a.f10838i;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: c */
        public void mo17214c() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: e */
        public boolean mo17215e() {
            return ExtendedFloatingActionButton.this.m21316y();
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4798b, com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: f */
        public void mo17216f() {
            super.mo17216f();
            ExtendedFloatingActionButton.this.f18622x = 0;
            if (!this.f18639g) {
                ExtendedFloatingActionButton.this.setVisibility(8);
            }
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: j */
        public void mo17218j(AbstractC4790j abstractC4790j) {
            if (abstractC4790j == null) {
                return;
            }
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4798b, com.google.android.material.floatingactionbutton.AbstractC4818f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f18639g = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f18622x = 1;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4790j {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$k */
    /* loaded from: classes.dex */
    public class C4791k extends AbstractC4798b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4791k(C4797a c4797a) {
            super(r1, c4797a);
            ExtendedFloatingActionButton.this = r1;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: b */
        public int mo17213b() {
            return C2528a.f10839j;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: c */
        public void mo17214c() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: e */
        public boolean mo17215e() {
            return ExtendedFloatingActionButton.this.m21317z();
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4798b, com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: f */
        public void mo17216f() {
            super.mo17216f();
            ExtendedFloatingActionButton.this.f18622x = 0;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4818f
        /* renamed from: j */
        public void mo17218j(AbstractC4790j abstractC4790j) {
            if (abstractC4790j == null) {
                return;
            }
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4798b, com.google.android.material.floatingactionbutton.AbstractC4818f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f18622x = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$l */
    /* loaded from: classes.dex */
    public interface AbstractC4792l {
        /* renamed from: a */
        int mo17189a();

        /* renamed from: b */
        ViewGroup.LayoutParams mo17190b();

        int getHeight();

        int getPaddingEnd();

        int getPaddingStart();
    }

    public ExtendedFloatingActionButton(Context context) {
        this(context, null);
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10911w);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r9), attributeSet, i);
        int i2 = f18606s;
        this.f18622x = 0;
        C4797a c4797a = new C4797a();
        this.f18623y = c4797a;
        C4791k c4791k = new C4791k(c4797a);
        this.f18612B = c4791k;
        C4789i c4789i = new C4789i(c4797a);
        this.f18613C = c4789i;
        this.f18618J = true;
        this.f18619K = false;
        this.f18620L = false;
        Context context2 = getContext();
        this.f18617I = new C7857x7eb6f299(context2, attributeSet);
        TypedArray m21717h = C4859n.m21717h(context2, attributeSet, C2541l.f11683w2, i, i2, new int[0]);
        C2549h m12656c = C2549h.m12656c(context2, m21717h, C2541l.f11176A2);
        C2549h m12656c2 = C2549h.m12656c(context2, m21717h, C2541l.f11716z2);
        C2549h m12656c3 = C2549h.m12656c(context2, m21717h, C2541l.f11705y2);
        C2549h m12656c4 = C2549h.m12656c(context2, m21717h, C2541l.f11187B2);
        this.f18614D = m21717h.getDimensionPixelSize(C2541l.f11694x2, -1);
        this.f18615G = C1132w.m6259G(this);
        this.f18616H = C1132w.m6257F(this);
        C4797a c4797a2 = new C4797a();
        C4788h c4788h = new C4788h(c4797a2, new C4781a(), true);
        this.f18611A = c4788h;
        C4788h c4788h2 = new C4788h(c4797a2, new C4782b(), false);
        this.f18624z = c4788h2;
        c4791k.mo17301g(m12656c);
        c4789i.mo17301g(m12656c2);
        c4788h.mo17301g(m12656c3);
        c4788h2.mo17301g(m12656c4);
        m21717h.recycle();
        setShapeAppearanceModel(C2596m.m12910g(context2, attributeSet, i, i2, C2596m.f11903a).mo9370m());
        m21301B();
    }

    /* renamed from: A */
    public void m21300A(AbstractC4818f abstractC4818f, AbstractC4790j abstractC4790j) {
        if (abstractC4818f.mo17215e()) {
            return;
        }
        if (!m21302C()) {
            abstractC4818f.mo17214c();
            abstractC4818f.mo17218j(abstractC4790j);
            return;
        }
        measure(0, 0);
        AnimatorSet mo17217h = abstractC4818f.mo17217h();
        mo17217h.addListener(new C4783c(abstractC4818f, abstractC4790j));
        for (Animator.AnimatorListener animatorListener : abstractC4818f.mo17302i()) {
            mo17217h.addListener(animatorListener);
        }
        mo17217h.start();
    }

    /* renamed from: B */
    private void m21301B() {
        this.f18621M = getTextColors();
    }

    /* renamed from: C */
    private boolean m21302C() {
        return (C1132w.m6283S(this) || (!m21317z() && this.f18620L)) && !isInEditMode();
    }

    /* renamed from: y */
    public boolean m21316y() {
        return getVisibility() == 0 ? this.f18622x == 1 : this.f18622x != 2;
    }

    /* renamed from: z */
    public boolean m21317z() {
        return getVisibility() != 0 ? this.f18622x == 2 : this.f18622x != 1;
    }

    /* renamed from: D */
    public void mo17163D(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0410b
    /* renamed from: getBehavior */
    public CoordinatorLayout.AbstractC0411c<ExtendedFloatingActionButton> mo33097getBehavior() {
        return this.f18617I;
    }

    int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    int getCollapsedSize() {
        int i = this.f18614D;
        return i < 0 ? (Math.min(C1132w.m6259G(this), C1132w.m6257F(this)) * 2) + getIconSize() : i;
    }

    public C2549h getExtendMotionSpec() {
        return this.f18611A.mo17300d();
    }

    public C2549h getHideMotionSpec() {
        return this.f18613C.mo17300d();
    }

    public C2549h getShowMotionSpec() {
        return this.f18612B.mo17300d();
    }

    public C2549h getShrinkMotionSpec() {
        return this.f18624z.mo17300d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f18618J || !TextUtils.isEmpty(getText()) || getIcon() == null) {
            return;
        }
        this.f18618J = false;
        this.f18624z.mo17214c();
    }

    public void setAnimateShowBeforeLayout(boolean z) {
        this.f18620L = z;
    }

    public void setExtendMotionSpec(C2549h c2549h) {
        this.f18611A.mo17301g(c2549h);
    }

    public void setExtendMotionSpecResource(int i) {
        setExtendMotionSpec(C2549h.m12657d(getContext(), i));
    }

    public void setExtended(boolean z) {
        if (this.f18618J == z) {
            return;
        }
        AbstractC4818f abstractC4818f = z ? this.f18611A : this.f18624z;
        if (abstractC4818f.mo17215e()) {
            return;
        }
        abstractC4818f.mo17214c();
    }

    public void setHideMotionSpec(C2549h c2549h) {
        this.f18613C.mo17301g(c2549h);
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(C2549h.m12657d(getContext(), i));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        if (!this.f18618J || this.f18619K) {
            return;
        }
        this.f18615G = C1132w.m6259G(this);
        this.f18616H = C1132w.m6257F(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        if (!this.f18618J || this.f18619K) {
            return;
        }
        this.f18615G = i;
        this.f18616H = i3;
    }

    public void setShowMotionSpec(C2549h c2549h) {
        this.f18612B.mo17301g(c2549h);
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(C2549h.m12657d(getContext(), i));
    }

    public void setShrinkMotionSpec(C2549h c2549h) {
        this.f18624z.mo17301g(c2549h);
    }

    public void setShrinkMotionSpecResource(int i) {
        setShrinkMotionSpec(C2549h.m12657d(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        m21301B();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        m21301B();
    }
}
