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
import androidx.core.graphics.drawable.C0474a;
import com.google.android.material.internal.C4848i;
import java.util.ArrayList;
import java.util.Iterator;
import p006b.p028g.p037k.C1063h;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2528a;
import p063c.p118i.p119a.p166b.p168m.C2542a;
import p063c.p118i.p119a.p166b.p168m.C2543b;
import p063c.p118i.p119a.p166b.p168m.C2547f;
import p063c.p118i.p119a.p166b.p168m.C2548g;
import p063c.p118i.p119a.p166b.p168m.C2549h;
import p063c.p118i.p119a.p166b.p178w.C2575a;
import p063c.p118i.p119a.p166b.p178w.C2578b;
import p063c.p118i.p119a.p166b.p179x.AbstractC2580b;
import p063c.p118i.p119a.p166b.p180y.AbstractC2612p;
import p063c.p118i.p119a.p166b.p180y.C2588h;
import p063c.p118i.p119a.p166b.p180y.C2592i;
import p063c.p118i.p119a.p166b.p180y.C2596m;

/* renamed from: com.google.android.material.floatingactionbutton.d */
/* loaded from: classes.dex */
public class C4803d {

    /* renamed from: a */
    static final TimeInterpolator f18692a = C2542a.f11726c;

    /* renamed from: b */
    static final int[] f18693b = {16842919, 16842910};

    /* renamed from: c */
    static final int[] f18694c = {16843623, 16842908, 16842910};

    /* renamed from: d */
    static final int[] f18695d = {16842908, 16842910};

    /* renamed from: e */
    static final int[] f18696e = {16843623, 16842910};

    /* renamed from: f */
    static final int[] f18697f = {16842910};

    /* renamed from: g */
    static final int[] f18698g = new int[0];

    /* renamed from: A */
    private int f18699A;

    /* renamed from: C */
    private ArrayList<Animator.AnimatorListener> f18701C;

    /* renamed from: D */
    private ArrayList<Animator.AnimatorListener> f18702D;

    /* renamed from: E */
    private ArrayList<AbstractC4812i> f18703E;

    /* renamed from: F */
    final FloatingActionButton f18704F;

    /* renamed from: G */
    final AbstractC2580b f18705G;

    /* renamed from: L */
    private ViewTreeObserver.OnPreDrawListener f18710L;

    /* renamed from: h */
    C2596m f18711h;

    /* renamed from: i */
    C2588h f18712i;

    /* renamed from: j */
    Drawable f18713j;

    /* renamed from: k */
    C4800c f18714k;

    /* renamed from: l */
    Drawable f18715l;

    /* renamed from: m */
    boolean f18716m;

    /* renamed from: o */
    float f18718o;

    /* renamed from: p */
    float f18719p;

    /* renamed from: q */
    float f18720q;

    /* renamed from: r */
    int f18721r;

    /* renamed from: s */
    private final C4848i f18722s;

    /* renamed from: t */
    private C2549h f18723t;

    /* renamed from: u */
    private C2549h f18724u;

    /* renamed from: v */
    private Animator f18725v;

    /* renamed from: w */
    private C2549h f18726w;

    /* renamed from: x */
    private C2549h f18727x;

    /* renamed from: y */
    private float f18728y;

    /* renamed from: n */
    boolean f18717n = true;

    /* renamed from: z */
    private float f18729z = 1.0f;

    /* renamed from: B */
    private int f18700B = 0;

    /* renamed from: H */
    private final Rect f18706H = new Rect();

    /* renamed from: I */
    private final RectF f18707I = new RectF();

    /* renamed from: J */
    private final RectF f18708J = new RectF();

    /* renamed from: K */
    private final Matrix f18709K = new Matrix();

    /* renamed from: com.google.android.material.floatingactionbutton.d$a */
    /* loaded from: classes.dex */
    public class C4804a extends AnimatorListenerAdapter {

        /* renamed from: a */
        private boolean f18730a;

        /* renamed from: b */
        final /* synthetic */ boolean f18731b;

        /* renamed from: c */
        final /* synthetic */ AbstractC4813j f18732c;

