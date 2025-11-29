package tencent.p311j8;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p342k8.StateListAnimator;
import tencent.p458o0.ViewCompat;
import tencent.p528q8.ShadowViewDelegate;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p559r8.Shapeable;
import tencent.p682v7.AnimationUtils;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p682v7.ImageMatrixProperty;
import tencent.p682v7.MatrixEvaluator;
import tencent.p682v7.MotionSpec;

/* compiled from: FloatingActionButtonImpl.java */
/* renamed from: tencent.j8.h */
/* loaded from: classes.dex */
public class C2606h {

    /* renamed from: F */
    public static final TimeInterpolator f11630F = AnimationUtils.f22477c;

    /* renamed from: G */
    public static final int[] f11631G = {16842919, 16842910};

    /* renamed from: H */
    public static final int[] f11632H = {16843623, 16842908, 16842910};

    /* renamed from: I */
    public static final int[] f11633I = {16842908, 16842910};

    /* renamed from: J */
    public static final int[] f11634J = {16843623, 16842910};

    /* renamed from: K */
    public static final int[] f11635K = {16842910};

    /* renamed from: L */
    public static final int[] f11636L = new int[0];

    /* renamed from: E */
    public ViewTreeObserver.OnPreDrawListener f11641E;

    /* renamed from: a */
    public ShapeAppearanceModel f11642a;

    /* renamed from: b */
    public MaterialShapeDrawable f11643b;

    /* renamed from: c */
    public Drawable f11644c;

    /* renamed from: d */
    public BorderDrawable f11645d;

    /* renamed from: e */
    public Drawable f11646e;

    /* renamed from: f */
    public boolean f11647f;

    /* renamed from: h */
    public float f11649h;

    /* renamed from: i */
    public float f11650i;

    /* renamed from: j */
    public float f11651j;

    /* renamed from: k */
    public int f11652k;

    /* renamed from: l */
    public final StateListAnimator f11653l;

    /* renamed from: m */
    public MotionSpec f11654m;

    /* renamed from: n */
    public MotionSpec f11655n;

    /* renamed from: o */
    public Animator f11656o;

    /* renamed from: p */
    public MotionSpec f11657p;

    /* renamed from: q */
    public MotionSpec f11658q;

    /* renamed from: r */
    public float f11659r;

    /* renamed from: t */
    public int f11661t;

    /* renamed from: v */
    public ArrayList<Animator.AnimatorListener> f11663v;

    /* renamed from: w */
    public ArrayList<Animator.AnimatorListener> f11664w;

    /* renamed from: x */
    public ArrayList<AbstractC2611e> f11665x;

    /* renamed from: y */
    public final FloatingActionButton f11666y;

    /* renamed from: z */
    public final ShadowViewDelegate f11667z;

    /* renamed from: g */
    public boolean f11648g = true;

    /* renamed from: s */
    public float f11660s = 1.0f;

    /* renamed from: u */
    public int f11662u = 0;

    /* renamed from: A */
    public final Rect f11637A = new Rect();

    /* renamed from: B */
    public final RectF f11638B = new RectF();

    /* renamed from: C */
    public final RectF f11639C = new RectF();

    /* renamed from: D */
    public final Matrix f11640D = new Matrix();

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: tencent.j8.h$a */
    /* loaded from: classes.dex */
    public class C2607a extends MatrixEvaluator {
        public C2607a() {
        }

        @Override // android.animation.TypeEvaluator
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            C2606h.this.f11660s = f;
            matrix.getValues(this.f22490a);
            matrix2.getValues(this.f22491b);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.f22491b;
                float f2 = fArr[i];
                float[] fArr2 = this.f22490a;
                fArr[i] = ((f2 - fArr2[i]) * f) + fArr2[i];
            }
            this.f22492c.setValues(this.f22491b);
            return this.f22492c;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: tencent.j8.h$b */
    /* loaded from: classes.dex */
    public class C2608b extends AbstractC2614h {
        public C2608b(C2606h hVar) {
            super(null);
        }

