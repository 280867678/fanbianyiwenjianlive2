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
import com.google.android.material.internal.C4872i;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p028g.p037k.C1081h;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2546a;
import p063c.p118i.p119a.p166b.p168m.C2560a;
import p063c.p118i.p119a.p166b.p168m.C2561b;
import p063c.p118i.p119a.p166b.p168m.C2565f;
import p063c.p118i.p119a.p166b.p168m.C2566g;
import p063c.p118i.p119a.p166b.p168m.C2567h;
import p063c.p118i.p119a.p166b.p178w.C2593a;
import p063c.p118i.p119a.p166b.p178w.C2596b;
import p063c.p118i.p119a.p166b.p179x.AbstractC2598b;
import p063c.p118i.p119a.p166b.p180y.AbstractC2630p;
import p063c.p118i.p119a.p166b.p180y.C2606h;
import p063c.p118i.p119a.p166b.p180y.C2610i;
import p063c.p118i.p119a.p166b.p180y.C2614m;

/* renamed from: com.google.android.material.floatingactionbutton.d */
/* loaded from: classes.dex */
public class C4827d {

    /* renamed from: a */
    static final TimeInterpolator f18705a = C2560a.f11732c;

    /* renamed from: b */
    static final int[] f18706b = {16842919, 16842910};

    /* renamed from: c */
    static final int[] f18707c = {16843623, 16842908, 16842910};

    /* renamed from: d */
    static final int[] f18708d = {16842908, 16842910};

    /* renamed from: e */
    static final int[] f18709e = {16843623, 16842910};

    /* renamed from: f */
    static final int[] f18710f = {16842910};

    /* renamed from: g */
    static final int[] f18711g = new int[0];

    /* renamed from: A */
    private int f18712A;

    /* renamed from: C */
    private ArrayList<Animator.AnimatorListener> f18714C;

    /* renamed from: D */
    private ArrayList<Animator.AnimatorListener> f18715D;

    /* renamed from: E */
    private ArrayList<AbstractC4836i> f18716E;

    /* renamed from: F */
    final FloatingActionButton f18717F;

    /* renamed from: G */
    final AbstractC2598b f18718G;

    /* renamed from: L */
    private ViewTreeObserver.OnPreDrawListener f18723L;

    /* renamed from: h */
    C2614m f18724h;

    /* renamed from: i */
    C2606h f18725i;

    /* renamed from: j */
    Drawable f18726j;

    /* renamed from: k */
    C4824c f18727k;

    /* renamed from: l */
    Drawable f18728l;

    /* renamed from: m */
    boolean f18729m;

    /* renamed from: o */
    float f18731o;

    /* renamed from: p */
    float f18732p;

    /* renamed from: q */
    float f18733q;

    /* renamed from: r */
    int f18734r;

    /* renamed from: s */
    private final C4872i f18735s;

    /* renamed from: t */
    private C2567h f18736t;

    /* renamed from: u */
    private C2567h f18737u;

    /* renamed from: v */
    private Animator f18738v;

    /* renamed from: w */
    private C2567h f18739w;

    /* renamed from: x */
    private C2567h f18740x;

    /* renamed from: y */
    private float f18741y;

    /* renamed from: n */
    boolean f18730n = true;

    /* renamed from: z */
    private float f18742z = 1.0f;

    /* renamed from: B */
    private int f18713B = 0;

    /* renamed from: H */
    private final Rect f18719H = new Rect();

    /* renamed from: I */
    private final RectF f18720I = new RectF();

    /* renamed from: J */
    private final RectF f18721J = new RectF();

    /* renamed from: K */
    private final Matrix f18722K = new Matrix();

    /* renamed from: com.google.android.material.floatingactionbutton.d$a */
    /* loaded from: classes.dex */
    public class C4828a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f18743a;

        /* renamed from: b */
        final /* synthetic */ boolean f18744b;

        /* renamed from: c */
        final /* synthetic */ AbstractC4837j f18745c;