        C4804a(boolean z, AbstractC4813j abstractC4813j) {
            C4803d.this = r1;
            this.f18731b = z;
            this.f18732c = abstractC4813j;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f18730a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4803d.this.f18700B = 0;
            C4803d.this.f18725v = null;
            if (!this.f18730a) {
                FloatingActionButton floatingActionButton = C4803d.this.f18704F;
                boolean z = this.f18731b;
                floatingActionButton.mo17474a(z ? 8 : 4, z);
                AbstractC4813j abstractC4813j = this.f18732c;
                if (abstractC4813j == null) {
                    return;
                }
                abstractC4813j.mo17292b();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4803d.this.f18704F.mo17474a(0, this.f18731b);
            C4803d.this.f18700B = 1;
            C4803d.this.f18725v = animator;
            this.f18730a = false;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$b */
    /* loaded from: classes.dex */
    public class C4805b extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ boolean f18734a;

        /* renamed from: b */
        final /* synthetic */ AbstractC4813j f18735b;

        C4805b(boolean z, AbstractC4813j abstractC4813j) {
            C4803d.this = r1;
            this.f18734a = z;
            this.f18735b = abstractC4813j;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4803d.this.f18700B = 0;
            C4803d.this.f18725v = null;
            AbstractC4813j abstractC4813j = this.f18735b;
            if (abstractC4813j != null) {
                abstractC4813j.mo17291a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C4803d.this.f18704F.mo17474a(0, this.f18734a);
            C4803d.this.f18700B = 2;
            C4803d.this.f18725v = animator;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$c */
    /* loaded from: classes.dex */
    public class C4806c extends C2548g {
        C4806c() {
            C4803d.this = r1;
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            C4803d.this.f18729z = f;
            return super.mo9180a(f, matrix, matrix2);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$d */
    /* loaded from: classes.dex */
    public class C4807d implements TypeEvaluator<Float> {

        /* renamed from: a */
        FloatEvaluator f18738a = new FloatEvaluator();

        C4807d() {
            C4803d.this = r1;
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public Float evaluate(float f, Float f2, Float f3) {
            float floatValue = this.f18738a.evaluate(f, (Number) f2, (Number) f3).floatValue();
            if (floatValue < 0.1f) {
                floatValue = 0.0f;
            }
            return Float.valueOf(floatValue);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$e */
    /* loaded from: classes.dex */
    public class ViewTreeObserver$OnPreDrawListenerC4808e implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserver$OnPreDrawListenerC4808e() {
            C4803d.this = r1;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            C4803d.this.mo17333H();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$f */
    /* loaded from: classes.dex */
    public class C4809f extends AbstractC4815l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4809f() {
            super(r2, null);
            C4803d.this = r2;
        }

        @Override // com.google.android.material.floatingactionbutton.C4803d.AbstractC4815l
        /* renamed from: a */
        protected float mo17384a() {
            return 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$g */
    /* loaded from: classes.dex */
    public class C4810g extends AbstractC4815l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4810g() {
            super(r2, null);
            C4803d.this = r2;
        }

        @Override // com.google.android.material.floatingactionbutton.C4803d.AbstractC4815l
        /* renamed from: a */
        protected float mo17384a() {
            C4803d c4803d = C4803d.this;
            return c4803d.f18718o + c4803d.f18719p;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$h */
    /* loaded from: classes.dex */
    public class C4811h extends AbstractC4815l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4811h() {
            super(r2, null);
            C4803d.this = r2;
        }

        @Override // com.google.android.material.floatingactionbutton.C4803d.AbstractC4815l
        /* renamed from: a */
        protected float mo17384a() {
            C4803d c4803d = C4803d.this;
            return c4803d.f18718o + c4803d.f18720q;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$i */
    /* loaded from: classes.dex */
    public interface AbstractC4812i {
        /* renamed from: a */
        void mo17293a();

        /* renamed from: b */
        void mo17294b();
    }

    /* renamed from: com.google.android.material.floatingactionbutton.d$j */
    /* loaded from: classes.dex */
    public interface AbstractC4813j {
        /* renamed from: a */
        void mo17291a();

        /* renamed from: b */
        void mo17292b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$k */
    /* loaded from: classes.dex */
    public class C4814k extends AbstractC4815l {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4814k() {
            super(r2, null);
            C4803d.this = r2;
        }

        @Override // com.google.android.material.floatingactionbutton.C4803d.AbstractC4815l
        /* renamed from: a */
        protected float mo17384a() {
            return C4803d.this.f18718o;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.material.floatingactionbutton.d$l */
    /* loaded from: classes.dex */
    public abstract class AbstractC4815l extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private boolean f18745a;

        /* renamed from: b */
        private float f18746b;

        /* renamed from: c */
        private float f18747c;

        private AbstractC4815l() {
            C4803d.this = r1;
        }

        /* synthetic */ AbstractC4815l(C4803d c4803d, C4804a c4804a) {
            this();
        }

        /* renamed from: a */
        protected abstract float mo17384a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C4803d.this.mo17360g0((int) this.f18747c);
            this.f18745a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f18745a) {
                C2588h c2588h = C4803d.this.f18712i;
                this.f18746b = c2588h == null ? 0.0f : c2588h.mo9332w();
                this.f18747c = mo17384a();
                this.f18745a = true;
            }
            C4803d c4803d = C4803d.this;
            float f = this.f18746b;
            c4803d.mo17360g0((int) (f + ((this.f18747c - f) * valueAnimator.getAnimatedFraction())));
        }
    }

    public C4803d(FloatingActionButton floatingActionButton, AbstractC2580b abstractC2580b) {
        this.f18704F = floatingActionButton;
        this.f18705G = abstractC2580b;
        C4848i c4848i = new C4848i();
        this.f18722s = c4848i;
        c4848i.mo17560a(f18693b, m21434i(new C4811h()));
        c4848i.mo17560a(f18694c, m21434i(new C4810g()));
        c4848i.mo17560a(f18695d, m21434i(new C4810g()));
        c4848i.mo17560a(f18696e, m21434i(new C4810g()));
        c4848i.mo17560a(f18697f, m21434i(new C4814k()));
        c4848i.mo17560a(f18698g, m21434i(new C4809f()));
        this.f18728y = floatingActionButton.getRotation();
    }

    /* renamed from: a0 */
    private boolean m21428a0() {
        return C1132w.m6283S(this.f18704F) && !this.f18704F.isInEditMode();
    }

    /* renamed from: g */
    private void m21431g(float f, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f18704F.getDrawable();
        if (drawable == null || this.f18699A == 0) {
            return;
        }
        RectF rectF = this.f18707I;
        RectF rectF2 = this.f18708J;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i = this.f18699A;
        rectF2.set(0.0f, 0.0f, i, i);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i2 = this.f18699A;
        matrix.postScale(f, f, i2 / 2.0f, i2 / 2.0f);
    }

    /* renamed from: h */
    private AnimatorSet m21432h(C2549h c2549h, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f18704F, View.ALPHA, f);
        c2549h.mo9184h("opacity").mo9192a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f18704F, View.SCALE_X, f2);
        c2549h.mo9184h("scale").mo9192a(ofFloat2);
        m21433h0(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f18704F, View.SCALE_Y, f2);
        c2549h.mo9184h("scale").mo9192a(ofFloat3);
        m21433h0(ofFloat3);
        arrayList.add(ofFloat3);
        m21431g(f3, this.f18709K);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f18704F, new C2547f(), new C4806c(), new Matrix(this.f18709K));
        c2549h.mo9184h("iconScale").mo9192a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        C2543b.m12644a(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: h0 */
    private void m21433h0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new C4807d());
    }

    /* renamed from: i */
    private ValueAnimator m21434i(AbstractC4815l abstractC4815l) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f18692a);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(abstractC4815l);
        valueAnimator.addUpdateListener(abstractC4815l);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* renamed from: l */
    private C2549h m21435l() {
        if (this.f18724u == null) {
            this.f18724u = C2549h.m12657d(this.f18704F.getContext(), C2528a.f10830a);
        }
        return (C2549h) C1063h.m5965c(this.f18724u);
    }

    /* renamed from: m */
    private C2549h m21436m() {
        if (this.f18723t == null) {
            this.f18723t = C2549h.m12657d(this.f18704F.getContext(), C2528a.f10831b);
        }
        return (C2549h) C1063h.m5965c(this.f18723t);
    }

    /* renamed from: r */
    private ViewTreeObserver.OnPreDrawListener m21437r() {
        if (this.f18710L == null) {
            this.f18710L = new ViewTreeObserver$OnPreDrawListenerC4808e();
        }
        return this.f18710L;
    }

    /* renamed from: A */
    public void mo17326A() {
        this.f18722s.mo17561c();
    }

    /* renamed from: B */
    public void mo17327B() {
        C2588h c2588h = this.f18712i;
        if (c2588h != null) {
            C2592i.m12899f(this.f18704F, c2588h);
        }
        if (mo17336K()) {
            this.f18704F.getViewTreeObserver().addOnPreDrawListener(m21437r());
        }
    }

    /* renamed from: C */
    public void mo17328C() {
    }

    /* renamed from: D */
    public void mo17329D() {
        ViewTreeObserver viewTreeObserver = this.f18704F.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f18710L;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.f18710L = null;
        }
    }

    /* renamed from: E */
    public void mo17330E(int[] iArr) {
        this.f18722s.mo17562d(iArr);
    }

    /* renamed from: F */
    void mo17331F(float f, float f2, float f3) {
        mo17359f0();
        mo17360g0(f);
    }

    /* renamed from: G */
    void mo17332G(Rect rect) {
        AbstractC2580b abstractC2580b;
        Drawable drawable;
        C1063h.m5966d(this.f18715l, "Didn't initialize content background");
        if (mo17351Z()) {
            drawable = new InsetDrawable(this.f18715l, rect.left, rect.top, rect.right, rect.bottom);
            abstractC2580b = this.f18705G;
        } else {
            abstractC2580b = this.f18705G;
            drawable = this.f18715l;
        }
        abstractC2580b.mo9274b(drawable);
    }

    /* renamed from: H */
    void mo17333H() {
        float rotation = this.f18704F.getRotation();
        if (this.f18728y != rotation) {
            this.f18728y = rotation;
            mo17355d0();
        }
    }

    /* renamed from: I */
    public void mo17334I() {
        ArrayList<AbstractC4812i> arrayList = this.f18703E;
        if (arrayList != null) {
            Iterator<AbstractC4812i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo17294b();
            }
        }
    }

    /* renamed from: J */
    public void mo17335J() {
        ArrayList<AbstractC4812i> arrayList = this.f18703E;
        if (arrayList != null) {
            Iterator<AbstractC4812i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo17293a();
            }
        }
    }

    /* renamed from: K */
    boolean mo17336K() {
        return true;
    }

    /* renamed from: L */
    public void mo17337L(ColorStateList colorStateList) {
        C2588h c2588h = this.f18712i;
        if (c2588h != null) {
            c2588h.setTintList(colorStateList);
        }
        C4800c c4800c = this.f18714k;
        if (c4800c != null) {
            c4800c.mo17310c(colorStateList);
        }
    }

    /* renamed from: M */
    public void mo17338M(PorterDuff.Mode mode) {
        C2588h c2588h = this.f18712i;
        if (c2588h != null) {
            c2588h.setTintMode(mode);
        }
    }

    /* renamed from: N */
    public final void mo17339N(float f) {
        if (this.f18718o != f) {
            this.f18718o = f;
            mo17331F(f, this.f18719p, this.f18720q);
        }
    }

    /* renamed from: O */
    public void mo17340O(boolean z) {
        this.f18716m = z;
    }

    /* renamed from: P */
    public final void mo17341P(C2549h c2549h) {
        this.f18727x = c2549h;
    }

    /* renamed from: Q */
    public final void mo17342Q(float f) {
        if (this.f18719p != f) {
            this.f18719p = f;
            mo17331F(this.f18718o, f, this.f18720q);
        }
    }

    /* renamed from: R */
    final void mo17343R(float f) {
        this.f18729z = f;
        Matrix matrix = this.f18709K;
        m21431g(f, matrix);
        this.f18704F.setImageMatrix(matrix);
    }

    /* renamed from: S */
    public final void mo17344S(int i) {
        if (this.f18699A != i) {
            this.f18699A = i;
            mo17357e0();
        }
    }

    /* renamed from: T */
    public void mo17345T(int i) {
        this.f18721r = i;
    }

    /* renamed from: U */
    public final void mo17346U(float f) {
        if (this.f18720q != f) {
            this.f18720q = f;
            mo17331F(this.f18718o, this.f18719p, f);
        }
    }

    /* renamed from: V */
    public void mo17347V(ColorStateList colorStateList) {
        Drawable drawable = this.f18713j;
        if (drawable != null) {
            C0474a.m2575o(drawable, C2578b.m12805d(colorStateList));
        }
    }

    /* renamed from: W */
    public void mo17348W(boolean z) {
        this.f18717n = z;
        mo17359f0();
    }

    /* renamed from: X */
    public final void mo17349X(C2596m c2596m) {
        this.f18711h = c2596m;
        C2588h c2588h = this.f18712i;
        if (c2588h != null) {
            c2588h.setShapeAppearanceModel(c2596m);
        }
        Drawable drawable = this.f18713j;
        if (drawable instanceof AbstractC2612p) {
            ((AbstractC2612p) drawable).setShapeAppearanceModel(c2596m);
        }
        C4800c c4800c = this.f18714k;
        if (c4800c != null) {
            c4800c.mo17314f(c2596m);
        }
    }

    /* renamed from: Y */
    public final void mo17350Y(C2549h c2549h) {
        this.f18726w = c2549h;
    }

    /* renamed from: Z */
    boolean mo17351Z() {
        return true;
    }

    /* renamed from: b0 */
    public final boolean mo17352b0() {
        return !this.f18716m || this.f18704F.getSizeDimension() >= this.f18721r;
    }

    /* renamed from: c0 */
    public void mo17353c0(AbstractC4813j abstractC4813j, boolean z) {
        if (mo17374z()) {
            return;
        }
        Animator animator = this.f18725v;
        if (animator != null) {
            animator.cancel();
        }
        if (!m21428a0()) {
            this.f18704F.mo17474a(0, z);
            this.f18704F.setAlpha(1.0f);
            this.f18704F.setScaleY(1.0f);
            this.f18704F.setScaleX(1.0f);
            mo17343R(1.0f);
            if (abstractC4813j == null) {
                return;
            }
            abstractC4813j.mo17291a();
            return;
        }
        if (this.f18704F.getVisibility() != 0) {
            this.f18704F.setAlpha(0.0f);
            this.f18704F.setScaleY(0.0f);
            this.f18704F.setScaleX(0.0f);
            mo17343R(0.0f);
        }
        C2549h c2549h = this.f18726w;
        if (c2549h == null) {
            c2549h = m21436m();
        }
        AnimatorSet m21432h = m21432h(c2549h, 1.0f, 1.0f, 1.0f);
        m21432h.addListener(new C4805b(z, abstractC4813j));
        ArrayList<Animator.AnimatorListener> arrayList = this.f18701C;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                m21432h.addListener(it.next());
            }
        }
        m21432h.start();
    }

    /* renamed from: d */
    public void mo17354d(Animator.AnimatorListener animatorListener) {
        if (this.f18702D == null) {
            this.f18702D = new ArrayList<>();
        }
        this.f18702D.add(animatorListener);
    }

    /* renamed from: d0 */
    void mo17355d0() {
        FloatingActionButton floatingActionButton;
        int i;
        if (Build.VERSION.SDK_INT == 19) {
            if (this.f18728y % 90.0f != 0.0f) {
                i = 1;
                if (this.f18704F.getLayerType() != 1) {
                    floatingActionButton = this.f18704F;
                    floatingActionButton.setLayerType(i, null);
                }
            } else if (this.f18704F.getLayerType() != 0) {
                floatingActionButton = this.f18704F;
                i = 0;
                floatingActionButton.setLayerType(i, null);
            }
        }
        C2588h c2588h = this.f18712i;
        if (c2588h != null) {
            c2588h.mo9316h0((int) this.f18728y);
        }
    }

    /* renamed from: e */
    public void mo17356e(Animator.AnimatorListener animatorListener) {
        if (this.f18701C == null) {
            this.f18701C = new ArrayList<>();
        }
        this.f18701C.add(animatorListener);
    }

    /* renamed from: e0 */
    public final void mo17357e0() {
        mo17343R(this.f18729z);
    }

    /* renamed from: f */
    public void mo17358f(AbstractC4812i abstractC4812i) {
        if (this.f18703E == null) {
            this.f18703E = new ArrayList<>();
        }
        this.f18703E.add(abstractC4812i);
    }

    /* renamed from: f0 */
    public final void mo17359f0() {
        Rect rect = this.f18706H;
        mo17367s(rect);
        mo17332G(rect);
        this.f18705G.mo9273a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: g0 */
    public void mo17360g0(float f) {
        C2588h c2588h = this.f18712i;
        if (c2588h != null) {
            c2588h.mo9302Z(f);
        }
    }

    /* renamed from: j */
    C2588h mo17361j() {
        return new C2588h((C2596m) C1063h.m5965c(this.f18711h));
    }

    /* renamed from: k */
    public final Drawable mo17362k() {
        return this.f18715l;
    }

    /* renamed from: n */
    public float mo17363n() {
        return this.f18718o;
    }

    /* renamed from: o */
    public boolean mo17364o() {
        return this.f18716m;
    }

    /* renamed from: p */
    public final C2549h mo17365p() {
        return this.f18727x;
    }

    /* renamed from: q */
    public float mo17366q() {
        return this.f18719p;
    }

    /* renamed from: s */
    public void mo17367s(Rect rect) {
        int sizeDimension = this.f18716m ? (this.f18721r - this.f18704F.getSizeDimension()) / 2 : 0;
        float mo17363n = this.f18717n ? mo17363n() + this.f18720q : 0.0f;
        int max = Math.max(sizeDimension, (int) Math.ceil(mo17363n));
        int max2 = Math.max(sizeDimension, (int) Math.ceil(mo17363n * 1.5f));
        rect.set(max, max2, max, max2);
    }

    /* renamed from: t */
    public float mo17368t() {
        return this.f18720q;
    }

    /* renamed from: u */
    public final C2596m mo17369u() {
        return this.f18711h;
    }

    /* renamed from: v */
    public final C2549h mo17370v() {
        return this.f18726w;
    }

    /* renamed from: w */
    public void mo17371w(AbstractC4813j abstractC4813j, boolean z) {
        if (mo17373y()) {
            return;
        }
        Animator animator = this.f18725v;
        if (animator != null) {
            animator.cancel();
        }
        if (!m21428a0()) {
            this.f18704F.mo17474a(z ? 8 : 4, z);
            if (abstractC4813j == null) {
                return;
            }
            abstractC4813j.mo17292b();
            return;
        }
        C2549h c2549h = this.f18727x;
        if (c2549h == null) {
            c2549h = m21435l();
        }
        AnimatorSet m21432h = m21432h(c2549h, 0.0f, 0.0f, 0.0f);
        m21432h.addListener(new C4804a(z, abstractC4813j));
        ArrayList<Animator.AnimatorListener> arrayList = this.f18702D;
        if (arrayList != null) {
            Iterator<Animator.AnimatorListener> it = arrayList.iterator();
            while (it.hasNext()) {
                m21432h.addListener(it.next());
            }
        }
        m21432h.start();
    }

    /* renamed from: x */
    public void mo17372x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        C2588h mo17361j = mo17361j();
        this.f18712i = mo17361j;
        mo17361j.setTintList(colorStateList);
        if (mode != null) {
            this.f18712i.setTintMode(mode);
        }
        this.f18712i.mo9309g0(-12303292);
        this.f18712i.mo9296P(this.f18704F.getContext());
        C2575a c2575a = new C2575a(this.f18712i.mo9288D());
        c2575a.setTintList(C2578b.m12805d(colorStateList2));
        this.f18713j = c2575a;
        this.f18715l = new LayerDrawable(new Drawable[]{(Drawable) C1063h.m5965c(this.f18712i), c2575a});
    }

    /* renamed from: y */
    public boolean mo17373y() {
        return this.f18704F.getVisibility() == 0 ? this.f18700B == 1 : this.f18700B != 2;
    }

    /* renamed from: z */
    public boolean mo17374z() {
        return this.f18704F.getVisibility() != 0 ? this.f18700B == 2 : this.f18700B != 1;
    }
}
