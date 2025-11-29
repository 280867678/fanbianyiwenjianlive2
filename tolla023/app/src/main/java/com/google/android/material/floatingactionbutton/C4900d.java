package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.graphics.drawable.C0485a;
import com.google.android.material.internal.C4945i;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p028g.p037k.C1089h;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2570a;
import p063c.p120j.p121a.p168b.p170m.C2584a;
import p063c.p120j.p121a.p168b.p170m.C2585b;
import p063c.p120j.p121a.p168b.p170m.C2589f;
import p063c.p120j.p121a.p168b.p170m.C2590g;
import p063c.p120j.p121a.p168b.p170m.C2591h;
import p063c.p120j.p121a.p168b.p180w.C2617a;
import p063c.p120j.p121a.p168b.p180w.C2620b;
import p063c.p120j.p121a.p168b.p181x.AbstractC2622b;
import p063c.p120j.p121a.p168b.p182y.AbstractC2654p;
import p063c.p120j.p121a.p168b.p182y.C2630h;
import p063c.p120j.p121a.p168b.p182y.C2634i;
import p063c.p120j.p121a.p168b.p182y.C2638m;

/* renamed from: com.google.android.material.floatingactionbutton.d */
/* loaded from: classes.dex */
public class C4900d {

    /* renamed from: a */
    static final TimeInterpolator f18878a = C2584a.f11760c;

    /* renamed from: b */
    static final int[] f18879b = {16842919, 16842910};

    /* renamed from: c */
    static final int[] f18880c = {16843623, 16842908, 16842910};

    /* renamed from: d */
    static final int[] f18881d = {16842908, 16842910};

    /* renamed from: e */
    static final int[] f18882e = {16843623, 16842910};

    /* renamed from: f */
    static final int[] f18883f = {16842910};

    /* renamed from: g */
    static final int[] f18884g = new int[0];

    /* renamed from: A */
    private int f18885A;

    /* renamed from: C */
    private ArrayList<Animator.AnimatorListener> f18887C;

    /* renamed from: D */
    private ArrayList<Animator.AnimatorListener> f18888D;

    /* renamed from: E */
    private ArrayList<AbstractC4909i> f18889E;

    /* renamed from: F */
    final FloatingActionButton f18890F;

    /* renamed from: G */
    final AbstractC2622b f18891G;

    /* renamed from: L */
    private ViewTreeObserver.OnPreDrawListener f18896L;

    /* renamed from: h */
    C2638m f18897h;

    /* renamed from: i */
    C2630h f18898i;

    /* renamed from: j */
    Drawable f18899j;

    /* renamed from: k */
    C4897c f18900k;

    /* renamed from: l */
    Drawable f18901l;

    /* renamed from: m */
    boolean f18902m;

    /* renamed from: o */
    float f18904o;

    /* renamed from: p */
    float f18905p;

    /* renamed from: q */
    float f18906q;

    /* renamed from: r */
    int f18907r;

    /* renamed from: s */
    private final C4945i f18908s;

    /* renamed from: t */
    private C2591h f18909t;

    /* renamed from: u */
    private C2591h f18910u;

    /* renamed from: v */
    private Animator f18911v;

    /* renamed from: w */
    private C2591h f18912w;

    /* renamed from: x */
    private C2591h f18913x;

    /* renamed from: y */
    private float f18914y;

    /* renamed from: n */
    boolean f18903n = true;

    /* renamed from: z */
    private float f18915z = 1.0f;

    /* renamed from: B */
    private int f18886B = 0;

    /* renamed from: H */
    private final Rect f18892H = new Rect();

    /* renamed from: I */
    private final RectF f18893I = new RectF();

    /* renamed from: J */
    private final RectF f18894J = new RectF();

    /* renamed from: K */
    private final Matrix f18895K = new Matrix();

    /* renamed from: com.google.android.material.floatingactionbutton.d$a */
    /* loaded from: classes.dex */
    public class C4901a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f18916a;

        /* renamed from: b */
        final /* synthetic */ boolean f18917b;

        /* renamed from: c */
        final /* synthetic */ AbstractC4910j f18918c;

