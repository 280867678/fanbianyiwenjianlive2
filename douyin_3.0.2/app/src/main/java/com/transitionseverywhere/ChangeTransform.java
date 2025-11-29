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
import com.transitionseverywhere.utils.C5826e;
import com.transitionseverywhere.utils.C5840n;

@TargetApi(21)
/* loaded from: classes2.dex */
public class ChangeTransform extends Transition {

    /* renamed from: M */
    private static final String f30831M = "android:changeTransform:intermediateParentMatrix";

    /* renamed from: N */
    private static final String f30832N = "android:changeTransform:intermediateMatrix";

    /* renamed from: P */
    private static final Property<View, Matrix> f30834P;

    /* renamed from: a */
    private static final String f30835a = "ChangeTransform";

    /* renamed from: d */
    private static final String f30838d = "android:changeTransform:parent";

    /* renamed from: Q */
    private boolean f30840Q;

    /* renamed from: R */
    private boolean f30841R;

    /* renamed from: S */
    private Matrix f30842S;

    /* renamed from: b */
    private static final String f30836b = "android:changeTransform:matrix";

    /* renamed from: c */
    private static final String f30837c = "android:changeTransform:transforms";

    /* renamed from: e */
    private static final String f30839e = "android:changeTransform:parentMatrix";

    /* renamed from: O */
    private static final String[] f30833O = {f30836b, f30837c, f30839e};

    static {
        if (Build.VERSION.SDK_INT >= 14) {
            f30834P = new Property<View, Matrix>(Matrix.class, "animationMatrix") { // from class: com.transitionseverywhere.ChangeTransform.1
                /* renamed from: a */
                public Matrix get(View view) {
                    return null;
                }

                /* renamed from: a */
                public void set(View view, Matrix matrix) {
                    C5840n.m4482c(view, matrix);
                }
            };
        } else {
            f30834P = null;
        }
    }

    public ChangeTransform() {
        this.f30840Q = true;
        this.f30841R = true;
        this.f30842S = new Matrix();
    }