        @Override // tencent.p311j8.C2606h.AbstractC2614h
        /* renamed from: a */
        public float mo7781a() {
            return 0.0f;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: tencent.j8.h$c */
    /* loaded from: classes.dex */
    public class C2609c extends AbstractC2614h {
        public C2609c() {
            super(null);
        }

        @Override // tencent.p311j8.C2606h.AbstractC2614h
        /* renamed from: a */
        public float mo7781a() {
            C2606h hVar = C2606h.this;
            return hVar.f11649h + hVar.f11650i;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: tencent.j8.h$d */
    /* loaded from: classes.dex */
    public class C2610d extends AbstractC2614h {
        public C2610d() {
            super(null);
        }

        @Override // tencent.p311j8.C2606h.AbstractC2614h
        /* renamed from: a */
        public float mo7781a() {
            C2606h hVar = C2606h.this;
            return hVar.f11649h + hVar.f11651j;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: tencent.j8.h$e */
    /* loaded from: classes.dex */
    public interface AbstractC2611e {
        /* renamed from: a */
        void mo7783a();

        /* renamed from: b */
        void mo7782b();
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: tencent.j8.h$f */
    /* loaded from: classes.dex */
    public interface AbstractC2612f {
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: tencent.j8.h$g */
    /* loaded from: classes.dex */
    public class C2613g extends AbstractC2614h {
        public C2613g() {
            super(null);
        }

        @Override // tencent.p311j8.C2606h.AbstractC2614h
        /* renamed from: a */
        public float mo7781a() {
            return C2606h.this.f11649h;
        }
    }

    /* compiled from: FloatingActionButtonImpl.java */
    /* renamed from: tencent.j8.h$h */
    /* loaded from: classes.dex */
    public abstract class AbstractC2614h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public boolean f11668a;

        /* renamed from: b */
        public float f11669b;

        /* renamed from: c */
        public float f11670c;

        public AbstractC2614h(FloatingActionButtonImpl fVar) {
        }

        /* renamed from: a */
        public abstract float mo7781a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C2606h.this.m7784x((int) this.f11670c);
            this.f11668a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f11668a) {
                MaterialShapeDrawable hVar = C2606h.this.f11643b;
                this.f11669b = hVar == null ? 0.0f : hVar.f19615a.f19651o;
                this.f11670c = mo7781a();
                this.f11668a = true;
            }
            C2606h hVar2 = C2606h.this;
            float f = this.f11669b;
            hVar2.m7784x((int) ((valueAnimator.getAnimatedFraction() * (this.f11670c - f)) + f));
        }
    }

    public C2606h(FloatingActionButton floatingActionButton, ShadowViewDelegate bVar) {
        this.f11666y = floatingActionButton;
        this.f11667z = bVar;
        StateListAnimator gVar = new StateListAnimator();
        this.f11653l = gVar;
        gVar.m7408a(f11631G, m7794c(new C2610d()));
        gVar.m7408a(f11632H, m7794c(new C2609c()));
        gVar.m7408a(f11633I, m7794c(new C2609c()));
        gVar.m7408a(f11634J, m7794c(new C2609c()));
        gVar.m7408a(f11635K, m7794c(new C2613g()));
        gVar.m7408a(f11636L, m7794c(new C2608b(this)));
        this.f11659r = floatingActionButton.getRotation();
    }

    /* renamed from: a */
    public final void m7796a(float f, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f11666y.getDrawable();
        if (drawable != null && this.f11661t != 0) {
            RectF rectF = this.f11638B;
            RectF rectF2 = this.f11639C;
            rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            int i = this.f11661t;
            rectF2.set(0.0f, 0.0f, i, i);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            int i2 = this.f11661t;
            matrix.postScale(f, f, i2 / 2.0f, i2 / 2.0f);
        }
    }

    /* renamed from: b */
    public final AnimatorSet m7795b(MotionSpec hVar, float f, float f2, float f3) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f11666y, View.ALPHA, f);
        hVar.m2297f("opacity").m2295a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f11666y, View.SCALE_X, f2);
        hVar.m2297f("scale").m2295a(ofFloat2);
        int i = Build.VERSION.SDK_INT;
        if (i == 26) {
            ofFloat2.setEvaluator(new C2615i(this));
        }
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f11666y, View.SCALE_Y, f2);
        hVar.m2297f("scale").m2295a(ofFloat3);
        if (i == 26) {
            ofFloat3.setEvaluator(new C2615i(this));
        }
        arrayList.add(ofFloat3);
        m7796a(f3, this.f11640D);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f11666y, new ImageMatrixProperty(), new C2607a(), new Matrix(this.f11640D));
        hVar.m2297f("iconScale").m2295a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m2333k0(animatorSet, arrayList);
        return animatorSet;
    }

    /* renamed from: c */
    public final ValueAnimator m7794c(AbstractC2614h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f11630F);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* renamed from: d */
    public float mo7780d() {
        throw null;
    }

    /* renamed from: e */
    public void mo7779e(Rect rect) {
        int sizeDimension = this.f11647f ? (this.f11652k - this.f11666y.getSizeDimension()) / 2 : 0;
        float d = this.f11648g ? mo7780d() + this.f11651j : 0.0f;
        int max = Math.max(sizeDimension, (int) Math.ceil(d));
        int max2 = Math.max(sizeDimension, (int) Math.ceil(d * 1.5f));
        rect.set(max, max2, max, max2);
    }

