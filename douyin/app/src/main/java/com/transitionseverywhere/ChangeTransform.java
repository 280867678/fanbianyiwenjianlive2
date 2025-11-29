package com.transitionseverywhere;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.Transition;
import com.transitionseverywhere.utils.e;
import com.transitionseverywhere.utils.n;

@TargetApi(21)
/* loaded from: classes2.dex */
public class ChangeTransform extends Transition {
    private static final String n1 = "ChangeTransform";
    private static final String q1 = "android:changeTransform:parent";
    private static final String s1 = "android:changeTransform:intermediateParentMatrix";
    private static final String t1 = "android:changeTransform:intermediateMatrix";
    private static final Property<View, Matrix> v1;
    private boolean k1;
    private boolean l1;
    private Matrix m1;
    private static final String o1 = "android:changeTransform:matrix";
    private static final String p1 = "android:changeTransform:transforms";
    private static final String r1 = "android:changeTransform:parentMatrix";
    private static final String[] u1 = {o1, p1, r1};

    /* loaded from: classes2.dex */
    static class a extends Property<View, Matrix> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Matrix get(View view) {
            return null;
        }

        /* renamed from: a */
        public void set(View view, Matrix matrix) {
            n.a(view, matrix);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter {
        private boolean o0;
        private Matrix p0 = new Matrix();
        final /* synthetic */ boolean q0;
        final /* synthetic */ Matrix r0;
        final /* synthetic */ View s0;
        final /* synthetic */ d t0;

        b(boolean z, Matrix matrix, View view, d dVar) {
            this.q0 = z;
            this.r0 = matrix;
            this.s0 = view;
            this.t0 = dVar;
        }

        private void a(Matrix matrix) {
            this.p0.set(matrix);
            this.s0.setTag(R.id.transitionTransform, this.p0);
            this.t0.a(this.s0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.o0 = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.o0) {
                if (!this.q0 || !ChangeTransform.this.k1) {
                    this.s0.setTag(R.id.transitionTransform, null);
                    this.s0.setTag(R.id.parentMatrix, null);
                } else {
                    a(this.r0);
                }
            }
            ChangeTransform.v1.set(this.s0, null);
            this.t0.a(this.s0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            a((Matrix) ((ValueAnimator) animator).getAnimatedValue());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            ChangeTransform.g(this.s0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class c extends Transition.g {
        private View o0;
        private View p0;
        private Matrix q0;

        public c(View view, View view2, Matrix matrix) {
            this.o0 = view;
            this.p0 = view2;
            this.q0 = matrix;
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void b(Transition transition) {
            transition.b(this);
            n.h(this.o0);
            this.o0.setTag(R.id.transitionTransform, null);
            this.o0.setTag(R.id.parentMatrix, null);
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void c(Transition transition) {
            this.p0.setVisibility(4);
        }

        @Override // com.transitionseverywhere.Transition.g, com.transitionseverywhere.Transition.f
        public void e(Transition transition) {
            this.p0.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final float f9639a;

        /* renamed from: b  reason: collision with root package name */
        public final float f9640b;

        /* renamed from: c  reason: collision with root package name */
        public final float f9641c;

        /* renamed from: d  reason: collision with root package name */
        public final float f9642d;
        public final float e;
        public final float f;
        public final float g;
        public final float h;

        public d(View view) {
            this.f9639a = view.getTranslationX();
            this.f9640b = view.getTranslationY();
            this.f9641c = n.d(view);
            this.f9642d = view.getScaleX();
            this.e = view.getScaleY();
            this.f = view.getRotationX();
            this.g = view.getRotationY();
            this.h = view.getRotation();
        }

        public void a(View view) {
            ChangeTransform.b(view, this.f9639a, this.f9640b, this.f9641c, this.f9642d, this.e, this.f, this.g, this.h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return dVar.f9639a == this.f9639a && dVar.f9640b == this.f9640b && dVar.f9641c == this.f9641c && dVar.f9642d == this.f9642d && dVar.e == this.e && dVar.f == this.f && dVar.g == this.g && dVar.h == this.h;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            v1 = new a(Matrix.class, "animationMatrix");
        } else {
            v1 = null;
        }
    }

    public ChangeTransform() {
        this.k1 = true;
        this.l1 = true;
        this.m1 = new Matrix();
    }

    private void b(ViewGroup viewGroup, n nVar, n nVar2) {
        View view = nVar2.f9679a;
        Matrix matrix = (Matrix) nVar2.f9680b.get(r1);
        Matrix matrix2 = new Matrix(matrix);
        n.c(viewGroup, matrix2);
        Transition transition = this;
        while (true) {
            Transition transition2 = transition.F0;
            if (transition2 == null) {
                break;
            }
            transition = transition2;
        }
        View a2 = n.a(view, viewGroup, matrix2);
        if (a2 != null) {
            transition.a(new c(view, a2, matrix));
        }
        if (nVar.f9679a != nVar2.f9679a) {
            view.setAlpha(0.0f);
        }
        view.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(View view) {
        b(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    public boolean A() {
        return this.l1;
    }

    public boolean B() {
        return this.k1;
    }

    public void c(boolean z) {
        this.l1 = z;
    }

    public void d(boolean z) {
        this.k1 = z;
    }

    @Override // com.transitionseverywhere.Transition
    public String[] s() {
        return u1;
    }

    private void d(n nVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            View view = nVar.f9679a;
            if (view.getVisibility() != 8) {
                nVar.f9680b.put(q1, view.getParent());
                nVar.f9680b.put(p1, new d(view));
                Matrix matrix = view.getMatrix();
                nVar.f9680b.put(o1, (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
                if (this.l1) {
                    Matrix matrix2 = new Matrix();
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    n.b(viewGroup, matrix2);
                    matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
                    nVar.f9680b.put(r1, matrix2);
                    nVar.f9680b.put(t1, view.getTag(R.id.transitionTransform));
                    nVar.f9680b.put(s1, view.getTag(R.id.parentMatrix));
                }
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    public void c(n nVar) {
        d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    public void a(n nVar) {
        d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    public Animator a(ViewGroup viewGroup, n nVar, n nVar2) {
        if (nVar == null || nVar2 == null || Build.VERSION.SDK_INT < 21 || !nVar.f9680b.containsKey(q1) || !nVar2.f9680b.containsKey(q1)) {
            return null;
        }
        boolean z = this.l1 && !a((ViewGroup) nVar.f9680b.get(q1), (ViewGroup) nVar2.f9680b.get(q1));
        Matrix matrix = (Matrix) nVar.f9680b.get(t1);
        if (matrix != null) {
            nVar.f9680b.put(o1, matrix);
        }
        Matrix matrix2 = (Matrix) nVar.f9680b.get(s1);
        if (matrix2 != null) {
            nVar.f9680b.put(r1, matrix2);
        }
        if (z) {
            b(nVar, nVar2);
        }
        ObjectAnimator a2 = a(nVar, nVar2, z);
        if (z && a2 != null && this.k1) {
            b(viewGroup, nVar, nVar2);
        }
        return a2;
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k1 = true;
        this.l1 = true;
        this.m1 = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ChangeTransform);
        this.k1 = obtainStyledAttributes.getBoolean(R.styleable.ChangeTransform_reparentWithOverlay, true);
        this.l1 = obtainStyledAttributes.getBoolean(R.styleable.ChangeTransform_reparent, true);
        obtainStyledAttributes.recycle();
    }

    private void b(n nVar, n nVar2) {
        Matrix matrix = (Matrix) nVar2.f9680b.get(r1);
        nVar2.f9679a.setTag(R.id.parentMatrix, matrix);
        Matrix matrix2 = this.m1;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) nVar.f9680b.get(o1);
        if (matrix3 == null) {
            matrix3 = new Matrix();
            nVar.f9680b.put(o1, matrix3);
        }
        matrix3.postConcat((Matrix) nVar.f9680b.get(r1));
        matrix3.postConcat(matrix2);
    }

    private ObjectAnimator a(n nVar, n nVar2, boolean z) {
        Matrix matrix = (Matrix) nVar.f9680b.get(o1);
        Matrix matrix2 = (Matrix) nVar2.f9680b.get(o1);
        if (matrix == null) {
            matrix = e.f9692a;
        }
        if (matrix2 == null) {
            matrix2 = e.f9692a;
        }
        if (matrix.equals(matrix2)) {
            return null;
        }
        d dVar = (d) nVar2.f9680b.get(p1);
        View view = nVar2.f9679a;
        g(view);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(view, (Property<View, V>) v1, (TypeEvaluator) new e.b(), (Object[]) new Matrix[]{matrix, matrix2});
        b bVar = new b(z, matrix2, view, dVar);
        ofObject.addListener(bVar);
        ofObject.addPauseListener(bVar);
        return ofObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        n.a(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    private boolean a(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (b((View) viewGroup) && b((View) viewGroup2)) {
            n c2 = c((View) viewGroup, true);
            if (c2 == null || viewGroup2 != c2.f9679a) {
                return false;
            }
        } else if (viewGroup != viewGroup2) {
            return false;
        }
        return true;
    }
}
