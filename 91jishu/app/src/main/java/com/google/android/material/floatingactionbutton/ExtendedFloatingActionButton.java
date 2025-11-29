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
import com.google.android.material.internal.C4853c;
import com.google.android.material.internal.C4883n;
import com.google.android.material.theme.p325a.C5035a;
import java.util.List;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2546a;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p168m.C2567h;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.AbstractC0421b {

    /* renamed from: s */
    private static final int f18619s = C2558k.f11142B;

    /* renamed from: t */
    static final Property<View, Float> f18620t = new C4808d(Float.class, "width");

    /* renamed from: u */
    static final Property<View, Float> f18621u = new C4809e(Float.class, "height");

    /* renamed from: v */
    static final Property<View, Float> f18622v = new C4810f(Float.class, "paddingStart");

    /* renamed from: w */
    static final Property<View, Float> f18623w = new C4811g(Float.class, "paddingEnd");

    /* renamed from: A */
    private final AbstractC4842f f18624A;

    /* renamed from: B */
    private final AbstractC4842f f18625B;

    /* renamed from: C */
    private final AbstractC4842f f18626C;

    /* renamed from: D */
    private final int f18627D;

    /* renamed from: G */
    private int f18628G;

    /* renamed from: H */
    private int f18629H;

    /* renamed from: I */
    private final CoordinatorLayout.AbstractC0422c<ExtendedFloatingActionButton> f18630I;

    /* renamed from: J */
    private boolean f18631J;

    /* renamed from: K */
    private boolean f18632K;

    /* renamed from: L */
    private boolean f18633L;

    /* renamed from: M */
    protected ColorStateList f18634M;

    /* renamed from: x */
    private int f18635x;

    /* renamed from: y */
    private final C4821a f18636y;

    /* renamed from: z */
    private final AbstractC4842f f18637z;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior */
    /* loaded from: classes.dex */
    public static class C4804x7eb6f299<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.AbstractC0422c<T> {

        /* renamed from: a */
        private Rect f18638a;

        /* renamed from: b */
        private AbstractC4814j f18639b;

        /* renamed from: c */
        private AbstractC4814j f18640c;

        /* renamed from: d */
        private boolean f18641d;

        /* renamed from: e */
        private boolean f18642e;

        public C4804x7eb6f299() {
            this.f18641d = false;
            this.f18642e = true;
        }

        public C4804x7eb6f299(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2559l.f11204C2);
            this.f18641d = obtainStyledAttributes.getBoolean(C2559l.f11215D2, false);
            this.f18642e = obtainStyledAttributes.getBoolean(C2559l.f11226E2, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: G */
        private static boolean m9640G(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0425f) {
                return ((CoordinatorLayout.C0425f) layoutParams).m24767f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* renamed from: J */
        private boolean m9637J(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f18641d || this.f18642e) && ((CoordinatorLayout.C0425f) extendedFloatingActionButton.getLayoutParams()).m24768e() == view.getId();
        }

        /* renamed from: L */
        private boolean m9635L(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m9637J(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f18638a == null) {
                this.f18638a = new Rect();
            }
            Rect rect = this.f18638a;
            C4853c.m9401a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.m10521xbdc95208()) {
                m9636K(extendedFloatingActionButton);
                return true;
            }
            m9642E(extendedFloatingActionButton);
            return true;
        }

        /* renamed from: M */
        private boolean m9634M(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m9637J(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0425f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                m9636K(extendedFloatingActionButton);
                return true;
            }
            m9642E(extendedFloatingActionButton);
            return true;
        }

        /* renamed from: E */
        protected void m9642E(ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z = this.f18642e;
            extendedFloatingActionButton.m9661A(z ? extendedFloatingActionButton.f18624A : extendedFloatingActionButton.f18625B, z ? this.f18640c : this.f18639b);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: F */
        public boolean mo9595b(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, Rect rect) {
            return super.mo9595b(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: H */
        public boolean mo8515h(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m9635L(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            } else if (!m9640G(view)) {
                return false;
            } else {
                m9634M(view, extendedFloatingActionButton);
                return false;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: I */
        public boolean mo8514l(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, int i) {
            List<View> m24789v = coordinatorLayout.m24789v(extendedFloatingActionButton);
            int size = m24789v.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = m24789v.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m9640G(view) && m9634M(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else if (m9635L(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m24816M(extendedFloatingActionButton, i);
            return true;
        }

        /* renamed from: K */
        protected void m9636K(ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z = this.f18642e;
            extendedFloatingActionButton.m9661A(z ? extendedFloatingActionButton.f18637z : extendedFloatingActionButton.f18626C, z ? this.f18640c : this.f18639b);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: g */
        public void mo8491g(CoordinatorLayout.C0425f c0425f) {
            if (c0425f.f2657h == 0) {
                c0425f.f2657h = 80;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a */
    /* loaded from: classes.dex */
    public class C4805a implements AbstractC4816l {
        C4805a() {
            ExtendedFloatingActionButton.this = r1;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4816l
        /* renamed from: a */
        public int mo9625a() {
            return (ExtendedFloatingActionButton.this.getMeasuredWidth() - (ExtendedFloatingActionButton.this.getCollapsedPadding() * 2)) + ExtendedFloatingActionButton.this.f18628G + ExtendedFloatingActionButton.this.f18629H;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4816l
        /* renamed from: b */
        public ViewGroup.LayoutParams mo9624b() {
            return new ViewGroup.LayoutParams(-2, -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4816l
        public int getHeight() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4816l
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.f18629H;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4816l
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.f18628G;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b */
    /* loaded from: classes.dex */
    public class C4806b implements AbstractC4816l {
        C4806b() {
            ExtendedFloatingActionButton.this = r1;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4816l
        /* renamed from: a */
        public int mo9625a() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4816l
        /* renamed from: b */
        public ViewGroup.LayoutParams mo9624b() {
            return new ViewGroup.LayoutParams(mo9625a(), getHeight());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4816l
        public int getHeight() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4816l
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.AbstractC4816l
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c */
    /* loaded from: classes.dex */
    public class C4807c extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f18645a;

        /* renamed from: b */
        final /* synthetic */ AbstractC4842f f18646b;

        /* renamed from: c */
        final /* synthetic */ AbstractC4814j f18647c;

        C4807c(AbstractC4842f abstractC4842f, AbstractC4814j abstractC4814j) {
            ExtendedFloatingActionButton.this = r1;
            this.f18646b = abstractC4842f;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f18645a = true;
            this.f18646b.mo9503a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f18646b.mo9498f();
            if (!this.f18645a) {
                this.f18646b.mo9494j(this.f18647c);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f18646b.onAnimationStart(animator);
            this.f18645a = false;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$d */
    /* loaded from: classes.dex */
    static class C4808d extends Property<View, Float> {
        C4808d(Class cls, String str) {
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
    static class C4809e extends Property<View, Float> {
        C4809e(Class cls, String str) {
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
    static class C4810f extends Property<View, Float> {
        C4810f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(C1150w.m21589G(view));
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Float f) {
            C1150w.m21596C0(view, f.intValue(), view.getPaddingTop(), C1150w.m21591F(view), view.getPaddingBottom());
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$g */
    /* loaded from: classes.dex */
    static class C4811g extends Property<View, Float> {
        C4811g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(C1150w.m21591F(view));
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Float f) {
            C1150w.m21596C0(view, C1150w.m21589G(view), view.getPaddingTop(), f.intValue(), view.getPaddingBottom());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$h */
    /* loaded from: classes.dex */
    public class C4812h extends AbstractC4822b {

        /* renamed from: g */
        private final AbstractC4816l f18649g;

        /* renamed from: h */
        private final boolean f18650h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4812h(C4821a c4821a, AbstractC4816l abstractC4816l, boolean z) {
            super(r1, c4821a);
            ExtendedFloatingActionButton.this = r1;
            this.f18649g = abstractC4816l;
            this.f18650h = z;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: b */
        public int mo9502b() {
            return this.f18650h ? C2546a.f10843h : C2546a.f10842g;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: c */
        public void mo9501c() {
            ExtendedFloatingActionButton.this.f18631J = this.f18650h;
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.f18649g.mo9624b().width;
            layoutParams.height = this.f18649g.mo9624b().height;
            C1150w.m21596C0(ExtendedFloatingActionButton.this, this.f18649g.getPaddingStart(), ExtendedFloatingActionButton.this.getPaddingTop(), this.f18649g.getPaddingEnd(), ExtendedFloatingActionButton.this.getPaddingBottom());
            ExtendedFloatingActionButton.this.requestLayout();
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: e */
        public boolean mo9499e() {
            return this.f18650h == ExtendedFloatingActionButton.this.f18631J || ExtendedFloatingActionButton.this.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4822b, com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: f */
        public void mo9498f() {
            super.mo9498f();
            ExtendedFloatingActionButton.this.f18632K = false;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.f18649g.mo9624b().width;
            layoutParams.height = this.f18649g.mo9624b().height;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4822b, com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: h */
        public AnimatorSet mo9496h() {
            C2567h m9581m = m9581m();
            if (m9581m.m16750j("width")) {
                PropertyValuesHolder[] m16753g = m9581m.m16753g("width");
                m16753g[0].setFloatValues(ExtendedFloatingActionButton.this.getWidth(), this.f18649g.mo9625a());
                m9581m.m16748l("width", m16753g);
            }
            if (m9581m.m16750j("height")) {
                PropertyValuesHolder[] m16753g2 = m9581m.m16753g("height");
                m16753g2[0].setFloatValues(ExtendedFloatingActionButton.this.getHeight(), this.f18649g.getHeight());
                m9581m.m16748l("height", m16753g2);
            }
            if (m9581m.m16750j("paddingStart")) {
                PropertyValuesHolder[] m16753g3 = m9581m.m16753g("paddingStart");
                m16753g3[0].setFloatValues(C1150w.m21589G(ExtendedFloatingActionButton.this), this.f18649g.getPaddingStart());
                m9581m.m16748l("paddingStart", m16753g3);
            }
            if (m9581m.m16750j("paddingEnd")) {
                PropertyValuesHolder[] m16753g4 = m9581m.m16753g("paddingEnd");
                m16753g4[0].setFloatValues(C1150w.m21591F(ExtendedFloatingActionButton.this), this.f18649g.getPaddingEnd());
                m9581m.m16748l("paddingEnd", m16753g4);
            }
            if (m9581m.m16750j("labelOpacity")) {
                PropertyValuesHolder[] m16753g5 = m9581m.m16753g("labelOpacity");
                boolean z = this.f18650h;
                float f = 0.0f;
                float f2 = z ? 0.0f : 1.0f;
                if (z) {
                    f = 1.0f;
                }
                m16753g5[0].setFloatValues(f2, f);
                m9581m.m16748l("labelOpacity", m16753g5);
            }
            return super.m9582l(m9581m);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: j */
        public void mo9494j(AbstractC4814j abstractC4814j) {
            if (abstractC4814j == null) {
                return;
            }
            boolean z = this.f18650h;
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4822b, com.google.android.material.floatingactionbutton.AbstractC4842f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.f18631J = this.f18650h;
            ExtendedFloatingActionButton.this.f18632K = true;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$i */
    /* loaded from: classes.dex */
    public class C4813i extends AbstractC4822b {

        /* renamed from: g */
        private boolean f18652g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4813i(C4821a c4821a) {
            super(r1, c4821a);
            ExtendedFloatingActionButton.this = r1;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4822b, com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: a */
        public void mo9503a() {
            super.mo9503a();
            this.f18652g = true;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: b */
        public int mo9502b() {
            return C2546a.f10844i;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: c */
        public void mo9501c() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: e */
        public boolean mo9499e() {
            return ExtendedFloatingActionButton.this.m9644y();
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4822b, com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: f */
        public void mo9498f() {
            super.mo9498f();
            ExtendedFloatingActionButton.this.f18635x = 0;
            if (!this.f18652g) {
                ExtendedFloatingActionButton.this.setVisibility(8);
            }
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: j */
        public void mo9494j(AbstractC4814j abstractC4814j) {
            if (abstractC4814j == null) {
                return;
            }
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4822b, com.google.android.material.floatingactionbutton.AbstractC4842f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f18652g = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f18635x = 1;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$j */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4814j {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$k */
    /* loaded from: classes.dex */
    public class C4815k extends AbstractC4822b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4815k(C4821a c4821a) {
            super(r1, c4821a);
            ExtendedFloatingActionButton.this = r1;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: b */
        public int mo9502b() {
            return C2546a.f10845j;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: c */
        public void mo9501c() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: e */
        public boolean mo9499e() {
            return ExtendedFloatingActionButton.this.m9643z();
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4822b, com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: f */
        public void mo9498f() {
            super.mo9498f();
            ExtendedFloatingActionButton.this.f18635x = 0;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4842f
        /* renamed from: j */
        public void mo9494j(AbstractC4814j abstractC4814j) {
            if (abstractC4814j == null) {
                return;
            }
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC4822b, com.google.android.material.floatingactionbutton.AbstractC4842f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f18635x = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$l */
    /* loaded from: classes.dex */
    public interface AbstractC4816l {
        /* renamed from: a */
        int mo9625a();

        /* renamed from: b */
        ViewGroup.LayoutParams mo9624b();

        int getHeight();

        int getPaddingEnd();

        int getPaddingStart();
    }

    public ExtendedFloatingActionButton(Context context) {
        this(context, null);
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10917w);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r9), attributeSet, i);
        int i2 = f18619s;
        this.f18635x = 0;
        C4821a c4821a = new C4821a();
        this.f18636y = c4821a;
        C4815k c4815k = new C4815k(c4821a);
        this.f18625B = c4815k;
        C4813i c4813i = new C4813i(c4821a);
        this.f18626C = c4813i;
        this.f18631J = true;
        this.f18632K = false;
        this.f18633L = false;
        Context context2 = getContext();
        this.f18630I = new C4804x7eb6f299(context2, attributeSet);
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, C2559l.f11689w2, i, i2, new int[0]);
        C2567h m16757c = C2567h.m16757c(context2, m9304h, C2559l.f11182A2);
        C2567h m16757c2 = C2567h.m16757c(context2, m9304h, C2559l.f11722z2);
        C2567h m16757c3 = C2567h.m16757c(context2, m9304h, C2559l.f11711y2);
        C2567h m16757c4 = C2567h.m16757c(context2, m9304h, C2559l.f11193B2);
        this.f18627D = m9304h.getDimensionPixelSize(C2559l.f11700x2, -1);
        this.f18628G = C1150w.m21589G(this);
        this.f18629H = C1150w.m21591F(this);
        C4821a c4821a2 = new C4821a();
        C4812h c4812h = new C4812h(c4821a2, new C4805a(), true);
        this.f18624A = c4812h;
        C4812h c4812h2 = new C4812h(c4821a2, new C4806b(), false);
        this.f18637z = c4812h2;
        c4815k.mo9497g(m16757c);
        c4813i.mo9497g(m16757c2);
        c4812h.mo9497g(m16757c3);
        c4812h2.mo9497g(m16757c4);
        m9304h.recycle();
        setShapeAppearanceModel(C2614m.m16529g(context2, attributeSet, i, i2, C2614m.f11909a).m16488m());
        m9660B();
    }

    /* renamed from: A */
    public void m9661A(AbstractC4842f abstractC4842f, AbstractC4814j abstractC4814j) {
        if (abstractC4842f.mo9499e()) {
            return;
        }
        if (!m9659C()) {
            abstractC4842f.mo9501c();
            abstractC4842f.mo9494j(abstractC4814j);
            return;
        }
        measure(0, 0);
        AnimatorSet mo9496h = abstractC4842f.mo9496h();
        mo9496h.addListener(new C4807c(abstractC4842f, abstractC4814j));
        for (Animator.AnimatorListener animatorListener : abstractC4842f.mo9495i()) {
            mo9496h.addListener(animatorListener);
        }
        mo9496h.start();
    }

    /* renamed from: B */
    private void m9660B() {
        this.f18634M = getTextColors();
    }

    /* renamed from: C */
    private boolean m9659C() {
        return (C1150w.m21565S(this) || (!m9643z() && this.f18633L)) && !isInEditMode();
    }

    /* renamed from: y */
    public boolean m9644y() {
        return getVisibility() == 0 ? this.f18635x == 1 : this.f18635x != 2;
    }

    /* renamed from: z */
    public boolean m9643z() {
        return getVisibility() != 0 ? this.f18635x == 2 : this.f18635x != 1;
    }

    /* renamed from: D */
    public void m9658D(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0421b
    /* renamed from: getBehavior */
    public CoordinatorLayout.AbstractC0422c<ExtendedFloatingActionButton> mo26632getBehavior() {
        return this.f18630I;
    }

    int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    int getCollapsedSize() {
        int i = this.f18627D;
        return i < 0 ? (Math.min(C1150w.m21589G(this), C1150w.m21591F(this)) * 2) + getIconSize() : i;
    }

    public C2567h getExtendMotionSpec() {
        return this.f18624A.mo9500d();
    }

    public C2567h getHideMotionSpec() {
        return this.f18626C.mo9500d();
    }

    public C2567h getShowMotionSpec() {
        return this.f18625B.mo9500d();
    }

    public C2567h getShrinkMotionSpec() {
        return this.f18637z.mo9500d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.f18631J || !TextUtils.isEmpty(getText()) || getIcon() == null) {
            return;
        }
        this.f18631J = false;
        this.f18637z.mo9501c();
    }

    public void setAnimateShowBeforeLayout(boolean z) {
        this.f18633L = z;
    }

    public void setExtendMotionSpec(C2567h c2567h) {
        this.f18624A.mo9497g(c2567h);
    }

    public void setExtendMotionSpecResource(int i) {
        setExtendMotionSpec(C2567h.m16756d(getContext(), i));
    }

    public void setExtended(boolean z) {
        if (this.f18631J == z) {
            return;
        }
        AbstractC4842f abstractC4842f = z ? this.f18624A : this.f18637z;
        if (abstractC4842f.mo9499e()) {
            return;
        }
        abstractC4842f.mo9501c();
    }

    public void setHideMotionSpec(C2567h c2567h) {
        this.f18626C.mo9497g(c2567h);
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(C2567h.m16756d(getContext(), i));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        if (!this.f18631J || this.f18632K) {
            return;
        }
        this.f18628G = C1150w.m21589G(this);
        this.f18629H = C1150w.m21591F(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        if (!this.f18631J || this.f18632K) {
            return;
        }
        this.f18628G = i;
        this.f18629H = i3;
    }

    public void setShowMotionSpec(C2567h c2567h) {
        this.f18625B.mo9497g(c2567h);
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(C2567h.m16756d(getContext(), i));
    }

    public void setShrinkMotionSpec(C2567h c2567h) {
        this.f18637z.mo9497g(c2567h);
    }

    public void setShrinkMotionSpecResource(int i) {
        setShrinkMotionSpec(C2567h.m16756d(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        m9660B();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        m9660B();
    }
}