    /* renamed from: f */
    public void mo7778f(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        throw null;
    }

    /* renamed from: g */
    public boolean m7793g() {
        return this.f11666y.getVisibility() == 0 ? this.f11662u == 1 : this.f11662u != 2;
    }

    /* renamed from: h */
    public boolean m7792h() {
        return this.f11666y.getVisibility() != 0 ? this.f11662u == 2 : this.f11662u != 1;
    }

    /* renamed from: i */
    public void mo7777i() {
        throw null;
    }

    /* renamed from: j */
    public void mo7776j() {
        throw null;
    }

    /* renamed from: k */
    public void mo7775k(int[] iArr) {
        throw null;
    }

    /* renamed from: l */
    public void mo7774l(float f, float f2, float f3) {
        throw null;
    }

    /* renamed from: m */
    public void m7791m() {
        ArrayList<AbstractC2611e> arrayList = this.f11665x;
        if (arrayList != null) {
            Iterator<AbstractC2611e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo7782b();
            }
        }
    }

    /* renamed from: n */
    public void m7790n() {
        ArrayList<AbstractC2611e> arrayList = this.f11665x;
        if (arrayList != null) {
            Iterator<AbstractC2611e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo7783a();
            }
        }
    }

    /* renamed from: o */
    public boolean mo7773o() {
        throw null;
    }

    /* renamed from: p */
    public final void m7789p(float f) {
        this.f11660s = f;
        Matrix matrix = this.f11640D;
        m7796a(f, matrix);
        this.f11666y.setImageMatrix(matrix);
    }

    /* renamed from: q */
    public void mo7772q(ColorStateList colorStateList) {
        throw null;
    }

    /* renamed from: r */
    public final void m7788r(ShapeAppearanceModel lVar) {
        this.f11642a = lVar;
        MaterialShapeDrawable hVar = this.f11643b;
        if (hVar != null) {
            hVar.f19615a.f19637a = lVar;
            hVar.invalidateSelf();
        }
        Drawable drawable = this.f11644c;
        if (drawable instanceof Shapeable) {
            ((Shapeable) drawable).setShapeAppearanceModel(lVar);
        }
        BorderDrawable cVar = this.f11645d;
        if (cVar != null) {
            cVar.f11620o = lVar;
            cVar.invalidateSelf();
        }
    }

    /* renamed from: s */
    public boolean mo7771s() {
        throw null;
    }

    /* renamed from: t */
    public final boolean m7787t() {
        FloatingActionButton floatingActionButton = this.f11666y;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        return floatingActionButton.isLaidOut() && !this.f11666y.isInEditMode();
    }

    /* renamed from: u */
    public final boolean m7786u() {
        return !this.f11647f || this.f11666y.getSizeDimension() >= this.f11652k;
    }

    /* renamed from: v */
    public void mo7770v() {
        throw null;
    }

    /* renamed from: w */
    public final void m7785w() {
        Rect rect = this.f11637A;
        mo7779e(rect);
        AppOpsManagerCompat.m9003e(this.f11646e, "Didn't initialize content background");
        if (mo7771s()) {
            InsetDrawable insetDrawable = new InsetDrawable(this.f11646e, rect.left, rect.top, rect.right, rect.bottom);
            FloatingActionButton.C0396b bVar = (FloatingActionButton.C0396b) this.f11667z;
            Objects.requireNonNull(bVar);
            C2606h.super.setBackgroundDrawable(insetDrawable);
        } else {
            ShadowViewDelegate bVar2 = this.f11667z;
            Drawable drawable = this.f11646e;
            FloatingActionButton.C0396b bVar3 = (FloatingActionButton.C0396b) bVar2;
            Objects.requireNonNull(bVar3);
            if (drawable != null) {
                C2606h.super.setBackgroundDrawable(drawable);
            }
        }
        ShadowViewDelegate bVar4 = this.f11667z;
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        FloatingActionButton.C0396b bVar5 = (FloatingActionButton.C0396b) bVar4;
        FloatingActionButton.this.f2224m.set(i, i2, i3, i4);
        FloatingActionButton floatingActionButton = FloatingActionButton.this;
        int i5 = floatingActionButton.f2221j;
        floatingActionButton.setPadding(i + i5, i2 + i5, i3 + i5, i4 + i5);
    }

    /* renamed from: x */
    public void m7784x(float f) {
        MaterialShapeDrawable hVar = this.f11643b;
        if (hVar != null) {
            MaterialShapeDrawable.C5077b bVar = hVar.f19615a;
            if (bVar.f19651o != f) {
                bVar.f19651o = f;
                hVar.m3878B();
            }
        }
    }
}
