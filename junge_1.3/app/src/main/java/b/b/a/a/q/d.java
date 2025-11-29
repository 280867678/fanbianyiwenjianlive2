package b.b.a.a.q;

import a.h.j.m;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.StateSet;
import android.view.View;
import android.view.ViewTreeObserver;
import b.b.a.a.r.l;
import b.b.a.a.x.j;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public j f2219a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2220b;

    /* renamed from: d  reason: collision with root package name */
    public float f2222d;

    /* renamed from: e  reason: collision with root package name */
    public float f2223e;

    /* renamed from: f  reason: collision with root package name */
    public float f2224f;

    /* renamed from: g  reason: collision with root package name */
    public final l f2225g;
    public b.b.a.a.c.g h;
    public b.b.a.a.c.g i;
    public Animator j;
    public b.b.a.a.c.g k;
    public b.b.a.a.c.g l;
    public float m;
    public ArrayList<Animator.AnimatorListener> p;
    public ArrayList<Animator.AnimatorListener> q;
    public ArrayList<e> r;
    public final FloatingActionButton s;
    public final b.b.a.a.w.b t;
    public ViewTreeObserver.OnPreDrawListener y;
    public static final TimeInterpolator z = b.b.a.a.c.a.f2031c;
    public static final int[] A = {16842919, 16842910};
    public static final int[] B = {16843623, 16842908, 16842910};
    public static final int[] C = {16842908, 16842910};
    public static final int[] D = {16843623, 16842910};
    public static final int[] E = {16842910};
    public static final int[] F = new int[0];

    /* renamed from: c  reason: collision with root package name */
    public boolean f2221c = true;
    public float n = 1.0f;
    public int o = 0;
    public final Rect u = new Rect();
    public final RectF v = new RectF();
    public final RectF w = new RectF();
    public final Matrix x = new Matrix();

    /* loaded from: classes.dex */
    public class a extends b.b.a.a.c.f {
        public a() {
        }

        @Override // android.animation.TypeEvaluator
        public Matrix evaluate(float f2, Matrix matrix, Matrix matrix2) {
            d.this.n = f2;
            matrix.getValues(this.f2039a);
            matrix2.getValues(this.f2040b);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.f2040b;
                float f3 = fArr[i];
                float[] fArr2 = this.f2039a;
                fArr[i] = ((f3 - fArr2[i]) * f2) + fArr2[i];
            }
            this.f2041c.setValues(this.f2040b);
            return this.f2041c;
        }
    }

    /* loaded from: classes.dex */
    public class b extends h {
        public b(d dVar) {
            super(null);
        }

        @Override // b.b.a.a.q.d.h
        public float a() {
            return 0.0f;
        }
    }

    /* loaded from: classes.dex */
    public class c extends h {
        public c() {
            super(null);
        }

        @Override // b.b.a.a.q.d.h
        public float a() {
            d dVar = d.this;
            return dVar.f2222d + dVar.f2223e;
        }
    }

    /* renamed from: b.b.a.a.q.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0044d extends h {
        public C0044d() {
            super(null);
        }

        @Override // b.b.a.a.q.d.h
        public float a() {
            d dVar = d.this;
            return dVar.f2222d + dVar.f2224f;
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void a();

        void b();
    }

    /* loaded from: classes.dex */
    public interface f {
    }

    /* loaded from: classes.dex */
    public class g extends h {
        public g() {
            super(null);
        }

        @Override // b.b.a.a.q.d.h
        public float a() {
            return d.this.f2222d;
        }
    }

    /* loaded from: classes.dex */
    public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        public boolean f2230a;

        /* renamed from: b  reason: collision with root package name */
        public float f2231b;

        public h(b.b.a.a.q.b bVar) {
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d.this.getClass();
            this.f2230a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f2230a) {
                d.this.getClass();
                this.f2231b = a();
                this.f2230a = true;
            }
            d dVar = d.this;
            valueAnimator.getAnimatedFraction();
            dVar.getClass();
        }
    }

    public d(FloatingActionButton floatingActionButton, b.b.a.a.w.b bVar) {
        this.s = floatingActionButton;
        this.t = bVar;
        l lVar = new l();
        this.f2225g = lVar;
        lVar.a(A, b(new C0044d()));
        lVar.a(B, b(new c()));
        lVar.a(C, b(new c()));
        lVar.a(D, b(new c()));
        lVar.a(E, b(new g()));
        lVar.a(F, b(new b(this)));
        this.m = floatingActionButton.getRotation();
    }

    public final AnimatorSet a(b.b.a.a.c.g gVar, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.s, View.ALPHA, f2);
        gVar.d("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.s, View.SCALE_X, f3);
        gVar.d("scale").a(ofFloat2);
        int i = Build.VERSION.SDK_INT;
        if (i == 26) {
            ofFloat2.setEvaluator(new b.b.a.a.q.e(this));
        }
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.s, View.SCALE_Y, f3);
        gVar.d("scale").a(ofFloat3);
        if (i == 26) {
            ofFloat3.setEvaluator(new b.b.a.a.q.e(this));
        }
        arrayList.add(ofFloat3);
        this.x.reset();
        this.s.getDrawable();
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.s, new b.b.a.a.c.e(), new a(), new Matrix(this.x));
        gVar.d("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        b.b.a.a.a.J(animatorSet, arrayList);
        return animatorSet;
    }

    public final ValueAnimator b(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(z);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public float c() {
        return this.f2222d;
    }

    public void d(Rect rect) {
        int i = 0;
        if (this.f2220b) {
            i = (0 - this.s.getSizeDimension()) / 2;
        }
        float c2 = this.f2221c ? c() + this.f2224f : 0.0f;
        int max = Math.max(i, (int) Math.ceil(c2));
        int max2 = Math.max(i, (int) Math.ceil(c2 * 1.5f));
        rect.set(max, max2, max, max2);
    }

    public boolean e() {
        return this.s.getVisibility() == 0 ? this.o == 1 : this.o != 2;
    }

    public boolean f() {
        return this.s.getVisibility() != 0 ? this.o == 2 : this.o != 1;
    }

    public void g() {
        l lVar = this.f2225g;
        ValueAnimator valueAnimator = lVar.f2274c;
        if (valueAnimator != null) {
            valueAnimator.end();
            lVar.f2274c = null;
        }
    }

    public void h() {
    }

    public void i(int[] iArr) {
        l.b bVar;
        ValueAnimator valueAnimator;
        l lVar = this.f2225g;
        int size = lVar.f2272a.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                bVar = null;
                break;
            }
            bVar = lVar.f2272a.get(i);
            if (StateSet.stateSetMatches(bVar.f2277a, iArr)) {
                break;
            }
            i++;
        }
        l.b bVar2 = lVar.f2273b;
        if (bVar != bVar2) {
            if (!(bVar2 == null || (valueAnimator = lVar.f2274c) == null)) {
                valueAnimator.cancel();
                lVar.f2274c = null;
            }
            lVar.f2273b = bVar;
            if (bVar != null) {
                ValueAnimator valueAnimator2 = bVar.f2278b;
                lVar.f2274c = valueAnimator2;
                valueAnimator2.start();
            }
        }
    }

    public void j(float f2, float f3, float f4) {
        t();
        throw null;
    }

    public void k() {
        ArrayList<e> arrayList = this.r;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void l() {
        ArrayList<e> arrayList = this.r;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public boolean m() {
        return true;
    }

    public final void n(float f2) {
        this.n = f2;
        Matrix matrix = this.x;
        matrix.reset();
        this.s.getDrawable();
        this.s.setImageMatrix(matrix);
    }

    public void o(ColorStateList colorStateList) {
    }

    public boolean p() {
        return true;
    }

    public final boolean q() {
        return m.m(this.s) && !this.s.isInEditMode();
    }

    public final boolean r() {
        return !this.f2220b || this.s.getSizeDimension() >= 0;
    }

    public void s() {
        int i;
        FloatingActionButton floatingActionButton;
        if (Build.VERSION.SDK_INT == 19) {
            if (this.m % 90.0f != 0.0f) {
                i = 1;
                if (this.s.getLayerType() != 1) {
                    floatingActionButton = this.s;
                } else {
                    return;
                }
            } else if (this.s.getLayerType() != 0) {
                floatingActionButton = this.s;
                i = 0;
            } else {
                return;
            }
            floatingActionButton.setLayerType(i, null);
        }
    }

    public final void t() {
        Rect rect = this.u;
        d(rect);
        a.h.b.g.f(null, "Didn't initialize content background");
        if (p()) {
            InsetDrawable insetDrawable = new InsetDrawable((Drawable) null, rect.left, rect.top, rect.right, rect.bottom);
            FloatingActionButton.b bVar = (FloatingActionButton.b) this.t;
            bVar.getClass();
            d.super.setBackgroundDrawable(insetDrawable);
        } else {
            ((FloatingActionButton.b) this.t).getClass();
        }
        b.b.a.a.w.b bVar2 = this.t;
        int i = rect.left;
        FloatingActionButton.this.getClass();
        throw null;
    }
}