        C4901a(boolean z, AbstractC4910j abstractC4910j) {
            C4900d.this = r1;
            this.f18917b = z;
            this.f18918c = abstractC4910j;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f18916a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4900d.this.f18886B = 0;
            C4900d.this.f18911v = null;
            if (!this.f18916a) {
                FloatingActionButton floatingActionButton = C4900d.this.f18890F;
                boolean z = this.f18917b;
                floatingActionButton.m10378a(z ? 8 : 4, z);
                AbstractC4910j abstractC4910j = this.f18918c;
                if (abstractC4910j == null) {
                    return;
                }
                abstractC4910j.mo10429b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4900d.this.f18890F.m10378a(0, this.f18917b);
            C4900d.this.f18886B = 1;
            C4900d.this.f18911v = animator;
            this.f18916a = false;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$b */
    /* loaded from: classes.dex */
    public class C4902b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f18920a;

        /* renamed from: b */
        final /* synthetic */ AbstractC4910j f18921b;

        C4902b(boolean z, AbstractC4910j abstractC4910j) {
            C4900d.this = r1;
            this.f18920a = z;
            this.f18921b = abstractC4910j;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4900d.this.f18886B = 0;
            C4900d.this.f18911v = null;
            AbstractC4910j abstractC4910j = this.f18921b;
            if (abstractC4910j != null) {
                abstractC4910j.mo10430a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4900d.this.f18890F.m10378a(0, this.f18920a);
            C4900d.this.f18886B = 2;
            C4900d.this.f18911v = animator;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$c */
    /* loaded from: classes.dex */
    public class C4903c extends C2590g {
        C4903c() {
            C4900d.this = r1;
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            C4900d.this.f18915z = f;
            return super.mo10434a(f, matrix, matrix2);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$d */
    /* loaded from: classes.dex */
    public class C4904d implements TypeEvaluator<Float> {

        /* renamed from: a */
        FloatEvaluator f18924a = new FloatEvaluator();

        C4904d() {
            C4900d.this = r1;
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public Float evaluate(float f, Float f2, Float f3) {
            float floatValue = this.f18924a.evaluate(f, (Number) f2, (Number) f3).floatValue();
            if (floatValue < 0.1f) {
                floatValue = 0.0f;
            }
            return Float.valueOf(floatValue);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$e */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnPreDrawListenerC4905e implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC4905e() {
            C4900d.this = r1;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            C4900d.this.m10479H();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$f */
    /* loaded from: classes.dex */
    public class C4906f extends AbstractC4912l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4906f() {
            super(r2, null);
            C4900d.this = r2;
        }

        @Override // com.google.android.material.floatingactionbutton.C4900d.AbstractC4912l
        /* renamed from: a */
        protected float mo10428a() {
            return 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$g */
    /* loaded from: classes.dex */
    public class C4907g extends AbstractC4912l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4907g() {
            super(r2, null);
            C4900d.this = r2;
        }

        @Override // com.google.android.material.floatingactionbutton.C4900d.AbstractC4912l
        /* renamed from: a */
        protected float mo10428a() {
            C4900d c4900d = C4900d.this;
            return c4900d.f18904o + c4900d.f18905p;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$h */
    /* loaded from: classes.dex */
    public class C4908h extends AbstractC4912l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4908h() {
            super(r2, null);
            C4900d.this = r2;
        }

        @Override // com.google.android.material.floatingactionbutton.C4900d.AbstractC4912l
        /* renamed from: a */
        protected float mo10428a() {
            C4900d c4900d = C4900d.this;
            return c4900d.f18904o + c4900d.f18906q;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$i */
    /* loaded from: classes.dex */
    public interface AbstractC4909i {
        /* renamed from: a */
        void mo10432a();

        /* renamed from: b */
        void mo10431b();
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$j */
    /* loaded from: classes.dex */
    public interface AbstractC4910j {
        /* renamed from: a */
        void mo10430a();

        /* renamed from: b */
        void mo10429b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$k */
    /* loaded from: classes.dex */
    public class C4911k extends AbstractC4912l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4911k() {
            super(r2, null);
            C4900d.this = r2;
        }

        @Override // com.google.android.material.floatingactionbutton.C4900d.AbstractC4912l
        /* renamed from: a */
        protected float mo10428a() {
            return C4900d.this.f18904o;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$l */
    /* loaded from: classes.dex */
    public abstract class AbstractC4912l extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private boolean f18931a;

        /* renamed from: b */
        private float f18932b;

        /* renamed from: c */
        private float f18933c;

        private AbstractC4912l() {
            C4900d.this = r1;
        }

        /* synthetic */ AbstractC4912l(C4900d c4900d, C4901a c4901a) {
            this();
        }

        /* renamed from: a */
        protected abstract float mo10428a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4900d.this.m10451g0((int) this.f18933c);
            this.f18931a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f18931a) {
                C2630h c2630h = C4900d.this.f18898i;
                this.f18932b = c2630h == null ? 0.0f : c2630h.m17555w();
                this.f18933c = mo10428a();
                this.f18931a = true;
            }
            C4900d c4900d = C4900d.this;
            float f = this.f18932b;
            c4900d.m10451g0((int) (f + ((this.f18933c - f) * valueAnimator.getAnimatedFraction())));
        }
    }

    public C4900d(FloatingActionButton floatingActionButton, AbstractC2622b abstractC2622b) {
        this.f18890F = floatingActionButton;
        this.f18891G = abstractC2622b;
        C4945i c4945i = new C4945i();
        this.f18908s = c4945i;
        c4945i.m10251a(f18879b, m10448i(new C4908h()));
        c4945i.m10251a(f18880c, m10448i(new C4907g()));
        c4945i.m10251a(f18881d, m10448i(new C4907g()));
        c4945i.m10251a(f18882e, m10448i(new C4907g()));
        c4945i.m10251a(f18883f, m10448i(new C4911k()));
        c4945i.m10251a(f18884g, m10448i(new C4906f()));
        this.f18914y = floatingActionButton.getRotation();
    }

    /* renamed from: a0 */
    private boolean m10462a0() {
        return C1158w.m22610S(this.f18890F) && !this.f18890F.isInEditMode();
    }

    /* renamed from: g */
    private void m10452g(float f, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f18890F.getDrawable();
        if (drawable == null || this.f18885A == 0) {
            return;
        }
        RectF rectF = this.f18893I;
        RectF rectF2 = this.f18894J;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i = this.f18885A;
        rectF2.set(0.0f, 0.0f, i, i);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i2 = this.f18885A;
        matrix.postScale(f, f, i2 / 2.0f, i2 / 2.0f);
    }

    /* renamed from: h */
    private AnimatorSet m10450h(C2591h c2591h, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f18890F, View.ALPHA, f);
        c2591h.m17759h("opacity").m17753a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f18890F, View.SCALE_X, f2);
        c2591h.m17759h("scale").m17753a(ofFloat2);
        m10449h0(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f18890F, View.SCALE_Y, f2);
        c2591h.m17759h("scale").m17753a(ofFloat3);
        m10449h0(ofFloat3);
        arrayList.add(ofFloat3);
        m10452g(f3, this.f18895K);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f18890F, new C2589f(), new C4903c(), new Matrix(this.f18895K));
        c2591h.m17759h("iconScale").m17753a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        C2585b.m17775a(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: h0 */
    private void m10449h0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new C4904d());
    }

    /* renamed from: i */
    private ValueAnimator m10448i(AbstractC4912l abstractC4912l) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f18878a);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(abstractC4912l);
        valueAnimator.addUpdateListener(abstractC4912l);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* renamed from: l */
    private C2591h m10446l() {
        if (this.f18910u == null) {
            this.f18910u = C2591h.m17763d(this.f18890F.getContext(), C2570a.f10864a);
        }
        return (C2591h) C1089h.m22896c(this.f18910u);
    }

    /* renamed from: m */
    private C2591h m10445m() {
        if (this.f18909t == null) {
            this.f18909t = C2591h.m17763d(this.f18890F.getContext(), C2570a.f10865b);
        }
        return (C2591h) C1089h.m22896c(this.f18909t);
    }

    /* renamed from: r */
    private ViewTreeObserver.OnPreDrawListener m10441r() {
        if (this.f18896L == null) {
            this.f18896L = new ViewTreeObserver$OnPreDrawListenerC4905e();
        }
        return this.f18896L;
    }

    /* renamed from: A */
    public void mo10427A() {
        this.f18908s.m10249c();
    }

    /* renamed from: B */
    public void m10482B() {
        C2630h c2630h = this.f18898i;
        if (c2630h != null) {
            C2634i.m17546f(this.f18890F, c2630h);
        }
        if (mo10423K()) {
            this.f18890F.getViewTreeObserver().addOnPreDrawListener(m10441r());
        }
    }

    /* renamed from: C */
    public void mo10426C() {
    }

    /* renamed from: D */
    public void m10481D() {
        ViewTreeObserver viewTreeObserver = this.f18890F.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f18896L;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.f18896L = null;
        }
    }

    /* renamed from: E */
    public void mo10425E(int[] iArr) {
        this.f18908s.m10248d(iArr);
    }

    /* renamed from: F */
    void mo10424F(float f, float f2, float f3) {
        m10453f0();
        m10451g0(f);
    }

    /* renamed from: G */
    void m10480G(Rect rect) {
        AbstractC2622b abstractC2622b;
        Drawable drawable;
        C1089h.m22895d(this.f18901l, "Didn't initialize content background");
        if (mo10421Z()) {
            drawable = new InsetDrawable(this.f18901l, rect.left, rect.top, rect.right, rect.bottom);
            abstractC2622b = this.f18891G;
        } else {
            abstractC2622b = this.f18891G;
            drawable = this.f18901l;
        }
        abstractC2622b.mo10498b(drawable);
    }

    /* renamed from: H */
    void m10479H() {
        float rotation = this.f18890F.getRotation();
        if (this.f18914y != rotation) {
            this.f18914y = rotation;
            mo10420d0();
        }
    }

    /* renamed from: I */
    public void m10478I() {
        ArrayList<AbstractC4909i> arrayList = this.f18889E;
        if (arrayList != null) {
            Iterator<AbstractC4909i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo10431b();
            }
        }
    }

    /* renamed from: J */
    public void m10477J() {
        ArrayList<AbstractC4909i> arrayList = this.f18889E;
        if (arrayList != null) {
            Iterator<AbstractC4909i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo10432a();
            }
        }
    }

    /* renamed from: K */
    boolean mo10423K() {
        return true;
    }

    /* renamed from: L */
    public void m10476L(ColorStateList colorStateList) {
        C2630h c2630h = this.f18898i;
        if (c2630h != null) {
            c2630h.setTintList(colorStateList);
        }
        C4897c c4897c = this.f18900k;
        if (c4897c != null) {
            c4897c.m10486c(colorStateList);
        }
    }

    /* renamed from: M */
    public void m10475M(PorterDuff.Mode mode) {
        C2630h c2630h = this.f18898i;
        if (c2630h != null) {
            c2630h.setTintMode(mode);
        }
    }

    /* renamed from: N */
    public final void m10474N(float f) {
        if (this.f18904o != f) {
            this.f18904o = f;
            mo10424F(f, this.f18905p, this.f18906q);
        }
    }

    /* renamed from: O */
    public void m10473O(boolean z) {
        this.f18902m = z;
    }

    /* renamed from: P */
    public final void m10472P(C2591h c2591h) {
        this.f18913x = c2591h;
    }

    /* renamed from: Q */
    public final void m10471Q(float f) {
        if (this.f18905p != f) {
            this.f18905p = f;
            mo10424F(this.f18904o, f, this.f18906q);
        }
    }

    /* renamed from: R */
    final void m10470R(float f) {
        this.f18915z = f;
        Matrix matrix = this.f18895K;
        m10452g(f, matrix);
        this.f18890F.setImageMatrix(matrix);
    }

    /* renamed from: S */
    public final void m10469S(int i) {
        if (this.f18885A != i) {
            this.f18885A = i;
            m10455e0();
        }
    }

    /* renamed from: T */
    public void m10468T(int i) {
        this.f18907r = i;
    }

    /* renamed from: U */
    public final void m10467U(float f) {
        if (this.f18906q != f) {
            this.f18906q = f;
            mo10424F(this.f18904o, this.f18905p, f);
        }
    }

    /* renamed from: V */
    public void mo10422V(ColorStateList colorStateList) {
        Drawable drawable = this.f18899j;
        if (drawable != null) {
            C0485a.m25575o(drawable, C2620b.m17625d(colorStateList));
        }
    }

    /* renamed from: W */
    public void m10466W(boolean z) {
        this.f18903n = z;
        m10453f0();
    }

    /* renamed from: X */
    public final void m10465X(C2638m c2638m) {
        this.f18897h = c2638m;
        C2630h c2630h = this.f18898i;
        if (c2630h != null) {
            c2630h.setShapeAppearanceModel(c2638m);
        }
        Drawable drawable = this.f18899j;
        if (drawable instanceof AbstractC2654p) {
            ((AbstractC2654p) drawable).setShapeAppearanceModel(c2638m);
        }
        C4897c c4897c = this.f18900k;
        if (c4897c != null) {
            c4897c.m10483f(c2638m);
        }
    }

    /* renamed from: Y */
    public final void m10464Y(C2591h c2591h) {
        this.f18912w = c2591h;
    }

    /* renamed from: Z */
    boolean mo10421Z() {
        return true;
    }

    /* renamed from: b0 */
    public final boolean m10460b0() {
        return !this.f18902m || this.f18890F.getSizeDimension() >= this.f18907r;
    }

    /* renamed from: c0 */
    public void m10458c0(AbstractC4910j abstractC4910j, boolean z) {
        if (m10435z()) {
            return;
        }
        Animator animator = this.f18911v;
        if (animator != null) {
            animator.cancel();
        }
        if (!m10462a0()) {
            this.f18890F.m10378a(0, z);
            this.f18890F.setAlpha(1.0f);
            this.f18890F.setScaleY(1.0f);
            this.f18890F.setScaleX(1.0f);
            m10470R(1.0f);
            if (abstractC4910j == null) {
                return;
            }
            abstractC4910j.mo10430a();
            return;
        }
        if (this.f18890F.getVisibility() != 0) {
            this.f18890F.setAlpha(0.0f);
            this.f18890F.setScaleY(0.0f);
            this.f18890F.setScaleX(0.0f);
            m10470R(0.0f);
        }
        C2591h c2591h = this.f18912w;
        if (c2591h == null) {
            c2591h = m10445m();
        }
        AnimatorSet m10450h = m10450h(c2591h, 1.0f, 1.0f, 1.0f);
        m10450h.addListener(new C4902b(z, abstractC4910j));
        ArrayList<Animator.AnimatorListener> arrayList = this.f18887C;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                m10450h.addListener(it.next());
            }
        }
        m10450h.start();
    }

    /* renamed from: d */
    public void m10457d(Animator.AnimatorListener animatorListener) {
        if (this.f18888D == null) {
            this.f18888D = new ArrayList<>();
        }
        this.f18888D.add(animatorListener);
    }

    /* renamed from: d0 */
    void mo10420d0() {
        FloatingActionButton floatingActionButton;
        int i;
        if (Build.VERSION.SDK_INT == 19) {
            if (this.f18914y % 90.0f != 0.0f) {
                i = 1;
                if (this.f18890F.getLayerType() != 1) {
                    floatingActionButton = this.f18890F;
                    floatingActionButton.setLayerType(i, null);
                }
            } else if (this.f18890F.getLayerType() != 0) {
                floatingActionButton = this.f18890F;
                i = 0;
                floatingActionButton.setLayerType(i, null);
            }
        }
        C2630h c2630h = this.f18898i;
        if (c2630h != null) {
            c2630h.m17578h0((int) this.f18914y);
        }
    }

    /* renamed from: e */
    public void m10456e(Animator.AnimatorListener animatorListener) {
        if (this.f18887C == null) {
            this.f18887C = new ArrayList<>();
        }
        this.f18887C.add(animatorListener);
    }

    /* renamed from: e0 */
    public final void m10455e0() {
        m10470R(this.f18915z);
    }

    /* renamed from: f */
    public void m10454f(AbstractC4909i abstractC4909i) {
        if (this.f18889E == null) {
            this.f18889E = new ArrayList<>();
        }
        this.f18889E.add(abstractC4909i);
    }

    /* renamed from: f0 */
    public final void m10453f0() {
        Rect rect = this.f18892H;
        mo10415s(rect);
        m10480G(rect);
        this.f18891G.mo10499a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: g0 */
    public void m10451g0(float f) {
        C2630h c2630h = this.f18898i;
        if (c2630h != null) {
            c2630h.m17593Z(f);
        }
    }

    /* renamed from: j */
    C2630h mo10418j() {
        return new C2630h((C2638m) C1089h.m22896c(this.f18897h));
    }

    /* renamed from: k */
    public final Drawable m10447k() {
        return this.f18901l;
    }

    /* renamed from: n */
    public float mo10416n() {
        return this.f18904o;
    }

    /* renamed from: o */
    public boolean m10444o() {
        return this.f18902m;
    }

    /* renamed from: p */
    public final C2591h m10443p() {
        return this.f18913x;
    }

    /* renamed from: q */
    public float m10442q() {
        return this.f18905p;
    }

    /* renamed from: s */
    public void mo10415s(Rect rect) {
        int sizeDimension = this.f18902m ? (this.f18907r - this.f18890F.getSizeDimension()) / 2 : 0;
        float mo10416n = this.f18903n ? mo10416n() + this.f18906q : 0.0f;
        int max = Math.max(sizeDimension, (int) Math.ceil(mo10416n));
        int max2 = Math.max(sizeDimension, (int) Math.ceil(mo10416n * 1.5f));
        rect.set(max, max2, max, max2);
    }

    /* renamed from: t */
    public float m10440t() {
        return this.f18906q;
    }

    /* renamed from: u */
    public final C2638m m10439u() {
        return this.f18897h;
    }

    /* renamed from: v */
    public final C2591h m10438v() {
        return this.f18912w;
    }

    /* renamed from: w */
    public void m10437w(AbstractC4910j abstractC4910j, boolean z) {
        if (m10436y()) {
            return;
        }
        Animator animator = this.f18911v;
        if (animator != null) {
            animator.cancel();
        }
        if (!m10462a0()) {
            this.f18890F.m10378a(z ? 8 : 4, z);
            if (abstractC4910j == null) {
                return;
            }
            abstractC4910j.mo10429b();
            return;
        }
        C2591h c2591h = this.f18913x;
        if (c2591h == null) {
            c2591h = m10446l();
        }
        AnimatorSet m10450h = m10450h(c2591h, 0.0f, 0.0f, 0.0f);
        m10450h.addListener(new C4901a(z, abstractC4910j));
        ArrayList<Animator.AnimatorListener> arrayList = this.f18888D;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                m10450h.addListener(it.next());
            }
        }
        m10450h.start();
    }

    /* renamed from: x */
    public void mo10414x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        C2630h mo10418j = mo10418j();
        this.f18898i = mo10418j;
        mo10418j.setTintList(colorStateList);
        if (mode != null) {
            this.f18898i.setTintMode(mode);
        }
        this.f18898i.m17580g0(-12303292);
        this.f18898i.m17603P(this.f18890F.getContext());
        C2617a c2617a = new C2617a(this.f18898i.m17615D());
        c2617a.setTintList(C2620b.m17625d(colorStateList2));
        this.f18899j = c2617a;
        this.f18901l = new LayerDrawable(new Drawable[]{(Drawable) C1089h.m22896c(this.f18898i), c2617a});
    }

    /* renamed from: y */
    public boolean m10436y() {
        return this.f18890F.getVisibility() == 0 ? this.f18886B == 1 : this.f18886B != 2;
    }

    /* renamed from: z */
    public boolean m10435z() {
        return this.f18890F.getVisibility() != 0 ? this.f18886B == 2 : this.f18886B != 1;
    }
}