        C4828a(boolean z, AbstractC4837j abstractC4837j) {
            C4827d.this = r1;
            this.f18744b = z;
            this.f18745c = abstractC4837j;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f18743a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4827d.this.f18713B = 0;
            C4827d.this.f18738v = null;
            if (!this.f18743a) {
                FloatingActionButton floatingActionButton = C4827d.this.f18717F;
                boolean z = this.f18744b;
                floatingActionButton.m9468a(z ? 8 : 4, z);
                AbstractC4837j abstractC4837j = this.f18745c;
                if (abstractC4837j == null) {
                    return;
                }
                abstractC4837j.mo9519b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4827d.this.f18717F.m9468a(0, this.f18744b);
            C4827d.this.f18713B = 1;
            C4827d.this.f18738v = animator;
            this.f18743a = false;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$b */
    /* loaded from: classes.dex */
    public class C4829b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f18747a;

        /* renamed from: b */
        final /* synthetic */ AbstractC4837j f18748b;

        C4829b(boolean z, AbstractC4837j abstractC4837j) {
            C4827d.this = r1;
            this.f18747a = z;
            this.f18748b = abstractC4837j;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4827d.this.f18713B = 0;
            C4827d.this.f18738v = null;
            AbstractC4837j abstractC4837j = this.f18748b;
            if (abstractC4837j != null) {
                abstractC4837j.mo9520a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4827d.this.f18717F.m9468a(0, this.f18747a);
            C4827d.this.f18713B = 2;
            C4827d.this.f18738v = animator;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$c */
    /* loaded from: classes.dex */
    public class C4830c extends C2566g {
        C4830c() {
            C4827d.this = r1;
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            C4827d.this.f18742z = f;
            return super.mo9524a(f, matrix, matrix2);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$d */
    /* loaded from: classes.dex */
    public class C4831d implements TypeEvaluator<Float> {

        /* renamed from: a */
        FloatEvaluator f18751a = new FloatEvaluator();

        C4831d() {
            C4827d.this = r1;
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public Float evaluate(float f, Float f2, Float f3) {
            float floatValue = this.f18751a.evaluate(f, (Number) f2, (Number) f3).floatValue();
            if (floatValue < 0.1f) {
                floatValue = 0.0f;
            }
            return Float.valueOf(floatValue);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$e */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnPreDrawListenerC4832e implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC4832e() {
            C4827d.this = r1;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            C4827d.this.m9569H();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$f */
    /* loaded from: classes.dex */
    public class C4833f extends AbstractC4839l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4833f() {
            super(r2, null);
            C4827d.this = r2;
        }

        @Override // com.google.android.material.floatingactionbutton.C4827d.AbstractC4839l
        /* renamed from: a */
        protected float mo9518a() {
            return 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$g */
    /* loaded from: classes.dex */
    public class C4834g extends AbstractC4839l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4834g() {
            super(r2, null);
            C4827d.this = r2;
        }

        @Override // com.google.android.material.floatingactionbutton.C4827d.AbstractC4839l
        /* renamed from: a */
        protected float mo9518a() {
            C4827d c4827d = C4827d.this;
            return c4827d.f18731o + c4827d.f18732p;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$h */
    /* loaded from: classes.dex */
    public class C4835h extends AbstractC4839l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4835h() {
            super(r2, null);
            C4827d.this = r2;
        }

        @Override // com.google.android.material.floatingactionbutton.C4827d.AbstractC4839l
        /* renamed from: a */
        protected float mo9518a() {
            C4827d c4827d = C4827d.this;
            return c4827d.f18731o + c4827d.f18733q;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$i */
    /* loaded from: classes.dex */
    public interface AbstractC4836i {
        /* renamed from: a */
        void mo9522a();

        /* renamed from: b */
        void mo9521b();
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$j */
    /* loaded from: classes.dex */
    public interface AbstractC4837j {
        /* renamed from: a */
        void mo9520a();

        /* renamed from: b */
        void mo9519b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$k */
    /* loaded from: classes.dex */
    public class C4838k extends AbstractC4839l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4838k() {
            super(r2, null);
            C4827d.this = r2;
        }

        @Override // com.google.android.material.floatingactionbutton.C4827d.AbstractC4839l
        /* renamed from: a */
        protected float mo9518a() {
            return C4827d.this.f18731o;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$l */
    /* loaded from: classes.dex */
    public abstract class AbstractC4839l extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private boolean f18758a;

        /* renamed from: b */
        private float f18759b;

        /* renamed from: c */
        private float f18760c;

        private AbstractC4839l() {
            C4827d.this = r1;
        }

        /* synthetic */ AbstractC4839l(C4827d c4827d, C4828a c4828a) {
            this();
        }

        /* renamed from: a */
        protected abstract float mo9518a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4827d.this.m9541g0((int) this.f18760c);
            this.f18758a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f18758a) {
                C2606h c2606h = C4827d.this.f18725i;
                this.f18759b = c2606h == null ? 0.0f : c2606h.m16548w();
                this.f18760c = mo9518a();
                this.f18758a = true;
            }
            C4827d c4827d = C4827d.this;
            float f = this.f18759b;
            c4827d.m9541g0((int) (f + ((this.f18760c - f) * valueAnimator.getAnimatedFraction())));
        }
    }

    public C4827d(FloatingActionButton floatingActionButton, AbstractC2598b abstractC2598b) {
        this.f18717F = floatingActionButton;
        this.f18718G = abstractC2598b;
        C4872i c4872i = new C4872i();
        this.f18735s = c4872i;
        c4872i.m9341a(f18706b, m9538i(new C4835h()));
        c4872i.m9341a(f18707c, m9538i(new C4834g()));
        c4872i.m9341a(f18708d, m9538i(new C4834g()));
        c4872i.m9341a(f18709e, m9538i(new C4834g()));
        c4872i.m9341a(f18710f, m9538i(new C4838k()));
        c4872i.m9341a(f18711g, m9538i(new C4833f()));
        this.f18741y = floatingActionButton.getRotation();
    }

    /* renamed from: a0 */
    private boolean m9552a0() {
        return C1150w.m21565S(this.f18717F) && !this.f18717F.isInEditMode();
    }

    /* renamed from: g */
    private void m9542g(float f, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f18717F.getDrawable();
        if (drawable == null || this.f18712A == 0) {
            return;
        }
        RectF rectF = this.f18720I;
        RectF rectF2 = this.f18721J;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i = this.f18712A;
        rectF2.set(0.0f, 0.0f, i, i);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i2 = this.f18712A;
        matrix.postScale(f, f, i2 / 2.0f, i2 / 2.0f);
    }

    /* renamed from: h */
    private AnimatorSet m9540h(C2567h c2567h, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f18717F, View.ALPHA, f);
        c2567h.m16752h("opacity").m16746a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f18717F, View.SCALE_X, f2);
        c2567h.m16752h("scale").m16746a(ofFloat2);
        m9539h0(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f18717F, View.SCALE_Y, f2);
        c2567h.m16752h("scale").m16746a(ofFloat3);
        m9539h0(ofFloat3);
        arrayList.add(ofFloat3);
        m9542g(f3, this.f18722K);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f18717F, new C2565f(), new C4830c(), new Matrix(this.f18722K));
        c2567h.m16752h("iconScale").m16746a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        C2561b.m16768a(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: h0 */
    private void m9539h0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new C4831d());
    }

    /* renamed from: i */
    private ValueAnimator m9538i(AbstractC4839l abstractC4839l) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f18705a);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(abstractC4839l);
        valueAnimator.addUpdateListener(abstractC4839l);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* renamed from: l */
    private C2567h m9536l() {
        if (this.f18737u == null) {
            this.f18737u = C2567h.m16756d(this.f18717F.getContext(), C2546a.f10836a);
        }
        return (C2567h) C1081h.m21851c(this.f18737u);
    }

    /* renamed from: m */
    private C2567h m9535m() {
        if (this.f18736t == null) {
            this.f18736t = C2567h.m16756d(this.f18717F.getContext(), C2546a.f10837b);
        }
        return (C2567h) C1081h.m21851c(this.f18736t);
    }

    /* renamed from: r */
    private ViewTreeObserver.OnPreDrawListener m9531r() {
        if (this.f18723L == null) {
            this.f18723L = new ViewTreeObserver$OnPreDrawListenerC4832e();
        }
        return this.f18723L;
    }

    /* renamed from: A */
    public void mo9517A() {
        this.f18735s.m9339c();
    }

    /* renamed from: B */
    public void m9572B() {
        C2606h c2606h = this.f18725i;
        if (c2606h != null) {
            C2610i.m16539f(this.f18717F, c2606h);
        }
        if (mo9513K()) {
            this.f18717F.getViewTreeObserver().addOnPreDrawListener(m9531r());
        }
    }

    /* renamed from: C */
    public void mo9516C() {
    }

    /* renamed from: D */
    public void m9571D() {
        ViewTreeObserver viewTreeObserver = this.f18717F.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f18723L;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.f18723L = null;
        }
    }

    /* renamed from: E */
    public void mo9515E(int[] iArr) {
        this.f18735s.m9338d(iArr);
    }

    /* renamed from: F */
    void mo9514F(float f, float f2, float f3) {
        m9543f0();
        m9541g0(f);
    }

    /* renamed from: G */
    void m9570G(Rect rect) {
        AbstractC2598b abstractC2598b;
        Drawable drawable;
        C1081h.m21850d(this.f18728l, "Didn't initialize content background");
        if (mo9511Z()) {
            drawable = new InsetDrawable(this.f18728l, rect.left, rect.top, rect.right, rect.bottom);
            abstractC2598b = this.f18718G;
        } else {
            abstractC2598b = this.f18718G;
            drawable = this.f18728l;
        }
        abstractC2598b.mo9588b(drawable);
    }

    /* renamed from: H */
    void m9569H() {
        float rotation = this.f18717F.getRotation();
        if (this.f18741y != rotation) {
            this.f18741y = rotation;
            mo9510d0();
        }
    }

    /* renamed from: I */
    public void m9568I() {
        ArrayList<AbstractC4836i> arrayList = this.f18716E;
        if (arrayList != null) {
            Iterator<AbstractC4836i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo9521b();
            }
        }
    }

    /* renamed from: J */
    public void m9567J() {
        ArrayList<AbstractC4836i> arrayList = this.f18716E;
        if (arrayList != null) {
            Iterator<AbstractC4836i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo9522a();
            }
        }
    }

    /* renamed from: K */
    boolean mo9513K() {
        return true;
    }

    /* renamed from: L */
    public void m9566L(ColorStateList colorStateList) {
        C2606h c2606h = this.f18725i;
        if (c2606h != null) {
            c2606h.setTintList(colorStateList);
        }
        C4824c c4824c = this.f18727k;
        if (c4824c != null) {
            c4824c.m9576c(colorStateList);
        }
    }

    /* renamed from: M */
    public void m9565M(PorterDuff.Mode mode) {
        C2606h c2606h = this.f18725i;
        if (c2606h != null) {
            c2606h.setTintMode(mode);
        }
    }

    /* renamed from: N */
    public final void m9564N(float f) {
        if (this.f18731o != f) {
            this.f18731o = f;
            mo9514F(f, this.f18732p, this.f18733q);
        }
    }

    /* renamed from: O */
    public void m9563O(boolean z) {
        this.f18729m = z;
    }

    /* renamed from: P */
    public final void m9562P(C2567h c2567h) {
        this.f18740x = c2567h;
    }

    /* renamed from: Q */
    public final void m9561Q(float f) {
        if (this.f18732p != f) {
            this.f18732p = f;
            mo9514F(this.f18731o, f, this.f18733q);
        }
    }

    /* renamed from: R */
    final void m9560R(float f) {
        this.f18742z = f;
        Matrix matrix = this.f18722K;
        m9542g(f, matrix);
        this.f18717F.setImageMatrix(matrix);
    }

    /* renamed from: S */
    public final void m9559S(int i) {
        if (this.f18712A != i) {
            this.f18712A = i;
            m9545e0();
        }
    }

    /* renamed from: T */
    public void m9558T(int i) {
        this.f18734r = i;
    }

    /* renamed from: U */
    public final void m9557U(float f) {
        if (this.f18733q != f) {
            this.f18733q = f;
            mo9514F(this.f18731o, this.f18732p, f);
        }
    }

    /* renamed from: V */
    public void mo9512V(ColorStateList colorStateList) {
        Drawable drawable = this.f18726j;
        if (drawable != null) {
            C0485a.m24540o(drawable, C2596b.m16618d(colorStateList));
        }
    }

    /* renamed from: W */
    public void m9556W(boolean z) {
        this.f18730n = z;
        m9543f0();
    }

    /* renamed from: X */
    public final void m9555X(C2614m c2614m) {
        this.f18724h = c2614m;
        C2606h c2606h = this.f18725i;
        if (c2606h != null) {
            c2606h.setShapeAppearanceModel(c2614m);
        }
        Drawable drawable = this.f18726j;
        if (drawable instanceof AbstractC2630p) {
            ((AbstractC2630p) drawable).setShapeAppearanceModel(c2614m);
        }
        C4824c c4824c = this.f18727k;
        if (c4824c != null) {
            c4824c.m9573f(c2614m);
        }
    }

    /* renamed from: Y */
    public final void m9554Y(C2567h c2567h) {
        this.f18739w = c2567h;
    }

    /* renamed from: Z */
    boolean mo9511Z() {
        return true;
    }

    /* renamed from: b0 */
    public final boolean m9550b0() {
        return !this.f18729m || this.f18717F.getSizeDimension() >= this.f18734r;
    }

    /* renamed from: c0 */
    public void m9548c0(AbstractC4837j abstractC4837j, boolean z) {
        if (m9525z()) {
            return;
        }
        Animator animator = this.f18738v;
        if (animator != null) {
            animator.cancel();
        }
        if (!m9552a0()) {
            this.f18717F.m9468a(0, z);
            this.f18717F.setAlpha(1.0f);
            this.f18717F.setScaleY(1.0f);
            this.f18717F.setScaleX(1.0f);
            m9560R(1.0f);
            if (abstractC4837j == null) {
                return;
            }
            abstractC4837j.mo9520a();
            return;
        }
        if (this.f18717F.getVisibility() != 0) {
            this.f18717F.setAlpha(0.0f);
            this.f18717F.setScaleY(0.0f);
            this.f18717F.setScaleX(0.0f);
            m9560R(0.0f);
        }
        C2567h c2567h = this.f18739w;
        if (c2567h == null) {
            c2567h = m9535m();
        }
        AnimatorSet m9540h = m9540h(c2567h, 1.0f, 1.0f, 1.0f);
        m9540h.addListener(new C4829b(z, abstractC4837j));
        ArrayList<Animator.AnimatorListener> arrayList = this.f18714C;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                m9540h.addListener(it.next());
            }
        }
        m9540h.start();
    }

    /* renamed from: d */
    public void m9547d(Animator.AnimatorListener animatorListener) {
        if (this.f18715D == null) {
            this.f18715D = new ArrayList<>();
        }
        this.f18715D.add(animatorListener);
    }

    /* renamed from: d0 */
    void mo9510d0() {
        FloatingActionButton floatingActionButton;
        int i;
        if (Build.VERSION.SDK_INT == 19) {
            if (this.f18741y % 90.0f != 0.0f) {
                i = 1;
                if (this.f18717F.getLayerType() != 1) {
                    floatingActionButton = this.f18717F;
                    floatingActionButton.setLayerType(i, null);
                }
            } else if (this.f18717F.getLayerType() != 0) {
                floatingActionButton = this.f18717F;
                i = 0;
                floatingActionButton.setLayerType(i, null);
            }
        }
        C2606h c2606h = this.f18725i;
        if (c2606h != null) {
            c2606h.m16571h0((int) this.f18741y);
        }
    }

    /* renamed from: e */
    public void m9546e(Animator.AnimatorListener animatorListener) {
        if (this.f18714C == null) {
            this.f18714C = new ArrayList<>();
        }
        this.f18714C.add(animatorListener);
    }

    /* renamed from: e0 */
    public final void m9545e0() {
        m9560R(this.f18742z);
    }

    /* renamed from: f */
    public void m9544f(AbstractC4836i abstractC4836i) {
        if (this.f18716E == null) {
            this.f18716E = new ArrayList<>();
        }
        this.f18716E.add(abstractC4836i);
    }

    /* renamed from: f0 */
    public final void m9543f0() {
        Rect rect = this.f18719H;
        mo9505s(rect);
        m9570G(rect);
        this.f18718G.mo9589a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: g0 */
    public void m9541g0(float f) {
        C2606h c2606h = this.f18725i;
        if (c2606h != null) {
            c2606h.m16586Z(f);
        }
    }

    /* renamed from: j */
    C2606h mo9508j() {
        return new C2606h((C2614m) C1081h.m21851c(this.f18724h));
    }

    /* renamed from: k */
    public final Drawable m9537k() {
        return this.f18728l;
    }

    /* renamed from: n */
    public float mo9506n() {
        return this.f18731o;
    }

    /* renamed from: o */
    public boolean m9534o() {
        return this.f18729m;
    }

    /* renamed from: p */
    public final C2567h m9533p() {
        return this.f18740x;
    }

    /* renamed from: q */
    public float m9532q() {
        return this.f18732p;
    }

    /* renamed from: s */
    public void mo9505s(Rect rect) {
        int sizeDimension = this.f18729m ? (this.f18734r - this.f18717F.getSizeDimension()) / 2 : 0;
        float mo9506n = this.f18730n ? mo9506n() + this.f18733q : 0.0f;
        int max = Math.max(sizeDimension, (int) Math.ceil(mo9506n));
        int max2 = Math.max(sizeDimension, (int) Math.ceil(mo9506n * 1.5f));
        rect.set(max, max2, max, max2);
    }

    /* renamed from: t */
    public float m9530t() {
        return this.f18733q;
    }

    /* renamed from: u */
    public final C2614m m9529u() {
        return this.f18724h;
    }

    /* renamed from: v */
    public final C2567h m9528v() {
        return this.f18739w;
    }

    /* renamed from: w */
    public void m9527w(AbstractC4837j abstractC4837j, boolean z) {
        if (m9526y()) {
            return;
        }
        Animator animator = this.f18738v;
        if (animator != null) {
            animator.cancel();
        }
        if (!m9552a0()) {
            this.f18717F.m9468a(z ? 8 : 4, z);
            if (abstractC4837j == null) {
                return;
            }
            abstractC4837j.mo9519b();
            return;
        }
        C2567h c2567h = this.f18740x;
        if (c2567h == null) {
            c2567h = m9536l();
        }
        AnimatorSet m9540h = m9540h(c2567h, 0.0f, 0.0f, 0.0f);
        m9540h.addListener(new C4828a(z, abstractC4837j));
        ArrayList<Animator.AnimatorListener> arrayList = this.f18715D;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                m9540h.addListener(it.next());
            }
        }
        m9540h.start();
    }

    /* renamed from: x */
    public void mo9504x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        C2606h mo9508j = mo9508j();
        this.f18725i = mo9508j;
        mo9508j.setTintList(colorStateList);
        if (mode != null) {
            this.f18725i.setTintMode(mode);
        }
        this.f18725i.m16573g0(-12303292);
        this.f18725i.m16596P(this.f18717F.getContext());
        C2593a c2593a = new C2593a(this.f18725i.m16608D());
        c2593a.setTintList(C2596b.m16618d(colorStateList2));
        this.f18726j = c2593a;
        this.f18728l = new LayerDrawable(new Drawable[]{(Drawable) C1081h.m21851c(this.f18725i), c2593a});
    }

    /* renamed from: y */
    public boolean m9526y() {
        return this.f18717F.getVisibility() == 0 ? this.f18713B == 1 : this.f18713B != 2;
    }

    /* renamed from: z */
    public boolean m9525z() {
        return this.f18717F.getVisibility() != 0 ? this.f18713B == 2 : this.f18713B != 1;
    }
}