    public ChangeTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30840Q = true;
        this.f30841R = true;
        this.f30842S = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5761R.styleable.ChangeTransform);
        this.f30840Q = obtainStyledAttributes.getBoolean(C5761R.styleable.ChangeTransform_reparentWithOverlay, true);
        this.f30841R = obtainStyledAttributes.getBoolean(C5761R.styleable.ChangeTransform_reparent, true);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public boolean m4822b() {
        return this.f30840Q;
    }

    /* renamed from: a */
    public void m4823a(boolean z) {
        this.f30840Q = z;
    }

    /* renamed from: c */
    public boolean m4817c() {
        return this.f30841R;
    }

    /* renamed from: b */
    public void m4818b(boolean z) {
        this.f30841R = z;
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public String[] mo4678a() {
        return f30833O;
    }

    /* renamed from: d */
    private void m4815d(C5811n nVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            View view = nVar.f31093a;
            if (view.getVisibility() != 8) {
                nVar.f31094b.put(f30838d, view.getParent());
                nVar.f31094b.put(f30837c, new C5757b(view));
                Matrix matrix = view.getMatrix();
                nVar.f31094b.put(f30836b, (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
                if (this.f30841R) {
                    Matrix matrix2 = new Matrix();
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    C5840n.m4492a(viewGroup, matrix2);
                    matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
                    nVar.f31094b.put(f30839e, matrix2);
                    nVar.f31094b.put(f30832N, view.getTag(C5761R.C5762id.transitionTransform));
                    nVar.f31094b.put(f30831M, view.getTag(C5761R.C5762id.parentMatrix));
                }
            }
        }
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public void mo4638a(C5811n nVar) {
        m4815d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: b */
    public void mo4637b(C5811n nVar) {
        m4815d(nVar);
    }

    @Override // com.transitionseverywhere.Transition
    /* renamed from: a */
    public Animator mo4639a(ViewGroup viewGroup, C5811n nVar, C5811n nVar2) {
        if (nVar == null || nVar2 == null || Build.VERSION.SDK_INT < 21 || !nVar.f31094b.containsKey(f30838d) || !nVar2.f31094b.containsKey(f30838d)) {
            return null;
        }
        boolean z = this.f30841R && !m4826a((ViewGroup) nVar.f31094b.get(f30838d), (ViewGroup) nVar2.f31094b.get(f30838d));
        Matrix matrix = (Matrix) nVar.f31094b.get(f30832N);
        if (matrix != null) {
            nVar.f31094b.put(f30836b, matrix);
        }
        Matrix matrix2 = (Matrix) nVar.f31094b.get(f30831M);
        if (matrix2 != null) {
            nVar.f31094b.put(f30839e, matrix2);
        }
        if (z) {
            m4819b(nVar, nVar2);
        }
        ObjectAnimator a = m4824a(nVar, nVar2, z);
        if (z && a != null && this.f30840Q) {
            m4820b(viewGroup, nVar, nVar2);
        }
        return a;
    }

    /* renamed from: a */
    private ObjectAnimator m4824a(C5811n nVar, C5811n nVar2, final boolean z) {
        Matrix matrix = (Matrix) nVar.f31094b.get(f30836b);
        Matrix matrix2 = (Matrix) nVar2.f31094b.get(f30836b);
        if (matrix == null) {
            matrix = C5826e.f31120a;
        }
        final Matrix matrix3 = matrix2 == null ? C5826e.f31120a : matrix2;
        if (matrix.equals(matrix3)) {
            return null;
        }
        final C5757b bVar = (C5757b) nVar2.f31094b.get(f30837c);
        final View view = nVar2.f31093a;
        m4814g(view);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(view, (Property<View, V>) f30834P, (TypeEvaluator) new C5826e.C5828a(), (Object[]) new Matrix[]{matrix, matrix3});
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.transitionseverywhere.ChangeTransform.2

            /* renamed from: f */
            private boolean f30848f;

            /* renamed from: g */
            private Matrix f30849g = new Matrix();

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.f30848f = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!this.f30848f) {
                    if (!z || !ChangeTransform.this.f30840Q) {
                        view.setTag(C5761R.C5762id.transitionTransform, null);
                        view.setTag(C5761R.C5762id.parentMatrix, null);
                    } else {
                        m4811a(matrix3);
                    }
                }
                ChangeTransform.f30834P.set(view, null);
                bVar.m4810a(view);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator) {
                m4811a((Matrix) ((ValueAnimator) animator).getAnimatedValue());
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator) {
                ChangeTransform.m4814g(view);
            }

            /* renamed from: a */
            private void m4811a(Matrix matrix4) {
                this.f30849g.set(matrix4);
                view.setTag(C5761R.C5762id.transitionTransform, this.f30849g);
                bVar.m4810a(view);
            }
        };
        ofObject.addListener(animatorListenerAdapter);
        ofObject.addPauseListener(animatorListenerAdapter);
        return ofObject;
    }

    /* renamed from: a */
    private boolean m4826a(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (!m4774b((View) viewGroup) || !m4774b((View) viewGroup2)) {
            return viewGroup == viewGroup2;
        }
        C5811n d = m4768d(viewGroup, true);
        return d != null && viewGroup2 == d.f31093a;
    }

    /* renamed from: b */
    private void m4820b(ViewGroup viewGroup, C5811n nVar, C5811n nVar2) {
        View view = nVar2.f31093a;
        Matrix matrix = (Matrix) nVar2.f31094b.get(f30839e);
        Matrix matrix2 = new Matrix(matrix);
        C5840n.m4485b(viewGroup, matrix2);
        Transition transition = this;
        while (transition.f30939y != null) {
            transition = transition.f30939y;
        }
        View a = C5840n.m4489a(view, viewGroup, matrix2);
        if (a != null) {
            transition.mo4736a(new C5756a(view, a, matrix));
        }
        if (nVar.f31093a != nVar2.f31093a) {
            view.setAlpha(0.0f);
        }
        view.setAlpha(1.0f);
    }

    /* renamed from: b */
    private void m4819b(C5811n nVar, C5811n nVar2) {
        Matrix matrix = (Matrix) nVar2.f31094b.get(f30839e);
        nVar2.f31093a.setTag(C5761R.C5762id.parentMatrix, matrix);
        Matrix matrix2 = this.f30842S;
        matrix2.reset();
        matrix.invert(matrix2);
        Matrix matrix3 = (Matrix) nVar.f31094b.get(f30836b);
        if (matrix3 == null) {
            matrix3 = new Matrix();
            nVar.f31094b.put(f30836b, matrix3);
        }
        matrix3.postConcat((Matrix) nVar.f31094b.get(f30839e));
        matrix3.postConcat(matrix2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void m4814g(View view) {
        m4821b(view, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m4821b(View view, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        view.setTranslationX(f);
        view.setTranslationY(f2);
        C5840n.m4495a(view, f3);
        view.setScaleX(f4);
        view.setScaleY(f5);
        view.setRotationX(f6);
        view.setRotationY(f7);
        view.setRotation(f8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.ChangeTransform$b */
    /* loaded from: classes2.dex */
    public static class C5757b {

        /* renamed from: a */
        public final float f30853a;

        /* renamed from: b */
        public final float f30854b;

        /* renamed from: c */
        public final float f30855c;

        /* renamed from: d */
        public final float f30856d;

        /* renamed from: e */
        public final float f30857e;

        /* renamed from: f */
        public final float f30858f;

        /* renamed from: g */
        public final float f30859g;

        /* renamed from: h */
        public final float f30860h;

        public C5757b(View view) {
            this.f30853a = view.getTranslationX();
            this.f30854b = view.getTranslationY();
            this.f30855c = C5840n.m4481d(view);
            this.f30856d = view.getScaleX();
            this.f30857e = view.getScaleY();
            this.f30858f = view.getRotationX();
            this.f30859g = view.getRotationY();
            this.f30860h = view.getRotation();
        }

        /* renamed from: a */
        public void m4810a(View view) {
            ChangeTransform.m4821b(view, this.f30853a, this.f30854b, this.f30855c, this.f30856d, this.f30857e, this.f30858f, this.f30859g, this.f30860h);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C5757b)) {
                return false;
            }
            C5757b bVar = (C5757b) obj;
            return bVar.f30853a == this.f30853a && bVar.f30854b == this.f30854b && bVar.f30855c == this.f30855c && bVar.f30856d == this.f30856d && bVar.f30857e == this.f30857e && bVar.f30858f == this.f30858f && bVar.f30859g == this.f30859g && bVar.f30860h == this.f30860h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.transitionseverywhere.ChangeTransform$a */
    /* loaded from: classes2.dex */
    public static class C5756a extends Transition.C5780e {

        /* renamed from: a */
        private View f30850a;

        /* renamed from: b */
        private View f30851b;

        /* renamed from: c */
        private Matrix f30852c;

        public C5756a(View view, View view2, Matrix matrix) {
            this.f30850a = view;
            this.f30851b = view2;
            this.f30852c = matrix;
        }

        @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: b */
        public void mo4583b(Transition transition) {
            transition.mo4723b(this);
            C5840n.m4480e(this.f30850a);
            this.f30850a.setTag(C5761R.C5762id.transitionTransform, null);
            this.f30850a.setTag(C5761R.C5762id.parentMatrix, null);
        }

        @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: c */
        public void mo4582c(Transition transition) {
            this.f30851b.setVisibility(4);
        }

        @Override // com.transitionseverywhere.Transition.C5780e, com.transitionseverywhere.Transition.AbstractC5779d
        /* renamed from: d */
        public void mo4581d(Transition transition) {
            this.f30851b.setVisibility(0);
        }
    }
}
